# What UAF 0.8.5b changed

_Source: installed mod files, UAF 0.8.5b (2026-12-20), compared with the 0.8.5 files this compendium was built from._

0.8.5b is a balance pass against vanilla 0.98.5a and is marked compatible with 0.98.5a-RC9. The mod's own notes are at the end of [17-changelog-in-mod.md](17-changelog-in-mod.md). `rules.csv` and the text files did not change, so the lore, quest and dialogue notes and the [dialogue canvas](dialogue/dialgue-canvas.canvas) still match.

The tables below only list values that this compendium shows. Shield, peak time, supplies per month and fighter craft stats that are not in the tables here also changed.

## Ships

DP is the deployment cost (`supplies/rec`), FP the fleet points. The mod's change notes give the Supolev Alpha 6 DP and 650 cargo; the installed `ship_data.csv` says 4 and 500, which is what is listed here.

| Name | ID | Changes |
|---|---|---|
| Exoria | uaf_exoria | DP 20 → 18 |
| Perwira (M) | uaf_m_perwira | FP 3 → 2; DP 3 → 2 |
| Perwira II (SP) | uaf_ai_perwira | FP 5 → 4; DP 6 → 4 |
| Nakiha II (SP) | uaf_ai_nakiha | FP 7 → 8; DP 7 → 8; Hull 2250 → 1885; Flux 3000 → 2835; Diss. 300 → 230; OP 65 → 39; Speed 140 → 120 |
| Nakiha (M) | uaf_m_nakiha | FP 6 → 8; DP 6 → 8; Armor 325 → 265; Flux 3200 → 2955; OP 65 → 42 |
| Inazuma II (M) | uaf_m_inazuma | DP 20 → 26 |
| Lovela | uaf_lovela | FP 6 → 8; DP 6 → 8; Value 8750 → 26500 |
| Lovela II (M) | uaf_m_lovela | FP 7 → 8; Armor 425 → 255; Flux 3050 → 2845; OP 65 → 50; Value 10750 → 26500 |
| Lyora (MP) | uaf_lyora_prototype | FP 10 → 16 |
| Vaharagiri (SP) | uaf_ai_vaharagiri | FP 10 → 15; DP 11 → 15 |
| Vachasya (SP) | uaf_ai_vachasya | FP 13 → 18; DP 14 → 18; Diss. 500 → 460; OP 120 → 105 |
| Straffia | uaf_straffia | DP 13 → 11 |
| Sentry (CY/MP) | uaf_cy_sentry | FP 24 → 16; DP 20 → 23 |
| Sentry (M) | uaf_m_sentry | FP 22 → 11 |
| Rama II (SP) | uaf_ai_rama_corvette | FP 6 → 8; DP 7 → 8; Hull 1825 → 1710; Armor 275 → 240; Flux 3000 → 2570; OP 60 → 44; Speed 160 → 110 |
| Constelyria (SBR) | uaf_sbr_constelyria | DP 58 → 50 |
| Novayu (M) | uaf_novayu | FP 5 → 7; DP 6 → 7 |
| Rillaru II (SP) | uaf_ai_rillaru | FP 30 → 36; DP 47 → 60; Diss. 1450 → 1210; Speed 85 → 66 |
| Purcellyra (M) | uaf_purcellyra | FP 30 → 29; DP 55 → 48 |
| Sunami (MP) | uaf_sunami_prototype | DP 20 → 18 |
| Shinoria | uaf_shinoria | DP 20 → 18 |
| Shinoria II (M) | uaf_m_shinoria | FP 17 → 15; DP 24 → 21 |
| Isenoria II (MP) | uaf_m_isenoria | FP 20 → 33; DP 47 → 55 |
| Supolev Alpha | uaf_supolev_alpha | Size FRIGATE → DESTROYER; FP 4 → 6; Hull 2000 → 2500; Armor 370 → 400; Flux 1500 → 1800; Diss. 130 → 180; OP 32 → 45; Speed 145 → 60; Value 8750 → 22000; Cargo 225 → 500; Fuel 125 → 100; Max burn 10 → 8; Crew 15–55 → 15–30 |
| Scinaut (SE) | uaf_scinaut_suv | Value 132000 → 44500 |
| Osela (SE) | uaf_osela_suv | Value 42575 → 22000 |
| Eyeseau (SE) | uaf_eyeseau | DP 32 → 28 |
| Neoyselif Romeo (M) | uaf_neoyselif_romeo | Speed 55 → 40; Value 12000000 → 480000 |
| Cherry Vanguard | uaf_cherry_core | Value 85000000 → 960000; Cargo 35100 → 19000 |
| Petunia (SP) | uaf_wing_ai_petunia | Hull 800 → 485; Armor 600 → 365 |
| Alcea (SP) | uaf_wing_ai_alcea | Hull 500 → 195; Armor 250 → 100 |
| Exoscar II (SP) | uaf_wing_ai_exoscar_ii | Hull 500 → 420; Armor 100 → 85 |
| Revere (SP) | uaf_wing_ai_revere | Hull 450 → 345; Armor 80 → 60 |
| Hyacinth II/N (M) | uaf_wing_m_hyacinth_ii | Hull 1100 → 665; Armor 650 → 395 |
| Menascar I (M) | uaf_wing_m_menascar | Hull 850 → 685; Armor 400 → 325 |
| Hyacinth (M) | uaf_wing_m_hyacinth | Hull 1100 → 665; Armor 650 → 395 |
| Sakurai (M) | uaf_wing_m_sakurai | Hull 400 → 155; Armor 300 → 115 |
| Hibiscus (M) | uaf_wing_m_hibiscus | Hull 250 → 230; Armor 200 → 185 |
| Exoscar (M) | uaf_wing_m_exoscar | Hull 450 → 375; Armor 125 → 105 |
| Aria (M) | uaf_wing_m_aria | Hull 490 → 330; Armor 100 → 70 |
| Machi APA (M) | uaf_m_machi_apa | Cargo 420 → 250; Crew 55–970 → 55–900 |
| Sekai | uaf_sekai_s | Fuel 900 → 1000 |
| Wo | uaf_wo_m | Fuel 1475 → 1650 |

## Weapons

Also new: Clarinet S, Oboe S and Oboe M use their own MIRV projectiles, and the Minibreve launchers fire unguided rockets.

| Name | ID | Changes |
|---|---|---|
| Reina I/PD 20 MG | uaf_pd_reina | OP 3 → 4 |
| Decorative 12.7 MG | uaf_deco_mg | OP 1 → 2 |
| Edge Type 2 MPC | uaf_edge_type_ii | OP 12 → 9 |
| Edge Type 3 LPC | uaf_edge_type_iii | OP 22 → 16 |
| Merupaka I/20 EPD | uaf_merupaka_epd | OP 6 → 8 |
| Weiss II POM Rapid Flak | uaf_weiss_ii_pom | OP 10 → 15; Dmg/shot 50 → 48 |
| Triyia 30 CIWS | uaf_triyia_pdx | OP 12 → 13 |
| Penulisa 50 AS/R | uaf_penulisa_acx | OP 20 → 22; Dmg/shot 45 → 40 |
| Tona I/S 125 Railgun | uaf_tona_i | OP 7 → 5 |
| Tona II/M 254 Railgun | uaf_tona_ii | OP 13 → 11 |
| Tona III/L 452 Railgun | uaf_tona_iii | OP 23 → 21 |
| Vocal SRM Pod (S) | uaf_vocal_s_srm | Ammo 60 → 39 |
| Vocal SRM Pod (M) | uaf_vocal_m_srm | Ammo 120 → 73 |
| Typhoon Launcher (S) | uaf_typhoon_s_sasm | OP 3 → 4; Dmg/shot 5000 → 4000 |
| Typhoon Dual Pod (L) | uaf_typhoon_l_sasm | Dmg/shot 5000 → 4000 |
| Minibreve Alter | uaf_minibreve_emp | OP 8 → 7 |
| Minibreve Launcher (S) | uaf_minibreve_tnt_s | OP 8 → 7 |
| Minibreve Pod (M) | uaf_minibreve_tnt_m | OP 20 → 12 |
| Clarinet HE/MIRV Launcher (S) | uaf_clarinet_mirv_small | Ammo 10 → 6 |
| Clarinet HE/MIRV Pod (M) | uaf_clarinet_mirv_medium | Ammo 12 → 9 |
| Oboe KE/MIRV Launcher (S) | uaf_oboe_mirv_small | Ammo 8 → 5 |
| Amazoch KE/MIRV Launcher (S) | uaf_amazoch_s_asrm_single | Ammo 8 → 5 |
| #AWP Class I | uaf_fw_awp_class_i | Name #AWP Class I → AWP Class I; Range 2300 → 500; Dmg/shot 5000 → 6000; Ammo 2 → 1; Tags he0, no_drop, no_drop_salvage → missile1, he1, no_drop, no_drop_salvage, no_dealer, no_sell |

## Fighter wings

OP cost of the wing.

| Name | ID | Changes |
|---|---|---|
| Alcea (SP) | uaf_wing_ai_alcea | OP 15 → 20 |
| Rosea (SP) | uaf_wing_ai_rosea | OP 8 → 20 |
| Parang (SP) | uaf_wing_ai_parang | OP 13 → 17 |
| Exoscar II (SP) | uaf_wing_ai_exoscar_ii | OP 14 → 20 |
| Revere (SP) | uaf_wing_ai_revere | OP 6 → 8 |
| Sakurai (M) | uaf_wing_m_sakurai | OP 15 → 20 |
| Hibiscus (M) | uaf_wing_m_hibiscus | OP 8 → 20 |
| Keris (M) | uaf_wing_m_keris | OP 13 → 17 |
| Exoscar (M) | uaf_wing_m_exoscar | OP 14 → 20 |
| Aria (M) | uaf_wing_m_aria | OP 6 → 8 |

## Stock variants

159 of 326 variants were trimmed to fit their OP budget.

| Variant | File | Changes |
|---|---|---|
| uaf_ai_akatsuzuma_experimental | akatsuzuma/uaf_ai_akatsuzuma_experimental.variant | vents 25 → 21 |
| uaf_ai_akatsuzuma_suppressor | akatsuzuma/uaf_ai_akatsuzuma_suppressor.variant | vents 24 → 22 |
| uaf_ai_exoria_bomber | exoria/uaf_ai_exoria_bomber.variant | vents 5 → 0; capacitors 4 → 0 |
| uaf_ai_exoria_strategic | exoria/uaf_ai_exoria_strategic.variant | vents 3 → 0; capacitors 3 → 0 |
| uaf_ai_exoria_strike | exoria/uaf_ai_exoria_strike.variant | vents 3 → 0; capacitors 2 → 0 |
| uaf_ai_lillaru_experimental | lillaru/uaf_ai_lillaru_experimental.variant | vents 1 → 0; capacitors 1 → 0 |
| uaf_ai_maisya_aegis | maisya/uaf_ai_maisya_aegis.variant | vents 12 → 6; capacitors 8 → 6 |
| uaf_ai_maisya_standard | maisya/uaf_ai_maisya_standard.variant | vents 23 → 22 |
| uaf_ai_minoria_attacker | minoria/uaf_ai_minoria_attacker.variant | vents 6 → 2 |
| uaf_ai_minoria_patrol | minoria/uaf_ai_minoria_patrol.variant | vents 3 → 1; capacitors 2 → 0 |
| uaf_ai_minoria_strategic | minoria/uaf_ai_minoria_strategic.variant | capacitors 2 → 1 |
| uaf_ai_minoria_strike | minoria/uaf_ai_minoria_strike.variant | vents 3 → 0; capacitors 1 → 0 |
| uaf_ai_minoria_superiority | minoria/uaf_ai_minoria_superiority.variant | vents 6 → 2 |
| uaf_ai_nakiha_assault | nakiha/uaf_ai_nakiha_assault.variant | removed hullmods autorepair, hardenedshieldemitter, hardened_subsystems, targetingunit; vents 6 → 2; capacitors 5 → 0 |
| uaf_ai_nakiha_edgerunner | nakiha/uaf_ai_nakiha_edgerunner.variant | removed hullmods hardenedshieldemitter, targetingunit; removed weapons uaf_vocal_s_srm, uaf_merupaka_epd; vents 1 → 0; capacitors 2 → 0 |
| uaf_ai_nakiha_spearhead | nakiha/uaf_ai_nakiha_spearhead.variant | removed hullmods reinforcedhull, hardenedshieldemitter, hardened_subsystems, targetingunit; vents 6 → 0; capacitors 3 → 0 |
| uaf_ai_nakiha_standard | nakiha/uaf_ai_nakiha_standard.variant | removed hullmods ecm, hardenedshieldemitter, hardened_subsystems; vents 4 → 0; capacitors 6 → 0 |
| uaf_ai_nakiha_tactical | nakiha/uaf_ai_nakiha_tactical.variant | removed hullmods eccm, targetingunit; removed weapons uaf_minibreve_tnt_s; vents 6 → 0; capacitors 4 → 0 |
| uaf_ai_neuxoria_bomber | neuxoria/uaf_ai_neuxoria_bomber.variant | vents 5 → 0; capacitors 5 → 0 |
| uaf_ai_neuxoria_mothership | neuxoria/uaf_ai_neuxoria_mothership.variant | capacitors 3 → 1 |
| uaf_ai_neuxoria_strategic | neuxoria/uaf_ai_neuxoria_strategic.variant | vents 6 → 0; capacitors 5 → 0 |
| uaf_ai_neuxoria_strike | neuxoria/uaf_ai_neuxoria_strike.variant | vents 3 → 0; capacitors 2 → 0 |
| uaf_ai_neuxoria_superiority | neuxoria/uaf_ai_neuxoria_superiority.variant | vents 28 → 24 |
| uaf_ai_perwira_assault | perwira/uaf_ai_perwira_assault.variant | capacitors 2 → 0 |
| uaf_ai_rama_corvette_assault | rama/uaf_ai_rama_corvette_assault.variant | removed hullmods hardened_subsystems; vents 10 → 2; capacitors 5 → 0 |
| uaf_ai_rama_corvette_edgerunner | rama/uaf_ai_rama_corvette_edgerunner.variant | removed hullmods hardened_subsystems; vents 7 → 2; capacitors 5 → 0 |
| uaf_ai_rama_corvette_spearhead | rama/uaf_ai_rama_corvette_spearhead.variant | removed hullmods autorepair, reinforcedhull; vents 8 → 2; capacitors 4 → 0 |
| uaf_ai_rama_corvette_standard | rama/uaf_ai_rama_corvette_standard.variant | removed hullmods reinforcedhull, hardened_subsystems; vents 7 → 2; capacitors 4 → 1 |
| uaf_ai_rama_corvette_tactical | rama/uaf_ai_rama_corvette_tactical.variant | removed hullmods hardened_subsystems, reinforcedhull; capacitors 2 → 0 |
| uaf_ai_rillaru_experimental | rillaru/uaf_ai_rillaru_experimental.variant | vents 11 → 0 |
| uaf_ai_rillaru_raider | rillaru/uaf_ai_rillaru_raider.variant | capacitors 20 → 10 |
| uaf_ai_rillaru_spearhead | rillaru/uaf_ai_rillaru_spearhead.variant | vents 11 → 0; capacitors 5 → 0 |
| uaf_ai_rillaru_standard | rillaru/uaf_ai_rillaru_standard.variant | vents 9 → 6 |
| uaf_ai_vachasya_assault | vachasya/uaf_ai_vachasya_assault.variant | vents 18 → 6; capacitors 8 → 5 |
| uaf_ai_vachasya_command | vachasya/uaf_ai_vachasya_command.variant | vents 9 → 0; capacitors 2 → 0 |
| uaf_ai_vachasya_standard | vachasya/uaf_ai_vachasya_standard.variant | vents 20 → 12; capacitors 12 → 11 |
| uaf_ai_vachasya_suppressor | vachasya/uaf_ai_vachasya_suppressor.variant | vents 13 → 3; capacitors 6 → 3 |
| uaf_ai_vachasya_tactical | vachasya/uaf_ai_vachasya_tactical.variant | vents 20 → 6; capacitors 10 → 5 |
| uaf_ai_vaharagiri_assault | vaharagiri/uaf_ai_vaharagiri_assault.variant | vents 19 → 17 |
| uaf_ai_vaharagiri_standard | vaharagiri/uaf_ai_vaharagiri_standard.variant | vents 14 → 10 |
| uaf_ai_vaharagiri_tactical | vaharagiri/uaf_ai_vaharagiri_tactical.variant | vents 9 → 6 |
| uaf_akatsuzuma_raider | akatsuzuma/uaf_akatsuzuma_raider.variant | vents 7 → 0; capacitors 6 → 0 |
| uaf_akatsuzuma_support | akatsuzuma/uaf_akatsuzuma_support.variant | vents 20 → 18 |
| uaf_akatsuzuma_variant | akatsuzuma/uaf_akatsuzuma_standard.variant | vents 24 → 17 |
| uaf_cherry_center_elite | cherry/uaf_cherry_center_elite.variant | vents 10 → 5; capacitors 11 → 4 |
| uaf_exoria_attacker | exoria/uaf_exoria_attacker.variant | vents 3 → 2; capacitors 2 → 1 |
| uaf_exoria_bomber | exoria/uaf_exoria_strike.variant | vents 2 → 0; capacitors 3 → 0 |
| uaf_exoria_mothership | exoria/uaf_exoria_mothership.variant | vents 2 → 0; capacitors 2 → 0 |
| uaf_exoria_strategic | exoria/uaf_exoria_strategic.variant | capacitors 1 → 0 |
| uaf_exoria_superiority | exoria/uaf_exoria_superiority.variant | vents 6 → 5; capacitors 5 → 4 |
| uaf_eyeseau_command | eyeseau/uaf_eyeseau_command.variant | vents 1 → 0; capacitors 1 → 0 |
| uaf_eyeseau_explorer | eyeseau/uaf_eyeseau_explorer.variant | vents 13 → 9; capacitors 13 → 9 |
| uaf_eyeseau_standard | eyeseau/uaf_eyeseau_standard.variant | vents 9 → 7 |
| uaf_inazuma_assault | inazuma/uaf_inazuma_assault.variant | vents 24 → 22 |
| uaf_inazuma_standard | inazuma/uaf_inazuma_standard.variant | vents 30 → 28 |
| uaf_inazuma_support | inazuma/uaf_inazuma_support.variant | vents 24 → 13 |
| uaf_lillaru_assault | lillaru/uaf_lillaru_assault.variant | vents 13 → 7 |
| uaf_lillaru_experimental | lillaru/uaf_lillaru_experimental.variant | vents 12 → 1; capacitors 5 → 1 |
| uaf_lillaru_standard | lillaru/uaf_lillaru_standard.variant | vents 23 → 22 |
| uaf_lillaru_support | lillaru/uaf_lillaru_support.variant | vents 22 → 19 |
| uaf_lyora_prototype_strike | special/uaf_lyora_prototype_strike.variant | vents 10 → 8 |
| uaf_m_fusoreina_standard | fusoreina/uaf_m_fusoreina_standard.variant | vents 18 → 17 |
| uaf_m_fusoreina_tactical | fusoreina/uaf_m_fusoreina_tactical.variant | vents 33 → 20 |
| uaf_m_inazuma_experimental | inazuma/uaf_m_inazuma_experimental.variant | vents 19 → 16 |
| uaf_m_isenoria_prototype | isenoria/uaf_m_isenoria_prototype.variant | vents 30 → 22 |
| uaf_m_lovela_assault | lovela/uaf_m_lovela_assault.variant | removed hullmods autorepair; vents 8 → 1; capacitors 5 → 0 |
| uaf_m_lovela_multirole | lovela/uaf_m_lovela_multirole.variant | vents 10 → 3; capacitors 10 → 2 |
| uaf_m_lovela_standard | lovela/uaf_m_lovela_standard.variant | vents 10 → 1; capacitors 8 → 0 |
| uaf_m_lovela_suppressor | lovela/uaf_m_lovela_suppressor.variant | vents 9 → 0; capacitors 6 → 0 |
| uaf_m_machi_apa_transport | machi/uaf_m_machi_apa_transport.variant | vents 9 → 3 |
| uaf_m_minoria_attacker | minoria/uaf_m_minoria_attacker.variant | vents 7 → 3; capacitors 4 → 3 |
| uaf_m_minoria_patrol | minoria/uaf_m_minoria_patrol.variant | vents 6 → 5; capacitors 6 → 5 |
| uaf_m_minoria_strategic | minoria/uaf_m_minoria_strategic.variant | vents 5 → 3 |
| uaf_m_minoria_superiority | minoria/uaf_m_minoria_superiority.variant | vents 8 → 7; capacitors 7 → 6 |
| uaf_m_nakiha_multirole | nakiha/uaf_m_nakiha_multirole.variant | removed hullmods fluxbreakers, eccm, missleracks; vents 7 → 2; capacitors 3 → 0 |
| uaf_m_nakiha_raider | nakiha/uaf_m_nakiha_raider.variant | removed hullmods armoredweapons, missleracks; vents 5 → 0; capacitors 10 → 2 |
| uaf_m_nakiha_standard | nakiha/uaf_m_nakiha_standard.variant | removed hullmods autorepair, fluxbreakers, eccm, blast_doors; vents 7 → 1; capacitors 5 → 1 |
| uaf_m_nakiha_suppressor | nakiha/uaf_m_nakiha_suppressor.variant | vents 8 → 1; capacitors 5 → 0 |
| uaf_m_nebula_bravo_runner | special/uaf_m_nebula_bravo_runner.variant | vents 1 → 0; capacitors 1 → 0 |
| uaf_m_perwira_harasser | perwira/uaf_m_perwira_harasser.variant | vents 3 → 2 |
| uaf_m_perwira_standard | perwira/uaf_m_perwira_standard.variant | capacitors 4 → 3 |
| uaf_m_perwira_suppressor | perwira/uaf_m_perwira_suppressor.variant | capacitors 2 → 1 |
| uaf_m_reisen_command | reisen/uaf_m_reisen_command.variant | vents 30 → 28 |
| uaf_m_seiichi_assault | seiichi/uaf_m_seiichi_assault.variant | vents 11 → 10 |
| uaf_m_seiichi_escort | seiichi/uaf_m_seiichi_escort.variant | vents 12 → 7 |
| uaf_m_seiichi_standard | seiichi/uaf_m_seiichi_standard.variant | vents 19 → 17 |
| uaf_m_seiichi_kai_assault | seiichi/uaf_m_seiichi_kai_assault.variant | vents 8 → 6 |
| uaf_m_seiichi_kai_standard | seiichi/uaf_m_seiichi_kai_standard.variant | vents 20 → 18 |
| uaf_m_seiichi_kai_strike | seiichi/uaf_m_seiichi_kai_strike.variant | vents 15 → 12 |
| uaf_m_seniraja_assault | seniraja/uaf_m_seniraja_assault.variant | vents 18 → 16 |
| uaf_m_seniraja_raider | seniraja/uaf_m_seniraja_raider.variant | vents 9 → 4; capacitors 7 → 4 |
| uaf_m_sentry_prototype | sentry/uaf_m_sentry_prototype.variant | vents 4 → 2 |
| uaf_m_shinoria_attacker | shinoria/uaf_m_shinoria_attacker.variant | vents 13 → 11 |
| uaf_m_shinoria_defense | shinoria/uaf_m_shinoria_defense.variant | vents 18 → 16 |
| uaf_m_shinoria_strategic | shinoria/uaf_m_shinoria_strategic.variant | vents 18 → 10 |
| uaf_m_shinoria_superiority | shinoria/uaf_m_shinoria_superiority.variant | vents 13 → 11 |
| uaf_m_zepporia_assault | zepporia/uaf_m_zepporia_assault.variant | vents 27 → 9 |
| uaf_m_zepporia_bomber | zepporia/uaf_m_zepporia_bomber.variant | vents 8 → 0; capacitors 2 → 0 |
| uaf_m_zepporia_radical | zepporia/uaf_m_zepporia_radical.variant | vents 5 → 0 |
| uaf_m_zepporia_strategic | zepporia/uaf_m_zepporia_strategic.variant | vents 1 → 0 |
| uaf_m_zepporia_strike | zepporia/uaf_m_zepporia_strike.variant | vents 19 → 7; capacitors 10 → 6 |
| uaf_minoria_attacker | minoria/uaf_minoria_attacker.variant | vents 5 → 3 |
| uaf_minoria_bomber | minoria/uaf_minoria_bomber.variant | vents 9 → 0; capacitors 7 → 0 |
| uaf_minoria_strike | minoria/uaf_minoria_strike.variant | vents 5 → 0; capacitors 2 → 0 |
| uaf_minoria_superiority | minoria/uaf_minoria_superiority.variant | vents 5 → 3 |
| uaf_minoria_tactical | minoria/uaf_minoria_tactical.variant | vents 3 → 1 |
| uaf_miyo_juliet_standard | logistics/uaf_miyo_juliet_standard.variant | vents 4 → 3; capacitors 3 → 2 |
| uaf_nakiha_assault | nakiha/uaf_nakiha_assault.variant | vents 4 → 3 |
| uaf_novayu_escort | novayu/uaf_novayu_escort.variant | vents 8 → 7 |
| uaf_procastria_prototype_standard | procastria/uaf_procastria_prototype_standard.variant | vents 15 → 8; capacitors 8 → 7 |
| uaf_procastria_prototype_tactical | procastria/uaf_procastria_prototype_tactical.variant | vents 15 → 4; capacitors 4 → 3 |
| uaf_purcellyra_standard | purcellyra/uaf_purcellyra_standard.variant | vents 4 → 0; capacitors 3 → 0 |
| uaf_purcellyra_strategic | purcellyra/uaf_purcellyra_strategic.variant | vents 4 → 0; capacitors 3 → 0 |
| uaf_purcellyra_strike | purcellyra/uaf_purcellyra_strike.variant | vents 9 → 6; capacitors 7 → 6 |
| uaf_rama_corvette_raider | rama/uaf_rama_corvette_raider.variant | vents 4 → 3 |
| uaf_rama_corvette_tactical | rama/uaf_rama_corvette_tactical.variant | capacitors 7 → 4 |
| uaf_reisen_aegis | reisen/uaf_reisen_aegis.variant | vents 10 → 0; capacitors 9 → 0 |
| uaf_reisen_assault | reisen/uaf_reisen_assault.variant | vents 19 → 17 |
| uaf_reisen_standard | reisen/uaf_reisen_standard.variant | vents 25 → 22 |
| uaf_rillaru_assault | rillaru/uaf_rillaru_assault.variant | vents 17 → 11 |
| uaf_rillaru_frontline | rillaru/uaf_rillaru_frontline.variant | vents 7 → 0; capacitors 1 → 0 |
| uaf_rillaru_raider | rillaru/uaf_rillaru_raider.variant | vents 19 → 16; capacitors 28 → 15 |
| uaf_rillaru_standard | rillaru/uaf_rillaru_standard.variant | vents 28 → 22 |
| uaf_rillaru_suppressor | rillaru/uaf_rillaru_suppressor.variant | vents 18 → 16 |
| uaf_rillaru_tactical | rillaru/uaf_rillaru_tactical.variant | vents 18 → 0; capacitors 4 → 0 |
| uaf_sbr_constelyria_standard | special/uaf_sbr_constelyria_standard.variant | vents 10 → 1; capacitors 9 → 0 |
| uaf_scinaut_suv_standard | special/uaf_scinaut_suv_standard.variant | vents 6 → 5; capacitors 5 → 4 |
| uaf_sekai_s_standard | logistics/uaf_sekai_s_standard.variant | vents 3 → 1; capacitors 1 → 0 |
| uaf_seniraja_assault | seniraja/uaf_seniraja_assault.variant | vents 14 → 12 |
| uaf_seniraja_experimental | seniraja/uaf_seniraja_experimental.variant | vents 1 → 0; capacitors 1 → 0 |
| uaf_seniraja_standard | seniraja/uaf_seniraja_standard.variant | vents 22 → 20 |
| uaf_shinoria_attacker | shinoria/uaf_shinoria_attacker.variant | vents 10 → 3; capacitors 5 → 2 |
| uaf_shinoria_bomber | shinoria/uaf_shinoria_bomber.variant | vents 8 → 0; capacitors 7 → 0 |
| uaf_shinoria_mothership | shinoria/uaf_shinoria_mothership.variant | vents 7 → 5 |
| uaf_shinoria_strike | shinoria/uaf_shinoria_strike.variant | vents 6 → 1; capacitors 5 → 0 |
| uaf_shinoria_superiority | shinoria/uaf_shinoria_superiority.variant | vents 15 → 13 |
| uaf_straffia_defense | straffia/uaf_straffia_defense.variant | vents 12 → 11; capacitors 12 → 11 |
| uaf_straffia_standard | straffia/uaf_straffia_standard.variant | vents 13 → 12; capacitors 13 → 12 |
| uaf_sunami_prototype_assault | sunami/uaf_sunami_prototype_assault.variant | vents 5 → 2; capacitors 4 → 2 |
| uaf_sunami_prototype_bomber | sunami/uaf_sunami_prototype_bomber.variant | vents 14 → 7; capacitors 10 → 7 |
| uaf_sunami_prototype_patrol | sunami/uaf_sunami_prototype_patrol.variant | vents 6 → 3; capacitors 5 → 3 |
| uaf_sunami_prototype_strategic | sunami/uaf_sunami_prototype_strategic.variant | vents 3 → 0; capacitors 4 → 0 |
| uaf_sunami_prototype_superiority | sunami/uaf_sunami_prototype_superiority.variant | vents 9 → 7 |
| uaf_super_nakiha_prototype_ace | super_nakiha/uaf_super_nakiha_prototype_ace.variant | vents 8 → 6; capacitors 7 → 5 |
| uaf_super_nakiha_prototype_assault | super_nakiha/uaf_super_nakiha_prototype_assault.variant | vents 7 → 3 |
| uaf_supercap_slv_engine_left_std | solvii/uaf_supercap_slv_engine_left_std.variant | vents 7 → 6 |
| uaf_supercap_slv_engine_right_std | solvii/uaf_supercap_slv_engine_right_std.variant | vents 7 → 6 |
| uaf_supolev_alpha_standard | logistics/uaf_supolev_alpha_standard.variant | vents 9 → 10; capacitors 7 → 10 |
| uaf_tsutsumu_l_efficient | logistics/uaf_tsutsumu_l_efficient.variant | vents 17 → 15 |
| uaf_ularaya_prototype_assault | ularaya/uaf_ularaya_prototype_assault.variant | vents 5 → 4; capacitors 6 → 3 |
| uaf_ularaya_prototype_defense | ularaya/uaf_ularaya_prototype_defense.variant | vents 8 → 6; capacitors 7 → 5 |
| uaf_ularaya_prototype_strategic | ularaya/uaf_ularaya_prototype_strategic.variant | vents 1 → 0; capacitors 1 → 0 |
| uaf_wo_m_efficient | logistics/uaf_wo_m_efficient.variant | vents 4 → 3 |
| uaf_wo_m_expanded | logistics/uaf_wo_m_expanded.variant | vents 4 → 0; capacitors 3 → 0 |
| uaf_yrn_aeria_charlotte_flagship | special/uaf_yrn_aeria_charlotte_flagship.variant | vents 14 → 10 |
| uaf_yrn_mooparia_attacker | mooparia/uaf_yrn_mooparia_attacker.variant | vents 33 → 19; capacitors 21 → 19 |
| uaf_yrn_mooparia_strategic | mooparia/uaf_yrn_mooparia_strategic.variant | vents 19 → 9 |
| uaf_yrn_nonayen_classified | special/uaf_yrn_nonayen_classified.variant | vents 3 → 1; capacitors 3 → 1 |
| uaf_yrn_persephone_natasya_elite | special/uaf_yrn_persephone_natasya_elite.variant | vents 25 → 19 |
