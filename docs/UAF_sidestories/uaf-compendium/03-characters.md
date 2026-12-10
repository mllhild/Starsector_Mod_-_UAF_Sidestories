# Characters (NPCs)

Named people are created in code (`UAF.jar`), not in data files. The roster below was read from the user's save `save_KuroHild_6457902711960643579` (campaign.xml) and labelled **[SAVE]**. Roles, quotes and story beats come from `data/campaign/rules.csv` **[GF-rules]**, other mod files **[GF]**, or web sources (tags as in [README](README.md)). Nothing is reconciled. Where sources disagree, every version is listed.

## Roster from the save

| Person id | Name in save | Faction | Rank / post id | Portrait | Notes |
|---|---|---|---|---|---|
| `uaf_queen` | Aeria Charlotte | uaf | `uaf_queen_of_yuria` (“Queen of Yuria”) | `uaf_queen.png` | The Permaisuri. Faction description gives the full name as “Aeria Charlotte Yuki”, the third Permaisuri [GF descriptions.csv] |
| `uaf_roboqueen` | AER-1A | uaf | `uaf_artificial_queen` | `uaf_roboqueen.png` | Neuko “artificial queen”, found at Lunamun [WEB-R3] |
| `uaf_niaauroria` | Nia Aurora | uaf | `evaOfficial` | `uaf_nia.png` | Liaison at the Aurora Diplomatic Bureau, Vermilion Station. Gives the commission |
| `uaf_alexandra` | Alexandra Yamato | uaf | `uaf_auroran_administrator` | `uaf_alexandra.png` | Nur Processing Plant. Gives the covert-ops mission line |
| `uaf_mayu` | Mei Yu | uaf | `uaf_researcher` | `uaf_sup_mayu_128.png` | Favonius ice-cream event; service bay; hireable. Coder “Mayu” is in the mod credits |
| `uaf_keycard_lady` | NRU-M1 | uaf | `uaf_keycard_shop_title` | `uaf_narumi_128.png` | “Narumi”. Titles: “Crown Princess Type Neuko”, “Special Economics Zone Gatekeeper”, “Narumi Bar Owner” |
| `uaf_rear_admiral_davos_tamor` | “Vengeful Crow” | uaf | `uaf_rear_admiral` | `uaf_xp_dns_128.png` | Davos “The Crow” Tamor. Gives the Mimic custom bounty; Lingering Echoes debrief |
| `uaf_admiral_alyssa_pyre` | “One Arm Mantis” | uaf | `uaf_admiral` | `uaf_xp_mantis_128.png` | Alyssa Pyre. Lingering Echoes debrief. Has the `uaf_mimic` skill |
| `uaf_capt_solvernia` | Solvernia Aurora | uaf | `uaf_admiral_solvy` (“Honorary Admiral”) | `uaf_sup_solvernia.png` | Nia's daughter (rules). Recruitable for 3000 donuts |
| `uaf_capt_persephone` | Persephone Natasya | uaf | `uaf_vice_admiral` | `uaf_sup_persephone_128.png` | Skills `uaf_queensSongstress`, `uaf_widowsKiss`. Recruited through Alexandra. Called “Persee” on Patreon |
| `uaf_admin_sophia` | Sophia Raasyak | uaf | `uaf_historian` (“Seeker of Knowledge”), post Administrator | `uaf_sup_sophia_128.png` | Skill `uaf_galactic_historian` |
| `uaf_black_sorceress` | RIL/X “Black Sorceress” | uaf_automata | Combat Type Neuko | `uaf_xp_black_sorceress_128.png` | Automata Expeditionary Division. Patreon post “Black Sorceress” (2024-12-16) |
| `uaf_robo_empress` | NOV/AE “Empress” | uaf_automata | Combat Type Neuko | `uaf_empress_128.png` | “The Empress finds you interesting” (Lingering Echoes) |
| `uaf_marysue` | Mary Sue Yi-Su | uaf | spaceCommander / baseFleetCommander | `uaf_sup_maggy_128.png` | Gender stored as MALE in the save |
| `uaf_marty` | Marty D Janai | uaf | spaceCommander / baseFleetCommander | `uaf_sup_marty_128.png` | |
| `uaf_yimie` | Yimie Thompson | uaf | `uaf_pilot_yimie` (“Lieutenant”) | `uaf_yimie.png` | Skill `uaf_aceAggressor`. Tilted Dagger. Sound credit “Yimie” |
| `uaf_mizuki` | “??????” | uaf | `uaf_captain_yamazaki` (“Captain”) | `uaf_mizuki.png` | Mizuki Yamazaki; name hidden until met. Skill `uaf_advancedSupport` |
| `uaf_commodore_lyora` | Lyora | uaf | `uaf_commodore` | `uaf_sup_lyora_128.png` | Lingering Echoes. Lyora was added in 0.74a1 [WEB-P] |
| `uaf_admiral_naggy_na` | Naggy Na | uaf | `uaf_vice_admiral` | `uaf_naggy_128.png` | Lingering Echoes. Skill `uaf_mimic` |
| `uaf_omiko` | Omiko | uaf | — | `uaf_female64_128.png` | Alexandra's liaison; delivers the Tilted Dagger reward |
| `uaf_td_informant` | Shady Informant | independent | — | `uaf_td_informant.png` | Tilted Dagger (Los Scrapyard, per [WEB-R1]) |
| `uaf_lynx_quest_traitor` | Theodore Cohen | pirates | scientist | — | Project LYNX final antagonist |
| `uaf_random_tilted_traitor` | Solomon Allison | luddic_path | — | — | Tilted Dagger traitor (Lanun cell) |
| `uaf_random_tilted_dagger_officer` | Simon Ryan | uaf | groundSergeant | — | Tilted Dagger |
| `uaf_random_scientist_lynx` | Akira Kisaragi | uaf | scientist | — | Nova Drive Yards colleague (LYNX upgrade 2) |
| `uaf_lingering_echoes_mimic_captain` | Athena Conley | uaf | — | — | Mimic captain. Skill `uaf_mimic` |
| `uaf_keycard_store_rumor_npc_a/b/c` | Gabra Sato / Richard Carpenter / Fourth Triton | independent | — | — | Keycard rumour bar event |

Generic or random people in the save at UAF markets: administrators Wednesday Ellis, Valentine Guerra and Clarke Cardenas; Keir Vaughn (mercenary, Favonius); Norton Nelson (Lunamun); Callisto Macleod (Entiaris). These are probably randomly generated. [SAVE]

## Characters in mod files but not in the save

| Name | Where | Notes |
|---|---|---|
| Inari “Masoko” LaFayette | rules.csv (84 mentions), portrait `uaf_inari.png` | Lived on Hem Fayette Station in the Stjarna system. Stjarna was removed in 0.8 [WEB-P3], but her dialogue and gift option (350 pretzels) remain [GF-rules] |
| Dr. Christine Forstner | `hull_mods.csv` (`uaf_lynx_extensive_systems`), rules.csv | Creator of Project LYNX's ECS. Rules text (comic-fiesta mission, the NDY scientist's slip, Cohen) implies this is Nia's real or former name. Unconfirmed |
| Kim Quy | rules.csv (Aeria dialogue) | Iron Shell figure the Permaisuri wants to meet (vanilla/Iron Shell reference) |
| Kaavi / Inna / Ina | rules.csv | Nia's cat. The name changes between rules rows |
| Portrait-only people | `player.faction`, `uaf.faction`, `uaf_mimic.faction` | `uaf_sup_asami`, `uaf_sup_matthew`, `uaf_sup_scarlett`, `uaf_xp_goat`, `uaf_xp_jackal`, `uaf_xp_ruslee`, `uaf_xp_elif`, `uaf_xp_white_sorceress` (portrait file only, used nowhere), `uaf_baron_dlc`, `uaf_aurora_128`. These look like supporter portraits (“sup_”) and expedition officers (“xp_”) |
| Old portraits | `graphics/portraits/Old/` | CY, Cyrille, Laplace, LN, Matthew, MRT, MTY, Naggy, Neuko, Okita, Raven, Reisen, SC, Scarlett. Leftovers from earlier versions |

## Character notes (all versions)

### Aeria Charlotte (Yuki), the Permaisuri
- Third Permaisuri (monarch) of the Federation. [GF descriptions.csv]
- Save rank “Queen of Yuria”. [SAVE]
- Found in New Aurora. [WEB-R3, 2024-12-25]
- Gifts: 400 cakes, 200 donuts and 200 pretzels. At max reputation she offers the Solvernia dreadnought (OOC, temporary) and the Aeria Charlotte-class battlecruiser, a Rillaru prototype, at rep 75. [GF-rules]
- Per [WEB-R3]: the Aeria ship needs rep 50 and costs 1M credits + 3 SP; UAFS Royal Spear needs rep 100 and costs 60M.
- She gates access to AER-1A. The November market requires the “Queen's Gambit” ice cream. [GF-rules]
- Patreon posts: “This is your Queen..” (2025-04-14), “Queen x Prime Minister” (2025-08-14).

### AER-1A (“Robo-Queen”)
- Neuko artificial queen. [SAVE]
- Gift: 800 pretzels. [GF-rules]
- Offers the Novaeria (“Solvernia's twin sister”, OOC), the Roria Esvernia, and a Neuko core exchange. [GF-rules]
- Per [WEB-R3]: UAFS Roria at AER-1A rep 100 for 1.5M + 3 SP; Novaeria for 60M.

### Nia Aurora
- Spelled “Auora”, “Aurora” or “Auroria” depending on the file.
- Liaison and gatekeeper of the commission. Gift: 300 choco lava. [GF-rules]
- Access levels: (1) Nur Processing Plant and Alexandra; (2) Favonius affiliate program and the player bakery; (3) audience with the Monarch; plus OMNISCAN activation for the Eyeseau. [GF-rules]
- [WEB-R1, 2024-04-02]: Nia rep 40 plus UAF 75 for the commission; Nia rep 50 unlocks Stjarna, the affiliate program and the Queen.
- Mother of Solvernia (rules). Former Auroran R&D researcher who built the Lynx. See Christine Forstner above.
- 0.74a1 notes: “Nia less hostile on resign”. [WEB-P]

### Solvernia Aurora
- Honorary Admiral. [SAVE]
- Nia's daughter. “The ship was named after me”: Nia served on the ship. [GF-rules]
- Recruitable for 3000 donuts (a 200-donut gift comes first). [GF-rules]
- She is exempt from the +70 gift cap. [WEB-R3]
- The Steam Workshop text calls her “Solvernia-VII” and the seventh of the name. [WEB-S1, 2024-05-06]
- Patreon story “Solvernia” (2025-01-12) [WEB-P1]; “Solvernia's Last Moment” (2023-03-16); “Lore Accurate Solvernia” (2026-09-22).
- Made recruitable in the 2023-09-18 super-capital update.
- A legacy recruitment section still exists in rules.csv.

### Alexandra Yamato
- Auroran Administrator at Nur. [SAVE] Gift: 200 + 500 donuts.
- Tutorial delivery: 500 ore + 500 transplutonics. Repeatable jobs: dead drop, extraction, spysat, procurement (procurement is disabled).
- Rewards: Neoyselif Romeo, Songbird, Persephone's recruitment, Cherry Vanguard (OOC). [GF-rules]
- In Tilted Dagger she may confiscate or return the UAFS Resolution.

### Persephone Natasya
- Vice Admiral [SAVE]. Some rules text calls her “Rear Admiral”.
- Flagship Songbird, formerly the Purcellyra.
- Recruitment terms: no personal questions, no mention of loved ones, no talk of the Permaisuri. [GF-rules]
- Appears in the LYNX maze (“28 stab wounds”).
- Patreon “Widow's Story” (2024-12-15). Skill `uaf_widowsKiss`.

### Sophia Raasyak
- Historian and administrator. Appears in the LYNX maze (“Subject 621”, leucotome scene). [GF-rules]

### Yimie Thompson and Mizuki Yamazaki
- Tilted Dagger leads. Yimie is met at the Lunamun bar; Mizuki in the armory, and later at her beach house. Both are recruitable at the end. [GF-rules]
- [WEB-R1]: UAF rep 100 is needed for Yimie, with a 120-day limit.

### Davos “The Crow” Tamor and Alyssa “One Arm Mantis” Pyre
- In the Lingering Echoes debrief they explain the “Mimics”, STRACOM/AINTCOM and the Abyssal Shore.
- Crow gives the Mimic custom bounty. [GF-rules]

### Naggy Na and Lyora
- Met at the New November City bar at the start of Lingering Echoes. [GF-rules]

### Mei Yu
- Researcher. Runs the Ice Cream Red Flag event at Favonius.
- Hireable. Runs the service bay: removes S-mods and D-mods for keycards or Confectionery Coins, and converts Automata↔human crew. [GF-rules]
- Hidden reward: the Nonayen and its blueprint. [GF-rules; Patreon 2025-01-24]
- Mei Yu services were announced in the 0.8 news. [WEB-P3]

### NRU-M1 “Narumi”
- Keycard shop and Special Economic Zone gatekeeper. License: 200,000 credits. Runs the “blue lobster mascot” joke. [GF-rules]
- Shop data: [13-keycard-exchange.md](13-keycard-exchange.md). Keycard shop teaser: [WEB-P, 2024-02-08].

### Black Sorceress and the Empress
- Automata Expeditionary Division Combat Type Neukos with special Neuko-core skills. [SAVE]
- Appear at the end of Lingering Echoes. [GF-rules]

### Theodore Cohen
- Rogue scientist who proposed using comatose refugees' brains. Final LYNX antagonist in Caeli. [GF-rules]

Officer skills are listed in [11-skills.md](11-skills.md). Full dialogue is in [dialogue/rules-transcript.md](dialogue/rules-transcript.md).
