# Inari LaFayette: image prompts

Follows the quest files in [Inari_LaFayette/Quests](../../Brainstorming/Inari_LaFayette/Quests/README.md) and the mod file names in [ASSET-LIST.md](../../../../assets/ASSET-LIST.md). Conventions, sizes and the negative prompt are in the [README](README.md).

**Inari anchor tags** (the LoRA brings most of this; add them when it drifts): `uafInari, 1girl, fox girl, fox ears, fox tail, animal ear fluff, long hair, side braid, blonde hair, brown hair, red eyes, whisker markings, mature female`

**Her four looks over the story**

| Look | Add | LoRA weight |
|---|---|---|
| Bar officer (Low/Medium) | `military uniform, fur-trimmed coat, coat on shoulders, black gloves, black skirt, black thighhighs` | 0.85 |
| Downtrodden (Very Low) | `rumpled uniform, loose necktie, messy hair, tired eyes, dark circles` | 0.8 |
| Ruined (spiral) | `civilian clothes, worn clothes, cheap dress, smeared makeup, messy hair, empty eyes` | 0.65 |
| Governor / officer | `military uniform, buttoned jacket, epaulettes, neat hair, serious, confident` | 0.85 |

---

## Shared: House LaFayette emblem and the Brass Nameplate

#### House LaFayette crest · `icons/house_lafayette_emblem.png` (existing) · icon
LoRA: none, or `IL-uaf-generic-000150` @0.3
- **A:** `no humans, emblem, crest, heraldry, fox head silhouette with tall fox ears intertwined with an eight-pointed naval star, gold and deep red, laurel border, flat design, symmetrical, centered, black background, simple background`
- **B:** `no humans, insignia, stencil logo, fox ear silhouette merged with a star, single color white on dark navy, military stencil style, sharp edges, centered, simple background`
- **C:** `no humans, embossed brass seal, fox and star crest, engraved metal, slightly worn patina, circular border, top-down view, black background`

#### Brass Nameplate · cargo icon (NEW)
- **A:** `no humans, still life, small battered brass nameplate, torn wall bolts, engraved fox and star crest, engraved text plate, scratches, dented corner, warm light, black background, simple background, centered`
- **B:** `no humans, rectangular brass plaque lying on a desk of datapads, crest of a fox and a naval star, dust, dramatic lighting, close-up, dark background`

---

## 00 · Backstory (flashback, optional)

#### The young officer and her station · optional · 1280×800
LoRA: Inari @0.8, generic @0.4
- **A:** `uafInari, 1girl, solo, military uniform, neat hair, proud smile, standing at a large holographic table, hologram of a space station blueprint, orbital construction plans, planet in background through window, blue hologram light, cowboy shot, sci-fi office`
- **B:** `uafInari, 1girl, military uniform, coat on shoulders, standing at an observation window, looking up at an unfinished space station under construction above a blue planet, construction cranes, from behind, hopeful, wide shot`

---

## 01 · Exploring the abandoned station (Hem Fayette)

#### Stage 1 · Exterior, unfinished · `illustrations/hf_unfinished.png` (existing) · 1280×800
LoRA: `IL-uaf-wp-000150` @0.6 (`cymilky`)
- **A:** `cymilky, no humans, space, space station, unfinished construction, pristine pressurized cargo modules bolted to a bare skeletal truss, exposed girders, heavy docking clamps, no lights, blue ocean planet below, atmosphere glow, wide shot, cinematic`
- **B:** `cymilky, no humans, space, derelict half-built orbital station, asymmetrical, finished storage blocks next to bare scaffolding, faded fox emblem painted on docking bulkhead, sunlight rim lighting, planet horizon, dramatic`
- **C:** `no humans, sci-fi concept art, silhouette of an incomplete space station against a bright planet, reactor housing open to vacuum, construction frozen mid-weld, quiet, lonely, starfield`

#### Stage 2 · Transit concourse · `illustrations/hf_interior_1.png` (existing)
- **A:** `no humans, scenery, sci-fi interior, large empty transit concourse, flickering emergency strip lights, stacked structural panels, unopened crates, zero-g welding rigs tethered to rafters, stencilled "HEM FAYETTE" on bulkhead, fox crest on blast door, flashlight beam, dust motes, dim`
- **B:** `no humans, sci-fi corridor, immaculate but abandoned, flashlight beam hitting a stencilled fox and star emblem, tarps over machinery, cold blue light, eerie, one-point perspective`

#### Stage 3 · Cargo vaults · `illustrations/hf_vaults.png` (existing)
- **A:** `no humans, sci-fi warehouse, rows of climate-controlled storage bays, automated cargo rails, reinforced lockers, mostly empty, glass-walled foreman booth, a few pallets of metal ingots, crate of rations, brass nameplate on a desk, warm overhead lights`
- **B:** `no humans, huge storage hall inside a space station, deep perspective, cargo rails on ceiling, labeled crates, clean and new but deserted, amber lighting`

#### Stage 4 · Shuttle in the hangar · `illustrations/hf_shuttle_hangar.png` (existing)
LoRA: `IL-uaf-wp-000150` @0.5
- **A:** `cymilky, no humans, spacecraft, small military shuttle parked in a huge dim hangar, ramp half lowered, magnetic mooring clamps, amber diagnostic lights, painted fox emblem and dedication text on the deck beside landing gear, empty berths, wide shot`
- **B:** `no humans, sci-fi hangar, oversized empty bay for cruisers, single elegant shuttle near the control tower, cold light, scuffed deck paint, lonely`

#### Taking the shuttle (UAFS Wisteria) · `illustrations/hf_shuttle.png` (existing)
- **A:** `cymilky, no humans, spacecraft, elegant small military shuttle, white and lavender hull, wisteria flower decal, leaving a hangar bay, engine glow, planet in background`
- **B:** `cymilky, no humans, shuttle flying in orbit above a blue planet, half-built station behind it, sunlight glint`

#### Hangar after the shuttle is gone · `illustrations/hf_hangar.png` (existing)
- **A:** `no humans, sci-fi hangar, empty landing slip, faded fox emblem and dedication painted on the deck, tire scuffs, a single work light, dust`
- **B:** `no humans, vast empty hangar, open bay doors to space, planet below, quiet, wide shot`

#### Hem Fayette station sprite · map sprite (NEW)
LoRA: `IL-uaf-wp-000150` @0.5
- **A:** `no humans, top-down view, space station sprite, game asset, half-built station, long bare truss spine, cluster of pressurized vault modules at one end, docking arms, no lights, black background, simple background, centered`
- **B (finished version):** `no humans, top-down view, space station sprite, game asset, completed elegant orbital station, ring of habitat modules, docking arms, navy and white hull, gold trim, running lights, black background, centered`

---

## 02 · Bar Event 1: the first contract

#### The first meeting · `illustrations/inari_drunk_low.png` (existing) · 1280×800
LoRA: Inari @0.85, generic @0.3
- **A:** `uafInari, 1girl, solo, sitting in a corner booth, spaceport bar, neon lights, military uniform, half-unbuttoned jacket, fur-trimmed coat on shoulders, blush, drunk, seductive smile, leaning forward on table, empty crystal decanter, two glasses, stack of datapads, brass signet stamp on table, looking at viewer`
- **B:** `uafInari, 1girl, holding wine glass, flushed cheeks, half-closed eyes, teasing smile, elbow on table, cleavage, lounge, warm bokeh lights, sci-fi bar, upper body, looking at viewer`
- **C:** `uafInari, 1girl, sitting, crossed legs, black thighhighs, bar booth, beckoning, finger to lips, playful, dim purple neon, window with spaceport behind, cowboy shot`

#### Signing, the emblem reveal · `illustrations/inari_smirk.png` (existing)
- **A:** `uafInari, 1girl, smirk, one eye closed, wink, raising glass, pressing a brass signet stamp onto a document, close-up on hands and stamp, fox crest glowing in neon light, bar`
- **B:** `uafInari, 1girl, sly smile, holding up a contract chit with a gold wax seal, fox emblem, looking at viewer, upper body, bar lights`

#### Shuttle confrontation · optional (NEW)
- **A:** `uafInari, 1girl, angry, ears back, flattened ears, glaring at viewer, holding a datapad, standing, bar, military uniform, coat on shoulders, sober, sharp eyes, upper body`
- **B:** `uafInari, 1girl, pointing at viewer, frown, tail raised, bristling tail, datapad showing a shuttle schematic, dramatic lighting`

#### Shuttle returned (Outcome 1C) · optional
- **A:** `uafInari, 1girl, surprised, teary eyes, gentle smile, holding a small key fob, hands to chest, bar, soft light, upper body`
- **B:** `uafInari, 1girl, pressing a stack of credit chips into viewer's hand, pov, grateful smile, blush, ears perked, bar`

---

## 03 · The ruin spiral

#### Very Low portrait · `portraits/inari_sad_drunk.png` (existing) · 1024×1024
LoRA: Inari @0.8
- **A:** `uafInari, 1girl, portrait, upper body, sad, drunk, blush, droopy ears, messy hair, rumpled uniform, loose collar, holding a cheap glass, dark background`
- **B:** `uafInari, 1girl, portrait, tired eyes, dark circles, forced smile, ears down, coat slipping off shoulders, simple background`

#### Second-chance contract · `illustrations/inari_drunk_very_low.png` (existing)
- **A:** `uafInari, 1girl, sitting slumped at a bar counter, rumpled coat, cheap bottle, frayed smile, sliding a datapad across the counter, dim, grimy bar, rain on window, cowboy shot`
- **B:** `uafInari, 1girl, head resting on arm on table, looking up at viewer, drunk, messy hair, several empty shot glasses, harsh fluorescent light`

#### Glimpse 1: debt collectors · `illustrations/inari_sad.png` (existing)
LoRA: Inari @0.7
- **A:** `uafInari, 1girl, civilian clothes, plain worn coat, no uniform, sitting alone, sad, looking down, ears drooping, two men in suits standing over her table, debt collectors, back of heads, bar`
- **B:** `uafInari, 1girl, holding an eviction notice datapad, crying, quiet, rainy street outside a bar, neon reflections`

#### Glimpse 2: heirlooms sold · optional (NEW)
- **A:** `uafInari, 1girl, hollow eyes, empty expression, darkest corner of a bar, shabby clothes, bare ring finger, pawn ticket on table, cheap drink, shadows`
- **B:** `uafInari, 1girl, sitting on floor against a wall, hugging knees, tail wrapped around legs, empty bottle, dim alley light`

#### Glimpse 3 and ruined portrait · `illustrations/inari_breakdown.png`, `portraits/inari_ruined.png` (existing)
LoRA: Inari @0.65. Keep it implied.
- **A (portrait):** `uafInari, 1girl, portrait, smeared makeup, messy hair, tired, bruise on cheek, cheap revealing dress, bare shoulders, empty eyes, red neon light, dark background`
- **B (illustration):** `uafInari, 1girl, sitting at the end of a seedy bar counter, exhausted, smeared lipstick, cheap dress, coat gone, ears down, looking away, dark, red and purple neon, cinematic`
- **C (breakdown, "put me on your ship"):** `uafInari, 1girl, crying, tears, reaching toward viewer, cracked datapad on table, empty bottle, ears drooping, desperate, close-up`

#### Final Mercy · optional (NEW)
- **A:** `uafInari, 1girl, looking up at viewer, hand of viewer offered, pov hand, hesitant hope, tears, dim bar, warm light from the doorway`
- **B:** `uafInari, 1girl, wrapped in a spacer's jacket, walking up a ship boarding ramp, from behind, tail low, light at the top of the ramp`

#### Crew member (bosun talks about her) · `illustrations/inari_sleepy.png` (existing)
- **A:** `uafInari, 1girl, sleepy, yawning, crew coveralls, rolled sleeves, holding a mug, ship mess hall, crew in background, morning light, cozy`
- **B:** `uafInari, 1girl, asleep on crates in a cargo bay, blanket, tail curled around herself, peaceful, soft light`

---

## 04 · Contact tiers, the bar loop, the news

#### Low contact portrait · `portraits/inari_normal.png` (existing)
- **A:** `uafInari, 1girl, portrait, upper body, light smile, military uniform, fur-trimmed coat on shoulders, looking at viewer, simple background, dark blue background`
- **B:** `uafInari, 1girl, portrait, holding glass, slight blush, teasing smile, bar background blurred`

#### Medium/High contact portrait · `portraits/inari_feisty.png` (existing)
- **A:** `uafInari, 1girl, portrait, confident smirk, hand on hip, sober, sharp eyes, neat uniform, coat on shoulders, simple background`
- **B:** `uafInari, 1girl, portrait, grin, finger pointing at viewer, ears up, energetic, gold accents, dark background`

#### "John Starsector" banter · optional
- **A:** `uafInari, 1girl, laughing, hand over mouth, holding up a datapad showing a space station storage manifest, bar, amused`
- **B:** `uafInari, 1girl, chin on hand, raised eyebrow, incredulous smile, pointing upward toward the ceiling, bar`

#### Bar news display ("Fox 177013") · `placeholders/news_display.jpg` (NEW) · 1280×800
- **A:** `no humans, scenery, sci-fi bar interior, large wall-mounted holographic news screen, news ticker, anchor silhouette, fox crest on screen, patrons' silhouettes in foreground, neon, depth of field`
- **B:** `no humans, close-up of a holographic news display above a bar counter, scrolling headlines, breaking news banner, blue glow, bottles on shelves`
- **C:** `1other, faceless, crowd watching a big news screen in a spaceport bar, from behind, screen shows a fox-eared woman's official portrait`

---

## 05 · Upgrade Chain 1: the black-market gamble

#### 1A "No Customs, No Questions" · optional
- **A:** `uafInari, 1girl, sliding a burner datapad across a table, wink, finger to lips, shh, dark bar booth, contraband crates in background`
- **B:** `cymilky, no humans, small freighter running dark, lights off, slipping past a patrol cruiser, searchlight beams, space, tense`

#### 1B Pirate route · `illustrations/fleet_pirates.png` (existing)
LoRA: `IL-uaf-wp-000150` @0.6
- **A:** `cymilky, no humans, space, pirate fleet, mismatched rusty warships, patched hull plates, red markings, flying in formation, engine trails, asteroid field`
- **B:** `cymilky, no humans, space battle, pirate raiders attacking a convoy, explosions, beam weapons, debris`

#### Yue Shan, pirate fence · `portraits/pirate_broker.png` (existing)
- **A:** `1girl, solo, portrait, mature female, pirate, black hair, long hair, red eyeliner, gold earrings, fur collar coat, smoking pipe, sly smile, dark background`
- **B:** `1girl, portrait, mature female, fence, rings on fingers, counting chips, scar over eyebrow, smirk, black market backdrop`

#### Brant Okonkwo, the runner · `portraits/courier_thief.png` (existing)
- **A:** `1boy, solo, portrait, male focus, dark skin, short dreadlocks, spacer jacket, nervous grin, sweat, looking to the side, dark background`
- **B:** `1boy, portrait, male focus, pilot jacket, stubble, smirk, hands up, guilty, simple background`

#### Failure: UAF stockade · optional (NEW)
- **A:** `uafInari, 1girl, prison uniform, sitting on a bench in a holding cell, ears down, bars, cold light, looking at floor`
- **B:** `uafInari, 1girl, standing on a rainy spaceport street, civilian clothes, small bag, uniform gone, looking back at a prison gate`

#### Failure: stranded on Entiaris · optional (NEW)
- **A:** `uafInari, 1girl, sitting on a crate on a dusty mining colony street, worn clothes, dust storm, rusted structures, pirates in background`
- **B:** `uafInari, 1girl, standing at an impound fence, looking at a seized shuttle, civilian clothes, no luggage, dusty wind, despair`

---

## 06 · Upgrade Chain 2: back into Auroran politics

#### Commander Tamsin Rhee, quartermaster (2A) · `portraits/quartermaster.png` (existing)
- **A:** `1girl, portrait, mature female, androgynous, short hair, military uniform, rolled sleeves, clipboard, stern but kind, depot shelves background`
- **B:** `1girl, portrait, tall, quartermaster, epaulettes, crossed arms, half smile, simple background`

#### Mercenaries (2B briefing) · `illustrations/fleet_mercenaries.png` (existing)
- **A:** `cymilky, no humans, space, mercenary fleet, grey unmarked warships, sleek, in formation, blue engine glow, nebula`
- **B:** `cymilky, no humans, mercenary cruiser intercepting a courier ship, warning lights, tense standoff, starfield`

#### Captain Noa Kestrel, mercenary commander · `portraits/merc_captain.png` (existing)
- **A:** `1girl, portrait, mature female, mercenary, short silver hair, eyepatch, armored jacket, cocky grin, dark background`
- **B:** `1girl, portrait, pilot suit, headset, scar on cheek, cold eyes, simple background`

#### Count Zor Jac-Kal · `portraits/count_jackal.png` (existing)
- **A:** `1boy, portrait, male focus, old man, admiral, military uniform, many medals, cape, grey beard, cold eyes, arrogant, dark background`
- **B:** `1boy, portrait, male focus, nobleman, jackal-themed epaulettes, gold trim, holding a wine glass, sneer`

#### 2C ambush warning · `illustrations/fleet_interdiction.png` (existing)
- **A:** `cymilky, no humans, space, convoy of freighters, warships dropping out of hyperspace ahead, ambush, red alert, flares`
- **B:** `cymilky, no humans, tactical hologram of an interdiction line across a hyperspace lane, red markers, bridge console`

#### Chain 2 briefing (Commodore) · `illustrations/commodore_briefing_2.png` (existing)
- **A:** `1girl, mature female, commodore, military uniform, standing at a holographic star map, briefing room, pointing at a route, serious`
- **B:** `uafInari, 2girls, briefing, Inari in uniform beside a commodore at a holo table, determined`

#### First failure · reuses `inari_drunk_very_low`
- **A:** `uafInari, 1girl, slumped over cheap liquor, bitter smile, ears down, coins counted on table, bar`
- **B:** `uafInari, 1girl, staring at a datapad showing a cancelled contract, red stamp, chin on hand, ears flat, bar`

#### Officer / captain · `illustrations/inari_captain.png` (existing)
LoRA: Inari @0.85, generic @0.4
- **A:** `uafInari, 1girl, standing on a starship bridge, captain's chair, salute, ears perked, radiant smile, tears in eyes, military uniform, coat on shoulders, viewscreen with stars`
- **B:** `uafInari, 1girl, sitting in a captain's chair, crossed legs, confident smirk, command consoles, blue light, cowboy shot`

#### "Become mine" · `portraits/inari_yours.png`, `illustrations/inari_smirk.png` (existing)
- **A (portrait):** `uafInari, 1girl, portrait, deep blush, soft sultry smile, hand on chest, gentle eyes, tail wrapped around herself, warm light, dark background`
- **B (illustration):** `uafInari, 1girl, leaning against a ship cabin doorframe, coat off, blush, gentle smile, looking at viewer, porthole with stars, warm light`

---

## 07 · Upgrade Chain 3: the Entiaris governorship

#### Commodore Reika Vesna · `portraits/commodore.png` (existing)
- **A:** `1girl, portrait, mature female, tall, commodore, peaked cap, military uniform, cape, cold smile, medals, dark background`
- **B:** `1girl, portrait, short black hair, sharp jaw, epaulettes, arms crossed, stern, simple background`

#### Strike briefing / appointment · `illustrations/commodore_briefing_1.png` (existing)
- **A:** `1girl, mature female, commodore, admiralty office, handing a sealed recall order across a desk, flags, window to a planet`
- **B:** `briefing room, officers around a holographic planet, mining colony target, red markers, uniforms, from behind`

#### UAF task force · `illustrations/fleet_uaf_strike.png` (existing)
LoRA: `IL-uaf-wp-000150` @0.7
- **A:** `cymilky, no humans, space, battle fleet, white and navy warships, gold trim, in formation above a dusty brown planet, landing craft descending`
- **B:** `cymilky, no humans, orbital bombardment of planetary defenses, beam weapons, explosions on a planet surface, warships silhouetted`

#### Governor's bunker office · `placeholders/entiaris_office.jpg` (NEW) · 1280×800
LoRA: Inari @0.8, generic @0.3
- **A:** `uafInari, 1girl, sitting at a desk buried in paperwork and datapads, fortified concrete bunker office, reinforced blast window, mining colony outside, sober, glasses, tired smile, coffee mug, cowboy shot`
- **B:** `no humans, scenery, fortified administrative bunker office, desk piled with reports, maps of a mining colony on the wall, sandbags, dim lamp, rusted industrial view through slit window`
- **C:** `uafInari, 1girl, standing at a slit window, looking out over a dusty mining colony, holding a datapad, from behind, ears up, determined, governor`

#### Governor / officer portrait · `portraits/inari_officer.png` (existing)
- **A:** `uafInari, 1girl, portrait, neat military uniform, buttoned jacket, epaulettes, hair tied back, serious, confident, dark background`
- **B:** `uafInari, 1girl, portrait, glasses, holding a stylus, slight smile, office background blurred`

---

## 08 · Entiaris falls to pirates

#### Colony prison block · `placeholders/entiaris_prison.jpg` (NEW) · 1280×800
- **A:** `no humans, scenery, grim colony prison block, bare concrete cells, rusted bars, harsh overhead lights, pirate graffiti, puddles, corridor perspective`
- **B:** `uafInari, 1girl, prisoner, sitting in a cell, torn uniform, thinner, chained wrist, wry smile, ears down, pirate guard silhouette beyond bars`
- **C:** `no humans, industrial prison on a mining world, cell blocks on catwalks, pirates with rifles patrolling, red emergency light`

#### Prisoner portrait · `portraits/inari_prisoner.png` (existing)
- **A:** `uafInari, 1girl, portrait, torn uniform, dirty face, messy hair, defiant, wry smile, bars in background`
- **B:** `uafInari, 1girl, portrait, prison clothes, collar, tired eyes, ears back, dark background`

#### Grisk, the warden · `portraits/prison_warden.png` (existing)
- **A:** `1boy, portrait, male focus, fat man, pirate warden, bald, gold tooth, keys on belt, greedy grin, dark background`
- **B:** `1boy, portrait, male focus, scarred brute, cigar, sleeveless vest, prison background`

#### Rescue beats · optional
- **A (raid):** `uafInari, 1girl, stepping out of a broken cell, marines with flashlights, smoke, relief, wry smile`
- **B (bribe):** `uafInari, 1girl, curled inside an open cargo crate, peeking out, tail squashed, embarrassed, cargo bay`

---

## 09 · The player takes Entiaris

#### Visiting the former governor · reuses `entiaris_prison`
- **A:** `uafInari, 1girl, sitting upright in a cell, uniform jacket over shoulders, proud, cold glare, chin up, single lamp`
- **B:** `uafInari, 1girl, standing at cell bars, hands on bars, pleading eyes, ears back, torn uniform, guard light from the corridor`

#### Execution bulletin · reuses `news_display`

#### "Owner" (bought Entiaris) · optional
- **A:** `uafInari, 1girl, teasing smile, curtsy, holding a deed datapad, bunker office, playful bow`
- **B:** `uafInari, 1girl, sitting on the edge of a desk, crossed legs, finger under chin, sly smile, looking at viewer, office`

#### The Fox Pelt Mantle · `illustrations/inari_bad_end.png` (existing). Keep it non-graphic.
- **A:** `no humans, still life, luxurious fox fur mantle on a dress form, blonde and brown fur, a single braided ribbon, velvet display, dark room, spotlight, ominous`
- **B:** `no humans, ornate gift box opened on a throne-room table, fox fur mantle folded inside, royal guards' boots in background, cold light`

#### Fox pelt mantle cargo icon · `placeholders/icon_fox_pelt_mantle.png` (NEW)
- **A:** `no humans, icon, folded fox fur mantle, golden blonde fur, simple, centered, black background`
- **B:** `no humans, game item icon, fur stole, fox tail tip, soft lighting, simple background`

---

## 10 · Inari joins the player

Skill icons replace base-game placeholders: keep them flat, single motif, readable at small size.

#### "LaFayette Logistics" · `placeholders/skill_inari_logistics.png` (NEW)
- **A:** `no humans, icon, flat design, cargo crate with a fox ear silhouette, upward arrow, gold on dark blue, simple background, centered`
- **B:** `no humans, icon, gear and supply crate, fox and star crest, minimal, white lines on black background`

#### "Steady Hand" · `placeholders/skill_inari_steady_hand.png` (NEW)
- **A:** `no humans, icon, flat design, gloved hand holding a balanced scale, fox crest, gold on dark blue, centered`
- **B:** `no humans, icon, open hand over a small planet, calm, minimal, white lines on black background`

#### "Sultry Fox" · `placeholders/skill_sultry_fox.png` (NEW)
- **A:** `no humans, icon, flat design, fox tail curling around a heart, pink and gold, centered, dark background`
- **B:** `no humans, icon, fox face silhouette with a winking eye, lipstick red, minimal, black background`

#### Fleet Conversations "Passengers" · `placeholders/comms_passengers.png` (NEW)
LoRA: `IL-uaf-wp-000200` @0.6
- **A:** `1girl, portrait, mature female, civilian, travel coat, cabin passenger, holding a ticket, polite smile, ship corridor background`
- **B:** `multiple girls, 2girls, 1boy, portrait group, passengers in a starship lounge, luggage, window with stars`

#### Fleet Conversations "Administrators" · `placeholders/comms_admins.png` (NEW)
LoRA: `IL-uaf-wp-000200` @0.7
- **A:** `humanoid robot, mecha musume, cat ear headphones, 1girl, portrait, office uniform, glasses, holding tablet, colonial office, black background`
- **B:** `1girl, portrait, mature female, administrator, blazer, headset, holographic spreadsheet, calm, black background`

#### Fleet Conversations officers and crew · `portraits/comms_officers.png`, `portraits/comms_crew.png` (existing)
LoRA: `IL-uaf-wp-000200` @0.7
- **A (officers):** `humanoid robot, mecha musume, cat ear headphones, 1girl, portrait, military uniform, peaked cap, salute, black background`
- **B (crew):** `humanoid robot, mecha musume, cat ear headphones, 1girl, portrait, work coveralls, wrench, smile, black background`

---

## 11 · Charter of the Outer Veil (Limen Abyssi)

#### Dace Morrow, survey pilot · `portraits/survey_pilot.png` (existing)
- **A:** `1boy, portrait, male focus, survey pilot, flight jacket with patches, tired grin, holding beer, bar background`
- **B:** `1boy, portrait, male focus, headset around neck, sunburned, stubble, simple background`

#### Survey pilots complaining · optional · 1280×800
- **A:** `2boys, two pilots at a bar table, beers, one gesturing, hologram of a brown dwarf system above the table, casual, warm light`
- **B:** `2boys, flight jackets, slumped at a bar, tired, holding a claim beacon, star chart on a wall screen`

#### Nia's office on Vermilion · `placeholders/vermilion_court.jpg` (NEW) · 1280×800
LoRA: generic @0.4 (no Nia LoRA yet; use her UAF portrait as an IPAdapter reference if she should be in it)
- **A:** `no humans, scenery, elegant office on a space station, large window over a busy dock, navy and gold decor, carpet, desk with a charter document and seal, flags`
- **B:** `1girl, mature female, elegant liaison officer, formal dress uniform, seated behind a desk, reading a charter, signing with a fountain pen, window to a space station dock`
- **C (envoy meeting):** `uafInari, 2girls, Inari and an elegant woman shaking hands across a desk, station office, warm light, smiles`

#### The Permaisuri's audience hall · `placeholders/royal_audience.png` (NEW) · 1280×800
LoRA: `IL-uaf-aeria-000170` @0.8, generic @0.3
- **A:** `uafAeria, 1girl, queen, sitting on a throne, cape, fur trim, blue hair, long hair, blue eyes, military uniform, grand audience hall, banners, guards, holding a charter, regal`
- **B:** `no humans, scenery, grand throne room, white marble, navy and gold banners, tall windows with a blue planet sky, red carpet, royal guards in formation`
- **C:** `uafAeria, 1girl, standing, signing a scroll on a lectern, ceremonial, light through stained windows, cowboy shot`

#### Asteroid Field Cleanup · `placeholders/limen_abyssi.jpg` (NEW) · 1280×800
LoRA: `IL-uaf-wp-000150` @0.6
- **A:** `cymilky, no humans, space, salvage crews clearing an asteroid belt, tugs towing rocks, mining lasers, giant gas giant behind, dim brown dwarf star, work lights`
- **B:** `cymilky, no humans, construction drones installing a comm relay on an asteroid, gas giant rings, small sun`
- **C:** `no humans, space scenery, dim red-brown dwarf star, banded gas giant with dense asteroid clouds at its Lagrange points, salvage ships as specks`

#### Alexandra on Nur (envoy trip, deed endorsement) · optional (NEW)
LoRA: `IL-uaf-alexa-000120` @0.8
- **A:** `uafAlexa, uafInari, 2girls, mess hall, fresh bread, laughing, Alexandra waving her hand, Inari bowing apologetically, warm light`
- **B:** `uafAlexa, 1girl, portrait, red jacket, hair bun, hair stick, holding a box of pastries, smile`

#### Seeing Inari off at the docks · optional (NEW)
- **A:** `uafInari, 1girl, at the bottom of a ship ramp, carrying two suitcases and a garment bag, turning around, smile, wink, spaceport docks, crowd`
- **B:** `uafInari, 1girl, on tiptoes, kissing cheek, pov, blush, docks, tail up`

---

## 12 · Finishing Hem Fayette

#### Ilse Vantablack, creditors' envoy · `portraits/creditor_envoy.png` (existing)
- **A:** `1girl, portrait, mature female, black suit, black gloves, sleek black hair, pale, cold smile, datapad, dark background`
- **B:** `1girl, portrait, debt collector, monocle, high collar, ledger, emotionless, simple background`

#### Phase 1: Blueprints in the Dust · `illustrations/hf_interior_3.png` (existing)
- **A:** `uafInari, 1girl, kneeling in an empty concourse, projecting an old holographic station blueprint, dust, flashlight, fox crest on wall, nostalgic, gentle smile`
- **B:** `no humans, holographic plans of a trade station floating in a dusty hall, blue light, crates`

#### End of Phase 1: work crews · `placeholders/construction.jpg` (NEW) · 1280×800
LoRA: `IL-uaf-wp-000150` @0.5
- **A:** `cymilky, no humans, space, orbital construction, work crews in exosuits hauling materials up a station spine, gantries, welding sparks, blue planet below`
- **B:** `no humans, scenery, sci-fi construction yard inside a station, cranes moving steel beams, stacks of machinery and metal, floodlights`
- **C:** `cymilky, no humans, construction tugs and drones swarming a half-built station, scaffolding lit up, busy`

#### Ghosts of the Ledger: crest restored · `illustrations/hf_interior_2.png` (existing)
- **A:** `no humans, grand concourse, restored fox and star crest on the wall in gold, clean, lights on, banners, ceremonial`
- **B:** `uafInari, 1girl, standing before a large golden crest on a wall, from behind, hand on heart, tail swaying`

#### Countess Seraphine Jac-Kal · `portraits/countess_jackal.png` (existing)
- **A:** `1girl, portrait, mature female, noblewoman, elegant gown, jackal fur stole, cold smile, fan, jewels, dark background`
- **B:** `1girl, portrait, court lady, tiara, narrowed eyes, sneer, holding wine glass, simple background`

#### Jac-Kal smuggling convoy · `illustrations/fleet_convoy.png` (existing)
- **A:** `cymilky, no humans, space, convoy of freighters escorted by gunships, transponders off, nebula cover`
- **B:** `cymilky, no humans, armed freighters with noble crest decals, warp trails, dark`

#### The plaque ceremony and the finished station · `illustrations/hf_completed.png` (existing)
- **A:** `cymilky, no humans, space, completed elegant space station above a blue planet, all lights on, ships docking, gold and navy, triumphant`
- **B (partner):** `uafInari, 1girl, leaning head on shoulder, pov, unveiling a brass plaque, hangar deck, planet horizon through window, warm light, gentle smile`
- **C (administrator):** `uafInari, 1girl, standing on a balcony of a busy station concourse, banner with fox crest, laughing, confident, crowds below`
