# Lore overview: the United Aurora Federation

This page gathers the faction's backstory from every source found. Nothing is reconciled. Where sources disagree, both versions are listed side by side, each with its source tag. See the [index](README.md) for what the tags mean.

## 1. Who the Aurorans are

| Claim | Source |
|---|---|
| The UAF is "an organised, isolated and nominally neutral faction" led by the "third Permaisuri of the Federation, Aeria Charlotte Yuki". It sits in the south-western Persean Sector and has only been known to the Core Worlds "a few cycles", as "visitors from faraway places". | [GF] `descriptions.csv` → `uaf` (FACTION) |
| Its tech is rated at or below Sector Low-Tech/Midline. Its doctrine blends "conventional seafaring and modern spacefaring". It has no phase tech, but is closing the gap through research and cooperation. | [GF] `descriptions.csv` → `uaf` |
| Official claim: they came "from an alternate dimension via an inter-dimensional wormhole", from "the mysterious Earth-like planet named Aurora". The Core Worlds dismiss this as "mere delusions". Domain records do not mention them. | [GF] `descriptions.csv` → `uaf` |
| "Not natives to the Starsector as they come from a place far, far away from their own home dimensional timeline." | [GF] `tips.json` |
| `mod_info.json` description: "A faction that found themselves in an entirely different dimensional timeline, far far away from their own." | [GF] `mod_info.json` |
| Older forum tagline: "A stray faction far away from home in a place where they don't truly belong." The Federation guards an "interdimensional" gate, intending to hold it "until they find a way to close it and return home". Meanwhile it pursues friendly relations, cultural and trade exchange, and sells baked goods from home. "Welcoming at first, but backed by force." The homeworld is "largely unknown". | [WEB-F0] forum OP (stored copy, 0.75d era; thread dates back to 2017) |
| Robo-queen: the Novaeria is "the only Auroran super capital constructed on this side of the mirror universe". | [GF] `rules.csv` `UAFRoboQueenClaimMaxRepRespB` |
| Patreon short story: Solvernia calls the UAF "the United Auroran Federation" and their home in the Sector "the New Aurora". The red keycard holds "the missing keys to open the 'door' that will finally let us return home". | [WEB-P1] Patreon "Solvernia's First and Only Mission to the Core Region" (2025-01-12, written about 3 years earlier) |

**Naming inconsistencies (all used in the current files):** "United Aurora Federation" (`mod_info`, faction long name) vs "United Auroran Federation" (descriptions, dialogue, Patreon). Also "Aurorian Navy" / "Aurorian Federation" in fleet greetings, and "Auroran Federation" (faction display name). A tip says the name "is a placeholder name that was stuck to it since many years ago".

## 2. The Crossing: Aurora, the Gate and the Battle of Aurora

- **Invasion of Aurora:** an alien fleet "came through the gate over Aurora". Solvernia was still uncommissioned, sortied at once and led the counter-attack. [WEB-S1] Steam Workshop "Solvernia Class Dreadnought" text by Milkydromeda (2024-05-06, an Avorion workshop item)
- **Battle of Aurora, part 2 (Patreon story, 2023-10-22):** a "year-long siege" of Aurora. An enemy **Paragon**-class battleship stays in orbit razing cities. A frigate squadron dies distracting it. Auroran High Command orders "Capture or destroy the enemy flagship at all cost". The Auroran Defense Fleet arrives with a detachment led by the **new Reisen-class battleship** plus **Rillaru** battlecruisers, escorts and carriers. **Solvernia** gives ultra-long-range fire support. [WEB-P2]
- **Invaders identified as Tri-Tachyon-type ships:** Aeria says some invading ships "during the Battle of Aurora" were identified as Tri-Tachyon ships (a Paragon, Wolf-class frigates). The Aurorans first suspected Tri-Tachyon as "the primary invaders of our home dimension, but it is clear that is no longer the case". They also learned of Tri-Tachyon "even before the Departure". [GF] `rules.csv` `UAFQueenChatResponseWelcoming`
- **Ships born in that war:**
  - The Roria Esvernia was a battleship project "drafted during the Battle of Aurora". It was the third, "forgotten" rival in the **Reisen vs Fusoreina** competition for mainstay battleship. The Navy chose the simpler Reisen. [GF] `UAFRoboQueenClaimMaxRepRespB2`
  - The Purcellyra/Songbird class honours Persephone Natasya, CO of "a veteran experimental strike squadron that took part during the Battle of Aurora". [GF] `UAFAlexandraClaimMaxRepRespB2`
- **The Crossing / the Departure:** the expeditionary force crossed through the **Dimensional Gate**. The Gate is referred to as "the Crossing" in the keycard-section text ("since the Crossing"), and Aeria refers to "the Departure". The **Cherry Vanguard** "is THE ship that brought us into the Sector with Solvernia as our guardian angel". [GF] `uaf_keycard_section_KEYCARD`, `UAFAlexandraClaimMaxRepRespB`
- **Nova Drive Yards** was deployed "on the other side of the gate" because the Cherry Vanguard alone could not sustain itself and Solvernia. It served as a mobile base and then an orbital defence platform. [GF] `uaf_nova_drive_yards`
- **Gate closure:** "the abrupt closure of the dimensional gate left them stranded". They were originally meant to settle **Favonius** first. [GF] `uaf_auroria_planet`. In contrast, the older forum OP says they **guard** the gate until they can close it. [WEB-F0]
- **Mission framing:**
  - Super capitals "are actually armed exploration ships ... they came prepared before venturing beyond the Dimensional Gate". [GF] tips
  - "Aeria Charlotte doesn't care about what's beyond the Dimensional Gate in the Starsector, she's here to defend the homeworld from further invasion.. and find an answer to a personal dilemma." [GF] tips
  - Solvernia's mission "began as peaceful exploration and became a search for answers and, for some, vengeance". [WEB-S1]
- **The Queen's Crossing Speech** (excerpt in the faction description): Aeria swears "upon the Dove's Wings, the wings which carried us through the dark days, that we will find our way home". [GF]
- **Commissioning speech line** for Solvernia: "Respect existence or expect resistance." [WEB-S1]
- **Caeli's Gate:** the player's "entry and egress times via Caeli's Gate have been logged ... no other group or individual is capable of such mode of transportation. Not even the Big Three." [GF] `UAFLingeringEchoesPostMissionDavosMarketDockGate`. A gate in Caeli also appears in the 0.8 dev news: Los Scrapyard was moved so players may have to fight pirates to use "that gate", jokingly renamed the "Quality of Life Gate". [WEB-P3]

## 3. Settling the Persean Sector (in-file colony history)

1. **Favonius** was the first planet found and the first colony. It was a near-paradise water world, but had too little land. It became a recreation/resort world, and later the "heart of UAF civilian industry". [GF] `uaf_favonius_planet`, memorial text
2. A **Straffia drone** found a near-twin of Aurora in a neighbouring system. It was settled and named **New Aurora**. It grew through a "massive influx of refugees from the core worlds". The **Monarch Complex** is the seat of the Permaisuri, guarded by the **Royal November Fleet**. [GF] `uaf_auroria_planet`
3. **Entiaris** (`uaf_ryoko`) was an early mining colony. It was lost when refugee miners, infiltrated by core-world criminals and backed by **Kanta's pirates**, revolted. It is now the pirate HQ in Federation space. [GF] `uaf_ryoko_planet`
4. **Nur** replaced Entiaris as the mining base and is policed by hired mercenaries. Black-market dealing is tolerated, so Nur is "the black sheep within the Federation". [GF] `uaf_nur`
5. **Ganchab Listening Post** was a half-built Auroran fuel hub, made redundant by Vermilion Station. It was sold, and **Tri-Tachyon** won it, drawn by Neuko tech and "rumors of defected Tri-Tachyon scientists". [GF] `uaf_ganchab_station`
6. **The Tourism War** at Favonius: core-world "diplomats" and "envoys" fought each other over access to Favonius (the plaque says it began as a dispute over a popular stand). The debris fell onto the planet. The UAF cut off diplomatic contact with outsiders and scattered the cruise-ship fleets. [GF] `uaf_favonius_tourist_war_memorial`, `rules.csv` memorial rows
7. **Core Administrative Tax:** New Aurora partly funds itself from Favonius' economy. [GF] `market_conditions.csv`

## 4. Government, military and organisations

| Name | Details | Source |
|---|---|---|
| Permaisuri | Monarch title. Aeria Charlotte Yuki III is the "third Permaisuri". Rank/post: "Queen of Yuria". Also titled "Visionary Dreamer of the Stars and Beyond". | [GF] faction desc, `default_ranks.json`, `UAFQueenChatResponseFriendly` |
| Royal November Fleet / Auroran November Royal Navy | Permaisuri's guard fleet over New Aurora. It is also a separate faction (`uaf_november`, prefix UAFNV) and an industry ("uaf_novemberRoyalNavy"). Ships tagged (M) = November line per dev: "armored, slow and made for the front lines". | [GF] desc, `.faction`; [WEB-F1] forum 2022-09-16 |
| Automata Expeditionary Division (AED) | Neuko/AI branch led by AER-1A from Lunamun. Faction `uaf_automata` (prefix UAFX). (SP) ships = Automata, "much more advanced and made to fight against certain enemies and exploration". Its research division sits at Naval HQ. | [GF], [WEB-F1] |
| Automata Intelligence Command (AINTCOM) | Run by the Empress (NOV/AE). | [GF] Lingering Echoes, Mimic bounty |
| Strategic Command (STRACOM) | Linked to Vice Admiral Persephone. | [GF] |
| Integrated High Command / Integrated General Headquarters (New Aurora) | Issues Mimic bounties. | [GF] |
| Auroran Integrated Command / Auroran Expeditionary Command | Strings seen in the save. | [SAVE] |
| Auroran Defense Fleet | Solvernia's service ("strict and unyielding officer of the Auroran Defense Fleet"). Fought at the Battle of Aurora. | [GF], [WEB-P2] |
| November Solvernia Battle Group | Commanded by Solvernia. | [GF] `UAFSolvyRegardsResponse` |
| 3rd Misthaven Fleet / 1st Cruiser Squadron "Lion" | Vice Admiral Naggy / Commodore Lyora. | [GF] |
| 5th Experimental Flight Wing (UAFS Resolution) | Yimie's unit. | [GF] |
| Auroran Naval Research Bureau (ANRB) / R&D | Mei Yu, Nia (formerly), Nova Drive Yards fighter research. | [GF] |
| Auroran Administrative Bureau / Aurora Diplomatic Bureau (Vermilion Station) | Nia Aurora is the administrator. | [GF] |
| Keycard Exchange Management / Favonius Economic Trade Zone / Special Economic Zone | Run by Narumi (NRU-M1). | [GF] |
| "Beekeepers" | Intel source quoted by Naggy. | [GF] `UAFBarLingeringEchoesTimeForPreperations` |
| House LaFayette (Stjarna's House of Nobles, LaFayette Genetics) | Inari's ruling house at Hem Fayette Station. **Legacy:** Stjarna was removed (see systems). | [GF] rules (orphaned), [WEB-P3] |
| Favonius Security Services | Resort police. | [GF] |
| Neuko Collective / hivemind | Its heart is under Lunamun. | [GF] `uaf_lunamun_planet` |

**Ship prefixes:** UAFS (Navy), UAFX (Automata), UAFNV (November).

**Fleet doctrine notes:**
- Airpower and carriers first. Carrier names end in "-ria".
- Point defense, missiles with musical names (Semibreve = mass-produced tactical thermonuclear missile; Minibreve, Megabreve teased).
- "Beams are bad, projectile's good!" (dev quoting Ironclad Lion) [WEB-F1]. "Lore said we can't have lasers.. but.." (Patreon post 2025-01-20).
- No phase ships.
- Even freighters and tankers are armed.
- Hybrid missile + ballistic loadouts. Local Sector tech is avoided to spare logistics (Lyora).

[GF] tips, `UAFBarLingeringEchoesBarExpectationsPart2`

## 5. Neuko androids and AI

- Neukos are mass-produced derivatives of the original "robo queen" **AER-1A**, with reduced capabilities. There are three classes: **Courtesan** (Gamma-equivalent), **Princess** (Beta), **Crown Princess** (Alpha). They were "originally built for entertaining people" and have bigger memories to "remember" customers. [GF] tips, `descriptions.csv` core entries
- Higher tiers: **Crown Princess Neuko Core II "Sorceress Core"** (only two were made, to pilot the Black Sorceress battlecruiser). **Empress Type Neuko**: "bleeding cutting edge ... only second to the enigmatic original". [GF] `skill_data.csv`
- **Narumi** (NRU-M1) is a Crown Princess type. A tip claims "Crown Princess 'Narumi'-type is the one that made all the wonderful music for the faction". [GF]
- **Core-world view:**
  - Lanun's Luddic children are taught Neukos are "cold metal witches" who "whisk souls away". [GF] `uaf_lanun_station`
  - Luddic Path call UAF users of forbidden AI tech heretics. Open war, "escalated on their end". [GF] Aeria chat
- **Mimic portraits:** there is an `uaf_ai_black_sorceress_mimic_ghost` graphic. [GF] `settings.json`

## 6. Threats

- **Mimics** (faction `uaf_mimic`, hostile to everyone, relationship −1): entities that "accurately replicate technology and organisms indistinguishable from the originals". They appeared as ghost copies of the wrecked **UAFS Mamiya** and its escorts in the **Flashpoint Corridor** (north outer ring of Caeli). An information blackout is in force. [GF] Lingering Echoes
- **Abyssal Shore**, beyond (west of) the Caeli system: new "threats" come from there (Naggy). [GF]
- **Remnants**, **Luddic Path** (Lanun cell), **Kanta's pirates**, **Los Scrappers**. [GF]

## 7. Diplomacy as the Queen tells it ([GF] `UAFQueenChatResponseWelcoming`)

- **Hegemony:** cold war, with exchanges of fire but no full war.
- **Iron Shell:** diplomatic middleman and peacekeeper. Aeria wants to meet **Kim Quy**.
- **Tri-Tachyon:** see the Battle of Aurora above. "The most dangerous threat to our existence."
- **Sindrian Diktat:** a joke about the "Gas Station Manager" title.
- **Persean League:** "There lies a puppet master".
- **Independents:** welcome.
- **Luddics:** open war.
- **Pirates:** she wonders about offering them a way out.
- A tip says only **Scalartech** and **Iron Shell** have officially (discreetly) friendly comms.

Relationship tables are in [02-factions.md](02-factions.md).

## 8. Culture

- **Pastries and the Interdimensional Confectionery:**
  - Choco lava cake is the national comfort food and nostalgia for Aurora.
  - Chocolate donuts and the pretzel & croissant box carry "a cute cartoonistic rendition of Aeria's smile".
  - The **Queen's Gambit** vanilla ice cream is named after the queen. It marked the Favonius Resort opening and doesn't melt in the sun.
  - Vanilla is "the queen's favorite flavour".

  [GF] commodities, tips
- **Language and terms:**
  - Malay/Indonesian loanwords: Permaisuri (queen consort), Perwira (officer), Pengawas (supervisor), Keris, Parang, Taufan, Ribut, Seniraja.
  - Japanese names: Nakiha, Inazuma, Akatsuzuma, Reisen, Sunami.
  - "rhean" is an unexplained term of address Yimie uses.
  - "TriPad" is the player's device.
  - "Fair seas" is a farewell.

  [GF]
- Music: "It is necessary for the UAF musics to sound different... This is about the Queen and her story". The anthem/theme is **"Queen's Hope"**. [GF] tips, `UAFKeycardPersonInfo`
- **Calendar:** the comic-fiesta mission is dated "195.12.21". "Sgt Clotter, Cycle 206". Auroran crates are dated by "the Auroran's own dating system", older than the Federation's arrival in the Sector (an unexplained mystery). [GF] `mission_text.txt`, tips, `UafCraesPasswordDontHavePassword`

## 9. Developer framing (meta, kept because it bears on canon status)

- The in-game end of the "sandbox campaign playtest" note (Solvernia recruitment): "The primary story elements are not included yet ... Most of the stuff ... such as character and ship unlocks are likely to be changed in the future." [GF] `UAFSolvyHirePostCG`
- Several end-game ship offers are marked "OOC // Temporary end-game ship purchase offer ... will be removed when the mod's campaign is ready" (Solvernia, Novaeria, Cherry Vanguard). [GF]
- Tip: "development hell for at least 7 years ... halted thrice ... multiple remakes ... This will be the last hurrah." Another tip: "There is more lores written in the tips than on the faction itself." [GF]
- Dev (2022): "The mod's primary goal is to world build around the queen". [WEB-F1]
- Final comment row in `rules.csv`: "#The queen spreads her wings towards home." [GF]
