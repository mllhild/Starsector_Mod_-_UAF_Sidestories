# Weapons

_Source: installed mod files, UAF v0.8.5b (mod_info.json), game 0.98.5a-RC9. Numbers refreshed from 0.8.5; every changed value is listed in [18-changes-0.8.5b.md](18-changes-0.8.5b.md)._

All rows of `data/weapons/weapon_data.csv`. Size and type come from the matching `.wpn` file.

## Summary table

| Name | ID | Size | Mount type | Tech | OP | Range | DPS | Dmg/shot | EMP | Ammo | Dmg type | Role | Tags | Value |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| Ivory 254 Support | uaf_ivory | MEDIUM | BALLISTIC | United Aurora Federation | 10 | 900 |  | 140 |  | 10 | HIGH_EXPLOSIVE | Anti Armor Cannon | he10, uaf_weapon_bp, uaf_ship_bp | 1500 |
| Ivory 254 Rapid | uaf_ivory_triple | MEDIUM | BALLISTIC | United Aurora Federation | 12 | 800 |  | 140 |  |  | HIGH_EXPLOSIVE | Anti Armor Cannon | he10, uaf_weapon_bp, uaf_m_ship_bp | 2400 |
| Medlav 254 Support | uaf_medlav_dual | MEDIUM | BALLISTIC | United Aurora Federation | 10 | 900 |  | 140 |  | 10 | KINETIC | Anti Shield Cannon | kinetic10, uaf_weapon_bp, uaf_ship_bp | 1500 |
| Medlav 254 Rapid | uaf_medlav_quad | MEDIUM | BALLISTIC | United Aurora Federation | 12 | 800 |  | 140 |  |  | KINETIC | Anti Shield Cannon | kinetic10, uaf_weapon_bp, uaf_m_ship_bp | 2400 |
| Claris 50 Cannon | uaf_claris_cn | SMALL | BALLISTIC | United Aurora Federation | 5 | 600 |  | 50 | 10 | 20 | KINETIC | Anti Shield Autocannon | kinetic6, uaf_weapon_bp, uaf_ship_bp | 600 |
| Cantata 50 Cannon | uaf_cantata_cn | SMALL | BALLISTIC | United Aurora Federation | 5 | 600 |  | 40 | 10 | 20 | HIGH_EXPLOSIVE | Anti Armor Autocannon | he6, uaf_weapon_bp, uaf_ship_bp | 600 |
| Reina I/PD 20 MG | uaf_pd_reina | SMALL | BALLISTIC | United Aurora Federation | 4 | 350 |  | 25 |  |  | FRAGMENTATION | Point Defense Autocannon | pd6, kinetic3, SR, uaf_weapon_bp, uaf_ship_bp | 450 |
| Reina II/PD 30 HMG | uaf_pd_reina_ii | SMALL | BALLISTIC | United Aurora Federation | 4 | 450 |  | 20 |  |  | KINETIC | Heavy Point Defense Autocannon | pd5, kinetic4, SR, uaf_weapon_bp, uaf_ship_bp | 500 |
| Yokata 155 Howitzer | uaf_yokata_155_cn | SMALL | BALLISTIC | United Aurora Federation | 3 | 600 |  | 125 |  | 10 | HIGH_EXPLOSIVE | Anti Armor Howitzer | he4, SR, uaf_weapon_bp, uaf_ship_bp | 750 |
| Decorative 12.7 MG | uaf_deco_mg | SMALL | BALLISTIC | United Aurora Federation | 2 | 325 |  | 20 |  | 50 | FRAGMENTATION | Backup Point Defense | pd1, SR, uaf_weapon_bp, uaf_ship_bp | 200 |
| Racun APS Pod | uaf_racun_pod | SMALL | BALLISTIC | United Aurora Federation | 2 | 200 |  | 25 | 10 | 200 | FRAGMENTATION | Active Protection System | pd2, uaf_weapon_bp, uaf_ship_bp | 300 |
| Flare Launcher Pod | uaf_flair_pod | SMALL | BALLISTIC | United Aurora Federation | 2 | 500 |  | 10 |  | 250 | ENERGY | Flare Launcher | pd2, uaf_weapon_bp, uaf_ship_bp | 300 |
| Catun II E-Railgun Dual | uaf_catun_ii_erg | MEDIUM | ENERGY | United Aurora Federation | 12 | 1000 |  | 225 | 150 |  | ENERGY | Multi Purpose Dual Railgun | energy12, uaf_ai_ship_bp, uaf_weapon_bp | 3250 |
| Catun III E-Railgun Dual | uaf_catun_iii_erg | LARGE | ENERGY | United Aurora Federation | 24 | 1000 |  | 375 | 250 |  | ENERGY | Multi Purpose Dual Railgun | energy17, uaf_automata_rare_bp, uaf_weapon_bp | 8500 |
| Edge Type 1 SPC | uaf_edge_type_i | SMALL | ENERGY | United Aurora Federation | 6 | 500 |  | 45 | 20 |  | ENERGY | Disruptive Cannon | energy6, uaf_ai_ship_bp, uaf_weapon_bp | 850 |
| Edge Type 1 SPC (Overload) | uaf_edge_type_i_overload | SMALL | ENERGY | United Aurora Federation | 6 | 500 |  | 80 | 55 |  | ENERGY | Disruptive Cannon |  | 850 |
| Edge Type 2 MPC | uaf_edge_type_ii | MEDIUM | ENERGY | United Aurora Federation | 9 | 600 |  | 85 | 25 |  | ENERGY | Disruptive Cannon | energy10, uaf_ai_ship_bp, uaf_weapon_bp | 2650 |
| Edge Type 2 MPC (Overload) | uaf_edge_type_ii_overload | MEDIUM | ENERGY | United Aurora Federation | 12 | 600 |  | 170 | 100 |  | ENERGY | Disruptive Cannon |  | 2650 |
| Edge Type 3 LPC | uaf_edge_type_iii | LARGE | ENERGY | United Aurora Federation | 16 | 800 |  | 205 | 50 |  | ENERGY | Disruptive Cannon | energy19, uaf_automata_rare_bp, uaf_weapon_bp | 4565 |
| Edge Type 3 LPC (Overload) | uaf_edge_type_iii_overload | LARGE | ENERGY | United Aurora Federation | 22 | 800 |  | 345 | 200 |  | ENERGY | Disruptive Cannon |  | 4565 |
| Edge Type 4 XPC | uaf_edge_type_iv | LARGE | ENERGY | United Aurora Federation | 0 | 900 |  | 450 | 200 |  | ENERGY | Super Disruptive Cannon | energy25 | 20520 |
| Edge Type 4 XPC (Overload) | uaf_edge_type_iv_overload | LARGE | ENERGY | United Aurora Federation | 0 | 1000 |  | 650 | 600 |  | ENERGY | Super Disruptive Cannon | energy25 | 20520 |
| Axia Type 1 PSC | uaf_axia_type_i | SMALL | ENERGY | United Aurora Federation | 9 | 500 |  | 190 | 20 |  | ENERGY | Positron Shock Cannon | energy7, no_drop, no_drop_salvage | 1000 |
| Axia Type 2 PSC | uaf_axia_type_ii | MEDIUM | ENERGY | United Aurora Federation | 16 | 600 |  | 270 | 25 |  | ENERGY | Positron Shock Cannon | energy14, no_drop, no_drop_salvage | 3500 |
| Axia Type 3 PSC | uaf_axia_type_iii | LARGE | ENERGY | United Aurora Federation | 24 | 800 |  | 480 | 40 |  | ENERGY | Positron Shock Cannon | energy21, no_drop, no_drop_salvage | 7000 |
| Garuda 808 XLC | uaf_garuda_808_xlc | LARGE | ENERGY | United Aurora Federation | 0 | 1100 |  | 1200 | 600 |  | ENERGY | Shock Cannon | no_drop, no_drop_salvage, restricted | 300000 |
| Garuda 808 XLC (built-in) | uaf_garuda_808_xlc_bi | LARGE | ENERGY | United Aurora Federation | 0 | 1100 |  | 1500 | 600 |  | ENERGY | Shock Cannon | no_drop, no_drop_salvage, restricted | 300000 |
| Merupaka I/20 EPD | uaf_merupaka_epd | SMALL | ENERGY | United Aurora Federation | 8 | 450 |  | 18 | 5 |  | ENERGY | Point Defense Autocannon | pd7, energy7, SR, uaf_automata_weapon_bp, uaf_ai_ship_bp | 500 |
| Merupaka II/50 EPD | uaf_merupaka_ii_epd | MEDIUM | ENERGY | United Aurora Federation | 12 | 650 |  | 32 | 5 |  | ENERGY | Heavy Defense Autocannon | pd10, energy10, SR, uaf_automata_weapon_bp, uaf_ai_ship_bp | 2000 |
| Kanshee I/609 SXC | uaf_kanshee_sxc | LARGE | ENERGY | United Aurora Federation | 22 | 800 |  | 700 |  |  | ENERGY | Multi Purpose Cannon (HE) | energy20, LR, uaf_automata_rare_bp, uaf_weapon_bp | 4550 |
| Kanshee II/609 SXC | uaf_kanshee_ii_sxc | LARGE | ENERGY | United Aurora Federation | 24 | 800 |  | 700 |  |  | ENERGY | Multi Purpose Cannon (HE) | energy22, LR, uaf_automata_rare_bp, uaf_weapon_bp | 6550 |
| Cyrexa II 452 SXC | uaf_cyrexa_ii_sxc | LARGE | ENERGY | United Aurora Federation | 23 | 800 |  | 370 |  |  | ENERGY | Multi Purpose Cannon (AP) | energy20, LR, uaf_automata_rare_bp, uaf_weapon_bp | 6420 |
| Cyrexa II/D 608 SXC | uaf_cyrexa_ii_d_sxc | LARGE | ENERGY | United Aurora Federation | 24 | 800 |  | 750 |  |  | ENERGY | Multi Purpose Cannon (AP) | energy22, LR, uaf_automata_rare_bp, uaf_weapon_bp | 8860 |
| Weiss I Micro Flak | uaf_weiss_flk | SMALL | BALLISTIC | United Aurora Federation | 6 | 400 |  | 50 |  |  | FRAGMENTATION | Point Defense (Suppression) | pd3, uaf_weapon_bp, uaf_standard_rare_bp | 800 |
| Weiss II POM Rapid Flak | uaf_weiss_ii_pom | MEDIUM | BALLISTIC | United Aurora Federation | 15 | 600 |  | 48 |  |  | FRAGMENTATION | Point Defense (Suppression) | pd6, uaf_prototype_bp | 1200 |
| Weiss II Burst Flak | uaf_weiss_ii_flk | MEDIUM | BALLISTIC | United Aurora Federation | 12 | 600 |  | 200 |  |  | FRAGMENTATION | Point Defense (Area) | pd9, uaf_weapon_bp, uaf_standard_rare_bp | 1550 |
| Weiss III Cluster Flak | uaf_weiss_iii_flk | LARGE | BALLISTIC | United Aurora Federation | 20 | 750 |  | 250 |  |  | FRAGMENTATION | Point Defense (Directional) | pd16, uaf_weapon_bp, uaf_standard_rare_bp | 5800 |
| Weiss Split 600 | uaf_weiss_iii_flk_split0 | LARGE | BALLISTIC | United Aurora Federation | 0 | 600 |  | 120 |  |  | ENERGY | Dual-barrel Flak Gun | pd1 | 200 |
| Weiss Split 500 | uaf_weiss_iii_flk_split1 | LARGE | BALLISTIC | United Aurora Federation | 0 | 500 |  | 105 |  |  | ENERGY | Dual-barrel Flak Gun | pd1 | 300 |
| Weiss Split 400 | uaf_weiss_iii_flk_split2 | LARGE | BALLISTIC | United Aurora Federation | 0 | 400 |  | 125 |  |  | FRAGMENTATION | Dual-barrel Flak Gun | pd1 | 300 |
| Weiss Split 300 | uaf_weiss_iii_flk_split3 | LARGE | BALLISTIC | United Aurora Federation | 0 | 300 |  | 125 |  |  | FRAGMENTATION | Dual-barrel Flak Gun | pd1 | 300 |
| Weiss Split 200 | uaf_weiss_iii_flk_split4 | LARGE | BALLISTIC | United Aurora Federation | 0 | 200 |  | 125 |  |  | FRAGMENTATION | Dual-barrel Flak Gun | pd1 | 300 |
| Weiss Split 100 | uaf_weiss_iii_flk_split5 | LARGE | BALLISTIC | United Aurora Federation | 0 | 100 |  | 125 |  |  | FRAGMENTATION | Dual-barrel Flak Gun | pd1 | 300 |
| Phenex 818 R-Railgun | uaf_phenex_lrg | LARGE | BALLISTIC | United Aurora Federation | 0 | 1200 |  | 1200 | 600 |  | KINETIC | Supercapital Railgun | kinetic20, LR, no_drop, no_bp_drop, no_drop_salvage, restricted, no_dealer | 300000 |
| Phenex 818 R-Railgun (Overload) | uaf_phenex_lrg_overload | LARGE | BALLISTIC | United Aurora Federation | 0 | 1200 |  | 1200 | 1200 |  | KINETIC | Supercapital Railgun |  | 300000 |
| Target Beacon | uaf_solvernia_target_beacon | MEDIUM | MISSILE | United Aurora Federation | 0 | 1000 |  | 2000 |  |  | HIGH_EXPLOSIVE | Target Beacon | no_drop, no_drop_salvage, restricted | 200000 |
| Solvernia's Support Shells | uaf_solvernia_support_salvo | SMALL | MISSILE | United Aurora Federation | 0 | 1000 |  | 1200 |  |  | HIGH_EXPLOSIVE | Long Range Support | no_drop, no_drop_salvage, restricted | 200000 |
| Lion's Roar Launcher (L) | uaf_lion_roar | LARGE | MISSILE | United Aurora Federation | 2 | 3000 |  | 4000 | 2000 | 6 | HIGH_EXPLOSIVE | Delayed Fuse Bouncing Bomb (WMD) | strike8, rocket | 200 |
| Cyrexa 452 Rapid | uaf_cyrexa | LARGE | BALLISTIC | United Aurora Federation | 20 | 900 |  | 350 |  |  | KINETIC | Anti Capital (Shield) | kinetic19, LR, uaf_weapon_bp, uaf_military_rare_bp | 6420 |
| Cyrexa 452 Support | uaf_cyrexa_triple | LARGE | BALLISTIC | United Aurora Federation | 18 | 1000 |  | 450 |  |  | KINETIC | Anti Capital (Shield) | kinetic20, LR, uaf_weapon_bp, uaf_standard_rare_bp | 4210 |
| Herexa 609 Rapid | uaf_herexa_triple | LARGE | BALLISTIC | United Aurora Federation | 20 | 900 |  | 450 |  |  | HIGH_EXPLOSIVE | Anti Capital (Armor) | he20, LR, uaf_weapon_bp, uaf_military_rare_bp | 6420 |
| Herexa 609 Support | uaf_herexa | LARGE | BALLISTIC | United Aurora Federation | 18 | 1000 |  | 550 |  |  | HIGH_EXPLOSIVE | Anti Capital (Armor) | he19, LR, uaf_weapon_bp, uaf_standard_rare_bp | 5550 |
| Herexa 609 Autoloader | uaf_herexa_autoloader | LARGE | BALLISTIC | United Aurora Federation | 0 | 1000 |  | 500 |  | 12 | HIGH_EXPLOSIVE | Anti Capital (Armor) | no_drop, no_drop_salvage, no_dealer, restricted | 5550 |
| Shimata I/155 Auxillary | uaf_shimata_155_cn | MEDIUM | BALLISTIC | United Aurora Federation | 8 | 600 |  | 200 |  | 20 | HIGH_EXPLOSIVE | Anti Armor Howitzer | he8, SR, uaf_weapon_bp, uaf_ship_bp | 1450 |
| Shimata II/300 Auxillary | uaf_shimata_300_cn | LARGE | BALLISTIC | United Aurora Federation | 18 | 800 |  | 400 |  | 20 | HIGH_EXPLOSIVE | Anti Armor Howitzer | he10, SR, uaf_weapon_bp, uaf_ship_bp | 3450 |
| Hikone I/125 Auxillary | uaf_hikone_quad | MEDIUM | BALLISTIC | United Aurora Federation | 8 | 600 |  | 75 |  | 24 | KINETIC | Suppression Autocannon | kinetic9, uaf_weapon_bp, uaf_ship_bp | 1600 |
| Hikone II/203 Auxillary | uaf_hikone_ii_quad | LARGE | BALLISTIC | United Aurora Federation | 18 | 800 |  | 110 |  | 30 | KINETIC | Suppression Autocannon | kinetic12, uaf_weapon_bp, uaf_standard_rare_bp | 3600 |
| Enyria 30 CIWS | uaf_enyria_pdx | MEDIUM | BALLISTIC | United Aurora Federation | 12 | 600 |  | 8 | 30 | 225 | ENERGY | Point Defense (Suppression) | utility10, pd10, uaf_weapon_bp, uaf_ai_ship_bp | 6655 |
| Triyia 30 CIWS | uaf_triyia_pdx | MEDIUM | BALLISTIC | United Aurora Federation | 13 | 600 |  | 12 | 3 | 225 | FRAGMENTATION | Point Defense (Suppression) | utility10, pd10, uaf_weapon_bp, uaf_m_ship_bp | 6655 |
| Penulisa 50 AS/R | uaf_penulisa_acx | LARGE | BALLISTIC | United Aurora Federation | 22 | 700 |  | 40 |  | 500 | HIGH_EXPLOSIVE | Anti Armor (Suppression) | he19, uaf_weapon_bp, uaf_military_rare_bp | 6655 |
| Precisia 304 (built-in) | uaf_precisia_dual | MEDIUM | ENERGY | United Aurora Federation |  | 825 |  | 100 | 50 |  | ENERGY | General Purpose | kinetic10, LR, no_drop, no_bp_drop, no_drop_salvage, restricted, no_dealer | 2500 |
| Ivory 254/SG (built-in) | uaf_ivory_shotgun | MEDIUM | ENERGY | United Aurora Federation |  | 600 |  | 95 | 50 | 16 | HIGH_EXPLOSIVE | General Purpose | frag10, LR, no_drop, no_bp_drop, no_drop_salvage, restricted, no_dealer | 2500 |
| Rotan 452 (built-in) | uaf_rotan_452_cn | LARGE | BALLISTIC | United Aurora Federation | 18 | 900 |  | 680 |  |  | FRAGMENTATION | Artillery Cannon | strike10, LR, no_drop, no_bp_drop, no_drop_salvage, restricted, no_dealer | 4210 |
| Cyrexa Single Experimental | uaf_cyrexa_single | MEDIUM | BALLISTIC | United Aurora Federation | 25 | 900 |  | 450 |  | 15 | KINETIC | General Purpose | kinetic20, LR, no_drop, no_drop_salvage, restricted | 14210 |
| Cyrexa Improved Experimental | uaf_cyrexa_single_experimental | MEDIUM | BALLISTIC | United Aurora Federation | 25 | 1250 |  | 450 |  | 15 | KINETIC | General Purpose | kinetic20, LR, no_drop, no_drop_salvage, restricted | 14210 |
| Tona I/S 125 Railgun | uaf_tona_i | SMALL | BALLISTIC | United Aurora Federation | 5 | 700 |  | 130 | 160 |  | KINETIC | Anti Shield Railgun | kinetic7, LR, uaf_weapon_bp, uaf_m_ship_bp | 1000 |
| Tona II/M 254 Railgun | uaf_tona_ii | MEDIUM | BALLISTIC | United Aurora Federation | 11 | 1000 |  | 300 | 300 |  | KINETIC | Anti Shield Railgun | kinetic14, LR, uaf_weapon_bp, uaf_m_ship_bp | 2300 |
| Tona III/L 452 Railgun | uaf_tona_iii | LARGE | BALLISTIC | United Aurora Federation | 21 | 1100 |  | 600 | 600 |  | KINETIC | Anti Shield Railgun | kinetic21, LR, uaf_weapon_bp, uaf_military_rare_bp | 6000 |
| Tona IV/XL 608 (built-in) | uaf_tona_iv | LARGE | BALLISTIC | United Aurora Federation | 0 | 1450 |  | 2150 | 600 | 10 | KINETIC | Anti Capital Railgun | no_drop, no_drop_salvage, no_dealer, restricted | 145000 |
| Tona IV/XL 608 | uaf_sentry_gun | LARGE | BALLISTIC | United Aurora Federation | 0 | 1450 |  | 2200 | 600 |  | KINETIC | Anti Capital Railgun | no_drop, no_drop_salvage, no_dealer, restricted | 145000 |
| Tona IV/XL 608 Shell | uaf_sentry_gun_shell_case | SMALL | SYSTEM | United Aurora Federation | 0 | 10000 |  | 10 |  |  | KINETIC |  | no_drop, no_drop_salvage, restricted | 1 |
| Tona IV/XL 608 (Second) | uaf_sentry_gun_double | LARGE | BALLISTIC | United Aurora Federation | 0 | 1450 |  | 2200 | 600 |  | KINETIC | Anti Capital Railgun | no_drop, no_drop_salvage, no_dealer, restricted | 145000 |
| Downstream/XL 808 Cannon | uaf_downstream_xlc | LARGE | BALLISTIC | United Aurora Federation | 25 | 900 |  | 500 |  |  | HIGH_EXPLOSIVE | Anti Capital Cannon | he20, LR, uaf_prototype_bp | 16000 |
| Sakura ASM/MLRS (S) | uaf_missile_barrage_builtin | SMALL | MISSILE | United Aurora Federation | 0 | 3000 |  | 100 | 50 | 240 | HIGH_EXPLOSIVE | Micro Missile (Suppression) | strike7, missile0, no_drop, no_drop_salvage | 1000 |
| Sakura II/P | uaf_missile_sakura_songbird_module_builtin | SMALL | MISSILE | United Aurora Federation | 0 | 3000 |  | 100 | 50 | 240 | HIGH_EXPLOSIVE | Micro Missile (Suppression) | strike7, missile0, no_drop, no_drop_salvage | 1000 |
| Sakura ASM/MLRS | uaf_missile_barrage | LARGE | MISSILE | United Aurora Federation | 0 | 3500 |  | 150 | 50 | 360 | HIGH_EXPLOSIVE | Micro Missile (Suppression) | strike7, missile0, no_drop, no_drop_salvage | 1250 |
| Sakura II ASM/VMLRS | uaf_sakura_barrage | LARGE | MISSILE | United Aurora Federation | 0 | 3500 |  | 150 | 50 | 100 | HIGH_EXPLOSIVE | Micro Missile (Suppression) | strike7, missile0, no_drop, no_drop_salvage | 1250 |
| Sakura MLRS Catapult (L) | uaf_missile_barrage_catapult | LARGE | MISSILE | United Aurora Federation | 18 | 3500 |  | 150 | 50 | 240 | HIGH_EXPLOSIVE | Micro Missile (Suppression) | strike7, missile5, uaf_prototype_bp | 1250 |
| Rhythm LRM Pod (M) | uaf_rhythm_base_triple | MEDIUM | MISSILE | United Aurora Federation | 7 | 3500 |  | 250 |  | 18 | HIGH_EXPLOSIVE | Long Range Support Missile | strike3, missile3, uaf_missile_bp, uaf_ship_bp | 3000 |
| Rhythm LRM Catapult (L) | uaf_rhythm_l_lrm | LARGE | MISSILE | United Aurora Federation | 16 | 3500 |  | 250 |  | 60 | HIGH_EXPLOSIVE | Long Range Support Missile | strike6, missile6, uaf_missile_bp, uaf_ship_bp | 7700 |
| Selemene MSM Launcher (S) | uaf_selemene_s_mrm | SMALL | MISSILE | United Aurora Federation | 4 | 2000 |  | 50 | 600 | 3 | ENERGY | Disruptive Missile | missile5, strike5, uaf_missile_bp, uaf_ship_bp | 1200 |
| Selemene MSM Pod (M) | uaf_selemene_m_mrm | MEDIUM | MISSILE | United Aurora Federation | 8 | 2000 |  | 50 | 600 | 6 | ENERGY | Disruptive Missile | missile5, strike5, uaf_missile_bp, uaf_standard_rare_bp | 2400 |
| Selemene MSM Rack (L) | uaf_selemene_l_mrm | LARGE | MISSILE | United Aurora Federation | 18 | 2000 |  | 50 | 600 | 20 | ENERGY | Disruptive Missile | missile5, strike5, uaf_missile_bp, uaf_standard_rare_bp | 8800 |
| Exoscar/ASM Launcher (S) | uaf_exoscar_torpedo_base | SMALL | MISSILE | United Aurora Federation | 3 | 1500 |  | 875 |  | 3 | HIGH_EXPLOSIVE | Anti Ship Torpedo | strike7, rocket4, uaf_missile_bp, uaf_ship_bp | 3000 |
| Exoscar/ASM Pod (M) | uaf_exoscar_torpedo_med | MEDIUM | MISSILE | United Aurora Federation | 11 | 1500 |  | 875 |  | 8 | HIGH_EXPLOSIVE | Anti Ship Torpedo | strike10, rocket6, uaf_missile_bp, uaf_ship_bp | 5000 |
| Exoscar/AASM Rack (L) | uaf_exoscar_torpedo_large | LARGE | MISSILE | United Aurora Federation | 18 | 1500 |  | 875 |  | 8 | HIGH_EXPLOSIVE | Anti Ship Torpedo | strike10, rocket6, uaf_missile_bp, uaf_standard_rare_bp | 10500 |
| Exoscar/AASM Launcher (S) | uaf_exoscar_torpedo_base_shield | SMALL | MISSILE | United Aurora Federation | 5 | 1500 |  | 750 |  | 3 | HIGH_EXPLOSIVE | Anti Ship Torpedo | strike7, rocket7, uaf_missile_bp, uaf_m_ship_bp | 4300 |
| Vocal SRM Pod (S) | uaf_vocal_s_srm | SMALL | MISSILE | United Aurora Federation | 5 | 1000 |  | 100 |  | 39 | HIGH_EXPLOSIVE | Suppression Missile | utility4, missile4, uaf_missile_bp, uaf_ship_bp | 650 |
| Vocal SRM Pod (M) | uaf_vocal_m_srm | MEDIUM | MISSILE | United Aurora Federation | 8 | 1000 |  | 100 |  | 73 | HIGH_EXPLOSIVE | Suppression Missile | utility8, missile8, uaf_missile_bp, uaf_standard_rare_bp | 3500 |
| Vocal SRM Pod (L) | uaf_vocal_l_srm | LARGE | MISSILE | United Aurora Federation | 16 | 1000 |  | 100 |  | 360 | HIGH_EXPLOSIVE | Suppression Missile | utility14, missile14, uaf_missile_bp, uaf_standard_rare_bp | 6000 |
| Clemente MRM Launcher (S) | uaf_clemente_base | SMALL | MISSILE | United Aurora Federation | 5 | 1200 |  | 500 |  | 4 | HIGH_EXPLOSIVE | Anti Ship Missile | missile3, strike3, uaf_missile_bp, uaf_ship_bp | 800 |
| Clemente MRM (Built-in) | uaf_clemente_nakiha | SMALL | MISSILE | United Aurora Federation | 0 | 1200 |  | 500 |  | 8 | HIGH_EXPLOSIVE | Anti Ship Missile | missile1, strike1, no_drop, no_drop_salvage | 400 |
| Clemente MRM Pod (M) | uaf_clemente_s_mrm_double | MEDIUM | MISSILE | United Aurora Federation | 10 | 1200 |  | 500 |  | 8 | HIGH_EXPLOSIVE | Anti Ship Missile | missile3, strike3, uaf_missile_bp, uaf_standard_rare_bp | 4000 |
| Typhoon Launcher (S) | uaf_typhoon_s_sasm | SMALL | MISSILE | United Aurora Federation | 4 | 1500 |  | 4000 |  | 2 | FRAGMENTATION | Anti Ship Torpedo | strike8, rocket3, uaf_missile_bp, uaf_ship_bp | 800 |
| Typhoon Dual Pod (L) | uaf_typhoon_l_sasm | LARGE | MISSILE | United Aurora Federation | 22 | 1500 |  | 4000 |  | 6 | FRAGMENTATION | Anti Ship Torpedo | strike8, rocket3, uaf_missile_bp, uaf_standard_rare_bp | 4500 |
| Swaras MLRS (M) | uaf_swaras_m_mlrs | MEDIUM | MISSILE | United Aurora Federation | 15 | 2000 |  | 125 | 100 | 80 | KINETIC | Multi-Purpose Rocket | missile15, strike15, uaf_weapon_bp, uaf_m_ship_bp | 2650 |
| Swaras MLRS (L) | uaf_swaras_l_mlrs | LARGE | MISSILE | United Aurora Federation | 23 | 2500 |  | 175 | 100 | 180 | KINETIC | Multi-Purpose Rocket | missile19, strike19, uaf_weapon_bp, uaf_military_rare_bp | 6000 |
| Chorus AAM (S) | uaf_chorus_s_amm | SMALL | MISSILE | United Aurora Federation | 5 | 1000 |  | 150 | 50 | 16 | FRAGMENTATION | Point Defense (Guided) | utility8, missile6, uaf_missile_bp, uaf_military_rare_bp | 2000 |
| Chorus AAM (M) | uaf_chorus_m_amm | MEDIUM | MISSILE | United Aurora Federation | 8 | 1500 |  | 200 | 50 | 24 | FRAGMENTATION | Point Defense (Guided) | utility8, missile10, uaf_missile_bp, uaf_military_rare_bp | 3000 |
| Chorus AAM (L) | uaf_chorus_l_amm | LARGE | MISSILE | United Aurora Federation | 15 | 2000 |  | 375 | 50 | 32 | FRAGMENTATION | Point Defense (Guided) | utility8, missile12, uaf_missile_bp, uaf_m_ship_bp | 3500 |
| Meitou Chorus AAMX (L) | uaf_meitou_chorus_nt | LARGE | MISSILE | United Aurora Federation | 17 | 2200 |  | 375 | 50 | 32 | FRAGMENTATION | Point Defense (Guided) | utility8, missile12 | 10000 |
| Chorus II AAM (Built-in) | uaf_chorus_l_ii_amm | LARGE | MISSILE | United Aurora Federation | 15 | 2000 |  | 375 | 50 | 32 | FRAGMENTATION | Point Defense (Guided) | utility8, missile12 | 3500 |
| Meitou Chorus II AAMX (Built-in) | uaf_meitou_chorus_nt_ii | LARGE | MISSILE | United Aurora Federation | 17 | 2200 |  | 375 | 50 | 32 | FRAGMENTATION | Point Defense (Guided) | utility8, missile12 | 10000 |
| Minirest ASM Launcher (L) | uaf_minirest_asm_l | LARGE | MISSILE | United Aurora Federation | 20 | 3500 |  | 800 |  | 12 | HIGH_EXPLOSIVE | Multi-Stage Cruise Missile | utility13, missile10, uaf_missile_bp, uaf_military_rare_bp | 7000 |
| Minirest ASM Launcher (System) | uaf_minirest_ss | LARGE | MISSILE | United Aurora Federation | 0 | 3500 |  | 800 |  | 12 | HIGH_EXPLOSIVE | Multi-Stage Cruise Missile | utility13, missile0, no_drop, no_drop_salvage | 900 |
| Minibreve Alter | uaf_minibreve_emp | SMALL | MISSILE | United Aurora Federation | 7 | 1500 |  | 3250 |  | 2 | ENERGY | Strike Cruise Missile (WMD) | strike8, rocket4, uaf_missile_bp, uaf_standard_rare_bp | 10000 |
| Minibreve Launcher (S) | uaf_minibreve_tnt_s | SMALL | MISSILE | United Aurora Federation | 7 | 1500 |  | 3250 |  | 2 | ENERGY | Strike Cruise Missile (WMD) | strike8, rocket4, uaf_missile_bp, uaf_standard_rare_bp | 10000 |
| Minibreve Pod (M) | uaf_minibreve_tnt_m | MEDIUM | MISSILE | United Aurora Federation | 12 | 1500 |  | 3250 |  | 4 | ENERGY | Strike Cruise Missile (WMD) | strike12, rocket8, uaf_missile_bp, uaf_military_rare_bp | 25000 |
| Semibreve Launcher (L) | uaf_semibreve_base | LARGE | MISSILE | United Aurora Federation | 35 | 3500 |  | 3950 |  | 2 | ENERGY | Nuclear Torpedo (WMD) | strike8, rocket8, uaf_missile_bp, uaf_military_rare_bp | 154500 |
| Semibreve Launcher Sub (L) | uaf_semibreve_sub | LARGE | MISSILE | United Aurora Federation | 35 | 3500 |  | 3950 |  | 2 | ENERGY | Nuclear Torpedo (WMD) | no_drop, no_drop_salvage, restricted | 154500 |
| Meitou Semibreve Pod (XL) | uaf_semibreve_guided | LARGE | MISSILE | United Aurora Federation | 35 | 3500 |  | 6000 |  | 2 | ENERGY | Nuclear Cruise Missile (WMD) | strike8, rocket8, uaf_missile_bp, uaf_military_rare_bp | 154500 |
| Clarinet HE/MIRV (Built-in) | uaf_clarinet_mirv | SMALL | MISSILE | United Aurora Federation | 0 | 3500 |  | 700 |  | 10 | HIGH_EXPLOSIVE | Cluster Missile (HE) | missile8, strike8, he8, no_drop, no_drop_salvage, restricted | 0 |
| Clarinet HE/MIRV Launcher (S) | uaf_clarinet_mirv_small | SMALL | MISSILE | United Aurora Federation | 6 | 3500 |  | 700 |  | 6 | HIGH_EXPLOSIVE | Cluster Missile (HE) | missile8, strike8, he8, uaf_ship_bp | 1000 |
| Clarinet HE/MIRV Pod (M) | uaf_clarinet_mirv_medium | MEDIUM | MISSILE | United Aurora Federation | 13 | 3500 |  | 700 |  | 9 | HIGH_EXPLOSIVE | Cluster Missile (HE) | missile8, strike8, he8, uaf_ship_bp | 2500 |
| Clarinet HE/MIRV Rack (L) | uaf_clarinet_mirv_large | LARGE | MISSILE | United Aurora Federation | 22 | 3500 |  | 700 |  | 16 | HIGH_EXPLOSIVE | Cluster Missile (HE) | missile8, strike8, he8, uaf_standard_rare_bp | 8500 |
| Clarinet MIRV Sub | uaf_clarinet_mirv_sub | SMALL | MISSILE | United Aurora Federation | 5 | 3500 |  | 40 | 40 |  | HIGH_EXPLOSIVE | High Explosive Warhead | no_drop, no_drop_salvage, restricted | 0 |
| Oboe KE/MIRV Launcher (S) | uaf_oboe_mirv_small | SMALL | MISSILE | United Aurora Federation | 6 | 3500 |  | 700 |  | 5 | KINETIC | Cluster Missile (KE) | missile8, strike8, kinetic8, uaf_ship_bp | 1000 |
| Oboe KE/MIRV Pod (M) | uaf_oboe_mirv_medium | MEDIUM | MISSILE | United Aurora Federation | 13 | 3500 |  | 700 |  | 12 | KINETIC | Cluster Missile (KE) | missile8, strike8, kinetic8, uaf_ship_bp | 2500 |
| Oboe KE/MIRV Rack (L) | uaf_oboe_mirv_large | LARGE | MISSILE | United Aurora Federation | 23 | 3500 |  | 700 |  | 16 | KINETIC | Cluster Missile (KE) | missile8, strike8, kinetic8, uaf_standard_rare_bp | 8500 |
| Oboe MIRV Sub | uaf_oboe_mirv_sub | SMALL | MISSILE | United Aurora Federation | 0 | 1500 |  | 500 |  |  | KINETIC | Kinetic Warhead | no_drop, no_drop_salvage, restricted | 0 |
| Amazoch KE/MIRV Launcher (S) | uaf_amazoch_s_asrm_single | SMALL | MISSILE | United Aurora Federation | 5 | 1500 |  | 1500 |  | 5 | KINETIC | Cluster Missile (KE) | strike5, missile5, uaf_missile_bp, uaf_ship_bp | 900 |
| Amazoch KE/MIRV Pod (M) | uaf_amazoch_light_asrm_dual | MEDIUM | MISSILE | United Aurora Federation | 13 | 1500 |  | 1000 |  | 12 | KINETIC | Cluster Missile (KE) | strike5, missile5, uaf_missile_bp, uaf_standard_rare_bp | 2500 |
| Amazoch KE/MIRV Rack (L) | uaf_amazoch_l_rack | LARGE | MISSILE | United Aurora Federation | 22 | 1500 |  | 1500 |  | 16 | KINETIC | Cluster Missile (KE) | strike5, missile5, uaf_missile_bp, uaf_standard_rare_bp | 8500 |
| Amazoch MIRV | uaf_amazoch_s_asrm_single_sub | SMALL | MISSILE | United Aurora Federation | 3 | 1500 |  | 500 |  | 4 | KINETIC | Kinetic Warhead | no_drop, no_drop_salvage, restricted | 900 |
| Override System | uaf_overridesystem | SMALL | DECORATIVE | United Aurora Federation |  | 1 | 1 |  |  |  |  | System | no_drop, no_drop_salvage, restricted |  |
| Anti-Phase Mine | uaf_anti_phase_mine | SMALL | BALLISTIC | United Aurora Federation |  | 1000 |  | 350 | 100 | 35 | ENERGY | System | no_drop, no_drop_salvage, restricted |  |
| Flare | uaf_shipflare | SMALL | SYSTEM | United Aurora Federation |  | 1000 |  | 20 | 100 |  | ENERGY | System | no_drop, no_drop_salvage, restricted |  |
| Fighter Flare | uaf_fighterflare | SMALL | SYSTEM | United Aurora Federation |  | 1000 |  | 7 | 100 |  | ENERGY | System | no_drop, no_drop_salvage, restricted |  |
| #Crescendo | uaf_crescendo |  |  | United Aurora Federation |  | 1 | 1 |  |  |  |  | System | no_drop, no_drop_salvage, restricted |  |
| #Swan song | uaf_songAttack |  |  | United Aurora Federation |  | 1 | 1 |  |  |  |  | System | no_drop, no_drop_salvage, restricted |  |
| Decorative MG | uaf_decor_mg | SMALL | BALLISTIC | United Aurora Federation | 0 | 1000 |  | 5 |  | 50 | FRAGMENTATION | Point Defense (Suppression) | pd15, SR, remnant, no_drop, no_drop_salvage | 200 |
| 30mm MG Class I | uaf_fw_30mm_class_i | SMALL | BALLISTIC | United Aurora Federation | 0 | 500 |  | 20 | 15 | 350 | FRAGMENTATION | Point Defense (Suppression) | energy8, no_drop, no_drop, no_drop_salvage | 1200 |
| 30mm MG Class II | uaf_fw_30mm_class_ii | SMALL | BALLISTIC | United Aurora Federation | 0 | 500 |  | 25 | 55 | 350 | FRAGMENTATION | Point Defense (Suppression) | kinetic1, SR, no_drop, no_drop_salvage | 1500 |
| 30mm MG Class III | uaf_fw_30mm_class_iii | LARGE | BALLISTIC | United Aurora Federation | 0 | 750 |  | 20 | 25 | 850 | FRAGMENTATION | Point Defense (Suppression) | utility10, pd1, no_drop, no_drop_salvage | 6655 |
| 40mm CN Class I | uaf_fw_40mm_class_i | SMALL | BALLISTIC | United Aurora Federation | 0 | 500 |  | 25 | 5 | 350 | HIGH_EXPLOSIVE | Anti Armor Autocannon | kinetic2, SR, no_drop, no_drop_salvage | 1500 |
| 40mm CN Class II | uaf_fw_40mm_class_ii | SMALL | BALLISTIC | United Aurora Federation | 0 | 500 |  | 30 | 5 | 350 | KINETIC | Anti Armor Autocannon | kinetic2, SR, no_drop, no_drop_salvage | 1500 |
| 40mm KE Class III | uaf_fw_40mm_class_iii | SMALL | BALLISTIC | United Aurora Federation | 0 | 750 |  | 100 |  | 200 | KINETIC | Anti Shield Autocannon | kinetic3, SR, no_drop, no_drop_salvage | 2400 |
| 56mm CN Class I | uaf_fw_56mm_class_i | SMALL | BALLISTIC | United Aurora Federation | 0 | 700 |  | 75 | 10 | 50 | HIGH_EXPLOSIVE | General Purpose (Suppression) | kinetic2, SR, no_drop, no_drop_salvage | 450 |
| 56mm CN Class II | uaf_fw_56mm_class_ii | SMALL | BALLISTIC | United Aurora Federation | 0 | 700 |  | 125 | 10 | 50 | KINETIC | General Purpose (Anti-Shield) | kinetic2, SR, no_drop, no_drop_salvage | 450 |
| 57mm CN Class III | uaf_fw_57mm_class_iii | SMALL | BALLISTIC | United Aurora Federation | 0 | 750 |  | 150 | 50 | 40 | KINETIC | General Purpose (Anti-Shield) | kinetic2, SR, no_drop, no_drop_salvage | 450 |
| Penulisa 40 AS/RF | uaf_fw_penulisa_class_i | LARGE | BALLISTIC | United Aurora Federation | 0 | 700 |  | 45 |  |  | HIGH_EXPLOSIVE | Anti Armor (Suppression) | he19 | 6655 |
| 125mm AA Class I | uaf_fw_125mm_class_i | MEDIUM | BALLISTIC | United Aurora Federation | 0 | 600 |  | 200 |  |  | FRAGMENTATION | Point Defense (Area) | pd9, no_drop, no_drop_salvage | 1550 |
| 155mm CN Class I | uaf_fw_155mm_class_i | SMALL | BALLISTIC | United Aurora Federation | 0 | 750 |  | 150 |  | 20 | HIGH_EXPLOSIVE | Anti Armor | he2, SR, no_drop, no_drop_salvage | 1250 |
| 155mm CN Class II | uaf_fw_155mm_class_ii | SMALL | BALLISTIC | United Aurora Federation | 0 | 750 |  | 200 |  | 25 | HIGH_EXPLOSIVE | Anti Armor | he2, SR, no_drop, no_drop_salvage | 1250 |
| 155mm CN Class III | uaf_fw_155mm_class_iii | LARGE | BALLISTIC | United Aurora Federation | 0 | 750 |  | 100 | 50 | 80 | HIGH_EXPLOSIVE | General Purpose (Anti-Shield) | kinetic2, SR, no_drop, no_drop_salvage | 450 |
| HVAR Class I | uaf_fw_hvar_class_i | SMALL | MISSILE | United Aurora Federation | 0 | 900 |  | 200 |  | 8 | HIGH_EXPLOSIVE | Anti Ship Rocket | rocket13, strike8, no_drop, no_drop_salvage, no_dealer, no_sell | 1200 |
| HVAR Class IR | uaf_fw_hvar_class_ir | SMALL | MISSILE | United Aurora Federation | 0 | 1100 |  | 75 |  | 6 | HIGH_EXPLOSIVE | Anti Armor Rocket | rocket13, strike8, no_drop, no_drop_salvage, no_dealer, no_sell | 1500 |
| HVAR Class IAP | uaf_fw_hvar_class_iap | SMALL | MISSILE | United Aurora Federation | 0 | 1100 |  | 85 |  | 6 | KINETIC | Anti Shield Rocket | rocket13, strike8, no_drop, no_drop_salvage, no_dealer, no_sell | 1500 |
| HVAR Class II | uaf_fw_hvar_class_ii | SMALL | MISSILE | United Aurora Federation | 0 | 900 |  | 255 |  | 12 | HIGH_EXPLOSIVE | Anti Ship Rocket | rocket13, strike8, no_drop, no_drop_salvage, no_dealer, no_sell | 1500 |
| HVDU-R Rocket Pod | uaf_hvar_class_nk | SMALL | MISSILE | United Aurora Federation | 0 | 1500 |  | 450 | 100 | 40 | HIGH_EXPLOSIVE | Anti Ship Rocket | rocket13, strike8, no_drop, no_drop_salvage, no_dealer, no_sell | 1500 |
| VASM Class I | uaf_fw_vasm_class_i | SMALL | MISSILE | United Aurora Federation | 5 | 1000 |  | 100 |  | 24 | HIGH_EXPLOSIVE | Suppression Missile | utility4, missile4, no_drop, no_drop_salvage, no_dealer, no_sell | 650 |
| AMSSM Class I | uaf_fw_amssm_class_i | SMALL | MISSILE | United Aurora Federation | 0 | 1000 |  | 150 | 50 | 4 | FRAGMENTATION | PD Missile | utility8, missile0, no_drop, no_drop_salvage, no_dealer, no_sell | 1800 |
| AMSSM Class II | uaf_fw_amssm_class_ii | SMALL | MISSILE | United Aurora Federation | 0 | 1000 |  | 150 | 50 | 6 | FRAGMENTATION | PD Missile | utility8, missile0, no_drop, no_drop_salvage, no_dealer, no_sell | 2000 |
| AMSSM Class III | uaf_fw_amssm_class_iii | SMALL | MISSILE | United Aurora Federation | 0 | 1000 |  | 270 | 50 | 8 | FRAGMENTATION | PD Missile | utility8, missile0, no_drop, no_drop_salvage, no_dealer, no_sell | 2000 |
| AMSSMX Class IV | uaf_fw_amssmx_class_iv | SMALL | MISSILE | United Aurora Federation | 0 | 2000 |  | 420 | 300 | 4 | FRAGMENTATION | Interceptor (AOE / WMD ) | utility8, missile0, no_drop, no_drop_salvage, no_dealer, no_sell | 3500 |
| AMSSMX Class V | uaf_fw_amssmx_class_v | SMALL | MISSILE | United Aurora Federation | 0 | 2000 |  | 420 | 300 | 2 | FRAGMENTATION | Interceptor (AOE / WMD ) | utility8, missile0, no_drop, no_drop_salvage, no_dealer, no_sell | 3500 |
| ASMR Class I | uaf_fw_asmr_class_i | SMALL | MISSILE | United Aurora Federation | 0 | 1300 |  | 300 |  | 4 | HIGH_EXPLOSIVE | Anti Ship Missile | missile1, strike3, no_drop, no_drop_salvage, no_dealer, no_sell | 800 |
| ASMR Class I/A | uaf_fw_asmr_class_ia | SMALL | MISSILE | United Aurora Federation | 0 | 2000 |  | 350 |  | 12 | HIGH_EXPLOSIVE | Anti Ship Missile | missile1, strike3, no_drop, no_drop_salvage, no_dealer, no_sell | 800 |
| ASMR Class II | uaf_fw_asmr_class_ii | SMALL | MISSILE | United Aurora Federation | 0 | 2000 |  | 2000 |  | 12 | FRAGMENTATION | Anti Ship Missile | missile1, strike3, no_drop, no_drop_salvage, no_dealer, no_sell | 800 |
| KCMR Class I | uaf_fw_oboe_class_i | SMALL | MISSILE | United Aurora Federation | 0 | 2300 |  | 700 |  | 2 | KINETIC | Cluster Missile (KE) | missile8, strike8, kinetic8, no_drop, no_drop_salvage, no_dealer, no_sell | 5000 |
| HCMR Class I | uaf_fw_clarinet_class_i | SMALL | MISSILE | United Aurora Federation | 0 | 3500 |  | 700 |  | 4 | HIGH_EXPLOSIVE | Cluster Missile (HE) | missile8, strike8, he8, no_drop, no_drop_salvage, no_dealer, no_sell | 5000 |
| Exoscar Class I | uaf_fw_exoscar_class_i | SMALL | MISSILE | United Aurora Federation | 0 | 1550 |  | 1500 | 100 | 1 | HIGH_EXPLOSIVE | Guided Torpedo | strike8, rocket3, no_drop, no_drop_salvage, no_dealer, no_sell | 800 |
| Exoscar Class I/X | uaf_fw_exoscar_class_ix | SMALL | MISSILE | United Aurora Federation | 0 | 1550 |  | 850 | 100 | 1 | ENERGY | Guided Torpedo | strike8, rocket3, no_drop, no_drop_salvage, no_dealer, no_sell | 800 |
| Exoscar Class II | uaf_fw_exoscar_class_ii | SMALL | MISSILE | United Aurora Federation | 0 | 1550 |  | 1800 | 100 | 2 | HIGH_EXPLOSIVE | Guided Torpedo | strike8, rocket3, no_drop, no_drop_salvage, no_dealer, no_sell | 800 |
| USB Class I | uaf_fw_usb_class_i | SMALL | BALLISTIC | United Aurora Federation | 0 | 1800 |  | 200 |  | 5 | HIGH_EXPLOSIVE | Suppression | he0, no_drop, no_drop_salvage, no_dealer, no_sell | 450 |
| USB Class II | uaf_fw_usb_class_ii | SMALL | BALLISTIC | United Aurora Federation | 0 | 1800 |  | 450 |  | 4 | HIGH_EXPLOSIVE | Suppression | he0, no_drop, no_drop_salvage, no_dealer, no_sell | 600 |
| USB Class III | uaf_fw_usb_class_iii | SMALL | BALLISTIC | United Aurora Federation | 0 | 1800 |  | 1150 |  | 2 | HIGH_EXPLOSIVE | Suppression | he0, no_drop, no_drop_salvage, no_dealer, no_sell | 750 |
| USB Class IV(N) | uaf_fw_usb_class_iv_n | SMALL | BALLISTIC | United Aurora Federation | 0 | 1800 |  | 1500 |  | 1 | HIGH_EXPLOSIVE | Tactical Nuclear Bomb (WMD) | he0, no_drop, no_drop_salvage, no_dealer, no_sell | 750 |
| GSB Class III | uaf_fw_gsb_class_iii | SMALL | BALLISTIC | United Aurora Federation | 0 | 2200 |  | 800 |  | 2 | KINETIC | Suppression (Shield) | kinetic0, no_drop, no_drop_salvage, no_dealer, no_sell | 750 |
| GSB Class II | uaf_fw_gsb_class_ii | SMALL | BALLISTIC | United Aurora Federation | 0 | 2200 |  | 550 |  | 2 | KINETIC | Suppression (Shield) | kinetic0, no_drop, no_drop_salvage, no_dealer, no_sell | 750 |
| GSB Class I | uaf_fw_gsb_class_i | SMALL | BALLISTIC | United Aurora Federation | 0 | 2200 |  | 300 |  | 2 | KINETIC | Suppression (Shield) | kinetic0, no_drop, no_drop_salvage, no_dealer, no_sell | 750 |
| AWP Class I | uaf_fw_awp_class_i | SMALL | BALLISTIC | United Aurora Federation | 8 | 500 |  | 6000 |  | 1 | HIGH_EXPLOSIVE | Anti-Station (WMD) | missile1, he1, no_drop, no_drop_salvage, no_dealer, no_sell | 1250 |
| AWP Class I | uaf_fw_awp_class_i | SMALL | BALLISTIC | United Aurora Federation | 8 | 500 |  | 6000 |  | 1 | HIGH_EXPLOSIVE | Anti-Station (WMD) | missile1, he1, no_drop, no_drop_salvage, no_dealer, no_sell | 1250 |
| AWP Class I | uaf_fw_awp_class_i_revamped | SMALL | BALLISTIC | United Aurora Federation | 8 | 500 |  | 6000 |  | 2 | HIGH_EXPLOSIVE | Anti-Station (WMD) | missile1, he1, no_drop, no_drop_salvage, no_dealer, no_sell | 1250 |
| Minibreve Class I | uaf_fw_minibreve | MEDIUM | MISSILE | United Aurora Federation | 25 | 1500 |  | 2850 | 250 | 1 | ENERGY | Tactical Nuclear Missile (WMD) | strike8, rocket3, no_drop, no_drop_salvage, no_dealer, no_sell | 25000 |
| ECN Class I | uaf_fw_edge_type_i | SMALL | ENERGY | United Aurora Federation | 0 | 500 |  | 25 | 15 |  | ENERGY | Disruptive Cannon | energy6, no_drop, no_drop_salvage, no_dealer, no_sell | 850 |
| ECN Class I (Overload) | uaf_fw_edge_type_i_overload | SMALL | ENERGY | United Aurora Federation | 0 | 500 |  | 45 | 100 |  | ENERGY | Disruptive Cannon | no_drop, no_drop_salvage, no_dealer, no_sell | 850 |
| ECN Class III | uaf_fw_edge_type_iii | SMALL | ENERGY | United Aurora Federation | 0 | 750 |  | 55 | 15 |  | ENERGY | Disruptive Cannon | energy6, no_drop, no_drop_salvage, no_dealer, no_sell | 850 |
| ECN Class III (Overload) | uaf_fw_edge_type_iii_overload | SMALL | ENERGY | United Aurora Federation | 0 | 500 |  | 85 | 100 |  | ENERGY | Disruptive Cannon | no_drop, no_drop_salvage, no_dealer, no_sell | 850 |
| EMG Class I | uaf_fw_merupaka_epd | SMALL | ENERGY | United Aurora Federation | 0 | 500 |  | 20 |  |  | ENERGY | Point Defense Autocannon | pd7, energy7, SR, no_drop, no_drop_salvage, no_dealer, no_sell | 500 |
| EMG Class II | uaf_fw_merupaka_epd_ii | SMALL | ENERGY | United Aurora Federation | 0 | 600 |  | 30 |  |  | ENERGY | Point Defense Autocannon | pd7, energy7, SR, no_drop, no_drop_salvage, no_dealer, no_sell | 500 |
| Eyeseau Radar | uaf_eyeseau_radar | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Eyeseau Radar Glow | uaf_eyeseau_radar_glow | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Eyeseau Flaps | uaf_eyeseau_flaps_l | SMALL | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Eyeseau Flaps | uaf_eyeseau_flaps_r | SMALL | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Osela Radar | uaf_pulse_generator | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Catapult | uaf_catapult |  | HIGH_EXPLOSIVE | United Aurora Federation | 1 | 2500 |  | 750 |  | 3 | HIGH_EXPLOSIVE | Finisher | no_drop, no_drop_salvage, restricted | 100 |
| Sirene Blinkers Red | uaf_blinker_sirene_1 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Sirene Blinkers Blue | uaf_blinker_sirene_2 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Right Forward Blinkers #1 | uaf_blinker_right_forward_1 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Right Forward Blinkers #2 | uaf_blinker_right_forward_2 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Right Forward Blinkers #3 | uaf_blinker_right_forward_3 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Right Forward Blinkers #4 | uaf_blinker_right_forward_4 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Right Forward Blinkers #5 | uaf_blinker_right_forward_5 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Left Forward Blinkers #1 | uaf_blinker_left_forward_1 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Left Forward Blinkers #2 | uaf_blinker_left_forward_2 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Left Forward Blinkers #3 | uaf_blinker_left_forward_3 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Left Forward Blinkers #4 | uaf_blinker_left_forward_4 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Left Forward Blinkers #5 | uaf_blinker_left_forward_5 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Foremost Blinkers #1 | uaf_blinker_foremost_1 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Foremost Blinkers #2 | uaf_blinker_foremost_2 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Foremost Blinkers #3 | uaf_blinker_foremost_3 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Bottom Blinkers #1 | uaf_blinker_bottom_1 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Bottom Blinkers #2 | uaf_blinker_bottom_2 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Vertical Pink Blinkers #1 | uaf_blinker_vertical_pink_1 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Vertical Pink Blinkers #2 | uaf_blinker_vertical_pink_2 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Vertical Blinkers #0 | uaf_blinker_forward_vertical_1 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Vertical Blinkers #1 | uaf_blinker_forward_vertical_2 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Vertical Blinkers #2 | uaf_blinker_forward_vertical_3 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Vertical Blinkers #3 | uaf_blinker_forward_vertical_4 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Vertical Blinkers #4 | uaf_blinker_forward_vertical_5 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Rillaru L Blinkers #0 | uaf_rillaru_blinker_forward_left_0 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Rillaru L Blinkers #1 | uaf_rillaru_blinker_forward_left_1 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Rillaru L Blinkers #2 | uaf_rillaru_blinker_forward_left_2 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Rillaru L Blinkers #3 | uaf_rillaru_blinker_forward_left_3 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Rillaru L Blinkers #4 | uaf_rillaru_blinker_forward_left_4 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Rillaru R Blinkers #0 | uaf_rillaru_blinker_forward_right_0 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Rillaru R Blinkers #1 | uaf_rillaru_blinker_forward_right_1 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Rillaru R Blinkers #2 | uaf_rillaru_blinker_forward_right_2 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Rillaru R Blinkers #3 | uaf_rillaru_blinker_forward_right_3 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Rillaru R Blinkers #4 | uaf_rillaru_blinker_forward_right_4 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Capital Foremost Blinkers #1 | uaf_capital_blinker_foremost_1 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Capital Foremost Blinkers #2 | uaf_capital_blinker_foremost_2 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Capital Foremost Blinkers #3 | uaf_capital_blinker_foremost_3 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Capital Bottom Blinkers #1 | uaf_capital_blinker_bottom_1 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Capital Bottom Blinkers #2 | uaf_capital_blinker_bottom_2 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Reisen Engine Reactor | uaf_reisen_reactor | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Rillaru Engine Reactor | uaf_rillaru_reactor | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Zepporia Engine Reactor | uaf_zepporia_reactor | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Zepporia Hangar Lights 1 | uaf_zepporia_lights1 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Zepporia Hangar Lights 2 | uaf_zepporia_lights2 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Zepporia Hangar Lights 3 | uaf_zepporia_lights3 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Neuxoria Engine Reactor | uaf_neuxoria_reactor |  |  | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Neuxoria Hangar Lights 1 | uaf_neuxoria_lights1 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Neuxoria Hangar Lights 2 | uaf_neuxoria_lights2 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Neuxoria Hangar Lights 3 | uaf_neuxoria_lights3 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Neuxoria Blank Deco | uaf_neuxoria_blank_deco | SMALL | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Neuxoria Blank Deco01 | uaf_neuxoria_blank_deco01 | SMALL | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Seniraja Engine Reactor | uaf_seniraja_reactor | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Solvernia Engine Reactor | uaf_solvernia_reactor | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Solvernia Engine Reactor | uaf_solvernia_reactor2 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Solvernia Left Engine Reactor | uaf_solvernia_left_engine_reactor | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Solvernia Right Engine Reactor | uaf_solvernia_right_engine_reactor | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| Flare Command Red | uaf_flare_command | SMALL | BALLISTIC | United Aurora Federation | 2 | 500 |  | 10 |  | 250 | ENERGY | Flare Launcher | no_drop, no_drop_salvage, restricted | 300 |
| Flare Command Green | uaf_flare_command_green | SMALL | BALLISTIC | United Aurora Federation | 2 | 500 |  | 10 |  | 250 | ENERGY | Flare Launcher | no_drop, no_drop_salvage, restricted | 300 |
| Flare Command Blue | uaf_flare_command_blue | SMALL | BALLISTIC | United Aurora Federation | 2 | 500 |  | 10 |  | 250 | ENERGY | Flare Launcher | no_drop, no_drop_salvage, restricted | 300 |
| Laser Lead | uaf_laser_lead | SMALL | DECORATIVE | United Aurora Federation |  | 1500 |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Radar Dish | uaf_radar_dish | SMALL | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Reisen Radar Dish | uaf_reisen_radar_dish | SMALL | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Radar Dish | uaf_zepporia_radar_dish | SMALL | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Radar Dome | uaf_zepporia_radar_dome | SMALL | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Radar Dome | uaf_neuxoria_radar_dome | SMALL | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Radar Dome #2 | uaf_neuxoria_radar_dome_2 | SMALL | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Radar Small | uaf_neuxoria_radar_small_1 | SMALL | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Radar Small #2 | uaf_neuxoria_radar_small_2 | SMALL | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Neuxoria Mast | uaf_neuxoria_mast | SMALL | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Roria Radar | uaf_roria_radar | SMALL | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Roria Antennae Left | uaf_roria_antenna_left | SMALL | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Roria Antennae Right | uaf_roria_antenna_right | SMALL | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Roria Reactor | uaf_roria_reactor | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Roria Top Cover | uaf_roria_esvernia_top_cover | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Roria Top Back Cover | uaf_roria_top_back_cover | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Roria Top Sec Cover | uaf_roria_sec_back_cover | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Roria Sec Cover | uaf_roria_sec_cover | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Roria Left Cover | uaf_roria_left_cover | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Roria Right Cover | uaf_roria_right_cover | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Roria Main Cover | uaf_roria_main_cover | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Roria Halo Alpha Glow | uaf_roria_halo_alpha_glow | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Roria Halo Beta Glow | uaf_roria_halo_beta_glow | SMALL | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Inazuma Front Cover | uaf_inazuma_front_cover | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Inazuma Back Cover | uaf_inazuma_back_cover | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Inazuma(M) Front Cover | uaf_m_inazuma_front_cover | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Inazuma(M) Back Cover | uaf_m_inazuma_back_cover | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Akatsuzuma Cover | uaf_akatsuzuma_cover | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Akatsuzuma(SP) Cover | uaf_ai_akatsuzuma_cover | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Seniraja Top Back Cover | uaf_seniraja_top_cover | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Seniraja Front Cover | uaf_seniraja_front_cover | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Seniraja Secondary Top Cover | uaf_seniraja_sec_top_cover | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Seniraja Secondary Bottom Cover | uaf_seniraja_sec_bottom_cover | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Seniraja(M) Top Back Cover | uaf_m_seniraja_top_cover | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Seniraja(M) Front Cover | uaf_m_seniraja_front_cover | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Seniraja(M) Secondary Top Cover | uaf_m_seniraja_sec_top_cover | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Seniraja(M) Secondary Bottom Cover | uaf_m_seniraja_sec_bottom_cover | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Solvernia Supercap Reactor Boost | uaf_solvii_supercap_reactor_boost | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Hangar Lights 1 | uaf_solvii_supercap_hangar_lights_1 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Hangar Lights 2 | uaf_solvii_supercap_hangar_lights_2 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Hangar Lights 3 | uaf_solvii_supercap_hangar_lights_3 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Supercap Reactor | uaf_solvii_supercap_reactor | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Novaeria Blue Hangar Lights Middle Section 1 | uaf_novaeria_supercap_hangar_mid_section_lights_1 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Novaeria Rear Hangar Lights 1 | uaf_novaeria_supercap_rear_hangar_light_1 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Novaeria Blue Hangar Lights Middle Section 2 | uaf_novaeria_supercap_hangar_light_2 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Novaeria Left Red Hangar Light 2 | uaf_novaeria_supercap_left_red_hangar_light_2 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Novaeria Right Red Hangar Light 2 | uaf_novaeria_supercap_right_red_hangar_light_2 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Novaeria Left Blue Hangar Light 2 | uaf_novaeria_supercap_left_blue_hangar_light_2 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Novaeria Right Blue Hangar Light 2 | uaf_novaeria_supercap_right_blue_hangar_light_2 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Novaeria Red Hangar Lights Middle Section 3 | uaf_novaeria_supercap_hangar_light_3 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Novaeria Mast | uaf_novaeria_supercap_mast | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Novaeria Mast Radar | uaf_novaeria_supercap_mast_radar | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Novaeria EWAC Radar | uaf_novaeria_supercap_ewac_radar | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Novaeria Radar Dome One | uaf_novaeria_supercap_radar_dome | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Novaeria Radar Dome Two | uaf_novaeria_supercap_radar_dome_two | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Novaeria Radar Dome Three | uaf_novaeria_supercap_radar_dome_three | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Novaeria Weapon Cover Left | uaf_novaeria_supercap_roof_cover_left | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Novaeria Weapon Cover Right | uaf_novaeria_supercap_roof_cover_right | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Novaeria Engine Reactor | uaf_novaeria_supercap_engine_reactor | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Constelyria Hangar Lights 1 | uaf_sbr_constelyria_hangar_light_1 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Constelyria Hangar Lights 2 | uaf_sbr_constelyria_hangar_light_2 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Constelyria Hangar Lights 3 | uaf_sbr_constelyria_hangar_light_3 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| #Frequency Shield | uaf_frequency_barrier |  |  | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted | 0 |
| A.N.G.E.L System | uaf_angel_system | SMALL | SYSTEM | United Aurora Federation |  | 1500 |  | 500 |  |  | HIGH_EXPLOSIVE | Suppression | no_drop, no_drop_salvage, restricted | 0 |
| Selemene MSM Launcher (Special) | uaf_selemene_sys_ularaya | SMALL | MISSILE | United Aurora Federation | 8 | 2000 |  | 250 | 600 |  | ENERGY | Disruptive Missile | no_drop, no_drop_salvage, restricted | 10000 |
| Minibreve Launcher (Special) | uaf_minibreve_sys_ularaya | SMALL | MISSILE | United Aurora Federation | 8 | 2000 |  | 3000 |  |  | ENERGY | Strike Cruise Missile (WMD) | no_drop, no_drop_salvage, restricted | 10000 |
| Procastria Glow Effect | uaf_procastria_glow | LARGE | DECORATIVE |  |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Sentry Cannon Muzzle Left | uaf_sentry_rail_cannon_muzzle_left | SMALL | DECORATIVE |  |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Sentry Cannon Muzzle Right | uaf_sentry_rail_cannon_muzzle_right | SMALL | DECORATIVE |  |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Sentry Cannon Light 01 | uaf_sentry_rail_cannon_light_one | SMALL | DECORATIVE |  |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Sentry Cannon Light 02 | uaf_sentry_rail_cannon_light_two | SMALL | DECORATIVE |  |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Sentry Cannon Light 03 | uaf_sentry_rail_cannon_light_three | SMALL | DECORATIVE |  |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Sentry Cannon Light 04 | uaf_sentry_rail_cannon_light_four | SMALL | DECORATIVE |  |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Sentry Cannon Light 05 | uaf_sentry_rail_cannon_light_five | SMALL | DECORATIVE |  |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Sentry Cannon Light 06 | uaf_sentry_rail_cannon_light_six | SMALL | DECORATIVE |  |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Sentry Cannon Light 07 | uaf_sentry_rail_cannon_light_seven | SMALL | DECORATIVE |  |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Sentry Cannon Light 08 | uaf_sentry_rail_cannon_light_eight | SMALL | DECORATIVE |  |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Sentry Engine Reactor | uaf_sentry_engine_reactor | LARGE | DECORATIVE |  |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Sentry CY Ejection Light | uaf_sentry_cy_ejection_light | SMALL | DECORATIVE |  |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Sentry M Ejection Light | uaf_sentry_m_ejection_light | SMALL | DECORATIVE |  |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Mooparia Bridge | uaf_mooparia_bridge | SMALL | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Mooparia Lights 1 | uaf_mooparia_lights_1 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Mooparia Cut Lights 2 | uaf_mooparia_cut_lights_2 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Mooparia Lights 2 | uaf_mooparia_lights_2 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Mooparia Lights 3 | uaf_mooparia_lights_3 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Mooparia Engine Reactor | uaf_mooparia_engine_reactor | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Mooparia Module Lights 3 | uaf_mooparia_module_lights_3 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Mooparia Vertical Blinkers #0 | uaf_mooparia_blinker_forward_vertical_1 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Mooparia Vertical Blinkers #1 | uaf_mooparia_blinker_forward_vertical_2 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Mooparia Vertical Blinkers #2 | uaf_mooparia_blinker_forward_vertical_3 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Black Sorceress Spell Circle 1 | uaf_black_sorceress_spell_circle_1 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Black Sorceress Spell Circle 2 | uaf_black_sorceress_spell_circle_2 | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Black Sorceress Glow Effect | uaf_black_sorceress_glow | LARGE | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Isenoria Large Landing Circle Light | uaf_isenoria_landing_pad_light_circle_large | SMALL | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Isenoria Small Landing Circle Light | uaf_isenoria_landing_pad_light_circle_small | SMALL | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Isenoria Landing Arrow 1 | uaf_isenoria_landing_arrow_1 | SMALL | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Isenoria Landing Arrow 2 | uaf_isenoria_landing_arrow_2 | SMALL | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Isenoria Landing Arrow 3 | uaf_isenoria_landing_arrow_3 | SMALL | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Rafflesya Dock | uaf_rafflesya_anchor | SMALL | DECORATIVE | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Drone Bay | uaf_drone_bays | SMALL | SYSTEM | United Aurora Federation |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Lynx Blank Deco01 | uaf_lynx_blank_deco01 | SMALL | DECORATIVE |  |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Lynx Blank Deco02 | uaf_lynx_blank_deco02 | SMALL | DECORATIVE |  |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Lynx Blank Deco03 | uaf_lynx_blank_deco03 | SMALL | DECORATIVE |  |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |
| Lynx Blank Deco04 | uaf_lynx_blank_deco04 | SMALL | DECORATIVE |  |  |  |  |  |  |  |  |  | no_drop, no_drop_salvage, restricted |  |

## Weapon descriptions

### Ivory 254 Support — `uaf_ivory`

> General purpose naval gun, loaded with high explosive rounds. Perfect for dealing with armored targets.

_Foreword:_ Assault

### Ivory 254 Rapid — `uaf_ivory_triple`

> General purpose naval gun, loaded with high explosive rounds. Perfect for dealing with armored targets with its higher rate of fire.

_Foreword:_ Assault

### Medlav 254 Support — `uaf_medlav_dual`

> General purpose naval gun, it fires disruptive kinetic rounds designed to suppress enemy shields and weapons, but it doesn't do well against well armored targets.

_Foreword:_ Assault

### Medlav 254 Rapid — `uaf_medlav_quad`

> Reliable naval gun, enhanced with additional barrels for greater firepower at the cost of more flux generation.

_Foreword:_ Assault

### Claris 50 Cannon — `uaf_claris_cn`

> The standard general purpose autocannon, its high caliber kinetic rounds will suppress shields and knock out weapon systems.

_Foreword:_ Strike

### Cantata 50 Cannon — `uaf_cantata_cn`

> The standard general purpose autocannon, its high caliber high explosive rounds will make a short work out of anything that's not bigger than a frigate.

_Foreword:_ Strike

### Reina I/PD 20 MG — `uaf_pd_reina`

> The standard general purpose autocannon, its rapid fire rate and excellent tracking capabilities make it a suitable defensive weapon.

_Foreword:_ Point Defense

### Reina II/PD 30 HMG — `uaf_pd_reina_ii`

> Dual purpose twin-linked heavy autocannon, unlike the lighter variant. The Reina II is capable of tearing through shield with its kinetic rounds.

_Foreword:_ Point Defense

### Yokata 155 Howitzer — `uaf_yokata_155_cn`

> The Yokata howitzer originated from land-based howitzer designs before being adapted into ground defense role. Its effectiveness in that role and emergency wartime measures resulted in its improvisation as naval gun later on.

_Foreword:_ Anti-Armor

### Decorative 12.7 MG — `uaf_deco_mg`

> The 'Decorative' is a low cost, low caliber auxillary weapon system mainly used for point defense. It is often underestimated by friendly and foe alike but some may find it strategically viable when used correctly.

### Racun APS Pod  — `uaf_racun_pod`

> Point defense weapon armed with multiple micro-missiles designed as a last line of defense against enemy fighters and missiles. It was accepted into service after the navy noticed how effective it was at protecting the ground forces' armored vehicles against incoming missile attacks.As effective as it is, it requires a brief moment to recalibrate itself after every shot, and as such it should not be used as a main point defense weapon.

_Foreword:_ Final Point Defense

### Flare Launcher Pod — `uaf_flair_pod`

> Pod loaded with flares and chaffs designed to distract enemy fighters and missiles, giving the captain of the ship more time to react to incoming threats.

_Foreword:_ Final Point Defense

### Catun II E-Railgun Dual — `uaf_catun_ii_erg`

> Catun railgun series are an energy-conversion of the pre-existing Tona railguns. Compared to Tona it lacks the trademark penetration capability since the shell was changed to be fitted with a lighter, energy-infused warhead. Smaller, more advanced munitions allow it to fire slightly faster than the predecessor and to destroy targets quicker, as long as the shell makes it through enemy armor.

_Foreword:_ Strike

### Catun III E-Railgun Dual — `uaf_catun_iii_erg`

> Catun railgun series are an energy-conversion of the pre-existing Tona railguns. Compared to Tona it lacks the trademark penetration capability since the shell was changed to be fitted with a lighter, energy-infused warhead. Smaller, more advanced munitions allow it to fire slightly faster than the predecessor and to destroy targets quicker, as long as the shell makes it through enemy armor.

_Foreword:_ Strike

### Edge Type 1 SPC — `uaf_edge_type_i`

> The Edge series are the first of its kind to ever enter mass production under request of the Automata Division. Each gun from Edge series is equipped with an experimental mechanism that allows them to convert the heat generated by the ship's reactor into flux-infused rounds, dealing a higher amount of disruptive damage while also helping with the flux ventilation, granted it's being used under the right circumstances. This smallest variant fires in bursts.

_Foreword:_ Disruptive Assault

### Edge Type 2 MPC — `uaf_edge_type_ii`

> The Edge series are the first of its kind to ever enter mass production under request of the Automata Division. Each gun from Edge series is equipped with an experimental mechanism that allows them to convert the heat generated by the ship's reactor into flux-infused rounds, dealing a higher amount of disruptive damage while also helping with the flux ventilation, granted it's being used under the right circumstances. This medium variant fires continuously.

_Foreword:_ Disruptive Assault

### Edge Type 3 LPC — `uaf_edge_type_iii`

> The Edge series are the first of its kind to ever enter mass production under request of the Automata Division. Each gun from Edge series is equipped with an experimental mechanism that allows them to convert the heat generated by the ship's reactor into flux-infused rounds, dealing a higher amount of disruptive damage while also helping with the flux ventilation, granted it's being used under the right circumstances. This large variant fires in bursts.

_Foreword:_ Disruptive Assault

### Edge Type 4 XPC — `uaf_edge_type_iv`

> The Edge series are the first of its kind to ever enter mass production under request of the Automata Division. Each gun from Edge series is equipped with an experimental mechanism that allows them to convert the heat generated by the ship's reactor into flux-infused shells, dealing a higher amount of disruptive damage while also helping with the flux ventilation, granted it's being used under the right circumstances. This unique super capital variant fires in bursts of two rounds

_Foreword:_ Disruptive Assault

### Axia Type 1 PSC — `uaf_axia_type_i`

> The Axia series are the mass produced variants of a much bigger and experimental positron shock cannon project, the Garuda. This is the smallest of the three, typically installed on escort ships.

_Foreword:_ Experimental

### Axia Type 2 PSC — `uaf_axia_type_ii`

> The Axia series are the mass produced variants of a much bigger and experimental positron shock cannon project, the Garuda. The medium version is ideal for cruisers and secondary for capital ships.

_Foreword:_ Experimental

### Axia Type 3 PSC — `uaf_axia_type_iii`

> The Axia series are the mass produced variants of a much bigger and experimental positron shock cannon project, the Garuda. The largest version for capital ships or ones with the largest mount.

_Foreword:_ Experimental

### Garuda 808 XLC — `uaf_garuda_808_xlc`

> The Garuda 808 'Experimental Large Cannon' was the first of its kind. A mammoth undertaking that involved deep research and development into the mysteries of Persean advanced weaponry. It was developed alongside the Novaeria project and was meant to be installed on the flagship as her main armament. The raw volatile energy it produced continuously when charging proved to be too dangerous to store, forcing it to vent by channeling them into the barrel, thus creating high intensity ray of beam. Once fully charged, it will unleash powerful antielectron projectiles.

_Foreword:_ Experimental

### Garuda 808 XLC (built-in) — `uaf_garuda_808_xlc_bi`

> The Garuda 808 'Experimental Large Cannon' was the first of its kind. A mammoth undertaking that involved deep research and development into the mysteries of Persean advanced weaponry. It was developed alongside the Novaeria project and was meant to be installed on the flagship as her main armament. The raw volatile energy it produced continuously when charging proved to be too dangerous to store, forcing it to vent by channeling them into the barrel, thus creating high intensity ray of beam. Once fully charged, it will unleash powerful antielectron projectiles.

_Foreword:_ Experimental

### Merupaka I/20 EPD — `uaf_merupaka_epd`

> Merupaka I is a heavy dual purpose autocannon intended to be used by the Automata forces. It fires energy infused rounds in rapid burst which makes it a jack-of-all-trades in general, but also master of none as it doesn't specialize in anything in specific.

_Foreword:_ Point Defense

### Merupaka II/50 EPD — `uaf_merupaka_ii_epd`

> Merupaka II is a heavy dual purpose autocannon intended to be used by the Automata forces. It fires energy infused rounds in rapid burst which makes it a jack-of-all-trades in general, but also master of none as it doesn't specialize in anything in specific.

_Foreword:_ Point Defense

### Kanshee I/609 SXC — `uaf_kanshee_sxc`

> Kanshee is an alternative choice for the Automata forces. It sacrificed rate of fire in return for a linked salvo of devasting highly concentrated energy infused high explosive shells capable of tearing through armor or shield alike.

_Foreword:_ Strike

### Kanshee II/609 SXC — `uaf_kanshee_ii_sxc`

> Kanshee is an alternative choice for the Automata forces. It sacrificed rate of fire in return for a linked salvo of devasting highly concentrated energy infused high explosive shells capable of tearing through armor or shield alike. An additional barrel was installed in this version for extra firepower.

_Foreword:_ Strike

### Cyrexa II 452 SXC — `uaf_cyrexa_ii_sxc`

> Next generation upgrade to the existing Cyrexa weapon system, its improved fire control and recoil dampener systems allow it to fire slightly faster than its predecessor while also enjoying the brand new energy-infused shells at the cost of higher flux generation.

_Foreword:_ Strike

### Cyrexa II/D 608 SXC — `uaf_cyrexa_ii_d_sxc`

> An alternative to the Cyrexa II weapon system, this one boasts higher caliber and generates greater amount of flux for a bigger punch and higher projectile speed. Its improved fire control and recoil dampener systems allow it to fire slightly faster than its predecessor while also enjoying the brand new energy-infused shells.

_Foreword:_ Strike

### Weiss I Micro Flak — `uaf_weiss_flk`

> The standard twin-linked flak autocannon, performs well against missiles and fighters but struggles against anything bigger than a corvette.

_Foreword:_ Point Defense

### Weiss II Burst Flak — `uaf_weiss_ii_flk`

> The enlarged version of standard Weiss autocannon. It boasts slightly better performance against missiles and fighters. Its extended barrels also slightly increase its range.

_Foreword:_ Point Defense

### Weiss III Cluster Flak — `uaf_weiss_iii_flk`

> Weiss III is the largest of the reliable and thoroughly tested anti-air defense cannon series. It is equipped with experimental beehive shells that disperse incendiary shrapnel in a cone.

_Foreword:_ Point Defense

### Phenex 818 R-Railgun — `uaf_phenex_lrg`

> An experimental weapon specifically designed for Solvernia. This triple barreled, high caliber railgun fires disruptive, high-penetration, rocket-boosted shells which make it highly effective against everything but the smallest, nimblest targets.

_Foreword:_ Experimental

### Lion's Roar Launcher (L) — `uaf_lion_roar`

> A torpedo launcher capable of firing the experimental Lion's Roar nuclear torpedo. Its unique delayed fuse armored warhead design makes it a remarkably sturdy and fast torpedo capable of bouncing into the target's formation before exploding within in two separate phases, implosion and explosion.

_Foreword:_ WMD

### Cyrexa 452 Rapid — `uaf_cyrexa`

> Reliable Cyrexa modified with an additional barrel, for even faster rate of fire and even greater shield bursting potential.

_Foreword:_ Strike

### Cyrexa 452 Support — `uaf_cyrexa_triple`

> The standard capital cannon. It masterfully mixes a decent rate of fire with some of the largest disruptive kinetic shells available to the UAF.

_Foreword:_ Strike

### Herexa 609 Rapid — `uaf_herexa_triple`

> The standard capital cannon. It fires high explosive rounds that are guaranteed to swiftly dispose of the enemy armor at higher rate of fire.

_Foreword:_ Strike

### Herexa 609 Support — `uaf_herexa`

> The standard capital cannon. It fires high explosive rounds that are guaranteed to swiftly dispose of the enemy armor.

_Foreword:_ Strike

### Herexa 609 Autoloader — `uaf_herexa_autoloader`

> The standard capital cannon installed on the Nonayen class Battlecruiser. It fires high explosive rounds that are guaranteed to swiftly dispose of the enemy. Its built-in nature allows greater rate of fire and lowered flux generation thanks to its unique revolver reloading system.

_Foreword:_ Strike

### Shimata I/155 Auxillary — `uaf_shimata_155_cn`

> Built using commonly available artillery components from the Yokata howitzer, the Shimata was originally designed to be used as a static ground defense weapon. The Auroran Navy quickly saw its potential as a naval weapon due to how effective and readily available it was.

_Foreword:_ Assault

### Shimata II/300 Auxillary — `uaf_shimata_300_cn`

> The successful deployment of the smaller 155mm variant allowed the introduction of the next upgrade, the 300mm version. The caliber of choice may seem odd to some, but it is a necessary compromise in order to keep the weapon relatively cheap to produce and use. It would commonly be installed as part of ground defense system, overwatching the skies for any potential invasion or on reserve ships.

_Foreword:_ Assault

### Hikone I/125 Auxillary — `uaf_hikone_quad`

> Standard medium caliber autocannon created with affordability and versatility in mind. It is a weaker and smaller version of the pre-existing Medlev series, designed to provide supporting fire. It's relatively low caliber for midsized autocannons makes it ideal for punching through frigates and destroyers, but struggles reaching vital subsystems on any larger ships.

_Foreword:_ Suppression

### Hikone II/203 Auxillary — `uaf_hikone_ii_quad`

> Standard medium caliber autocannon created with affordability and versatility in mind. It is a weaker and smaller version of the pre-existing Medlev series, designed to provide supporting fire. While it does fire a larger caliber round, it still isn't enough to effectively harm larger ships. It is, however, significantly more deadly against smaller escort ships like destroyers and frigates.

_Foreword:_ Suppression

### Enyria 30 CIWS — `uaf_enyria_pdx`

> The next step in the Triyia series of point defense, the Enyria boasts the brand-new energy tech developed by the Automata Expeditionary Division. The Enyria fires in short bursts in order to protect the weapon 
> both from overheating and potentially frying itself from its own EMP generator.

_Foreword:_ Experimental Point Defense

### Triyia 30 CIWS — `uaf_triyia_pdx`

> An experimental Close-In Weapon System armed with quadruple rotary autocannons, capable of intercepting incoming missiles and strikecraft with devastating barrage of high explosive fragmentation rounds.

_Foreword:_ Experimental Point Defense

### Penulisa 50 AS/R — `uaf_penulisa_acx`

> Dual rotary autocannons armed with high caliber, high explosive incendiary rounds, designed specifically to break down the enemy armor and melt them down with hail of lead.

_Foreword:_ Experimental Strike

### Precisia 304 (built-in) — `uaf_precisia_dual`

> Precisia was the Federation's introduction into energy weaponry. It fires in two bursts, and uses its advanced targeting systems to strike the weak spots of the enemy ships with unparalleled accuracy.

_Foreword:_ Disruptive Strike

### Ivory 254/SG (built-in) — `uaf_ivory_shotgun`

> A collaboration with an undisclosed partner, this variant of the Ivory weapon platform disperses bursts of cluster munitions, saturating the targeted area in ballistic shells, leaving no room to maneuver in areas directly at its fore. Meant to target pirate frigates and destroyers, its host ship, the Procrastria, is excellent as an escort vessel for patrols and convoys.

_Foreword:_ Assault

### Rotan 452 (built-in) — `uaf_rotan_452_cn`

> The standard capital cannon that can be found on artillery light cruisers, it doesn't strike hard or deep like its counterparts but can still be viable once the enemy's hull is vulnerable to claw into.

_Foreword:_ Finisher

### Cyrexa Improved Experimental — `uaf_cyrexa_single_experimental`

> A single-barreled Cyrexa, modified to be as light as possible while preserving its mighty firepower. This gun is rumored to be mounted on some sort of experimental fighter…

_Foreword:_ Experimental

### Tona I/S 125 Railgun — `uaf_tona_i`

> This small, standard railgun may not pack the biggest punch in the entirety of Auroran arsenal, but with enough of these no shield will stay standing.

_Foreword:_ Suppression

### Tona II/M 254 Railgun — `uaf_tona_ii`

> Medium sized design of widely used railgun, a suitable weapon to suppress the enemy with constant barrage of kinetic rounds while staying at safe range.

_Foreword:_ Suppression

### Tona III/L 452 Railgun — `uaf_tona_iii`

> The biggest of the Tona railgun series, this huge weapon will devastate enemy shields and temporarily disable their weapons. However, such firepower comes at the cost of a high amount of flux generated per shot, and slow fire rate.

_Foreword:_ Suppression

### Tona IV/XL 608 (built-in) — `uaf_tona_iv`

> The final evolution of the Tona railgun series before it turned into the eventual Phenex system, this huge weapon will devastate enemy shields and temporarily disable their weapons. However, such firepower comes at the cost of a high amount of flux generated per shot, and slow fire rate.

_Foreword:_ Suppression

### Tona IV/XL 608 — `uaf_sentry_gun`

> The final evolution of the Tona railgun series before it turned into the eventual Phenex system, this huge weapon will devastate enemy shields and temporarily disable their weapons. However, such firepower comes at the cost of a high amount of flux generated per shot, and slow fire rate.

_Foreword:_ Suppression

### Downstream/XL 808 Cannon — `uaf_downstream_xlc`

> A powerful air burst cannon capable of dealing with both small srikecraft and large capital ships, the Downstream excels at tearing through armor, hull and weapons alike. The closer ranges is a small price to pay to be able to control large swathes of open space.

_Foreword:_ Strike

### Sakura ASM/MLRS (S) — `uaf_missile_barrage_builtin`

> A special iteration of Sakura missile series that features a modular payload system, allowing it to alter its on-hit damage type via hullmod configuration to exploit specific enemy vulnerabilities.

_Foreword:_ Saturation Missile

### Sakura II/P — `uaf_missile_sakura_songbird_module_builtin`

> A special iteration of Sakura missile series that features a modular payload system, allowing it to alter its on-hit damage type via hullmod configuration to exploit specific enemy vulnerabilities.

_Foreword:_ Saturation Missile

### Sakura ASM/MLRS — `uaf_missile_barrage`

> 'Sakura' is a multi launch missile system that launches long range guided micro missiles. Relying on mass saturation attack to overwhelm enemy missile defense.

_Foreword:_ Saturation Missile

### Sakura II ASM/VMLRS — `uaf_sakura_barrage`

> 'Sakura' is a multi launch missile system that launches long range guided micro missiles. Relying on mass saturation attack to overwhelm enemy missile defense. This variant was formed into a group of vertical launch tubes on Solvernia with higher amount of missiles.

_Foreword:_ Saturation Missile

### Sakura MLRS Catapult (L) — `uaf_missile_barrage_catapult`

> 'Sakura' is a multi launch missile system that launches long range guided micro missiles. Relying on mass saturation attack to overwhelm enemy missile defense. The catapult pod is a limited production version that allows installation on ships that can support such a massive weapon.

_Foreword:_ Saturation Missile

### Rhythm LRM Pod (M) — `uaf_rhythm_base_triple`

> Missile system firing guided high explosive missiles in volleys of three. The missile's role are to saturate and overcome enemy defenses with pure numbers.

_Foreword:_ Saturation

### Rhythm LRM Catapult (L) — `uaf_rhythm_l_lrm`

> Missile system firing guided high explosive missiles in volleys up to twelve. The missile's role are to saturate and overcome enemy defenses with pure numbers.

_Foreword:_ Saturation

### Selemene MSM Launcher (S) — `uaf_selemene_s_mrm`

> Disruptive anti-ship missile, equipped with excellent avionics and disruptive explosive filler to encircle the enemy and disable their engines.

_Foreword:_ Strike

### Selemene MSM Pod (M) — `uaf_selemene_m_mrm`

> Disruptive anti-ship missile, equipped with excellent avionics and disruptive explosive filler to encircle the enemy and disable their engines. This one is installed on a self-reloading pod.

_Foreword:_ Strike

### Selemene MSM Rack (L) — `uaf_selemene_l_mrm`

> Disruptive anti-ship missile, equipped with excellent avionics and disruptive explosive filler to encircle the enemy and disable their engines. This one is capable of launching up to five missiles in salvo.

_Foreword:_ Strike

### Exoscar/ASM Launcher (S) — `uaf_exoscar_torpedo_base`

> Standard anti-ship torpedo, deadly against ships and stations. It also comes with a capable tracking system.

_Foreword:_ Finisher

### Exoscar/ASM Pod (M) — `uaf_exoscar_torpedo_med`

> Standard anti-ship torpedo, deadly against ships and stations. It also comes with a capable tracking system. This one comes in pod capable of reloading new missiles.

_Foreword:_ Finisher

### Exoscar/AASM Rack (L) — `uaf_exoscar_torpedo_large`

> Standard anti-ship torpedo, deadly against ships and stations. It also comes with a capable tracking system. This one comes in a rack capable of reloading new missiles and fires in salvo of four missiles.

_Foreword:_ Finisher

### Exoscar/AASM Launcher (S) — `uaf_exoscar_torpedo_base_shield`

> Standard anti-ship torpedo, deadly against ships and stations. It also comes with a capable tracking system and miniaturized shield to protect the payload from enemy point defense.

_Foreword:_ Finisher

### Vocal SRM Pod (S) — `uaf_vocal_s_srm`

> Rapid-firing missile system designed to overwhelm the enemy with pure numbers. It also comes with decent tracking capabilities which allows it to intercept incoming strikecraft as well.

_Foreword:_ Strike

### Vocal SRM Pod (M) — `uaf_vocal_m_srm`

> Rapid-firing missile system designed to overwhelm the enemy with pure numbers. It also comes with decent tracking capabilities which allows it to intercept incoming strikecraft as well.

_Foreword:_ Strike

### Vocal SRM Pod (L) — `uaf_vocal_l_srm`

> Rapid-firing missile system designed to overwhelm the enemy with pure numbers. It also comes with decent tracking capabilities which allows it to intercept incoming strikecraft as well.

_Foreword:_ Strike

### Clemente MRM Launcher (S) — `uaf_clemente_base`

> Standard anti-ship missile, packed with high explosive filler to penetrate through armored targets.

_Foreword:_ Finisher

### Clemente MRM (Built-in) — `uaf_clemente_nakiha`

> Standard anti-ship missile, packed with high explosive filler to penetrate through armored targets.

_Foreword:_ Finisher

### Clemente MRM Pod (M) — `uaf_clemente_s_mrm_double`

> Standard anti-ship missile, packed with high explosive filler to penetrate through enemy armor. This one is mounted on a self-reloading pod that allows for continuous rapid fire.

_Foreword:_ Finisher

### Typhoon Launcher (S) — `uaf_typhoon_s_sasm`

> Large unguided torpedo armed with a fragmentation flechette warhead. While it's immensely powerful as a tool to finish off slow or immobilized ships with exposed hulls thanks to its deadly fragmentation payload, it struggles against armor and shields.

_Foreword:_ Finisher

### Typhoon Dual Pod (L) — `uaf_typhoon_l_sasm`

> Large unguided torpedo armed with a fragmentation flechette warhead. While it's immensely powerful as a tool to finish off slow or immobilized ships with exposed hulls thanks to its deadly fragmentation payload, it struggles against armor and shields. This version is installed on a self-reloading turret.

_Foreword:_ Finisher

### Swaras MLRS (M) — `uaf_swaras_m_mlrs`

> Multi-launch rocket system designed for shield suppression. It fires a stream of unguided, shield breaking rockets fitted with small explosive filler that allows them to deal acceptable damage against armor should the shields fall.

_Foreword:_ Strike

### Swaras MLRS (L) — `uaf_swaras_l_mlrs`

> Multi-launch rocket system designed for shield suppression. It fires a stream of unguided, shield breaking rockets fitted with small explosive filler that allows them to deal acceptable damage against armor should the shields fall. This one is simply an enlarged version with a greater number of missiles.

_Foreword:_ Strike

### Chorus AAM (S) — `uaf_chorus_s_amm`

> Standard anti-air missile system, capable of effectively intercepting incoming threats and annihilating strikecraft thanks to its advanced avionics and excellent tracking capabilities.

_Foreword:_ Point Defense

### Chorus AAM (M) — `uaf_chorus_m_amm`

> Standard anti-air missile system, capable of effectively intercepting incoming threats and annihilating strikecraft thanks to its advanced avionics and excellent tracking capabilities.

_Foreword:_ Point Defense

### Chorus AAM (L) — `uaf_chorus_l_amm`

> Standard anti-air missile system, capable of effectively intercepting incoming threats and annihilating strikecraft thanks to its advanced avionics and excellent tracking capabilities.

_Foreword:_ Point Defense

### Meitou Chorus AAMX (L) — `uaf_meitou_chorus_nt`

> Experimental nuclear anti-air missile system, capable of effectively intercepting incoming threats and annihilating strikecraft thanks to its advanced avionics and excellent tracking capabilities. It's also armed with a small tactical nuclear warhead to deal with grouped missiles and fighters.

_Foreword:_ Area Defense

### Minirest ASM Launcher (L) — `uaf_minirest_asm_l`

> An experimental two-staged anti-ship cruise missile, it will try to flank the enemy from the side during the first stage and then separate its high explosive warhead that will rapidly accelerate towards the target.

_Foreword:_ Strike

### Minibreve Launcher (S) — `uaf_minibreve_tnt_s`

> Experimental, small "anti-everything" cruise missile, based on the infamous Semibreve. It quickly gained popularity among ship captains that favor much more destructive nuclear weaponry over conventional anti-ship torpedoes. Its excellent guidance together with the fact that it can be installed on any ship only speak further in its favor.

_Foreword:_ Nuclear Finisher

### Minibreve Pod (M) — `uaf_minibreve_tnt_m`

> Experimental, small "anti-everything" cruise missile, based on the infamous Semibreve. It quickly gained popularity among ship captains that favor much more destructive nuclear weaponry over conventional anti-ship torpedoes. Its excellent guidance together with the fact that it can be installed on any ship only speak further in its favor. This one comes in a pod capable of forging new missiles.

_Foreword:_ Nuclear Finisher

### Semibreve Launcher (L) — `uaf_semibreve_base`

> The dreaded “last-resort” weapon of the Auroran forces. Despite its destructive power resembling nuclear warheads of ancient civilizations, this WMD utilizes a warhead composed of matter called Shinonian Particles. These particles are extremely unstable, and are constantly attempting to rip apart reality around it. The result is that there is little need to make a proper primer for the warhead. Instead, the contact trigger actuates a hammer that cracks the containment field, letting the highly compressed particles release the torrent of energy contained within. Supposedly composed of negative emotion compressed to the point of physical manifestation, the dire straits of the expeditionary fleet and the vitriol directed towards them by sector natives ensures that raw material for more warheads is never in short supply.

_Foreword:_ Area of Effect Suppression

### Meitou Semibreve Pod (XL) — `uaf_semibreve_guided`

> The dreaded “last-resort” weapon of the Auroran forces, with extra spice as it is now guided. Despite its destructive power resembling nuclear warheads of ancient civilizations, this WMD utilizes a warhead composed of matter called Shinonian Particles. These particles are extremely unstable, and are constantly attempting to rip apart reality around it. The result is that there is little need to make a proper primer for the warhead. Instead, the contact trigger actuates a hammer that cracks the containment field, letting the highly compressed particles release the torrent of energy contained within. Supposedly composed of negative emotion compressed to the point of physical manifestation, the dire straits of the expeditionary fleet and the vitriol directed towards them by sector natives ensures that raw material for more warheads is never in short supply.

_Foreword:_ Area of Effect Suppression

### Clarinet HE/MIRV (Built-in) — `uaf_clarinet_mirv`

> Experimental torpedo armed with high explosive warheads. It will continue to accelerate towards the target until it reaches the optimal distance before dispersing into multiple guided cluster munitions.

_Foreword:_ Cluster Missile (Strike)

### Clarinet HE/MIRV Launcher (S) — `uaf_clarinet_mirv_small`

> Experimental torpedo armed with high explosive warheads. It will continue to accelerate towards the target until it reaches the optimal distance before dispersing into multiple guided cluster munitions.

_Foreword:_ Cluster Missile (Strike)

### Clarinet HE/MIRV Pod (M) — `uaf_clarinet_mirv_medium`

> Experimental torpedo armed with high explosive warheads. It will continue to accelerate towards the target until it reaches the optimal distance before dispersing into multiple guided cluster munitions.

_Foreword:_ Cluster Missile (Strike)

### Clarinet HE/MIRV Rack (L) — `uaf_clarinet_mirv_large`

> Experimental torpedo armed with high explosive warheads. It will continue to accelerate towards the target until it reaches the optimal distance before dispersing into multiple guided cluster munitions.

_Foreword:_ Cluster Missile (Strike)

### Oboe KE/MIRV Launcher (S) — `uaf_oboe_mirv_small`

> Experimental torpedo armed with kinetic warheads. It will continue to accelerate towards the target until it reaches the optimal distance before dispersing into multiple unguided cluster munitions.

_Foreword:_ Cluster Missile (Strike)

### Oboe KE/MIRV Pod (M) — `uaf_oboe_mirv_medium`

> Experimental torpedo armed with kinetic warheads. It will continue to accelerate towards the target until it reaches the optimal distance before dispersing into multiple unguided cluster munitions.

_Foreword:_ Cluster Missile (Strike)

### Oboe KE/MIRV Rack (L) — `uaf_oboe_mirv_large`

> Experimental torpedo armed with kinetic warheads. It will continue to accelerate towards the target until it reaches the optimal distance before dispersing into multiple unguided cluster munitions.

_Foreword:_ Cluster Missile (Strike)

### Amazoch KE/MIRV Launcher (S) — `uaf_amazoch_s_asrm_single`

> Lightweight unguided cluster torpedo with slightly heavier payload. It rapidly accelerates forward and delivers a powerful blow to enemy shields.

_Foreword:_ Cluster Missile (Strike)

### Amazoch KE/MIRV Pod (M) — `uaf_amazoch_light_asrm_dual`

> Lightweight unguided cluster torpedo. It rapidly accelerates forward and delivers a powerful blow to enemy shields.

_Foreword:_ Cluster Missile (Strike)

### Amazoch KE/MIRV Rack (L) — `uaf_amazoch_l_rack`

> Lightweight unguided cluster torpedo with slightly heavier payload. It rapidly accelerates forward and delivers a powerful blow to enemy shields.

_Foreword:_ Cluster Missile (Strike)

### 30mm MG Class I — `uaf_fw_30mm_class_i`

> Standard rotary rapid-fire autocannon, equipped with high explosive incendiary rounds that are popular among auroran fighters.

_Foreword:_ Fighter Weaponry

### 30mm MG Class II — `uaf_fw_30mm_class_ii`

> Standard rotary rapid-fire autocannon, equipped with high explosive disruptive rounds to stun and then neutralize the enemy.

_Foreword:_ Fighter Weaponry

### 30mm MG Class III — `uaf_fw_30mm_class_iii`

> Miniaturized version of the Triyia CIWS, excels in providing anti-air support and suppressing enemy fighters.

_Foreword:_ Fighter Weaponry

### 40mm CN Class I — `uaf_fw_40mm_class_i`

> Standard rotary rapid-fire autocannon, upscaled to higher caliber. Proven to be very effective against all kinds of targets.

_Foreword:_ Fighter Weaponry

### 56mm CN Class I — `uaf_fw_56mm_class_i`

> Low caliber railgun loaded with kinetic rounds based on the shipborne 'Tona' for strikecraft uses.

_Foreword:_ Fighter Weaponry

### 56mm CN Class II — `uaf_fw_56mm_class_ii`

> Low caliber railgun loaded with kinetic rounds based on the shipborne 'Tona' for strikecraft uses.

_Foreword:_ Fighter Weaponry

### 57mm CN Class III — `uaf_fw_57mm_class_iii`

> Medium caliber standard turret armed with kinetic rounds, capable of rapid firing.

_Foreword:_ Fighter Weaponry

### Penulisa 40 AS/RF — `uaf_fw_penulisa_class_i`

> A legacy variant of the infamous shipborne 'Penulisa' dual chaingun, it fires 40mm high explosive rounds instead of 50mm in order to save up space.

_Foreword:_ Fighter Weaponry

### 125mm AA Class I — `uaf_fw_125mm_class_i`

> The defensive turret armed with proximity fused flak shells, capable of firing at rapid pace. It recently entered service on board the air defense gunship and the super heavy bomber.

_Foreword:_ Fighter Weaponry

### 155mm CN Class I — `uaf_fw_155mm_class_i`

> Heavy caliber autocannon loaded with high explosive rounds typically found on dedicated strikecraft.

_Foreword:_ Fighter Weaponry

### 155mm CN Class II — `uaf_fw_155mm_class_ii`

> Heavy caliber autocannon loaded with high explosive rounds typically found on dedicated strikecraft.

_Foreword:_ Fighter Weaponry

### 155mm CN Class III — `uaf_fw_155mm_class_iii`

> Triple barreled heavy caliber autocannon turret loaded with high explosive rounds dedicated for the assault gunship. Its a miniaturized version of the shipborne 'Ivory Rapid' weapon system.

_Foreword:_ Fighter Weaponry

### HVAR Class I — `uaf_fw_hvar_class_i`

> The 'High Velocity Anti-Ship Rocket' is a large unguided high explosive rocket typically used on a multirole spacecraft. Allowing the user to create a small opening through the armor to deal greater damage, typically in coordination with friendly wings.

_Foreword:_ Fighter Weaponry

### HVAR Class IR — `uaf_fw_hvar_class_ir`

> The 'High Velocity Anti-Ship Rocket' is a unguided high explosive rocket typically used on a multirole spacecraft. This is a much lighter fragmentation sub-variant launch from a rocket cylinder pod with the purpose of overwhelming enemy air defenses with a saturation attack.

_Foreword:_ Fighter Weaponry

### HVAR Class IAP — `uaf_fw_hvar_class_iap`

> The 'High Velocity Anti-Ship Rocket' is a unguided high explosive rocket typically used on a multirole spacecraft. This is a much lighter kinetic piercing sub-variant launch from a rocket cylinder pod with the purpose of overwhelming enemy air defenses with a saturation attack.

_Foreword:_ Fighter Weaponry

### HVAR Class II — `uaf_fw_hvar_class_ii`

> The 'High Velocity Anti-Ship Rocket' is a large unguided high explosive rocket typically used on a multirole spacecraft. Allowing the user to create a small opening through the armor to deal greater damage, typically in coordination with friendly wings.

_Foreword:_ Fighter Weaponry

### HVDU-R Rocket Pod — `uaf_hvar_class_nk`

> The 'High Velocity Anti-Ship Rocket' is a high capacity rocket pod that cold launches a salvo of unguided rockets. Once fully discharged, It will retract into the ship and reload fully by swapping with a new pod. The rocket may also re-align and propel itself towards the enemy based on the data provided by data-link from the ship.

_Foreword:_ Anti-Ship

### VASM Class I — `uaf_fw_vasm_class_i`

> The 'Vocal Aerial Standard Missile' is a guided micro missile based on the shipborne version. Much of its high explosive payload was sacrificed to make room for the high performance thrusters and advanced guidance system.

_Foreword:_ Fighter Weaponry

### AMSSM Class I — `uaf_fw_amssm_class_i`

> The 'Advanced Multi-purpose Space-to-Space Missile' is a variant of ship-based Chorus missile system for strikecraft uses. Capable of intercepting incoming threats and neutralizing enemy strikecraft. It relies on its proximity fuse to know when to detonate and deal fragmentation damage.

_Foreword:_ Anti-Air

### AMSSM Class II — `uaf_fw_amssm_class_ii`

> The 'Advanced Multi-purpose Space-to-Space Missile' is a variant of ship-based Chorus missile system for strikecraft uses. Capable of intercepting incoming threats and neutralizing enemy strikecraft. It relies on its proximity fuse to know when to detonate and deal fragmentation damage.

_Foreword:_ Anti-Air

### AMSSM Class III — `uaf_fw_amssm_class_iii`

> The 'Advanced Multi-purpose Space-to-Space Missile' is a variant of ship-based Chorus missile system for strikecraft uses. Capable of intercepting incoming threats and neutralizing enemy strikecraft. It relies on its proximity fuse to know when to detonate and deal fragmentation damage.

_Foreword:_ Anti-Air

### AMSSMX Class IV — `uaf_fw_amssmx_class_iv`

> The 'Advanced Multi-purpose Space-to-Space Missile Experimental' is a sub-variant of ship-based Chorus missile system for strikecraft uses. Relying on proximity fuse to know when to detonate it's low yield tactical nuclear warhead, making ideal against swarms of enemy fighters or to harass enemy ships.

_Foreword:_ Anti-Air

### AMSSMX Class V — `uaf_fw_amssmx_class_v`

> The 'Advanced Multi-purpose Space-to-Space Missile Experimental' is a sub-variant of ship-based Chorus missile system for strikecraft uses. Relying on proximity fuse to know when to detonate it's low yield tactical nuclear warhead, making ideal against swarms of enemy fighters or to harass enemy ships.

_Foreword:_ Anti-Air

### ASMR Class I — `uaf_fw_asmr_class_i`

> The 'Anti-Ship Medium Range' standard guided missile is strikecraft variant of the ship-based Clemente missile that relies on information provided by data-link from the spacecraft for guidance. Once target acquired, it becomes self-guided and continue to pursue until impact.

_Foreword:_ Strike Fighter Weaponry

### ASMR Class II — `uaf_fw_asmr_class_ii`

> The 'Anti-Ship Medium Range Class II' is the next evolution of the standard guided missile found on smaller spacecrafts. This particular type is twice as large, guided and carries heavier payload of fragmentation warhead.

_Foreword:_ Strike Fighter Weaponry

### KCMR Class I — `uaf_fw_oboe_class_i`

> The 'Kinetic Cluster Medium Range' is one of twin sub variants of the experimental evolution of the standard missile, capable of dispersing into multiple kinetic sub-missiles upon reaching ideal distance towards the enemy.

_Foreword:_ Fighter Weaponry

### HCMR Class I — `uaf_fw_clarinet_class_i`

> The 'High Explosive Cluster Medium Range' is one of two sub variants of the experimental evolution of the standard missile, capable of dispersing into multiple high explosive sub-missiles upon reaching ideal distance towards the enemy.

_Foreword:_ Fighter Weaponry

### Exoscar Class I — `uaf_fw_exoscar_class_i`

> Exoscar is the Federation's standard issue anti-ship missile commonly used by strikecraft and on board ships. Although reasonably guided for a torpedo class, it doesn't maneuver well due to the heavy weight displacement by the on-board guidance system and the high explosive warhead.

_Foreword:_ Fighter Weaponry

### Exoscar Class I/X — `uaf_fw_exoscar_class_ix`

> Exoscar is the Federation's standard issue anti-ship missile commonly used by strikecraft and on board ships. Although reasonably guided for a torpedo class, it doesn't maneuver well due to the heavy weight displacement by both the on-board guidance system and the experimental energy infused explosive warhead.

_Foreword:_ Fighter Weaponry

### Exoscar Class II — `uaf_fw_exoscar_class_ii`

> Exoscar is the Federation's standard issue anti-ship missile commonly used by strikecraft and on board ships. Although reasonably guided for a torpedo class, it doesn't maneuver well due to the heavy weight displacement by both the on-board guidance system and the enhanced high explosive warhead.

_Foreword:_ Fighter Weaponry

### #AWP Class I — `uaf_fw_awp_class_i`

> The 'Advanced Weapon Package' is a summarized acronym for a new armored ballistic missile type made for the Rafflesya. Allowing the super-heavy bomber to release its payload from far greater range without the need to expose itself to enemy fire.

_Foreword:_ Strike Fighter Weaponry

### AWP Class I — `uaf_fw_awp_class_i`

> The 'Advanced Weapon Package' is a summarized acronym for a new armored ballistic missile type made for the Rafflesya. Allowing the super-heavy bomber to release its payload from far greater range without the need to expose itself to enemy fire.

_Foreword:_ Strike Fighter Weaponry

### AWP Class I — `uaf_fw_awp_class_i_revamped`

> The 'Advanced Weapon Package' is a summarized acronym for a new armored ballistic missile type made for the Rafflesya. Allowing the super-heavy bomber to release its payload from far greater range without the need to expose itself to enemy fire.

_Foreword:_ Strike Fighter Weaponry

### Minibreve Class I — `uaf_fw_minibreve`

> The Minibreve is a legendary guided cruise missile armed with a tactical nuclear warhead that can completely tear through the enemy defenses and annihilate them with a single blow. Proves to be devastating when used in numbers or coordination with other friendly wings.

_Foreword:_ Strike Fighter Weaponry

### ECN Class I — `uaf_fw_edge_type_i`

> Rotary rapid-fire weapon loaded with a mix of experimental energy-infused rounds and conventional high explosive incendiary ammunition.

_Foreword:_ Fighter Weaponry

### EMG Class I — `uaf_fw_merupaka_epd`

> An upgrade to the rotary rapid-firing EMG autocannon, featuring higher caliber and newly introduced energy rounds, during its so far short service time it already proven itself to be very effective against all kinds of targets.

_Foreword:_ Fighter Weaponry

### Eyeseau Radar — `uaf_eyeseau_radar`

> While technically considered a weapon under UAF law, to the point it requires interfacing with fire control systems, the Eyeseau Radar is not capable of damaging enemy ships. It is a support tool.

_Foreword:_ Cosmetic

## .wpn files with no weapon_data row

`uaf_celesta`, `uaf_clemente`, `uaf_roria_long_antenna`
