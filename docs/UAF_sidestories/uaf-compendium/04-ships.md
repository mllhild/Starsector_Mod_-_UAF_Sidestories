# Ships (hulls)

_Source: installed mod files, UAF v0.8.5b (mod_info.json), game 0.98.5a-RC9. Numbers refreshed from 0.8.5; every changed value is listed in [18-changes-0.8.5b.md](18-changes-0.8.5b.md)._

Every hull row in `data/hulls/ship_data.csv`, in file order. Modules (armor sections, pods) are listed too. Name suffixes used by the mod: `(M)` = Military/“Mk” line, `(SP)` = Automata / Neuko AI-crewed elite (`uaf_ai_*`), `(MP)` = Military Prototype, `(YRN)` = Royal November Fleet unique, `(SE)` = Survey/Exploration, `(CY)` = developer-named, `(IRS)`/`(SBR)` = captured variants. These readings are inferred from names and tags, not stated in the files.

## Summary table

| Name | ID | Size | Designation | Tech | FP | DP | Hull | Armor | Flux | Diss. | OP | Bays | Speed | Defense | System | Value |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| Exoria | uaf_exoria | CRUISER | Carrier | Auroran Tech | 14 | 18 | 5600 | 650 | 6000 | 225 | 120 | 3 | 70 | FRONT | Midway Protocol | 123000 |
| Exoria II (SP) | uaf_ai_exoria | CRUISER | Elite Carrier | Advanced Auroran Tech | 16 | 30 | 7850 | 500 | 7500 | 285 | 145 | 4 | 80 | OMNI | Evasive Flare Command I | 205000 |
| Minoria | uaf_minoria | DESTROYER | Escort Carrier | Auroran Tech | 11 | 12 | 4275 | 370 | 2650 | 200 | 60 | 2 | 85 | FRONT | maneuveringjets | 54500 |
| Minoria II (SP) | uaf_ai_minoria | DESTROYER | Elite Escort Carrier | Advanced Auroran Tech | 14 | 14 | 5150 | 335 | 3275 | 375 | 80 | 1 | 105 | OMNI | Evasive Flare Command II | 115000 |
| Minoria (M) | uaf_m_minoria | DESTROYER | Escort Carrier | Auroran Tech | 13 | 13 | 4655 | 475 | 2950 | 245 | 65 | 1 | 90 | FRONT | Midway Protocol | 75750 |
| Perwira (M) | uaf_m_perwira | FRIGATE | Combat Shuttle | Auroran Tech | 2 | 2 | 910 | 280 | 1600 | 85 | 25 |  | 130 | FRONT | Ship Flare System | 6500 |
| Perwira II (SP) | uaf_ai_perwira | FRIGATE | Elite Stealth Shuttle | Experimental Auroran Tech | 4 | 4 | 1100 | 160 | 1350 | 90 | 30 |  | 140 | OMNI | Targeting Laser System | 9750 |
| Nakiha | uaf_nakiha | FRIGATE | Frigate Leader | Auroran Tech | 5 | 5 | 1850 | 225 | 2000 | 225 | 50 |  | 130 | FRONT | Ship Flare System | 24200 |
| Nakiha II (SP) | uaf_ai_nakiha | FRIGATE | Elite Frigate Leader | Advanced Auroran Tech | 8 | 8 | 1885 | 190 | 2835 | 230 | 39 |  | 120 | OMNI | Royal Maneuvering Jets | 45000 |
| Nakiha (M) | uaf_m_nakiha | FRIGATE | Frigate Leader | Auroran Tech | 8 | 8 | 2000 | 265 | 2955 | 250 | 42 |  | 120 | FRONT | Evasive Maneuvering Jets | 34900 |
| Inazuma | uaf_inazuma | CRUISER | Cruiser | Auroran Tech | 14 | 18 | 8250 | 775 | 10200 | 550 | 145 |  | 70 | FRONT | maneuveringjets | 82500 |
| Inazuma II (M) | uaf_m_inazuma | CRUISER | Cruiser | Auroran Tech | 16 | 26 | 9200 | 975 | 12850 | 625 | 165 |  | 65 | FRONT | ammofeed | 100050 |
| Armor Section (M) | uaf_m_inazuma_left_armor | FRIGATE | Port Armor Section | Experimental Auroran Tech | 0 | 0 | 600 | 1500 | 500 | 200 | 0 |  | 0 | NONE |  | 75000 |
| Armor Section (M) | uaf_m_inazuma_right_armor | FRIGATE | Starboard Armor Section | Experimental Auroran Tech | 0 | 0 | 600 | 1500 | 500 | 200 | 0 |  | 0 | NONE |  | 75000 |
| Akatsuzuma | uaf_akatsuzuma | CRUISER | Light Cruiser | Auroran Tech | 10 | 15 | 6500 | 750 | 6080 | 420 | 135 |  | 90 | FRONT | microburn | 80000 |
| Akatsuzuma II (SP) | uaf_ai_akatsuzuma | CRUISER | Elite Light Cruiser | Advanced Auroran Tech | 11 | 18 | 8715 | 550 | 7000 | 450 | 150 |  | 105 | OMNI | Targeting Laser System | 95000 |
| Lovela | uaf_lovela | FRIGATE | Heavy Frigate | Auroran Tech | 8 | 8 | 2450 | 350 | 2400 | 165 | 55 |  | 120 | FRONT | ammofeed | 26500 |
| Lovela II (M) | uaf_m_lovela | FRIGATE | Heavy Frigate | Auroran Tech | 8 | 8 | 2000 | 255 | 2845 | 180 | 50 |  | 115 | FRONT | Syncore Ballistic Focus | 26500 |
| Armor Section (S) | uaf_m_lovela_left_armor | FRIGATE | Port Armor Section | Experimental Auroran Tech | 0 | 0 | 500 | 600 | 200 | 200 | 0 |  | 0 | NONE |  | 75000 |
| Armor Section (S) | uaf_m_lovela_right_armor | FRIGATE | Starboard Armor Section | Experimental Auroran Tech | 0 | 0 | 500 | 600 | 200 | 200 | 0 |  | 0 | NONE |  | 75000 |
| Lyora (MP) | uaf_lyora_prototype | DESTROYER | Prototype Destroyer | Experimental Auroran Tech | 16 | 16 | 4550 | 550 | 4200 | 280 | 80 |  | 100 | FRONT | Royal Maneuvering Jets | 50000 |
| Pr. Super Nakiha (MP) | uaf_super_nakiha_prototype | DESTROYER | Destroyer Leader | Advanced Auroran Tech | 13 | 18 | 4725 | 510 | 4750 | 310 | 100 |  | 110 | FRONT | Dimensional Drift | 66550 |
| Seiichi (M) | uaf_m_seiichi | DESTROYER | Heavy Destroyer | Auroran Tech | 11 | 12 | 5750 | 600 | 5800 | 300 | 105 |  | 80 | FRONT | Evasive Maneuvering Jets | 50000 |
| Seiichi Kai (M) | uaf_m_seiichi_kai | DESTROYER | Destroyer Leader | Auroran Tech | 15 | 20 | 6250 | 700 | 6550 | 400 | 135 |  | 58 | FRONT | Rapid Burn Drive | 72750 |
| Vaharagiri (SP) | uaf_ai_vaharagiri | DESTROYER | Light Destroyer | Advanced Auroran Tech | 15 | 15 | 4500 | 350 | 4000 | 430 | 105 |  | 88 | OMNI | Concord System | 45000 |
| Vachasya (SP) | uaf_ai_vachasya | DESTROYER | Destroyer Leader | Advanced Auroran Tech | 18 | 18 | 5500 | 400 | 5575 | 460 | 105 |  | 80 | OMNI | Concord System | 85750 |
| Straffia | uaf_straffia | DESTROYER | Drone Destroyer | Auroran Tech | 9 | 11 | 3750 | 265 | 4200 | 250 | 70 |  | 100 | FRONT | Evasive Maneuvering Jets | 45000 |
| Moraffia | uaf_moraffia | DESTROYER | Drone Destroyer | Auroran Tech | 11 | 15 | 5000 | 300 | 4500 | 280 | 100 | 2 | 70 | FRONT | Missile Rack Accelerator | 55000 |
| Moraffia II (SE) | uaf_moraffia_ii | DESTROYER | Exploration Ship | Experimental Auroran Tech | 12 | 16 | 4250 | 350 | 4800 | 300 | 110 | 2 | 65 | FRONT | maneuveringjets | 65000 |
| Sentry (CY/MP) | uaf_cy_sentry | CRUISER | Elite Artillery Cruiser | Experimental Auroran Tech | 16 | 23 | 9400 | 600 | 6000 | 600 | 80 |  | 75 | OMNI | ammofeed | 176000 |
| Sentry (M) | uaf_m_sentry | CRUISER | Artillery Cruiser | Experimental Auroran Tech | 11 | 16 | 8750 | 800 | 7200 | 750 | 65 |  | 60 | FRONT | ammofeed | 155000 |
| Rama | uaf_rama_corvette | FRIGATE | Corvette | Auroran Tech | 4 | 5 | 1350 | 320 | 2250 | 150 | 45 |  | 145 | FRONT | Ship Flare System | 16500 |
| Rama II (SP) | uaf_ai_rama_corvette | FRIGATE | Elite Corvette | Experimental Auroran Tech | 8 | 8 | 1710 | 240 | 2570 | 200 | 44 |  | 110 | OMNI | plasmajets | 55535 |
| Neuxoria II (SP) | uaf_ai_neuxoria | CAPITAL_SHIP | Elite Fleet Supercarrier | Advanced Auroran Tech | 32 | 60 | 18500 | 1300 | 18000 | 900 | 320 | 6 | 48 | OMNI | Offensive Flare Command | 650000 |
| Zepporia III (M) | uaf_m_zepporia | CAPITAL_SHIP | Fleet Supercarrier | Auroran Tech | 28 | 55 | 19850 | 2100 | 21500 | 950 | 360 | 5 | 28 | FRONT | Evasive Flare Command II | 645500 |
| Armor Section (ZS) | uaf_m_zepporia_armor_1 | FRIGATE | Armor Section | Experimental Auroran Tech | 0 | 0 | 700 | 800 | 200 | 200 | 0 |  | 0 | NONE |  | 75000 |
| Armor Section (L) | uaf_m_zepporia_left_armor | FRIGATE | Armor Section | Experimental Auroran Tech | 0 | 0 | 850 | 1100 | 200 | 200 | 0 |  | 0 | NONE |  | 75000 |
| Armor Section (L) | uaf_m_zepporia_right_armor | FRIGATE | Armor Section | Experimental Auroran Tech | 0 | 0 | 850 | 1100 | 200 | 200 | 0 |  | 0 | NONE |  | 75000 |
| Constelyria (SBR) | uaf_sbr_constelyria | CAPITAL_SHIP | Supercarrier | Captured Auroran Tech | 30 | 50 | 14000 | 1500 | 11750 | 1080 | 250 | 5 | 32 | FRONT | recalldevice | 600000 |
| Mooparia (YRN) | uaf_yrn_mooparia | CAPITAL_SHIP | Royal Fleet Supercarrier | Advanced Auroran Tech | 35 | 60 | 18500 | 1750 | 15000 | 850 | 250 | 4 | 35 | OMNI | Offensive Flare Command | 700000 |
| (module) | uaf_yrn_mooparia_module | FRIGATE | Support Deck Section | Advanced Auroran Tech | 0 | 0 | 7000 | 1000 | 10000 | 1250 | 150 | 4 | 0 | NONE | Evasive Flare Command II | 75000 |
| Novayu (M) | uaf_novayu | FRIGATE | Frigate | Auroran Tech | 7 | 7 | 1600 | 325 | 1875 | 170 | 50 |  | 125 | FRONT | Missile Rack Accelerator | 20000 |
| Rillaru | uaf_rillaru | CAPITAL_SHIP | Battlecruiser | Auroran Tech | 24 | 45 | 11500 | 1050 | 18000 | 1150 | 250 | 1 | 75 | FRONT | maneuveringjets | 320000 |
| Rillaru II (SP) | uaf_ai_rillaru | CAPITAL_SHIP | Elite Battlecruiser | Advanced Auroran Tech | 36 | 60 | 17575 | 800 | 21555 | 1210 | 290 | 2 | 66 | OMNI | Rim Breaker Jets | 557575 |
| Aeria Charlotte (YRN) | uaf_yrn_aeria_charlotte | CAPITAL_SHIP | Royal Battlecruiser | Advanced Auroran Tech | 30 | 50 | 12000 | 1250 | 20000 | 1250 | 270 | 0 | 65 | OMNI | Royal Maneuvering Jets | 950500 |
| Nonayen (YRN) | uaf_yrn_nonayen | CAPITAL_SHIP | Hybrid Battlecruiser | Nova Drive Yards R&D | 30 | 55 | 16000 | 725 | 19575 | 1100 | 210 | 0 | 50 | FRONT | Targeting Laser System | 850850 |
| Black Sorceress (SP) | uaf_ai_black_sorceress | CAPITAL_SHIP | Elite Battlecruiser | Advanced Auroran Tech | 32 | 57 | 14575 | 790 | 22200 | 1500 | 300 | 1 | 48 | OMNI | Incantation Sequence | 880880 |
| Purcellyra (M) | uaf_purcellyra | CAPITAL_SHIP | Missile Battlecruiser | Advanced Auroran Tech | 29 | 48 | 15500 | 1340 | 15750 | 700 | 225 |  | 40 | FRONT | Missile Rack Accelerator | 520000 |
| Persephone Natasya (YRN) | uaf_yrn_persephone_natasya | CAPITAL_SHIP | Royal Battlecruiser | Advanced Auroran Tech | 32 | 75 | 16750 | 1475 | 24500 | 900 | 260 |  | 50 | OMNI | Missile Rack Accelerator | 1165000 |
| Songbird (YRN) | uaf_yrn_songbird | CAPITAL_SHIP | Royal Battlecruiser | Advanced Auroran Tech | 32 | 75 | 16750 | 1475 | 24500 | 900 | 260 | 1 | 50 | OMNI | Missile Rack Accelerator | 1165000 |
| (module) | uaf_yrn_songbird_module_left | FRIGATE | Port Section | Advanced Auroran Tech | 0 | 0 | 7000 | 1000 | 10000 | 300 | 80 | 0 | 0 | NONE | Evasive Flare Command II | 75000 |
| (module) | uaf_yrn_songbird_module_right | FRIGATE | Starboard Section | Advanced Auroran Tech | 0 | 0 | 7000 | 1000 | 10000 | 300 | 80 | 0 | 0 | NONE | Evasive Flare Command II | 75000 |
| Lillaru | uaf_lillaru | CRUISER | Heavy Cruiser | Auroran Tech | 14 | 22 | 9200 | 900 | 10850 | 560 | 170 |  | 70 | FRONT | maneuveringjets | 120050 |
| Lillaru (IRS) | uaf_hg_lillaru | CRUISER | Heavy Cruiser | Captured Auroran Tech | 16 | 25 | 8525 | 1000 | 11950 | 600 | 180 |  | 66 | FRONT | plasmajets | 168000 |
| Lillaru II (SP) | uaf_ai_lillaru | CRUISER | Elite Heavy Cruiser | Advanced Auroran Tech | 17 | 35 | 10675 | 775 | 13245 | 655 | 180 |  | 76 | OMNI | Evasive Maneuvering Jets | 250550 |
| Mary Yi-Su (YRN) | uaf_yrn_mary_su | CRUISER | Converted Cruiser | Advanced Auroran Tech | 18 | 25 | 9775 | 830 | 9500 | 620 | 165 | 1 | 75 | OMNI | Offensive Flare Command | 275000 |
| Procastria (MP) | uaf_procastria_prototype | CRUISER | Prototype Cruiser | Experimental Auroran Tech | 16 | 27 | 16575 | 1150 | 9000 | 550 | 200 |  | 40 | PHASE | Royal Vector Drive | 180800 |
| Ularaya (MP) | uaf_ularaya_prototype | CRUISER | Prototype Cruiser | Nova Drive Yards R&D | 18 | 24 | 7275 | 795 | 6000 | 550 | 120 | 1 | 75 | OMNI | Mirage Swarm | 200200 |
| Maisya (SP) | uaf_ai_maisya | CRUISER | Elite Fast Cruiser | Advanced Auroran Tech | 18 | 30 | 11500 | 600 | 9850 | 650 | 155 |  | 90 | OMNI | Syncore Energy Focus | 285000 |
| Sunami (MP) | uaf_sunami_prototype | CRUISER | Prototype ASTL Cruiser | Experimental Auroran Tech | 15 | 18 | 5850 | 600 | 6000 | 420 | 130 | 2 | 65 | OMNI | fastmissileracks | 145575 |
| Shinoria | uaf_shinoria | CRUISER | Aviation Cruiser | Auroran Tech | 15 | 18 | 7000 | 525 | 6500 | 350 | 150 | 2 | 70 | FRONT | Offensive Flare Command | 133000 |
| Shinoria II (M) | uaf_m_shinoria | CRUISER | Aviation Cruiser | Auroran Tech | 15 | 21 | 6890 | 775 | 8000 | 420 | 180 | 1 | 55 | FRONT | Offensive Flare Command | 187575 |
| Reisen | uaf_reisen | CAPITAL_SHIP | Battleship | Auroran Tech | 25 | 40 | 11000 | 1325 | 20000 | 1000 | 290 |  | 35 | FRONT | Syncore Ballistic Focus | 325000 |
| Reisen II (M) | uaf_m_reisen | CAPITAL_SHIP | Battleship | Auroran Tech | 28 | 44 | 15575 | 1560 | 26250 | 900 | 340 |  | 28 | FRONT | Royal Vector Drive | 385755 |
| Armor Section (M) | uaf_m_reisen_armor | FRIGATE | Armor Section | Experimental Auroran Tech | 0 | 0 | 1100 | 700 | 200 | 200 | 0 |  | 0 | NONE |  | 75000 |
| Isenoria II (MP) | uaf_m_isenoria | CAPITAL_SHIP | Prototype Battlecarrier | Experimental Auroran Tech | 33 | 55 | 14850 | 1250 | 24800 | 950 | 280 | 1 | 29 | FRONT | Rafflesya Control | 524000 |
| (module) | uaf_m_isenoria_left_hangar | FRIGATE | Port Hangar Section | Experimental Auroran Tech | 0 | 0 | 7000 | 1000 | 10000 | 300 | 80 | 2 | 0 | NONE | Evasive Flare Command II | 75000 |
| (module) | uaf_m_isenoria_right_hangar | FRIGATE | Starboard Hangar Section | Experimental Auroran Tech | 0 | 0 | 7000 | 1000 | 10000 | 300 | 80 | 2 | 0 | NONE | Evasive Flare Command II | 75000 |
| Fusoreina II (MP) | uaf_m_fusoreina | CAPITAL_SHIP | Prototype Battleship | Experimental Auroran Tech | 30 | 42 | 14750 | 1175 | 17500 | 600 | 320 |  | 25 | PHASE | Rapid Burn Drive | 421500 |
| Armor Section (L) | uaf_m_fusoreina_larmor | FRIGATE | Port Armor Section | Experimental Auroran Tech | 0 | 0 | 1100 | 1800 | 200 | 200 | 0 |  | 0 | NONE |  | 75000 |
| Armor Section (L) | uaf_m_fusoreina_rarmor | FRIGATE | Starboard Armor Section | Experimental Auroran Tech | 0 | 0 | 1100 | 1800 | 200 | 200 | 0 |  | 0 | NONE |  | 75000 |
| Seniraja | uaf_seniraja | CRUISER | Heavy Cruiser | Auroran Tech | 15 | 26 | 12000 | 1100 | 13000 | 500 | 160 |  | 55 | FRONT | maneuveringjets | 134555 |
| Seniraja II (M) | uaf_m_seniraja | CRUISER | Heavy Cruiser | Auroran Tech | 17 | 32 | 14750 | 1400 | 14555 | 550 | 190 |  | 42 | FRONT | plasmajets | 165000 |
| Machi APA (M) | uaf_m_machi_apa | CRUISER | Troop Transport | Auroran Tech | 8 | 12 | 5000 | 300 | 2250 | 110 | 55 | 2 | 40 | OMNI |  | 46500 |
| Sekai | uaf_sekai_s | DESTROYER | S-Tanker | Auroran Tech | 6 | 6 | 2250 | 400 | 1800 | 180 | 45 |  | 55 | OMNI | maneuveringjets | 24200 |
| Wo | uaf_wo_m | CRUISER | M-Tanker | Auroran Tech | 9 | 8 | 6000 | 745 | 4000 | 220 | 60 |  | 50 | OMNI | microburn | 48000 |
| Tsutsumu | uaf_tsutsumu_l | CAPITAL_SHIP | L-Tanker | Auroran Tech | 12 | 15 | 11575 | 1400 | 9500 | 400 | 120 | 1 | 35 | OMNI | burndrive | 86200 |
| Junyo Delta | uaf_junyo_delta | CAPITAL_SHIP | L-Freighter | Auroran Tech | 15 | 12 | 9000 | 800 | 7500 | 300 | 70 |  | 30 | OMNI | burndrive | 77500 |
| Miyo Juliet | uaf_miyo_juliet | CRUISER | M-Freighter | Auroran Tech | 8 | 8 | 6500 | 450 | 3000 | 270 | 55 |  | 45 | OMNI | microburn | 42575 |
| Supolev Alpha | uaf_supolev_alpha | DESTROYER | S-Freighter | Auroran Tech | 6 | 4 | 2500 | 400 | 1800 | 180 | 45 |  | 60 | OMNI | microburn | 22000 |
| Nebula Bravo (M) | uaf_m_nebula_bravo | CAPITAL_SHIP | L-Freighter | Experimental Auroran Tech | 13 | 15 | 10000 | 700 | 7000 | 375 | 85 | 1 | 36 | OMNI | Rapid Burn Drive | 82000 |
| Scinaut (SE) | uaf_scinaut_suv | CRUISER | Research Vessel | Auroran Tech | 5 | 8 | 5000 | 500 | 4500 | 300 | 40 | 1 | 65 | FRONT | Ship Flare System | 44500 |
| Osela (SE) | uaf_osela_suv | DESTROYER | Destroyer | Auroran Tech | 5 | 5 | 2000 | 275 | 2750 | 160 | 70 |  | 80 | OMNI | Ship Flare System | 22000 |
| Eyeseau (SE) | uaf_eyeseau | CAPITAL_SHIP | Auxillary Vessel | Advanced Auroran Tech | 18 | 28 | 12000 | 600 | 14444 | 850 | 180 | 1 | 35 | OMNI | High Alert Readiness | 275000 |
| (module) | uaf_eyeseau_front_ecm | FRIGATE | Bow Jamming Pod | Advanced Auroran Tech | 0 | 0 | 1500 | 1000 | 10800 | 450 | 0 |  | 0 | NONE | Eyeseau Disruptive Pulse | 75000 |
| (module) | uaf_eyeseau_rear_ecm | FRIGATE | Stern Jamming Pod | Advanced Auroran Tech | 0 | 0 | 1500 | 1500 | 10800 | 450 | 0 |  | 0 | NONE | Eyeseau Disruptive Pulse | 75000 |
| (module) | uaf_eyeseau_left_tgt | FRIGATE | Port Targeting Pod | Advanced Auroran Tech | 0 | 0 | 800 | 850 | 10800 | 450 | 0 |  | 0 | NONE | Eyeseau Targeting System | 75000 |
| (module) | uaf_eyeseau_right_tgt | FRIGATE | Starboard Targeting Pod | Advanced Auroran Tech | 0 | 0 | 800 | 850 | 10800 | 450 | 0 |  | 0 | NONE | Eyeseau Targeting System | 75000 |
| Roria Esvernia (SP) | uaf_supercap_roria_esvernia | CAPITAL_SHIP | Elite Battleship | Advanced Auroran Tech | 50 | 75 | 25250 | 2600 | 25250 | 1595 | 350 | 2 | 30 | OMNI | Fortress Protocol | 2525252 |
| Solvernia (YRN) | uaf_supercap_slv_core | CAPITAL_SHIP | Flagship | Advanced Auroran Tech | 100 | 130 | 22000 | 3750 | 45000 | 1500 | 305 | 2 | 50 | OMNI | Royal Super Heavy Jets | 100000090 |
| (module) | uaf_supercap_slv_fore_left | FRIGATE | Port Defense Section | Advanced Auroran Tech | 0 | 0 | 14500 | 2000 | 10800 | 590 | 65 |  | 0 | FRONT | Syncore Ballistic Focus | 75000 |
| (module) | uaf_supercap_slv_fore_right | FRIGATE | Starboard Defense Section | Advanced Auroran Tech | 0 | 0 | 14500 | 2000 | 10800 | 590 | 65 |  | 0 | FRONT | Syncore Ballistic Focus | 75000 |
| (module) | uaf_supercap_slv_engine_left | FRIGATE | Port Engine Section | Advanced Auroran Tech | 0 | 0 | 19950 | 1000 | 10800 | 450 | 60 |  | 0 | NONE | Point Defense Drones | 75000 |
| (module) | uaf_supercap_slv_engine_right | FRIGATE | Starboard Engine Section | Advanced Auroran Tech | 0 | 0 | 19950 | 1000 | 10800 | 450 | 60 |  | 0 | NONE | Point Defense Drones | 75000 |
| Armor Section (SLV) | uaf_xl_reflecta_left | FRIGATE | Armor Section | Experimental Auroran Tech | 0 | 0 | 2000 | 6000 | 200 | 200 | 0 |  | 0 | NONE |  | 75000 |
| Armor Section (SLV) | uaf_xl_reflecta_right | FRIGATE | Armor Section | Experimental Auroran Tech | 0 | 0 | 2000 | 6000 | 200 | 200 | 0 |  | 0 | NONE |  | 75000 |
| Novaeria (SP) | uaf_supercap_nvi_core | CAPITAL_SHIP | Flagship | Advanced Auroran Tech | 120 | 150 | 26000 | 2000 | 30000 | 1800 | 350 | 2 | 37 | OMNI | Offensive Flare Command | 100000090 |
| (module) | uaf_supercap_nvi_left_section | FRIGATE | Port Hangar Section | Advanced Auroran Tech | 0 | 0 | 16500 | 1000 | 10000 | 800 | 180 | 3 | 0 | NONE | Evasive Flare Command II | 75000 |
| (module) | uaf_supercap_nvi_right_section | FRIGATE | Starboard Hangar Section | Advanced Auroran Tech | 0 | 0 | 16500 | 1000 | 10000 | 800 | 180 | 3 | 0 | NONE | Evasive Flare Command II | 75000 |
| (module) | uaf_supercap_nvi_ewac_section | FRIGATE | Advanced Support Section | Advanced Auroran Tech | 0 | 0 | 20000 | 850 | 25000 | 800 | 110 | 2 | 0 | NONE | High Alert Readiness | 75000 |
| Neoyselif Romeo (M) | uaf_neoyselif_romeo | CAPITAL_SHIP | XL-Freighter | Advanced Auroran Tech | 28 | 60 | 20000 | 2000 | 7000 | 750 | 180 | 1 | 40 | PHASE | Rapid Burn Drive | 480000 |
| Armor Section (XLM) | uaf_neoyselif_romeo_armor | FRIGATE | Armor Section | Experimental Auroran Tech | 0 | 0 | 2000 | 4000 | 11500 | 850 | 130 | 1 | 0 | NONE |  | 75000 |
| Cherry Vanguard | uaf_cherry_core | CAPITAL_SHIP | XXL-Hyper Freighter | Advanced Auroran Tech | 100 | 120 | 20000 | 2250 | 22500 | 1800 | 325 | 2 | 35 | OMNI | Melody Burn Drive | 960000 |
| (module) | uaf_cherry_center | CRUISER | Center Connector Section | Advanced Auroran Tech | 0 | 0 | 14500 | 2000 | 20000 | 1600 | 200 |  | 0 | FRONT |  | 75000 |
| (module) | uaf_cherry_port_left | CRUISER | Port Cargo Section | Advanced Auroran Tech | 0 | 0 | 14500 | 2000 | 20000 | 1600 | 200 |  | 0 | FRONT |  | 75000 |
| (module) | uaf_cherry_port_right | CRUISER | Starboard Cargo Section | Advanced Auroran Tech | 0 | 0 | 14500 | 2000 | 20000 | 1600 | 200 |  | 0 | FRONT |  | 75000 |
| Shield Missile Deployed | uaf_shield_generator | FIGHTER | Shield | Auroran Tech | 1 | 0 | 100 | 10 | 1000 | 5 | 0 |  | 0 | FRONT |  | 0 |
| Lynx | uaf_wing_lynx | FRIGATE | Multi-Role Fighter | Nova Drive Yards R&D | 3 | 15 | 1500 | 150 | 1000 | 250 | 55 | 1 | 230 | OMNI | Melody Frequency Overcharge | 150000 |
| Minime | uaf_wing_minime | FIGHTER | Defense Drone | Auroran Tech |  |  | 300 | 50 | 400 | 100 | 0 |  | 325 | NONE |  |  |
| Taufan (NXP) | uaf_ace_wing_taufan | FIGHTER | Tactical Strike Fighter | Experimental Auroran Tech |  |  | 800 | 350 | 1300 | 100 | 0 |  | 230 | NONE | Royal Maneuvering Jets |  |
| Hyper Aria (YM) | uaf_ace_wing_hyperaria | FIGHTER | Superiority Fighter | Experimental Auroran Tech |  |  | 850 | 120 | 700 | 150 | 0 |  | 300 | NONE | Royal Maneuvering Jets |  |
| Nekonyan II MIX (FE) | uaf_ace_wing_nekonyan_mix | FIGHTER | Tactical Attacker | Experimental Auroran Tech |  |  | 750 | 110 | 250 | 50 | 0 |  | 230 | NONE | Concord System |  |
| Super Forlorn II (HB) | uaf_ace_wing_forlorn_hb | FIGHTER | Heavy Fighter | Experimental Auroran Tech |  |  | 900 | 150 | 700 | 100 | 0 |  | 275 | NONE | Compact Flare Launcher |  |
| Freesia-EX (ASF) | uaf_ace_wing_freesia_x | FIGHTER | Tactical Attacker | Experimental Auroran Tech |  |  | 700 | 200 | 250 | 50 | 0 |  | 250 | NONE | Concord System |  |
| Menascar II/N (SP) | uaf_wing_ai_menascar_ii | FIGHTER | Nuclear Bomber | Advanced Auroran Tech |  |  | 850 | 225 | 850 | 200 | 0 |  | 305 | NONE | Compact Flare Launcher |  |
| Petunia (SP) | uaf_wing_ai_petunia | FIGHTER | Heavy Bomber | Advanced Auroran Tech |  |  | 485 | 365 | 1200 | 80 | 0 |  | 120 | FRONT | Compact Flare Launcher |  |
| Veronica (SP) | uaf_wing_ai_veronica | FIGHTER | Heavy Attacker | Advanced Auroran Tech |  |  | 700 | 450 | 700 | 140 | 0 |  | 250 | FRONT | Compact Flare Launcher |  |
| Puterisaya (SP) | uaf_wing_ai_puterisaya | FIGHTER | Gunship | Advanced Auroran Tech |  |  | 1050 | 150 | 2000 | 140 | 0 |  | 225 | OMNI | Ship Flare System |  |
| Puterakamu (SP) | uaf_wing_ai_puterakamu | FIGHTER | Spearhead Horizon Gunship | Advanced Auroran Tech |  |  | 1150 | 150 | 1000 | 100 | 0 |  | 215 | OMNI | Concord System |  |
| Alcea (SP) | uaf_wing_ai_alcea | FIGHTER | Medium Bomber | Advanced Auroran Tech |  |  | 195 | 100 | 600 | 150 | 0 |  | 130 | NONE | Compact Flare Launcher |  |
| Rosea (SP) | uaf_wing_ai_rosea | FIGHTER | Light Bomber | Advanced Auroran Tech |  |  | 300 | 150 | 400 | 100 | 0 |  | 160 | NONE | Compact Flare Launcher |  |
| Parang (SP) | uaf_wing_ai_parang | FIGHTER | Rocket Attacker | Advanced Auroran Tech |  |  | 500 | 80 | 1500 | 300 | 0 |  | 225 | NONE | Compact Flare Launcher |  |
| Exoscar II (SP) | uaf_wing_ai_exoscar_ii | FIGHTER | Torpedo Bomber | Advanced Auroran Tech |  |  | 420 | 85 | 500 | 100 | 0 |  | 300 | NONE | Compact Flare Launcher |  |
| Nekonyan (SP) | uaf_wing_ai_nekonyan | FIGHTER | Medium Fighter | Advanced Auroran Tech |  |  | 500 | 100 | 700 | 250 | 0 |  | 230 | NONE | Compact Flare Launcher |  |
| Revere (SP) | uaf_wing_ai_revere | FIGHTER | Gunfighter | Advanced Auroran Tech |  |  | 345 | 60 | 400 | 100 | 0 |  | 250 | NONE |  |  |
| Naga (SP) | uaf_wing_ai_naga | FIGHTER | Advanced Fighter | Advanced Auroran Tech |  |  | 750 | 100 | 800 | 120 | 0 |  | 250 | FRONT | Compact Flare Launcher |  |
| Hyacinth II/N (M) | uaf_wing_m_hyacinth_ii | FIGHTER | Nuclear Bomber | Advanced Auroran Tech |  |  | 665 | 395 | 1200 | 200 | 0 |  | 110 | FRONT | Compact Flare Launcher |  |
| Pengawas (M) | uaf_wing_m_pengawas | FIGHTER | Guardian Gunship | Advanced Auroran Tech |  |  | 750 | 230 | 1500 | 500 | 0 |  | 235 | NONE | Compact Flare Launcher |  |
| Neoscar (M) | uaf_wing_m_neoscar | FIGHTER | Gunship | Auroran Tech |  |  | 830 | 600 | 1300 | 650 | 0 |  | 230 | NONE | Compact Flare Launcher |  |
| Menascar I (M) | uaf_wing_m_menascar | FIGHTER | Torpedo Gunship | Auroran Tech |  |  | 685 | 325 | 850 | 200 | 0 |  | 305 | NONE | Compact Flare Launcher |  |
| Hyacinth (M) | uaf_wing_m_hyacinth | FIGHTER | Heavy Bomber | Auroran Tech |  |  | 665 | 395 | 1200 | 200 | 0 |  | 110 | FRONT | Compact Flare Launcher |  |
| Noversky (M) | uaf_wing_m_noversky | FIGHTER | Heavy Attacker | Auroran Tech |  |  | 500 | 500 | 1500 | 250 | 0 |  | 200 | NONE | Compact Flare Launcher |  |
| Sakurai (M) | uaf_wing_m_sakurai | FIGHTER | Medium Bomber | Auroran Tech |  |  | 155 | 115 | 600 | 150 | 0 |  | 130 | NONE | Compact Flare Launcher |  |
| Hibiscus (M) | uaf_wing_m_hibiscus | FIGHTER | Light Bomber | Auroran Tech |  |  | 230 | 185 | 400 | 100 | 0 |  | 160 | NONE | Compact Flare Launcher |  |
| Exoscar (M) | uaf_wing_m_exoscar | FIGHTER | Torpedo Bomber | Auroran Tech |  |  | 375 | 105 | 500 | 100 | 0 |  | 300 | NONE | Compact Flare Launcher |  |
| Keris (M) | uaf_wing_m_keris | FIGHTER | Rocket Attacker | Auroran Tech |  |  | 440 | 105 | 1500 | 300 | 0 |  | 215 | NONE | Compact Flare Launcher |  |
| Super Aria (M) | uaf_wing_m_superaria | FIGHTER | Medium Fighter | Auroran Tech |  |  | 600 | 90 | 700 | 150 | 0 |  | 240 | NONE | Compact Flare Launcher |  |
| Aria (M) | uaf_wing_m_aria | FIGHTER | Light Gunfighter | Auroran Tech |  |  | 330 | 70 | 400 | 100 | 0 |  | 200 | NONE |  |  |
| Forlorn (M) | uaf_wing_m_forlorn | FIGHTER | Heavy Fighter | Auroran Tech |  |  | 750 | 250 | 200 | 200 | 0 |  | 275 | NONE | Compact Flare Launcher |  |
| Rafflesya (M) | uaf_wing_m_rafflesya | FIGHTER | Strategic Bomber | Experimental Auroran Tech |  |  | 2350 | 1150 | 1200 | 350 | 0 |  | 100 | NONE | Point Defense Drones |  |
| Rafflesya II (M) | uaf_wing_m_rafflesya_ii | FIGHTER | Strategic Bomber | Experimental Auroran Tech |  |  | 2350 | 1150 | 1200 | 350 | 0 |  | 100 | NONE | Concord System |  |
| Ribut | uaf_drone_ribut | FIGHTER | Drone | Auroran Tech |  |  | 450 | 80 | 600 | 200 | 20 |  | 300 | NONE | Syncore Ballistic Focus |  |
| Sokhuri | uaf_drone_sokhuri | FIGHTER | Drone | Auroran Tech |  |  | 1000 | 200 | 800 | 300 | 20 |  | 250 | NONE | ammofeed |  |
| #Pengawas (GS) | uaf_wing_pengawas |  | Air Defense Gunship | Advanced Auroran Tech |  |  | 650 | 230 | 1500 | 500 | 0 |  | 245 | NONE | ammofeed |  |
| #Neoscar (GS) | uaf_wing_neoscar |  | Anti Ship Gunship | Advanced Auroran Tech |  |  | 730 | 350 | 2000 | 700 | 0 |  | 275 | NONE | Compact Flare Launcher |  |
| #Puterisaya (AGS) | uaf_wing_puterisaya |  | Hunter Killer Gunship | Advanced Auroran Tech |  |  | 950 | 150 | 2000 | 450 | 0 |  | 225 | OMNI | Ship Flare System |  |
| #Puterakamu (SPHGS) | uaf_wing_puterakamu |  | Spearhead Horizon Gunship | Advanced Auroran Tech |  |  | 1050 | 150 | 2000 | 450 | 0 |  | 215 | OMNI | Concord System |  |
| #Revere | uaf_wing_revere |  | Horizon Interceptor | Auroran Tech |  |  | 450 | 80 | 200 | 200 | 0 |  | 250 | NONE |  |  |
| #Taufan (NX) | uaf_wing_taufan |  | Tactical Strike Fighter | Advanced Auroran Tech |  |  | 800 | 350 | 1300 | 250 | 0 |  | 230 | FRONT | Compact Flare Launcher |  |
| #Rafflesya (SvHB) | uaf_wing_rafflesya |  | Strategic Bomber | Experimental Auroran Tech |  |  | 2250 | 1150 | 1200 | 350 | 0 |  | 110 | NONE | Point Defense Drones |  |

## Hull details and descriptions

### Exoria — `uaf_exoria`

- **Designation:** Carrier · **Size:** CRUISER · **Tech:** Auroran Tech
- **Crew:** 125–300 · **Cargo:** 115 · **Fuel:** 60 · **Max burn:** 8 · **Phase/shield:** FRONT 120°
- **Hints/tags:** CARRIER / uaf_ship_bp
- **Built-in hullmods:** uaf_auroranEngineering
- **Variants:** uaf_exoria_attacker “Attacker”, uaf_exoria_bomber “Bomber”, uaf_exoria_bomber “Bomber”, uaf_exoria_mothership “Mothership”, uaf_exoria_strategic “Strategic”, uaf_exoria_superiority “Superiority”
- **Hull file:** `data/hulls/uaf_exoria.ship`

**Description:**

> The Exoria-class Spacecraft Carrier is one of the oldest ship classes still in service in the Auroran arsenal. This class has a long and fabled history, with designs hailing back to the days of seabound aircraft carriers, including the once-iconic exposed flight decks synonymous with carriers of that age. While seemingly counterintuitive in the era of Space Exploration, it allows for faster and safer recovery of fighter craft and pilots that any other carrier would consider already lost.
> 
> The older design philosophies and atmospheric capabilities have also simplified production considerably, allowing planetside facilities to produce these ships en-masse, a feat shared with the venerable Nakiha-class frigates. This factor would in fact prove pivotal during the Battle of Aurora, where newly-built Exorias would bear hastily repurposed atmospheric fighter craft into combat, allowing the Aurorans to maintain air superiority in spite of their age. These same aircraft would later become precursors to the now well-renowned Auroran fighter wings, such as the Surreal and the Exoscar. Likewise, the success of both the Nakiha and the Exoria led to the creation of the Minoria, the Federation’s first fast response carrier.
> 
> To this day, the Exoria remains in use, in defense of Auroran fleets within Auroran space and beyond.

### Exoria II (SP) — `uaf_ai_exoria`

- **Designation:** Elite Carrier · **Size:** CRUISER · **Tech:** Advanced Auroran Tech
- **Crew:** 75–350 · **Cargo:** 110 · **Fuel:** 50 · **Max burn:** 8 · **Phase/shield:** OMNI 80°
- **Hints/tags:** CARRIER, NO_AUTO_ESCORT / uaf_ai_ship_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_automataSpec, uaf_atmospheric_entry
- **Variants:** uaf_ai_exoria_bomber “Bomber”, uaf_ai_exoria_escort “Escort”, uaf_ai_exoria_strategic “Strategic”, uaf_ai_exoria_strike “Strike”, uaf_ai_exoria_superiority “Superiority”
- **Hull file:** `data/hulls/uaf_ai_exoria.ship`

**Description:**

> The Exoria-class Spacecraft Carrier is one of the oldest ship classes still in service in the Auroran arsenal. This class has a long and fabled history, with designs hailing back to the days of seabound aircraft carriers, including the once-iconic exposed flight decks synonymous with carriers of that age. While seemingly counterintuitive in the era of Space Exploration, it allows for faster and safer recovery of fighter craft and pilots that any other carrier would consider already lost.
> 
> The older design philosophies and atmospheric capabilities have also simplified production considerably, allowing planetside facilities to produce these ships en-masse, a feat shared with the venerable Nakiha-class frigates. This factor would in fact prove pivotal during the Battle of Aurora, where newly-built Exorias would bear hastily repurposed atmospheric fighter craft into combat, allowing the Aurorans to maintain air superiority in spite of their age. These same aircraft would later become precursors to the now well-renowned Auroran fighter wings, such as the Surreal and the Exoscar. Likewise, the success of both the Nakiha and the Exoria led to the creation of the Minoria, the Federation’s first fast response carrier.
> 
> To this day, the Exoria remains in use, in defense of Auroran fleets within Auroran space and beyond.
> 
> 
> This ship has been retrofitted and heavily modified to meet the specifications required by the Auroran Automata Expeditionary Division. It's equipped with the latest avionics and prototype upgrades, allowing it to outperform its predecessors while also a boasting lower sensor profile, thanks to the stealth technology behind its durable and unique AED coating.

### Minoria — `uaf_minoria`

- **Designation:** Escort Carrier · **Size:** DESTROYER · **Tech:** Auroran Tech
- **Crew:** 70–140 · **Cargo:** 60 · **Fuel:** 50 · **Max burn:** 9 · **Phase/shield:** FRONT 150°
- **Hints/tags:** CARRIER / uaf_ship_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_atmospheric_entry
- **Variants:** uaf_minoria_attacker “Attacker”, uaf_minoria_bomber “Bomber”, uaf_minoria_strike “Strike”, uaf_minoria_superiority “Superiority”, uaf_minoria_tactical “Tactical”
- **Hull file:** `data/hulls/uaf_minoria.ship`

**Description:**

> After the Battle of Aurora, it became clear that the Exorias, while ideal for patrols and pursuing pirate raiders, proved to be too slow to keep up with their escorts.When the Battle for Aurora broke out, its opening moments were nearly disastrous for the Auroran Navy, as the Nakihas arrived with little air cover, only holding on thanks to their superior maneuverability and speed. With the need for a carrier to be able to keep up with these frigates, the United Auroran Federation designed the Minoria.
> 
> Based on the Nakiha hull, using lessons learned from the Exoria fast-carriers, the Minoria has been a powerful addition to the Auroran fleet. In order to carry the systems and hangars required to service aircraft, virtually all armaments on the original hull were removed, save for a few point defense systems. However, what she lacks in firepower, she gains in flexibility, being able to field virtually any of Aurora’s feared strike craft, ranging from the blistering fast Revere interceptors, to the powerful Exoscar torpedo bombers, or even the favorite among carrier captains, the Super Aria multi-role fighters.
> 
> Like both the Exoria and the Nakiha, the Minoria retains her predecessors’ ability to launch from within the planet’s atmosphere. With her small size, planet side landing zones for these escort carriers were now feasible. When New Aurora was established within the Persean Sector, regions were allotted for the stationing Minorias and Nakihas, allowing a swift reaction force for any potential aggressors.

### Minoria II (SP) — `uaf_ai_minoria`

- **Designation:** Elite Escort Carrier · **Size:** DESTROYER · **Tech:** Advanced Auroran Tech
- **Crew:** 55–140 · **Cargo:** 90 · **Fuel:** 80 · **Max burn:** 10 · **Phase/shield:** OMNI 70°
- **Hints/tags:** CARRIER / uaf_ai_ship_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_automataSpec, uaf_atmospheric_entry
- **Variants:** uaf_ai_minoria_attacker “Attacker”, uaf_ai_minoria_patrol “Patrol”, uaf_ai_minoria_strategic “Strategic”, uaf_ai_minoria_strike “Strike”, uaf_ai_minoria_superiority “Superiority”
- **Hull file:** `data/hulls/uaf_ai_minoria.ship`

**Description:**

> After the Battle of Aurora, it became clear that the Exorias, while ideal for patrols and pursuing pirate raiders, proved to be too slow to keep up with their escorts.When the Battle for Aurora broke out, its opening moments were nearly disastrous for the Auroran Navy, as the Nakihas arrived with little air cover, only holding on thanks to their superior maneuverability and speed. With the need for a carrier to be able to keep up with these frigates, the United Auroran Federation designed the Minoria.
> 
> Based on the Nakiha hull, using lessons learned from the Exoria fast-carriers, the Minoria has been a powerful addition to the Auroran fleet. In order to carry the systems and hangars required to service aircraft, virtually all armaments on the original hull were removed, save for a few point defense systems. However, what she lacks in firepower, she gains in flexibility, being able to field virtually any of Aurora’s feared strike craft, ranging from the blistering fast Revere interceptors, to the powerful Exoscar torpedo bombers, or even the favorite among carrier captains, the Super Aria multi-role fighters.
> 
> Like both the Exoria and the Nakiha, the Minoria retains her predecessors’ ability to launch from within the planet’s atmosphere. With her small size, planet side landing zones for these escort carriers were now feasible. When New Aurora was established within the Persean Sector, regions were allotted for the stationing Minorias and Nakihas, allowing a swift reaction force for any potential aggressors.
> 
> This ship has been retrofitted and heavily modified to meet the specifications required by the Auroran Automata Expeditionary Division. It's equipped with the latest avionics and prototype upgrades, allowing it to outperform its predecessors while also a boasting lower sensor profile, thanks to the stealth technology behind its durable and unique AED coating.

### Minoria (M) — `uaf_m_minoria`

- **Designation:** Escort Carrier · **Size:** DESTROYER · **Tech:** Auroran Tech
- **Crew:** 65–185 · **Cargo:** 70 · **Fuel:** 60 · **Max burn:** 9 · **Phase/shield:** FRONT 180°
- **Hints/tags:** CARRIER, NO_AUTO_ESCORT / uaf_m_ship_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_melodyEngine, uaf_militaryGrade, uaf_atmospheric_entry
- **Variants:** uaf_m_minoria_attacker “Attacker”, uaf_m_minoria_patrol “Patrol”, uaf_m_minoria_strategic “Strategic”, uaf_m_minoria_strike “Strike”, uaf_m_minoria_superiority “Superiority”
- **Hull file:** `data/hulls/uaf_m_minoria.ship`

**Description:**

> After the Battle of Aurora, it became clear that the Exorias, while ideal for patrols and pursuing pirate raiders, proved to be too slow to keep up with their escorts.When the Battle for Aurora broke out, its opening moments were nearly disastrous for the Auroran Navy, as the Nakihas arrived with little air cover, only holding on thanks to their superior maneuverability and speed. With the need for a carrier to be able to keep up with these frigates, the United Auroran Federation designed the Minoria.
> 
> Based on the Nakiha hull, using lessons learned from the Exoria fast-carriers, the Minoria has been a powerful addition to the Auroran fleet. In order to carry the systems and hangars required to service aircraft, virtually all armaments on the original hull were removed, save for a few point defense systems. However, what she lacks in firepower, she gains in flexibility, being able to field virtually any of Aurora’s feared strike craft, ranging from the blistering fast Revere interceptors, to the powerful Exoscar torpedo bombers, or even the favorite among carrier captains, the Super Aria multi-role fighters.
> 
> Like both the Exoria and the Nakiha, the Minoria retains her predecessors’ ability to launch from within the planet’s atmosphere. With her small size, planet side landing zones for these escort carriers were now feasible. When New Aurora was established within the Persean Sector, regions were allotted for the stationing Minorias and Nakihas, allowing a swift reaction force for any potential aggressors.
> 
> This ship was given up-to-date military-grade upgrades and a unique camouflage pattern belonging to the Auroran Royal Navy's November Fleet, personally led by the Aeria Charlotte herself. Additional armor plating and durable protective coating were installed to enhance the survivability of this ship; albeit at the cost of slightly lowered maneuverability and speed due to additional weight.

### Perwira (M) — `uaf_m_perwira`

- **Designation:** Combat Shuttle · **Size:** FRIGATE · **Tech:** Auroran Tech
- **Crew:** 4–30 · **Cargo:** 40 · **Fuel:** 20 · **Max burn:** 10 · **Phase/shield:** FRONT 180°
- **Hints/tags:**  / uaf_m_ship_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_militaryGrade
- **Variants:** uaf_m_perwira_harasser “Harasser”, uaf_m_perwira_standard “Standard”, uaf_m_perwira_suppressor “Suppressor”, uaf_m_perwira_tactical “Tactical”
- **Hull file:** `data/hulls/uaf_m_perwira.ship`

**Description:**

> With the advent of larger ships becoming atmosphere capable, such as the Machi-series landing ships or the ever-present Nakihas, the need for shuttles that can transition from atmosphere into high orbit has dropped considerably. However, the old but proven Perwira shuttle design has proven popular among older Auroran naval officers, and has since seen a resurgence strong enough to see these shuttles put back into service. 
> 
> Originally designed to transport personnel to and from planetary installations, its armament was minimal, largely used to defend itself against would-be assailants within atmospheric limits. The shuttle, however, ended up seeing use in unintentional ways. The Perwira has the ability to break free of planetary atmosphere and gravitational fields akin to a single-stage rocket, boasting unrivaled speed in high orbit thanks to its Melody Micro Drive, and enabling it to outpace the ships made to carry it while in conventional space. This, coupled with “upgraded” weapons systems in the form of dual missile hardpoints, have had the Perwira being pressed into the role of a pseudo-fighter, earning it the nickname: “The Warrior”. Several commanders have reported success using it to dogfight alongside the only marginally slower Rama-class Corvettes and Nakihas, and the shuttle continues to see use amongst daredevils despite claims of redundancy by more sane officers.

### Perwira II (SP) — `uaf_ai_perwira`

- **Designation:** Elite Stealth Shuttle · **Size:** FRIGATE · **Tech:** Experimental Auroran Tech
- **Crew:** 3–25 · **Cargo:** 50 · **Fuel:** 30 · **Max burn:** 11 · **Phase/shield:** OMNI 70°
- **Hints/tags:**  / uaf_ai_ship_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_automataSpec, shielded_holds, uaf_atmospheric_entry
- **Variants:** uaf_ai_perwira_assault “Assault”, uaf_ai_perwira_standard “Standard”, uaf_ai_perwira_strike “Strike”, uaf_ai_perwira_suppressor “Suppressor”
- **Hull file:** `data/hulls/uaf_ai_perwira.ship`

**Description:**

> With the advent of larger ships becoming atmosphere capable, such as the Machi-series landing ships or the ever-present Nakihas, the need for shuttles that can transition from atmosphere into high orbit has dropped considerably. However, the old but proven Perwira shuttle design has proven popular among older Auroran naval officers, and has since seen a resurgence strong enough to see these shuttles put back into service. 
> 
> Originally designed to transport personnel to and from planetary installations, its armament was minimal, largely used to defend itself against would-be assailants within atmospheric limits. The shuttle, however, ended up seeing use in unintentional ways. The Perwira has the ability to break free of planetary atmosphere and gravitational fields akin to a single-stage rocket, boasting unrivaled speed in high orbit thanks to its Melody Micro Drive, and enabling it to outpace the ships made to carry it while in conventional space. This, coupled with “upgraded” weapons systems in the form of dual missile hardpoints, have had the Perwira being pressed into the role of a pseudo-fighter, earning it the nickname: “The Warrior”. Several commanders have reported success using it to dogfight alongside the only marginally slower Rama-class Corvettes and Nakihas, and the shuttle continues to see use amongst daredevils despite claims of redundancy by more sane officers.
> 
> 
> This ship has been retrofitted and heavily modified to meet the specifications required by the Auroran Automata Expeditionary Division. It's equipped with the latest avionics and prototype upgrades, allowing it to outperform its predecessors while also a boasting lower sensor profile, thanks to the stealth technology behind its durable and unique AED coating.

### Nakiha — `uaf_nakiha`

- **Designation:** Frigate Leader · **Size:** FRIGATE · **Tech:** Auroran Tech
- **Crew:** 35–50 · **Cargo:** 40 · **Fuel:** 25 · **Max burn:** 10 · **Phase/shield:** FRONT 150°
- **Hints/tags:**  / uaf_ship_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_atmospheric_entry
- **Variants:** uaf_nakiha_assault “Assault”, uaf_nakiha_multirole “Multirole”, uaf_nakiha_standard “Standard”, uaf_nakiha_suppressor “Suppressor”
- **Hull file:** `data/hulls/uaf_nakiha.ship`

**Description:**

> There are no Auroran military personnel who do not believe the Nakiha is an exceptional design. Entering its fourth generation, Nakiha-class frigates form the backbone of the Auroran naval forces, largely because of its capability to perform multiple roles, whether that be screening for larger ships, or forming fast response patrols. Some brave captains have even destroyed much larger capital ships by taking advantage of its maneuverability and torpedo armaments.
> 
> Its ability to enter and leave, or even land and take off from within a planet’s atmosphere without assistance from mass driver runways has also played into the ship’s longevity in the Auroran Navy. This functionality played a crucial role during the Battle for Aurora, in which they were simultaneously deployed in conflicts from high orbit to stratosphere and every altitude in between. This nimble and versatile warship should never be underestimated by its foe, as it may hold a couple of reserve surprises specifically for the oblivious.

### Nakiha II (SP) — `uaf_ai_nakiha`

- **Designation:** Elite Frigate Leader · **Size:** FRIGATE · **Tech:** Advanced Auroran Tech
- **Crew:** 25–50 · **Cargo:** 40 · **Fuel:** 35 · **Max burn:** 11 · **Phase/shield:** OMNI 60°
- **Hints/tags:**  / uaf_ai_ship_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_automataSpec, uaf_atmospheric_entry
- **Variants:** uaf_ai_nakiha_assault “Assault”, uaf_ai_nakiha_edgerunner “Edgerunner”, uaf_ai_nakiha_spearhead “Spearhead”, uaf_ai_nakiha_standard “Standard”, uaf_ai_nakiha_tactical “Tactical”
- **Hull file:** `data/hulls/uaf_ai_nakiha.ship`

**Description:**

> There are no Auroran military personnel who do not believe the Nakiha is an exceptional design. Entering its fourth generation, Nakiha-class frigates form the backbone of the Auroran naval forces, largely because of its capability to perform multiple roles, whether that be screening for larger ships, or forming fast response patrols. Some brave captains have even destroyed much larger capital ships by taking advantage of its maneuverability and torpedo armaments.
> 
> Its ability to enter and leave, or even land and take off from within a planet’s atmosphere without assistance from mass driver runways has also played into the ship’s longevity in the Auroran Navy. This functionality played a crucial role during the Battle for Aurora, in which they were simultaneously deployed in conflicts from high orbit to stratosphere and every altitude in between. This nimble and versatile warship should never be underestimated by its foe, as it may hold a couple of reserve surprises specifically for the oblivious.
> 
> This ship has been retrofitted and heavily modified to meet the specifications required by the Auroran Automata Expeditionary Division. It's equipped with the latest avionics, prototype upgrades and additional external missile racks are installed to the side of the engines, armed with Clemente anti-ship missiles. Allowing it to outperform its predecessors while also a boasting lower sensor profile, thanks to the stealth technology behind its durable and unique AED coating.

### Nakiha (M) — `uaf_m_nakiha`

- **Designation:** Frigate Leader · **Size:** FRIGATE · **Tech:** Auroran Tech
- **Crew:** 30–50 · **Cargo:** 40 · **Fuel:** 25 · **Max burn:** 10 · **Phase/shield:** FRONT 180°
- **Hints/tags:**  / uaf_m_ship_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_melodyEngine, uaf_militaryGrade, uaf_atmospheric_entry
- **Variants:** uaf_m_nakiha_multirole “Multirole”, uaf_m_nakiha_raider “Raider”, uaf_m_nakiha_standard “Standard”, uaf_m_nakiha_suppressor “Suppressor”
- **Hull file:** `data/hulls/uaf_m_nakiha.ship`

**Description:**

> There are no Auroran military personnel who do not believe the Nakiha is an exceptional design. Entering its fourth generation, Nakiha-class frigates are the backbone of the Auroran naval forces, largely because of its capability to enter and leave, or even land and take off from terran-sized planets without assistance from mass driver runways. This functionality played a crucial role in the defense of the homeworld during the Battle for Aurora, in which they were simultaneously deployed in conflicts from high orbit to stratosphere and every altitude in between. This nimble and versatile warship should never be underestimated by its foe, as it may hold a couple of reserve surprises specifically for the oblivious.
> 
> Additional armor plates are installed on critical part of the ship to improve its survivability.
> 
> This ship was given up-to-date military-grade upgrades and a unique camouflage pattern belonging to the Auroran Royal Navy's November Fleet, personally led by the Aeria Charlotte herself. Additional armor plating and durable protective coating were installed to enhance the survivability of this ship; albeit at the cost of slightly lowered maneuverability and speed due to additional weight.

### Inazuma — `uaf_inazuma`

- **Designation:** Cruiser · **Size:** CRUISER · **Tech:** Auroran Tech
- **Crew:** 115–150 · **Cargo:** 135 · **Fuel:** 100 · **Max burn:** 9 · **Phase/shield:** FRONT 195°
- **Hints/tags:**  / uaf_ship_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_weaponCalibration
- **Variants:** uaf_inazuma_assault “Assault”, uaf_inazuma_standard “Standard”, uaf_inazuma_support “Support”, uaf_inazuma_suppressor “Suppressor”
- **Hull file:** `data/hulls/uaf_inazuma.ship`

**Description:**

> One of the oldest designs in service, the Inazuma pre-dates the Federation, built under international treaty limitations prior to the Auroran formation. Her designers, Ceyae’s famed Inazuma Shipbuilding Company, wanted to ensure that she had the upper hand in firepower, while staying within the limits by the international committee. Competing with Akatsuzuma Shipworks, ISC designed the Inazuma to be under-armored, but over-gunned.
> 
> The result was a fragile light cruiser that could overwhelm the opposition thanks to her arrowhead design allowing to concentrate all her firepower forward, at least in theory. Her initial performance was poor, as commanders of the time were used to pre-treaty cruisers being able to take more punishment. As a result she almost didn’t make the cut. Then high command underwent a massive restructuring following the formation of the United Aurora Federation. The new command began using the Inazuma in a fire support role instead of the main battle line, and both her survivability and effectiveness in combat increased tenfold. The Inazuma would be adopted into the fleet, alongside her competitor, the Akatsuzuma, as point defense and fire support for the Federation’s Rillaru fleet. Her forward-focused design would later influence the creation of the Reisen.

### Inazuma II (M) — `uaf_m_inazuma`

- **Designation:** Cruiser · **Size:** CRUISER · **Tech:** Auroran Tech
- **Crew:** 145–170 · **Cargo:** 150 · **Fuel:** 125 · **Max burn:** 9 · **Phase/shield:** FRONT 150°
- **Hints/tags:** SHIP_WITH_MODULES / uaf_m_ship_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_militaryGrade, uaf_weaponCalibration
- **Variants:** uaf_m_inazuma_assault “Assault”, uaf_m_inazuma_experimental “Experimental”, uaf_m_inazuma_standard “Standard”, uaf_m_inazuma_suppressor “Suppressor”, uaf_m_inazuma_tactical “Tactical”
- **Hull file:** `data/hulls/uaf_m_inazuma.ship`

**Description:**

> One of the oldest designs in service, the Inazuma pre-dates the Federation, built under international treaty limitations prior to the UAF’s formation. Her designers, Ceyae’s famed Inazuma Shipbuilding Company, wanted to ensure that she had the upper hand in firepower, while staying within the limits by the international committee. Competing with Akatsuzuma Shipworks, ISC designed the Inazuma to be under-armored, but over-gunned.
> 
> The result was a fragile light cruiser that could overwhelm the opposition thanks to her arrowhead design allowing to concentrate all her firepower forward, at least in theory. Her initial performance was poor, as commanders of the time were used to pre-treaty cruisers being able to take more punishment. As a result she almost didn’t make the cut. Then high command underwent a massive restructuring following the formation of the United Aurora Federation. The new command began using the Inazuma in a fire support role instead of the main battle line, and both her survivability and effectiveness in combat increased tenfold. The Inazuma would be adopted into the fleet, alongside her competitor, the Akatsuzuma, as point defense and fire support for the Federation’s Rillaru fleet. Her forward-focused design would later influence the creation of the Reisen.
> 
> With the treaty that limited her annulled during the UAF’s formation, the Inazuma II received significant upgrades in order to improve her survivability. Chief among these was the development of Reflecta armor, which would be mounted to her forward arrowhead. While still fragile by November standards, the Reflecta dramatically improves her survivability, allowing her to be even more of a persistent threat while supporting the fleet's capital ships.
> 
> This ship was given up-to-date military-grade upgrades and a unique camouflage pattern belonging to the Auroran Royal Navy's November Fleet which is led personally by the Queen of Yuria herself. Additional armor plating and durable protective coating were installed to enhance the survivability of this ship; albeit at the cost of slightly lowered maneuverability and speed due to additional weight.

### Armor Section (M) — `uaf_m_inazuma_left_armor`

- **Designation:** Port Armor Section · **Size:** FRIGATE · **Tech:** Experimental Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE °
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_reflective_armor_ii
- **Variants:** uaf_m_inazuma_left_armor_plating “Reflecta Medium Plating”
- **Hull file:** `data/hulls/uaf_m_inazuma_left_armor.ship`

### Armor Section (M) — `uaf_m_inazuma_right_armor`

- **Designation:** Starboard Armor Section · **Size:** FRIGATE · **Tech:** Experimental Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE °
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_reflective_armor_ii
- **Variants:** uaf_m_inazuma_right_armor_plating “Reflecta Medium Plating”
- **Hull file:** `data/hulls/uaf_m_inazuma_right_armor.ship`

### Akatsuzuma — `uaf_akatsuzuma`

- **Designation:** Light Cruiser · **Size:** CRUISER · **Tech:** Auroran Tech
- **Crew:** 125–150 · **Cargo:** 120 · **Fuel:** 120 · **Max burn:** 10 · **Phase/shield:** FRONT 230°
- **Hints/tags:**  / uaf_ship_bp
- **Built-in hullmods:** uaf_auroranEngineering
- **Variants:** uaf_akatsuzuma_raider “Raider”, uaf_akatsuzuma_support “Support”, uaf_akatsuzuma_suppressor “Suppressor”, uaf_akatsuzuma_tactical “Tactical”, uaf_akatsuzuma_variant “Standard”, uaf_akatsuzuma_variant “Assault”
- **Hull file:** `data/hulls/uaf_akatsuzuma.ship`

**Description:**

> One of the oldest designs in service, the Akatsuzuma pre-dates the Federation, built under international treaty limitations prior to the UAF’s formation. Her designers, Ceyae’s then-rising Akatsuzuma Shipworks, designed her with balance in mind, an all around ship that could perform just as well solo as with the fleet. Competing with the Inazuma Shipbuilding Company, ASW designed the Akatsuzuma to be fast in order to compensate for her general lack of armor.
> 
> The ship's high-speed and thin armor saw her added to patrol fleets instead of the main battle line, as intended. This would be a blessing in disguise, as she ended up having a stronger initial performance than projected as she excelled in this role as a patrol group flagship. When the United Aurora Federation was formed, and its high command was restructured, the Akatsuzuma would also begin seeing use as an escort, a role which she would share with her rival, the Inazuma.

### Akatsuzuma II (SP) — `uaf_ai_akatsuzuma`

- **Designation:** Elite Light Cruiser · **Size:** CRUISER · **Tech:** Advanced Auroran Tech
- **Crew:** 95–120 · **Cargo:** 105 · **Fuel:** 150 · **Max burn:** 10 · **Phase/shield:** OMNI 60°
- **Hints/tags:**  / uaf_ai_ship_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_automataSpec
- **Variants:** uaf_ai_akatsuzuma_assault “Assault”, uaf_ai_akatsuzuma_edgerunner “Edgerunner”, uaf_ai_akatsuzuma_experimental “Experimental”, uaf_ai_akatsuzuma_standard “Standard”, uaf_ai_akatsuzuma_suppressor “Suppressor”, uaf_ai_akatsuzuma_tactical “Tactical”
- **Hull file:** `data/hulls/uaf_ai_akatsuzuma.ship`

**Description:**

> One of the oldest designs in service, the Akatsuzuma pre-dates the Federation, built under international treaty limitations prior to the UAF’s formation. Her designers, Ceyae’s then-rising Akatsuzuma Shipworks, designed her with balance in mind, an all around ship that could perform just as well solo as with the fleet. Competing with the Inazuma Shipbuilding Company, ASW designed the Akatsuzuma to be fast in order to compensate for her general lack of armor.
> 
> The ship's high-speed and thin armor saw her added to patrol fleets instead of the main battle line, as intended. This would be a blessing in disguise, as she ended up having a stronger initial performance than projected as she excelled in this role as a patrol group flagship. When the United Aurora Federation was formed, and its high command was restructured, the Akatsuzuma would also begin seeing use as an escort, a role which she would share with her rival, the Inazuma.
> 
> With the treaty that limited her annulled during the UAF’s formation, the Akatsuzuma II underwent upgrades to expand her role as a guerilla warfare cruiser. Despite this, she hardly gained any weight at all, as more armor was sacrificed in order to help maintain speed while sporting additional weaponry. With Automata stealth technology onboard, the Akatsuzuma became the ship of choice for black ops, striking swiftly before vanishing into the depths of space.

### Lovela — `uaf_lovela`

- **Designation:** Heavy Frigate · **Size:** FRIGATE · **Tech:** Auroran Tech
- **Crew:** 20–45 · **Cargo:** 45 · **Fuel:** 30 · **Max burn:** 10 · **Phase/shield:** FRONT 210°
- **Hints/tags:**  / uaf_ship_bp
- **Built-in hullmods:** uaf_auroranEngineering
- **Variants:** uaf_lovela_assault “Assault”, uaf_lovela_standard “Standard”, uaf_lovela_strike “Strike”, uaf_lovela_suppression “Suppression”
- **Hull file:** `data/hulls/uaf_lovela.ship`

**Description:**

> Auroran High Command has always been hesitant to make use of new frigate designs since the Nakiha’s introduction. With the Unifying War still fresh in mind, Yurian shipbuilders were reluctant to share the Nakiha’s plans with foreign manufacturers, and could not keep up the now global demand for new frigates. In response, Annabelle engineers introduced a new, cheaper, more easily produced frigate, the Lovela.
> 
> Many opponents of the Lovela were of the Federation’s Yurian dominant carrier-favoring admirals, the Permaisuri herself chief among them. They reasoned that many roles that a frigate can perform were more easily filled by the Federation’s fighter squadrons. Her supporters argued that this stance would void the Nakiha as well, and so the Lovela was reluctantly adopted as well. Annabelle shipwrights began production, and the Lovela’s low cost and manufacturing times, combined with Annabelle’s strong industrial base, eventually saw it outstripping the Nakiha in terms of population. When the expeditionary fleet made its way through the gate, Lovelas were among the first ships produced on the other side.
> 
> In spite of the initial misgivings, the Lovela’s induction into the fleet proved to be pivotal in the expedition's first years. Among the first opponents it faced were the Luddic Path’s swarm tactics. During the settlement of Favonius, the then-fledgling colony was attacked by a large number of Cerberus frigates. With few capital ships available and Nakiha patrols still en route, the only things standing between the colony and the swarm were the newly built Lovelas. Here it proved ideal, as its armor and firepower enabled it to outlast multiple Cerberus frigates while still being maneuverable enough to avoid torpedoes, despite being outnumbered 5 to 1. The defending Lovelas bought enough time for the defense fleet to organize and rout the enemy.
> 
> While still not as popular among frigate commanders as the Nakiha, the Lovela is regarded as legendary among the people of Favonius. Being the luxury hotspot of the UAF’s Persean home, this has led to a variety of local merchandise and tourist attractions based on them, the strangest of which being the first shipyard to produce them being called “The Gate of Heaven,” named as such after the release of the hit-song about the battle, “Flight of the Angels.”

### Lovela II (M) — `uaf_m_lovela`

- **Designation:** Heavy Frigate · **Size:** FRIGATE · **Tech:** Auroran Tech
- **Crew:** 25–65 · **Cargo:** 55 · **Fuel:** 43 · **Max burn:** 10 · **Phase/shield:** FRONT 180°
- **Hints/tags:** SHIP_WITH_MODULES / uaf_m_ship_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_militaryGrade
- **Variants:** uaf_m_lovela_assault “Assault”, uaf_m_lovela_multirole “Multirole”, uaf_m_lovela_standard “Standard”, uaf_m_lovela_suppressor “Suppressor”
- **Hull file:** `data/hulls/uaf_m_lovela.ship`

**Description:**

> Auroran High Command has always been hesitant to make use of new frigate designs since the Nakiha’s introduction. With the Unifying War still fresh in mind, Yurian shipbuilders were reluctant to share the Nakiha’s plans with foreign manufacturers, and could not keep up the now global demand for new frigates. In response, Annabelle engineers introduced a new, cheaper, more easily produced frigate, the Lovela.
> 
> Many opponents of the Lovela were of the Federation’s Yurian dominant carrier-favoring admirals, the Permaisuri herself chief among them. They reasoned that many roles that a frigate can perform were more easily filled by the Federation’s fighter squadrons. Her supporters argued that this stance would void the Nakiha as well, and so the Lovela was reluctantly adopted as well. Annabelle shipwrights began production, and the Lovela’s low cost and manufacturing times, combined with Annabelle’s strong industrial base, eventually saw it outstripping the Nakiha in terms of population. When the expeditionary fleet made its way through the gate, Lovelas were among the first ships produced on the other side.
> 
> In spite of the initial misgivings, the Lovela’s induction into the fleet proved to be pivotal in the expedition's first years. Among the first opponents it faced were the Luddic Path’s swarm tactics. During the settlement of Favonius, the then-fledgling colony was attacked by a large number of Cerberus frigates. With few capital ships available and Nakiha patrols still en route, the only things standing between the colony and the swarm were the newly built Lovelas. Here it proved ideal, as its armor and firepower enabled it to outlast multiple Cerberus frigates while still being maneuverable enough to avoid torpedoes, despite being outnumbered 5 to 1. The defending Lovelas bought enough time for the defense fleet to organize and rout the enemy.
> 
> While still not as popular among frigate commanders as the Nakiha, the Lovela is regarded as legendary among the people of Favonius. Being the luxury hotspot of the UAF’s Persean home, this has led to a variety of local merchandise and tourist attractions based on them, the strangest of which being the first shipyard to produce them being called “The Gate of Heaven,” named as such after the release of the hit-song about the battle, “Flight of the Angels.”
> 
> Its two forward mounts are upgraded to composite mediums, further enhancing its forward firepower potential.
> 
> This ship was given up-to-date military-grade upgrades and a unique camouflage pattern belonging to the Auroran Royal Navy's November Fleet which is led personally by the Queen of Yuria herself. Additional armor plating and durable protective coating were installed to enhance the survivability of this ship; albeit at the cost of slightly lowered maneuverability and speed due to additional weight.

### Armor Section (S) — `uaf_m_lovela_left_armor`

- **Designation:** Port Armor Section · **Size:** FRIGATE · **Tech:** Experimental Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE °
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_reflective_armor_ii
- **Variants:** uaf_m_lovela_left_armor_plating “Lovela Plating(L)”
- **Hull file:** `data/hulls/uaf_m_lovela_left_armor.ship`

### Armor Section (S) — `uaf_m_lovela_right_armor`

- **Designation:** Starboard Armor Section · **Size:** FRIGATE · **Tech:** Experimental Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE °
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_reflective_armor_ii
- **Variants:** uaf_m_lovela_right_armor_plating “Lovela Plating(R)”
- **Hull file:** `data/hulls/uaf_m_lovela_right_armor.ship`

### Lyora (MP) — `uaf_lyora_prototype`

- **Designation:** Prototype Destroyer · **Size:** DESTROYER · **Tech:** Experimental Auroran Tech
- **Crew:** 55–95 · **Cargo:** 80 · **Fuel:** 60 · **Max burn:** 9 · **Phase/shield:** FRONT 165°
- **Hints/tags:**  / uaf_prototype_bp
- **Built-in hullmods:** uaf_militaryGrade, uaf_auroranEngineering
- **Variants:** uaf_lyora_prototype_standard “Standard”, uaf_lyora_prototype_strike “Strike”
- **Hull file:** `data/hulls/uaf_lyora_prototype.ship`

**Description:**

> Developed after the United Aurora Federation’s arrival in the sector, this prototype destroyer is a highly specialized fleet disruption vessel. While she lacks direct firepower, its presence can be felt in any large fleet engagement. This is due to its signature weapon system’s unique properties, namely a unique implosion/explosion tandem warhead, earning it the nickname “The Lion’s Roar”. It was developed in response to the exotic technologies witnessed within the Persean Sector. What resists destruction from tactical breve strikes and copious saturation of projectiles, should be made reluctant to do so.
> 
> The Lyora is designed to break formations in large fleet engagements with its main armament. The large projectile is reinforced with heavy armor to carry its volatile payload into an enemy formation. The contents of this payload are rumored to be a weaponized by-product of classified Auroran research in the pastry industry. Detonation of this payload forms an extremely brief and unstable singularity, knocking out ship systems and pulling surrounding objects in. Following the implosion, a concussive blast scatters whatever mass has been collected. While absolutely devastating to a tight formation given the likely chance of violent collision, the Lion's Roar is somewhat ineffective at dealing with singular vessels as it lacks significant explosive power like its more potent anti-material cousin, Semibreve. The reinforced armor necessitates an enlarged engine that lacks the fine gimbal system of a typical anti-ship missile. Therefore, the Lyora captain should take into account the inertia of their vessel before firing the Lion's Roar. Field tests have determined that proficient usage of the weapon is difficult for an untrained captain, and sufficient caution should be used in deployment.
> 
> She followed a remarkably tempestuous development cycle. After the massive Auroran naval armor refurbishment and reclassification, several vessels had their classes updated to better reflect their roles within the fleet. Afterwards, the Auroran Navy found themselves without a single ship classified as a destroyer. Low ranking officials within the navy bantered that they'd never have a proper destroyer before they were all back on Aurora. Undeterred by jests, development of the Lyora demonstrated the resilience of the Auroran engineering teams assigned to the project. When design parameters became erratic, the fabled Armok Industries and Manufacturing (AIM) was called in to help finalize the blueprint. Despite the turbulent development, and limited production due to prototype design costs, she has become the first new destroyer class vessel within the newly re-organized Auroran Federation Navy.
> 
> This rare ship is part of the 'Prototypes' that are declined into main service of the Auroran Federation Navy, but still chosen to be produced in limited numbers. It is painted with the navy dazzle camouflage patterns with gold stripes along the forward bow to signify its prototype status.

### Pr. Super Nakiha (MP) — `uaf_super_nakiha_prototype`

- **Designation:** Destroyer Leader · **Size:** DESTROYER · **Tech:** Advanced Auroran Tech
- **Crew:** 60–100 · **Cargo:** 95 · **Fuel:** 75 · **Max burn:** 9 · **Phase/shield:** FRONT 180°
- **Hints/tags:**  / uaf_prototype_bp
- **Built-in hullmods:** uaf_militaryGrade, uaf_auroranEngineering, uaf_atmospheric_entry, uaf_super_nakiha_special_script
- **Variants:** uaf_super_nakiha_prototype_ace “Ace”, uaf_super_nakiha_prototype_advanced “Advanced”, uaf_super_nakiha_prototype_assault “Assault”
- **Hull file:** `data/hulls/uaf_super_nakiha_prototype.ship`

**Description:**

> There are no Auroran military personnel who do not believe the Nakiha is an exceptional design. Entering its fourth generation, Nakiha-class frigates are the backbone of the Auroran naval forces, largely because of its capability to enter and leave, or even land and take off from terran-sized planets without assistance from mass driver runways. This functionality played a crucial role in the defense of the homeworld during the Battle for Aurora, in which they were simultaneously deployed in conflicts from high orbit to stratosphere and every altitude in between. This nimble and versatile warship should never be underestimated by its foe, as it may hold a couple of reserve surprises specifically for the oblivious.
> 
> The latest variant of the venerable Nakiha class frigate, the Super Nakiha was the result of collaboration between a frigate ace squadron and the primary naval design bureau. Its increased size allows more room for advanced internal upgrades, such as high-performance cruiser-grade engines supported by an even more efficient power plant, giving it a far greater thrust to weight ratio than a ship its size ought to have. The expenses for such upgrades, however, have limited production, and while a dozen were planned to be produced, only three made it out of the prototype stage thus far. The ship class was rumored to be cursed when the first prototype destroyer was nearly annihilated by a freak friendly fire accident caused by another during live fire trials. No details regarding the incident ever surfaced as it was quickly covered up by the navy but regardless, a legend was born because of it.
> 
> This ship was given up-to-date military-grade upgrades and a unique camouflage pattern belonging to the Auroran Royal Navy's November Fleet, personally led by the Aeria Charlotte herself. Additional armor plating and durable protective coating were installed to enhance the survivability of this ship; albeit at the cost of slightly lowered maneuverability and speed due to additional weight.

### Seiichi (M) — `uaf_m_seiichi`

- **Designation:** Heavy Destroyer · **Size:** DESTROYER · **Tech:** Auroran Tech
- **Crew:** 70–110 · **Cargo:** 90 · **Fuel:** 70 · **Max burn:** 9 · **Phase/shield:** FRONT 155°
- **Hints/tags:**  / uaf_m_ship_bp
- **Built-in hullmods:** uaf_militaryGrade, uaf_auroranEngineering
- **Variants:** uaf_m_seiichi_assault “Assault”, uaf_m_seiichi_escort “Escort”, uaf_m_seiichi_standard “Standard”, uaf_m_seiichi_suppressor “Suppressor”, uaf_m_seiichi_tactical “Tactical”
- **Hull file:** `data/hulls/uaf_m_seiichi.ship`

**Description:**

> Seiichi is a class of destroyer designed and built by the former Ceyaian Space Engineering Bureau No. 196, now merged into a multi-national coalition of manufacturing companies under the leadership of a corporation known as Armok Industries and Manufacturing. For a long time, they served as the workhorse of the Auroran Navy, all the way up to the Battle of Aurora before being ultimately phased out by the jack-of-all-trades, the Nakiha class Frigate Leader.
> 
> With the outbreak of the war, the ship was hastily brought back into service in order to fill in the desperately needed role as a heavy hitter - something the first generation frigates were not capable of due to their lightweight design. Its heavy armor and armament proved to be invaluable as they allowed her to engage and stay in the fight much longer alongside the battlecruisers. By the time the navy gathered enough experience to introduce second generation ships, however, the outdated Seiichi had begun to show its age and has been relegated to support roles to this day.
> 
> This ship was given up-to-date military-grade upgrades and a unique camouflage pattern belonging to the Auroran Royal Navy's November Fleet which is led personally by the Queen of Yuria herself. Additional armor plating and durable protective coating were installed to enhance the survivability of this ship; albeit at the cost of slightly lowered maneuverability and speed due to additional weight.

### Seiichi Kai (M) — `uaf_m_seiichi_kai`

- **Designation:** Destroyer Leader · **Size:** DESTROYER · **Tech:** Auroran Tech
- **Crew:** 95–135 · **Cargo:** 115 · **Fuel:** 110 · **Max burn:** 10 · **Phase/shield:** FRONT 160°
- **Hints/tags:**  / uaf_military_rare_bp
- **Built-in hullmods:** uaf_militaryGrade, uaf_auroranEngineering, uaf_reflective_armor
- **Variants:** uaf_m_seiichi_kai_assault “Assault”, uaf_m_seiichi_kai_command “Command”, uaf_m_seiichi_kai_standard “Standard”, uaf_m_seiichi_kai_strike “Strike”, uaf_m_seiichi_kai_suppressor “Suppressor”
- **Hull file:** `data/hulls/uaf_m_seiichi_kai.ship`

**Description:**

> Seiichi is a class of destroyer designed and built by the former Ceyaian Space Engineering Bureau No. 196, now merged into a multi-national coalition of manufacturing companies under the leadership of a corporation known as Armok Industries and Manufacturing. For a long time, they served as the workhorse of the Auroran Navy, all the way up to the Battle of Aurora before being ultimately phased out by the jack-of-all-trades, the Nakiha class Frigate Leader.
> 
> In order to save time and funds on the development of a new heavy destroyer, AIM opted to update the Seiichi design. The new Seiichi-Kai was much larger than the original, barely qualifying as a destroyer. In addition to heavier armor and firepower, it also received a unique command suite capable of communicating with both modern Auroran ships and the more outdated systems found on the older Seiichi models. As a result, a Kai is often deployed to act as a command ship for Seiichi squadrons, improving their efficiency on the battlefield, despite their age.
> 
> This ship was given up-to-date military-grade upgrades and a unique camouflage pattern belonging to the Auroran Royal Navy's November Fleet which is led personally by the Queen of Yuria herself. Additional armor plating and durable protective coating were installed to enhance the survivability of this ship; albeit at the cost of slightly lowered maneuverability and speed due to additional weight.

### Vaharagiri (SP) — `uaf_ai_vaharagiri`

- **Designation:** Light Destroyer · **Size:** DESTROYER · **Tech:** Advanced Auroran Tech
- **Crew:** 50–80 · **Cargo:** 70 · **Fuel:** 70 · **Max burn:** 9 · **Phase/shield:** OMNI 120°
- **Hints/tags:**  / uaf_ai_ship_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_aegis_concord, uaf_automataSpec, uaf_atmospheric_entry
- **Variants:** uaf_ai_vaharagiri_assault “Assault”, uaf_ai_vaharagiri_disruptor “Disruptor”, uaf_ai_vaharagiri_standard “Standard”, uaf_ai_vaharagiri_support “Support”, uaf_ai_vaharagiri_tactical “Tactical”
- **Hull file:** `data/hulls/uaf_ai_vaharagiri.ship`

**Description:**

> While the introduction of the ever-popular Nakiha-class Frigate Leaders have carried the Auroran Navy since their introduction, their time in the Persean Sector has made it obvious to the Auroran Navy that destroyers still have a place even in space warfare, a class that has been largely ignored in favor of the maneuverability of frigates or the heavier firepower of cruisers and capitals. This has left a gap in the Auroran lineup that helps bring the two sides together, light enough to maintain its maneuverability, but heavy enough to bring cruisers to heel. The Vaharagiri was their answer to a popular demand for a hybrid support ship.
> 
> She is actually a major modification of another prototype destroyer, the Super Nakiha as she borrows several features from her which resulted in more power and increased operating range. The main difference between the Vaharagiri and the rest of the upcoming destroyer series are her main weapon mounts which can support all kinds of weaponry as a future-proof design. However, such advanced features consumed most of the internal space and added a ton of weight upon the hull. This was made possible only due to major compromises in terms of armor protection and overall structural integrity which should be manageable, so long as its captain makes good use of its shields.
> 
> This ship has been retrofitted and heavily modified to meet the specifications required by the Auroran Automata Expeditionary Division. It's equipped with the latest avionics and prototype upgrades, allowing it to outperform its predecessors while also a boasting lower sensor profile, thanks to the stealth technology behind its durable and unique AED coating.

### Vachasya (SP) — `uaf_ai_vachasya`

- **Designation:** Destroyer Leader · **Size:** DESTROYER · **Tech:** Advanced Auroran Tech
- **Crew:** 70–100 · **Cargo:** 115 · **Fuel:** 115 · **Max burn:** 9 · **Phase/shield:** OMNI 140°
- **Hints/tags:**  / uaf_automata_rare_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_automataSpec, uaf_aegis_concord
- **Variants:** uaf_ai_vachasya_assault “Assault”, uaf_ai_vachasya_command “Command”, uaf_ai_vachasya_standard “Standard”, uaf_ai_vachasya_suppressor “Suppressor”, uaf_ai_vachasya_tactical “Tactical”
- **Hull file:** `data/hulls/uaf_ai_vachasya.ship`

**Description:**

> Immediately after combat deployments of the recently commissioned Vaharagiri-class destroyers, reports and feedback regarding her performance convinced the Auroran Navy to revise and improve the design wherever possible. Additionally, the Auroran Navy was still unsure how to utilize these new ships, having spent so long relying on frigates and cruisers. Whilst working on fixes, the Navy decided that a revised design could fill the role of a destroyer leader instead, in order to improve coordination among the fleet to make up for the inexperience. Thus, after a remarkably short development cycle, the upgraded Vachasya-class destroyer soon enters service as a true multirole destroyer leader and serves alongside the smaller Vaharagiri-class destroyers.
> 
> The Vachasya-class destroyer features a number of revisions and improvements over the original Vaharagiri-class destroyer, being larger in size and sporting a revised layout, including an improved command suite for coordinating operations with accompanying Vahagiris. One of the key lessons learnt is that Vaharagiri’s radiators and engine blocks are particularly vulnerable during combat due to their placements at the wing sections. To address this vulnerability, as well as enhancing the reactor’s efficiency, a majority of Vachasya’s core ship systems like reactor and flux grids are moved to the centerline, thus freeing up space for extra mounts and thrusters to compensate. More importantly is the enlarged hull, which allows for improvement in flux management and addressing some of the structural problems. Thus, Vasachya’s hull is more space efficient, allowing for the mounting of a better shield generator and additional weaponry, while still being able to provide reliable coordination efforts to her assigned escorts. The improvements, whilst seemingly minor, turned the design into a reliable multirole destroyer, whether the task be escorting, screening or hunting. 
> 
> This ship has been retrofitted and heavily modified to meet the specifications required by the Auroran Automata Expeditionary Division. It's equipped with the latest avionics and prototype upgrades, allowing it to outperform its predecessors while also a boasting lower sensor profile, thanks to the stealth technology behind its durable and unique AED coating.

### Straffia — `uaf_straffia`

- **Designation:** Drone Destroyer · **Size:** DESTROYER · **Tech:** Auroran Tech
- **Crew:** 50–60 · **Cargo:** 65 · **Fuel:** 65 · **Max burn:** 9 · **Phase/shield:** FRONT 180°
- **Hints/tags:**  / uaf_ship_bp
- **Built-in hullmods:** uaf_auroranEngineering
- **Variants:** uaf_straffia_defense “Defense”, uaf_straffia_standard “Standard”
- **Hull file:** `data/hulls/uaf_straffia.ship`

**Description:**

> The Straffia is one of the United Aurora Federation’s first forays into automated warfare. Built by Armok Industries and Manufacturing for deep space reconnaissance, it was these dutiful drone ships that first encountered the Federation’s new adversaries at the gate. Only armed for self defence, they were quickly dispatched, but not before they sent back crucial information: The Federation was not alone in space.
> 
> Following the Battle of Aurora and subsequent expedition into the Persean Sector, the Federation was in dire need of new information regarding their surroundings. With a scant few resources to spare, AIM opted to re-introduce the Straffia as a picket ship. These new Straffias were altered from their pre-expedition counterparts, being somewhat larger to accommodate new missile batteries for taking on larger vessels. This has come at a cost: self-maintenance equipment was sacrificed, dramatically lowering its operational range away from a friendly fleet, and  it has been known to explode spectacularly when shot due to the new missile magazines occupying a disproportionally large amount of space on board.

### Moraffia — `uaf_moraffia`

- **Designation:** Drone Destroyer · **Size:** DESTROYER · **Tech:** Auroran Tech
- **Crew:** 115–150 · **Cargo:** 100 · **Fuel:** 60 · **Max burn:** 9 · **Phase/shield:** FRONT 150°
- **Hints/tags:**  / uaf_ship_bp
- **Built-in hullmods:** uaf_auroranEngineering
- **Built-in wings:** uaf_drone_ribut
- **Variants:** uaf_moraffia_command “Command”, uaf_moraffia_standard “Standard”
- **Hull file:** `data/hulls/uaf_moraffia.ship`

**Description:**

> The Moraffia is an unconventional, lightly armed warship designed by an independent group of captains and accepted into production by the Armok Industries and Manufacturing. Making it the Federation’s second official entry into the automated warfare doctrine. Whilst there were an excellent variety of choices among the existing ship roster, none of them would satisfy the demands of a ship that can carry supplies with extended range for a lengthy expedition. This led to the creation of Moraffia to serve as an alternative choice as an AWACS platform of a light carrier squadron in place of the much larger and more expensive Eyeseau, or serve as the lead escort of a logistic fleet. The Moraffia is also able to support the fleet by deploying long range drones mounting the reliable Tona-I railgun, allowing it to pressure the shields of much larger vessels at a safe distance.
> 
> While the Straffia proved to be excellent scouts and pickets, the Federation still struggled to coordinate large groups of them. The Moraffia as a result became a sort of mothership. Commands are given to the Moraffia, which then calculates and assigns its subordinate Straffias accordingly. Additionally, these capabilities were able to be shared with manned vessels as well, allowing the Moraffia to pair with a Minoria, granting it similar command and control capabilities to more capable carriers. While the scouting role has largely been ceded to the Nakihas following the colonization of Aurora, Moraffias are still deployed to organize and support Straffia patrols on the fringes of Auroran territories.

### Moraffia II (SE) — `uaf_moraffia_ii`

- **Designation:** Exploration Ship · **Size:** DESTROYER · **Tech:** Experimental Auroran Tech
- **Crew:** 90–180 · **Cargo:** 200 · **Fuel:** 100 · **Max burn:** 9 · **Phase/shield:** FRONT 150°
- **Hints/tags:**  / uaf_prototype_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_atmospheric_entry, surveying_equipment
- **Built-in wings:** uaf_drone_sokhuri
- **Variants:** uaf_moraffia_ii_command “Command”, uaf_moraffia_ii_explorer “Explorer”
- **Hull file:** `data/hulls/uaf_moraffia_ii.ship`

**Description:**

> The Moraffia is an unconventional, lightly armed warship designed by an independent group of captains and accepted into production by the Armok Industries and Manufacturing. Making it the Federation’s second official entry into the automated warfare doctrine. Whilst there were an excellent variety of choices among the existing ship roster, none of them would satisfy the demands of a ship that can carry supplies with extended range for a lengthy expedition. This led to the creation of Moraffia to serve as an alternative choice as an AWACS platform of a light carrier squadron in place of the much larger and more expensive Eyeseau, or serve as the lead escort of a logistic fleet. The Moraffia is also able to support the fleet by deploying long range drones mounting the reliable Tona-I railgun, allowing it to pressure the shields of much larger vessels at a safe distance.
> 
> Moraffia II on the other hand is a new limited production variant, meant to compete against the Scinaut class Science Ship with several notable advantages. In order to be more capable of defending itself on lone scouting missions, its railgun drones have been traded for a more general purpose combat drone. Larger and more armored, these drones require additional space for storage and manufacturing. As a result, some of the redundancies and non-vital components were taken off the ship to maintain the ship’s relatively small profile.

### Sentry (CY/MP) — `uaf_cy_sentry`

- **Designation:** Elite Artillery Cruiser · **Size:** CRUISER · **Tech:** Experimental Auroran Tech
- **Crew:** 65–110 · **Cargo:** 110 · **Fuel:** 80 · **Max burn:** 9 · **Phase/shield:** OMNI 75°
- **Hints/tags:**  / uaf_prototype_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_automataSpec, uaf_atmospheric_entry
- **Variants:** uaf_cy_sentry_prototype “Prototype”
- **Hull file:** `data/hulls/uaf_cy_sentry.ship`

**Description:**

> Prior to the introduction of the Reisen, the Auroran Navy was in dire need of a ship that could  participate in extended long-distance engagements. With the Fusoreina still in development, and several cycles before the Reisen would be designed, the Auroran Navy decided that instead it would shorten engagement times by creating a weapon that could devastate ships in one shot.
> 
> A scaled up version of the existing Tona-series railgun, the Tona-IV proved to be remarkably effective. Delivering a powerful projectile that could penetrate clean through an enemy ship, and virtually shattering any shield it came across, the Tona-IV would be slated for use in devastating enemy capital ships and orbital defenses. Unfortunately, in order to meet expectations, the weapon became far too large to mount on existing ships, defeating the purpose of the project. Unwilling to let these capital killers go to waste, the Auroran Navy hastily designed the Sentry artillery cruiser. Designed around the Tona-IV, the original Sentry was little more than a set of engines strapped to the cannon itself. Nonetheless, properly escorted, she proved extraordinarily efficient at dealing with capital ships in live fire exercises. In order to ensure she could operate semi-autonomously, the Sentry received various upgrades, including point defenses and an MLRS system for engaging small to mid-size targets at closer ranges.
> 
> Learning from the Tona-IV, the Auroran Navy used the lessons learned in the development of the Sentry to create the Phenex railcannon turret. While smaller, she was still effective enough to pass clean through ships, and would be mounted on the future dreadnought, the Solvernia. The Sentry performed admirably at the Battle of Aurora, and while she shined in her given role, it reminded naval planners of her glaring weakness: her limited firing arcs. Having lost her escorts in the chaos, the Sentry was prone to being outmaneuvered and destroyed. After the battle, the Fusoreina would finish development, and the Reisen would enter the prototyping stage. The Sentry would resume production, but only in limited quantities. They now stand vigil over the Federation’s bases.
> 
> “You may fire when ready.” Captain Will “Huff” Tolkin
> 
> This variant of the Sentry serves as a mobile anti-ship battery. Unlike the standard variant that stands vigils over the Federation’s various footholds in space, this one sacrifices two of its missile launchers for the facilities needed to mount and operate a second railcannon. This makes the Sentry exceptionally dangerous to enemy capital ships, where its cannons can be fired in an alternating pattern for constant shield pressure, or together for an immense alpha strike to destroy enemy shields. This rare ship is part of the 'Prototypes' that are declined into service of the Auroran Federation Navy, but still chosen to be produced in limited numbers.

### Sentry (M) — `uaf_m_sentry`

- **Designation:** Artillery Cruiser · **Size:** CRUISER · **Tech:** Experimental Auroran Tech
- **Crew:** 75–220 · **Cargo:** 175 · **Fuel:** 110 · **Max burn:** 8 · **Phase/shield:** FRONT 120°
- **Hints/tags:**  / uaf_standard_rare_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_atmospheric_entry, uaf_enhanced_pd
- **Variants:** uaf_m_sentry_prototype “Prototype”
- **Hull file:** `data/hulls/uaf_m_sentry.ship`

**Description:**

> Prior to the introduction of the Reisen, the Auroran Navy was in dire need of a ship that could  participate in extended long-distance engagements. With the Fusoreina still in development, and several cycles before the Reisen would be designed, the Auroran Navy decided that instead it would shorten engagement times by creating a weapon that could devastate ships in one shot.
> 
> A scaled up version of the existing Tona-series railgun, the Tona-IV proved to be remarkably effective. Delivering a powerful projectile that could penetrate clean through an enemy ship, and virtually shattering any shield it came across, the Tona-IV would be slated for use in devastating enemy capital ships and orbital defenses. Unfortunately, in order to meet expectations, the weapon became far too large to mount on existing ships, defeating the purpose of the project. Unwilling to let these capital killers go to waste, the Auroran Navy hastily designed the Sentry artillery cruiser. Designed around the Tona-IV, the original Sentry was little more than a set of engines strapped to the cannon itself. Nonetheless, properly escorted, she proved extraordinarily efficient at dealing with capital ships in live fire exercises. In order to ensure she could operate semi-autonomously, the Sentry received various upgrades, including point defenses and an MLRS system for engaging small to mid-size targets at closer ranges.
> 
> Learning from the Tona-IV, the Auroran Navy used the lessons learned in the development of the Sentry to create the Phenex railcannon turret. While smaller, she was still effective enough to pass clean through ships, and would be mounted on the future dreadnought, the Solvernia. The Sentry performed admirably at the Battle of Aurora, and while she shined in her given role, it reminded naval planners of her glaring weakness: her limited firing arcs. Having lost her escorts in the chaos, the Sentry was prone to being outmaneuvered and destroyed. After the battle, the Fusoreina would finish development, and the Reisen would enter the prototyping stage. The Sentry would resume production, but only in limited quantities. They now stand vigil over the Federation’s bases.
> 
> “You may fire when ready.” Captain Will “Huff” Tolkin
> 
> This variant of the Sentry primarily serves as a fleet support weapon, primarily as an anti-strike platform. Armed with 4 Sakura VLS missile batteries, this Sentry can flood the battlespace with numerous missiles, making approaching it with small ships and strikecraft an incredibly risky endeavour. This variant would first see deployment at Federation bases shortly after the Battle of Aurora. This rare ship is part of the 'Prototypes' that are declined into service of the Auroran Federation Navy, but still chosen to be produced in limited numbers.

### Rama — `uaf_rama_corvette`

- **Designation:** Corvette · **Size:** FRIGATE · **Tech:** Auroran Tech
- **Crew:** 15–30 · **Cargo:** 50 · **Fuel:** 20 · **Max burn:** 10 · **Phase/shield:** FRONT 200°
- **Hints/tags:**  / uaf_ship_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_atmospheric_entry
- **Variants:** uaf_rama_corvette_raider “Raider”, uaf_rama_corvette_standard “Standard”, uaf_rama_corvette_suppressor “Suppressor”, uaf_rama_corvette_tactical “Tactical”
- **Hull file:** `data/hulls/uaf_rama_corvette.ship`

**Description:**

> The Rama-class corvette is the smallest, fastest vessel designed for combat within the UAF’s fleet. Designed by Yuria to chase down Annabelle blockade runners, she finished development too late to play any significant role in the Unifying War. The finished plans for the Rama would remain shelved until the Expedition Fleet’s foray into the Persean Sector.
> 
> Prior to the introduction of the Rama to their shipyards, the United Auroran Federation believed that the Nakiha could handle just about any non-capital ship threat, as it had during the Battle of Aurora. However, on this side of the Gate, the Federation faced new opponents, ones who weren’t so reliant on larger vessels: pirates and the Luddic Path. Chief among the ships fielded by these factions were the nimble Cerberus frigate, ships capable of dancing around even the Nakiha. Annabelle engineers provided their own solution, the cheap and relatively heavily armored Lovela. However, while the Lovela could hold its own against the Cerberus, it lacked the required speed and agility to chase them down, meaning they were forced to remain close to the colonies they protected.
> 
> The revitalization of the Rama project began when AER-1A was searching for a better means to combat the frigate swarms when she encountered the plans in an old archive. Quickly assessing the vessel's strengths, AER-1A began deploying the Rama as a pursuit ship against the Cerberus frigate. Seeing its effectiveness in combat, Auroran High Command adopted the Rama, where it began serving as a substitute for fighter escort as well.

### Rama II (SP) — `uaf_ai_rama_corvette`

- **Designation:** Elite Corvette · **Size:** FRIGATE · **Tech:** Experimental Auroran Tech
- **Crew:** 8–30 · **Cargo:** 50 · **Fuel:** 25 · **Max burn:** 12 · **Phase/shield:** OMNI 100°
- **Hints/tags:**  / uaf_ai_ship_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_automataSpec, uaf_atmospheric_entry
- **Variants:** uaf_ai_rama_corvette_assault “Assault”, uaf_ai_rama_corvette_edgerunner “Edgerunner”, uaf_ai_rama_corvette_spearhead “Spearhead”, uaf_ai_rama_corvette_standard “Standard”, uaf_ai_rama_corvette_tactical “Tactical”
- **Hull file:** `data/hulls/uaf_ai_rama_corvette.ship`

**Description:**

> The Rama-class corvette is the smallest, fastest vessel designed for combat within the UAF’s fleet. Designed by Yuria to chase down Annabelle blockade runners, she finished development too late to play any significant role in the Unifying War. The finished plans for the Rama would remain shelved until the Expedition Fleet’s foray into the Persean Sector.
> 
> Prior to the introduction of the Rama to their shipyards, the United Auroran Federation believed that the Nakiha could handle just about any non-capital ship threat, as it had during the Battle of Aurora. However, on this side of the Gate, the Federation faced new opponents, ones who weren’t so reliant on larger vessels: pirates and the Luddic Path. Chief among the ships fielded by these factions were the nimble Cerberus frigate, ships capable of dancing around even the Nakiha. Annabelle engineers provided their own solution, the cheap and relatively heavily armored Lovela. However, while the Lovela could hold its own against the Cerberus, it lacked the required speed and agility to chase them down, meaning they were forced to remain close to the colonies they protected.
> 
> The revitalization of the Rama project began when AER-1A was searching for a better means to combat the frigate swarms when she encountered the plans in an old archive. Quickly assessing the vessel's strengths, AER-1A began deploying the Rama as a pursuit ship against the Cerberus frigate. Seeing its effectiveness in combat, Auroran High Command adopted the Rama, where it began serving as a substitute for fighter escort as well.
> 
> 
> This ship has been retrofitted and heavily modified to meet the specifications required by the Auroran Automata Expeditionary Division. It's equipped with the latest avionics and prototype upgrades, allowing it to outperform its predecessors while also a boasting lower sensor profile, thanks to the stealth technology behind its durable and unique AED coating.

### Neuxoria II (SP) — `uaf_ai_neuxoria`

- **Designation:** Elite Fleet Supercarrier · **Size:** CAPITAL_SHIP · **Tech:** Advanced Auroran Tech
- **Crew:** 650–1500 · **Cargo:** 450 · **Fuel:** 450 · **Max burn:** 8 · **Phase/shield:** OMNI 95°
- **Hints/tags:** CARRIER / uaf_automata_rare_bp
- **Built-in hullmods:** uaf_supercap_engineering, uaf_automataSpec, uaf_atmospheric_entry, uaf_royal_arithmetic_sys, uaf_royal_arithmetic_control_configurator
- **Variants:** uaf_ai_neuxoria_bomber “Bomber”, uaf_ai_neuxoria_mothership “Mothership”, uaf_ai_neuxoria_strategic “Strategic”, uaf_ai_neuxoria_strike “Strike”, uaf_ai_neuxoria_superiority “Superiority”
- **Hull file:** `data/hulls/uaf_ai_neuxoria.ship`

**Description:**

> Automata ships are designed to maintain a low sensor profile and to survey the unknown reaches of hyperspace. While Novaeria would be appointed as the Division flagship, her sheer size prevented her from hiding effectively. Seeking to provide the same capabilities scaled down to be more practical and economical, the Auroran Expeditionary Automata Division began development on their first dedicated ship following this doctrine, the Neuxoria.
> 
> Many of the design features included on the Neuxoria were lessons learned from other carriers in the Federations arsenal. Years of development allowed many of the aircraft servicing facilities to be automated or scaled down, allowing for increased hangar space. In addition, the Automata conversion of existing Auroran ships helped refine Neuko programming, allowing for reduced crew sizes and better aircraft maintenance routines. These upgrades reduced her power consumption, indirectly contributing to her smaller sensor profile on top of her standard Automata stealth technologies.
> 
> Arguably her most important upgrade was the sensor suite. Originally developed for Novaeria, the Neuxoria received a powerful data-uplink array, allowing to network with all her fighters, allowing her to coordinate attacks with frightening precision. Swift for a capital ship of her size, she can effectively disengage much faster than her November counterpart. Combined with her stealth capabilities, the Neuxoria has become a frightening presence on the battlefield… or rather lack of presence. As a result, while she is designed to support exploration expeditions, it is not uncommon for the Neuxoria to be pressed into service for black operations, due to her ability to strike swiftly with her aircraft and seemingly fade away.
> 
> This ship has been retrofitted and heavily modified to meet the specifications required by the Auroran Automata Expeditionary Division. It's equipped with the latest avionics and prototype upgrades, allowing it to outperform its predecessors while also a boasting lower sensor profile, thanks to the stealth technology behind its durable and unique AED coating.

### Zepporia III (M) — `uaf_m_zepporia`

- **Designation:** Fleet Supercarrier · **Size:** CAPITAL_SHIP · **Tech:** Auroran Tech
- **Crew:** 850–1500 · **Cargo:** 450 · **Fuel:** 450 · **Max burn:** 7 · **Phase/shield:** FRONT 180°
- **Hints/tags:** CARRIER, COMBAT, SHIP_WITH_MODULES / uaf_military_rare_bp
- **Built-in hullmods:** uaf_supercap_engineering, uaf_melodyEngine, uaf_militaryGrade
- **Variants:** uaf_m_zepporia_assault “Assault”, uaf_m_zepporia_bomber “Bomber”, uaf_m_zepporia_radical “Radical”, uaf_m_zepporia_strategic “Strategic”, uaf_m_zepporia_strike “Strike”, uaf_m_zepporia_superiority “Superiority”
- **Hull file:** `data/hulls/uaf_m_zepporia.ship`

**Description:**

> The Battle of Aurora provided many lessons for the Federation Navy. While it was won on the backs of the Nakiha frigates and Exoria carriers, the Exoria proved to be woefully ill-equipped for withstanding the firepower of capital ship, meaning Auroran defense fleets had a very real possibility of having their air power crippled if the enemy focused the hapless carrier. With a need for a carrier that could support the Solvernia in the main battle line, the Royal November Fleet set out to design the Zepporia-II fleet battle carrier.
> 
> The Zepporia was built with the focus of holding her ground. She is even capable of maintaining a virtually constant air presence, as her streamlined launch and recovery systems allow for swift re-arming times.Her pilots are some of the best the Federation has to offer, trained in evasive maneuvers ensuring a high survival rate. It is not uncommon for Zepporias to be home to multiple fighter ace squadrons. But the true testament to her might is actually her survivability. Boasting armor similar to a Reisen, and protected by Reflecta-II armor plates, the Zepporia is capable of going toe-to-toe even with proper battleships.
> 
> This focus on defense has had a crippling effect on her mobility: She is slower than even the Reisen battleships. However, once she’s entrenched, she is virtually unmovable, earning her place as the Shield of Aurora, in orbit over the UAF's new home. 
> 
> This ship was given up-to-date military-grade upgrades and a unique camouflage pattern belonging to the Auroran Royal Navy's November Fleet which is led personally by the Queen of Yuria herself. Additional armor plating and durable protective coating were installed to enhance the survivability of this ship; albeit at the cost of slightly lowered maneuverability and speed due to additional weight.

### Armor Section (ZS) — `uaf_m_zepporia_armor_1`

- **Designation:** Armor Section · **Size:** FRIGATE · **Tech:** Experimental Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE °
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_reflective_armor_ii
- **Variants:** uaf_m_zepporia_armor_1_plating “Reflecta Light Plating”
- **Hull file:** `data/hulls/uaf_m_zepporia_armor_1.ship`

### Armor Section (L) — `uaf_m_zepporia_left_armor`

- **Designation:** Armor Section · **Size:** FRIGATE · **Tech:** Experimental Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE °
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_reflective_armor_ii
- **Variants:** uaf_m_zepporia_left_armor_plating “Reflecta Heavy Plating”
- **Hull file:** `data/hulls/uaf_m_zepporia_left_armor.ship`

### Armor Section (L) — `uaf_m_zepporia_right_armor`

- **Designation:** Armor Section · **Size:** FRIGATE · **Tech:** Experimental Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE °
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_reflective_armor_ii
- **Variants:** uaf_m_zepporia_right_armor_plating “Reflect Heavy Plating”
- **Hull file:** `data/hulls/uaf_m_zepporia_right_armor.ship`

### Constelyria (SBR) — `uaf_sbr_constelyria`

- **Designation:** Supercarrier · **Size:** CAPITAL_SHIP · **Tech:** Captured Auroran Tech
- **Crew:** 695–1100 · **Cargo:** 300 · **Fuel:** 250 · **Max burn:** 7 · **Phase/shield:** FRONT 150°
- **Hints/tags:** CARRIER, COMBAT / uaf_prototype_bp
- **Built-in hullmods:** uaf_supercap_engineering, uaf_militaryGrade
- **Variants:** uaf_sbr_constelyria_standard “Standard”
- **Hull file:** `data/hulls/uaf_sbr_constelyria.ship`

**Description:**

> The widespread piracy problem along the Freedom’s Passage saw the United Aurora Federation cooperated with the Southwestern Worlds in conducting anti-piracy operations, particularly with the San Batavia Republic. When a Zepporia-class supercarrier undergoing anti-piracy operations suffered a devastating ambush from a barrage of Reaper torpedoes and rendered inoperable, the wreck was towed to the nearest system, which was the Europa Star System. Assessment at Vareendal Military Shipyard originally deemed her as “irreparable”, citing the extensive damage where “practically half of her hull was gone” and thus slated for scrapping. However, interests in repurposing the “still somewhat intact” hull convinced the Stadhouder of SBR, Clarisse van den Graaf, to instead favour her rebuild into an assault supercarrier capable of supplementing the existing Morningstar-class supercarriers. Further discussions between the Aurorans and the San Batavians thus resulted in the Constelyria assault supercarrier.
> 
> The overhaul, repair and refit works at Vareendal saw the Zepporia’s design radically changed into an unique blend of Auroran and San Batavian design philosophies. The lost portions of the hull were reworked and replaced with San Batavian parts and systems, notably those related to her carrier operations. Exposed and angled flight decks and the advanced Recall Device ship systems were her key reworks, allowing rapid deployment of strikecrafts. Extensive overhaul and improvements to the hangar system allowed for both the implementation of Auroran and San Batavian strikecraft doctrines, further increasing efficiency and reducing crew requirement. However, the modified hull structure and lacks of Reflecta-II armour plates meant the Constelyria’s protection was inferior compared to the original Zepporia. At some point, the experimental Garuda 808 XLC positron cannon was fitted onboard as a frontal spinal weapon, solidifying her role as an assault supercarrier. 
> 
> The Constelyria re-entered service as a San Batavia Republican Navy’s battlecarrier and participated in anti-piracy operations until her eventual repatriation back to the Aurorans. The spinal cannon proved to be remarkably popular amongst the San Batavians as well as the Aurorans who witnessed the cannon in action. Proposals for future battlecarriers to adopt a similar approach or upgrading existing Zepporia to the Constelyria still persist to this day.

### Mooparia (YRN) — `uaf_yrn_mooparia`

- **Designation:** Royal Fleet Supercarrier · **Size:** CAPITAL_SHIP · **Tech:** Advanced Auroran Tech
- **Crew:** 800–1700 · **Cargo:** 500 · **Fuel:** 600 · **Max burn:** 7 · **Phase/shield:** OMNI 95°
- **Hints/tags:** CARRIER, SHIP_WITH_MODULES, HIDE_IN_CODEX / uaf_elite_bp
- **Built-in hullmods:** uaf_adaptive_elite_command, uaf_atmospheric_entry, uaf_core_hangar_control
- **Variants:** uaf_yrn_mooparia_attacker “Attacker”, uaf_yrn_mooparia_mothership “Mothership”, uaf_yrn_mooparia_strategic “Strategic”, uaf_yrn_mooparia_superiority “Superiority”
- **Hull file:** `data/hulls/uaf_yrn_mooparia.ship`

**Description:**

> Prior to the introduction of the Zepporia class fleet carriers, the Milkydromeda class were the primary fleet carriers of the United Aurora Federation. Built with the lessons of Yurian naval domination during the Unifying War in mind, the Milkydromeda class fielded one of the largest strikecraft compliments ever known. Inside the ship, absurd amounts of personnel and equipment have been dedicated solely to arming and servicing the hundreds of strike craft on board, allowing for even the most heavily armed strikecraft to be armed and prepped for launch on a moments’ notice.
> 
> The massive flight deck is not just for show. Sporting numerous launch and retrieval systems, she can launch and recover an astounding number of squadrons simultaneously. Beneath that, two decks worth of hangars, one doubling as a secondary flight deck, allowing for a second set of squadrons to be launched, effectively doubling the amount in the air at any given time. The ship also maintains two flight controllers, one located on the island on the main flight deck, and another on the lower flight deck. This allows for multiple orders to be given to the squadrons simultaneously. The spacious hangars and specialized workshops also allow for proper care and maintenance of the Federation’s numerous models of gunships far from home, allowing the Milkydromeda class to carry some of the heaviest airborne firepower available with only one downside. Despite her stellar performance as a carrier, her focus on carrying and maintaining all varieties of strikecraft leaves her with woefully inadequate point-defense systems. This left the ship vulnerable to harassment, requiring large numbers of escorts to keep her safe. While this may have been suitable for the aquatic navy of the Unifying War, in the age of three-dimensional combat, this weakness was magnified. As such, the Milkydromeda-class fleet carrier was not suitable as an escort to Solvernia. The Milkydromeda-class carriers were left behind at Aurora during the expedition to the Persean Sector. Mostly.
> 
> The Mooparia is the sole Milkydromeda class carrier in the Sector. Present at the Battle of Aurora as the flagship of the Misthaven fleet, she has seen her fair share of combat. While in transit to join the Solvernia on the expedition to the Persean Sector, the flag of Misthaven was transferred to one of the new Zepporia class carriers. With no time to arrange for berthing at Aurora, the Mooparia was instead given the task of acting as a strikecraft tender, carrying vast amounts of spare Auroran strikecraft for the Zepporias within the expedition fleet. With the Federation stranded for the time being, she has since been relegated as a training facility for new pilots, though her systems remain ready for war, should the need arise.

### (module) — `uaf_yrn_mooparia_module`

- **Designation:** Support Deck Section · **Size:** FRIGATE · **Tech:** Advanced Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE 0°
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_supercap_engineering, reduced_explosion, always_detaches, uaf_adaptive_elite_command
- **Variants:** uaf_yrn_mooparia_module_advanced “Advanced”, uaf_yrn_mooparia_module_bomber “Bomber”, uaf_yrn_mooparia_module_strategic “Strategic”, uaf_yrn_mooparia_module_superiority “Superiority”, uaf_yrn_mooparia_module_supremacy “Supremacy”
- **Hull file:** `data/hulls/uaf_yrn_mooparia_module.ship`

### Novayu (M) — `uaf_novayu`

- **Designation:** Frigate · **Size:** FRIGATE · **Tech:** Auroran Tech
- **Crew:** 20–55 · **Cargo:** 30 · **Fuel:** 20 · **Max burn:** 10 · **Phase/shield:** FRONT 210°
- **Hints/tags:**  / uaf_ship_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_ordnanceAssembly, uaf_militaryGrade
- **Variants:** uaf_novayu_assault “Assault”, uaf_novayu_escort “Escort”, uaf_novayu_standard “Standard”, uaf_novayu_strike “Strike”, uaf_novayu_suppressor “Suppressor”
- **Hull file:** `data/hulls/uaf_novayu.ship`

**Description:**

> When designing their first frigate, there was a heated debate on whether she should be armed with ballistic weaponry, or missile hardpoints. In a bizarre twist, the Auroran Navy actually adopted both. The ballistic variant would become the famous Nakiha-series of frigates. The design for the missile variant would be shelved… until the Battle of Aurora witnessed the birth of the Purcellyra series of missile battlecruisers. With missile weaponry seeing viable use in warfare, the Auroran Navy sought to scale down the Purcellyra into a smaller, but still just as deadly package. Ship designers returned to the abandoned missile frigate, and within a few months, the Novayu was born.
> 
> She shares more in common with the Nakiha than just her role. The Novayu also has a great deal of flexibility. She performs a wide variety of roles, ranging from assisting from long range with powerful anti-shield missiles such as the Amazoch kinetic torpedo, closing to deliver swift finishing blows against crippled targets with the Exoscar anti-ship torpedo, or providing fighter screening for the squadron with Chorus anti-air batteries. It is not uncommon for multiple variants of Novayu to cover multiple positions within the formation.
> 
> The Novayu is not deployed as the core of a frigate squadron like the Nakiha. Realizing that missiles cannot perform as consistently as ballistic weaponry, the Novayu has instead been deployed in support of her sister ships. As a result, she tends to be rarer than the Nakiha, but is nonetheless invaluable to the Federation’s fast response squadrons.
> 
> “Fire the missiles! Fire them again! Fire them ALL!” - Commander Mungsk

### Rillaru — `uaf_rillaru`

- **Designation:** Battlecruiser · **Size:** CAPITAL_SHIP · **Tech:** Auroran Tech
- **Crew:** 400–825 · **Cargo:** 270 · **Fuel:** 500 · **Max burn:** 8 · **Phase/shield:** FRONT 180°
- **Hints/tags:**  / uaf_standard_rare_bp
- **Built-in hullmods:** uaf_auroranEngineering
- **Variants:** uaf_rillaru_assault “Assault”, uaf_rillaru_frontline “Frontline”, uaf_rillaru_raider “Raider”, uaf_rillaru_standard “Standard”, uaf_rillaru_suppressor “Suppressor”, uaf_rillaru_tactical “Tactical”
- **Hull file:** `data/hulls/uaf_rillaru.ship`

**Description:**

> Since the Auroran Federation’s arrival in the Sector, the Rillaru has become the standard by which battlecruisers are judged in the southern Persean Sector, whether its natives like it or not. Famously known for versatility in terms of firepower and agility, along with sleek design aesthetics, Rillaru is the most reliable capital ship to have ever served the Auroran Federation Navy, as well as being a favorite amongst crews and their officers alike. 
> 
> While not as durable or as powerful as the Reisen, half of the fleet admirals and captains of the Auroran Navy favor the Rillaru as their flagship, regardless of the fleet composition or formation. What it sacrifices in durability, it makes up for in maneuverability, being incredibly nimble for a ship of her size, able to navigate through large-scale engagements for favorable positions of attack with ease. Captains should not underestimate her firepower either, as she maintains enough firepower to engage any ship from virtually any angle. In the hands of a skilled captain it’s possible to engage in duels with proper battleships and prevail.

### Rillaru II (SP) — `uaf_ai_rillaru`

- **Designation:** Elite Battlecruiser · **Size:** CAPITAL_SHIP · **Tech:** Advanced Auroran Tech
- **Crew:** 325–700 · **Cargo:** 225 · **Fuel:** 650 · **Max burn:** 9 · **Phase/shield:** OMNI 115°
- **Hints/tags:**  / uaf_automata_rare_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_automataSpec, uaf_atmospheric_entry, do_not_back_off
- **Variants:** uaf_ai_rillaru_assault “Assault”, uaf_ai_rillaru_edgerunner “Edgerunner”, uaf_ai_rillaru_experimental “Experimental”, uaf_ai_rillaru_raider “Raider”, uaf_ai_rillaru_spearhead “Spearhead”, uaf_ai_rillaru_standard “Standard”
- **Hull file:** `data/hulls/uaf_ai_rillaru.ship`

**Description:**

> Since the Auroran Federation’s arrival in the Sector, the Rillaru has become the standard by which battlecruisers are judged in the southern Persean Sector, whether its natives like it or not. Famously known for versatility in terms of firepower and agility, along with sleek design aesthetics, Rillaru is the most reliable capital ship to have ever served the Auroran Federation Navy, as well as being a favorite amongst crews and their officers alike. 
> 
> While not as durable or as powerful as the Reisen, half of the fleet admirals and captains of the Auroran Navy favor the Rillaru as their flagship, regardless of the fleet composition or formation. What it sacrifices in durability, it makes up for in maneuverability, being incredibly nimble for a ship of her size, able to navigate through large-scale engagements for favorable positions of attack with ease. Captains should not underestimate her firepower either, as she maintains enough firepower to engage any ship from virtually any angle. In the hands of a skilled captain it’s possible to engage in duels with proper battleships and prevail.
> 
> A rare variant of the Rillaru, this post-production battlecruiser was upgraded with extended side-mounted weapon platforms next to its flight decks. It is also installed with a reverse-engineered phase skimmer system which would give her unparalleled agility unlike its stock version.
> 
> This ship has been retrofitted and heavily modified to meet the specifications required by the Auroran Automata Expeditionary Division. It's equipped with the latest avionics and prototype upgrades, allowing it to outperform its predecessors while also a boasting lower sensor profile, thanks to the stealth technology behind its durable and unique AED coating.

### Aeria Charlotte (YRN) — `uaf_yrn_aeria_charlotte`

- **Designation:** Royal Battlecruiser · **Size:** CAPITAL_SHIP · **Tech:** Advanced Auroran Tech
- **Crew:** 325–675 · **Cargo:** 200 · **Fuel:** 500 · **Max burn:** 9 · **Phase/shield:** OMNI 90°
- **Hints/tags:** SHIP_WITH_MODULES, HIDE_IN_CODEX / uaf_elite_bp
- **Built-in hullmods:** uaf_militaryGrade, uaf_eyeseau_command, uaf_atmospheric_entry, uaf_auroranEngineering
- **Variants:** uaf_yrn_aeria_charlotte_flagship “Flagship”
- **Hull file:** `data/hulls/uaf_yrn_aeria_charlotte.ship`

**Description:**

> Since the Auroran Federation’s arrival in the Sector, the Rillaru has become the standard by which battlecruisers are judged in the southern Persean Sector, whether its natives like it or not. Famously known for versatility in terms of firepower and agility, along with sleek design aesthetics, Rillaru is the most reliable capital ship to have ever served the Auroran Federation Navy, as well as being a favorite amongst crews and their officers alike. 
> 
> While not as durable or as powerful as the Reisen, half of the fleet admirals and captains of the Auroran Navy favor the Rillaru as their flagship, regardless of the fleet composition or formation. What it sacrifices in durability, it makes up for in maneuverability, being incredibly nimble for a ship of her size, able to navigate through large-scale engagements for favorable positions of attack with ease. Captains should not underestimate her firepower either, as she maintains enough firepower to engage any ship from virtually any angle. In the hands of a skilled captain it’s possible to engage in duels with proper battleships and prevail.
> 
> This post-production royal battlecruiser was made on the orders of the Permaisuri herself. The result was a battlecruiser that blended doctrines of both the heavily armed and armored November fleet, and the sleek maneuverability of the Automata Expeditionary Fleet. In particular, she boasts an additional rear turret and some Reflecta II plating, giving her protection and firepower similar to the Reisen IIs, while internally, she has received a number of engine and sensor upgrades, allowing her to maneuver similarly to the Rillaru IIs in spite of the added weight. All these upgrades come at an astronomical cost, and as such, only one vessel has ever been produced, under the flag of her namesake, Permaisuri Aeria Charlotte Yuki.
> 
> This ship has been modified differently compared to existing standards. She has been given the classification of 'Royal' type and the first ship to receive this designation.

### Nonayen (YRN) — `uaf_yrn_nonayen`

- **Designation:** Hybrid Battlecruiser · **Size:** CAPITAL_SHIP · **Tech:** Nova Drive Yards R&D
- **Crew:** 270–600 · **Cargo:** 220 · **Fuel:** 650 · **Max burn:** 7 · **Phase/shield:** FRONT 90°
- **Hints/tags:** HIDE_IN_CODEX / uaf_elite_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_automataSpec, uaf_melody_syncore
- **Variants:** uaf_yrn_nonayen_classified “Classified”
- **Hull file:** `data/hulls/uaf_yrn_nonayen.ship`

**Description:**

> While the Automata Expeditionary Division excel in hit and run tactics, they are at a severe disadvantage in a head on fight. In the event of a pitched battle, there are few vessels in their inventory that can withstand the might of a proper battleship. In need of an emergency response ship, the Ceyan Grand Armada authorized the development of the Nonayen class hybrid battlecruiser.
> 
> 
> In order to satisfy the criteria of a long-range response ship, the Nonayen carries a massive engine block and minimal armor, and as a result, boasts one of the highest top speeds for a capital ship. Once on the scene, the improved Melody Drives divert the no longer needed engine power to shields, helping offset its light armor. Once firmly entrenched, the Nonayen makes swift work of enemy shields and armor with its powerful array of spinal weaponry. While she can tear apart enemy capital ships, her forward facing weapons make her rather vulnerable to flanking attacks from smaller vessels, and an EMP strike to her spinal array can cripple much of her firepower.

### Black Sorceress (SP) — `uaf_ai_black_sorceress`

- **Designation:** Elite Battlecruiser · **Size:** CAPITAL_SHIP · **Tech:** Advanced Auroran Tech
- **Crew:** 350–650 · **Cargo:** 225 · **Fuel:** 300 · **Max burn:** 9 · **Phase/shield:** OMNI 115°
- **Hints/tags:** SHIP_WITH_MODULES, HIDE_IN_CODEX / uaf_elite_bp
- **Built-in hullmods:** uaf_automataSpec, uaf_melody_syncore, uaf_proto_gh_engineering, uaf_black_sorceress_anomalous_hull
- **Variants:** uaf_ai_black_sorceress_pathfinder “Pathfinder”
- **Hull file:** `data/hulls/uaf_ai_black_sorceress.ship`

**Description:**

> Soon after their arrival in the Persean Sector and the integration of the Automata Expeditionary Division, the United Auroran Federation found itself harassed constantly by an unknown force. Survivors’ reports stated that these assailants were hard to spot on sensors, and moved much faster than any known fleet. Some reports even state battleships materialized out of the void at such close ranges, that there was no time to respond to the sudden assault. When Auroran High Command began organizing a task force, the AED, which had been tracking the unknown assailants for some time, stepped forward and unveiled a ship they had been working on in secret: the Black Sorceress, made specifically to track and combat the anomalies.
> 
> Using the Aeria Charlotte as a base, the Black Sorceress was larger and more heavily armed than her predecessor, although the extra weight has slowed her down considerably. These traits have made her closer to a battleship, albeit a lightly armored one. In order to mitigate this weakness, special systems were made in order to improve her survivability. The first was a one of a kind Shinonian Scatter Array, which spreads unstable energy particles around the ship, disrupting missile guidance systems. The second was a unique time dilation system based on phase technology recovered from Persean native ships. While it does not send the ship into another dimension, it still enables the ship to operate on an accelerated time scale, helping her mitigate her reduced speed, as well as allowing her to improve her volume of fire for a short period.
> 
> Interestingly, there were originally supposed to be two vessels of this class. However, the processing requirements for operating the time dilation system and the scatter array proved too great for a single Crown Princess model to handle alone. As a result, the second ship was scrapped in order to move her core to the existing ship, resulting in a unique ship, even among the standard AED fleet, possessing a twin-core. While they work in harmony, there have been some incidents caused by friction between the two cores, possibly arising from bitterness over the second’s scrapped ship.

### Purcellyra (M) — `uaf_purcellyra`

- **Designation:** Missile Battlecruiser · **Size:** CAPITAL_SHIP · **Tech:** Advanced Auroran Tech
- **Crew:** 430–580 · **Cargo:** 335 · **Fuel:** 350 · **Max burn:** 7 · **Phase/shield:** FRONT 180°
- **Hints/tags:**  / uaf_military_rare_bp
- **Built-in hullmods:** uaf_ordnanceAssembly, uaf_auroranEngineering, uaf_enhanced_pd
- **Variants:** uaf_purcellyra_experimental “Experimental”, uaf_purcellyra_spearhead “Spearhead”, uaf_purcellyra_standard “Standard”, uaf_purcellyra_strategic “Strategic”, uaf_purcellyra_strike “Strike”
- **Hull file:** `data/hulls/uaf_purcellyra.ship`

**Description:**

> A radical addition to the capital formation of the Auroran Federation Navy, this missile battlecruiser entered the prototyping stage with a baptism of fire at the Battle for Aurora. During which she carved a swath of destruction through the opposition, literally and figuratively setting the skies ablaze in a violet inferno. While the production model has since scaled back its destructive capabilities, the ships themselves are often heralded as omens of destruction, and the original prototype that tore open the enemy that fateful day is rumored to still be in service.
> 
> The results of that battle were a surprise to many naval strategists who had been originally opposed to the Purcellyra’s creation, as the Auroran Federation had, and still does, pride itself on its ballistic gunnery. The current production model boasts four long-range cruise missile launchers, as well as two additional large hardpoints that, while they can mount ballistic weaponry at the behest of the gun admirals, are commonly sporting the weapon that set the Sector alight all those cycles ago, the Semibreve anti-fleet torpedo. With an internal missile manufactory, automated missile loading systems, and the best point defense capabilities the Federation has to offer, the Purcellyra commands a powerful presence as both the Auroran Federation’s premier missile ship and its best anti-missile defense platform.
> 
> “We came in peace, offering our song to the Sector, and they responded with violence. And so for our encore we brought forth Purcellyra, to conduct our symphony of destruction.” - Permaisuri Aeria Charlotte Yuki

### Persephone Natasya (YRN) — `uaf_yrn_persephone_natasya`

- **Designation:** Royal Battlecruiser · **Size:** CAPITAL_SHIP · **Tech:** Advanced Auroran Tech
- **Crew:** 485–560 · **Cargo:** 295 · **Fuel:** 300 · **Max burn:** 7 · **Phase/shield:** OMNI 115°
- **Hints/tags:** SHIP_WITH_MODULES / uaf_elite_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_militaryGrade, uaf_enhanced_pd, uaf_ordnanceAssembly
- **Variants:** uaf_yrn_persephone_natasya_elite “Elite”
- **Hull file:** `data/hulls/uaf_yrn_persephone_natasya.ship`

**Description:**

> A radical addition to the capital formation of the Auroran Federation Navy, this missile battlecruiser entered the prototyping stage with a baptism of fire at the Battle for Aurora. During which she carved a swath of destruction through the opposition, literally and figuratively setting the skies ablaze in a violet inferno. While the production model has since scaled back its destructive capabilities, the ships themselves are often heralded as omens of destruction, and the original prototype that tore open the enemy that fateful day is rumored to still be in service.
> 
> The results of that battle were a surprise to many naval strategists who had been originally opposed to the Purcellyra’s creation, as the Auroran Federation had, and still does, pride itself on its ballistic gunnery. The current production model boasts four long-range cruise missile launchers, as well as two additional large hardpoints that, while they can mount ballistic weaponry at the behest of the gun admirals, are commonly sporting the weapon that set the Sector alight all those cycles ago, the Semibreve anti-fleet torpedo. With an internal missile manufactory, automated missile loading systems, and the best point defense capabilities the Federation has to offer, the Purcellyra commands a powerful presence as both the Auroran Federation’s premier missile ship and its best anti-missile defense platform.
> 
> “We came in peace, offering our song to the Sector, and they responded with violence. And so for our encore we brought forth Purcellyra, to conduct our symphony of destruction.” - Permaisuri Aeria Charlotte Yuki
> 
> The Persephone Natasya is a heavily modified Purcellyra, named after a venerable captain who served as the first generation Taufan wing commander, and recently given an astounding leap in promotion to Vice Admiral. The hull has seen significant changes in various ways to address the Purcellyra’s weaknesses. Namely close quarters combat, as most Purcellyras had little they could do against a battleship closing the distance without frying itself with volatile energies. As a result, its top-side long range cruise missile launchers were instead replaced by large turret emplacements, allowing the Persephone to engage opponents at all ranges safely. To further solidify her role in the main battle line, she also received the newly developed Reflecta plating, granting her vastly improved protection against flanking opponents. Despite all the changes to make her suitable for brawling with battleships, she still maintains a deadly long reach in the shape of the Meitou Semibreve volatile cruise missiles. She now flies in the same iconic color pattern as the ceremonial Aeria Charlotte class Battlecruiser, taking part in the defense of Aurora as Solvernia's dependable enforcer in the November Fleet, though her captain yearns for more than simple patrol duty.
> 
> This ship has been modified differently compared to existing standards. She has been given the classification of 'Royal' type and the second ship to receive this designation.

### Songbird (YRN) — `uaf_yrn_songbird`

- **Designation:** Royal Battlecruiser · **Size:** CAPITAL_SHIP · **Tech:** Advanced Auroran Tech
- **Crew:** 485–560 · **Cargo:** 295 · **Fuel:** 300 · **Max burn:** 7 · **Phase/shield:** OMNI 115°
- **Hints/tags:** SHIP_WITH_MODULES / uaf_elite_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_songbird_hullmod
- **Variants:** uaf_yrn_songbird_flagship “Flagship”
- **Hull file:** `data/hulls/uaf_yrn_songbird.ship`

**Description:**

> A radical addition to the capital formation of the Auroran Federation Navy, this missile battlecruiser entered the prototyping stage with a baptism of fire at the Battle for Aurora. During which she carved a swath of destruction through the opposition, literally and figuratively setting the skies ablaze in a violet inferno. While the production model has since scaled back its destructive capabilities, the ships themselves are often heralded as omens of destruction, and the original prototype that tore open the enemy that fateful day is rumored to still be in service.
> 
> The results of that battle were a surprise to many naval strategists who had been originally opposed to the Purcellyra’s creation, as the Auroran Federation had, and still does, pride itself on its ballistic gunnery. The current production model boasts four long-range cruise missile launchers, as well as two additional large hardpoints that, while they can mount ballistic weaponry at the behest of the gun admirals, are commonly sporting the weapon that set the Sector alight all those cycles ago, the Semibreve anti-fleet torpedo. With an internal missile manufactory, automated missile loading systems, and the best point defense capabilities the Federation has to offer, the Purcellyra commands a powerful presence as both the Auroran Federation’s premier missile ship and its best anti-missile defense platform.
> 
> "We came in peace, offering our song to the Sector, and they responded with violence. And so for our encore we brought forth Purcellyra, to conduct our symphony of destruction."
>                                                                                                                                         — Permaisuri Aeria Charlotte Yuki
> 
> The Songbird is a heavily modified Purcellyra, named after a venerable captain who served as the first generation Taufan wing commander, and recently given an astounding leap in promotion to Vice Admiral. The hull has seen significant changes in various ways to address the Purcellyra’s weaknesses. Namely close quarters combat, as most Purcellyras had little they could do against a battleship closing the distance without frying itself with volatile energies. As a result, its top-side long range cruise missile launchers were instead replaced by large turret emplacements, allowing the Persephone to engage opponents at all ranges safely. To further solidify her role in the main battle line, she also received the newly developed Reflecta plating, granting her vastly improved protection against flanking opponents. Despite all the changes to make her suitable for brawling with battleships, she still maintains a deadly long reach in the shape of the Meitou Semibreve volatile cruise missiles. She now flies in the same iconic color pattern as the ceremonial Aeria Charlotte class Battlecruiser, taking part in the defense of Aurora as Solvernia's dependable enforcer in the November Fleet, though her captain yearns for more than simple patrol duty.
> 
> This ship has been modified differently compared to existing standards. She has been given the classification of 'Royal' type and the second ship to receive this designation.

### (module) — `uaf_yrn_songbird_module_left`

- **Designation:** Port Section · **Size:** FRIGATE · **Tech:** Advanced Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE 0°
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_auroranEngineering, uaf_enhanced_pd, uaf_reflective_armor_ii, uaf_songbird_module_variable_warhead
- **Variants:** uaf_yrn_songbird_module_left_port “Port”
- **Hull file:** `data/hulls/uaf_yrn_songbird_module_left.ship`

### (module) — `uaf_yrn_songbird_module_right`

- **Designation:** Starboard Section · **Size:** FRIGATE · **Tech:** Advanced Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE 0°
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_auroranEngineering, uaf_enhanced_pd, uaf_reflective_armor_ii, uaf_songbird_module_variable_warhead
- **Variants:** uaf_yrn_songbird_module_right_starboard “Starboard”
- **Hull file:** `data/hulls/uaf_yrn_songbird_module_right.ship`

### Lillaru — `uaf_lillaru`

- **Designation:** Heavy Cruiser · **Size:** CRUISER · **Tech:** Auroran Tech
- **Crew:** 180–300 · **Cargo:** 150 · **Fuel:** 160 · **Max burn:** 8 · **Phase/shield:** FRONT 200°
- **Hints/tags:**  / uaf_standard_rare_bp
- **Built-in hullmods:** uaf_auroranEngineering
- **Variants:** uaf_lillaru_assault “Assault”, uaf_lillaru_experimental “Experimental”, uaf_lillaru_standard “Standard”, uaf_lillaru_support “Support”, uaf_lillaru_suppressor “Suppressor”
- **Hull file:** `data/hulls/uaf_lillaru.ship`

**Description:**

> While the Rillaru is the poster child for Auroran shipbuilding abroad in the Persean Sector, the people of the United Auroran Federation are far more familiar with the Lillaru heavy cruiser. Despite being known as “Rillaru’s little sister,” Lillaru is actually the older of the two. She boasts one of the longest production runs for Auroran ships, with initial designs dating all the way back to the Yurian Navy during the Unifying War.
> 
> Until the introduction of the Rillaru, the Lillaru would be Aurora’s most heavily armed ship for almost a decade. The original Lillarus served as seagoing battlecruisers, capable of carrying the powerful Cyrexa 452mm railcannons, then newly-designed by Rexa Industries. While these weapons are par for the course of space warfare, back then, they were the largest guns available to any warship, and in an age of shieldless combat, the most deadly.
> 
> During the transition to space warfare, these powerful battlecruisers were retired. At this time the United Aurora Federation was still in its infancy, and Yuria, having won the global conflict, needed a ship to maintain the peace while their new battlecruiser project finished production. And so, the Lillaru was reintroduced into the Auroran Navy. Reclassified as a heavy cruiser, she received extensive modifications. Namely, in order to serve in a new role as a heavy fire support ship, her second main caliber turret was removed in favor of additional secondary weapons, support systems for her new engines and maneuvering jets needed for her now 3-dimensional environment, and perhaps most importantly, her new shields. Two new “wings” were added to accommodate the engines needed to propel her through space, which also carried new torpedo armaments to make up for the lost main turret.
> 
> Despite her age and the hasty redesign, the Lillaru served valiantly at the Battle of Aurora. Alongside her new big little sister, the Rillaru, the Lillaru would put up fearsome resistance. Despite only being reintroduced as a stopgap measure, the Lillaru proved more durable and more effective at suppressing other cruisers than the Aurorans had hoped. And as such, the Lillaru remains in service to this day.

### Lillaru (IRS) — `uaf_hg_lillaru`

- **Designation:** Heavy Cruiser · **Size:** CRUISER · **Tech:** Captured Auroran Tech
- **Crew:** 200–320 · **Cargo:** 120 · **Fuel:** 195 · **Max burn:** 9 · **Phase/shield:** FRONT 135°
- **Hints/tags:**  / uaf_prototype_bp
- **Built-in hullmods:** uaf_auroranEngineering, fourteenth
- **Variants:** uaf_hg_lillaru_assault “Assault”
- **Hull file:** `data/hulls/uaf_hg_lillaru.ship`

**Description:**

> The Lillaru has been one of the most reliable Yurian designs. Its age and longevity have been attributed to solid design choices of the Yurian Navy during the Unifying war, and is used to this day by the Auroran Navy… And, perhaps most unexpectedly, their enemies.
> 
> Shortly after the arrival of the United Auroran Federation within the Persean Sector, several skirmishes broke out between the expedition and the core world powers. Survivor tales were brutal, powerful warships fielding ancient ballistic weaponry, firing well beyond what most conventional weapons could in overwhelming numbers. Concerned about what could be a new pirate faction, the High Hegemon sent out a large task force to investigate the fringes. There they encountered a scouting party of the expedition, and before they could request identification, they were attacked. Unsurprisingly, the task force easily overwhelmed the small flotilla, and managed to capture one ship, a heavy cruiser, with her crew alive… for the most part.
> 
> Returning their prize to Chicomoztec, Hegemony agents interrogated her crew and learned the existence of the newly-arrived expedition fleet. Any more questions into the fleet’s purpose were met with vitriol and curses, the only thing they could gather was that these newcomers were here to enact vengeance against those who wronged them. In order to gather more intel on their new enemy, the High Hegemon had the cruiser, a Lillaru, refitted to match Hegemony standards and sent her to infiltrate Auroran ranks. As luck would have it, they encountered the Auroran leader, one Queen Aeria Charlotte Yuki, on their newly established foothold within the sector, New Aurora. No one knows what happened behind the meeting’s closed doors, save that it was heavily guarded. In the end, the Hegemony agents would return to the High Hegemon and report that the attack by the scouting fleet had been disavowed as an act of insubordination. Hegemon Daud disliked the thought of a power that could challenge the Hegemony, still he returned the modified cruiser as a “peace offering”. 
> 
> Federation high command knew this peace was shaky at best, and took the opportunity to study the modified cruiser to better understand this potential new threat. Auroran engineers found that little had been changed, save for the heavier armor and reinforced hull. While this slowed down the Lillaru, it made her much more durable, and far more of a persistent threat on the battlefield, especially combined with Auroran damage control practices.

### Lillaru II (SP) — `uaf_ai_lillaru`

- **Designation:** Elite Heavy Cruiser · **Size:** CRUISER · **Tech:** Advanced Auroran Tech
- **Crew:** 115–230 · **Cargo:** 150 · **Fuel:** 210 · **Max burn:** 9 · **Phase/shield:** OMNI 110°
- **Hints/tags:**  / uaf_automata_rare_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_automataSpec
- **Variants:** uaf_ai_lillaru_assault “Assault”, uaf_ai_lillaru_edgerunner “Edgerunner”, uaf_ai_lillaru_experimental “Experimental”, uaf_ai_lillaru_standard “Standard”, uaf_ai_lillaru_suppressor “Suppressor”
- **Hull file:** `data/hulls/uaf_ai_lillaru.ship`

**Description:**

> While the Rillaru is the poster child for Auroran shipbuilding abroad in the Persean Sector, the people of the United Auroran Federation are far more familiar with the Lillaru heavy cruiser. Despite being known as “Rillaru’s little sister,” Lillaru is actually the older of the two. She boasts one of the longest production runs for Auroran ships, with initial designs dating all the way back to the Yurian Navy during the Unifying War.
> 
> Until the introduction of the Rillaru, the Lillaru would be Aurora’s most heavily armed ship for almost a decade. The original Lillarus served as seagoing battlecruisers, capable of carrying the powerful Cyrexa 452mm railcannons, then newly-designed by Rexa Industries. While these weapons are par for the course of space warfare, back then, they were the largest guns available to any warship, and in an age of shieldless combat, the most deadly.
> 
> During the transition to space warfare, these powerful battlecruisers were retired. At this time the United Aurora Federation was still in its infancy, and Yuria, having won the global conflict, needed a ship to maintain the peace while their new battlecruiser project finished production. And so, the Lillaru was reintroduced into the Auroran Navy. Reclassified as a heavy cruiser, she received extensive modifications. Namely, in order to serve in a new role as a heavy fire support ship, her second main caliber turret was removed in favor of additional secondary weapons, support systems for her new engines and maneuvering jets needed for her now 3-dimensional environment, and perhaps most importantly, her new shields. Two new “wings” were added to accommodate the engines needed to propel her through space, which also carried new torpedo armaments to make up for the lost main turret.
> 
> Despite her age and the hasty redesign, the Lillaru served valiantly at the Battle of Aurora. Alongside her new big little sister, the Rillaru, the Lillaru would put up fearsome resistance. Despite only being reintroduced as a stopgap measure, the Lillaru proved more durable and more effective at suppressing other cruisers than the Aurorans had hoped. And as such, the Lillaru remains in service to this day.
> 
> This ship has been retrofitted and heavily modified to meet the specifications required by the Auroran Automata Expeditionary Division. It's equipped with the latest avionics and prototype upgrades, allowing it to outperform its predecessors while also a boasting lower sensor profile, thanks to the stealth technology behind its durable and unique AED coating.

### Mary Yi-Su (YRN) — `uaf_yrn_mary_su`

- **Designation:** Converted Cruiser · **Size:** CRUISER · **Tech:** Advanced Auroran Tech
- **Crew:** 100–450 · **Cargo:** 150 · **Fuel:** 160 · **Max burn:** 9 · **Phase/shield:** OMNI 90°
- **Hints/tags:** SHIP_WITH_MODULES, HIDE_IN_CODEX / uaf_elite_bp
- **Built-in hullmods:** converted_hangar, uaf_militaryGrade, uaf_auroranEngineering, uaf_atmospheric_entry
- **Variants:** uaf_yrn_mary_su_flagship “Flagship”
- **Hull file:** `data/hulls/uaf_yrn_mary_su.ship`

**Description:**

> While the Rillaru is the poster child for Auroran shipbuilding abroad in the Persean Sector, the people of the United Auroran Federation are far more familiar with the Lillaru heavy cruiser. Despite being known as “Rillaru’s little sister,” Lillaru is actually the older of the two. She boasts one of the longest production runs for Auroran ships, with initial designs dating all the way back to the Yurian Navy during the Unifying War.
> 
> Until the introduction of the Rillaru, the Lillaru would be Aurora’s most heavily armed ship for almost a decade. The original Lillarus served as seagoing battlecruisers, capable of carrying the powerful Cyrexa 452mm railcannons, then newly-designed by Rexa Industries. While these weapons are par for the course of space warfare, back then, they were the largest guns available to any warship, and in an age of shieldless combat, the most deadly.
> 
> During the transition to space warfare, these powerful battlecruisers were retired. At this time the United Aurora Federation was still in its infancy, and Yuria, having won the global conflict, needed a ship to maintain the peace while their new battlecruiser project finished production. And so, the Lillaru was reintroduced into the Auroran Navy. Reclassified as a heavy cruiser, she received extensive modifications. Namely, in order to serve in a new role as a heavy fire support ship, her second main caliber turret was removed in favor of additional secondary weapons, support systems for her new engines and maneuvering jets needed for her now 3-dimensional environment, and perhaps most importantly, her new shields. Two new “wings” were added to accommodate the engines needed to propel her through space, which also carried new torpedo armaments to make up for the lost main turret.
> 
> Despite her age and the hasty redesign, the Lillaru served valiantly at the Battle of Aurora. Alongside her new big little sister, the Rillaru, the Lillaru would put up fearsome resistance. Despite only being reintroduced as a stopgap measure, the Lillaru proved more durable and more effective at suppressing other cruisers than the Aurorans had hoped. And as such, the Lillaru remains in service to this day.
> 
> Mary-Su- A one-of-a-kind modification for Admiral Mary Su Yi-Su's personal use based on her preferences, the ship was converted into a battlecarrier by opening the hull where its side missile mounts used to be. The single large mount and its internal mechanisms were removed in order to accommodate winged spacecraft and convert it into a hangar bay, with the magazine being converted into stowage for missiles and bombs for the ship’s new air wings. Additionally, a pair of heavy Reflecta-class external armor plates were added for greater protection of the flight deck from incoming attacks.
> 
> This ship has been modified differently compared to existing standards. She has been given the classification of 'Royal' type, and the third ship to receive this designation.

### Procastria (MP) — `uaf_procastria_prototype`

- **Designation:** Prototype Cruiser · **Size:** CRUISER · **Tech:** Experimental Auroran Tech
- **Crew:** 200–270 · **Cargo:** 150 · **Fuel:** 200 · **Max burn:** 8 · **Phase/shield:** PHASE °
- **Hints/tags:** WEAPONS_FRONT_TO_BACK, SHIP_WITH_MODULES / uaf_prototype_bp
- **Built-in hullmods:** uaf_proto_gh_engineering, uaf_militaryGrade
- **Variants:** uaf_procastria_prototype_assault “Assault”, uaf_procastria_prototype_standard “Standard”, uaf_procastria_prototype_tactical “Tactical”
- **Hull file:** `data/hulls/uaf_procastria_prototype.ship`

**Description:**

> Upon their arrival in the Persean Sector, the United Aurora Federation found themselves with few local allies, either being openly hostile, or completely indifferent to their struggles against the local powerhouses. They did make one unlikely ally on the fringes of the Sector though: the Great Houses of Kassadar.
> 
> Unwilling to upset the balance of the Sector but still wishing to aid these new visitors, the Great Houses loaned some of their technologies to the Auroran engineers. This tech would be reported as stolen, and Auroran engineers would get to work reverse-engineering it for use aboard Auroran vessels. Unfortunately, due to the specific equipment needed to operate the machinery, no ship within the current arsenal or in its prototype stage could mount it. So they set about designing a new ship, one that was compatible with both the Houses’ High Domain advances and Auroran engineering protocols.
> 
> The result of this endeavor was the Procastria prototype cruiser. Thanks to her Kassadari technology, the Procastria was able to accelerate her own timeflow, greatly increasing her efficiency in combat, which to the naked eye made her far more nimble than she should be. However some sacrifices had to be made. While far more efficient for powering engines, the Melody power plant still struggles at producing enough power to support this time acceleration feature, making her time dilation less powerful than a proper Kassadari warship.

### Ularaya (MP) — `uaf_ularaya_prototype`

- **Designation:** Prototype Cruiser · **Size:** CRUISER · **Tech:** Nova Drive Yards R&D
- **Crew:** 150–240 · **Cargo:** 120 · **Fuel:** 100 · **Max burn:** 8 · **Phase/shield:** OMNI 105°
- **Hints/tags:** WEAPONS_FRONT_TO_BACK / uaf_prototype_bp, restricted, no_dealer, no_sell, nex_buy_ship_mission_exclude
- **Built-in hullmods:** uaf_auroranEngineering, uaf_militaryGrade
- **Variants:** uaf_ularaya_prototype_assault “Assault”, uaf_ularaya_prototype_defense “Defense”, uaf_ularaya_prototype_strategic “Strategic”
- **Hull file:** `data/hulls/uaf_ularaya_prototype.ship`

**Description:**

> The United Aurora Federation prides itself in its own creations. While its enemies may have better technology or time-tested designs, it's extraordinarily rare when they decide to actively borrow from those beyond their borders. One notable exception took place shortly after the Battle of Aurora. All of the enemy ships destroyed were salvaged to fuel the now ever-hungry industries. However, a scouting party sent to the system’s edge found a cruiser unlike any of those that appeared during the Battle. Brought back for study, translators were able to make out her name on its ruined hull: Scholar.
> 
> With virtually all of her manufacturers busy building or designing new ships, and in dire need of a new mid-sized missile ship, the Federation would turn to its research division to study and reverse-engineer as much as they could before the expedition beyond the gate. This turned out to be far more costly and time consuming than anyone had expected, as many of the systems were too complex for current production facilities to handle. With time no longer on their side, the decision was made to scrap the more advanced systems and substitute them with currently available Auroran technology. This, ironically, ended up costing even more time, as the size of the much larger Auroran subsystems meant the interior of the ship had to be remodeled in order to accommodate them.
> 
> The research division would not finish the design for prototyping until well after the settling of New Aurora. The massive delay in the project caused many rumors to circulate regarding the cause. Perhaps the most outlandish of these was that the chief researcher had been locked up in the laboratory until the design process had been finished, only finishing it because the government threatened to cut funding for the project. Others claim that instead, the chief researcher went on a permanent vacation to Favonius after all the headaches of the pre-expedition problems came to a head. Regardless, the new ship, the Ularaya, would enter prototyping far too late to enter production, and would have been relegated to a museum ship until an enterprising captain came along and purchased her.
> 
> Despite looking nothing like her, the Ularaya is akin to a mini Purcellyra, sporting large numbers of missile launchers, including a scaled down version of her accelerated missile rack system. Unlike the Purcellyra, she can augment herself for other roles thanks to her hangars, equipping herself with anything from deadly bombers to nimble interceptors.

### Maisya (SP) — `uaf_ai_maisya`

- **Designation:** Elite Fast Cruiser · **Size:** CRUISER · **Tech:** Advanced Auroran Tech
- **Crew:** 165–180 · **Cargo:** 80 · **Fuel:** 160 · **Max burn:** 10 · **Phase/shield:** OMNI 95°
- **Hints/tags:**  / uaf_automata_rare_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_automataSpec, uaf_enhanced_pd, uaf_melody_syncore
- **Variants:** uaf_ai_maisya_aegis “Aegis”, uaf_ai_maisya_standard “Standard”
- **Hull file:** `data/hulls/uaf_ai_maisya.ship`

**Description:**

> One of the cons of relying on ballistic weaponry is that ships may suddenly find themselves with enemies they are ill-equipped to face. The kinetic railcannons of the Tona-series fared poorly against heavily armored battleships, and the high-explosive power of the Herexa series anti-armor cannons did little more than cause minor ripples in shielding. The United Aurora Federation did not have a ship that could withstand the power draw of its experimental energy weapons yet, and so created the Maisya to support them while they solved the weapons’ overwhelming power consumption.
> 
> As a testing platform, the Maisya was not intended to see combat at all, and has very little armor whatsoever, so in order to withstand the rigors of depressurization, her hull was reinforced. She also had everything that the engineers thought would hypothetically increase flux draw, with the most powerful engines and shields available, and the most efficient Melody drive they could mount on a ship her size in order to support the unstable experimental energy weapons.
> 
> Due to being an Auroran weapons test platform, she would not enter production… at least officially. The Auroran Automata Expeditionary Division picked up the Maisya platform and gave her proper hull plating and crew accommodations. After stabilizing the energy weapons, creating the new Edge series flux-cannons and Merupaka point defense gun, the AED found that the engineers had accidentally created a very powerful warship. Her lack of armor and incredibly powerful engines, shields, and sensors, the Maisya became one of the most nimble warships available while still sporting heavy firepower. The Maisya would see use in special operations, her speed and agility allowing for lightning-fast guerilla tactics alongside the smaller ships in the Automata Expeditionary Division.

### Sunami (MP) — `uaf_sunami_prototype`

- **Designation:** Prototype ASTL Cruiser · **Size:** CRUISER · **Tech:** Experimental Auroran Tech
- **Crew:** 150–450 · **Cargo:** 80 · **Fuel:** 100 · **Max burn:** 8 · **Phase/shield:** OMNI 120°
- **Hints/tags:** CARRIER, COMBAT, TRANSPORT / uaf_prototype_bp
- **Built-in hullmods:** uaf_atmospheric_entry, uaf_auroranEngineering, uaf_advanced_ground_support
- **Variants:** uaf_sunami_prototype_assault “Assault”, uaf_sunami_prototype_bomber “Bomber”, uaf_sunami_prototype_patrol “Patrol”, uaf_sunami_prototype_strategic “Strategic”, uaf_sunami_prototype_superiority “Superiority”
- **Hull file:** `data/hulls/uaf_sunami_prototype.ship`

**Description:**

> The Sunami landing cruiser is an oddity amongst the Sector. Her primary purpose is to safely deliver Auroran Marines to the combat zone, and to provide close range fire support. Unlike the Valkyrie troop transports, however, the Sunami also engages orbital defenses alongside the rest of the fleet as a long range support ship.
> 
> The Sunami is under equipped for ship to ship combat with opponents of equal size, as much of her compartments are dedicated to housing her vast complement of marines and vehicles. Additionally, her flight deck allows her to support atmospheric flight operations, enabling the use of normally in-atmosphere only aircraft. Combined, the Sunami carries enough landing forces to sweep aside any opposition on the ground, much like the natural disaster for which she is named for, turning the tide of any battle.
> 
> Despite excelling in her role, the Auroran Navy utilizes the Machi-series of troop transports, which were both cheaper and faster to produce. The Sunami still sees use by special forces, where her signature Rogue Wave battle strategy allows her to seize critical objectives faster than any other ship.
> 
> “One in the rubble, another in the rafters! The rest of you, follow me!” -Sergeant Gordo leading a ground assault into an enemy fortress.
> 
>  This rare ship is part of the 'Prototypes' that are accepted into limited service of the Auroran Federation Navy. A superior alternative was proposed and come in the form of Machi APA series which is cheaper and simpler to mass produce. It is painted with the navy dazzle camouflage patterns with gold stripes along the forward bow to signify its prototype status.

### Shinoria — `uaf_shinoria`

- **Designation:** Aviation Cruiser · **Size:** CRUISER · **Tech:** Auroran Tech
- **Crew:** 170–475 · **Cargo:** 100 · **Fuel:** 155 · **Max burn:** 8 · **Phase/shield:** FRONT 150°
- **Hints/tags:** CARRIER, COMBAT, NO_AUTO_ESCORT / uaf_standard_rare_bp
- **Built-in hullmods:** uaf_auroranEngineering
- **Variants:** uaf_shinoria_attacker “Attacker”, uaf_shinoria_bomber “Bomber”, uaf_shinoria_mothership “Mothership”, uaf_shinoria_strike “Strike”, uaf_shinoria_superiority “Superiority”
- **Hull file:** `data/hulls/uaf_shinoria.ship`

**Description:**

> The Battle of Aurora provided many lessons for the Federation Navy. While it was won on the backs of the Nakiha frigates and Exoria carriers, the Exoria proved to be woefully ill-equipped for withstanding the firepower of capital ship, meaning Auroran defense fleets had a very real possibility of having their air power crippled if the enemy focused the hapless carrier. The Solvernia and her escorts can only be in so many places at once, so R&D set out to design a battle carrier  cheap enough to deploy enmasse and powerful enough to go toe to toe with enemy cruisers on her own. The result was the standard battle carrier, the Shinoria.
> 
> As a heavy cruiser design modified for aviation purposes, Shinoria is officially classified as an aviation cruiser. Of course, her avionics systems come at a cost. The space required for hangar bays mean the ship itself is undergunned for a Federation ship her size, and her relatively low flux capacity means she’s easily overwhelmed if captains are not mindful of her flux usage. As a result, the need for maneuverability means she had to sacrifice armor, making her rather fragile compared to her contemporaries. Nonetheless, these weaknesses can easily be offset. Built to deliver and support her fighter wings to the front of an engagement, the Shinoria can field a wide variety of strike craft, ranging from the ever-present Super Aria, to the lumbering, but vastly more dangerous Hyacinth saturation bombers, and powerful engines means that she can quickly maneuver into position, or disengage from combat with ease.

### Shinoria II (M) — `uaf_m_shinoria`

- **Designation:** Aviation Cruiser · **Size:** CRUISER · **Tech:** Auroran Tech
- **Crew:** 200–555 · **Cargo:** 85 · **Fuel:** 185 · **Max burn:** 9 · **Phase/shield:** FRONT 210°
- **Hints/tags:** CARRIER, COMBAT, NO_AUTO_ESCORT / uaf_military_rare_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_militaryGrade
- **Variants:** uaf_m_shinoria_attacker “Attacker”, uaf_m_shinoria_defense “Defense”, uaf_m_shinoria_patrol “Patrol”, uaf_m_shinoria_strategic “Strategic”, uaf_m_shinoria_superiority “Superiority”
- **Hull file:** `data/hulls/uaf_m_shinoria.ship`

**Description:**

> The Battle of Aurora provided many lessons for the Federation Navy. While it was won on the backs of the Nakiha frigates and Exoria carriers, the Exoria proved to be woefully ill-equipped for withstanding the firepower of capital ship, meaning Auroran defense fleets had a very real possibility of having their air power crippled if the enemy focused the hapless carrier. The Solvernia and her escorts can only be in so many places at once, so R&D set out to design a battle carrier  cheap enough to deploy enmasse and powerful enough to go toe to toe with enemy cruisers on her own. The result was the standard battle carrier, the Shinoria.
> 
> As a heavy cruiser design modified for aviation purposes, Shinoria is officially classified as an aviation cruiser. Of course, her avionics systems come at a cost. The space required for hangar bays mean the ship itself is undergunned for a Federation ship her size, and her relatively low flux capacity means she’s easily overwhelmed if captains are not mindful of her flux usage. As a result, the need for maneuverability means she had to sacrifice armor, making her rather fragile compared to her contemporaries. Nonetheless, these weaknesses can easily be offset. Built to deliver and support her fighter wings to the front of an engagement, the Shinoria can field a wide variety of strike craft, ranging from the ever-present Super Aria, to the lumbering, but vastly more dangerous Hyacinth saturation bombers, and powerful engines means that she can quickly maneuver into position, or disengage from combat with ease.
> 
> 
> This ship was given up-to-date military-grade upgrades, converting it into a missile battlecarrier and a unique camouflage pattern belonging to the Auroran Royal Navy's November Fleet which is led personally by the Queen of Yuria herself. Additional armor plating and durable protective coating were installed to enhance the survivability of this ship; albeit at the cost of slightly lowered maneuverability and speed due to additional weight.

### Reisen — `uaf_reisen`

- **Designation:** Battleship · **Size:** CAPITAL_SHIP · **Tech:** Auroran Tech
- **Crew:** 455–580 · **Cargo:** 310 · **Fuel:** 300 · **Max burn:** 8 · **Phase/shield:** FRONT 120°
- **Hints/tags:**  / uaf_standard_rare_bp
- **Built-in hullmods:** uaf_auroranEngineering
- **Variants:** uaf_reisen_aegis “Aegis”, uaf_reisen_assault “Assault”, uaf_reisen_command “Command”, uaf_reisen_standard “Standard”, uaf_reisen_suppressor “Suppressor”
- **Hull file:** `data/hulls/uaf_reisen.ship`

**Description:**

> The Reisen class Battleship is one of the primary capital warships in use by the Auroran Federation Navy. Constructed with the philosophy that “the best defense is a good offense,” the Reisen wields unmatched firepower in the Auroran navy, with few exceptions. Combined with heavy armor relative to her Auroran peers, Reisen excels in prolonged engagements and siege battles.
> 
> Unlike most ships in the Sector, Reisen is capable of bringing all her guns to bear on a target thanks to her superfiring turrets. Additionally, she carries advanced rangefinder systems on board, allowing her to sustain fire over much greater distances. The sheer weight of the salvo is enough to rattle any experienced captain, and one must be prepared for an all-or-nothing assault if they wish to approach from the front. However, the same armor that lets her contend with other battleships in the Sector also renders her vulnerable to flanking by smaller, more maneuverable ships, especially wolf-packs with hit-and-run tactics. It is not uncommon to see Reisens accompanied by large numbers of escorts to accommodate for this weakness.
> 
> “Stand aside, I’m coming through!” -Captain Will Li, engaging a pirate battle group near Los Scrapyard

### Reisen II (M) — `uaf_m_reisen`

- **Designation:** Battleship · **Size:** CAPITAL_SHIP · **Tech:** Auroran Tech
- **Crew:** 550–1200 · **Cargo:** 380 · **Fuel:** 480 · **Max burn:** 7 · **Phase/shield:** FRONT 185°
- **Hints/tags:** SHIP_WITH_MODULES / uaf_military_rare_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_militaryGrade, uaf_atmospheric_entry
- **Variants:** uaf_m_reisen_archetype “Archtype”, uaf_m_reisen_assault “Assault”, uaf_m_reisen_command “Command”, uaf_m_reisen_experimental “Experimental”, uaf_m_reisen_frontline “Frontline”, uaf_m_reisen_standard “Standard”, uaf_m_reisen_suppressor “Suppressor”
- **Hull file:** `data/hulls/uaf_m_reisen.ship`

**Description:**

> The Reisen class Battleship is one of the primary capital warships in use by the Auroran Federation Navy. Constructed with the philosophy that “the best defense is a good offense,” the Reisen wields unmatched firepower in the Auroran navy, with few exceptions. Combined with heavy armor relative to her Auroran peers, Reisen excels in prolonged engagements and siege battles.
> 
> Unlike most ships in the Sector, Reisen is capable of bringing all her guns to bear on a target thanks to her superfiring turrets. Additionally, she carries advanced rangefinder systems on board, allowing her to sustain fire over much greater distances. The sheer weight of the salvo is enough to rattle any experienced captain, and one must be prepared for an all-or-nothing assault if they wish to approach from the front. However, the same armor that lets her contend with other battleships in the Sector also renders her vulnerable to flanking by smaller, more maneuverable ships, especially wolf-packs with hit-and-run tactics. It is not uncommon to see Reisens accompanied by large numbers of escorts to accommodate for this weakness.
> 
> Armok Industries' Reflecta technology proved to be invaluable as it's capable of protecting the ship against anything but the most dangerous and volatile weaponry.
> The Navy quickly invested untold amount of funding into developing a more economical version of the armor. This led to the creation of Reflecta II which is installable in modular armor plates, now commonly seen in dazzled warships.
> 
> “Stand aside, I’m coming through!” -Captain Will Li, engaging a pirate battle group near Los Scrapyard
> 
> This ship was given up-to-date military-grade upgrades and a unique camouflage pattern belonging to the Auroran Royal Navy's November Fleet, personally led by the Aeria Charlotte herself. Additional armor plating and durable protective coating were installed to enhance the survivability of this ship; albeit at the cost of slightly lowered maneuverability and speed due to additional weight.

### Armor Section (M) — `uaf_m_reisen_armor`

- **Designation:** Armor Section · **Size:** FRIGATE · **Tech:** Experimental Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE °
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_reflective_armor_ii
- **Variants:** uaf_m_reisen_armor_plating “Reisen Armor Plating”
- **Hull file:** `data/hulls/uaf_m_reisen_armor.ship`

### Isenoria II (MP) — `uaf_m_isenoria`

- **Designation:** Prototype Battlecarrier · **Size:** CAPITAL_SHIP · **Tech:** Experimental Auroran Tech
- **Crew:** 400–450 · **Cargo:** 200 · **Fuel:** 220 · **Max burn:** 7 · **Phase/shield:** FRONT 165°
- **Hints/tags:** CARRIER, COMBAT, NO_AUTO_ESCORT, SHIP_WITH_MODULES / uaf_prototype_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_militaryGrade, uaf_isenoria_manual_override, uaf_core_hangar_control
- **Built-in wings:** uaf_wing_m_rafflesya
- **Variants:** uaf_m_isenoria_prototype “Prototype”
- **Hull file:** `data/hulls/uaf_m_isenoria.ship`

**Description:**

> Auroran battle doctrine has long been ruled by two schools of thought, strike craft superiority and ballistic gunnery. While the two sides have been at odds since the aircraft carrier's introduction to Auroran waters centuries ago, recently there has been a movement to merge these two tactics together on a single ship. The result was the prototype aviation battleship, the Isenoria.
> 
> Given life as a proof of concept, the Isenoria was built off the existing Reisen II hull. During retrofit, she sacrificed some firepower and armor in order to accommodate the facilities required to service and launch fighters, as well as receiving a large open flight deck above her engines. She would not be adopted into the Auroran Navy standard, however, as they already had an effective battle carrier in the form of the Zepporia-series carriers.
> 
> All was not lost for supporters of the Isenoria, though. As it turns out, her large aft flight deck was large enough to support the Auroran Navy’s strategic bomber, the Rafflesya, which, despite dwarfing the Nakiha, did not have the operational range to leave Aurora and engage the Federation’s enemies. The Isenoria continues to be built in limited quantities, now the proud mothership of one of the most powerful bombers within the Auroran arsenal, and one of the most feared ships by planetary and station administrators alike.
> 
> This rare ship is part of the 'Prototypes' that are declined into main service of the Auroran Federation Navy, but still chosen to be produced in limited numbers. It is painted with the navy dazzle camouflage patterns with gold stripes along the forward bow to signify its prototype status.

### (module) — `uaf_m_isenoria_left_hangar`

- **Designation:** Port Hangar Section · **Size:** FRIGATE · **Tech:** Experimental Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE 0°
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_auroranEngineering
- **Variants:** uaf_m_isenoria_left_hangar_module “Modular”
- **Hull file:** `data/hulls/uaf_m_isenoria_left_hangar.ship`

### (module) — `uaf_m_isenoria_right_hangar`

- **Designation:** Starboard Hangar Section · **Size:** FRIGATE · **Tech:** Experimental Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE 0°
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_auroranEngineering
- **Variants:** uaf_m_isenoria_right_hangar_module “Modular”
- **Hull file:** `data/hulls/uaf_m_isenoria_right_hangar.ship`

### Fusoreina II (MP) — `uaf_m_fusoreina`

- **Designation:** Prototype Battleship · **Size:** CAPITAL_SHIP · **Tech:** Experimental Auroran Tech
- **Crew:** 600–1125 · **Cargo:** 325 · **Fuel:** 485 · **Max burn:** 7 · **Phase/shield:** PHASE °
- **Hints/tags:** SHIP_WITH_MODULES / uaf_prototype_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_militaryGrade, uaf_enhanced_pd, uaf_reflective_armor, uaf_disposable_armor
- **Variants:** uaf_m_fusoreina_aegis “Aegis”, uaf_m_fusoreina_assault “Assault”, uaf_m_fusoreina_raider “Raider”, uaf_m_fusoreina_standard “Standard”, uaf_m_fusoreina_suppressor “Suppressor”, uaf_m_fusoreina_tactical “Tactical”
- **Hull file:** `data/hulls/uaf_m_fusoreina.ship`

**Description:**

> After witnessing the pure might of the alien battleships during the Battle of Aurora cycles ago, it became painfully clear that the Auroran Navy lacked a proper capital ship of its own. Without an armored warship to go toe-to-toe with their enemies’ battleships, their time in the Sector would be short-lived. The Fusoreina was designed as the stopgap solution to this capital problem.
> 
> Armok Industries and Manufacturing took the helm on this project, being one of only a few manufacturers capable of ship building to follow the Permaisuri’s expedition into the Sector. Named after one of the CEO’s friends who perished at the Battle of Aurora, the Fusoreina was the first true battleship fielded by the Auroran Navy within the Sector. In addition to heavy armor and abundant firepower, she was the test bed for both the recently reversed engineered damper fields, and AIM’s brand new Reflecta armor project. The result was that Fusoreina boasted unmatched armor protection within the sector.
> 
> Despite excelling in her role as a frontline warship, the cost of her armor and development meant she was not adopted into the Auroran Navy. However, her Reflecta armor lives on in the new Reflecta II modular armor plate, now mounted on most November fleet ships, including her replacement the Reisen II. The success of the Fusoreina project did win her many fans, and AIM took measures to reduce her costs while maintaining her performance, creating the Fusoreina II, which has now entered the prototype stage.
> 
>  This rare ship is part of the 'Prototypes' that are accepted into limited service of the Auroran Federation Navy. The ship's complex armor plating was deemed to be too expensive to maintain as it requires dedicated logistic support to keep it running which made it heavily reliant on a secured logistic chain from a homeport.  It is painted with the navy dazzle camouflage patterns with gold stripes along the forward bow to signify its prototype status.

### Armor Section (L) — `uaf_m_fusoreina_larmor`

- **Designation:** Port Armor Section · **Size:** FRIGATE · **Tech:** Experimental Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE °
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_militaryGrade, uaf_noExplosion, uaf_reflective_armor_ii
- **Variants:** uaf_m_fusoreina_larmor_standard “Experimental”
- **Hull file:** `data/hulls/uaf_m_fusoreina_larmor.ship`

### Armor Section (L) — `uaf_m_fusoreina_rarmor`

- **Designation:** Starboard Armor Section · **Size:** FRIGATE · **Tech:** Experimental Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE °
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_militaryGrade, uaf_noExplosion, uaf_reflective_armor_ii
- **Variants:** uaf_m_fusoreina_rarmor_standard “Experimental”
- **Hull file:** `data/hulls/uaf_m_fusoreina_rarmor.ship`

### Seniraja — `uaf_seniraja`

- **Designation:** Heavy Cruiser · **Size:** CRUISER · **Tech:** Auroran Tech
- **Crew:** 210–335 · **Cargo:** 180 · **Fuel:** 100 · **Max burn:** 8 · **Phase/shield:** FRONT 150°
- **Hints/tags:**  / uaf_standard_rare_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_casemate_mounts_ii
- **Variants:** uaf_seniraja_assault “Assault”, uaf_seniraja_escort “Escort”, uaf_seniraja_experimental “Experimental”, uaf_seniraja_raider “Raider”, uaf_seniraja_standard “Standard”, uaf_seniraja_suppressor “Suppressor”, uaf_seniraja_zealot “Zealot”
- **Hull file:** `data/hulls/uaf_seniraja.ship`

**Description:**

> During the Battle of Aurora, the United Auroran Federation came face to face with a simple, effective cruiser design, which vastly outnumbered their own light cruisers and significantly more durable, making them one of the more pressing threats they faced. The Lillaru heavy cruiser could easily tear down other cruisers, although in the numbers faced, not fast enough, and the twin light cruisers Akatsuzuma and Inazuma simply did not have the endurance to fight these cruisers one on one, a difficult enough task with equal numbers, much less being outnumbered 2-to-1. The solution proposed by Auroran engineers was simple: a heavy cruiser with enough firepower and armor to make even a Rillaru captain nervous, the Seniraja.
> 
> The Seniraja was designed with one purpose and one purpose only: to engage and destroy other cruisers. Like many cruisers in the Auroran Navy, the Seniraja boasts higher than normal firepower, being more akin to a battlecruiser. Unlike the other cruisers, the Seniraja boasts enough armor to withstand attacks from multiple ships, earning it the nickname “The Pocket Battleship”. To drive this nickname further home, it shares many of the same strengths and weaknesses as the Reisen class battleships, that being the all-forward firing arcs of its weaponry, its slower movement compared to its more nimble counterparts, and the resulting vulnerability to flanking attacks. And just like the Reisen, in a 1-on-1 duel, the Seniraja is the king of its weight class. Sometimes when designing solutions, simplicity is best.
> 
> "Anyone could effectively command a Seniraja. They literally have one job: hug your fleet's flagship, point your bow at the closest enemy, and say 'weapons free'." - Alexandra Yamato.

### Seniraja II (M) — `uaf_m_seniraja`

- **Designation:** Heavy Cruiser · **Size:** CRUISER · **Tech:** Auroran Tech
- **Crew:** 240–385 · **Cargo:** 225 · **Fuel:** 90 · **Max burn:** 7 · **Phase/shield:** FRONT 210°
- **Hints/tags:** SHIP_WITH_MODULES / uaf_military_rare_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_militaryGrade, uaf_casemate_mounts_ii
- **Variants:** uaf_m_seniraja_assault “Assault”, uaf_m_seniraja_experimental “Experimental”, uaf_m_seniraja_raider “Raider”, uaf_m_seniraja_spearhead “Spearhead”, uaf_m_seniraja_standard “Standard”, uaf_m_seniraja_suppressor “Suppressor”, uaf_m_seniraja_zealot “Zealot”
- **Hull file:** `data/hulls/uaf_m_seniraja.ship`

**Description:**

> During the Battle of Aurora, the United Auroran Federation came face to face with a simple, effective cruiser design, which vastly outnumbered their own light cruisers and significantly more durable, making them one of the more pressing threats they faced. The Lillaru heavy cruiser could easily tear down other cruisers, although in the numbers faced, not fast enough, and the twin light cruisers Akatsuzuma and Inazuma simply did not have the endurance to fight these cruisers one on one, a difficult enough task with equal numbers, much less being outnumbered 2-to-1. The solution proposed by Auroran engineers was simple: a heavy cruiser with enough firepower and armor to make even a Rillaru captain nervous, the Seniraja.
> 
> The Seniraja was designed with one purpose and one purpose only: to engage and destroy other cruisers. Like many cruisers in the Auroran Navy, the Seniraja boasts higher than normal firepower, being more akin to a battlecruiser. Unlike the other cruisers, the Seniraja boasts enough armor to withstand attacks from multiple ships, earning it the nickname “The Pocket Battleship”. To drive this nickname further home, it shares many of the same strengths and weaknesses as the Reisen class battleships, that being the all-forward firing arcs of its weaponry, its slower movement compared to its more nimble counterparts, and the resulting vulnerability to flanking attacks. And just like the Reisen, in a 1-on-1 duel, the Seniraja is the king of its weight class. Sometimes when designing solutions, simplicity is best.
> 
> "Anyone could effectively command a Seniraja. They literally have one job: hug your fleet's flagship, point your bow at the closest enemy, and say 'weapons free'." - Alexandra Yamato.
> 
> Now installed with an extra composite weapon mount in between the hulls, such minimal additional have increased the lethality of this already deadly cruiser.
> 
> This ship was given up-to-date military-grade upgrades and a unique camouflage pattern belonging to the Auroran Royal Navy's November Fleet which is led personally by the Queen of Yuria herself. Additional armor plating and durable protective coating were installed to enhance the survivability of this ship; albeit at the cost of slightly lowered maneuverability and speed due to additional weight.

### Machi APA (M) — `uaf_m_machi_apa`

- **Designation:** Troop Transport · **Size:** CRUISER · **Tech:** Auroran Tech
- **Crew:** 55–900 · **Cargo:** 250 · **Fuel:** 220 · **Max burn:** 7 · **Phase/shield:** OMNI 90°
- **Hints/tags:** CIVILIAN, TRANSPORT, UNDER_PARENT / uaf_m_ship_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_militaryGrade, uaf_atmospheric_entry, uaf_ground_support
- **Variants:** uaf_m_machi_apa_transport “Transport”
- **Hull file:** `data/hulls/uaf_m_machi_apa.ship`

**Description:**

> While the Sunami retains the title of the United Auroran Federation’s best troop landing ship, it is seldom used, except in operations where success is paramount to the Federation’s strategic objectives. For any other operation, the Federation uses the much cheaper and easier to maintain Machi-Apa troop transport.
> 
> In the grand scale of galactic combat, it is often easier to simply deploy larger numbers of marines. While technically able to carry a greater number, the Sunami is a very expensive troop ship, essentially combining the facets of a long range support cruiser, an aircraft carrier, and a troop transport all in one. This results in both longer production times and much higher costs. The Machi-Apa, on the other hand, has one role and one role only: to deliver as many troops to the battlefield swiftly and safely, cutting down the need for specialized equipment. While not the most comfortable ship for its occupants, the sheer volume that may be deployed at any given moment makes them the go-to choice for large scale operations.
> 
> “This thing’s a piece of junk! There’s no way this’ll work!” “It’s either this, or a space-walk.” - Audio log from Berthing 2 aboard the UAFS Red Oak, prior to an assault on Entiaris.

### Sekai — `uaf_sekai_s`

- **Designation:** S-Tanker · **Size:** DESTROYER · **Tech:** Auroran Tech
- **Crew:** 15–30 · **Cargo:** 15 · **Fuel:** 1000 · **Max burn:** 8 · **Phase/shield:** OMNI 90°
- **Hints/tags:** CIVILIAN, TANKER / uaf_ship_bp
- **Built-in hullmods:** uaf_increased_explosion, uaf_auroranEngineering
- **Variants:** uaf_sekai_s_standard “Standard”
- **Hull file:** `data/hulls/uaf_sekai_s.ship`

**Description:**

> Auroran tanker design had been stagnant for a long time. The recent developments in hyperspace travel meant that the Federation had to design new tankers capable of surviving the rigors of hyperspace storms and storing anti-matter… and with the Battle of Aurora fresh in everyone’s minds, able to survive the trials of combat. KOKIA Industries would helm this project, the first in the series being the Sekai-class armored tanker.
> 
> While supposedly a logistics ship, the Sekai is closer to a frigate with an oversized fuel tank than a tanker. With armor to rival actual military ships of its size, and weaponry  heavy enough to scare off similarly sized vessels, the Sekai has, unsurprisingly, claimed a few combat victories in self-defense. Helping it is the fact that its uncharacteristically aggressive design often sees it mistaken for an actual combat vessel. Pirates target the hapless “non-military” targets, leaving the Sekai free to escape unnoticed… or, more often than not, engage enemies alongside its escorts. The “lack of tankers” has reportedly also scared away some small-time pirates, as it means there must surely be a much larger fleet nearby.

### Wo — `uaf_wo_m`

- **Designation:** M-Tanker · **Size:** CRUISER · **Tech:** Auroran Tech
- **Crew:** 35–50 · **Cargo:** 50 · **Fuel:** 1650 · **Max burn:** 7 · **Phase/shield:** OMNI 120°
- **Hints/tags:** CIVILIAN, TANKER / uaf_ship_bp
- **Built-in hullmods:** uaf_increased_explosion, uaf_auroranEngineering
- **Variants:** uaf_wo_m_efficient “Efficient”, uaf_wo_m_expanded “Expanded”
- **Hull file:** `data/hulls/uaf_wo_m.ship`

**Description:**

> Auroran tanker design had been stagnant for a long time. The recent developments in hyperspace travel meant that the Federation had to design new tankers capable of surviving the rigors of hyperspace storms and storing anti-matter… and with the Battle of Aurora fresh in everyone’s minds, able to survive the trials of combat. KOKIA Industries would helm this project, the second in the series being the Wo-class armored tanker.
> 
> Many of the design decisions found on the Sekai appear here on the Wo as well, including armor comparable to actual military vessels, and unusually heavy armament for a logistic ship. While pound for pound less heavily armed than her little sister, she is still a popular choice for being more economically efficient while maintaining speed. Coupled with her larger than normal fuel tank for a tanker her size, the Wo is perhaps one of the most efficient mid-sized tankers available, while still being more than capable of defending herself.

### Tsutsumu — `uaf_tsutsumu_l`

- **Designation:** L-Tanker · **Size:** CAPITAL_SHIP · **Tech:** Auroran Tech
- **Crew:** 40–120 · **Cargo:** 300 · **Fuel:** 3500 · **Max burn:** 6 · **Phase/shield:** OMNI 150°
- **Hints/tags:** CIVILIAN, TANKER / uaf_standard_rare_bp
- **Built-in hullmods:** uaf_increased_explosion, uaf_auroranEngineering
- **Variants:** uaf_tsutsumu_l_efficient “Efficient”, uaf_tsutsumu_l_expanded “Expanded”
- **Hull file:** `data/hulls/uaf_tsutsumu_l.ship`

**Description:**

> Auroran tanker design had been stagnant for a long time. The recent developments in hyperspace travel meant that the Federation had to design new tankers capable of surviving the rigors of hyperspace storms and storing antimatter… and with the Battle of Aurora fresh in everyone’s minds, able to survive the trials of combat. KOKIA Industries would helm this project, the last in the series being the Tsutsumu-class armored tanker.
> 
> Following the pattern set by the Sekai and the Wo, the Tsutsumu is heavily armed and armored for a logistics ship. Perhaps most surprisingly, KOKIA Industries opted to lean fully into the fact that it looks more like a battleship than a tanker, boasting armor even heavier than the venerable Reisen battleships. With the capability to carry weaponry comparable to a battlecruiser and her own escort fighters, pirates often mistake her as the convoy’s flagship, and give her a wide berth, if they choose to engage at all. This has backfired a couple times, as pirate armadas sometimes misidentify her as the primary threat, but over all, her looming presence has kept convoys safe from attack.

### Junyo Delta — `uaf_junyo_delta`

- **Designation:** L-Freighter · **Size:** CAPITAL_SHIP · **Tech:** Auroran Tech
- **Crew:** 55–125 · **Cargo:** 2250 · **Fuel:** 440 · **Max burn:** 6 · **Phase/shield:** OMNI 45°
- **Hints/tags:** CIVILIAN, FREIGHTER / uaf_standard_rare_bp
- **Built-in hullmods:** uaf_auroranEngineering
- **Variants:** uaf_junyo_delta_efficient “Efficient”, uaf_junyo_delta_expanded “Expanded”
- **Hull file:** `data/hulls/uaf_junyo_delta.ship`

**Description:**

> After the Unifying War, the United Aurora Federation would begin its work on its space exploration vessels. Two were planned, the Cherry Vanguard and the Solvernia. Due to their sheer size, atmospheric construction was impossible, and the demand for raw material required far outstripped the ability for Aurora to handle, making it imperative the Federation had a reliable freighter for long distance hauling from neighboring planets. While the Nebula series blockade runners have served as the Federation’s primary cargo vessel, its size and armaments prevent it from being deployed en-masse. To remedy this situation, Vanguard Enterprises introduced the Junyo series  superfreighter.
> 
> The Junyo-Delta is a relatively simple design, simply taking a single extra-large cargo module and making it a ship of its own. Built out of the module itself, the Junyo-Delta is notably less appealing to the eye than other Auroran freighters. A portion of the module is set aside for crew living spaces and other vital machinery, and while these accommodations seem small on paper, the truth is that the allotted space is far greater than it seems. This proved to be a boon, as when pirates began attacking convoys, the Junyo-Delta saw its remaining living spaces converted into magazines and control systems for self-defence weapons. Opening up the interior of the remaining space also has made loading and unloading significantly easier, as well as allowing the Junyo to store cargo beyond its original dimensions, imitating her much larger predecessor. While this runs the risk the cargo may be damaged in a fight, its largely civilian usage means it stays away from the front, and seen as an acceptable risk.

### Miyo Juliet — `uaf_miyo_juliet`

- **Designation:** M-Freighter · **Size:** CRUISER · **Tech:** Auroran Tech
- **Crew:** 35–225 · **Cargo:** 1000 · **Fuel:** 200 · **Max burn:** 7 · **Phase/shield:** OMNI 65°
- **Hints/tags:** CIVILIAN, FREIGHTER / uaf_ship_bp
- **Built-in hullmods:** uaf_auroranEngineering
- **Variants:** uaf_miyo_juliet_standard “Standard”
- **Hull file:** `data/hulls/uaf_miyo_juliet.ship`

**Description:**

> After the Unifying War, the United Aurora Federation would begin its work on its space exploration vessels. Two were planned, the Cherry Vanguard and the Solvernia. Due to their sheer size, atmospheric construction was impossible, and the demand for raw material required far outstripped the ability for Aurora to handle, making it imperative the Federation had a reliable freighter for long distance hauling from neighboring planets. While the Nebula series blockade runners have served as the Federation’s primary cargo vessel, its size and armaments prevent it from being deployed en-masse. To remedy this situation, Vanguard Enterprises introduced the Junyo series  superfreighter.
> 
> Of course, with the large majority of these new superfreighters put into service to ferry large amounts of material for the Cherry Vanguard, Vanguard Enterprises used lessons from the Junyo-Delta to create the Miyo-Juliet. Like the other Vanguard freighters, the Miyo-Juliet comes with a modular cargo for ease of loading and unloading. Being scaled down for the planetside businesses of Aurora, the Miyo-Juliet started more akin to an airship than a spacecraft. The lack of pirates in-atmosphere has left her relatively unprotected compared to her larger counterpart, but she more than makes up for it by being not only more economical, but more space-efficient as well.

### Supolev Alpha — `uaf_supolev_alpha`

- **Designation:** S-Freighter · **Size:** DESTROYER · **Tech:** Auroran Tech
- **Crew:** 15–30 · **Cargo:** 500 · **Fuel:** 100 · **Max burn:** 8 · **Phase/shield:** OMNI 90°
- **Hints/tags:** CIVILIAN, FREIGHTER / uaf_ship_bp
- **Built-in hullmods:** uaf_auroranEngineering
- **Variants:** uaf_supolev_alpha_standard “Standard”
- **Hull file:** `data/hulls/uaf_supolev_alpha.ship`

**Description:**

> Vanguard Enterprises’ Supolev aerial hauler was a cargo airship that dominated the skies of Aurora, in use by many small businesses and moving companies. During the Unifying War, the Supolev became a very attractive target for all parties, so Vanguard armed it with their own anti-air missile platform. When time for the transition to the space-age came, the United Auroran Federation looked to Vanguard to create freighters. While the designs for the Junyo-Delta, Miyo-Juliet, and Cherry-Vanguard were being drafted, the Supolev received modifications to become space worthy as an interim freighter, becoming the Supolev-Alpha personal freighter.
> 
> The Supolev-Alpha would begin by ferrying personnel, tools, and equipment to new construction sites in orbit over Aurora. These would become orbital habitats and shipyards for the fledgling space fleet. As Miyo-Juliets and Junyo-Deltas started coming out, the Supolev-Alphas largely fell out of favor with large businesses and construction companies. Ironically, their small size proved to be a boon for the Supolevs, allowing them to escape the notice of pirates in search of the much more lucrative targets. Because of this, Supolevs in a transport fleet often had the role of carrying the most important cargo, their missile batteries being more than enough to handle pirate small-fry with nothing better to do.

### Nebula Bravo (M) — `uaf_m_nebula_bravo`

- **Designation:** L-Freighter · **Size:** CAPITAL_SHIP · **Tech:** Experimental Auroran Tech
- **Crew:** 50–100 · **Cargo:** 1800 · **Fuel:** 520 · **Max burn:** 8 · **Phase/shield:** OMNI 80°
- **Hints/tags:** CIVILIAN, FREIGHTER / uaf_military_rare_bp
- **Built-in hullmods:** uaf_auroranEngineering, uaf_militaryGrade
- **Variants:** uaf_m_nebula_bravo_runner “Runner”
- **Hull file:** `data/hulls/uaf_m_nebula_bravo.ship`

**Description:**

> The Nebula-Bravo is the oldest ship in the Federation, predating the Exoria and even the Federation itself. Inspired by an old Annabellen smuggler trick, where a majority of their “cargo ships” during their War of Independence were in fact barges towed by powerful tugs. What people call the Nebula-Bravo is actually two separate entities: an expendable cargo hold, and the ship itself. The idea being that if the ship was in danger of being destroyed, and its cargo expendable, the ship could detach itself from the cargo hold and escape on its own. When adopted into service by the then newly-formed United Aurora Federation, it was expected to be replaced by the then in development Junyo-Delta super freighter. The Junyo-Delta would be adopted by civilian industries, however the Nebula-Bravo remained in service with the military for ease of logistics. 
> 
> While she does not have as high a cargo capacity as her civilian counterpart, she could easily outrun most vessels. Additionally, the modular nature of the cargo hold allowed for a single Nebula to drop off one cargo unit and pick up another in a matter of minutes, vastly improving loading and unloading times by allowing them to occur before the freighter arrives and after it departs respectively. Due to the vital nature of these supplies, ejection of cargo to give pursuers the slip is quite rare in the age of space exploration. To compensate, the “expendable” cargo holds were outfitted with their own booster modules, assisting the Nebula-Bravo in its escape with a temporary boost of speed.
> 
> This rare ship is part of the 'Prototypes' that are declined into main service of the Auroran Federation Navy, but still chosen to be produced in limited numbers. It is painted with the navy dazzle camouflage patterns with gold stripes along the forward bow to signify its prototype status.

### Scinaut (SE) — `uaf_scinaut_suv`

- **Designation:** Research Vessel · **Size:** CRUISER · **Tech:** Auroran Tech
- **Crew:** 20–200 · **Cargo:** 200 · **Fuel:** 20 · **Max burn:** 8 · **Phase/shield:** FRONT 150°
- **Hints/tags:** CIVILIAN, TRANSPORT, LINER / uaf_standard_rare_bp
- **Built-in hullmods:** uaf_auroranEngineering, civgrade, repair_gantry, surveying_equipment
- **Variants:** uaf_scinaut_suv_standard “Standard”
- **Hull file:** `data/hulls/uaf_scinaut_suv.ship`

**Description:**

> Following the Battle of Aurora, a large amount of foreign wrecks and hazardous materials were left in orbit. Lacking experience in safely breaking apart ships, the United Aurora Federation turned to one of its foremost civilian experts in ship breaking and salvaging, the Nautical Preservation and Recovery Project. Having salvaged and reconstructed several warships from the ocean battlegrounds of the Unifying War, the Project would put together a team who would study the wrecks in space. This team would later grow into the new Salvage Categorization Institute. These SCI astronauts, or SCInauts for short, pioneered ship breaking in space for the Federation
> 
> In order to facilitate salvage in space, a new ship was constructed to suit their team’s needs. These large, cumbersome ships were ever-present in the months following the Battle of Aurora, scooping up everything they could find for identification and research. While a seemingly mundane and unimportant task, their swift and efficient cleanup of the space around Aurora allowed the Federation to quickly establish new orbital bases without fear of stray debris smashing into the stations. In their hurry to produce these ships, they were never given a name. However, with their widespread use and their almost exclusive ownership by the SCI, they would end up adopting the names of their crews, the Scinaut class salvage vessel.
> 
> Within the Persean Sector, Scinauts were the most important ships in the Auroran fleet. Without the ability to manufacture new ships, being able to salvage and recover damaged or destroyed ships became vital to the expedition’s survival. It was not until the settling of New Aurora that the Scinauts were allowed to rest, and even then, they remain ever-present in Auroran fleets, ready to pick apart and study the Federation’s adversaries in these unknown reaches of space.

### Osela (SE) — `uaf_osela_suv`

- **Designation:** Destroyer · **Size:** DESTROYER · **Tech:** Auroran Tech
- **Crew:** 10–90 · **Cargo:** 100 · **Fuel:** 90 · **Max burn:** 9 · **Phase/shield:** OMNI 90°
- **Hints/tags:**  / uaf_ship_bp
- **Built-in hullmods:** hiressensors, surveying_equipment, uaf_auroranEngineering, shielded_holds
- **Variants:** uaf_osela_suv_command “Command”, uaf_osela_suv_standard “Standard”, uaf_osela_suv_support “Support”
- **Hull file:** `data/hulls/uaf_osela_suv.ship`

**Description:**

> The Auroran Navy has many old designs still in service. From the venerable Lillarus, to the swift Nebulas, but none are quite as respected as the Osela. Before the Unifying War began, the race to reach the stars had been the primary competition between the various nations. While Ceyae had been the first to space, and Annabelle took the feat of the first manned space flight, Yuria would be the first to truly send explorers to the depths of space. Osela and her crew would be absent for virtually the entirety of the Unifying War, and they would come back to a changed Aurora.
> 
> Designed under the watchful eye of Henrietta Charlotte, the Osela took flight carrying the hopes of the Yurian people, and the dreams of a young princess Aeria. Her powerful antennae allowed her to maintain contact with Yuria, until accidentally smashing it passing through an asteroid belt. Despite this she would continue to log her journey and record a wide variety of data, even though no one could see it until her return. This, coincidentally, was just as monumental as her departure: The entire world was watching as the Osela returned after her long voyage, entering the atmosphere mere minutes after the new Queen of Yuria, Aeria Charlotte, gave her speech marking the end of the Unifying War. 
> 
> While her return should have been the end of her service, the coming  expedition into the sector saw not only her return to service, but also become the name ship for a series of command vessels, the Osela Command Ship. If the Eyeseau served as the eyes and ears of the fleet, the Osela served as its brain. The powerful sensor array and navigational suite received software updates to interface with military systems, allowing her to effectively coordinate fleets, and her relatively small size meant she was much less of a target than the more immediate threats of the new United Aurora Federation’s capital ships. Additionally, her powerful communication array was reinforced to not only withstand asteroid impacts, but also the rigors of combat. The result was a powerful communication array that allowed for clear message traffic, even in the heat of battle under heavy jamming. While many questioned the decision of using an old exploration vessel as a command ship, none questioned its effectiveness. Its ability to hold a fleet together, along with Queen Aeria Charlotte’s fondness for the vessel, has earned it the nickname “The Queen’s Soul.”

### Eyeseau (SE) — `uaf_eyeseau`

- **Designation:** Auxillary Vessel · **Size:** CAPITAL_SHIP · **Tech:** Advanced Auroran Tech
- **Crew:** 200–650 · **Cargo:** 300 · **Fuel:** 475 · **Max burn:** 8 · **Phase/shield:** OMNI 140°
- **Hints/tags:** CARRIER, SHIP_WITH_MODULES / uaf_military_rare_bp, uaf_eyeseau_omniscanner
- **Built-in hullmods:** uaf_auroranEngineering, uaf_enhanced_pd, uaf_eyeseau_omniscan_identifier
- **Variants:** uaf_eyeseau_command “Command”, uaf_eyeseau_explorer “Explorer”, uaf_eyeseau_standard “Standard”, uaf_eyeseau_support “Support”
- **Hull file:** `data/hulls/uaf_eyeseau.ship`

**Description:**

> The Eyeseau class is an auxiliary command ship that serves as a mobile hub for overall fleet communications, as well as serving as the Auroran Navy’s primary electronic warfare platform and early-warning radar. Based off of Yurian AWACS platforms that dominated the airspace of the Unifying War.
> 
> Commonly found in Auroran system defense fleets, these ships use their powerful radar arrays in order to detect man-made objects, usually pirates or would-be invaders, although they have also been seen used for search-and-rescue, locating stranded ships with accuracy much greater than standard Neutrino sensors. These same radars also contribute to her self-defense as well, allowing her to emit powerful jamming signals, disrupting enemy tracking and communications.
> 
> These powerful arrays come at a cost, the expenses limiting her production run, as well as requiring constant maintenance to keep them at optimal performance. Nonetheless, she has firmly entrenched herself as a vital part of any commander’s fleet, becoming the embodiment of the phrase “You can run, but you can’t hide.”
> 
> “Our hunt ends this day, pirate! There is nowhere you can flee that we cannot follow!” -Commander Genos Zalvus, pursuing an Entiaris raiding party
> 
> This rare ship is one of the prototypes not seen in offical Auroran Federation Navy service, but still chosen to be produced in limited numbers. It is painted with the navy's "dazzle" camouflage patterns with gold stripes along the forward bow to signify its prototype status.

### (module) — `uaf_eyeseau_front_ecm`

- **Designation:** Bow Jamming Pod · **Size:** FRIGATE · **Tech:** Advanced Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE 0°
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** never_detaches, uaf_noExplosion
- **Variants:** uaf_eyeseau_front_ecm_jammer “Jammer”
- **Hull file:** `data/hulls/uaf_eyeseau_front_ecm.ship`

### (module) — `uaf_eyeseau_rear_ecm`

- **Designation:** Stern Jamming Pod · **Size:** FRIGATE · **Tech:** Advanced Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE 0°
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** never_detaches, uaf_noExplosion
- **Variants:** uaf_eyeseau_rear_ecm_jammer “Jammer Pod”
- **Hull file:** `data/hulls/uaf_eyeseau_rear_ecm.ship`

### (module) — `uaf_eyeseau_left_tgt`

- **Designation:** Port Targeting Pod · **Size:** FRIGATE · **Tech:** Advanced Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE 0°
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** never_detaches, uaf_noExplosion
- **Variants:** uaf_eyeseau_left_tgt_pod “Targeting Pod”
- **Hull file:** `data/hulls/uaf_eyeseau_left_tgt.ship`

### (module) — `uaf_eyeseau_right_tgt`

- **Designation:** Starboard Targeting Pod · **Size:** FRIGATE · **Tech:** Advanced Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE 0°
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** never_detaches, uaf_noExplosion
- **Variants:** uaf_eyeseau_right_tgt_pod “Targeting Pod”
- **Hull file:** `data/hulls/uaf_eyeseau_right_tgt.ship`

### Roria Esvernia (SP) — `uaf_supercap_roria_esvernia`

- **Designation:** Elite Battleship · **Size:** CAPITAL_SHIP · **Tech:** Advanced Auroran Tech
- **Crew:** 450–700 · **Cargo:** 200 · **Fuel:** 500 · **Max burn:** 6 · **Phase/shield:** OMNI 120°
- **Hints/tags:** HIDE_IN_CODEX / uaf_elite_bp, no_bp_drop, restricted, no_drop_salvage, no_dealer, nex_buy_ship_mission_exclude
- **Built-in hullmods:** uaf_supercap_engineering, uaf_casemate_mounts, uaf_automataSpec
- **Variants:** uaf_supercap_roria_esvernia_siege “Siege”
- **Hull file:** `data/hulls/uaf_supercap_roria_esvernia.ship`

**Description:**

> During the early days after being stranded in the Sector, some of the combat reports provided by Automata recon units began mentioning ships of unknown origin. These ships were almost alien by design, and far more powerful compared to anything the Sector could muster. This forced the Aurorans to acknowledge that there was a far greater threat to their existence than their present opposition, one that even put the technological advantage of Tri-Tachyon to shame. With the standard Auroran doctrine of Fighter Superiority proving to be ineffective against this new threat, they turned to their older, still heavily relied upon philosophy: use more guns.
> 
> Originally designed as an experimental battleship project for the Automata Expeditionary Division, this super capital warship met the November doctrine of "Overwhelming Superior Firepower" while providing improved flexibility of Automata designs. A finely wrought fusion of two long thought-to-be incompatible doctrines, she was not without flaws.
> 
> Boasting tremendous firepower in the form of her Meitou Edge Type 4 main battery guns, she could deal significant suppressive damage at far greater range, especially when overcharged. However, the sheer size of the weapon required a sacrifice of the ship's small caliber weaponry, including a majority of its point defense systems. This is somewhat mitigated by its hangar bay allowing the deployment of interceptors and extending its engagement range by employing a siege module at the expense of mobility. Ultimately, however, the ship was far more costly than its in-service counterpart, the Rillaru-II, which delivered much of the same firepower for a fraction of the cost, while being considerably more maneuverable to boot.
> 
> Nevertheless, any upcoming adventurous investor may stumble upon this forgotten prototype and would find the ship worth every penny so long as it isn't thrown into impossible battles. She may not hold a candle to the mighty 'Warrior Princess' but if supported by enough friendlies - she will one day, be triumphant and worthy of that recognition denied after so long.
> 
> This ship has been retrofitted and heavily modified to meet the specifications required by the Auroran Automata Expeditionary Division. It's equipped with the latest avionics and prototype upgrades, allowing it to outperform its predecessors while also boasting a lower sensor profile, thanks to the stealth technology behind its durable and unique AED coating.

### Solvernia (YRN) — `uaf_supercap_slv_core`

- **Designation:** Flagship · **Size:** CAPITAL_SHIP · **Tech:** Advanced Auroran Tech
- **Crew:** 2500–4500 · **Cargo:** 1500 · **Fuel:** 1500 · **Max burn:** 5 · **Phase/shield:** OMNI 120°
- **Hints/tags:** HIDE_IN_CODEX, SHIP_WITH_MODULES / uaf_elite_bp, no_bp_drop, restricted, no_drop_salvage, no_dealer, nex_buy_ship_mission_exclude
- **Built-in hullmods:** uaf_parentEngine, never_detaches, uaf_noExplosion, uaf_supercap_engineering, uaf_militaryGrade, uaf_supercap_core_slv
- **Variants:** uaf_supercap_slv_core_elite “Elite”
- **Hull file:** `data/hulls/uaf_supercap_slv_core.ship`

**Description:**

> Every navy has a name passed down through generations of ships. For Aurorans, they revere one name in particular, which has been carried by 6 ships prior. And soon, their enemies will come to fear it. The Solvernia, nameship and only ship of the Solvernia-VII class dreadnoughts, 7th to bear the name, and pride of the Auroran Navy.
> 
> They would get its first taste of the dreadnought, not within their own territory, but in orbit over the Federation’s Homeworld, Aurora. She still had yet to be commissioned when an alien fleet arrived through the gate. To call her first moments out of the dockyards a trial by fire was an understatement. Still unproven and untested, Solvernia responded to the aggression by penetrating the first battleship she could get her hands on with her massive 88cm rail-cannons. Having pumped her first victim full of nuclear projectiles, the Solvernia would lead a counterattack, thrusting deep into the enemy fleet. Her presence demanded the enemy’s undivided attention, where her nigh impervious armor absorbed vigorous blows that would have ruined any other ship, and her powerful Melody fusion reactors granted her shields the stamina needed to weather such a vigorous pounding. 
> 
> While the planet was ravaged by the battle, Solvernia’s domination of the battlespace prevented the worst of it. Outrage at these unknown adversaries swept through the myriad peoples of Aurora like a wildfire. While her mission had originally been one of peace and exploration, the former research expedition became one searching for answers… and for some, vengeance. With Solvernia at the tip of the spear, the expedition would set forth beyond the gate… Into the Persean Sector.
> 
> “The Solvernia is the embodiment of our combined might and prosperity. She extends open arms to those who wish for a new age of peace, and will simultaneously be the end of any ship, station, or civilization who dares impede our autonomy. Respect existence or expect resistance; this I forewarn to all sovereign leaders across space, time, and beyond. The Aurorans see well past the event horizon, and nothing in this universe, or any universe, will stand in our way.” Aeria Charlotte Yuki, Permaisuri of the United Auroran Federation, Solvernia’s commissioning ceremony, 48 hours after the Battle of Aurora.

### (module) — `uaf_supercap_slv_fore_left`

- **Designation:** Port Defense Section · **Size:** FRIGATE · **Tech:** Advanced Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** FRONT 0°
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_supercap_module_slv, uaf_supercap_engineering, uaf_weaponCalibration
- **Variants:** uaf_supercap_slv_fore_left_std “Standard”
- **Hull file:** `data/hulls/uaf_supercap_slv_fore_left.ship`

### (module) — `uaf_supercap_slv_fore_right`

- **Designation:** Starboard Defense Section · **Size:** FRIGATE · **Tech:** Advanced Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** FRONT 0°
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_supercap_module_slv, uaf_supercap_engineering, uaf_weaponCalibration
- **Variants:** uaf_supercap_slv_fore_right_std “Standard”
- **Hull file:** `data/hulls/uaf_supercap_slv_fore_right.ship`

### (module) — `uaf_supercap_slv_engine_left`

- **Designation:** Port Engine Section · **Size:** FRIGATE · **Tech:** Advanced Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE 0°
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_supercap_module_slv, uaf_supercap_engineering, uaf_linkedEngine
- **Variants:** uaf_supercap_slv_engine_left_std “Standard”
- **Hull file:** `data/hulls/uaf_supercap_slv_engine_left.ship`

### (module) — `uaf_supercap_slv_engine_right`

- **Designation:** Starboard Engine Section · **Size:** FRIGATE · **Tech:** Advanced Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE 0°
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_supercap_module_slv, uaf_supercap_engineering, uaf_linkedEngine
- **Variants:** uaf_supercap_slv_engine_right_std “Standard”
- **Hull file:** `data/hulls/uaf_supercap_slv_engine_right.ship`

### Armor Section (SLV) — `uaf_xl_reflecta_left`

- **Designation:** Armor Section · **Size:** FRIGATE · **Tech:** Experimental Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE °
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_reflective_armor_ii
- **Variants:** uaf_xl_reflecta_left_armor “Armor”
- **Hull file:** `data/hulls/uaf_xl_reflecta_left.ship`

### Armor Section (SLV) — `uaf_xl_reflecta_right`

- **Designation:** Armor Section · **Size:** FRIGATE · **Tech:** Experimental Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE °
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_reflective_armor_ii
- **Variants:** uaf_xl_reflecta_right_armor “Armor”
- **Hull file:** `data/hulls/uaf_xl_reflecta_right.ship`

### Novaeria (SP) — `uaf_supercap_nvi_core`

- **Designation:** Flagship · **Size:** CAPITAL_SHIP · **Tech:** Advanced Auroran Tech
- **Crew:** 1715–8000 · **Cargo:** 2750 · **Fuel:** 3315 · **Max burn:** 7 · **Phase/shield:** OMNI 80°
- **Hints/tags:** HIDE_IN_CODEX, SHIP_WITH_MODULES / uaf_elite_bp, restricted, no_drop, no_drop_salvage, no_dealer, no_sell, nex_buy_ship_mission_exclude
- **Built-in hullmods:** uaf_automataSpec, uaf_supercap_engineering, uaf_supercap_core_novaeria, uaf_mobile_comm_relay, uaf_core_hangar_control, uaf_supercap_core_novaeria_configurator
- **Variants:** uaf_supercap_nvi_core_elite “Elite”
- **Hull file:** `data/hulls/uaf_supercap_nvi_core.ship`

**Description:**

> The Aurorans had intended for Solvernia for peace, to protect the Federation’s expeditions as they charted their courses throughout the Persean Sector. The Battle of Aurora changed that, transforming Solvernia from a testament of unity into a symbol of righteous indignation, an arbiter of justice. And so, now unwillingly settled into their new home within the Sector, the United Auroran Federation began work on a new symbol of their ideals: the Novaeria.
> 
> With the Solvernia becoming the flagship of the elite November Fleet, now so closely associated with the military might of the Federation, the Novaeria was designed to be her anti-thesis as the flagship of the Automata Expeditionary Division. Whereas Solvernia was made to protect the expeditions, Novaeria conducted them herself, given sensor suites and communications arrays as opposed to Solvernia’s armor and firepower. To assist her in these endeavors, she was given vast hangars, sprawling flight decks, and enormous docking clamps to service the many vessels that conducted surveys on her behalf, large and small. To many she would become a home away from home, a true “mother” ship for all exploration expeditions.
> 
> Despite being an envoy of peace, she was by no means defenseless. The same docking bays that serviced the survey ships could easily accommodate the massive Reisen battleships, or even her warrior counterpart, the Solvernia herself. Her many hangars and flight decks could unleash a veritable horde of strike craft, some large enough to even launch frigates and destroyers. If Solvernia brought peace to the Federation, Novaeria would maintain it, boldly going where none dared travel before. Whether she brings with her explorers or soldiers, would only be determined with time.
> 
> “With my creation, so ends the era of Persean meddling in our affairs. I mark the beginning of infinity. Our endless era of peace.” - [REDACTED]

### (module) — `uaf_supercap_nvi_left_section`

- **Designation:** Port Hangar Section · **Size:** FRIGATE · **Tech:** Advanced Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE 0°
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_automataSpec, uaf_supercap_engineering, uaf_supercap_module_novaeria, uaf_supercap_core_novaeria_configurator
- **Variants:** uaf_supercap_nvi_left_section_standard “Standard”
- **Hull file:** `data/hulls/uaf_supercap_nvi_left_section.ship`

### (module) — `uaf_supercap_nvi_right_section`

- **Designation:** Starboard Hangar Section · **Size:** FRIGATE · **Tech:** Advanced Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE 0°
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_automataSpec, uaf_supercap_engineering, uaf_supercap_module_novaeria, uaf_supercap_core_novaeria_configurator
- **Variants:** uaf_supercap_nvi_right_section_standard “Standard”
- **Hull file:** `data/hulls/uaf_supercap_nvi_right_section.ship`

### (module) — `uaf_supercap_nvi_ewac_section`

- **Designation:** Advanced Support Section · **Size:** FRIGATE · **Tech:** Advanced Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE 0°
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_automataSpec, uaf_supercap_engineering, uaf_supercap_module_novaeria, uaf_aegis_concord, uaf_supercap_core_novaeria_configurator
- **Variants:** uaf_supercap_nvi_ewac_section_standard “Standard”
- **Hull file:** `data/hulls/uaf_supercap_nvi_ewac_section.ship`

### Neoyselif Romeo (M) — `uaf_neoyselif_romeo`

- **Designation:** XL-Freighter · **Size:** CAPITAL_SHIP · **Tech:** Advanced Auroran Tech
- **Crew:** 100–150 · **Cargo:** 10000 · **Fuel:** 2250 · **Max burn:** 6 · **Phase/shield:** PHASE 80°
- **Hints/tags:** CIVILIAN, FREIGHTER, SHIP_WITH_MODULES / uaf_elite_bp, restricted, no_drop, no_drop_salvage, no_dealer, nex_buy_ship_mission_exclude
- **Built-in hullmods:** uaf_supercap_engineering
- **Variants:** uaf_neoyselif_romeo_standard “Standard”
- **Hull file:** `data/hulls/uaf_neoyselif_romeo.ship`

**Description:**

> The Neoyselif is the black sheep of Vanguard Enterprises, being its first, and only, design to be given to other shipbuilders. Originally conceived as the super-freighter to serve Aurora while the Cherry Vanguard took the bulk of freighters for her construction, the development of the Neoyselif was so absurd that if you told anyone, most would call you insane. The ship ended up only looking like a Vanguard design on the exterior thanks to many alterations made by the shipbuilders. Due to the massive scandals that arose from this, Vanguard never collaborated with other shipbuilders after the completion of the only ship in its class.
> 
> To begin with, the ship is well over 5 times the originally planned dimensions, dwarfing the already massive cargo modules of the Nebula series. While this meant she carried more cargo, it meant building her en masse was already impractical from the start. While the massive engines gave her an impressive top speed for a ship her size, her sheer girth still made her an easy target. Instead of reducing her to her planned dimensions, the shipbuilders opted to break from Vanguard’s design code of simply outrunning the enemy to allow her to fight back. This of course meant armor and guns, and the amount of armor needed to properly protect her saw build costs skyrocket even further. Magazines and turrets were mounted all over, and in the end, she appeared to be more of a battleship than a cargo freighter.
> 
> The completion of Neoyselif did not stop her from draining Vanguard’s pockets further. Upon launch, the shipbuilders assigned a captain fresh out of navigational school and hired a rather dubious crew. Eager to show off, the fresh-faced captain jumped the gun on launch. The ship, still connected to the dock, tore out docking clamps and fuel stations from the sudden acceleration. Smaller vessels, who thought the launch was much later, were caught by surprise as the Neoyselif emerged from what should have been a clear lane of traffic, smashing into the side of the armored freighter’s hull. Port authorities proceeded to seize the vessel, and the fines and lawsuits ensured that Vanguard would never entrust its projects to others again.

### Armor Section (XLM) — `uaf_neoyselif_romeo_armor`

- **Designation:** Armor Section · **Size:** FRIGATE · **Tech:** Experimental Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** NONE °
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_supercap_engineering, uaf_reflective_armor_ii, uaf_noExplosion, uaf_disposable_armor, uaf_neoyselif_gunnery_control
- **Variants:** uaf_neoyselif_romeo_armor_standard “Standard”
- **Hull file:** `data/hulls/uaf_neoyselif_romeo_armor.ship`

### Cherry Vanguard — `uaf_cherry_core`

- **Designation:** XXL-Hyper Freighter · **Size:** CAPITAL_SHIP · **Tech:** Advanced Auroran Tech
- **Crew:** 150–1000 · **Cargo:** 19000 · **Fuel:** 3700 · **Max burn:** 6 · **Phase/shield:** OMNI 60°
- **Hints/tags:** SHIP_WITH_MODULES,HIDE_IN_CODEX, CIVILIAN, FREIGHTER / uaf_elite_bp, restricted, no_drop, no_drop_salvage, no_dealer, nex_buy_ship_mission_exclude
- **Built-in hullmods:** uaf_auroranEngineering, uaf_enhanced_pd
- **Variants:** uaf_cherry_core_elite “Cherry Core”
- **Hull file:** `data/hulls/uaf_cherry_core.ship`

**Description:**

> Deep space exploration is not an endeavor to be taken lightly. Prior to the Battle of Aurora, there was no confirmation of any life beyond their little planet. Those going boldly into the unknown would need to supply themselves for extended periods of time, likely with no contact. Thus a vessel was made, the first testament to the might of the Federation’s industry, the Cherry Vanguard hyperfreighter.
> 
> The project was met with considerable resistance when it was unveiled. To construct a ship of this size was a massive undertaking, one that many nations of Aurora viewed as far too costly. In addition to this opposition, she faced some problems during construction as well. Her planned shields were far less efficient than originally calculated, resulting in both a much higher power demand and maintenance cost. The Permaisuri, however, had a solution, unveiling the first Macro Melody Drive. The Cherry Vanguard would also have some of her cargo space devoted to new flux batteries, designed for increased flux capacity and long term storage, to accommodate the massive increase in power generation. While this would lower her operational endurance by an estimated 20%, the new reactor allowed her to increase her operational range even further by vastly improving her thrust. With the Permaisuri’s willingness to contribute her own nation’s top secret research, the rest of the world saw just how far she was willing to take this project to completion. Opposing leaders would reluctantly stand down in the face of popular support for the project, and the Cherry Vanguard would see completion on schedule.
> 
> Cherry Vanguard would be absent during the Battle of Aurora, reaching the end of her first endurance trial shortly after the battle’s conclusion. Upon learning of the events, her crew would be amongst the first to volunteer to travel beyond the gate. And true to her name, she would be the expedition’s vanguard into the depths of the Persean Sector, becoming the fleet’s home away from home in enemy territory, until the colonization of New Aurora.

### (module) — `uaf_cherry_center`

- **Designation:** Center Connector Section · **Size:** CRUISER · **Tech:** Advanced Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** FRONT 5°
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_auroranEngineering, uaf_enhanced_pd
- **Variants:** uaf_cherry_center_elite “Cherry Center Port”
- **Hull file:** `data/hulls/uaf_cherry_center.ship`

### (module) — `uaf_cherry_port_left`

- **Designation:** Port Cargo Section · **Size:** CRUISER · **Tech:** Advanced Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** FRONT 90°
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_auroranEngineering, uaf_enhanced_pd, uaf_shield_manipulator
- **Variants:** uaf_cherry_port_left_elite “Cherry Left Port”
- **Hull file:** `data/hulls/uaf_cherry_port_left.ship`

### (module) — `uaf_cherry_port_right`

- **Designation:** Starboard Cargo Section · **Size:** CRUISER · **Tech:** Advanced Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** FRONT 90°
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / module_hull_bar_only
- **Built-in hullmods:** uaf_auroranEngineering, uaf_enhanced_pd, uaf_shield_manipulator
- **Variants:** uaf_cherry_port_right_elite “Cherry Right Port”
- **Hull file:** `data/hulls/uaf_cherry_port_right.ship`

### Shield Missile Deployed — `uaf_shield_generator`

- **Designation:** Shield · **Size:** FIGHTER · **Tech:** Auroran Tech
- **Crew:** 0–0 · **Cargo:** 0 · **Fuel:** 0 · **Max burn:**  · **Phase/shield:** FRONT 90°
- **Hints/tags:** UNDER_PARENT, UNBOARDABLE, HIDE_IN_CODEX / 
- **Built-in hullmods:** shield_always_on
- **Hull file:** `data/hulls/uaf_shield_generator.ship`

### Lynx — `uaf_wing_lynx`

- **Designation:** Multi-Role Fighter · **Size:** FRIGATE · **Tech:** Nova Drive Yards R&D
- **Crew:** 1–2 · **Cargo:** 5 · **Fuel:** 15 · **Max burn:** 15 · **Phase/shield:** OMNI 180°
- **Hints/tags:** HIDE_IN_CODEX / fake_fighter, restricted, no_drop, no_drop_salvage, no_dealer, nex_buy_ship_mission_exclude, no_auto_penalty
- **Built-in hullmods:** uaf_experimental_fighter, uaf_limitedAmmo, uaf_melodyEngine, uaf_lynx_extensive_systems, uaf_automataSpec
- **Variants:** uaf_wing_lynx_ahft “Experimental”, uaf_wing_lynx_event “Prototype”
- **Hull file:** `data/hulls/uaf_wing_lynx.ship`

**Description:**

> An experimental strikecraft developed by the Nova Drive Yards R&D, fitted with unique melody engine reactor.

### Minime — `uaf_wing_minime`

- **Designation:** Defense Drone · **Size:** FIGHTER · **Tech:** Auroran Tech
- **Crew:** 0–0 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Variants:** uaf_wing_minime_drone “Defense Drone”
- **Hull file:** `data/hulls/uaf_wing_minime.ship`

**Description:**

> The Minime is an ancient design dating back to the unification war era, being one of the earliest UAVs in Auroran history. They were used as cheap autonomous gunfighters and many pilots who fought against them found them irritating when alone and deadly when in groups. Following the Battle of Auroria, some military engineers saw them as potentially useful point defense drones if they could be modernized. With this in mind, they were provided with omnidirectional movement thrusters and were added to the arsenal of the Rafflesaya Strategic Bomber, one of the only strikecraft in the Auroran arsenal large enough to accommodate them but not so large as to render them redundant.

### Taufan (NXP) — `uaf_ace_wing_taufan`

- **Designation:** Tactical Strike Fighter · **Size:** FIGHTER · **Tech:** Experimental Auroran Tech
- **Crew:** 2–2 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Built-in hullmods:** uaf_fighter_mod_ace, eccm
- **Variants:** uaf_ace_wing_taufan_nxp “Prototype Fighter”
- **Hull file:** `data/hulls/uaf_ace_wing_taufan.ship`

**Description:**

> The Taufan II (NXP) is a Ceyaen next-generation upgrade package for the only multirole heavy fighter with strategic capabilities. Combat data delivered by a certain Vice Admiral and her test flight squadron revealed several key weaknesses and flaws of the original design. In order to address the issues and lessen the logistical strain, the legendary Minibreve cruise missile was exchanged in favor of the lighter Microbreve missiles mounted on special hardpoints on the wings.
> 
> Although it no longer possesses enough firepower to destroy a ship by itself, it's still enough to deter ships and even completely annihilate enemy wings with unforgiving salvo of tactical microbreve anti-air missiles.

### Hyper Aria (YM) — `uaf_ace_wing_hyperaria`

- **Designation:** Superiority Fighter · **Size:** FIGHTER · **Tech:** Experimental Auroran Tech
- **Crew:** 2–2 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Hints/tags:**  / restricted, no_drop, no_drop_salvage, no_dealer
- **Built-in hullmods:** eccm, uaf_fighter_mod_ace
- **Variants:** uaf_ace_wing_hyperaria_custom “Prototype Fighter”
- **Hull file:** `data/hulls/uaf_ace_wing_hyperaria.ship`

**Description:**

> These fighters were derived from the aging Super Aria and heavily modified as part of an aviation project commissioned to rival the Forlorn. The airframe was reinforced with experimental materials and the engines were retrofitted with a reverse engineered power plant of Persean origin. This newfound flexibility permitted the installation of energized autocannons and the addition of more wing pylons. The reduced power limitations also enabled the installation of Royal Maneuvering Jets, enabling skilled pilots to perform exceptional maneuvers.
> 
> Such upgrades proved to be highly effective, particularly in the hands of a pilot that understands both themselves and the fighter they pilot, further cementing the Hyper Aria’s position as the ultimate air superiority fighter.
> 
> Though the Hyper Aria exceeded all expectations, political and economic pressure saw the project canned at the prototype testing phase, and the few existing fighters were left to gather dust until the Tilted Dagger Incident.

### Nekonyan II MIX (FE) — `uaf_ace_wing_nekonyan_mix`

- **Designation:** Tactical Attacker · **Size:** FIGHTER · **Tech:** Experimental Auroran Tech
- **Crew:** 2–2 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Built-in hullmods:** uaf_fighter_mod_ace, eccm
- **Variants:** uaf_ace_wing_nekonyan_mix_fe “Ace Attacker”
- **Hull file:** `data/hulls/uaf_ace_wing_nekonyan_mix.ship`

**Description:**

> A heavily modified Nekonyan craft whose alterations remain mostly classified. MIX is an acronym for Multi-dimensional Interceptor Experimental, a hypothetical upgrade package for the Nekonyan enabling a complete conversion into a fully automated stealth fighter. The new craft would be capable of rapidly traversing the battlefield with ease and striking decisively from unexpected angles.
> 
> Originally, a miniaturized Persean phase drive was to be installed and a Courtesan-class Neuko would serve as the pilot, a costly but necessary alternative as the risk proved to be too dangerous for a human pilot. Several daring experiments were conducted but the idea was eventually discarded as the Federation had a poor understanding of phase technologies at the time and was incapable of reproducing them. The adverse effects of P-space on AI was also discovered first-hand by the researchers who worked with the neuko pilots. 
> 
> Nevertheless, the remaining spacecraft that survived the experiments were given to an ace squadron and had their phase drive removed in exchange for external missile hardpoints made for brand new cluster kinetic cruise missiles.

### Super Forlorn II (HB) — `uaf_ace_wing_forlorn_hb`

- **Designation:** Heavy Fighter · **Size:** FIGHTER · **Tech:** Experimental Auroran Tech
- **Crew:** 1–1 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Built-in hullmods:** uaf_fighter_mod_ace, eccm
- **Variants:** uaf_ace_wing_forlorn_hb_ace “Ace Fighter”
- **Hull file:** `data/hulls/uaf_ace_wing_forlorn_hb.ship`

**Description:**

> Following the successful introduction of the Forlorn as the premier heavy fighter of the Federation, the latter quickly came to the dreadful realization that said fighter could barely keep up with many of the more advanced mass produced adversaries of the Persean Sector. The challenging demand for immediate modernization was accepted by a newcomer to the defense sector: High Beat Industries. A relatively small independent manufacturer specializing in avionics and electronics.
> 
>  Answering the demand for something packing a bigger punch while being able to shrug off incoming attacks, they transformed the craft from an armored fighter into an assault fighter capable of challenging significantly larger foes with its heavier armaments and missiles.
> 
> Regrettably, a prohibitive cost and a healthy dose of bureaucratic chaos led to limited deployment in the form of a single squadron. Ironic that the greatest adversary the project could not defeat came from within.

### Freesia-EX (ASF) — `uaf_ace_wing_freesia_x`

- **Designation:** Tactical Attacker · **Size:** FIGHTER · **Tech:** Experimental Auroran Tech
- **Crew:** 2–2 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Built-in hullmods:** uaf_fighter_mod_ace
- **Variants:** uaf_ace_wing_freesia_x_attacker “Prototype Attacker”
- **Hull file:** `data/hulls/uaf_ace_wing_freesia_x.ship`

**Description:**

> The Freesia-EX is an alternative air superiority fighter of Ceyaen design only recently built despite having long existed on paper. It inherits characteristics of past designs such as the Nekonyan and Super Aria and combines them to improve the strengths of both. Relying on heavy firepower and superior mobility to win fights while using its advanced control systems to keep enemies under constant pressure and unable to fight back. Despite being successful in its testing phases, the project was ultimately cancelled in favor of the Forlorn as the Federation’s mainstay heavy fighter. 
> 
> This fighter would have met the same fate as the Hyper Aria and other experimental projects had a wealthy benefactor not revived the project and overseen an exclusively limited production. Only those with the right connections can qualify to pilot these magnificent beasts.

### Menascar II/N (SP) — `uaf_wing_ai_menascar_ii`

- **Designation:** Nuclear Bomber · **Size:** FIGHTER · **Tech:** Advanced Auroran Tech
- **Crew:** 6–6 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Built-in hullmods:** uaf_gunship_mod_1
- **Variants:** uaf_wing_ai_menascar_ii_nsp “Nuclear Bomber”
- **Hull file:** `data/hulls/uaf_wing_ai_menascar_ii.ship`

**Description:**

> The desire to redistribute the Taufan’s firepower as well as the need of a reliable platform capable of delivering its devastating payload to the enemy led to the creation of the Menascar II/N as an improvised solution. One capable of a swift and elegant delivery and return. The Taufan’s service record may be legendary, but many elements within Naval High Command believed that its reputation and the stories told by its survivors and witnesses overshadowed its true viability. They considered it an unacceptable risk to place so many resources in such a vulnerable fighter.

### Petunia (SP) — `uaf_wing_ai_petunia`

- **Designation:** Heavy Bomber · **Size:** FIGHTER · **Tech:** Advanced Auroran Tech
- **Crew:** 8–8 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** FRONT 120°
- **Built-in hullmods:** uaf_gunship_mod_1
- **Variants:** uaf_wing_ai_petunia_hvb “Super Heavy Bomber”
- **Hull file:** `data/hulls/uaf_wing_ai_petunia.ship`

**Description:**

> The Petunia is a brand new alternative to the Hyacinth and is the flagship product of the Automata Division’s Black Flower Project. It still resembles its predecessor: The Hyacinth, but now bears several notable differences. Instead of high explosive unguided bombs, it now carries a new breed of bombs capable of limited guidance armed with electromagnetic shaped warheads designed to effectively counter shields. This makes it ideal against adversaries that favor shields over armor. Like other Automata Strikecraft, it is designed to fly without human interference.

### Veronica (SP) — `uaf_wing_ai_veronica`

- **Designation:** Heavy Attacker · **Size:** FIGHTER · **Tech:** Advanced Auroran Tech
- **Crew:** 4–4 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** FRONT 120°
- **Built-in hullmods:** uaf_fighter_mod_2
- **Variants:** uaf_wing_ai_veronica_hvattacker “Advanced Attacker”
- **Hull file:** `data/hulls/uaf_wing_ai_veronica.ship`

**Description:**

> The Veronica is a next-generation anti-ship heavy fighter, designed, constructed and used exclusively by the Automata forces. It is heavily armed with energy autocannons and a single dual-barreled heavy turret mounted on top of the chassis capable of complete coverage. The size of this fighter deceives many of its opponents, who rarely expect it to be capable of flying swiftly enough to keep up with its smaller compatriots.

### Puterisaya (SP) — `uaf_wing_ai_puterisaya`

- **Designation:** Gunship · **Size:** FIGHTER · **Tech:** Advanced Auroran Tech
- **Crew:** 10–10 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** OMNI 75°
- **Built-in hullmods:** uaf_weaponCalibration, uaf_gunship_mod_1
- **Variants:** uaf_wing_ai_puterisaya_gunship “Advanced Gunship”
- **Hull file:** `data/hulls/uaf_wing_ai_puterisaya.ship`

**Description:**

> The Puterisaya is a sister variant of the Puterakamu typically only used by ships large enough to house and maintain this enormous fighter. An automated hunter killer capable of harassing ships much larger than itself and contesting comparatively large swathes of the battlefield if supported properly. Its vast array of powerful energy autocannons and anti-air missiles will ensure only few will survive its relentless strafing attacks provided it can be protected against enemy point defense.

### Puterakamu (SP) — `uaf_wing_ai_puterakamu`

- **Designation:** Spearhead Horizon Gunship · **Size:** FIGHTER · **Tech:** Advanced Auroran Tech
- **Crew:** 10–10 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** OMNI 75°
- **Built-in hullmods:** uaf_gunship_mod_1
- **Variants:** uaf_wing_ai_puterakamu_torpedo “Advanced Torpedo Bomber”
- **Hull file:** `data/hulls/uaf_wing_ai_puterakamu.ship`

**Description:**

> As per request of the Automata Command, Puterakamu was recently upgraded with a new missile system capable of launching experimental cluster missiles. This powerful hunter-killer proved to be an invaluable addition to the Automata arsenal against the numerous threats that relied on sheer shield strength. It also comes equipped with high explosive anti-ship missiles to maintain its destructive power once the enemy’s shield goes down.

### Alcea (SP) — `uaf_wing_ai_alcea`

- **Designation:** Medium Bomber · **Size:** FIGHTER · **Tech:** Advanced Auroran Tech
- **Crew:** 4–4 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Built-in hullmods:** uaf_fighter_mod_2
- **Variants:** uaf_wing_ai_alcea_mb “Medium Bomber”
- **Hull file:** `data/hulls/uaf_wing_ai_alcea.ship`

**Description:**

> The middle child of the Black Flower series. The Alcea autonomous bomber carries a modest amount of Anti-Shield EMP bombs. It would also be the first bomber to be equipped with heavier caliber autocannon turrets loaded with kinetic rounds in place of the weaker and more common light turrets and medium turrets.

### Rosea (SP) — `uaf_wing_ai_rosea`

- **Designation:** Light Bomber · **Size:** FIGHTER · **Tech:** Advanced Auroran Tech
- **Crew:** 3–3 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Variants:** uaf_wing_ai_rosea_lb “Light Bomber”
- **Hull file:** `data/hulls/uaf_wing_ai_rosea.ship`

**Description:**

> The smallest creation of the Black Flower Project. The Rosea is slightly nimbler than its conventional cousin and carries the smallest examples of the project's signature Discharge Blossom class bomb. This armament is an anti-shield EMP weapon capable of arcing energy through shields to damage the systems behind.

### Parang (SP) — `uaf_wing_ai_parang`

- **Designation:** Rocket Attacker · **Size:** FIGHTER · **Tech:** Advanced Auroran Tech
- **Crew:** 1–1 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Built-in hullmods:** uaf_fighter_mod_2
- **Variants:** uaf_wing_ai_parang_attacker “Rocket Attacker”
- **Hull file:** `data/hulls/uaf_wing_ai_parang.ship`

**Description:**

> The Parang is a variant of the Keris class rocket attacker armed with energized kinetic rockets in place of high explosive rockets. It features the dark livery and autonomous combat capabilities standard for equipment developed and used by the Automata Expeditionary Division.

### Exoscar II (SP) — `uaf_wing_ai_exoscar_ii`

- **Designation:** Torpedo Bomber · **Size:** FIGHTER · **Tech:** Advanced Auroran Tech
- **Crew:** 2–2 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Built-in hullmods:** uaf_fighter_mod_2
- **Variants:** uaf_wing_ai_exoscar_ii_torpedo “Torpedo Bomber”
- **Hull file:** `data/hulls/uaf_wing_ai_exoscar_ii.ship`

**Description:**

> Many consider the Exoscar II to be a desperate attempt at modernizing the aging Exoscar so that its service may be extended for as long as possible. Despite numerous objections to the project and a collective desire to see the legendary bomber retired so that it may pass on gracefully, High Command maintained their stance. They insisted that a new set of torpedoes and the Automata Division’s specifications were all that was needed to rejuvenate this ancient chassis.

### Nekonyan (SP) — `uaf_wing_ai_nekonyan`

- **Designation:** Medium Fighter · **Size:** FIGHTER · **Tech:** Advanced Auroran Tech
- **Crew:** 2–2 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Built-in hullmods:** uaf_fighter_mod_1
- **Variants:** uaf_wing_ai_nekonyan_multirole “Multirole Fighter”
- **Hull file:** `data/hulls/uaf_wing_ai_nekonyan.ship`

**Description:**

> While the Super Aria’s reliability proved sufficient for the Navy’s conventional forces, the Automata Division believed that its human-centered specifications would result in wasted potential given that neukos do not suffer from the same limitations. This belief led to the development of the Nekonyan as a suitable choice for mass production. Boasting new energized armaments and anti-air missiles, It also comes with backwards compatibility for the few human pilots curious or capable enough to pilot it

### Revere (SP) — `uaf_wing_ai_revere`

- **Designation:** Gunfighter · **Size:** FIGHTER · **Tech:** Advanced Auroran Tech
- **Crew:** 1–1 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Built-in hullmods:** uaf_fighter_mod_1
- **Variants:** uaf_wing_ai_revere_standard “Gunfighter”
- **Hull file:** `data/hulls/uaf_wing_ai_revere.ship`

**Description:**

> The Revere is recognized as a member of the final generation of pure gunfighter craft alongside the Aria. Mostly ancient, its only new additions are its livery and autonomous flight modifications. Combat reports would demonstrate that even an obsolete platform such as this may still have a place on the battlefield given they still possess the capacity to escort larger ships.

### Naga (SP) — `uaf_wing_ai_naga`

- **Designation:** Advanced Fighter · **Size:** FIGHTER · **Tech:** Advanced Auroran Tech
- **Crew:** 2–2 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** FRONT 35°
- **Built-in hullmods:** uaf_fighter_mod_2
- **Variants:** uaf_wing_ai_naga_adv “Advanced Fighter”
- **Hull file:** `data/hulls/uaf_wing_ai_naga.ship`

**Description:**

> The ultimate next-generation multirole heavy fighter designed by the Automata Expeditionary Division. This fighter’s specifications are so advanced that many human pilots need assistive programs to be able to operate it safely and effectively. Alternatively, a neuko can act as a suitable assistant and copilot. Its avionics and navigational systems grant it such maneuverability that it bears the nickname Dragon for the ferocity and speed with which it can dance around opponents.

### Hyacinth II/N (M) — `uaf_wing_m_hyacinth_ii`

- **Designation:** Nuclear Bomber · **Size:** FIGHTER · **Tech:** Advanced Auroran Tech
- **Crew:** 8–8 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** FRONT 120°
- **Built-in hullmods:** uaf_gunship_mod_1
- **Variants:** uaf_wing_m_hyacinth_ii_nuke “Nuclear Bomber”
- **Hull file:** `data/hulls/uaf_wing_m_hyacinth_ii.ship`

**Description:**

> The Hyacinth II/N eventually came to fruition following the decision to redistribute the Taufan’s strategic firepower. The navy needed a bomber capable of a larger or equivalent quantity of WMDs but wished to avoid sinking more of their already sparse resources into developing a new spacecraft. The bombs would be reinforced with hardened armor plating but remain unguided to save cost and space. Though its armament is now significantly more devastating, it still requires friendly spacecraft to saturate enemy defenses in order to cover these new munitions as they approach their target.

### Pengawas (M) — `uaf_wing_m_pengawas`

- **Designation:** Guardian Gunship · **Size:** FIGHTER · **Tech:** Advanced Auroran Tech
- **Crew:** 6–6 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Built-in hullmods:** uaf_gunship_mod_1, pointdefenseai
- **Variants:** uaf_wing_m_pengawas_guardian “Guardian Gunship”
- **Hull file:** `data/hulls/uaf_wing_m_pengawas.ship`

**Description:**

> The Pengawas is commonly used for system patrol and escort duties for much larger ships. Equipped with defensive armaments such as flak cannons, wing mounted gatling cannon turrets and an array of anti-air missiles. Recently, she has also received a new addition to her arsenal: high-yield anti-air missiles. All of these defenses make the Pengawas ideal for protecting local airspace and intercept incoming threats through sheer ballistic firepower.

### Neoscar (M) — `uaf_wing_m_neoscar`

- **Designation:** Gunship · **Size:** FIGHTER · **Tech:** Auroran Tech
- **Crew:** 12–12 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Built-in hullmods:** uaf_weaponCalibration, uaf_gunship_mod_1
- **Variants:** uaf_wing_m_neoscar_gunship “Assault Gunship”
- **Hull file:** `data/hulls/uaf_wing_m_neoscar.ship`

**Description:**

> A large, experimental spacecraft whose strength is found in its powerful thrusters that enable a swift engagement and retreat upon payload delivery. This defining feature was once used for civilian use to transport cargo and personnel from surface to orbit as an SSTO ship before the Battle for Aurora. Now, it serves the Federation as a super heavy torpedo bomber, armed with torpedoes and kinetic rocket pods.

### Menascar I (M) — `uaf_wing_m_menascar`

- **Designation:** Torpedo Gunship · **Size:** FIGHTER · **Tech:** Auroran Tech
- **Crew:** 6–6 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Built-in hullmods:** uaf_gunship_mod_1
- **Variants:** uaf_wing_m_menascar_torpedo “Heavy Torpedo Bomber”
- **Hull file:** `data/hulls/uaf_wing_m_menascar.ship`

**Description:**

> An extensive conversion of the Neoscar, the Menascar is an offensively geared gunship designed to strike deep and harass anything that dares fly too close to her whether ship, strikecraft or missile. Its originator’s powerful engines also allow her to redeploy with ease, though not to the same extent as other strikecraft. She also saw frequent deployment as close-air support for ground operations, providing much needed firepower for troops below.

### Hyacinth (M) — `uaf_wing_m_hyacinth`

- **Designation:** Heavy Bomber · **Size:** FIGHTER · **Tech:** Auroran Tech
- **Crew:** 8–8 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** FRONT 120°
- **Built-in hullmods:** uaf_gunship_mod_1
- **Variants:** uaf_wing_m_hyacinth_hvb “Super Heavy Bomber”
- **Hull file:** `data/hulls/uaf_wing_m_hyacinth.ship`

**Description:**

> The largest of the Flower series, the Hyacinth fulfills the same role as its relatives at a proportionally larger scale. Sacrificing quantity for quality, it now carries an enormous payload of armored unguided bombs. It is often used against large targets such as capital vessels, space stations or even ground targets provided a support carrier is able to retrieve it as its own engines are incapable of escaping the atmosphere of most worlds.

### Noversky (M) — `uaf_wing_m_noversky`

- **Designation:** Heavy Attacker · **Size:** FIGHTER · **Tech:** Auroran Tech
- **Crew:** 4–4 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Built-in hullmods:** uaf_fighter_mod_2
- **Variants:** uaf_wing_m_noversky_hvattacker “Heavy Attacker”
- **Hull file:** `data/hulls/uaf_wing_m_noversky.ship`

**Description:**

> The Noversky has undergone a full modernization since its entry into naval service. The armaments aboard the older models proved to be ineffective against new enemies and so were replaced with more modern weaponry. Additionally, the airframe is now reinforced with modern materials and modular armor that was added to critical sections in order to improve survivability. It was given the nickname ‘Flapjack’ by pilots thanks to its unique shape.

### Sakurai (M) — `uaf_wing_m_sakurai`

- **Designation:** Medium Bomber · **Size:** FIGHTER · **Tech:** Auroran Tech
- **Crew:** 4–4 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Built-in hullmods:** uaf_fighter_mod_2
- **Variants:** uaf_wing_m_sakurai_mb “Medium Bomber”
- **Hull file:** `data/hulls/uaf_wing_m_sakurai.ship`

**Description:**

> The Sakurai is believed by many to be the most common bomber ever used by the Federation. Like its Flower siblings, it substitutes precision with volume. This classic saturation tactic proves to be surprisingly effective even in the age of spaceborne combat, as there are few evasive actions available to tightly grouped enemies or large targets in the face of such a large coverage.

### Hibiscus (M) — `uaf_wing_m_hibiscus`

- **Designation:** Light Bomber · **Size:** FIGHTER · **Tech:** Auroran Tech
- **Crew:** 3–3 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Built-in hullmods:** uaf_fighter_mod_2
- **Variants:** uaf_wing_m_hibiscus_lb “Light Bomber”
- **Hull file:** `data/hulls/uaf_wing_m_hibiscus.ship`

**Description:**

> The Hibiscus is the standard issue bomber of the Federation whose roots can be traced to before the Battle for Auroria. The smallest of the Flowers, It is commonly used in both space and ground operations. Its unguided bombs remain effective in space as it usually flies in large formations with others of its kind. Accuracy becomes a significantly lesser concern when enough of these bombs are deployed at once to mostly shield the crafts behind them from point defense.

### Exoscar (M) — `uaf_wing_m_exoscar`

- **Designation:** Torpedo Bomber · **Size:** FIGHTER · **Tech:** Auroran Tech
- **Crew:** 2–2 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Built-in hullmods:** uaf_fighter_mod_2
- **Variants:** uaf_wing_m_exoscar_torpedo “Torpedo Bomber”
- **Hull file:** `data/hulls/uaf_wing_m_exoscar.ship`

**Description:**

> Initially designed as a Single-Stage-To-Orbit (SSTO) spacecraft for civilian use, the Exoscar was militarized during the Battle for Aurora As the Federation desperately needed a ship capable of swiftly reaching orbital altitude to deliver a payload and return with minimal assistance. Though famed for its incredible speed, it came at a heavy fuel cost and the bomber was plagued with a short life expectancy. Despite this, many believed the Exoscar was simply too good to retire. Thus, the Federation never saw the need to develop a replacement and simply continued to upgrade and retrofit the old design.

### Keris (M) — `uaf_wing_m_keris`

- **Designation:** Rocket Attacker · **Size:** FIGHTER · **Tech:** Auroran Tech
- **Crew:** 1–1 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Built-in hullmods:** uaf_fighter_mod_2
- **Variants:** uaf_wing_m_keris_attacker “Rocket Attacker”
- **Hull file:** `data/hulls/uaf_wing_m_keris.ship`

**Description:**

> The Keris is a defanged version of the obsolete ‘Minersky’ attacker. The removal of fixed armaments proved to be necessary in order to make room for disposable pods of high-explosive rockets. These are designed to be detachable so as to be swiftly disposed of once all rockets have been fired. These changes also indirectly enhance the spacecraft's maneuverability as it is much lighter without the large railgun and autocannon of its originator.

### Super Aria (M) — `uaf_wing_m_superaria`

- **Designation:** Medium Fighter · **Size:** FIGHTER · **Tech:** Auroran Tech
- **Crew:** 1–1 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Built-in hullmods:** uaf_fighter_mod_1
- **Variants:** uaf_wing_m_superaria_multirole “Multirole Fighter”
- **Hull file:** `data/hulls/uaf_wing_m_superaria.ship`

**Description:**

> The Super Aria was originally designed to be used in-atmosphere on worlds like Old Auroria. However, the Battle for Aurora necessitated desperate measures as the Federation had not yet developed a dedicated fighter capable of exo-atmospheric flight. Upgrades and conversion kits were hastily developed to enable the Super Aria to fulfill this role. Initially, the glass canopy was still present but was swiftly replaced with a protective casing to improve pilot survivability. Maneuvering thrusters were installed at key points to take better advantage of space’s nature as a vacuum. Despite this, many strike craft designs still resemble aircraft. This is out of a desire to maintain atmospheric capabilities, to save costs and as a consequence of deeply ingrained design philosophies across the Federation’s defense industry and military.

### Aria (M) — `uaf_wing_m_aria`

- **Designation:** Light Gunfighter · **Size:** FIGHTER · **Tech:** Auroran Tech
- **Crew:** 1–1 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Built-in hullmods:** uaf_fighter_mod_1
- **Variants:** uaf_wing_m_aria_standard “Gunfighter”
- **Hull file:** `data/hulls/uaf_wing_m_aria.ship`

**Description:**

> An aging piece of Auroran engineering that remains in service despite predating the Battle of Auroria itself. This continued service is entirely attributable to its fairly simple design and ease of use. While the Federation now fields proper spacecraft for active combat, the Aria still sees action in back lines as training spacecraft and for patrol duties. Legend has it that if one masters the Aria, no creation of the Auroran people is beyond them.

### Forlorn (M) — `uaf_wing_m_forlorn`

- **Designation:** Heavy Fighter · **Size:** FIGHTER · **Tech:** Auroran Tech
- **Crew:** 1–1 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Built-in hullmods:** uaf_fighter_mod_1
- **Variants:** uaf_wing_m_forlorn_heavy “Heavy Fighter”
- **Hull file:** `data/hulls/uaf_wing_m_forlorn.ship`

**Description:**

> The Forlorn is the Federation’s mainstay heavy fighter. They are used when smaller fighter wings can no longer reliably handle the density of a battle and were developed as the result of a joint fighter program between Yuria and Anabelle. Though new pilots consider it sluggish and heavy, its pair of heavy chainguns and autocannons as well as its AMSSM point-defense missiles make it a force to be respected. It was the sole victor of the mainstay heavy fighter contract, thanks to its relatively cheap assembly and maintenance cost as well as ease of use, with experience gained from Super Aria.

### Rafflesya (M) — `uaf_wing_m_rafflesya`

- **Designation:** Strategic Bomber · **Size:** FIGHTER · **Tech:** Experimental Auroran Tech
- **Crew:** 60–60 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / restricted, no_drop, no_drop_salvage, no_dealer
- **Built-in hullmods:** uaf_gunship_mod_1, uaf_noLanding, armoredweapons
- **Variants:** uaf_wing_m_rafflesya_bomber “Super Heavy Bomber”
- **Hull file:** `data/hulls/uaf_wing_m_rafflesya.ship`

**Description:**

> Rafflesya is the largest strikecraft fielded by the Federation. Though it is often seen paired with the Isenoria class Aviation Battleship, it predates the latter’s existence, which was modified during its development stages to accommodate the former. Capable of both atmospheric flight and spaceflight, the approach of this monstrous bomber signals an encroaching vaporization at the hands of its dreaded arsenal of guns and ballistic missiles. Though mitigated by its drones and PD coverage, its primary weakness is its lumbering pace which makes it an easy target, one of the several reasons it remains a rarity on the battlefield. Protect it well, and it shall sweep away your foes.

### Rafflesya II (M) — `uaf_wing_m_rafflesya_ii`

- **Designation:** Strategic Bomber · **Size:** FIGHTER · **Tech:** Experimental Auroran Tech
- **Crew:** 60–60 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / restricted, no_drop, no_drop_salvage, no_dealer
- **Built-in hullmods:** uaf_auroranEngineering, uaf_gunship_mod_1, armoredweapons
- **Variants:** uaf_wing_m_rafflesya_ii_bomber “Super Heavy Bomber”
- **Hull file:** `data/hulls/uaf_wing_m_rafflesya_ii.ship`

**Description:**

> Though certainly effective, the original Rafflesya’s singular configuration left some wanting an alternative, thus leading to the creation of the Rafflesya II. The drone bays and internal missile bays were removed to make room for the more powerful systems needed for the Concord System to function. This also permitted the installation of more power-hungry weapons in place of the ballistic ordnance found on the original. Missile tubes were mounted on the outer hull as a substitute for the original ballistic missiles. The result trades its Alpha Strike potential for greater sustained fire capabilities

### Ribut — `uaf_drone_ribut`

- **Designation:** Drone · **Size:** FIGHTER · **Tech:** Auroran Tech
- **Crew:** 0–0 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Built-in hullmods:** targetingunit
- **Variants:** uaf_drone_ribut_sniper “Sniper”
- **Hull file:** `data/hulls/uaf_drone_ribut.ship`

**Description:**

> The second variant of the Moraffia was envisioned as an exploration vessel. As such, it was deemed necessary to provide it with a drone capable of protecting against fighters and missiles. The Ribut Protector is a small drone incapable of operating outside the immediate vicinity of its mothership. In exchange, it possesses explosive and energized autocannons as well as flak turrets. This as well as its ability to swiftly reposition itself and its surprising toughness make it ideal for defending against various threats.

### Sokhuri — `uaf_drone_sokhuri`

- **Designation:** Drone · **Size:** FIGHTER · **Tech:** Auroran Tech
- **Crew:** 0–0 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Built-in hullmods:** targetingunit
- **Variants:** uaf_drone_sokhuri_protector “Protector”
- **Hull file:** `data/hulls/uaf_drone_sokhuri.ship`

**Description:**

> Alongside the developing Drone Destroyer program came the desire to develop specialized autonomous drones capable of different roles in order to distinguish their parent motherships and justify their existence. Being little more than a pair of railguns with engines and flux coils, the Sokhuri specializes in long range harassment and lacks the ability to independently operate. As such, they are treated as more versatile turrets instead of proper strike craft. Many captains have been pleasantly surprised by their ability to maintain pressure on enemy shields and dissuade smaller ships from approaching.

### #Pengawas (GS) — `uaf_wing_pengawas`

- **Designation:** Air Defense Gunship · **Size:** ? · **Tech:** Advanced Auroran Tech
- **Crew:** 6–6 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°

### #Neoscar (GS) — `uaf_wing_neoscar`

- **Designation:** Anti Ship Gunship · **Size:** ? · **Tech:** Advanced Auroran Tech
- **Crew:** 10–10 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°

### #Puterisaya (AGS) — `uaf_wing_puterisaya`

- **Designation:** Hunter Killer Gunship · **Size:** ? · **Tech:** Advanced Auroran Tech
- **Crew:** 10–10 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** OMNI 75°

### #Puterakamu (SPHGS) — `uaf_wing_puterakamu`

- **Designation:** Spearhead Horizon Gunship · **Size:** ? · **Tech:** Advanced Auroran Tech
- **Crew:** 10–10 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** OMNI 75°

### #Revere — `uaf_wing_revere`

- **Designation:** Horizon Interceptor · **Size:** ? · **Tech:** Auroran Tech
- **Crew:** 1–1 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°

### #Taufan (NX) — `uaf_wing_taufan`

- **Designation:** Tactical Strike Fighter · **Size:** ? · **Tech:** Advanced Auroran Tech
- **Crew:** 2–2 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** FRONT 35°

### #Rafflesya (SvHB) — `uaf_wing_rafflesya`

- **Designation:** Strategic Bomber · **Size:** ? · **Tech:** Experimental Auroran Tech
- **Crew:** 40–40 · **Cargo:**  · **Fuel:**  · **Max burn:**  · **Phase/shield:** NONE 0°
- **Hints/tags:** UNBOARDABLE, HIDE_IN_CODEX / restricted, no_drop, no_drop_salvage, no_dealer

## Hull files with no ship_data.csv row

These `.ship` files exist but no row matches them (fighter hulls are covered in the fighters file).



## Ship descriptions with no matching hull

These entries in descriptions.csv match no hull; they may be cut or renamed content.

