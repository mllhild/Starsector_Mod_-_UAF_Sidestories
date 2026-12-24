# Fighters, drones and wings

_Source: installed mod files, UAF v0.8.5b (mod_info.json), game 0.98.5a-RC9. Numbers refreshed from 0.8.5; every changed value is listed in [18-changes-0.8.5b.md](18-changes-0.8.5b.md)._

From `data/hulls/wing_data.csv` plus the fighter `.ship` files and descriptions.

| Hull name | Wing ID | Hull ID | Role | Role desc | Num | OP | FP | Refit | Range | Designation | Tech | Tags |
|---|---|---|---|---|---|---|---|---|---|---|---|---|
| New Hull | uaf_wing_minime | uaf_wing_minime | INTERCEPTOR | Defense Drone | 2 | 2 | 8 | 6 | 1500 | Defense Drone | Auroran Tech | interceptor, mid, rapid_reform, no_sell, no_drop, drone |
| Ribut | uaf_drone_ribut | uaf_drone_ribut | SUPPORT | Drone | 2 | 0 | 5 | 10 | 1000 | Drone | Auroran Tech | fighter, mid, no_sell, no_drop, drone, stay_in_front_of_ship |
| Sokhuri | uaf_drone_sokhuri | uaf_drone_sokhuri | SUPPORT | Drone | 1 | 0 | 7 | 10 | 1000 | Drone | Auroran Tech | fighter, mid, no_sell, no_drop, drone, stay_in_front_of_ship |
| Petunia (SP) | uaf_wing_ai_petunia | uaf_wing_ai_petunia | BOMBER | Super Heavy Bomber | 1 | 20 | 8 | 40 | 7500 | Heavy Bomber | Advanced Auroran Tech | uaf_fighter_bp, uaf_automata_rare_bp, bomber, bomber7, rd_no_extra_craft, mid, leader_no_swarm, wingmen_no_swarm, auto_fighter |
| Alcea (SP) | uaf_wing_ai_alcea | uaf_wing_ai_alcea | BOMBER | Medium Bomber | 3 | 20 | 6 | 20 | 5000 | Medium Bomber | Advanced Auroran Tech | uaf_fighter_bp, uaf_automata_rare_bp, bomber, bomber3, mid, match_leader_facing, stay_in_front_of_ship, auto_fighter |
| Rosea (SP) | uaf_wing_ai_rosea | uaf_wing_ai_rosea | BOMBER | Light Bomber | 4 | 20 | 5 | 15 | 5000 | Light Bomber | Advanced Auroran Tech | uaf_fighter_bp, uaf_ai_ship_bp, bomber, bomber2, mid, match_leader_facing, stay_in_front_of_ship, auto_fighter |
| Parang (SP) | uaf_wing_ai_parang | uaf_wing_ai_parang | BOMBER | Rocket Attacker | 3 | 17 | 3 | 15 | 4000 | Rocket Attacker | Advanced Auroran Tech | uaf_fighter_bp, uaf_ai_ship_bp, bomber, bomber2, mid, auto_fighter |
| Exoscar II (SP) | uaf_wing_ai_exoscar_ii | uaf_wing_ai_exoscar_ii | BOMBER | Torpedo Bomber | 2 | 20 | 8 | 20 | 4000 | Torpedo Bomber | Advanced Auroran Tech | uaf_fighter_bp, uaf_ai_ship_bp, bomber, bomber4, mid, leader_no_swarm, wingmen_no_swarm, auto_fighter |
| Nekonyan (SP) | uaf_wing_ai_nekonyan | uaf_wing_ai_nekonyan | INTERCEPTOR | Multirole Fighter | 4 | 12 | 8 | 20 | 4000 | Medium Fighter | Advanced Auroran Tech | uaf_fighter_bp, uaf_ai_ship_bp, interceptor, interceptor4, mid, leader_no_swarm, wingmen_no_swarm, auto_fighter |
| Menascar II (N/SP) | uaf_wing_ai_menascar_ii | uaf_wing_ai_menascar_ii | BOMBER | Nuclear Bomber | 1 | 24 | 15 | 45 | 7500 | Nuclear Bomber | Advanced Auroran Tech | uaf_fighter_bp, uaf_automata_rare_bp, interceptor, interceptor3, rd_no_extra_craft, mid, attack_at_an_angle, independent_of_carrier, leader_no_swarm, auto_fighter |
| Revere (SP) | uaf_wing_ai_revere | uaf_wing_ai_revere | INTERCEPTOR | Light Gunfighter | 4 | 8 | 3 | 10 | 4000 | Gunfighter | Advanced Auroran Tech | uaf_fighter_bp, uaf_ai_ship_bp,interceptor, interceptor3, high, auto_fighter |
| Naga (SP) | uaf_wing_ai_naga | uaf_wing_ai_naga | INTERCEPTOR | Advanced Attacker | 3 | 18 | 12 | 20 | 5000 | Advanced Fighter | Advanced Auroran Tech | uaf_fighter_bp, uaf_automata_rare_bp, interceptor5, high, mid, rapid_reform, leader_no_swarm, wingmen_no_swarm, auto_fighter |
| Puterakamu (SP) | uaf_wing_ai_puterakamu | uaf_wing_ai_puterakamu | BOMBER | Advanced Torpedo Bomber | 1 | 28 | 15 | 45 | 7500 | Spearhead Horizon Gunship | Advanced Auroran Tech | uaf_fighter_bp, uaf_automata_rare_bp, bomber, bomber5, rd_no_extra_craft, mid, independent_of_carrier, rd_no_extra_craft, leader_no_swarm, auto_fighter |
| Puterisaya (SP) | uaf_wing_ai_puterisaya | uaf_wing_ai_puterisaya | FIGHTER | Hunter Killer Gunship | 1 | 25 | 15 | 45 | 7500 | Gunship | Advanced Auroran Tech | uaf_fighter_bp, uaf_automata_rare_bp, fighter, fighter5, rd_no_extra_craft, mid, independent_of_carrier, rd_no_extra_craft, leader_no_swarm, auto_fighter |
| Veronica | uaf_wing_ai_veronica | uaf_wing_ai_veronica | FIGHTER | Heavy Attacker | 2 | 20 | 10 | 30 | 5000 | Heavy Attacker | Advanced Auroran Tech | uaf_fighter_bp, uaf_automata_rare_bp, fighter, fighter8, stay_in_front_of_ship, mid, auto_fighter |
| Pengawas (M) | uaf_wing_m_pengawas | uaf_wing_m_pengawas | INTERCEPTOR | Air Defense Gunship | 1 | 22 | 15 | 40 | 7500 | Guardian Gunship | Advanced Auroran Tech | uaf_fighter_bp, uaf_military_rare_bp, interceptor, interceptor5, rd_no_extra_craft, mid, attack_at_an_angle, independent_of_carrier, rd_no_extra_craft, leader_no_swarm, auto_fighter |
| Hyacinth II (M/N) | uaf_wing_m_hyacinth_ii | uaf_wing_m_hyacinth_ii | BOMBER | Nuclear Bomber | 1 | 24 | 15 | 45 | 7500 | Nuclear Bomber | Advanced Auroran Tech | uaf_fighter_bp, uaf_military_rare_bp, bomber, bomber6, rd_no_extra_craft, mid, leader_no_swarm, wingmen_no_swarm, auto_fighter |
| Neoscar (M) | uaf_wing_m_neoscar | uaf_wing_m_neoscar | INTERCEPTOR | Assault Gunship | 1 | 25 | 15 | 40 | 7500 | Gunship | Auroran Tech | uaf_fighter_bp, uaf_military_rare_bp, interceptor, interceptor3, rd_no_extra_craft, mid, attack_at_an_angle, independent_of_carrier, leader_no_swarm, auto_fighter |
| Noversky (M) | uaf_wing_m_noversky | uaf_wing_m_noversky | FIGHTER | Heavy Attacker | 2 | 20 | 10 | 30 | 5000 | Heavy Attacker | Auroran Tech | uaf_fighter_bp, uaf_military_rare_bp, fighter, fighter8, stay_in_front_of_ship, mid, auto_fighter |
| Menascar (M) | uaf_wing_m_menascar | uaf_wing_m_menascar | BOMBER | Torpedo Gunship | 1 | 22 | 12 | 45 | 7500 | Torpedo Gunship | Auroran Tech | uaf_fighter_bp, uaf_military_rare_bp, interceptor, interceptor3, rd_no_extra_craft, mid, attack_at_an_angle, independent_of_carrier, leader_no_swarm, auto_fighter |
| Hyacinth (M) | uaf_wing_m_hyacinth | uaf_wing_m_hyacinth | BOMBER | Super Heavy Bomber | 1 | 24 | 8 | 40 | 7500 | Heavy Bomber | Auroran Tech | uaf_fighter_bp, uaf_military_rare_bp, bomber, bomber6, rd_no_extra_craft, mid, leader_no_swarm, wingmen_no_swarm, stay_in_front_of_ship, auto_fighter |
| Sakurai (M) | uaf_wing_m_sakurai | uaf_wing_m_sakurai | BOMBER | Medium Bomber | 3 | 20 | 6 | 20 | 5000 | Medium Bomber | Auroran Tech | uaf_fighter_bp, uaf_standard_rare_bp, bomber, bomber3, mid, match_leader_facing, stay_in_front_of_ship, auto_fighter |
| Hibiscus (M) | uaf_wing_m_hibiscus | uaf_wing_m_hibiscus | BOMBER | Light Bomber | 4 | 20 | 5 | 15 | 5000 | Light Bomber | Auroran Tech | uaf_fighter_bp, uaf_ship_bp, bomber, bomber2, mid, match_leader_facing, stay_in_front_of_ship, auto_fighter |
| Keris (M) | uaf_wing_m_keris | uaf_wing_m_keris | BOMBER | Rocket Attacker | 3 | 17 | 3 | 15 | 4000 | Rocket Attacker | Auroran Tech | uaf_fighter_bp, uaf_m_ship_bp, bomber, bomber2, mid, auto_fighter |
| Exoscar (M) | uaf_wing_m_exoscar | uaf_wing_m_exoscar | BOMBER | Torpedo Bomber | 2 | 20 | 8 | 20 | 4000 | Torpedo Bomber | Auroran Tech | uaf_fighter_bp, uaf_m_ship_bp, bomber, bomber4, mid, leader_no_swarm, wingmen_no_swarm, auto_fighter |
| Super Aria (M) | uaf_wing_m_superaria | uaf_wing_m_superaria | INTERCEPTOR | Multirole Fighter | 4 | 12 | 8 | 15 | 3000 | Medium Fighter | Auroran Tech | uaf_fighter_bp, uaf_m_ship_bp, interceptor, interceptor4, mid, rapid_reform, auto_fighter |
| Aria (M) | uaf_wing_m_aria | uaf_wing_m_aria | INTERCEPTOR | Light Gunfighter | 4 | 8 | 3 | 10 | 4000 | Light Gunfighter | Auroran Tech | uaf_fighter_bp, uaf_ship_bp, uaf_ai_ship_bp, interceptor, interceptor3, high, mid, rapid_reform, auto_fighter |
| Forlorn (M) | uaf_wing_m_forlorn | uaf_wing_m_forlorn | INTERCEPTOR | Heavy Fighter | 3 | 18 | 12 | 18 | 5000 | Heavy Fighter | Auroran Tech | uaf_fighter_bp, uaf_military_rare_bp, interceptor, interceptor5, high, mid, rapid_reform, leader_no_swarm, wingmen_no_swarm, auto_fighter |
| Rafflesya (MP) | uaf_wing_m_rafflesya | uaf_wing_m_rafflesya | BOMBER | Strategic Bomber | 1 | 35 | 30 | 9999 | 7500 | Strategic Bomber | Experimental Auroran Tech | bomber, rd_no_extra_craft, mid, leader_no_swarm, wingmen_no_swarm, no_sell, no_drop, independent_of_carrier, restricted |
| Rafflesya II(MP) | uaf_wing_m_rafflesya_ii | uaf_wing_m_rafflesya_ii | BOMBER | Strategic Bomber | 1 | 35 | 30 | 9999 | 8000 | Strategic Bomber | Experimental Auroran Tech | bomber, rd_no_extra_craft, mid, leader_no_swarm, wingmen_no_swarm, no_sell, no_drop, independent_of_carrier, restricted |
| Taufan (NXP) | uaf_ace_wing_taufan | uaf_ace_wing_taufan | FIGHTER | Tactical Strike Fighter | 3 | 23 | 18 | 22 | 4000 | Tactical Strike Fighter | Experimental Auroran Tech | uaf_fighter_bp, uaf_elite_bp, fighter, fighter6, no_drop, no_dealer, no_sell, high, leader_no_swarm, wingmen_no_swarm, auto_fighter |
| Hyper Aria (YM) | uaf_ace_wing_hyperaria | uaf_ace_wing_hyperaria | INTERCEPTOR | Superiority Fighter | 4 | 23 | 18 | 24 | 5000 | Superiority Fighter | Experimental Auroran Tech | uaf_fighter_bp, uaf_elite_bp, interceptor, interceptor6, no_drop, no_dealer, no_sell, high, leader_no_swarm, wingmen_no_swarm, auto_fighter, stay_in_front_of_ship |
| Nekonyan MIX (FE) | uaf_ace_wing_nekonyan_mix | uaf_ace_wing_nekonyan_mix | FIGHTER | Tactical Attacker | 3 | 23 | 18 | 22 | 4000 | Tactical Attacker | Experimental Auroran Tech | uaf_fighter_bp, uaf_elite_bp, fighter, fighter6, no_drop, no_dealer, no_sell, high, leader_no_swarm, wingmen_no_swarm, auto_fighter |
| Super Forlorn (HB) | uaf_ace_wing_forlorn_hb | uaf_ace_wing_forlorn_hb | FIGHTER | Heavy Ace Fighter | 4 | 23 | 18 | 35 | 4000 | Heavy Fighter | Experimental Auroran Tech | uaf_fighter_bp, uaf_elite_bp, fighter, fighter6, no_drop, no_dealer, no_sell, high, leader_no_swarm, wingmen_no_swarm, auto_fighter, stay_in_front_of_ship |
| Freesia-EX | uaf_ace_wing_freesia_x | uaf_ace_wing_freesia_x | FIGHTER | Tactical Attacker | 3 | 23 | 18 | 24 | 5000 | Tactical Attacker | Experimental Auroran Tech | uaf_fighter_bp, uaf_elite_bp, fighter, fighter6, no_drop, no_dealer, no_sell, high, leader_no_swarm, wingmen_no_swarm, auto_fighter, stay_in_front_of_ship |

## Fighter descriptions

### New Hull — `uaf_wing_minime`

> The Minime is an ancient design dating back to the unification war era, being one of the earliest UAVs in Auroran history. They were used as cheap autonomous gunfighters and many pilots who fought against them found them irritating when alone and deadly when in groups. Following the Battle of Auroria, some military engineers saw them as potentially useful point defense drones if they could be modernized. With this in mind, they were provided with omnidirectional movement thrusters and were added to the arsenal of the Rafflesaya Strategic Bomber, one of the only strikecraft in the Auroran arsenal large enough to accommodate them but not so large as to render them redundant.

### Ribut — `uaf_drone_ribut`

> The second variant of the Moraffia was envisioned as an exploration vessel. As such, it was deemed necessary to provide it with a drone capable of protecting against fighters and missiles. The Ribut Protector is a small drone incapable of operating outside the immediate vicinity of its mothership. In exchange, it possesses explosive and energized autocannons as well as flak turrets. This as well as its ability to swiftly reposition itself and its surprising toughness make it ideal for defending against various threats.

### Sokhuri — `uaf_drone_sokhuri`

> Alongside the developing Drone Destroyer program came the desire to develop specialized autonomous drones capable of different roles in order to distinguish their parent motherships and justify their existence. Being little more than a pair of railguns with engines and flux coils, the Sokhuri specializes in long range harassment and lacks the ability to independently operate. As such, they are treated as more versatile turrets instead of proper strike craft. Many captains have been pleasantly surprised by their ability to maintain pressure on enemy shields and dissuade smaller ships from approaching.

### Petunia (SP) — `uaf_wing_ai_petunia`

> The Petunia is a brand new alternative to the Hyacinth and is the flagship product of the Automata Division’s Black Flower Project. It still resembles its predecessor: The Hyacinth, but now bears several notable differences. Instead of high explosive unguided bombs, it now carries a new breed of bombs capable of limited guidance armed with electromagnetic shaped warheads designed to effectively counter shields. This makes it ideal against adversaries that favor shields over armor. Like other Automata Strikecraft, it is designed to fly without human interference.

### Alcea (SP) — `uaf_wing_ai_alcea`

> The middle child of the Black Flower series. The Alcea autonomous bomber carries a modest amount of Anti-Shield EMP bombs. It would also be the first bomber to be equipped with heavier caliber autocannon turrets loaded with kinetic rounds in place of the weaker and more common light turrets and medium turrets.

### Rosea (SP) — `uaf_wing_ai_rosea`

> The smallest creation of the Black Flower Project. The Rosea is slightly nimbler than its conventional cousin and carries the smallest examples of the project's signature Discharge Blossom class bomb. This armament is an anti-shield EMP weapon capable of arcing energy through shields to damage the systems behind.

### Parang (SP) — `uaf_wing_ai_parang`

> The Parang is a variant of the Keris class rocket attacker armed with energized kinetic rockets in place of high explosive rockets. It features the dark livery and autonomous combat capabilities standard for equipment developed and used by the Automata Expeditionary Division.

### Exoscar II (SP) — `uaf_wing_ai_exoscar_ii`

> Many consider the Exoscar II to be a desperate attempt at modernizing the aging Exoscar so that its service may be extended for as long as possible. Despite numerous objections to the project and a collective desire to see the legendary bomber retired so that it may pass on gracefully, High Command maintained their stance. They insisted that a new set of torpedoes and the Automata Division’s specifications were all that was needed to rejuvenate this ancient chassis.

### Nekonyan (SP) — `uaf_wing_ai_nekonyan`

> While the Super Aria’s reliability proved sufficient for the Navy’s conventional forces, the Automata Division believed that its human-centered specifications would result in wasted potential given that neukos do not suffer from the same limitations. This belief led to the development of the Nekonyan as a suitable choice for mass production. Boasting new energized armaments and anti-air missiles, It also comes with backwards compatibility for the few human pilots curious or capable enough to pilot it

### Menascar II (N/SP) — `uaf_wing_ai_menascar_ii`

> The desire to redistribute the Taufan’s firepower as well as the need of a reliable platform capable of delivering its devastating payload to the enemy led to the creation of the Menascar II/N as an improvised solution. One capable of a swift and elegant delivery and return. The Taufan’s service record may be legendary, but many elements within Naval High Command believed that its reputation and the stories told by its survivors and witnesses overshadowed its true viability. They considered it an unacceptable risk to place so many resources in such a vulnerable fighter.

### Revere (SP) — `uaf_wing_ai_revere`

> The Revere is recognized as a member of the final generation of pure gunfighter craft alongside the Aria. Mostly ancient, its only new additions are its livery and autonomous flight modifications. Combat reports would demonstrate that even an obsolete platform such as this may still have a place on the battlefield given they still possess the capacity to escort larger ships.

### Naga (SP) — `uaf_wing_ai_naga`

> The ultimate next-generation multirole heavy fighter designed by the Automata Expeditionary Division. This fighter’s specifications are so advanced that many human pilots need assistive programs to be able to operate it safely and effectively. Alternatively, a neuko can act as a suitable assistant and copilot. Its avionics and navigational systems grant it such maneuverability that it bears the nickname Dragon for the ferocity and speed with which it can dance around opponents.

### Puterakamu (SP) — `uaf_wing_ai_puterakamu`

> As per request of the Automata Command, Puterakamu was recently upgraded with a new missile system capable of launching experimental cluster missiles. This powerful hunter-killer proved to be an invaluable addition to the Automata arsenal against the numerous threats that relied on sheer shield strength. It also comes equipped with high explosive anti-ship missiles to maintain its destructive power once the enemy’s shield goes down.

### Puterisaya (SP) — `uaf_wing_ai_puterisaya`

> The Puterisaya is a sister variant of the Puterakamu typically only used by ships large enough to house and maintain this enormous fighter. An automated hunter killer capable of harassing ships much larger than itself and contesting comparatively large swathes of the battlefield if supported properly. Its vast array of powerful energy autocannons and anti-air missiles will ensure only few will survive its relentless strafing attacks provided it can be protected against enemy point defense.

### Veronica — `uaf_wing_ai_veronica`

> The Veronica is a next-generation anti-ship heavy fighter, designed, constructed and used exclusively by the Automata forces. It is heavily armed with energy autocannons and a single dual-barreled heavy turret mounted on top of the chassis capable of complete coverage. The size of this fighter deceives many of its opponents, who rarely expect it to be capable of flying swiftly enough to keep up with its smaller compatriots.

### Pengawas (M) — `uaf_wing_m_pengawas`

> The Pengawas is commonly used for system patrol and escort duties for much larger ships. Equipped with defensive armaments such as flak cannons, wing mounted gatling cannon turrets and an array of anti-air missiles. Recently, she has also received a new addition to her arsenal: high-yield anti-air missiles. All of these defenses make the Pengawas ideal for protecting local airspace and intercept incoming threats through sheer ballistic firepower.

### Hyacinth II (M/N) — `uaf_wing_m_hyacinth_ii`

> The Hyacinth II/N eventually came to fruition following the decision to redistribute the Taufan’s strategic firepower. The navy needed a bomber capable of a larger or equivalent quantity of WMDs but wished to avoid sinking more of their already sparse resources into developing a new spacecraft. The bombs would be reinforced with hardened armor plating but remain unguided to save cost and space. Though its armament is now significantly more devastating, it still requires friendly spacecraft to saturate enemy defenses in order to cover these new munitions as they approach their target.

### Neoscar (M) — `uaf_wing_m_neoscar`

> A large, experimental spacecraft whose strength is found in its powerful thrusters that enable a swift engagement and retreat upon payload delivery. This defining feature was once used for civilian use to transport cargo and personnel from surface to orbit as an SSTO ship before the Battle for Aurora. Now, it serves the Federation as a super heavy torpedo bomber, armed with torpedoes and kinetic rocket pods.

### Noversky (M) — `uaf_wing_m_noversky`

> The Noversky has undergone a full modernization since its entry into naval service. The armaments aboard the older models proved to be ineffective against new enemies and so were replaced with more modern weaponry. Additionally, the airframe is now reinforced with modern materials and modular armor that was added to critical sections in order to improve survivability. It was given the nickname ‘Flapjack’ by pilots thanks to its unique shape.

### Menascar (M) — `uaf_wing_m_menascar`

> An extensive conversion of the Neoscar, the Menascar is an offensively geared gunship designed to strike deep and harass anything that dares fly too close to her whether ship, strikecraft or missile. Its originator’s powerful engines also allow her to redeploy with ease, though not to the same extent as other strikecraft. She also saw frequent deployment as close-air support for ground operations, providing much needed firepower for troops below.

### Hyacinth (M) — `uaf_wing_m_hyacinth`

> The largest of the Flower series, the Hyacinth fulfills the same role as its relatives at a proportionally larger scale. Sacrificing quantity for quality, it now carries an enormous payload of armored unguided bombs. It is often used against large targets such as capital vessels, space stations or even ground targets provided a support carrier is able to retrieve it as its own engines are incapable of escaping the atmosphere of most worlds.

### Sakurai (M) — `uaf_wing_m_sakurai`

> The Sakurai is believed by many to be the most common bomber ever used by the Federation. Like its Flower siblings, it substitutes precision with volume. This classic saturation tactic proves to be surprisingly effective even in the age of spaceborne combat, as there are few evasive actions available to tightly grouped enemies or large targets in the face of such a large coverage.

### Hibiscus (M) — `uaf_wing_m_hibiscus`

> The Hibiscus is the standard issue bomber of the Federation whose roots can be traced to before the Battle for Auroria. The smallest of the Flowers, It is commonly used in both space and ground operations. Its unguided bombs remain effective in space as it usually flies in large formations with others of its kind. Accuracy becomes a significantly lesser concern when enough of these bombs are deployed at once to mostly shield the crafts behind them from point defense.

### Keris (M) — `uaf_wing_m_keris`

> The Keris is a defanged version of the obsolete ‘Minersky’ attacker. The removal of fixed armaments proved to be necessary in order to make room for disposable pods of high-explosive rockets. These are designed to be detachable so as to be swiftly disposed of once all rockets have been fired. These changes also indirectly enhance the spacecraft's maneuverability as it is much lighter without the large railgun and autocannon of its originator.

### Exoscar (M) — `uaf_wing_m_exoscar`

> Initially designed as a Single-Stage-To-Orbit (SSTO) spacecraft for civilian use, the Exoscar was militarized during the Battle for Aurora As the Federation desperately needed a ship capable of swiftly reaching orbital altitude to deliver a payload and return with minimal assistance. Though famed for its incredible speed, it came at a heavy fuel cost and the bomber was plagued with a short life expectancy. Despite this, many believed the Exoscar was simply too good to retire. Thus, the Federation never saw the need to develop a replacement and simply continued to upgrade and retrofit the old design.

### Super Aria (M) — `uaf_wing_m_superaria`

> The Super Aria was originally designed to be used in-atmosphere on worlds like Old Auroria. However, the Battle for Aurora necessitated desperate measures as the Federation had not yet developed a dedicated fighter capable of exo-atmospheric flight. Upgrades and conversion kits were hastily developed to enable the Super Aria to fulfill this role. Initially, the glass canopy was still present but was swiftly replaced with a protective casing to improve pilot survivability. Maneuvering thrusters were installed at key points to take better advantage of space’s nature as a vacuum. Despite this, many strike craft designs still resemble aircraft. This is out of a desire to maintain atmospheric capabilities, to save costs and as a consequence of deeply ingrained design philosophies across the Federation’s defense industry and military.

### Aria (M) — `uaf_wing_m_aria`

> An aging piece of Auroran engineering that remains in service despite predating the Battle of Auroria itself. This continued service is entirely attributable to its fairly simple design and ease of use. While the Federation now fields proper spacecraft for active combat, the Aria still sees action in back lines as training spacecraft and for patrol duties. Legend has it that if one masters the Aria, no creation of the Auroran people is beyond them.

### Forlorn (M) — `uaf_wing_m_forlorn`

> The Forlorn is the Federation’s mainstay heavy fighter. They are used when smaller fighter wings can no longer reliably handle the density of a battle and were developed as the result of a joint fighter program between Yuria and Anabelle. Though new pilots consider it sluggish and heavy, its pair of heavy chainguns and autocannons as well as its AMSSM point-defense missiles make it a force to be respected. It was the sole victor of the mainstay heavy fighter contract, thanks to its relatively cheap assembly and maintenance cost as well as ease of use, with experience gained from Super Aria.

### Rafflesya (MP) — `uaf_wing_m_rafflesya`

> Rafflesya is the largest strikecraft fielded by the Federation. Though it is often seen paired with the Isenoria class Aviation Battleship, it predates the latter’s existence, which was modified during its development stages to accommodate the former. Capable of both atmospheric flight and spaceflight, the approach of this monstrous bomber signals an encroaching vaporization at the hands of its dreaded arsenal of guns and ballistic missiles. Though mitigated by its drones and PD coverage, its primary weakness is its lumbering pace which makes it an easy target, one of the several reasons it remains a rarity on the battlefield. Protect it well, and it shall sweep away your foes.

### Rafflesya II(MP) — `uaf_wing_m_rafflesya_ii`

> Though certainly effective, the original Rafflesya’s singular configuration left some wanting an alternative, thus leading to the creation of the Rafflesya II. The drone bays and internal missile bays were removed to make room for the more powerful systems needed for the Concord System to function. This also permitted the installation of more power-hungry weapons in place of the ballistic ordnance found on the original. Missile tubes were mounted on the outer hull as a substitute for the original ballistic missiles. The result trades its Alpha Strike potential for greater sustained fire capabilities

### Taufan (NXP) — `uaf_ace_wing_taufan`

> The Taufan II (NXP) is a Ceyaen next-generation upgrade package for the only multirole heavy fighter with strategic capabilities. Combat data delivered by a certain Vice Admiral and her test flight squadron revealed several key weaknesses and flaws of the original design. In order to address the issues and lessen the logistical strain, the legendary Minibreve cruise missile was exchanged in favor of the lighter Microbreve missiles mounted on special hardpoints on the wings.
> 
> Although it no longer possesses enough firepower to destroy a ship by itself, it's still enough to deter ships and even completely annihilate enemy wings with unforgiving salvo of tactical microbreve anti-air missiles.

### Hyper Aria (YM) — `uaf_ace_wing_hyperaria`

> These fighters were derived from the aging Super Aria and heavily modified as part of an aviation project commissioned to rival the Forlorn. The airframe was reinforced with experimental materials and the engines were retrofitted with a reverse engineered power plant of Persean origin. This newfound flexibility permitted the installation of energized autocannons and the addition of more wing pylons. The reduced power limitations also enabled the installation of Royal Maneuvering Jets, enabling skilled pilots to perform exceptional maneuvers.
> 
> Such upgrades proved to be highly effective, particularly in the hands of a pilot that understands both themselves and the fighter they pilot, further cementing the Hyper Aria’s position as the ultimate air superiority fighter.
> 
> Though the Hyper Aria exceeded all expectations, political and economic pressure saw the project canned at the prototype testing phase, and the few existing fighters were left to gather dust until the Tilted Dagger Incident.

### Nekonyan MIX (FE) — `uaf_ace_wing_nekonyan_mix`

> A heavily modified Nekonyan craft whose alterations remain mostly classified. MIX is an acronym for Multi-dimensional Interceptor Experimental, a hypothetical upgrade package for the Nekonyan enabling a complete conversion into a fully automated stealth fighter. The new craft would be capable of rapidly traversing the battlefield with ease and striking decisively from unexpected angles.
> 
> Originally, a miniaturized Persean phase drive was to be installed and a Courtesan-class Neuko would serve as the pilot, a costly but necessary alternative as the risk proved to be too dangerous for a human pilot. Several daring experiments were conducted but the idea was eventually discarded as the Federation had a poor understanding of phase technologies at the time and was incapable of reproducing them. The adverse effects of P-space on AI was also discovered first-hand by the researchers who worked with the neuko pilots. 
> 
> Nevertheless, the remaining spacecraft that survived the experiments were given to an ace squadron and had their phase drive removed in exchange for external missile hardpoints made for brand new cluster kinetic cruise missiles.

### Super Forlorn (HB) — `uaf_ace_wing_forlorn_hb`

> Following the successful introduction of the Forlorn as the premier heavy fighter of the Federation, the latter quickly came to the dreadful realization that said fighter could barely keep up with many of the more advanced mass produced adversaries of the Persean Sector. The challenging demand for immediate modernization was accepted by a newcomer to the defense sector: High Beat Industries. A relatively small independent manufacturer specializing in avionics and electronics.
> 
>  Answering the demand for something packing a bigger punch while being able to shrug off incoming attacks, they transformed the craft from an armored fighter into an assault fighter capable of challenging significantly larger foes with its heavier armaments and missiles.
> 
> Regrettably, a prohibitive cost and a healthy dose of bureaucratic chaos led to limited deployment in the form of a single squadron. Ironic that the greatest adversary the project could not defeat came from within.

### Freesia-EX — `uaf_ace_wing_freesia_x`

> The Freesia-EX is an alternative air superiority fighter of Ceyaen design only recently built despite having long existed on paper. It inherits characteristics of past designs such as the Nekonyan and Super Aria and combines them to improve the strengths of both. Relying on heavy firepower and superior mobility to win fights while using its advanced control systems to keep enemies under constant pressure and unable to fight back. Despite being successful in its testing phases, the project was ultimately cancelled in favor of the Forlorn as the Federation’s mainstay heavy fighter. 
> 
> This fighter would have met the same fate as the Hyper Aria and other experimental projects had a wealthy benefactor not revived the project and overseen an exclusively limited production. Only those with the right connections can qualify to pilot these magnificent beasts.

