package com.example.data.content

import androidx.compose.ui.graphics.Color
import com.example.data.model.CourseData

/**
 * 5 knowledge courses × 6 topics × 12 strictly unique questions = 360 distinct concepts.
 * Every section generates 3 non-overlapping lesson stages (4 concepts each) + Chest + Trophy.
 */
object KnowledgeSubjectsBank {
    val geographyCourse: CourseData = CourseGenerator.buildQuizSubjectCourse(
        id = "geography",
        name = "Geography",
        subtitle = "Capitals, Oceans, Landmarks & Maps",
        flagCode = "GEO",
        accentColor = Color(0xFF00CD9C),
        topics = listOf(
            "World Capitals" to listOf(
                Triple("Capital of Japan?", "Tokyo", listOf("Kyoto", "Osaka", "Seoul")),
                Triple("Capital of France?", "Paris", listOf("Lyon", "Rome", "Berlin")),
                Triple("Capital of Brazil?", "Brasília", listOf("Rio", "São Paulo", "Lima")),
                Triple("Capital of Canada?", "Ottawa", listOf("Toronto", "Vancouver", "Montreal")),
                Triple("Capital of Australia?", "Canberra", listOf("Sydney", "Melbourne", "Perth")),
                Triple("Capital of Egypt?", "Cairo", listOf("Alexandria", "Luxor", "Giza")),
                Triple("Capital of South Korea?", "Seoul", listOf("Busan", "Tokyo", "Incheon")),
                Triple("Capital of Spain?", "Madrid", listOf("Barcelona", "Seville", "Lisbon")),
                Triple("Capital of Argentina?", "Buenos Aires", listOf("Santiago", "Lima", "Montevideo")),
                Triple("Capital of Kenya?", "Nairobi", listOf("Mombasa", "Lagos", "Accra")),
                Triple("Capital of Thailand?", "Bangkok", listOf("Phuket", "Hanoi", "Manila")),
                Triple("Capital of Norway?", "Oslo", listOf("Stockholm", "Helsinki", "Copenhagen"))
            ),
            "Continents & Regions" to listOf(
                Triple("Largest continent by area?", "Asia", listOf("Africa", "Europe", "North America")),
                Triple("Continent of penguins & South Pole?", "Antarctica", listOf("Arctic", "Oceania", "Europe")),
                Triple("Smallest continent by area?", "Australia", listOf("Europe", "Antarctica", "South America")),
                Triple("How many continents on Earth?", "7", listOf("5", "6", "8")),
                Triple("Continent with the most countries?", "Africa", listOf("Asia", "Europe", "South America")),
                Triple("Region known as the Nordic countries?", "Northern Europe", listOf("East Asia", "West Africa", "Caribbean")),
                Triple("Largest island in the world?", "Greenland", listOf("Madagascar", "Iceland", "Borneo")),
                Triple("Largest country by land area?", "Russia", listOf("Canada", "China", "USA")),
                Triple("Smallest country by area?", "Vatican City", listOf("Monaco", "Malta", "Singapore")),
                Triple("Peninsula holding Spain & Portugal?", "Iberian Peninsula", listOf("Balkan", "Italian", "Korean")),
                Triple("Country spanning two continents near Turkey?", "Turkey", listOf("Italy", "Poland", "Chile")),
                Triple("Island nation south of India?", "Sri Lanka", listOf("Fiji", "Cyprus", "Cuba"))
            ),
            "Oceans & Rivers" to listOf(
                Triple("Largest ocean on Earth?", "Pacific", listOf("Atlantic", "Indian", "Arctic")),
                Triple("Longest river in South America?", "Amazon", listOf("Nile", "Danube", "Yangtze")),
                Triple("Ocean between Europe & Americas?", "Atlantic", listOf("Pacific", "Indian", "Southern")),
                Triple("Deepest ocean trench?", "Mariana Trench", listOf("Tonga", "Java", "Puerto Rico")),
                Triple("Major river flowing through Egypt?", "Nile", listOf("Congo", "Zambezi", "Niger")),
                Triple("Ocean south of India?", "Indian Ocean", listOf("Arctic", "Atlantic", "Southern")),
                Triple("Smallest and shallowest ocean?", "Arctic Ocean", listOf("Indian", "Atlantic", "Southern")),
                Triple("Longest river in Asia?", "Yangtze", listOf("Mekong", "Ganges", "Indus")),
                Triple("Sea separating Europe & Africa?", "Mediterranean", listOf("Baltic", "Black Sea", "Red Sea")),
                Triple("River flowing through Paris?", "Seine", listOf("Thames", "Rhine", "Danube")),
                Triple("River flowing through London?", "Thames", listOf("Seine", "Tiber", "Loire")),
                Triple("Canal linking Atlantic & Pacific?", "Panama Canal", listOf("Suez Canal", "Erie Canal", "Kiel Canal"))
            ),
            "Mountains & Peaks" to listOf(
                Triple("Highest peak above sea level?", "Mount Everest", listOf("K2", "Kilimanjaro", "Alps")),
                Triple("Mountain range in South America?", "Andes", listOf("Rockies", "Himalayas", "Urals")),
                Triple("Highest peak in Africa?", "Kilimanjaro", listOf("Everest", "Atlas", "Elbrus")),
                Triple("Volcano near Naples, Italy?", "Mount Vesuvius", listOf("Fuji", "Etna", "Rainier")),
                Triple("Range separating Europe & Asia?", "Ural Mountains", listOf("Alps", "Pyrenees", "Andes")),
                Triple("Iconic cone volcano in Japan?", "Mount Fuji", listOf("Everest", "Etna", "Krakatoa")),
                Triple("Range running along western North America?", "Rocky Mountains", listOf("Appalachians", "Alps", "Carpathians")),
                Triple("Range holding Mont Blanc in Europe?", "Alps", listOf("Andes", "Rockies", "Atlas")),
                Triple("Range in northern Morocco & Algeria?", "Atlas Mountains", listOf("Himalayas", "Sierra", "Urals")),
                Triple("Active volcano in Sicily, Italy?", "Mount Etna", listOf("Vesuvius", "Fuji", "St. Helens")),
                Triple("Second-highest peak on Earth?", "K2", listOf("Lhotse", "Denali", "Elbrus")),
                Triple("Highest peak in North America?", "Denali", listOf("Whitney", "Rainier", "Logan"))
            ),
            "Landmarks" to listOf(
                Triple("Country with the Taj Mahal?", "India", listOf("Egypt", "Italy", "China")),
                Triple("Country with Machu Picchu?", "Peru", listOf("Mexico", "Chile", "Spain")),
                Triple("Country with the Pyramids of Giza?", "Egypt", listOf("Jordan", "Greece", "Morocco")),
                Triple("City of the Colosseum?", "Rome", listOf("Athens", "Milan", "Venice")),
                Triple("City with the Eiffel Tower?", "Paris", listOf("London", "Brussels", "Zurich")),
                Triple("Country home to Petra?", "Jordan", listOf("Israel", "Turkey", "Oman")),
                Triple("City with the Statue of Liberty?", "New York City", listOf("Boston", "Chicago", "Miami")),
                Triple("Country with the Great Barrier Reef?", "Australia", listOf("Indonesia", "Mexico", "Thailand")),
                Triple("Country with Angkor Wat?", "Cambodia", listOf("Laos", "Myanmar", "Vietnam")),
                Triple("City with the Acropolis?", "Athens", listOf("Rome", "Sparta", "Sofia")),
                Triple("Country with Chichen Itza?", "Mexico", listOf("Peru", "Colombia", "Brazil")),
                Triple("City with the Golden Gate Bridge?", "San Francisco", listOf("Seattle", "Los Angeles", "Portland"))
            ),
            "Climate & Maps" to listOf(
                Triple("Imaginary line at 0° latitude?", "Equator", listOf("Prime Meridian", "Arctic Circle", "Tropic")),
                Triple("Compass direction opposite East?", "West", listOf("North", "South", "Northeast")),
                Triple("Largest hot desert on Earth?", "Sahara", listOf("Gobi", "Mojave", "Kalahari")),
                Triple("0° longitude line runs through?", "Greenwich", listOf("Paris", "Tokyo", "Cairo")),
                Triple("Cold treeless Arctic biome?", "Tundra", listOf("Savanna", "Jungle", "Steppe")),
                Triple("Desert spanning northern China & Mongolia?", "Gobi Desert", listOf("Sahara", "Atacama", "Namib")),
                Triple("Largest tropical rainforest?", "Amazon Rainforest", listOf("Congo", "Daintree", "Borneo")),
                Triple("Total degrees around a compass?", "360°", listOf("180°", "270°", "400°")),
                Triple("Line marking where calendar day changes?", "International Date Line", listOf("Equator", "Tropic of Cancer", "Ecliptic")),
                Triple("Number of primary time zones roughly?", "24", listOf("12", "36", "48")),
                Triple("Driest non-polar desert on Earth?", "Atacama Desert", listOf("Sahara", "Mojave", "Arabian")),
                Triple("Map feature explaining symbols?", "Legend / Key", listOf("Scale bar", "Compass", "Grid"))
            )
        )
    )

    val astronomyCourse: CourseData = CourseGenerator.buildQuizSubjectCourse(
        id = "astronomy",
        name = "Astronomy",
        subtitle = "Planets, Stars, Galaxies & Space",
        flagCode = "SPACE",
        accentColor = Color(0xFFA56EFF),
        topics = listOf(
            "Solar System" to listOf(
                Triple("Closest planet to the Sun?", "Mercury", listOf("Venus", "Mars", "Earth")),
                Triple("Largest planet in Solar System?", "Jupiter", listOf("Saturn", "Neptune", "Earth")),
                Triple("Planet known as the Red Planet?", "Mars", listOf("Venus", "Jupiter", "Mercury")),
                Triple("Planet famous for icy rings?", "Saturn", listOf("Uranus", "Mars", "Venus")),
                Triple("Farthest major planet from the Sun?", "Neptune", listOf("Uranus", "Saturn", "Pluto")),
                Triple("Planet tilted sideways on its axis?", "Uranus", listOf("Venus", "Mars", "Jupiter")),
                Triple("How many official planets orbit Sun?", "8", listOf("7", "9", "10")),
                Triple("Giant storm on Jupiter?", "Great Red Spot", listOf("Dark Eye", "Ice Ring", "Solar Flare")),
                Triple("Planet with Earth's twin size?", "Venus", listOf("Mercury", "Mars", "Neptune")),
                Triple("Inner four planets are made mostly of:", "Rock & metal", listOf("Gas only", "Solid ice", "Plasma")),
                Triple("Largest moon of Saturn?", "Titan", listOf("Europa", "Ganymede", "Phobos")),
                Triple("Icy moon of Jupiter with hidden ocean?", "Europa", listOf("Titan", "Deimos", "Charon"))
            ),
            "Earth & Moon" to listOf(
                Triple("Time for Earth to orbit Sun?", "365 days", listOf("30 days", "24 hours", "7 days")),
                Triple("Main driver of ocean tides?", "The Moon", listOf("Mars", "Comets", "Clouds")),
                Triple("Phase when Moon is fully lit?", "Full Moon", listOf("New Moon", "Crescent", "Eclipse")),
                Triple("Shape of Earth's orbit?", "Ellipse", listOf("Square", "Triangle", "Line")),
                Triple("Earth's axial tilt causing seasons?", "~23.5°", listOf("0°", "45°", "90°")),
                Triple("Moon passes between Earth & Sun:", "Solar eclipse", listOf("Lunar eclipse", "Solstice", "Equinox")),
                Triple("Earth passes between Sun & Moon:", "Lunar eclipse", listOf("Solar eclipse", "Perihelion", "Transit")),
                Triple("Time for Earth to spin once?", "24 hours", listOf("365 days", "28 days", "12 hours")),
                Triple("Time for Moon to orbit Earth?", "~27–29 days", listOf("7 days", "365 days", "1 day")),
                Triple("Glowing skies near Earth's poles?", "Aurora", listOf("Nebula", "Corona", "Quasar")),
                Triple("Atmosphere layer shielding UV rays?", "Ozone layer", listOf("Crust", "Mantle", "Core")),
                Triple("Day with equal daylight & night?", "Equinox", listOf("Solstice", "Apogee", "Eclipse"))
            ),
            "Stars & Galaxies" to listOf(
                Triple("Name of our home galaxy?", "Milky Way", listOf("Andromeda", "Orion", "Polaris")),
                Triple("Closest star to Earth?", "The Sun", listOf("Sirius", "Polaris", "Vega")),
                Triple("Massive explosion of a dying star?", "Supernova", listOf("Meteor", "Nebula", "Orbit")),
                Triple("Cloud of gas where stars form?", "Nebula", listOf("Asteroid", "Comet", "Quasar")),
                Triple("Process powering stars inside cores?", "Nuclear fusion", listOf("Combustion", "Fission only", "Friction")),
                Triple("Brightest star in Earth's night sky?", "Sirius", listOf("Polaris", "Betelgeuse", "Vega")),
                Triple("North Star guiding navigation?", "Polaris", listOf("Sirius", "Rigel", "Altair")),
                Triple("Dense spinning core of dead star?", "Neutron star / pulsar", listOf("Red giant", "Gas cloud", "Comet")),
                Triple("Coolest visible star color?", "Red", listOf("Blue", "White", "Violet")),
                Triple("Hottest visible star color?", "Blue", listOf("Red", "Orange", "Yellow")),
                Triple("Nearest star system beyond the Sun?", "Alpha Centauri", listOf("Orion Belt", "Pleiades", "Andromeda")),
                Triple("Shape category of the Milky Way?", "Barred spiral", listOf("Elliptical", "Cubic", "Flat ring"))
            ),
            "Space Travel" to listOf(
                Triple("First human on the Moon?", "Neil Armstrong", listOf("Yuri Gagarin", "Buzz Aldrin", "Carl Sagan")),
                Triple("Infrared space telescope launched 2021?", "James Webb", listOf("Hubble", "Kepler", "Voyager")),
                Triple("NASA rover exploring Jezero Crater?", "Perseverance", listOf("Apollo", "Orion", "Cassini")),
                Triple("First human in outer space (1961)?", "Yuri Gagarin", listOf("Neil Armstrong", "John Glenn", "Alan Shepard")),
                Triple("Space station orbiting Earth since 1998?", "ISS", listOf("Voyager", "Apollo", "Skylab")),
                Triple("Farthest human-made spacecraft?", "Voyager 1", listOf("Cassini", "New Horizons", "Hubble")),
                Triple("Speed needed to break free of gravity?", "Escape velocity", listOf("Mach 1", "Light speed", "Terminal speed")),
                Triple("First artificial satellite (1957)?", "Sputnik 1", listOf("Explorer 1", "Hubble", "Luna 9")),
                Triple("Helicopter that flew on Mars?", "Ingenuity", listOf("Curiosity", "Spirit", "Phoenix")),
                Triple("Mission targeting return humans to Moon?", "Artemis", listOf("Voyager", "Pioneer", "Juno")),
                Triple("Zero-feeling orbit caused by constant:", "Free fall", listOf("No gravity at all", "Air drag", "Magnetism")),
                Triple("Probe that flew past Pluto in 2015?", "New Horizons", listOf("Juno", "Galileo", "Insight"))
            ),
            "Small Bodies" to listOf(
                Triple("Icy body with glowing coma & tail?", "Comet", listOf("Asteroid", "Planet", "Star")),
                Triple("Rocky belt between Mars & Jupiter?", "Asteroid Belt", listOf("Ring System", "Oort Cloud", "Nebula")),
                Triple("Space rock that lands on Earth?", "Meteorite", listOf("Comet", "Pulsar", "Flare")),
                Triple("Dwarf planet formerly 9th planet?", "Pluto", listOf("Ceres", "Titan", "Europa")),
                Triple("Streak of light from burning rock?", "Meteor", listOf("Asteroid", "Nova", "Quasar")),
                Triple("Largest object in the Asteroid Belt?", "Ceres", listOf("Pluto", "Eris", "Vesta")),
                Triple("Region of icy objects beyond Neptune?", "Kuiper Belt", listOf("Oort Sun", "Corona", "Main Belt")),
                Triple("Far spherical shell of comets?", "Oort Cloud", listOf("Milky Rim", "Ionosphere", "Mantle")),
                Triple("Famous comet returning every ~76 yrs?", "Halley's Comet", listOf("Hale-Bopp", "Shoemaker", "Encke")),
                Triple("Comet tail always points:", "Away from the Sun", listOf("Toward Earth", "Straight down", "Behind orbit")),
                Triple("Bowl-shaped mark from an impact?", "Crater", listOf("Caldera", "Dune", "Rift")),
                Triple("Tiny irregular moons of Mars?", "Phobos & Deimos", listOf("Io & Europa", "Titan & Rhea", "Charon & Nix"))
            ),
            "Deep Space" to listOf(
                Triple("Nearest major spiral galaxy?", "Andromeda", listOf("Sombrero", "Whirlpool", "Orion")),
                Triple("Distance light travels in 1 year?", "Light-year", listOf("Kilometer", "Knot", "AU-hour")),
                Triple("Hottest planet in Solar System?", "Venus", listOf("Mercury", "Mars", "Jupiter")),
                Triple("Region where light cannot escape?", "Black Hole", listOf("White Dwarf", "Comet", "Red Giant")),
                Triple("Boundary around a black hole?", "Event Horizon", listOf("Corona", "Magnetosphere", "Kuiper edge")),
                Triple("Theory of universe expansion origin?", "Big Bang", listOf("Steady Rock", "Cold Collapse", "Solar Drift")),
                Triple("Approximate age of the universe?", "13.8 billion yrs", listOf("4.5 million yrs", "1 billion yrs", "100 billion yrs")),
                Triple("Invisible matter holding galaxies together?", "Dark matter", listOf("Ozone", "Neon gas", "Ice dust")),
                Triple("Force accelerating universe expansion?", "Dark energy", listOf("Friction", "Static electricity", "Solar wind")),
                Triple("Supermassive black hole at Milky Way center?", "Sagittarius A*", listOf("Andromeda X", "Cygnus 9", "Polaris B")),
                Triple("Planet orbiting a star outside Solar System?", "Exoplanet", listOf("Dwarf moon", "Pulsar", "Asteroid")),
                Triple("Faint leftover glow of early universe?", "Cosmic Microwave Background", listOf("Solar corona", "Auroral glow", "Zodiacal light"))
            )
        )
    )

    val biologyCourse: CourseData = CourseGenerator.buildQuizSubjectCourse(
        id = "biology",
        name = "Biology",
        subtitle = "Cells, Body, Genetics & Nature",
        flagCode = "BIO",
        accentColor = Color(0xFF58CC02),
        topics = listOf(
            "Cells" to listOf(
                Triple("Powerhouse of the cell?", "Mitochondria", listOf("Nucleus", "Ribosome", "Membrane")),
                Triple("Control center holding DNA?", "Nucleus", listOf("Vacuole", "Cell wall", "Cytoplasm")),
                Triple("Gives plants their green color?", "Chlorophyll", listOf("Hemoglobin", "Keratin", "Insulin")),
                Triple("Basic unit of all life?", "Cell", listOf("Atom", "Molecule", "Organ")),
                Triple("Structure building proteins?", "Ribosome", listOf("Lysosome", "Chloroplast", "Vacuole")),
                Triple("Rigid outer layer on plant cells?", "Cell wall", listOf("Cytoplasm", "Plasma", "Cilia")),
                Triple("Organelle turning sunlight into sugar?", "Chloroplast", listOf("Mitochondria", "Golgi", "Ribosome")),
                Triple("Energy currency molecule of cells?", "ATP", listOf("DNA", "CO2", "NaCl")),
                Triple("Cell division creating identical clones?", "Mitosis", listOf("Meiosis", "Osmosis", "Diffusion")),
                Triple("Outer selective barrier around cells?", "Cell membrane", listOf("Chromatin", "Spindle", "Cortex")),
                Triple("Jelly-like fluid filling inside cells?", "Cytoplasm", listOf("Marrow", "Plasma", "Bile")),
                Triple("Single-celled organisms without nucleus?", "Prokaryotes", listOf("Eukaryotes", "Mammals", "Fungi"))
            ),
            "Human Body" to listOf(
                Triple("Organ that pumps blood?", "Heart", listOf("Lungs", "Liver", "Brain")),
                Triple("Largest organ on human body?", "Skin", listOf("Heart", "Brain", "Lungs")),
                Triple("Gas humans inhale to survive?", "Oxygen", listOf("Carbon dioxide", "Helium", "Argon")),
                Triple("Bones in adult human body?", "206", listOf("150", "256", "180")),
                Triple("Organs swapping oxygen & CO2?", "Lungs", listOf("Kidneys", "Stomach", "Pancreas")),
                Triple("Organs filtering waste from blood?", "Kidneys", listOf("Lungs", "Spleen", "Thyroid")),
                Triple("Protein carrying oxygen in blood?", "Hemoglobin", listOf("Insulin", "Collagen", "Melanin")),
                Triple("Hormone lowering blood sugar?", "Insulin", listOf("Adrenaline", "Dopamine", "Keratin")),
                Triple("Nerve cells transmitting signals?", "Neurons", listOf("Platelets", "Alveoli", "Nephrons")),
                Triple("Strongest bone in the human body?", "Femur", listOf("Clavicle", "Tibia", "Humerus")),
                Triple("Organ producing bile for digestion?", "Liver", listOf("Heart", "Lungs", "Appendix")),
                Triple("Part of brain balancing movement?", "Cerebellum", listOf("Retina", "Cochlea", "Larynx"))
            ),
            "Animals & Nature" to listOf(
                Triple("Largest mammal on Earth?", "Blue Whale", listOf("Elephant", "Giraffe", "Hippo")),
                Triple("Bird that swims instead of flies?", "Penguin", listOf("Eagle", "Owl", "Hawk")),
                Triple("Process plants use to make food?", "Photosynthesis", listOf("Digestion", "Respiration", "Fermentation")),
                Triple("Animals eating only plants?", "Herbivores", listOf("Carnivores", "Omnivores", "Decomposers")),
                Triple("Animals eating both plants & meat?", "Omnivores", listOf("Herbivores", "Carnivores", "Autotrophs")),
                Triple("Cold-blooded animals starting in water?", "Amphibians", listOf("Mammals", "Birds", "Marsupials")),
                Triple("Fastest land animal on Earth?", "Cheetah", listOf("Lion", "Gazelle", "Wolf")),
                Triple("Butterflies changing from caterpillar?", "Metamorphosis", listOf("Hibernation", "Migration", "Osmosis")),
                Triple("Warm-blooded animals feeding milk?", "Mammals", listOf("Reptiles", "Fish", "Insects")),
                Triple("Plant tissue carrying water upward?", "Xylem", listOf("Phloem", "Petal", "Spore")),
                Triple("Tiny pores on leaves exchanging gas?", "Stomata", listOf("Roots", "Seeds", "Bark")),
                Triple("Animals active mainly at night?", "Nocturnal", listOf("Diurnal", "Aquatic", "Arboreal"))
            ),
            "Genetics" to listOf(
                Triple("Molecule storing genetic code?", "DNA", listOf("ATP", "Water", "Glucose")),
                Triple("Shape of the DNA molecule?", "Double helix", listOf("Triple ring", "Flat sheet", "Pyramid")),
                Triple("Pairs with Adenine (A) in DNA?", "Thymine (T)", listOf("Cytosine (C)", "Guanine (G)", "Uracil (U)")),
                Triple("Passing traits from parents?", "Heredity", listOf("Gravity", "Osmosis", "Erosion")),
                Triple("Pairs with Cytosine (C) in DNA?", "Guanine (G)", listOf("Adenine (A)", "Thymine (T)", "Uracil (U)")),
                Triple("Random change in a DNA sequence?", "Mutation", listOf("Diffusion", "Mitosis", "Erosion")),
                Triple("Different version of the same gene?", "Allele", listOf("Organ", "Tissue", "Cell")),
                Triple("Coiled bundle of DNA in nucleus?", "Chromosome", listOf("Enzyme", "Lipid", "Starch")),
                Triple("Pairs in human body cells?", "23 pairs (46)", listOf("12 pairs", "30 pairs", "50 pairs")),
                Triple("Single-stranded genetic messenger?", "mRNA", listOf("Lipid", "Starch", "Glycogen")),
                Triple("Trait shown with one copy present?", "Dominant", listOf("Recessive", "Neutral", "Silent")),
                Triple("Scientist who studied pea traits?", "Gregor Mendel", listOf("Isaac Newton", "Louis Pasteur", "Galileo"))
            ),
            "Ecosystems" to listOf(
                Triple("Role of fungi in nature?", "Decomposer", listOf("Producer", "Predator", "Pollinator")),
                Triple("Driest major land biome?", "Desert", listOf("Rainforest", "Tundra", "Savanna")),
                Triple("Home to coral reefs?", "Ocean", listOf("Desert", "Taiga", "Grassland")),
                Triple("Gas plants absorb from air?", "Carbon dioxide", listOf("Oxygen", "Neon", "Methane")),
                Triple("Organisms making food from sun?", "Producers", listOf("Carnivores", "Parasites", "Scavengers")),
                Triple("Bees transferring pollen between flowers:", "Pollination", listOf("Erosion", "Predation", "Fission")),
                Triple("Two species helping each other:", "Mutualism", listOf("Parasitism", "Extinction", "Competition")),
                Triple("Species variety in an ecosystem:", "Biodiversity", listOf("Salinity", "Density", "Velocity")),
                Triple("Grassland biome with scattered trees?", "Savanna", listOf("Tundra", "Taiga", "Coral reef")),
                Triple("Natural home of a living organism?", "Habitat", listOf("Fossil", "Prism", "Crust")),
                Triple("Movement of water through air & land:", "Water cycle", listOf("Carbon arc", "Food web", "Food chain")),
                Triple("Conifer forest biome of the far north?", "Taiga", listOf("Desert", "Savanna", "Estuary"))
            ),
            "Health & Microbes" to listOf(
                Triple("Vitamin made with sunlight?", "Vitamin D", listOf("Vitamin C", "Vitamin K", "Vitamin B12")),
                Triple("Cells fighting infections?", "White blood cells", listOf("Red blood cells", "Platelets", "Nerves")),
                Triple("Helps blood clot after a cut?", "Platelets", listOf("Plasma", "Sweat", "Saliva")),
                Triple("Liquid part of blood?", "Plasma", listOf("Marrow", "Bile", "Enamel")),
                Triple("Train immune system safely using:", "Vaccines", listOf("Antibiotics", "Painkillers", "Vitamins")),
                Triple("Antibiotics fight ONLY:", "Bacteria", listOf("Viruses", "Fungi always", "Allergies")),
                Triple("Protein tag locking onto invaders?", "Antibody", listOf("Platelet", "Insulin", "Keratin")),
                Triple("Tiny microbe needing host cell to copy?", "Virus", listOf("Bacterium", "Algae", "Moss")),
                Triple("Vitamin abundant in oranges/citrus?", "Vitamin C", listOf("Vitamin D", "Iron", "Calcium")),
                Triple("Mineral strengthening teeth & bones?", "Calcium", listOf("Sodium", "Gold", "Iodine")),
                Triple("Heating milk to kill harmful microbes?", "Pasteurization", listOf("Osmosis", "Diffusion", "Dilution")),
                Triple("Body keeping steady internal balance?", "Homeostasis", listOf("Metamorphosis", "Hibernation", "Fermentation"))
            )
        )
    )

    val historyCourse: CourseData = CourseGenerator.buildQuizSubjectCourse(
        id = "history",
        name = "History",
        subtitle = "Civilizations, Science & Milestones",
        flagCode = "HIST",
        accentColor = Color(0xFFFFC800),
        topics = listOf(
            "Ancient World" to listOf(
                Triple("Built the Great Pyramids?", "Ancient Egypt", listOf("Rome", "Greece", "Maya")),
                Triple("Greek city famous for democracy?", "Athens", listOf("Sparta", "Cairo", "Paris")),
                Triple("Writing pressed on clay tablets?", "Cuneiform", listOf("Morse", "Binary", "Braille")),
                Triple("Famous ancient library city?", "Alexandria", listOf("London", "Tokyo", "Madrid")),
                Triple("River valley cradle of Mesopotamia?", "Tigris & Euphrates", listOf("Nile", "Thames", "Amazon")),
                Triple("Ancient Egyptian picture writing?", "Hieroglyphics", listOf("Sanskrit", "Latin", "Runes")),
                Triple("Militaristic rival city to Athens?", "Sparta", listOf("Troy", "Babylon", "Carthage")),
                Triple("Ancient law code carved in stone?", "Code of Hammurabi", listOf("Magna Carta", "Bill of Rights", "Edict")),
                Triple("Trade network linking China & Europe?", "Silk Road", listOf("Spice Canal", "Amber Rail", "Gold Bridge")),
                Triple("Ancient city buried by Vesuvius (79 CE)?", "Pompeii", listOf("Petra", "Crete", "Ur")),
                Triple("Famous temple on Athens' Acropolis?", "Parthenon", listOf("Colosseum", "Luxor", "Ziggurat")),
                Triple("Ancient Phoenicians excelled at:", "Seafaring & alphabet", listOf("Railroads", "Steam ships", "Airplanes"))
            ),
            "Empires & Eras" to listOf(
                Triple("Famous stone wall across China?", "Great Wall", listOf("Hadrian's Wall", "Berlin Wall", "Western Wall")),
                Triple("Language spoken in Ancient Rome?", "Latin", listOf("Greek", "Arabic", "German")),
                Triple("Inca citadel high in Peru?", "Machu Picchu", listOf("Petra", "Angkor", "Pompeii")),
                Triple("Explorer sailing west in 1492?", "Columbus", listOf("Magellan", "Cook", "Polo")),
                Triple("First Roman emperor?", "Augustus", listOf("Nero", "Trajan", "Romulus")),
                Triple("Eastern Roman Empire name?", "Byzantine Empire", listOf("Ottoman", "Persian", "Inca")),
                Triple("Charter signed in England in 1215?", "Magna Carta", listOf("Treaty of Rome", "Domesday", "Charter 99")),
                Triple("Venetian traveler visiting China?", "Marco Polo", listOf("Da Gama", "Drake", "Cortés")),
                Triple("First crew to circumnavigate globe?", "Magellan's expedition", listOf("Vikings", "Apollo 8", "Roman fleet")),
                Triple("Period of warrior samurai in Japan?", "Feudal Japan (Edo/Kamakura)", listOf("Bronze Era", "Industrial Era", "Space Age")),
                Triple("Center of Mayan astronomy & cities?", "Central America", listOf("Siberia", "Australia", "Scandinavia")),
                Triple("Medieval trade union of northern cities?", "Hanseatic League", listOf("NATO", "EU", "ASEAN"))
            ),
            "Inventions" to listOf(
                Triple("Invented movable-type press (Europe)?", "Gutenberg", listOf("Newton", "Edison", "Galileo")),
                Triple("Wright brothers flew first in?", "1903", listOf("1850", "1955", "1776")),
                Triple("Patented the first telephone?", "Alexander Graham Bell", listOf("Tesla", "Einstein", "Darwin")),
                Triple("Ancient Chinese navigation tool?", "Compass", listOf("Telescope", "Radio", "Engine")),
                Triple("Engine driving Industrial Revolution?", "Steam engine", listOf("Jet turbine", "Solar cell", "Ion drive")),
                Triple("Discovered penicillin antibiotic?", "Alexander Fleming", listOf("Louis Pasteur", "Galileo", "Kelvin")),
                Triple("First widely used vaccine (smallpox)?", "Edward Jenner", listOf("Darwin", "Curie", "Edison")),
                Triple("Proposed the World Wide Web (1989)?", "Tim Berners-Lee", listOf("Ada Lovelace", "Bill Gates", "Steve Jobs")),
                Triple("Pioneer of early computer algorithm?", "Ada Lovelace", listOf("Marie Curie", "Florence Nightingale", "Amelia Earhart")),
                Triple("Ancient Chinese paper inventor credited?", "Cai Lun", listOf("Confucius", "Sun Tzu", "Zheng He")),
                Triple("Invented practical electric light bulb?", "Thomas Edison", listOf("Newton", "Morse", "Watt")),
                Triple("Dot-dash communication code?", "Morse code", listOf("ASCII", "Binary", "Unicode"))
            ),
            "Art & Science" to listOf(
                Triple("Painted the Mona Lisa?", "Leonardo da Vinci", listOf("Picasso", "Van Gogh", "Monet")),
                Triple("Period of rebirth in Europe?", "Renaissance", listOf("Ice Age", "Bronze Age", "Modern Era")),
                Triple("Scientist who explained gravity?", "Isaac Newton", listOf("Plato", "Curie", "Tesla")),
                Triple("First woman to win a Nobel Prize?", "Marie Curie", listOf("Ada Lovelace", "Rosalind", "Cleopatra")),
                Triple("Astronomer backing Sun-centered model?", "Copernicus / Galileo", listOf("Aristotle", "Ptolemy", "Pliny")),
                Triple("Painted Starry Night?", "Vincent van Gogh", listOf("Monet", "Rembrandt", "Dali")),
                Triple("Wrote Romeo and Juliet?", "William Shakespeare", listOf("Homer", "Dante", "Dickens")),
                Triple("Greek author of The Odyssey?", "Homer", listOf("Virgil", "Sophocles", "Plato")),
                Triple("Proposed theory of relativity?", "Albert Einstein", listOf("Bohr", "Maxwell", "Faraday")),
                Triple("Proposed evolution by natural selection?", "Charles Darwin", listOf("Mendel", "Pasteur", "Linnaeus")),
                Triple("Sculpted the marble statue David?", "Michelangelo", listOf("Da Vinci", "Botticelli", "Rafael")),
                Triple("Composer of Symphony No. 9?", "Beethoven", listOf("Mozart", "Bach", "Chopin"))
            ),
            "Modern Era" to listOf(
                Triple("First moon landing year?", "1969", listOf("1959", "1979", "1985")),
                Triple("Internet predecessor network?", "ARPANET", listOf("Wi-Fi", "Bluetooth", "Fiber")),
                Triple("World body founded in 1945?", "United Nations", listOf("NATO", "EU", "ASEAN")),
                Triple("Fall of the Berlin Wall year?", "1989", listOf("1975", "1999", "1961")),
                Triple("First email sent roughly in?", "1971", listOf("1950", "1995", "2004")),
                Triple("First country granting women vote (1893)?", "New Zealand", listOf("France", "USA", "Japan")),
                Triple("Leader of peaceful Indian independence?", "Mahatma Gandhi", listOf("Churchill", "Bolívar", "Mandela")),
                Triple("Iconic leader ending South African apartheid?", "Nelson Mandela", listOf("Gandhi", "King Jr.", "Lincoln")),
                Triple("First modern Olympics held in (1896)?", "Athens", listOf("Paris", "London", "Rome")),
                Triple("Year the Titanic sank?", "1912", listOf("1898", "1929", "1941")),
                Triple("Human Genome Project finished in?", "2003", listOf("1970", "1985", "2020")),
                Triple("First smartphone era landmark launch?", "2007", listOf("1995", "2001", "2015"))
            ),
            "World Wonders" to listOf(
                Triple("Rose-red rock city in Jordan?", "Petra", listOf("Giza", "Rome", "Delhi")),
                Triple("White marble tomb in Agra?", "Taj Mahal", listOf("Parthenon", "Louvre", "Kremlin")),
                Triple("Ancient amphitheater in Rome?", "Colosseum", listOf("Forum", "Acropolis", "Ziggurat")),
                Triple("Temple city in Cambodia?", "Angkor Wat", listOf("Chichen Itza", "Luxor", "Bagan")),
                Triple("Giant statue overlooking Rio?", "Christ the Redeemer", listOf("David", "Moai", "Sphinx")),
                Triple("Ancient stone heads on Easter Island?", "Moai", listOf("Obelisks", "Dolmens", "Pillars")),
                Triple("Ancient pyramid complex near Cairo?", "Giza Pyramids", listOf("Karnak", "Luxor", "Saqqara")),
                Triple("Prehistoric stone circle in England?", "Stonehenge", listOf("Hadrian", "York", "Bath")),
                Triple("Grand domed cathedral in Istanbul?", "Hagia Sophia", listOf("St. Peter", "Notre-Dame", "Duomo")),
                Triple("Museum housing Mona Lisa in Paris?", "The Louvre", listOf("Prado", "Uffizi", "MoMA")),
                Triple("Ancient Greek lighthouse city?", "Alexandria", listOf("Rhodes", "Athens", "Crete")),
                Triple("Famous golden temple city in India?", "Amritsar", listOf("Jaipur", "Mumbai", "Goa"))
            )
        )
    )

    val logicCourse: CourseData = CourseGenerator.buildQuizSubjectCourse(
        id = "logic",
        name = "Logic & Brain",
        subtitle = "Patterns, Riddles, Binary & Odds",
        flagCode = "LOGIC",
        accentColor = Color(0xFFFF86D0),
        topics = listOf(
            "Number Patterns" to listOf(
                Triple("Next in 2, 4, 8, 16, ...?", "32", listOf("24", "30", "18")),
                Triple("Next in 1, 1, 2, 3, 5, 8, ...?", "13", listOf("11", "12", "15")),
                Triple("Next in 100, 90, 81, 73, ...?", "66", listOf("65", "64", "68")),
                Triple("Next square: 1, 4, 9, 16, ...?", "25", listOf("20", "24", "36")),
                Triple("Next odd prime after 11?", "13", listOf("12", "15", "14")),
                Triple("Next cube: 1, 8, 27, ...?", "64", listOf("36", "49", "54")),
                Triple("Next in 3, 6, 12, 24, ...?", "48", listOf("36", "42", "50")),
                Triple("Next triangular: 1, 3, 6, 10, ...?", "15", listOf("14", "16", "18")),
                Triple("Next in 2, 6, 10, 14, ...?", "18", listOf("16", "20", "22")),
                Triple("Next in 81, 27, 9, 3, ...?", "1", listOf("0", "2", "1.5")),
                Triple("Missing in 5, 10, ?, 20, 25?", "15", listOf("12", "14", "16")),
                Triple("Sum of integers 1 through 10?", "55", listOf("50", "45", "60"))
            ),
            "Deduction" to listOf(
                Triple("If all A are B & all B are C:", "All A are C", listOf("No A are C", "Some C aren't B", "None")),
                Triple("Today is Tue. In 10 days it is:", "Friday", listOf("Thursday", "Saturday", "Sunday")),
                Triple("Heaviest: 1kg steel or 1kg feathers?", "Equal", listOf("Steel", "Feathers", "Depends")),
                Triple("Bat+ball = $1.10. Bat $1 more. Ball?", "$0.05", listOf("$0.10", "$0.15", "$0.01")),
                Triple("You pass 2nd place in a race. Place?", "2nd", listOf("1st", "3rd", "4th")),
                Triple("A lily doubles daily, fills pond day 30. Half?", "Day 29", listOf("Day 15", "Day 20", "Day 25")),
                Triple("3 apples, you take 2. How many you have?", "2", listOf("1", "3", "0")),
                Triple("Months of the year with 28 days?", "All 12", listOf("1", "2", "6")),
                Triple("Sam's mom has 3 kids: May, June, & ?", "Sam", listOf("July", "April", "Ben")),
                Triple("If no X are Y, can some Y be X?", "No", listOf("Yes", "Sometimes", "Always")),
                Triple("Not(True AND False) evaluates to:", "True", listOf("False", "Null", "Error")),
                Triple("5 machines make 5 widgets in 5m. 100 make 100 in?", "5 minutes", listOf("100 minutes", "20 minutes", "1 minute"))
            ),
            "Word Riddles" to listOf(
                Triple("Has hands but cannot clap?", "A clock", listOf("A glove", "A tree", "A chair")),
                Triple("Gets wetter as it dries?", "A towel", listOf("Soap", "Ice", "Paper")),
                Triple("Has keys but opens no locks?", "A piano", listOf("A book", "A wallet", "A bell")),
                Triple("Has cities but no houses?", "A map", listOf("A phone", "A sky", "A boat")),
                Triple("Can travel around world staying in corner?", "A stamp", listOf("A plane", "A cloud", "A coin")),
                Triple("Has legs but never walks?", "A table", listOf("A river", "A wind", "A hat")),
                Triple("What breaks as soon as you say its name?", "Silence", listOf("Glass", "Promise", "Echo")),
                Triple("Full of holes yet still holds water?", "A sponge", listOf("A net", "A bucket", "A boot")),
                Triple("Goes up but never comes down?", "Your age", listOf("A kite", "Rain", "Elevator")),
                Triple("Has one eye but cannot see?", "A needle", listOf("A button", "A rock", "A watch")),
                Triple("Has teeth but cannot bite?", "A comb", listOf("A spoon", "A fork", "A rake")),
                Triple("Follows you in light, vanishes in dark?", "Your shadow", listOf("Your voice", "Your coat", "A bird"))
            ),
            "Binary & Bits" to listOf(
                Triple("Binary 101 in decimal?", "5", listOf("4", "6", "7")),
                Triple("Binary 1000 in decimal?", "8", listOf("4", "10", "16")),
                Triple("Bits in one byte?", "8", listOf("4", "16", "2")),
                Triple("Base of binary numbers?", "2", listOf("8", "10", "16")),
                Triple("Binary 1111 in decimal?", "15", listOf("14", "16", "12")),
                Triple("Decimal 6 in binary?", "110", listOf("101", "111", "100")),
                Triple("Hexadecimal base is:", "16", listOf("8", "10", "32")),
                Triple("Hex digit A equals decimal:", "10", listOf("11", "12", "16")),
                Triple("Distinct values stored in 4 bits?", "16", listOf("8", "32", "4")),
                Triple("Logic gate true ONLY if both true?", "AND", listOf("OR", "XOR", "NOT")),
                Triple("Logic gate true if inputs DIFFER?", "XOR", listOf("AND", "OR", "NAND")),
                Triple("Bytes in 1 kibibyte (KiB)?", "1024", listOf("1000", "512", "2048"))
            ),
            "Probability" to listOf(
                Triple("Heads on a fair coin?", "50%", listOf("25%", "33%", "75%")),
                Triple("Rolling a 6 on one standard die?", "1/6", listOf("1/3", "1/2", "1/4")),
                Triple("Sum of all outcome probabilities?", "1 (100%)", listOf("0", "0.5", "2")),
                Triple("Red card from a 52-card deck?", "50%", listOf("25%", "10%", "75%")),
                Triple("Two heads in two coin flips?", "1/4 (25%)", listOf("1/2", "1/3", "1/8")),
                Triple("Rolling an even number on 1 die?", "1/2", listOf("1/3", "1/6", "2/3")),
                Triple("Ace from a standard 52-card deck?", "1/13", listOf("1/4", "1/52", "1/10")),
                Triple("Odds of an impossible event?", "0", listOf("0.1", "0.5", "1")),
                Triple("Ways to order 3 distinct books (3!)?", "6", listOf("3", "9", "12")),
                Triple("Probability of NOT rolling a 1?", "5/6", listOf("1/6", "1/2", "4/6")),
                Triple("Picking a club suit from 52 cards?", "25%", listOf("50%", "10%", "75%")),
                Triple("Average of 2, 4, 6, 8?", "5", listOf("4", "6", "10"))
            ),
            "Visual & Geometry" to listOf(
                Triple("Sides on a hexagon?", "6", listOf("5", "7", "8")),
                Triple("Degrees inside any triangle?", "180°", listOf("90°", "360°", "270°")),
                Triple("Horizontal mirror flip of 'b'?", "d", listOf("p", "q", "b")),
                Triple("Faces on a standard cube?", "6", listOf("4", "8", "12")),
                Triple("Sides on an octagon?", "8", listOf("6", "7", "9")),
                Triple("Degrees inside any rectangle?", "360°", listOf("180°", "270°", "540°")),
                Triple("Corners (vertices) on a cube?", "8", listOf("6", "10", "12")),
                Triple("Edges on a standard cube?", "12", listOf("6", "8", "10")),
                Triple("Sides on a pentagon?", "5", listOf("4", "6", "7")),
                Triple("Opposite sides of a die always sum to:", "7", listOf("6", "8", "9")),
                Triple("Minutes hand rotation in 15 min?", "90°", listOf("45°", "60°", "180°")),
                Triple("Lines of symmetry on a square?", "4", listOf("2", "3", "8"))
            )
        )
    )

    val courses: List<CourseData> = listOf(
        geographyCourse,
        astronomyCourse,
        biologyCourse,
        historyCourse,
        logicCourse
    )
}
