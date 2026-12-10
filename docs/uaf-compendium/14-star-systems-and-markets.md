# Star systems, planets, stations and markets

**How this was collected.** UAF builds its systems in Java code (`jars/UAF.jar`, classes `data/scripts/world/{Auroria,Caeli,Stjarna,Tarandi,Xenenhu}`), not in data files. The jar was not decompiled. The current layout was read from the user's save `save_KuroHild_6457902711960643579` **[SAVE]**. Descriptions are verbatim from `data/strings/descriptions.csv` **[GF]**. Industry lists come from a rough parse of the save and may be incomplete.

## Systems over time

| System | Status in installed v0.8.5 | Evidence |
|---|---|---|
| **Aoi** (blue giant, background `hoshi.jpg`) | Present. The UAF home system | [SAVE] at about (−32355, −43190). `starmap.json` lists `uaf_aoi` at (−28400, −40000) [GF] |
| **Caeli** (orange star) | Present. Holds Nur, Favonius and the Fates planets | [SAVE] at about (−36625, −44030) |
| **Stjarna** | Not in the save | Still in `starmap.json` at (−35400, −41000) [GF]. The 0.8 news says “Stjarna removed” [WEB-P3]. Ids `uaf_stjarna_nur` and `uaf_stjarna_namnlos` survive in Caeli. The [WEB-R1] guide (2024-04) still has Nia rep 50 unlocking Stjarna |
| **Tarandi**, **Xenenhu** | Class names in the jar only; not in the save | [GF jar listing]. Content unknown |
| **Aoi-Ayama** | Name from the in-mod changelog | 0.9.1.a (2020-09-05): “added Aoi-Ayama system and UAF faction” [GF update_log_new.txt] |
| “Red System” | Planned pirate system | 0.8 dev news [WEB-P3] |

## Aoi system entities [SAVE]

| Entity | id | Notes |
|---|---|---|
| New Aurora | `uaf_new_auroria` | Capital planet. Also spelled “New Auroria”. Market `uaf_eva_station_market` |
| Lunamun | — | New Aurora's moon. Market `uaf_lunamun_market` |
| EVA-01 Star Fortress | `uaf_eva_station` | |
| Vermilion Station | `uaf_station_vermilion` | Aurora Diplomatic Bureau (Nia). Spelled “Vermillion” in descriptions.csv |
| Nova Drive Yards | — | System assignment from the market location; looks like Aoi. Became the new base in 0.8 [WEB-P3] |
| Entiaris | `uaf_ryoko` | Pirate-held former UAF colony |
| Kana | `uaf_ayama_gas_giant` | Gas giant; description id `uaf_ayama_gas` |
| Ayama | `uaf_ayama` | |
| Lanun Listening Post | — | Tilted Dagger part 3 (Luddic Path cell) |
| Decommissioned Space Habitat | — | Domain-era O'Neill-style station |
| “Null” | `uaf_solvernia_fleet_remnant` | Solvernia fleet remnant |
| Domain comm relay; Inner Aoi and Aoi fringe jump-points | — | |

Entiaris, Kana, Ayama and Lanun were placed in Aoi by an approximate parse of the save.

## Caeli system entities [SAVE]

| Entity | id | Notes |
|---|---|---|
| Favonius | — | First UAF colony; tourism world |
| Favonius Side Station | `uaf_favonius_station` | Direct access to the planet without it is illegal [GF] |
| Favonius Tourist War Memorial | — | Plus a memorial debris field; donate 10 supplies [GF-rules] |
| Nur | `uaf_stjarna_nur` | Industrial base (the id still says Stjarna) |
| Nur Processing Plant | — | Alexandra |
| Lachesis | — | |
| Clotho | — | Tri-Tachyon mining world |
| Ganchab Listening Post | `uaf_clotho_station` | Tri-Tachyon |
| Atropos | `uaf_stjarna_namnlos` | Ice source for Los Scrapyard |
| Los Scrapyard | `uaf_namnlos_station` | Los Scrappers pirates. Moved in 0.8 [WEB-P3] |
| Flashpoint Corridor | — | Debris field; ghost UAFS Mamiya (Lingering Echoes) |
| Sensor and nav arrays; Inner Caeli and Caeli fringe jump-points; Auroran crates | — | |

## Markets [SAVE]

| Market id | Name | Owner | Size | Industries (approximate) |
|---|---|---|---|---|
| `uaf_eva_station_market` | New Aurora | uaf | 6 | population, megaport, farming, lightindustry, mining, starfortress, heavybatteries; tag `uaf_november` |
| `uaf_lunamun_market` | Lunamun | uaf | 5 | population, megaport, starfortress, heavybatteries, highcommand, refining, mining; tag `uaf_automata` |
| `uaf_nova_drive_yards_market` | Nova Drive Yards | uaf | 4 | population, spaceport, waystation, patrolhq, starfortress_mid, heavybatteries, orbitalworks, fuelprod |
| `uaf_favonius_station_market` | Favonius | uaf | 4 | none captured |
| `uaf_nur_station_market` | Nur | uaf | 4 | population, mining, megaport, waystation, militarybase, heavybatteries, battlestation |
| `uaf_clotho_station_market` | Ganchab Listening Post | tritachyon | 2 | commerce, patrolhq, … |
| `uaf_namnlos_station_market` | Los Scrapyard | pirates | 3 | heavyindustry, aquaculture, … |
| `uaf_ryoko_market` | Entiaris | pirates | 4 | militarybase, refining, … |
| `uaf_decom_space_habitat_market` | Decommissioned Space Habitat | neutral | 0 | — |

The mod's own industries, conditions and colony items are in [10-items-commodities-industries.md](10-items-commodities-industries.md).

## Planned or changed layout (0.8 developer news, 2024-06-09) [WEB-P3]

- Aoi and New Aurora nerfed.
- New pirate “Red System”.
- Nova Drive Yards becomes the new base; the Favonius base is removed.
- Los Scrapyard moved; Nur now orbits Caeli; Stjarna removed.
- A “Quality of Life Gate”.

Compare with older sources. The 0.75-era forum OP [WEB-F0] describes the gate as guarded. Current descriptions say the dimensional gate abruptly closed and the Aurorans are stranded.

## Verbatim location descriptions [GF descriptions.csv]

### `uaf_auroria_planet`

**text1:** The United Auroran Federation’s home away from home. The Federation was originally supposed to establish its Persean foothold on Favonius. However, the abrupt closure of the dimensional gate left them stranded, and the relatively small land masses of Favonius proved to be limiting for sustainability for the fleet. Thankfully, a Straffia drone had come across a habitable world almost identical to Aurora in a nearby solar system. The Federation would opt to settle here, christening the planet New Aurora. While a bit lacking creative naming, the Federation has nevertheless transformed the planet into the spitting image of its namesake. Its distance from the core worlds means it is largely untouched by the chaotic power struggles of Persean natives, meaning security details have largely only needed to contend with Pathers, pirates, and the occasional AI menace. With no major threats, the population has exploded in recent years thanks to a massive influx of refugees from the core worlds in hopes of better living conditions. The increase in manpower has allowed for the construction of skyscrapers, and most recently, the Monarch Complex, the Federation’s seat of power and home to the Permaisuri within the Persean Sector. All of which are under the watchful eye of the Permaisuri's own Royal November Fleet.

### `uaf_lunamun_planet`

**text1:** New Aurora’s sole moon. Despite its small size, Lunamun is of vital strategic importance. A large portion of the Federation’s vital infrastructure is spaced out in underground facilities, including, but not limited to: hidden hangar facilities for secure and safe launch of smaller ships of the Federation, the heart of the Neuko hivemind, and the long-range deep space intelligence network. Above the surface, the moon also hosts the Federation’s orbital shipyards and functions as the primary staging points for fleets both from New Aurora and Lunamun itself. Only a handful of facilities remain exposed on the surface, and even then, most reside in lunar craters, with the natural shielding of the crater walls allowing for focused shielding against attacks from above.

### `uaf_ryoko_planet`

**text1:** Entiaris was one of the first attempted colonies of the United Auroran Federation. In need of raw materials needed to kickstart their manufacturing infrastructure after the closure of the dimensional gate, the UAF set up a mining outpost on the planet. Unfortunately, the Federation’s dire lack of manpower led to a catastrophe resulting in the loss of the colony. For starters, the lack of personnel needed to vet the tide of refugees meant a large number of the core worlds’ unsavory characters were able to infiltrate the colony. Additionally, a divide was forming between the refugees and the Federation, as only Federation officers were left in charge, and refugees were left in conditions not much better than what they fled. Eventually, backed by the pirates of Kanta, the miners revolted, and without the personnel to control the riots, the UAF was forced to abandon the colony. Pirates were more than happy to take over the abandoned outpost, becoming the headquarters of the pirates operating within Federation space, digging in. Kanta’s support made it virtually impossible for the still undermanned Federation to eradicate them entirely. The UAF would instead move its mining industry to Nur, using the lessons learned from Entiaris to avoid yet another collapse of authority.

### `uaf_abandoned_decom_space_habitat`

**text1:** A Domain-era space station loosely resembling a centuries-outdated O'Neill cylinder design, abandoned long before the UAF's arrival to the Sector. It was deemed irreparable by many, but someone determined enough could take advantage of its vast storage potential.

### `uaf_eva`

**text1:** An enormous space station which can host shipyards, habitats, factories, or large stockpiles of weapons and supplies. These platforms allow humanity to project military and industrial power throughout known space.

### `uaf_wreck_desc`

**text1:** A wreckage and remains of an Auroran fleet, it wails a corrupted emergency beacon again and again.

### `uaf_favonius_planet`

**text1:** Following their arrival in the Persean Sector, Favonius was one of the first planets the United Auroran Federation stumbled upon, and the first colony to be set up. An extreme stroke of luck, as the planet was almost a perfect paradise. The near permanent summer and the tropical weather made a relaxing environment for anyone after a long voyage. However, as a water planet, there was not a lot of buildable land as virtually all of it were islands of varying sizes., and the water got significantly deeper the further from shore you went, meaning that underwater facilities were out of the question. Thankfully, the nearby system had a habitable planet with much larger land masses as well, which would become New Aurora. With the need to establish a permanent base for the fleet out of the way, the Federation decided that they could use Favonius as a recreational facility for their tired troops, and potentially make money off of any visitiors.

### `uaf_favonius_station`

**text1:** A station for directly managing the Favonius, also a place to park spaceships while visiting the world. Direct access to Favonius bypassing this station is illegal.

### `uaf_ayama_gas`

**text1:** Primarily composed of hydrogen and helium gases. The temperature and pressure at the core are extreme, but not enough to sustain the deuterium fusion that would turn the planet into a brown dwarf star. This particular giant has several compounds used in the production of drugs. This was found out completely by accident when a pirate freighter flew a little too close to the atmosphere after skirmishes with Auroran authorities severely damaged its engines. The byproduct of the biological matter mixing with the composition of the gas is what produced the requisite materials for drug synthesis. A single person is hardly enough to produce anything, so the pirates usually capture a large number of prisoners. Roughly around 10,000 are sacrificed in mass rituals to permeate the atmosphere with drugs.

### `uaf_favonius_tourist_war_memorial`

**text1:** Favonius, being the heart of UAF civilian industry and an almost perfect habitable planet, was envied by all factions. As a result, all major players in the Sector had a vested interest in acquiring it for their faction. However, clashes between “diplomats” and “envoys” eventually spiraled out of control, and Favonian space was swallowed in turmoil as fleets battled it out for seats at the negotiation table with the UAF. Collateral damage to the planet finally caused the UAF to step in and cease all diplomatic communications with outsiders, and the relatively lightly armed cruise ship fleets were scattered by the Federation navy. While the space above has long since been cleared, the debris from what is now called the Tourism War can still be found in the oceans of Favonius. The names etched into the memorial here belong to the people who helped clean up and rebuild in the aftermath.

### `uaf_crate`

**text1:** A cache of supplies, equipment and other logistical materials, drifting aimlessly and waiting for its eventual recovery. Signals emitted confirm it belonged to UAF.

### `uaf_crate_base`

**text1:** A cache of supplies, equipment and other logistical materials, drifting aimlessly and waiting for its eventual recovery. Signals emitted confirm it belonged to UAF.

### `uaf_vermillion`

**text1:** Vermillion Station, while managed and built by the UAF, is a neutral zone. All ships on official business to New Aurora must first visit to register here. While nothing stops vessels from traveling straight to New Aurora, without the permits issued here, business is largely restricted to purely civilian trade markets. Most people visiting the system will inevitably end up at Vermillion, due to its close proximity to the system’s inner hyperspace jump point. As the gateway into Auroran territory, Vermillion is perhaps the most familiar locale in the system, being closer to your standard Persean Sector station than the tidiness of most Auroran ones.

### `uaf_nur`

**text1:** The industrial base of the United Auroran Federation, Nur supplies a vast majority of the raw material for the UAF. Having lost the colony at Entiaris, the Federation needed to re-establish its mining industry in order to keep its shipyards operational. With trust already damaged with the refugees from the core worlds, and the personnel shortage still in effect, the Federation would take a different approach for policing the new colony: hiring mercenaries. Initially, they were reluctant to trust independent contractors with security, especially those who worked for the highest bidder.  Despite this, it was more important to restart mining before material deficiencies began to hamper the fleets. As a result, Federation high command decided to employ personnel well versed in back alley dealings and underworld treaties in order to control them. This also helped smooth out some piracy issues, as black market dealing would be overlooked, so long as no trouble was made. While these policies did help revitalize the mining industry, Nur has become a sort of black sheep within the Federation as a result of these "sanctioned" dealings.

### `uaf_nova_drive_yards`

**text1:** The Nova Drive Yards are some of the largest orbital facilities built in recent history. Built to produce the massive super-capitals of the United Auroran Federation, the primary station dwarfs most orbital fortresses. It had been considered to solely use the Cherry Vanguard to supply and maintain the fleet. As large as it was, the Cherry Vanguard could not carry enough material and personnel to support itself and Solvernia for a long period of time. The UAF decided to deploy the Nova Drive Yards on the other side of the gate, which helped alleviate a multitude of issues. First and foremost was the maintenance of the Expeditionary Fleet’s guardian Solvernia. Second, to function as a mobile base for the Expeditionary Fleet while exploring the Persean Sector. And finally, after extensive renovation of the primary station, an impressive orbital defense platform for the initial stages of the expedition and colonization beyond the gate until permanent, dedicated facilities could be set up.

### `uaf_ganchab_station`

**text1:** The Ganchab Listening Post originated as the Federation’s independent hub with fueling operations planned as a secondary function before the construction of Vermilion Station rendered the partially-finished station redundant. To cover the cost and funding other more pressing constructions, the station was eventually put on sale for interested parties, with the Tri-Tachyon Corporation showing the most interest due to the Neuko technology and rumors of defected Tri-Tachyon scientists. Through a series of negotiations and aggressive bidding, the corporation managed to gain complete control of the station and established an intelligence post close to Federation. The corporation hopes to keep an eye on the Federation’s technological developments and economic developments through the post, fearing that it could be a business rival in the future. However, the Tri-Tachyon’s board of directors was keener on using the station more than just a spying station. The original cover of it being a mere company branch is thus taken literally, expanding into a more profitable trade, research and smuggling station.

### `uaf_los_scrapyard_station`

**text1:** Los Scrapyard is dominated by a group of pirates called the Los Scrappers, salvagers turned pirates after being backstabbed by one too many clients. Taking out slights and transgressions on corporate traders was only natural. After attempts by various interest groups to assert influence on the scrapyard through subterfuge and assassination, the rest of the sector, save for Kanta's clan, earned a black mark from the scrapyard's inhabitants. The Auroran supply ships are an all too tempting prize, whipping the pirates into a frenzy. Scrappers are filled with wonder, fantasizing about what exotic goods the Aurorans have, and they are all too eager to venture into Auroran space to find out for themselves.

### `uaf_clotho_planet`

**text1:** Clotho serves as a convenient resource point for the Tri-Tachyon Corporation based in Ganchab, with mining operations occasionally undertaken to supplement the incomes. At least on paper. It is not uncommon to see armed ships marked with Tri-Tachyon emblems linger around the surface, longer than necessary for a minor mining operation. The unusual cautiousness leads to some speculation of Tri-Tacyhon secret bases and research facilities being constructed underneath Clotho’s icy surface. Tri-Tachyon themselves publicly denied these rumors, though no one can verify whether the corporation is just mining peacefully or doing more than just preventing unwanted guests in the area.

### `uaf_atropos_planet`

**text1:** The ice from Atropos is the most direct water source for Los Scrapyard. It is common to see ice merchants take their ships down with a handful of crews to harvest ice blocks to sell as water, sometimes melting them via the heat of their own engines. Though ice harvesting can be a lucrative career, water cartels on Los Scrapyard are said to be very territorial of the softest ice fields. Expect lethal consequences when found harvesting in a cartel's territory without permission.

### `uaf_lanun_station`

**text1:** Lanun Listening Post has had various roles over the years. Mining station. Waystation. Hegemony Listening Post. When the Hegemony military abandoned this place, Ludd's message thrived in the squalor. It didn't take long for many on Lanun to adopt the Luddic Path's ways, their newfound faith helping them cope with their destitute lifestyle. Lanun is no friend to Aurorans. Children here are taught to throw garbage or feces at images of Neukos. A common story is that the cold metal witches will arrive wordlessly to whisk souls away. Whether this is based on any true story is unknown. The people of Lanun, however, believe it to be all too real.
