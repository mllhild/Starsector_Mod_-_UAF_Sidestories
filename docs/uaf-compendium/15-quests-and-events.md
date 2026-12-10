# Quests, missions, events and unlocks

Sources:
- `data/campaign/rules.csv` (1,758 rows) **[GF-rules]**
- `person_missions.csv`, `bar_events.csv` and `data/missions/` **[GF]**
- The user's save **[SAVE]**
- Web guides **[WEB-R1]** (Reddit guide part 1, 2024-04-02) and **[WEB-R3]** (part 3, 2024-12-25)

Mission logic lives in the jar, so steps and rewards below come from dialogue text. The full dialogue is in [dialogue/rules-transcript.md](dialogue/rules-transcript.md).

## Registered missions [GF person_missions.csv / bar_events.csv / mission_list.csv]

| Mission id | Type | Trigger / issuer (from csv) | Notes |
|---|---|---|---|
| `UAFMimicCustomBounty` | Contact mission (custom bounty) | tags `uaf`, issuer tag `UAFMimicBountyIssuer`, freq 10, timeout 60–120, min rep INHOSPITABLE | Issued by Davos “The Crow” Tamor |
| `UAFTiltedDaggerMission`, `…PartTwo`, `…PartThree` | Story missions | Started from rules | Replaces the deprecated bar event `uaftilteddagger` (still commented out in bar_events.csv) and the old `UAFTiltedDagger` classes in the 2024-06 backup jar |
| `UAFProjectLynxMission` and `…UpgradeOne/Two/Three` | Story and upgrade missions | Started from rules | Icons `uaf_lynx_quest_prestige_1..3` |
| `UAFLingeringEchoesMission` | Story mission | Started from rules | |
| `UAFAlexandraTutorialDeliveryMission` | Delivery | Alexandra | 500 ore + 500 transplutonics |
| `UAFAlexandraDeadDropMission` | Repeatable | tag `uaf_alexandra_missions`, freq 10, timeout 40–90, NEUTRAL | |
| `UAFAlexandraExtractionMission` | Repeatable | freq 20, 30–60, NEUTRAL | |
| `UAFAlexandraSpysatDeploymentMission` | Repeatable | freq 15, 30–60, NEUTRAL | |
| `UAFAlexandraProcurementMission` | Repeatable, **disabled** | commented out | |
| `uaf_crate_bar_event` | Bar event | freq 2 | UAF crate locations |
| `uaf_comic_fiesta_2025_event_mission` | Combat mission (main menu) | — | “Auroran Virtual Field”, date 195.12.21. Lynx simulation with 10× CR and flux, “provide valuable combat data to Dr. Christine Forstner” |

Commission bonus: `data/config/CommissionBonus/TechpriestCommission.csv` maps faction `uaf` to hullmod `CHM_UAF` (for a commission-hullmod mod).

## rules.csv section map

The developer section headers in rules.csv, in file order, give the quest structure. The headers include developer swearing and in-jokes; those are kept as they appear in the transcript.

| Block | Sub-sections |
|---|---|
| Fleet greetings | UAF fleet greeting lines; Nia Auora; Keycard turn-in |
| **Tilted Dagger, Part One: Investigation** | Start at UAF rep 50; Entiaris Marauder fleet; pirate negotiation (500,000 / 250,000 / 700,000 credit checks, Kanta's protection); UAFS Resolution wreck with Mizuki's entrance; timer until Yimie's rescue; at Nur (Mizuki Q&A, 29 rows) |
| **Tilted Dagger, Part Two: Vindication** | Method A raid (cap of about 150 marines); B infiltration; C contact Alexandra; D Nexerelin route; Yimie restrained or left; bridge confrontation; Yimie and Mizuki follow-ups |
| **Tilted Dagger, Part Three: Pursuit (Finale)** | Accept; Lanun (options A, B); visit Yimie or Mizuki (recruit branches); good, failure and bad conclusions; post good ending; raid-route variant |
| **Kitten Business** | Mysterious kitten; maze (left, middle and right paths, “BP Heap”); Nia's hidden building; Lynx upgrades levels one, two and final; final traitor fleet |
| Stand-alone VNSector elements | Roboqueen (Automata logistics), Queen (November market), Alexandra (resonator), snack questions, Nia chat, gifting (Alexandra, Inari, Queen, Roboqueen) |
| Nia access list | Level 1 meeting Alexandra; Level 2 affiliate bakery; Level 3 Monarch's audience; OMNISCAN |
| Commissions (32 rows), missions, Inari conversation | |
| Alexandra | Mining job, join or resign; tutorial; missions; Neoyselif Romeo; Purcellyra and Persephone (flagship, officer, conversation trees Herself / Career / Personal / Hidden / Again); max-rep Cherry Vanguard |
| Favonius | Affiliate; Tourism War Memorial (interior, plaque, mural, **Patreon supporters** wall, offerings); Favonius event; Ice Cream Red Flag event |
| Mei Yu comm channel | Hire; service bay (S-mod, D-mod; keycard or Confectionery Coin payment); Automata Directive Conversion; hidden rewards Nonayen and Nonayen BP |
| Regards / Solvernia | Old Solvy recruitment rules (empty legacy ids); new recruitment (prerequisites, checker, recruitment scene) |
| Max-rep rewards | Queen max rep; Queen max rep 75; Roboqueen max rep (Novaeria); Neuko core exchange |
| Misc. | Keycard rumours and Keycard Person; Sophia unlocking; “Phanex funny thing”; UAF crates; commission; bounty hijacking; KeycardTwo |
| **Lingering Echoes** | Lyora's hidden dialogue; Flashpoint Corridor event; return to New Aurora; Crow at Lunamun; Ziggurat and Radiant reactions; Mimic bounty docket; Black Sorceress cameo (an OLD intercept variant remains) |
| UAF market text; VNSector framework | Final row text: “The queen spreads her wings towards home.” |

## Quest summaries [GF-rules unless tagged]

### Getting started: Nia and the commission
- Visit the Aurora Diplomatic Bureau on Vermilion Station.
- Gifts raise reputation with each character:
  - Nia: 300 choco lava
  - Alexandra: 200, then 500 donuts
  - Aeria: 400 cakes + 200 donuts + 200 pretzels
  - AER-1A: 800 pretzels
  - Inari: 350 pretzels
  - Solvernia: 200 donuts
- [WEB-R1] commission thresholds: Nia rep 40 and UAF rep 75. Nia rep 50 unlocks Stjarna, the affiliate program and the Queen.
- Access levels:
  1. Nur and Alexandra
  2. Favonius affiliate program (pays every 3 months) and the player bakery
  3. Monarch's audience
  - Separately: OMNISCAN activation for the Eyeseau.

### Tilted Dagger (3 parts; recruit Yimie and Mizuki)
1. **Investigation.**
   - Meet Yimie at the Lunamun bar.
   - Find the UAFS Resolution wreck near Entiaris.
   - Pirate negotiation: pay 500k, 250k or 750k (the csv check says 700,000), or bluff with Kanta's protection.
   - Meet Mizuki in the armory, then regroup at Nur in Caeli.
2. **Vindication.**
   - Choose a rescue method: raid (about 150 marines), infiltration, Alexandra's help, or a Nexerelin transfer.
   - The bridge confrontation can kill characters.
3. **Pursuit.**
   - Mizuki's beach house.
   - Luddic Path cell at Lanun; the traitor is Solomon Allison.
   - Hyper Aria prototypes.
   - Good, failure or bad ending.
- Omiko delivers the reward. Alexandra may confiscate or return the Resolution.
- [WEB-R1]: UAF rep 100 needed for Yimie, with a 120-day limit. The Los Scrapyard informant and Lunamun marines are part of the quest.
- Older version: bar event `uaftilteddagger` with `UAFTiltedDaggerBountyIntel` and `WreckageIntel` (2024-06 backup jar), now deprecated.

### Kitten Business / Project LYNX
- Chase Nia's cat (Kaavi / Inna / Ina) through a maze. Along the way you meet Persephone (“28 stab wounds”), Sophia (“Subject 621”, leucotome) and a medalled officer.
- The chase ends at Nia's hidden hangar with the Lynx strikecraft, her abandoned R&D project.
- Upgrades:
  - Upgrade 1.
  - Upgrade 2: Akira Kisaragi at Nova Drive Yards; overload-active flare, “Second Wind”.
  - Final upgrade: the traitor fleet of Theodore Cohen (pirates) in Caeli.
- The name Dr. Christine Forstner (hullmod text, the comic-fiesta mission, the NDY scientist's slip, Cohen) is tied to Nia.
- Older version: `UAFNiaLynxMission` (2024-06 backup jar).
- 0.8 news: “Project LYNX” announced. [WEB-P3]

### Alexandra's line
- Tutorial delivery, then the repeatable missions listed above.
- Rewards: Neoyselif Romeo (combat freighter); the Songbird (former Purcellyra, Persephone's flagship); Persephone's recruitment and conversation tree; at max rep, the Cherry Vanguard (OOC, temporary).
- Also: the mining job (join or resign) and the resonator question.

### Royal rewards
- **Queen:** Solvernia dreadnought (OOC, temporary) at max rep. Aeria Charlotte-class battlecruiser (Rillaru prototype) at rep 75. Access to AER-1A and Automata High Command. The November market requires the Queen's Gambit ice cream.
- **AER-1A:** Novaeria, Roria Esvernia, and a Neuko core exchange.
- **Prices per [WEB-R3]:** Aeria ship at rep 50 for 1M credits + 3 SP; UAFS Royal Spear at rep 100 for 60M; UAFS Roria at AER-1A rep 100 for 1.5M + 3 SP; Novaeria for 60M.
- **2023-09-18 super-capital news:** order Solvernia, Novaeria and Cherry; Solvernia recruitable. [WEB-P]

### Solvernia's recruitment
- Prerequisites, then a 3000-donut recruitment with a CG scene.
- A developer note at the end refers to a sandbox-campaign playtest.
- The old Solvy rules remain as empty ids.

### Mei Yu
- Ice Cream Red Flag event at Favonius, then her comm channel.
- Hire her, or use her service bay: S-mod and D-mod removal for keycards or Confectionery Coins, and Automata↔human crew conversion.
- Hidden reward: the Nonayen and its blueprint. Nonayen post: [WEB-P, 2025-01-24].

### Keycards and the Special Economic Zone
- Keycard rumour bar event (Gabra Sato, Richard Carpenter, Fourth Triton).
- Meet Narumi (NRU-M1). The license costs 200,000 credits.
- Shop contents: [13-keycard-exchange.md](13-keycard-exchange.md).
- [WEB-P, 2024-02-08] teaser: survey data can be traded for keycards.

### Lingering Echoes
- Naggy Na and Lyora at the New November City bar.
- Flashpoint Corridor: ghost of the UAFS Mamiya; Omega Lioness distress call.
- Debrief with Crow and Mantis: “Mimics”, STRACOM/AINTCOM, the Abyssal Shore.
- Ziggurat and Radiant reactions; Caeli Gate logging.
- Black Sorceress cameo: “The Empress finds you interesting”.
- Unlocks the Mimic custom bounty.

### Smaller events
- **UAF crates:** dated by the Auroran calendar, older than the Aurorans' arrival in the Sector (an open mystery).
- **Favonius Tourism War Memorial:** donate 10 supplies; there is a Patreon supporters wall.
- **Favonius event:** free Queen's Gambit ice cream.
- **Sophia unlocking**, the “Phanex funny thing”, and bounty hijacking.
