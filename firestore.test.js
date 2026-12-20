const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_pengo_123";
const BOB_UID = "bob_pengo_456";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

function validProfile(uid, ts) {
  return {
    userId: uid,
    displayName: "PengoLearner",
    handle: "@PENGOLEARNER2026",
    avatarColorHex: "#1CB0F6",
    avatarHat: "none",
    streakDays: 3,
    lastActiveDate: "2026-12-20",
    totalXp: 254,
    gems: 500,
    activeCourseId: "spanish",
    dailyGoalXp: 20,
    exercisesWithoutHints: 25,
    leagueJoined: false,
    onboardingCompleted: true,
    soundEnabled: true,
    hapticsEnabled: true,
    snowfallEnabled: true,
    enrolledCourseIds: ["spanish"],
    createdAt: ts,
    updatedAt: ts,
  };
}

function validLesson(ts) {
  return {
    courseId: "spanish",
    sectionIndex: 0,
    unitIndex: 0,
    nodeIndex: 0,
    completedCount: 1,
    bestAccuracy: 95,
    stars: 3,
    legendary: false,
    createdAt: ts,
    updatedAt: ts,
  };
}

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated user cannot read or write user profiles or lesson progress", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const ts = new Date(Date.now() - 2000);
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).set(validProfile(ALICE_UID, ts)));
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("lesson_progress").get());
});

test("Authenticated owner can create, update, and read own profile & lesson progress", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 5000);
  const updated = new Date(Date.now() - 1000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set(validProfile(ALICE_UID, created))
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      totalXp: 280,
      gems: 525,
      updatedAt: updated,
    })
  );

  // Lesson progress subcollection create, list & partial update
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("lesson_progress")
      .doc("spanish_s0_u0_n0")
      .set(validLesson(created))
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("lesson_progress").get()
  );
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("lesson_progress")
      .doc("spanish_s0_u0_n0")
      .update({
        completedCount: 2,
        bestAccuracy: 100,
        stars: 3,
        legendary: true,
        updatedAt: updated,
      })
  );
});

test("Cross-user access, shadow fields, future timestamps, and immutable mutations are denied", async () => {
  const created = new Date(Date.now() - 5000);
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    await ctx.firestore().collection("users").doc(BOB_UID).set(validProfile(BOB_UID, created));
    await ctx
      .firestore()
      .collection("users")
      .doc(BOB_UID)
      .collection("lesson_progress")
      .doc("spanish_s0_u0_n0")
      .set(validLesson(created));
  });

  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertFails(aliceDb.collection("users").doc(BOB_UID).get());
  await assertFails(aliceDb.collection("users").doc(BOB_UID).update({ totalXp: 999, updatedAt: new Date(Date.now() - 500) }));
  await assertFails(aliceDb.collection("users").doc(BOB_UID).collection("lesson_progress").get());

  // Shadow extra field rejected
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).set({
      ...validProfile(ALICE_UID, created),
      isAdmin: true,
    })
  );

  // Future timestamp rejected
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .set(validProfile(ALICE_UID, new Date(Date.now() + 120000)))
  );

  // Immutable createdAt mutation rejected
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set(validProfile(ALICE_UID, created))
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: new Date(Date.now() - 1000),
      updatedAt: new Date(Date.now() - 1000),
    })
  );
});
