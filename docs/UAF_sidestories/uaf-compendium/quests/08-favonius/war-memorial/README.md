# Favonius: affiliate program and war memorial: Tourism war memorial

_[Favonius: affiliate program and war memorial](../README.md) · [All quest lines](../../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

_Node names drop the shared prefix `UAFTouristWarMemorial` (so `UAFTouristWarMemorialXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["OpenDialog"]
  n1["MainOptions"]
  n2["Visit"]
  n3["Leave1"]
  n4["RealLeave"]
  n5["InteriorMiddlePlaqueFirstVisit"]
  n6["InteriorMiddlePlaque"]
  n7["InteriorWallMuralFirstVisit"]
  n8["InteriorWallMural"]
  n9["InteriorPillarsFirstVisit"]
  n10["InteriorPillars"]
  n11["OfferingAlreadyMade"]
  n12["OfferingEnough"]
  n13["OfferingNotEnough"]
  n14["GiveOffering"]
  n15["GiveOfferingFirstTime"]
  n16["CancelOffering"]
  s0(["▶ Trigger: OpenInteractionDialog"])
  s0 --> n0
  f0{{"⚙ MainOptions"}}
  f0 -.-> n1
  n0 -.-> f0
  n1 -->|"Visit the war memorial"| n2
  n1 -->|"Make an offering (if $uafDonationMade score:100)"| n11
  n1 -->|"Make an offering (if $player.supplies ›= 10)"| n12
  n1 -->|"Make an offering (if $player.supplies ‹ 10)"| n13
  n1 -->|"Return to your $shipOrFleet"| n4
  n2 -->|"The plaque in the middle (if !$player.UAFWarMemorialMiddlePlauqeFirstVisit)"| n5
  n2 -->|"The plaque in the middle (if $player.UAFWarMemorialMiddlePlauqeFirstVisit)"| n6
  n2 -->|"The wall-to-wall mural of the battle (if !$player.UAFWarMemorialWallMuralFirstVisit)"| n7
  n2 -->|"The wall-to-wall mural of the battle (if $player.UAFWarMemorialWallMuralFirstVisit)"| n8
  n2 -->|"The memorial pillars (if !$player.UAFWarMemorialPillarsFirstVisit)"| n9
  n2 -->|"The memorial pillars (if $player.UAFWarMemorialPillarsFirstVisit)"| n10
  n2 -->|"Leave"| n3
  n3 -.-> f0
  n5 -->|"Return"| n2
  n6 -->|"Return"| n2
  n7 -->|"Return"| n2
  n8 -->|"Return"| n2
  n9 -->|"Return"| n2
  n10 -->|"Return"| n2
  n12 -->|"Give 10 supplies (if $global.UAFWarMemorialHasDonated)"| n14
  n12 -->|"Give 10 supplies (if !$global.UAFWarMemorialHasDonated)"| n15
  n12 -->|"Never mind"| n16
  n14 -.-> f0
  n15 -.-> f0
  n16 -.-> f0
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class n4 endNode
  class s0 startNode
```


## Events

- **Favonius Tourism War Memorial**
  - [UAFTouristWarMemorialOpenDialog](UAFTouristWarMemorialOpenDialog.md) · `OpenInteractionDialog`
  - [UAFTouristWarMemorialMainOptions](UAFTouristWarMemorialMainOptions.md) · `UAFTouristWarMemorialMainOptions`
- **Interior**
  - [UAFTouristWarMemorialVisit](UAFTouristWarMemorialVisit.md) · `DialogOptionSelected` — "The memorial is a lot more plain than you would expect for a war memorial, no statues of h…"
  - [UAFTouristWarMemorialLeave1](UAFTouristWarMemorialLeave1.md) · `DialogOptionSelected` — "You exit the war memorial, still pondering what you saw and, perhaps, felt.…"
  - [UAFTouristWarMemorialRealLeave](UAFTouristWarMemorialRealLeave.md) · `DialogOptionSelected`
- **Middle Plaque**
  - [UAFTouristWarMemorialInteriorMiddlePlaqueFirstVisit](UAFTouristWarMemorialInteriorMiddlePlaqueFirstVisit.md) · `DialogOptionSelected` — "In the center of the room is a plaque detailing the history of the Tourism War. Apparently…"
  - [UAFTouristWarMemorialInteriorMiddlePlaque](UAFTouristWarMemorialInteriorMiddlePlaque.md) · `DialogOptionSelected` — "In the center of the room is a plaque detailing the history of the Tourism War. Apparently…"
- **Wall Mural**
  - [UAFTouristWarMemorialInteriorWallMuralFirstVisit](UAFTouristWarMemorialInteriorWallMuralFirstVisit.md) · `DialogOptionSelected` — "On the wall there was a large mural of the coastline, an Auroran looking skyward. Where th…"
  - [UAFTouristWarMemorialInteriorWallMural](UAFTouristWarMemorialInteriorWallMural.md) · `DialogOptionSelected` — "On the wall there was a large mural of the coastline, an Auroran looking skyward. Where th…"
- **Patreon Supporters**
  - [UAFTouristWarMemorialInteriorPillarsFirstVisit](UAFTouristWarMemorialInteriorPillarsFirstVisit.md) · `DialogOptionSelected` — "Each pillar in the room is engraved with dozens of names. Each one represents someone who …"
  - [UAFTouristWarMemorialInteriorPillars](UAFTouristWarMemorialInteriorPillars.md) · `DialogOptionSelected` — "Each pillar in the room is engraved with dozens of names. Each one represents someone who …"
- **Make Offerings**
  - [UAFTouristWarMemorialOfferingAlreadyMade](UAFTouristWarMemorialOfferingAlreadyMade.md) · `DialogOptionSelected` — "You've made a contribution recently so providing another at this time might be viewed as a…"
  - [UAFTouristWarMemorialOfferingEnough](UAFTouristWarMemorialOfferingEnough.md) · `DialogOptionSelected` — "You feel moved by the history behind the memorial, the emotions you felt urges you to do s…"
  - [UAFTouristWarMemorialOfferingNotEnough](UAFTouristWarMemorialOfferingNotEnough.md) · `DialogOptionSelected` — "You feel moved by the history behind the memorial, the emotions you felt urges you to do s…"
  - [UAFTouristWarMemorialGiveOffering](UAFTouristWarMemorialGiveOffering.md) · `DialogOptionSelected`
  - [UAFTouristWarMemorialGiveOfferingFirstTime](UAFTouristWarMemorialGiveOfferingFirstTime.md) · `DialogOptionSelected`
  - [UAFTouristWarMemorialCancelOffering](UAFTouristWarMemorialCancelOffering.md) · `DialogOptionSelected`

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$global.UAFWarMemorialHasDonated` | [UAFTouristWarMemorialGiveOfferingFirstTime](UAFTouristWarMemorialGiveOfferingFirstTime.md) | [UAFTouristWarMemorialGiveOffering](UAFTouristWarMemorialGiveOffering.md), [UAFTouristWarMemorialGiveOfferingFirstTime](UAFTouristWarMemorialGiveOfferingFirstTime.md) |
| `$player.UAFWarMemorialMiddlePlauqeFirstVisit` | [UAFTouristWarMemorialInteriorMiddlePlaqueFirstVisit](UAFTouristWarMemorialInteriorMiddlePlaqueFirstVisit.md) | [UAFTouristWarMemorialInteriorMiddlePlaque](UAFTouristWarMemorialInteriorMiddlePlaque.md), [UAFTouristWarMemorialInteriorMiddlePlaqueFirstVisit](UAFTouristWarMemorialInteriorMiddlePlaqueFirstVisit.md) |
| `$player.UAFWarMemorialPillarsFirstVisit` | [UAFTouristWarMemorialInteriorPillarsFirstVisit](UAFTouristWarMemorialInteriorPillarsFirstVisit.md) | [UAFTouristWarMemorialInteriorPillars](UAFTouristWarMemorialInteriorPillars.md), [UAFTouristWarMemorialInteriorPillarsFirstVisit](UAFTouristWarMemorialInteriorPillarsFirstVisit.md) |
| `$player.UAFWarMemorialWallMuralFirstVisit` | [UAFTouristWarMemorialInteriorWallMuralFirstVisit](UAFTouristWarMemorialInteriorWallMuralFirstVisit.md) | [UAFTouristWarMemorialInteriorWallMural](UAFTouristWarMemorialInteriorWallMural.md), [UAFTouristWarMemorialInteriorWallMuralFirstVisit](UAFTouristWarMemorialInteriorWallMuralFirstVisit.md) |
| `$player.supplies` | – | [UAFTouristWarMemorialOfferingEnough](UAFTouristWarMemorialOfferingEnough.md), [UAFTouristWarMemorialOfferingNotEnough](UAFTouristWarMemorialOfferingNotEnough.md) |
| `$uafDonationMade` | [UAFTouristWarMemorialGiveOffering](UAFTouristWarMemorialGiveOffering.md), [UAFTouristWarMemorialGiveOfferingFirstTime](UAFTouristWarMemorialGiveOfferingFirstTime.md) | [UAFTouristWarMemorialOfferingAlreadyMade](UAFTouristWarMemorialOfferingAlreadyMade.md) |
