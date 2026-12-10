# Factions

There are five factions defined by the mod, plus the Sector factions it touches. Lore descriptions are in [01-lore-overview.md](01-lore-overview.md). This page holds the configuration facts and relationship numbers, which disagree between files.

## Summary

| ID | Display name | Ship prefix | Role | Source |
|---|---|---|---|---|
| `uaf` | Auroran Federation / United Aurora Federation | UAFS | Main faction; playable and a starting faction in Nexerelin (“WIP / Easy”) | [GF] `uaf.faction`, `exerelinFactionConfig/uaf.json` |
| `uaf_november` | Auroran November Royal Navy | UAFNV | Queen's guard fleet. Not playable. Nexerelin HQ-response faction for UAF (`factionIdForHqResponse`) | [GF] |
| `uaf_automata` | Auroran Automata Expeditionary Division | UAFX | Neuko AI navy under AER-1A / Empress. Not playable. Nexerelin morality “amoral” | [GF] |
| `uaf_mimic` | Auroran Federation (same display name as UAF) | UAFS | Hostile copies of Auroran fleets (Mimic bounties, Lingering Echoes). Starting relation −1 with UAF | [GF] `uaf_mimic.faction`, `starting_relationships.csv` |
| `player` (override) | — | — | `player.faction` override shipped by the mod (adds UAF portraits/ranks for the player) | [GF] |

Faction colour for all four: RGB 0,165,255.

Nexerelin start tooltip: “The Permaisuri's wishes must survive the onslaught of the Starsector at all cost. We must see through to the end, no matter how grim it might be.”

Developer comment inside `uaf.json`: “no one likes us really for what we are, its already proven by how the sector reacted to our arrival in-game or out there. I wonder if anyone will ever approach us and be the first to be allies?” Another comment there: “We prefer to sell bakery products, for now.” (on colony expedition chance 0.05).

## Starting relationships (two files disagree)

| Faction | `config/starting_relationships.csv` | Nexerelin `uaf.json` `startRelationships` |
|---|---|---|
| independent | +0.25 | +0.55 |
| player | 0 | −0.15 |
| pirates | −0.65 | −0.50 |
| hegemony | −0.70 | −0.45 |
| luddic_church | −0.40 | −0.45 |
| luddic_path | −1.0 | −0.45 |
| persean | −0.35 | −0.45 |
| tritachyon | −0.40 | −0.45 |
| sindrian_diktat | −0.95 | −0.45 |
| uaf_mimic | −1 | — |
| scalartech | — | +0.30 |
| others (mod factions) | — | see the verbatim config below (e.g. Iron Shell −0.25, Tahlan Legio −1.0, Blade Breakers −1.0, XLU −0.8, legionarry +0.25, batavia +0.25, default −0.25) |

Lore statements on relations:
- Hegemony: "Officially speaking, the United Aurora Federation and the Hegemony are in a state of cold war" (the Permaisuri's chat options). The Iron Shell is described as "the diplomatic middleman between our two nations", and Aeria wants to meet Kim Quy. Other polities (Tri-Tachyon, Luddics, Persean League, Diktat) each have their own answer in the same Aeria dialogue; see [dialogue/rules-transcript.md](dialogue/rules-transcript.md). [GF] rules.csv
- Scalartech and Iron Shell are the only factions with official, discreet friendly communications. [GF] tips

Nexerelin alignments for UAF: militarist 0.2, diplomatic 1.0, corporate 0.35, technocratic 0.3. Traits: pacifist, stalwart, helps_allies, likes_ai, lowprofile, neutralist.

## Disabled / commented-out entries in faction files

These hulls and wings are commented out (`#`) in the faction files. They exist in the mod but the faction does not field them by default. Most are the Automata (SP) line, which moved to `uaf_automata`.

- `uaf.faction`: `uaf_ai_ship_bp`, `uaf_automata_rare_bp`, `uaf_ai_rillaru`, `uaf_ai_exoria`, `uaf_ai_perwira`, `uaf_ai_nakiha`, `uaf_ai_vaharagiri`, `uaf_ai_akatsuzuma`, `uaf_cy_sentry`, `uaf_ai_rama_corvette`, `uaf_ai_neuxoria`, `uaf_ai_lillaru`, `uaf_ai_maisya`, `uaf_ai_vachasya`, `uaf_wing_ai_menascar_ii`, `uaf_wing_ai_petunia`, `uaf_wing_ai_veronica`, `uaf_wing_ai_puterisaya`, `uaf_wing_ai_puterakamu`, `uaf_wing_ai_rosea`, `uaf_wing_ai_parang`, `uaf_wing_ai_exoscar_ii`, `uaf_wing_ai_nekonyan`, `uaf_wing_ai_revere`, `uaf_wing_ai_naga`
- `uaf_automata.faction`: (none)
- `uaf_mimic.faction`: (none)
- `uaf_november.faction`: `uaf_wing_m_hyacinth_ii`, `uaf_wing_ai_menascar_ii`, `uaf_wing_m_pengawas`, `uaf_wing_ai_petunia`, `uaf_wing_m_hyacinth`, `uaf_wing_m_noversky`, `uaf_wing_ai_veronica`, `uaf_wing_ai_puterisaya`, `uaf_wing_ai_puterakamu`, `uaf_wing_ai_rosea`, `uaf_wing_ai_parang`, `uaf_wing_ai_exoscar_ii`, `uaf_wing_ai_nekonyan`, `uaf_wing_ai_revere`, `uaf_wing_ai_naga`, `uaf_wing_m_sakurai`, `uaf_wing_m_hibiscus`, `uaf_wing_m_exoscar`, `uaf_wing_m_keris`, `uaf_wing_m_superaria`, `uaf_wing_m_aria`, `uaf_wing_m_forlorn`

## Parsed faction files and verbatim Nexerelin configs

### `uaf` — United Aurora Federation (`data/world/factions/uaf.faction`)

- **displayName:** `Auroran Federation`
- **displayNameWithArticle:** `the Aurora Federation`
- **entityNamePrefix:** `Auroran`
- **personNamePrefix:** `Auroran`
- **shipNamePrefix:** `UAFS`
- **color:** `[0, 165, 255, 255]`
- **logo:** `graphics/faction/flags/uaf_auroran_main_flag.png`
- **crest:** `graphics/faction/flags/uaf_auroran_main_crest.png`
- **showInIntelTab:** `True`
- **knownShips:** tags `['uaf_ship_bp', 'uaf_m_ship_bp', 'uaf_standard_rare_bp', 'uaf_military_rare_bp']`; ids: `uaf_exoria`, `uaf_minoria`, `uaf_m_minoria`, `uaf_novayu`, `uaf_m_perwira`, `uaf_nakiha`, `uaf_m_nakiha`, `uaf_inazuma`, `uaf_m_inazuma`, `uaf_m_seiichi`, `uaf_akatsuzuma`, `uaf_lovela`, `uaf_m_lovela`, `uaf_sunami_prototype`, `uaf_lyora_prototype`, `uaf_m_sentry`, `uaf_rama_corvette`, `uaf_m_nebula_bravo`, `uaf_m_perwira`, `uaf_rillaru`, `uaf_lillaru`, `uaf_seniraja`, `uaf_m_seniraja`, `uaf_shinoria`, `uaf_m_shinoria`, `uaf_reisen`, `uaf_m_reisen`, `uaf_m_zepporia`, `uaf_m_machi_apa`, `uaf_sekai_s`, `uaf_wo_m`, `uaf_tsutsumu_l`, `uaf_osela_suv`, `uaf_junyo_delta`, `uaf_miyo_juliet`, `uaf_supolev_alpha`, `uaf_eyeseau`, `uaf_purcellyra`, `uaf_m_fusoreina`, `uaf_scinaut_suv`, `uaf_osela_suv`, `uaf_straffia`, `uaf_moraffia`, `uaf_moraffia_ii`, `uaf_m_seiichi_kai`
- **knownFighters:** tags `['uaf_fighter_bp']`; ids: `uaf_wing_m_hyacinth_ii`, `uaf_wing_m_pengawas`, `uaf_wing_m_hyacinth`, `uaf_wing_m_noversky`, `uaf_wing_m_sakurai`, `uaf_wing_m_hibiscus`, `uaf_wing_m_exoscar`, `uaf_wing_m_keris`, `uaf_wing_m_superaria`, `uaf_wing_m_aria`, `uaf_wing_m_forlorn`
- **knownWeapons:** tags `['uaf_weapon_bp', 'uaf_missile_package', 'uaf_weapon_pd', 'uaf_weapon_cannon', 'uaf_weapon_rg', 'uaf_weapon_ms', 'uaf_weapon_rocket']`; ids: `uaf_hikone_quad`, `uaf_ivory`, `uaf_ivory_triple`, `uaf_medlav_dual`, `uaf_medlav_quad`, `uaf_claris_cn`, `uaf_yokata_155_cn`, `uaf_shimata_155_cn`, `uaf_shimata_300_cn`, `uaf_cantata_cn`, `uaf_pd_reina_ii`, `uaf_pd_reina`, `uaf_deco_mg`, `uaf_weiss_flk`, `uaf_weiss_ii_flk`, `uaf_weiss_iii_flk`, `uaf_phenex_lrg`, `uaf_cyrexa`, `uaf_cyrexa_triple`, `uaf_herexa`, `uaf_herexa_triple`, `uaf_hikone_ii_quad`, `uaf_triyia_pdx`, `uaf_tona_i`, `uaf_tona_ii`, `uaf_tona_iii`, `uaf_downstream_xlc`, `uaf_rhythm_base_triple`, `uaf_rhythm_l_lrm`, `uaf_selemene_m_mrm`, `uaf_selemene_s_mrm`, `uaf_selemene_l_mrm`, `uaf_exoscar_torpedo_base`, `uaf_exoscar_torpedo_base_shield`, `uaf_exoscar_torpedo_med`, `uaf_exoscar_torpedo_large`, `uaf_vocal_s_srm`, `uaf_vocal_m_srm`, `uaf_vocal_l_srm`, `uaf_typhoon_l_sasm`, `uaf_typhoon_s_sasm`, `uaf_clemente_base`, `uaf_clemente_s_mrm_double`, `uaf_minibreve_tnt_s`, `uaf_minibreve_tnt_m`, `uaf_semibreve_base`, `uaf_amazoch_light_asrm_dual`, `uaf_amazoch_l_rack`, `uaf_amazoch_s_asrm_single`, `uaf_chorus_l_amm`, `uaf_chorus_m_amm`, `uaf_chorus_s_amm`, `uaf_minirest_asm_l`, `uaf_merupaka_epd`, `uaf_merupaka_ii_epd`, `uaf_catun_ii_erg`, `uaf_catun_iii_erg`, `uaf_edge_type_i`, `uaf_edge_type_ii`, `uaf_edge_type_iii`, `uaf_kanshee_sxc`, `uaf_kanshee_ii_sxc`, `uaf_cyrexa_ii_sxc`, `uaf_cyrexa_ii_d_sxc`, `uaf_penulisa_acx`, `uaf_swaras_m_mlrs`, `uaf_swaras_l_mlrs`, `uaf_clarinet_mirv_small`, `uaf_clarinet_mirv_medium`, `uaf_clarinet_mirv_large`, `uaf_oboe_mirv_small`, `uaf_oboe_mirv_medium`, `uaf_oboe_mirv_large`
- **priorityShips:** tags `[]`; ids: 
- **hullFrequency:** `{"tags": {"uaf_ship_bp": 1, "uaf_m_ship_bp": 0.5, "uaf_standard_rare_bp": 0.55, "uaf_military_rare_bp": 0.45}, "hulls": {"uaf_rama_corvette": 2, "uaf_nakiha": 2, "uaf_novayu": 1, "uaf_lovela": 1, "uaf_rillaru": 0.5, "uaf_lillaru": 0.75, "uaf_seniraja": 0.75, "uaf_inazuma": 0.8, "uaf_akatsuzuma": 0.8, "uaf_reisen": 0.5, "uaf_m_reisen": 0.2, "uaf_m_zepporia": 0.5}}`
- **music:** `{"theme": "narumi_60", "market_neutral": "narumi_market_neutral", "market_hostile": "narumi_market_hostile", "market_friendly": "narumi_market_friendly", "encounter_neutral": "narumi_encounter_neutral", "encounter_hostile": "narumi_encounter_hostile", "encounter_friendly": "narumi_encounter_friendly"}`
- **illegalCommodities:** `["organs"]`
- **fleetTypeNames:** `{"trade": "Inter-Commerce Fleet", "tradeLiner": "Interchange Convoy", "tradeSmuggler": "Fencer", "smallTrader": "Trader", "patrolSmall": "Light Defense Squadron", "patrolMedium": "Medium Defense Fleet", "patrolLarge": "Heavy Defense Armada", "inspectionFleet": "Interdiction Fleet", "taskForce": "Royal Battle Group", "scavengerSmall": "Recovery Squadron", "scavengerMedium": "Requisition Fleet", "scavengerHeavy": "Exploration Armada", "foodReliefFleet": "UAF Provision Relief Fleet", "mercScout": "Concoffinate Mercenaries", "mercBountyHunter": "Domain Hunters", "mercPrivateer": "Partisans", "mercPatrol": "Servicers", "mercArmada": "Royal Vultures", "battlestation": "Defense Citadel"}`
- **shipNameSources:** `{"UAF": 1}`
- **names:** `{"modern": 1}`
- **ranks:** `{"ranks": {"spaceCommander": {"name": "Admiral"}, "queenRank": {"name": "Queen of Yuria"}, "roboQueenRank": {"name": "Artificial Queen"}, "evaOfficial": {"name": "Auroran Administrator"}, "tiltedDagger": {"name": "Auroran Pilot"}, "uafRearAdmiral": {"name": "Rear Admiral"}}, "posts": {"baseFleetCommander": {"name": "Fleet Admiral"}, "queenRank": {"name": "Queen of Yuria"}, "roboQueenRank": {"name": "Artificial Administrator"}, "evaOfficial": {"name": "UAF Administrator"}, "tiltedDagger": {"name": "UAF Pilot"}}}`
- **custom:** `{"allowsTransponderOffTrade": true, "postsNoBounties": true, "offersCommissions": false, "engagesInHostilities": true, "buysAICores": true, "AICoreValueMult": 1.5, "AICoreRepMult": 2.5, "buysSurveyData": true, "hostilityImpactOnGrowth": true, "caresAboutAtrocities": true, "punitiveExpeditionData": {"vsCompetitors": true, "vsFreePort": false, "canBombard": false, "territorial": true}, "simulatorData": {"showInSimulator": true}}`
- **portraits:** standard_male: 50 files; standard_female: 91 files
  - non-generic portraits in pool: `uaf_xp_ruslee_128.png`, `uaf_xp_dns_128.png`, `uaf_baron_dlc_128.png`, `uaf_aurora_128.png`, `uaf_robo1_128.png`, `uaf_robo2_128.png`, `uaf_robo4_128.png`, `uaf_robo5_128.png`, `uaf_robo6_128.png`, `uaf_robo_princess_1_128.png`

### `uaf_automata` — Auroran Automata Expeditionary Division (`data/world/factions/uaf_automata.faction`)

- **displayName:** `Auroran Automata Expeditionary Division`
- **displayNameWithArticle:** `Auroran Automata Expeditionary Division`
- **entityNamePrefix:** `Auto-Auroran`
- **personNamePrefix:** `Auto-Auroran`
- **shipNamePrefix:** `UAFX`
- **color:** `[0, 165, 255, 255]`
- **logo:** `graphics/faction/flags/uaf_automata_flag.png`
- **crest:** `graphics/faction/flags/uaf_automata_crest.png`
- **showInIntelTab:** `False`
- **knownShips:** tags `['uaf_ai_ship_bp', 'uaf_automata_rare_bp']`; ids: `uaf_ai_minoria`, `uaf_ai_exoria`, `uaf_ai_nakiha`, `uaf_ai_perwira`, `uaf_ai_vaharagiri`, `uaf_ai_akatsuzuma`, `uaf_ai_rama_corvette`, `uaf_ai_neuxoria`, `uaf_ai_lillaru`, `uaf_ai_maisya`, `uaf_ai_rillaru`, `uaf_ai_vachasya`
- **knownFighters:** tags `['uaf_fighter_bp']`; ids: `uaf_wing_ai_menascar_ii`, `uaf_wing_ai_petunia`, `uaf_wing_ai_veronica`, `uaf_wing_ai_puterisaya`, `uaf_wing_ai_puterakamu`, `uaf_wing_ai_rosea`, `uaf_wing_ai_parang`, `uaf_wing_ai_exoscar_ii`, `uaf_wing_ai_nekonyan`, `uaf_wing_ai_revere`, `uaf_wing_ai_naga`
- **knownWeapons:** tags `['uaf_weapon_bp', 'uaf_missile_package', 'uaf_weapon_pd', 'uaf_weapon_cannon', 'uaf_weapon_rg', 'uaf_weapon_ms', 'uaf_weapon_rocket']`; ids: `uaf_hikone_quad`, `uaf_ivory`, `uaf_ivory_triple`, `uaf_medlav_dual`, `uaf_medlav_quad`, `uaf_claris_cn`, `uaf_yokata_155_cn`, `uaf_shimata_155_cn`, `uaf_cantata_cn`, `uaf_pd_reina_ii`, `uaf_pd_reina`, `uaf_deco_mg`, `uaf_weiss_flk`, `uaf_weiss_ii_flk`, `uaf_weiss_iii_flk`, `uaf_phenex_lrg`, `uaf_cyrexa`, `uaf_cyrexa_triple`, `uaf_herexa`, `uaf_herexa_triple`, `uaf_hikone_ii_quad`, `uaf_triyia_pdx`, `uaf_tona_i`, `uaf_tona_ii`, `uaf_tona_iii`, `uaf_downstream_xlc`, `uaf_rhythm_base_triple`, `uaf_rhythm_l_lrm`, `uaf_selemene_m_mrm`, `uaf_selemene_s_mrm`, `uaf_selemene_l_mrm`, `uaf_exoscar_torpedo_base`, `uaf_exoscar_torpedo_base_shield`, `uaf_exoscar_torpedo_med`, `uaf_exoscar_torpedo_large`, `uaf_vocal_s_srm`, `uaf_vocal_m_srm`, `uaf_vocal_l_srm`, `uaf_typhoon_l_sasm`, `uaf_typhoon_s_sasm`, `uaf_clemente_base`, `uaf_clemente_s_mrm_double`, `uaf_minibreve_tnt_s`, `uaf_minibreve_tnt_m`, `uaf_semibreve_base`, `uaf_amazoch_light_asrm_dual`, `uaf_amazoch_l_rack`, `uaf_amazoch_s_asrm_single`, `uaf_chorus_l_amm`, `uaf_chorus_m_amm`, `uaf_chorus_s_amm`, `uaf_minirest_asm_l`, `uaf_merupaka_epd`, `uaf_catun_ii_erg`, `uaf_catun_iii_erg`, `uaf_edge_type_i`, `uaf_edge_type_ii`, `uaf_edge_type_iii`, `uaf_kanshee_sxc`, `uaf_kanshee_ii_sxc`, `uaf_cyrexa_ii_sxc`, `uaf_cyrexa_ii_d_sxc`, `uaf_penulisa_acx`, `uaf_swaras_m_mlrs`, `uaf_swaras_l_mlrs`, `uaf_clarinet_mirv_small`, `uaf_clarinet_mirv_medium`, `uaf_clarinet_mirv_large`, `uaf_oboe_mirv_small`, `uaf_oboe_mirv_medium`, `uaf_oboe_mirv_large`, `uaf_axia_type_i`, `uaf_axia_type_ii`, `uaf_axia_type_iii`
- **priorityShips:** tags `[]`; ids: 
- **hullFrequency:** `{"tags": {"uaf_ai_ship_bp": 0.8, "uaf_automata_rare_bp": 0.6}, "hulls": {}}`
- **music:** `{"theme": "narumi_60", "market_neutral": "narumi_market_neutral", "market_hostile": "narumi_market_hostile", "market_friendly": "narumi_market_friendly", "encounter_neutral": "automata_encounter_theme", "encounter_hostile": "automata_encounter_theme", "encounter_friendly": "automata_encounter_theme"}`
- **illegalCommodities:** `["organs"]`
- **fleetTypeNames:** `{"patrolSmall": "Auroran Spec Ops Auto-Squadron", "patrolMedium": "Auroran Spec Ops Auto-Fleet", "patrolLarge": "Auroran Spec Ops Auto-Armada", "scavengerSmall": "Auroran Exploration Auto-Squadron", "scavengerMedium": "Auroran Exploration Auto-Fleet", "scavengerHeavy": "Auroran Exploration Auto-Armada", "inspectionFleet": "Auroran Interdiction Auto-Fleet", "taskForce": "Auroran Black Ops Auto-Armada"}`
- **shipNameSources:** `{"UAF": 1}`
- **names:** `{"modern": 1}`
- **ranks:** `{"ranks": {"spaceCommander": {"name": "Admiral"}, "queenRank": {"name": "The Queen of Yuria"}, "roboQueenRank": {"name": "Artificial Administrator"}, "evaOfficial": {"name": "UAF Administrator"}}, "posts": {"queenRank": {"name": "The Queen of Yuria"}, "roboQueenRank": {"name": "Artificial Administrator"}, "evaOfficial": {"name": "UAF Administrator"}}}`
- **custom:** `{"allowsTransponderOffTrade": true, "postsNoBounties": true, "offersCommissions": true, "engagesInHostilities": true, "buysAICores": true, "AICoreValueMult": 1, "AICoreRepMult": 1, "buysSurveyData": true, "hostilityImpactOnGrowth": true, "caresAboutAtrocities": true, "punitiveExpeditionData": {"vsCompetitors": true, "vsFreePort": false, "canBombard": false, "territorial": true}, "simulatorData": {"showInSimulator": true}}`
- **portraits:** standard_male: 7 files; standard_female: 7 files
  - non-generic portraits in pool: `uaf_robo1_128.png`, `uaf_robo2_128.png`, `uaf_robo4_128.png`, `uaf_robo5_128.png`, `uaf_robo6_128.png`, `uaf_robo7_128.png`, `uaf_narumi_128.png`, `uaf_robo1_128.png`, `uaf_robo2_128.png`, `uaf_robo4_128.png`, `uaf_robo5_128.png`, `uaf_robo6_128.png`, `uaf_robo7_128.png`, `uaf_narumi_128.png`

### `uaf_mimic` — United Aurora Federation (`data/world/factions/uaf_mimic.faction`)

- **displayName:** `Auroran Federation`
- **displayNameWithArticle:** `the Aurora Federation`
- **entityNamePrefix:** `Auroran`
- **personNamePrefix:** `Auroran`
- **shipNamePrefix:** `UAFS`
- **color:** `[0, 165, 255, 255]`
- **logo:** `graphics/faction/flags/uaf_auroran_main_flag.png`
- **crest:** `graphics/faction/flags/uaf_auroran_main_crest.png`
- **showInIntelTab:** `False`
- **knownShips:** tags `['uaf_ship_bp', 'uaf_m_ship_bp', 'uaf_standard_rare_bp', 'uaf_military_rare_bp']`; ids: `uaf_exoria`, `uaf_minoria`, `uaf_m_minoria`, `uaf_novayu`, `uaf_m_perwira`, `uaf_nakiha`, `uaf_m_nakiha`, `uaf_inazuma`, `uaf_m_inazuma`, `uaf_m_seiichi`, `uaf_akatsuzuma`, `uaf_lovela`, `uaf_m_lovela`, `uaf_sunami_prototype`, `uaf_lyora_prototype`, `uaf_cy_sentry`, `uaf_m_sentry`, `uaf_rama_corvette`, `uaf_m_nebula_bravo`, `uaf_m_perwira`, `uaf_rillaru`, `uaf_lillaru`, `uaf_seniraja`, `uaf_m_seniraja`, `uaf_shinoria`, `uaf_m_shinoria`, `uaf_reisen`, `uaf_m_reisen`, `uaf_m_zepporia`, `uaf_junyo_delta`, `uaf_miyo_juliet`, `uaf_supolev_alpha`, `uaf_eyeseau`, `uaf_purcellyra`, `uaf_m_fusoreina`, `uaf_scinaut_suv`, `uaf_osela_suv`
- **knownFighters:** tags `['uaf_fighter_bp']`; ids: 
- **knownWeapons:** tags `['uaf_weapon_bp', 'uaf_missile_package', 'uaf_weapon_pd', 'uaf_weapon_cannon', 'uaf_weapon_rg', 'uaf_weapon_ms', 'uaf_weapon_rocket']`; ids: `uaf_hikone_quad`, `uaf_ivory`, `uaf_ivory_triple`, `uaf_medlav_dual`, `uaf_medlav_quad`, `uaf_claris_cn`, `uaf_yokata_155_cn`, `uaf_shimata_155_cn`, `uaf_cantata_cn`, `uaf_pd_reina_ii`, `uaf_pd_reina`, `uaf_deco_mg`, `uaf_weiss_flk`, `uaf_weiss_ii_flk`, `uaf_weiss_iii_flk`, `uaf_phenex_lrg`, `uaf_cyrexa`, `uaf_cyrexa_triple`, `uaf_herexa`, `uaf_herexa_triple`, `uaf_triyia_pdx`, `uaf_tona_i`, `uaf_tona_ii`, `uaf_tona_iii`, `uaf_rhythm_base_triple`, `uaf_rhythm_l_lrm`, `uaf_selemene_m_mrm`, `uaf_selemene_s_mrm`, `uaf_selemene_l_mrm`, `uaf_exoscar_torpedo_base`, `uaf_exoscar_torpedo_base_shield`, `uaf_exoscar_torpedo_med`, `uaf_exoscar_torpedo_large`, `uaf_vocal_s_srm`, `uaf_vocal_m_srm`, `uaf_vocal_l_srm`, `uaf_typhoon_l_sasm`, `uaf_typhoon_s_sasm`, `uaf_clemente_base`, `uaf_clemente_s_mrm_double`, `uaf_minibreve_tnt_s`, `uaf_minibreve_tnt_m`, `uaf_semibreve_base`, `uaf_amazoch_light_asrm_dual`, `uaf_amazoch_l_rack`, `uaf_amazoch_s_asrm_single`, `uaf_chorus_l_amm`, `uaf_chorus_m_amm`, `uaf_chorus_s_amm`, `uaf_minirest_asm_l`, `uaf_merupaka_epd`, `uaf_catun_ii_erg`, `uaf_catun_iii_erg`, `uaf_edge_type_i`, `uaf_edge_type_ii`, `uaf_edge_type_iii`, `uaf_kanshee_sxc`, `uaf_cyrexa_ii_sxc`, `uaf_penulisa_acx`, `uaf_swaras_m_mlrs`, `uaf_swaras_l_mlrs`
- **priorityShips:** tags `[]`; ids: 
- **hullFrequency:** `{"tags": {"uaf_ship_bp": 1, "uaf_m_ship_bp": 0.5, "uaf_standard_rare_bp": 0.55, "uaf_military_rare_bp": 0.45}, "hulls": {"uaf_rama_corvette": 2, "uaf_nakiha": 2, "uaf_novayu": 1, "uaf_lovela": 1, "uaf_rillaru": 0.5, "uaf_lillaru": 0.75, "uaf_seniraja": 0.75, "uaf_inazuma": 0.8, "uaf_akatsuzuma": 0.8, "uaf_reisen": 0.5, "uaf_m_reisen": 0.2, "uaf_m_zepporia": 0.5}}`
- **music:** `{"theme": "narumi_60", "market_neutral": "narumi_market_neutral", "market_hostile": "narumi_market_hostile", "market_friendly": "narumi_market_friendly", "encounter_neutral": "narumi_encounter_neutral", "encounter_hostile": "narumi_encounter_hostile", "encounter_friendly": "narumi_encounter_friendly"}`
- **illegalCommodities:** `["organs"]`
- **fleetTypeNames:** `{"trade": "Inter-Commerce Fleet", "tradeLiner": "Interchange Convoy", "tradeSmuggler": "Fencer", "smallTrader": "Trader", "patrolSmall": "Light Defense Squadron", "patrolMedium": "Medium Defense Fleet", "patrolLarge": "Heavy Defense Armada", "inspectionFleet": "Interdiction Fleet", "taskForce": "Royal Battle Group", "scavengerSmall": "Recovery Squadron", "scavengerMedium": "Requisition Fleet", "scavengerHeavy": "Exploration Armada", "foodReliefFleet": "UAF Provision Relief Fleet", "mercScout": "Concoffinate Mercenaries", "mercBountyHunter": "Domain Hunters", "mercPrivateer": "Partisans", "mercPatrol": "Servicers", "mercArmada": "Royal Vultures", "battlestation": "Defense Citadel"}`
- **shipNameSources:** `{"UAF": 1}`
- **names:** `{"modern": 1}`
- **ranks:** `{"ranks": {"spaceCommander": {"name": "Admiral"}, "queenRank": {"name": "The Queen of Yuria"}, "roboQueenRank": {"name": "Artificial Queen"}, "evaOfficial": {"name": "UAF Administrator"}, "tiltedDagger": {"name": "UAF Pilot"}, "uafRearAdmiral": {"name": "Rear Admiral"}}, "posts": {"baseFleetCommander": {"name": "Fleet Admiral"}, "queenRank": {"name": "The Queen of Yuria"}, "roboQueenRank": {"name": "Artificial Administrator"}, "evaOfficial": {"name": "UAF Administrator"}, "tiltedDagger": {"name": "UAF Pilot"}}}`
- **custom:** `{"allowsTransponderOffTrade": true, "postsNoBounties": true, "offersCommissions": false, "engagesInHostilities": true, "buysAICores": true, "AICoreValueMult": 1.5, "AICoreRepMult": 2.5, "buysSurveyData": true, "hostilityImpactOnGrowth": true, "caresAboutAtrocities": true, "punitiveExpeditionData": {"vsCompetitors": true, "vsFreePort": false, "canBombard": false, "territorial": true}}`
- **portraits:** standard_male: 36 files; standard_female: 77 files
  - non-generic portraits in pool: `uaf_xp_ruslee_128.png`, `uaf_xp_dns_128.png`, `uaf_baron_dlc_128.png`, `uaf_aurora_128.png`, `uaf_robo1_128.png`, `uaf_robo2_128.png`, `uaf_robo4_128.png`, `uaf_robo5_128.png`, `uaf_robo6_128.png`

### `uaf_november` — Auroran November Royal Navy (`data/world/factions/uaf_november.faction`)

- **displayName:** `Auroran November Royal Navy`
- **displayNameWithArticle:** `Auroran November Royal Navy`
- **entityNamePrefix:** `Auroran`
- **personNamePrefix:** `Auroran`
- **shipNamePrefix:** `UAFNV`
- **color:** `[0, 165, 255, 255]`
- **logo:** `graphics/faction/flags/uaf_november_flag.png`
- **crest:** `graphics/faction/flags/uaf_november_crest.png`
- **showInIntelTab:** `False`
- **knownShips:** tags `['uaf_m_ship_bp', 'uaf_military_rare_bp', 'uaf_elite_bp']`; ids: `uaf_supercap_slv_core`, `uaf_m_shinoria`, `uaf_m_minoria`, `uaf_m_seiichi`, `uaf_m_perwira`, `uaf_m_nakiha`, `uaf_m_seniraja`, `uaf_m_inazuma`, `uaf_m_lovela`, `uaf_sunami_prototype`, `uaf_cy_sentry`, `uaf_m_nebula_bravo`, `uaf_m_perwira`, `uaf_m_reisen`, `uaf_m_zepporia`, `uaf_m_machi_apa`, `uaf_eyeseau`, `uaf_purcellyra`, `uaf_m_fusoreina`, `uaf_scinaut_suv`, `uaf_osela_suv`, `uaf_m_seiichi`, `uaf_m_seiichi_kai`
- **knownFighters:** tags `['uaf_fighter_bp']`; ids: 
- **knownWeapons:** tags `['uaf_weapon_bp', 'uaf_missile_package', 'uaf_weapon_pd', 'uaf_weapon_cannon', 'uaf_weapon_rg', 'uaf_weapon_ms', 'uaf_weapon_rocket']`; ids: `uaf_hikone_quad`, `uaf_ivory`, `uaf_ivory_triple`, `uaf_medlav_dual`, `uaf_medlav_quad`, `uaf_claris_cn`, `uaf_yokata_155_cn`, `uaf_shimata_155_cn`, `uaf_cantata_cn`, `uaf_pd_reina_ii`, `uaf_pd_reina`, `uaf_deco_mg`, `uaf_weiss_flk`, `uaf_weiss_ii_flk`, `uaf_weiss_iii_flk`, `uaf_phenex_lrg`, `uaf_cyrexa`, `uaf_cyrexa_triple`, `uaf_herexa`, `uaf_herexa_triple`, `uaf_triyia_pdx`, `uaf_tona_i`, `uaf_tona_ii`, `uaf_tona_iii`, `uaf_hikone_ii_quad`, `uaf_downstream_xlc`, `uaf_rhythm_base_triple`, `uaf_rhythm_l_lrm`, `uaf_selemene_m_mrm`, `uaf_selemene_s_mrm`, `uaf_selemene_l_mrm`, `uaf_exoscar_torpedo_base`, `uaf_exoscar_torpedo_base_shield`, `uaf_exoscar_torpedo_med`, `uaf_exoscar_torpedo_large`, `uaf_vocal_s_srm`, `uaf_vocal_m_srm`, `uaf_vocal_l_srm`, `uaf_typhoon_l_sasm`, `uaf_typhoon_s_sasm`, `uaf_clemente_base`, `uaf_clemente_s_mrm_double`, `uaf_minibreve_tnt_s`, `uaf_minibreve_tnt_m`, `uaf_semibreve_base`, `uaf_amazoch_light_asrm_dual`, `uaf_amazoch_l_rack`, `uaf_amazoch_s_asrm_single`, `uaf_chorus_l_amm`, `uaf_chorus_m_amm`, `uaf_chorus_s_amm`, `uaf_minirest_asm_l`, `uaf_merupaka_epd`, `uaf_catun_ii_erg`, `uaf_catun_iii_erg`, `uaf_edge_type_i`, `uaf_edge_type_ii`, `uaf_edge_type_iii`, `uaf_kanshee_sxc`, `uaf_cyrexa_ii_sxc`, `uaf_penulisa_acx`, `uaf_swaras_m_mlrs`, `uaf_swaras_l_mlrs`, `uaf_clarinet_mirv_small`, `uaf_clarinet_mirv_medium`, `uaf_clarinet_mirv_large`, `uaf_oboe_mirv_small`, `uaf_oboe_mirv_medium`, `uaf_oboe_mirv_large`, `uaf_axia_type_i`, `uaf_axia_type_ii`, `uaf_axia_type_iii`
- **priorityShips:** tags `[]`; ids: 
- **hullFrequency:** `{"tags": {"uaf_ship_bp": 0.3, "uaf_standard_rare_bp": 0.25, "uaf_m_ship_bp": 0.7, "uaf_military_rare_bp": 0.45}, "hulls": {}}`
- **music:** `{"theme": "uaf_narumi_hostile", "market_neutral": "uaf_narumi_hostile", "market_hostile": "uaf_narumi_hostile", "market_friendly": "uaf_narumi_hostile", "encounter_neutral": "uaf_narumi_hostile", "encounter_hostile": "uaf_narumi_hostile", "encounter_friendly": "uaf_narumi_hostile"}`
- **illegalCommodities:** `["organs"]`
- **fleetTypeNames:** `{"patrolSmall": "Auroran November Patrol Squadron", "patrolMedium": "Auroran November Patrol Flotilla", "patrolLarge": "Auroran November Patrol Fleet"}`
- **shipNameSources:** `{"UAF": 1}`
- **names:** `{"modern": 1}`
- **ranks:** `{"ranks": {"spaceCommander": {"name": "Admiral"}, "queenRank": {"name": "The Queen of Yuria"}, "roboQueenRank": {"name": "Artificial Administrator"}, "evaOfficial": {"name": "UAF Administrator"}}, "posts": {"queenRank": {"name": "The Queen of Yuria"}, "roboQueenRank": {"name": "Artificial Administrator"}, "evaOfficial": {"name": "UAF Administrator"}}}`
- **custom:** `{"allowsTransponderOffTrade": true, "postsNoBounties": true, "offersCommissions": true, "engagesInHostilities": true, "buysAICores": true, "AICoreValueMult": 1, "AICoreRepMult": 1, "buysSurveyData": true, "hostilityImpactOnGrowth": true, "caresAboutAtrocities": true, "punitiveExpeditionData": {"vsCompetitors": true, "vsFreePort": false, "canBombard": false, "territorial": true}, "simulatorData": {"showInSimulator": true}}`
- **portraits:** standard_male: 14 files; standard_female: 32 files
  - non-generic portraits in pool: `uaf_aurora_128.png`

### Nexerelin config `uaf.json` (verbatim)

```
{
    "playableFaction":true,
    "corvusCompatible":true,
    "startingFaction":true,
    
    "difficultyString":"WIP / Easy",
    "ngcTooltip":"The Permaisuri's wishes must survive the onslaught of the Starsector at all cost. We must see through to the end, no matter how grim it might be.",
    "rebelFleetSuffix":"Renegades",

    "asteroidMiningFleetName":"Mining Flotilla",
    "gasMiningFleetName":"Gas Mining Flotilla",
    "invasionFleetName":"Invasion Fleet",
    "responseFleetName":"Planetary Defense Fleet ",
    "invasionSupportFleetName":"Support Squadron",
    "defenceFleetName":"Defense Fleet",
	"noSyncRelations":false,
	"noStartingContact":false,

    "invasionFleetSizeMod":0.05,
	"responseFleetSizeMod":0.65,
	"invasionPointMult":0.35,

	"vengeanceFleetSizeMult":3.55,
    "vengeanceLevelNames":["Hunter", "Fanatic", "Revenge"],
    "vengeanceFleetNames":["Hunter-Killer", "Fanatics", "Revengeance"],
    "vengeanceFleetNamesSingle":["a Hunter-Killer Fleet", "a Fanatical Armada", "a Revengeance Squadron"],

    "specialForcesPointMult":1.55,
	"specialForcesSizeMult":1.55,

    "stabilizeCommodities":["food", "hand_weapons", "supplies"],
    "marketSpawnWeight":2,

    #general tip; no one likes us really for what we are, its already proven by how the sector reacted to our arrival in-game or out there. 
    #I wonder if anyone will ever approach us and be the first to be allies?

    "startRelationships":{
        "independent":0.55,
        "player":-0.15,
        "scalartech":0.3,
        "pirates":-0.5,
        "hegemony":-0.45,
        "luddic_church":-0.45,
        "luddic_path":-0.45,
        "persean":-0.45,
        "tritachyon":-0.45,
        "sindrian_diktat":-0.45,
        "diableavionics":-0.65, 
        "magellan_protectorate": -0.4,
		"sylphon":-0.25,
		"tiandong":-0.5,
        "blackrock_driveyards":-0.25,
        "dassault_mikoyan":-0.45,
        "aic":-0.25,
		"brighton":-0.15,
		"hmi":-0.15,
		"interstellarimperium":-0.5,
		"kadur_remnant":-0.25,
		"al_ars":-0.25,
		"ora":-0.25,
		"shadow_industry":-0.25,
        "ironshell":-0.25,
        "apex_design":-0.15,
        "star_federation":-0.15,
        "tahlan_legioinfernalis":-1.00,
        "xlu":-0.8,
        "blade_breakers":-1.00,
        "SCY":-0.45,
        "approlight":0.05,
        "bladeofconviction":-0.05,
        "mayasura":-0.1,
        "mvs": 0.05,
        "legionarry":0.25,
        "batavia":0.25,
        "rebelrats":-0.15,
        "unsc":0.05,
        "default": -0.25
    },

    "morality":"good",
    "alignments":{
        "militarist":0.2,
        "diplomatic":1.0,
        "corporate":0.35,
        "technocratic":0.3
    },
    "diplomacyTraits":["pacifist", "stalwart", "helps_allies", "likes_ai", "lowprofile", "neutralist"],
    
    "freeMarket":true,

    "factionIdForHqResponse":"uaf_november", 

    # chance of the faction being picked to send a colony expedition. Default 0 (disabled)
    "colonyExpeditionChance":0.05,	# We prefer to sell bakery products, for now.
    "colonyTargetValuator":"exerelin.campaign.colony.IndustrialColonyTargetValuator",

    "specialForcesNamerClass":"exerelin.campaign.intel.specialforces.namer.PlanetNamer",
	
	"miningVariantsOrWings":["uaf_scinaut_suv_standard", "uaf_osela_suv_standard"],

    "startShipsSolo":[
        ["uaf_m_nakiha_standard"],
		["uaf_m_rama_corvette_standard"],
        ["uaf_lovela_standard"],
        ["uaf_minoria_standard"],
        ["uaf_m_perwira_standard"],
    ],

    "startShipsCombatSmall":[
        ["uaf_nakiha_standard", "uaf_nakiha_standard", "uaf_rama_corvette_standard"],
        ["uaf_rama_corvette_standard", "uaf_rama_corvette_standard"]
    ],
    "startShipsTradeSmall":[
        ["uaf_supolev_alpha_standard", "uaf_sekai_s_standard", "uaf_nakiha_standard"]
    ],
    "startShipsCarrierSmall":[
        ["uaf_minoria_standard", "uaf_nakiha_standard", "uaf_sekai_s_standard", "uaf_supolev_alpha_standard"],
        ["uaf_exoria_standard", "uaf_nakiha_standard, uaf_sekai_s_standard"],
        ["uaf_shinoria_standard", "uaf_rama_corvette_standard, uaf_supolev_alpha_standard"]
    ],
    "startShipsCarrierLarge":[
        ["uaf_m_zepporia_standard", "uaf_nakiha_standard", "uaf_wo_m_standard"],
        #["uaf_ai_neuxoria_standard", "uaf_lovela_standard", "uaf_miyo_juliet_standard"]
    ],

    "startShipsTradeMedium":[
        ["uaf_miyo_juliet_standard", "uaf_wo_m_standard", "uaf_nakiha_standard", "uaf_nakiha_standard"]
    ],    

    "startShipsCombatLarge":[
        ["uaf_lillaru_standard", "uaf_seniraja_standard", "uaf_nakiha_standard", "uaf_sekai_s_standard", "uaf_supolev_alpha_standard"],
        ["uaf_inazuma_standard", "uaf_akatsuzuma_standard", "uaf_nakiha_standard", "uaf_novayu_standard", "uaf_rama_corvette_standard", "uaf_rama_corvette_standard"]
    ],
    "startShipsTradeLarge":[
        ["uaf_junyo_delta_standard", "uaf_akatsuzuma_standard", "uaf_sekai_s_standard"],
        ["uaf_tsutsumu_l_standard", "uaf_minoria_standard", "uaf_supolev_alpha_standard"]
    ],
    "startShipsExplorerSmall":[
        ["uaf_osela_suv_standard", "uaf_rama_corvette_standard", "uaf_sekai_s_standard"],
        ["uaf_scinaut_suv_standard", "uaf_nakiha_standard", "uaf_supolev_alpha_standard"]
    ],

    "startShipsSuper":[
        ["uaf_m_fusoreina_standard"],
        ["uaf_isenoria_prototype_standard"],
        #["uaf_ai_maisya_standard"],
        #["uaf_ai_roria_esvernia_prototype"],
        ["uaf_hg_lillaru_assault"],
        ["uaf_yrn_persephone_natasya_elite"],
        ["uaf_lyora_prototype_standard"]
    ],

    "startShipsGrandFleet":[
        ["uaf_rillaru_standard"],
        ["uaf_reisen_standard"],
        ["uaf_m_zepporia_standard"],
        #["uaf_ai_neuxoria_standard"]
    ],
    "startSpecialItems":[
        [["uaf_standard_bp", ""]], [["uaf_standard_rare_bp", ""]]
    ],

    "defenceStations":[
        {"ids":["orbitalstation", "battlestation", "starfortress"]},
        {"ids":["orbitalstation_mid", "battlestation_mid", "starfortress_mid"], "weight":0.5},
    ],
    
    "industrySeeds":[
        {"id":"orbitalworks", "mult":0.1},
        {"id":"fuelprod", "mult":0.1},
        {"id":"lightindustry", "mult":0.1},
    ],
    "bonusSeeds":[
        #{"id":"population_upsize", "count":1},
        #{"id":"uaf_servosync_pump", "count":1},
        #{"id":"uaf_dimen_nanoforge", "count":1},
        #{"id":"uaf_modular_purrifier", "count":1},
    ],
}
}

```

### Nexerelin config `uaf_automata.json` (verbatim)

```
{
    "playableFaction":false,
    "startingFaction":false,
    "corvusCompatible":true,
    "spawnAsFactionId":"uaf",
    "rebelFleetSuffix":"Corruptives",
    "startRelationships":{ "uaf":1 },

    "invasionFleetName":"Invasion Auto-Fleet",
    "responseFleetName":"Auroran Defense Auto-Fleet",
    "invasionSupportFleetName":"Support Auto-Squadron",
    "defenceFleetName":"Defense Auto-Fleet",
    
    "morality":"amoral"
}
```

### Nexerelin config `uaf_november.json` (verbatim)

```
{
    "playableFaction":false,
    "startingFaction":false,
    "corvusCompatible":true,
    "spawnAsFactionId":"uaf",
    "rebelFleetSuffix":"Turncoats",
    "startRelationships":{ "uaf":1 },

    "invasionFleetName":"Auroran Invasion Royal Fleet",
    "responseFleetName":"Auroran Defense Royal Fleet",
    "invasionSupportFleetName":"Auroran Support Royal Squadron",
    "defenceFleetName":"Defense Royal Fleet",

    "morality":"good"
}
```

