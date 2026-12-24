package com.example.data.content

/**
 * Crisp, memorable explanations for Geography, Astronomy, Biology, History & Logic courses.
 */
object KnowledgeExplanations {
    val items: Map<String, ConceptExplanation> = mapOf(
        // Geography highlights
        "geography::Tokyo" to ConceptExplanation("Japan's vibrant capital on Honshu Island — home to the world's largest metro population.", "Country: Japan (East Asia)", "Capital: Tokyo"),
        "geography::Paris" to ConceptExplanation("France's capital along the River Seine, famed for art, fashion, and the Eiffel Tower.", "Country: France (Europe)", "Capital: Paris"),
        "geography::Brasília" to ConceptExplanation("Brazil's modern planned capital built inland in 1960 (not Rio de Janeiro or São Paulo!).", "Country: Brazil (South America)", "Capital: Brasília"),
        "geography::Ottawa" to ConceptExplanation("Canada's capital in Ontario, chosen centrally between English- and French-speaking regions.", "Country: Canada", "Capital: Ottawa"),
        "geography::Canberra" to ConceptExplanation("Australia's purpose-built capital placed between rival cities Sydney and Melbourne.", "Country: Australia", "Capital: Canberra"),
        "geography::Asia" to ConceptExplanation("Earth's largest continent, covering ~30% of all land area and ~60% of the human population.", "Area: ~44.6M km²", "Largest continent"),
        "geography::Antarctica" to ConceptExplanation("Earth's southernmost icy continent — home to penguins, research stations, and 70% of fresh water.", "No permanent cities", "South Pole continent"),
        "geography::Pacific" to ConceptExplanation("Earth's biggest and deepest ocean, spanning more area than all continents combined.", "Contains Mariana Trench", "Largest ocean"),
        "geography::Mount Everest" to ConceptExplanation("The highest peak above sea level at 8,849 m (29,032 ft) in the Himalayas on the Nepal–Tibet border.", "Height: 8,849 meters", "Roof of the world"),
        "geography::Equator" to ConceptExplanation("The 0° latitude line circling Earth's middle, dividing the Northern and Southern Hemispheres.", "0° Latitude", "Equal ~12h days/nights"),
        "geography::Sahara" to ConceptExplanation("The world's largest hot desert, stretching across North Africa nearly the size of the United States.", "Area: ~9.2M km²", "Largest hot desert"),
        "geography::Greenwich" to ConceptExplanation("0° longitude (Prime Meridian) passes through Greenwich, London — baseline for UTC world time.", "0° Longitude", "Reference for UTC time"),
        "geography::Tundra" to ConceptExplanation("Freezing treeless Arctic biome with permafrost soil beneath low mosses and shrubs.", "Very short summer", "Arctic cold biome"),
        // Astronomy highlights
        "astronomy::Mercury" to ConceptExplanation("The smallest and innermost planet, zipping around the Sun in just 88 Earth days.", "Orbit #1 from Sun", "No thick atmosphere"),
        "astronomy::Jupiter" to ConceptExplanation("Our Solar System's giant gas planet — massive enough to fit over 1,300 Earths inside.", "Largest planet", "Has Great Red Spot"),
        "astronomy::Mars" to ConceptExplanation("Iron oxide (rust) dust covers its surface, giving Mars its iconic reddish desert glow.", "4th planet from Sun", "Red Planet"),
        "astronomy::Saturn" to ConceptExplanation("Gas giant surrounded by dazzling rings made of billions of orbiting ice and rock chunks.", "6th planet from Sun", "Iconic icy ring system"),
        "astronomy::Venus" to ConceptExplanation("A runaway greenhouse atmosphere traps scorching heat (~465°C), making Venus hotter than Mercury!", "Thick CO2 clouds", "Hottest planet"),
        "astronomy::Nuclear fusion" to ConceptExplanation("Extreme core pressure fuses hydrogen into helium, releasing the light and heat powering stars.", "4 H -> He + Energy", "Star power engine"),
        "astronomy::Light-year" to ConceptExplanation("A unit of DISTANCE (not time!) — roughly 9.46 trillion km traveled by light in one year.", "Light speed × 1 year", "~9.46 trillion km"),
        "astronomy::Black Hole" to ConceptExplanation("Gravity is packed so densely that past the event horizon, nothing — not even light — can escape.", "Extreme spacetime warp", "No light escapes"),
        "astronomy::Event Horizon" to ConceptExplanation("The invisible one-way boundary around a black hole where escape speed exceeds light speed.", "Point of no return", "Boundary of black hole"),
        "astronomy::Andromeda" to ConceptExplanation("Our nearest major spiral neighbor (~2.5 million light-years away), heading gently toward the Milky Way.", "2.5M light-years away", "Closest big galaxy"),
        "astronomy::Milky Way" to ConceptExplanation("Our barred spiral home galaxy holding 100–400 billion stars including our Sun.", "Width: ~105,000 ly", "Home galaxy"),
        "astronomy::Supernova" to ConceptExplanation("The titanic explosion of a massive dying star that forges heavy elements like gold and iron.", "Outshines whole galaxy", "Star death explosion"),
        // Biology highlights
        "biology::Mitochondria" to ConceptExplanation("Converts nutrients and oxygen into ATP — the usable energy packets fueling nearly every cell task.", "Glucose + O2 -> ATP", "Powerhouse of the cell"),
        "biology::Nucleus" to ConceptExplanation("Acts as the cell's command hub, safely protecting DNA instructions that direct cell behavior.", "Stores chromosomes", "Cell control center"),
        "biology::Chlorophyll" to ConceptExplanation("Green pigment inside chloroplasts that captures sunlight energy to power photosynthesis.", "Absorbs blue & red light", "Reflects green color"),
        "biology::Photosynthesis" to ConceptExplanation("Plants turn sunlight, CO2, and water into sugar food and release oxygen we breathe.", "CO2 + H2O + Light -> Sugar + O2", "Makes plant food + O2"),
        "biology::Ribosome" to ConceptExplanation("Tiny molecular factory reading mRNA instructions to assemble amino acids into proteins.", "mRNA -> Protein chain", "Builds cell proteins"),
        "biology::DNA" to ConceptExplanation("Deoxyribonucleic acid stores the complete hereditary blueprint using A, T, C, and G base pairs.", "A pairs T, C pairs G", "Genetic code molecule"),
        "biology::Double helix" to ConceptExplanation("Two complementary strands wind around each other like a twisted rope ladder.", "Twisted ladder shape", "Classic DNA structure"),
        "biology::ATP" to ConceptExplanation("Adenosine triphosphate stores and delivers instant energy for muscles, nerves, and cell work.", "Charged cell battery", "Energy currency"),
        "biology::Vaccines" to ConceptExplanation("Safely introduce a harmless piece of a germ so your immune system remembers and blocks real infection.", "Trains memory cells", "Long-term protection"),
        "biology::Bacteria" to ConceptExplanation("Antibiotics kill bacteria ONLY — they have zero effect on viruses like colds or flu.", "Kills living bacteria", "Doesn't treat viruses"),
        "biology::Homeostasis" to ConceptExplanation("Your body's automatic thermostat keeping temperature, pH, and blood sugar steady.", "Sweat cools, shiver warms", "Stable inner balance"),
        // History highlights
        "history::Cuneiform" to ConceptExplanation("One of humanity's earliest writing systems, pressed with reeds into soft clay tablets in Mesopotamia.", "~3200 BCE Sumer", "Wedge-shaped clay script"),
        "history::Code of Hammurabi" to ConceptExplanation("One of the oldest written law codes (Babylon, ~1750 BCE), carved publicly on a tall stone pillar.", "282 written laws", "Early rule of law"),
        "history::Silk Road" to ConceptExplanation("Overland trade routes linking China, Central Asia, India, the Middle East, and Europe.", "Traded silk, spices, ideas", "Connected East & West"),
        "history::Magna Carta" to ConceptExplanation("Royal charter (1215) establishing that even a king must obey the law — cornerstone of modern rights.", "Signed in England, 1215", "Limited royal power"),
        "history::Gutenberg" to ConceptExplanation("Johannes Gutenberg introduced movable-type printing to Europe (~1440), making books affordable worldwide.", "1440s printing press", "Sparked literacy boom"),
        "history::Ada Lovelace" to ConceptExplanation("Wrote the world's first computer algorithm (1843) for Babbage's Analytical Engine — pioneering software.", "First published algorithm", "Early computing vision"),
        "history::Tim Berners-Lee" to ConceptExplanation("Invented the World Wide Web (HTTP, HTML, URLs) at CERN in 1989 so scientists could share docs.", "1989 at CERN", "Built the modern Web"),
        "history::ARPANET" to ConceptExplanation("Early packet-switching network connecting US research labs — the direct ancestor of today's Internet.", "Started in 1969", "Internet's origin"),
        "history::Renaissance" to ConceptExplanation("Cultural rebirth (14th–17th c. Europe) reviving art, architecture, humanism, and scientific discovery.", "Da Vinci & Michelangelo", "Age of art & science"),
        // Logic highlights
        "logic::32" to ConceptExplanation("Each term doubles the previous number (×2): 2, 4, 8, 16, 16×2 = 32.", "Pattern: × 2 each step", "16 × 2 = 32"),
        "logic::13" to ConceptExplanation("Fibonacci sequence — each number is the sum of the two numbers right before it.", "5 + 8 = 13", "Next term is 13"),
        "logic::66" to ConceptExplanation("The step subtracted shrinks by 1 each time: -10, -9, -8, so next is -7.", "73 - 7 = 66", "Next term is 66"),
        "logic::25" to ConceptExplanation("Perfect square numbers: 1², 2², 3², 4², so the 5th term is 5².", "5 × 5 = 25", "Next square is 25"),
        "logic::55" to ConceptExplanation("Gauss trick: pair (1+10), (2+9)... giving 5 pairs that each sum to 11.", "5 × 11 = 55", "Sum = 55"),
        "logic::$0.05" to ConceptExplanation("Careful! If the ball is $0.05, the bat ($1 more) is $1.05 — total $0.05 + $1.05 = $1.10.", "Ball $0.05 + Bat $1.05", "Total = $1.10"),
        "logic::Day 29" to ConceptExplanation("Working backward: since it doubles every day, it must be half full exactly ONE day before full.", "Day 29 = 50% -> Day 30 = 100%", "Day 29"),
        "logic::5 minutes" to ConceptExplanation("Each machine independently makes 1 widget in 5 minutes — 100 running together still take 5 minutes!", "Rate: 1 widget / 5 min", "Still 5 minutes"),
        "logic::5" to ConceptExplanation("Binary 101 adds place values: (1×4) + (0×2) + (1×1) = 5.", "4 + 0 + 1", "5 in decimal"),
        "logic::8" to ConceptExplanation("One byte holds 8 individual binary bits (0s and 1s), representing 2⁸ = 256 values.", "1 byte = 8 bits", "256 possible states"),
        "logic::15" to ConceptExplanation("Binary 1111 = 8 + 4 + 2 + 1 = 15 (the highest value in 4 bits).", "8 + 4 + 2 + 1", "15 in decimal"),
        "logic::110" to ConceptExplanation("Build 6 using powers of 2: 4 + 2 + 0 -> 1, 1, 0.", "4(1) + 2(1) + 1(0)", "110 in binary"),
        "logic::XOR" to ConceptExplanation("Exclusive OR outputs True only when the two inputs are DIFFERENT (one True, one False).", "True XOR False = True", "True XOR True = False"),
        "logic::1024" to ConceptExplanation("Binary computing uses powers of 2: 2¹⁰ = 1,024 bytes per kibibyte (KiB).", "2^10 = 1024", "1 KiB = 1024 bytes"),
        "logic::1/4 (25%)" to ConceptExplanation("Multiply independent odds: (1/2 chance heads) × (1/2 chance heads) = 1/4 (25%).", "0.5 × 0.5 = 0.25", "25% chance"),
        "logic::5/6" to ConceptExplanation("Out of 6 faces on a die, 5 faces (2, 3, 4, 5, 6) are NOT a 1.", "1 - 1/6 = 5/6", "~83.3% chance")
    )
}
