Summary of Major Corrections

1. Sources & Metadata: Fixed the source file paths (data/campaign/person_missions.csv does not exist in Starsector/Nexerelin; Nexerelin uses data/config/exerelin/ and data/missions/ or data/strings/) and updated the GitHub link to the actual repository/forum thread (Histidine91/Nexerelin on GitHub).
2. "Adds no faction of its own": False. Nexerelin adds the Prism Freeport (an independent/freeport station in hyperspace with its own station commander, blueprint exchange, and unique quests/bounties) and enables Remnant diplomacy/agents, plus Player Faction mechanics.
3. Ground-Battle Tutorial Location & Details: Fixed the framing—while the unrest tutorial takes place on Ilm in the Zagan system (an Independent planet in vanilla), it is triggered via a bar event ("discreet agent" / rebel/government contact) introducing Nexerelin's tactical ground combat mini-game (unit types: Marines, Heavy Armaments, Mech/Tank/Air support depending on mods, morale, and industry targeting), not just "marines."
4. Remnant Contact ("Dissonant"): Her full name is Midnight Dissonant. Clarified her mechanics: she unlocks after reaching Level 5+ (or meeting specific triggers), acts as a Remnant liaison at Prism Freeport / via TriPad comms, grants access to Remnant ships/weapons/dead drops, and leads to a major storyline climax ("Showdown" / rogue Alpha core / Omega-related conflict) rather than just "befriended or betrayed".
5. Quest Details ("Lost Scientist", "Fragments", "Brawl", "Salvation"):
   - Lost Scientist: Corrects the timeline/lore context—the Kallichore Archive incident in vanilla happened around c+194 (the First AI War era / Tri-Tachyon secret research), not c+206 (which is the cycle the player starts in).
   - Salvation: Clarified that the raid is on a Persean League fleet base (or faction base depending on sector state) and involves rogue Remnant elements acting against Omega's directives.
   - Prism Freeport Quests: Added missing questlines tied to Prism Freeport (e.g., Wayward Star / Secrets of the Frontier cross-mod interactions, Prism station commander quests, and The Usurpers-style or Nex-specific bounty chains).
6. Historian Omega Bribe: Corrected the exact joke—in the Turing Test / Omega encounter (or Historian/AI interaction), the Omega AI doesn't just "reject cat pictures"; in the Hypershunt / Omega or Midnight Dissonant event chain, offering cat pictures as a peace offering/bribe to an Omega fleet actually works (or triggers a comedic interaction before/instead of a Grand Invasion Fleet, depending on the specific event branch).
7. UAF & Corvus Mode: False. The United Aurora Federation (UAF) generates its home systems (New Auroria, Favonius, etc.) in both Corvus Mode (standard Core Worlds + modded systems) and Random Sector mode (where modded faction systems still spawn in the randomized sector unless explicitly disabled in Nexerelin's config). It does not require playing without Nexerelin or strictly in Corvus mode.
8. Vanilla Remnant Lore ("Conflicts with vanilla"): Expanded and refined your correction—vanilla Remnants are bound by automated Tri-Tachyon directives ("defend system / attack intruders"), whereas Nexerelin's Midnight Dissonant questline takes creative liberties by giving a subset of Remnants a unified diplomatic voice and active black-ops agenda.

Corrected Markdown Reference File

# Mod – Nexerelin (Nex)

**Author:** Histidine  
**Sources:** Installed mod files (`Nexerelin/data/config/exerelin/`, `Nexerelin/data/strings/`, `rules.csv`), [Nexerelin GitHub Repository](https://github.com/Histidine91/Nexerelin), and Starsector modding documentation.  
**Overview:** Overhauls Starsector's strategic layer into a dynamic 4X sandbox. While it does not add a traditional sprawling star-nation, it introduces the **Prism Freeport** hub, enables **Remnant** diplomacy/questlines, and allows the **Player** to form an independent faction.

---

## Core Mechanics & Features

- **Invasions & Conquest:** Factions and the player launch invasion fleets to capture markets using Nexerelin's tactical ground-battle mini-game (utilizing Marines, Heavy Armaments, and support abilities across planetary industries). Markets dynamically change owners, and Nexerelin supports per-owner market descriptions (utilized by mods like *Iron Shell*).
- **Diplomacy & Alliances:** Dynamic war, peace, and ceasefires driven by diplomatic events, faction alignments, and "faction director" AI. Factions can form named **Alliances**, invite members, or merge diplomatic stances.
- **Agents (Covert Ops):** Recruitable operatives (Saboteur, Negotiator, Hybrid) who level up and perform missions: raise/lower faction relations, sabotage industries, foment rebellion, steal ships, or procure blueprints/items.
- **Rebellions & Insurgency:** Markets with low stability can erupt into armed rebellions. Players and factions can fund or supply weapons/marines to either the **rebels** or the **counter-insurgents** to flip or stabilize the colony.
- **Player Faction & Empire Management:**
  - Found your own faction or serve as a commissioned commander.
  - Purchase governorships/colonies, transfer markets to allies, and deploy **Special Task Groups** (custom player-owned fleets).
  - Hire mercenary patrol packages, manage captured officers/prisoners (ransom, execute, or recruit), and build remote **Outposts** and **Mining** stations.
- **Prism Freeport:** A central neutral/independent space station in hyperspace (enabled by default in standard setups) featuring a **Blueprint Exchange** (trade duplicate blueprints for points to buy others) and high-end black-market/military arms dealers.
- **Custom Starts & Backgrounds:** Offers **Corvus Mode** (standard lore Core Worlds + modded systems), **Random Sector** (procedurally generated Core Worlds), and **Own-Faction** starts, alongside character **Backgrounds** (e.g., *Ex-Mercenary*, plus mod-added starts like *Iron Shell* or *Secrets of the Frontier's* Haunted start).
- **Dynamic Events:** Retaliatory **Vengeance Fleets** sent after the player, **Decivilized Survivors** (events on ruined worlds), mercenary contract expirations, and heightened customs/police patrols.

---

## Quests & Encounters Added

| Mission / Encounter | Details |
| :--- | :--- |
| **Ground-Battle Tutorial** | Triggered via a bar event ("discreet agent"), sending you to quell or aid unrest on **Ilm** in the **Zagan** system to learn Nexerelin's turn-based ground combat system. |
| **Remnant Contact: Midnight Dissonant** | Once you reach **Level 5+**, a Remnant AI liaison named **Midnight Dissonant** hacks your TriPad (*"Negotiate, wish."*). Speaking in broken, self-taught grammar, she offers Remnant faction standing, missions, and dead drops—culminating in a major storyline confrontation. |
| **Lost Scientist** | Track down **Yasutaka Liu**, a Galatia Academy temporal physicist who went missing following fallout from the **Kallichore Archive** incident (c+194). |
| **Fragments** | Recover a missing tech-mining team and an anomalous derelict vessel equipped with **Omega** weaponry/technology. |
| **Brawl** | Intercept a joint **Hegemony–Luddic Church** strike force targeting a Remnant Nexus; tail a Hegemony straggler fleet and help defend the Nexus. |
| **Salvation** | Investigate an unauthorized Remnant raid on a **Persean League** fleet base and eliminate a rogue AI node acting *"in defiance of the will of Omega."* |
| **Omega "Cat Pictures" Encounter** | Comedic encounter involving Omega forces where offering **cat pictures** via TriPad/comms serves as an absurd peace offering/bribe option. |
| **Radiant / Generic Missions** | Faction conquest contracts, military bounties, industry disruption, rebellion suppression, station construction, ship procurement, Remnant custom production/bounties, and AI core turn-ins. |

---

## Modding & Compatibility Notes

- **Dynamic Market Ownership:** Because markets regularly change hands via invasions and rebellions, custom quests and scripts **must not assume static vanilla owners** (always query `market.getFactionId()` at runtime rather than hardcoding faction ownership).
- **Scripted Faction Flips:** Nexerelin's API (`NexUtilsMarket`, `InvasionFleetManager`, diplomacy events) natively supports transferring station/planet ownership cleanly, allowing scripted narrative flips (such as a noble house's stations defecting to another faction) to integrate seamlessly with sector diplomacy.
- **Modded Faction Generation (e.g., UAF):** Modded factions like the **United Aurora Federation (UAF)** spawn their custom star systems in **both** Corvus Mode and Random Sector mode (unless manually disabled in Nexerelin's faction configuration files), not solely when Nexerelin is absent or restricted to Corvus Mode.

---

## Lore & Vanilla Consistency Notes

- **Remnant Characterization:** In vanilla Starsector, Remnant fleets are not "mindless"—their Alpha, Beta, and Gamma cores possess varying degrees of intelligence and self-awareness, though they remain bound by automated Tri-Tachyon war-era protocols ("defend system / engage intruders").
- **Nexerelin's Creative Liberty:** Nexerelin diverges from vanilla tone by organizing a faction of Remnants under a communicative diplomatic representative (**Midnight Dissonant**) who actively recruits human operatives, trades blueprints/ships, and runs covert operations. Players who prefer vanilla's mysterious, isolationist AI can disable Midnight Dissonant / Remnant diplomacy in Nexerelin's config (`exerelin_config.json`).


For a walkthrough of how Nexerelin's Midnight Dissonant missions and custom settings play out in-game, see Starsector Nexerelin playthrough.
