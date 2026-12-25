# Fleet designs

Prebuilt enemy fleets for the quests. Each file is one fleet, in a folder named after the faction's id:

`hegemony/75dp - carrier - aggressive.json`

| Part of the name | Values |
|---|---|
| Size in deployment points (DP) | 15, 30, 45, 75, 120, 195 |
| Type | mixed, battleship line, scout, carrier, assault |
| Behaviour | reckless, aggressive, standard, timid |

## A file

```
{
  "dp": 45,
  "ships": [
    {"variant": "onslaught_Elite",       "count": 1},  # Onslaught, 40 DP each
    {"variant": "wolf_hegemony_Assault", "count": 1}   # Wolf (H), 5 DP each
  ],
  "officers": {"type": "human", "count": 2, "averageLevel": 4},
  "averageSMods": 0.5,
  "averageDMods": 1
}
```

- **dp** is a note for you. The mod goes by the size in the file name.
- **ships** are variant ids, the names of the game's `.variant` files. The first ship is the flagship. Text after `#` is a comment.
- **officers**
  - `type`: `human`, `ai_core` (gamma, beta or alpha by level) or `neuko_core` (Courtesan, Princess or Crown Princess).
  - `count`: officers go to the ships in the order of the file. Ships without one fight by the faction's own doctrine.
  - `averageLevel`: single officers are up to one or two levels above or below it, the commander highest. AI cores only come in levels 3, 5 and 7, so for them it is approximate.
  - Behaviour comes from the file name: reckless, aggressive, steady (for standard) or timid.
- **averageSMods** builds that many of a ship's own hullmods in, the dearest first, and spends the freed points on vents and capacitors. At most 3 per ship.
- **averageDMods** adds random d-mods, at most 5 per ship.

The averages are met over the whole fleet: 0.5 with four ships gives two ships one each.

## Changing fleets

Edit, copy or delete files as you like. If a file is missing, the mod takes the closest one: the same size and type with another behaviour, then another size, then a mixed fleet. A size, type or behaviour that is not in the table also has to be added to `src/uafss/fleets/FleetLibrary.java`.

Check your changes against the installed game with `python tools/check_fleets.py`, from the mod folder. It reports unknown variants, names the mod can't find and fleets far from their size. `--write` corrects the `dp` lines.

In the game, `ss_fleet hegemony, carrier, aggressive, 75` (Console Commands) spawns that fleet next to you, hostile, and lists what is in it.

## In quest code

```java
CampaignFleetAPI f = FleetLibrary.createForPlayer(Factions.PIRATES, FleetLibrary.CARRIER, FleetLibrary.AGGRESSIVE, 1f, "Varga's Crew");
```

This adds up the DP of the player's combat ships (no civilian or mothballed ones), multiplies it by the strength (here 1) and picks the closest size. Above 195 it stays at 195. `FleetLibrary.create` takes a fixed size instead.

## About these first versions

They were generated from the installed game (0.98.5a-RC9) and UAF 0.8.5b as a starting point. They have not been fought yet.

- Reckless and aggressive fleets use the close-range variants, timid ones the support and escort variants. The ships themselves are often the same.
- No battleship fits 15 or 30 DP, so the smallest battleship lines are built around the heaviest cruiser or destroyer that does.
- Tri-Tachyon's only carrier is the Astral, and the Diktat and the Lion's Guard only have the Gemini. Drovers and Herons fill in.
- There are no derelict carriers, so `derelict` has no carrier files.
- `uaf_mimic` holds the hostile copies of UAF fleets. The one-of-a-kind royal ships are not used anywhere.
