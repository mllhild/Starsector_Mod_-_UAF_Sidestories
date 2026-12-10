# Nia Auroria: chat hub, gifts, access levels, commission, missions: Gifting (Alexandra, Inari, Queen, Roboqueen, Nia)

_[Nia Auroria: chat hub, gifts, access levels, commission, missions](../README.md) · [All quest lines](../../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

```mermaid
flowchart TD
  n0["UAFAlexandraOfferGiftInd"]
  n1["UAFAlexandraGift"]
  n2["UAFAlexandraGiftItem1"]
  n3["UAFAlexandraGiftItem1Gifted"]
  n4["UAFAlexandraGiftItem2"]
  n5["UAFAlexandraGiftItem2Gifted"]
  n6["UAFAlexandraGiftItem3"]
  n7["UAFAlexandraGiftItem3Gifted_1"]
  n8["UAFAlexandraGiftItem3Gifted"]
  n9["UAFAlexandraGiftNevermind"]
  n10["UAFAlexandraGiftNevermindSelected"]
  n11["UAFInariOfferGiftInd"]
  n12["UAFInariGift"]
  n13["UAFInariGiftItem1"]
  n14["UAFInariGiftItem1Gifted"]
  n15["UAFInariGiftItem2"]
  n16["UAFInariGiftItem2Gifted_1"]
  n17["UAFInariGiftItem2Gifted"]
  n18["UAFInariGiftNevermind"]
  n19["UAFInariGiftNevermindSelected"]
  n20["UAFQueenOfferGiftInd"]
  n21["UAFQueenGift"]
  n22["UAFQueenGiftItem1"]
  n23["UAFQueenGiftItem1Gifted"]
  n24["UAFQueenGiftNevermind"]
  n25["UAFQueenGiftNevermindSelected"]
  n26["UAFRoboQueenOfferGiftInd"]
  n27["UAFRoboQueenGift"]
  n28["UAFRoboQueenGiftItem1"]
  n29["UAFRoboQueenGiftItem1Gifted"]
  n30["UAFRoboQueenGiftNevermind"]
  n31["UAFRoboQueenGiftNevermindSelected"]
  s0(["▶ Trigger: UAF_PopulateVNSector"])
  s0 --> n0
  s0 --> n11
  s0 --> n20
  s0 --> n26
  n0 -->|"Offer gifts to Alexandra Yamato"| n1
  f0{{"⚙ AlexandraAvailableGiftOptions"}}
  f0 -.-> n2
  f0 -.-> n4
  f0 -.-> n6
  f0 -.-> n9
  n1 -.-> f0
  n2 -->|"#quot;I would like to donate some Ores.#quot;"| n3
  n4 -->|"#quot;I would like to donate some Transplutonic Ores.#quot;"| n5
  n6 -->|"#quot;I have a snack package for you#quot; (if PlayerHasCargo uaf_bakery_choco_lava 500; PlayerHasC…"| n7
  n6 -->|"#quot;I have a snack package for you#quot; (if PlayerHasCargo uaf_bakery_choco_lava 500; PlayerHasC…"| n8
  n9 -->|"#quot;Never mind, its nothing.#quot;"| n10
  n11 -->|"Offer gifts to Inari"| n12
  f1{{"⚙ InariAvailableGiftOptions"}}
  f1 -.-> n13
  f1 -.-> n15
  f1 -.-> n18
  n12 -.-> f1
  n13 -->|"#quot;Would you like a cake I brought from New Aurora?#quot;"| n14
  n15 -->|"#quot;I have a snack package for you#quot; (if PlayerHasCargo uaf_bakery_product_3 350)"| n16
  n15 -->|"#quot;I have a snack package for you#quot; (if PlayerHasCargo uaf_bakery_product_3 350; $InariSnack…"| n17
  n18 -->|"#quot;Never mind, its nothing.#quot;"| n19
  n20 -->|"Offer gifts to Queen Aeria"| n21
  f2{{"⚙ QueenAvailableGiftOptions"}}
  f2 -.-> n22
  f2 -.-> n24
  n21 -.-> f2
  n22 -->|"#quot;I have arrived with the requested pastries, your highness.#quot;"| n23
  n24 -->|"#quot;Never mind, its nothing.#quot;"| n25
  n26 -->|"Offer gifts to The Robo Queen"| n27
  f3{{"⚙ RoboQueenAvailableGiftOptions"}}
  f3 -.-> n28
  f3 -.-> n30
  n27 -.-> f3
  n28 -->|"#quot;I have arrived with a shipment full of pastries.#quot;"| n29
  n30 -->|"#quot;Never mind, its nothing.#quot;"| n31
  h0{{"↺ FireAll PopulateOptions"}}
  n3 -.-> h0
  n5 -.-> h0
  n7 -.-> h0
  n8 -.-> h0
  h1{{"↺ FireAll UAF_PopulateVNSector"}}
  n10 -.-> h1
  n14 -.-> h0
  n16 -.-> h0
  n17 -.-> h0
  n19 -.-> h1
  n23 -.-> h0
  n25 -.-> h1
  n29 -.-> h0
  n31 -.-> h1
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class s0 startNode
```


## Events

- **Gifting Alexandra**
  - [UAFAlexandraOfferGiftInd](UAFAlexandraOfferGiftInd.md) · `UAF_PopulateVNSector`
  - [UAFAlexandraGift](UAFAlexandraGift.md) · `DialogOptionSelected` — ""What is it?" OR "What do you want?"…"
  - [UAFAlexandraGiftItem1](UAFAlexandraGiftItem1.md) · `AlexandraAvailableGiftOptions`
  - [UAFAlexandraGiftItem1Gifted](UAFAlexandraGiftItem1Gifted.md) · `DialogOptionSelected` — "Alexandra smiles and happily accept your donation offer, one of the bodyguard offers his h…"
  - [UAFAlexandraGiftItem2](UAFAlexandraGiftItem2.md) · `AlexandraAvailableGiftOptions`
  - [UAFAlexandraGiftItem2Gifted](UAFAlexandraGiftItem2Gifted.md) · `DialogOptionSelected` — "Alexandra smiles and happily accept your donation offer. "This is a transplutonic ore, rar…"
  - [UAFAlexandraGiftItem3](UAFAlexandraGiftItem3.md) · `AlexandraAvailableGiftOptions`
  - [UAFAlexandraGiftItem3Gifted_1](UAFAlexandraGiftItem3Gifted_1.md) · `DialogOptionSelected` — ""So, you do really went out of your way to get us these packages?" She lets out a hearty l…"
  - [UAFAlexandraGiftItem3Gifted](UAFAlexandraGiftItem3Gifted.md) · `DialogOptionSelected` — ""Another package of these huh? I'll gladly accept these because these things are very rare…"
  - [UAFAlexandraGiftNevermind](UAFAlexandraGiftNevermind.md) · `AlexandraAvailableGiftOptions`
  - [UAFAlexandraGiftNevermindSelected](UAFAlexandraGiftNevermindSelected.md) · `DialogOptionSelected`
- **Gifting Inari**
  - [UAFInariOfferGiftInd](UAFInariOfferGiftInd.md) · `UAF_PopulateVNSector`
  - [UAFInariGift](UAFInariGift.md) · `DialogOptionSelected` — ""What is it?" OR "What do you want?"…"
  - [UAFInariGiftItem1](UAFInariGiftItem1.md) · `InariAvailableGiftOptions`
  - [UAFInariGiftItem1Gifted](UAFInariGiftItem1Gifted.md) · `DialogOptionSelected` — "Her ears flutter upward at the words chocolate as you get her attention "Awwww, you should…"
  - [UAFInariGiftItem2](UAFInariGiftItem2.md) · `InariAvailableGiftOptions`
  - [UAFInariGiftItem2Gifted_1](UAFInariGiftItem2Gifted_1.md) · `DialogOptionSelected` — ""Thank you for your contributions, captain!~" She chuckles and receives your snack package…"
  - [UAFInariGiftItem2Gifted](UAFInariGiftItem2Gifted.md) · `DialogOptionSelected` — ""Thank you for your contributions again, captain!~ You are winning my favor if you kept do…"
  - [UAFInariGiftNevermind](UAFInariGiftNevermind.md) · `InariAvailableGiftOptions`
  - [UAFInariGiftNevermindSelected](UAFInariGiftNevermindSelected.md) · `DialogOptionSelected`
- **Gifting Queen Aeria**
  - [UAFQueenOfferGiftInd](UAFQueenOfferGiftInd.md) · `UAF_PopulateVNSector`
  - [UAFQueenGift](UAFQueenGift.md) · `DialogOptionSelected` — ""What is it?" OR "What do you want?"…"
  - [UAFQueenGiftItem1](UAFQueenGiftItem1.md) · `QueenAvailableGiftOptions`
  - [UAFQueenGiftItem1Gifted](UAFQueenGiftItem1Gifted.md) · `DialogOptionSelected` — ""I'm impressed, you actually did it even though it's practically unnecessary and probably …"
  - [UAFQueenGiftNevermind](UAFQueenGiftNevermind.md) · `QueenAvailableGiftOptions`
  - [UAFQueenGiftNevermindSelected](UAFQueenGiftNevermindSelected.md) · `DialogOptionSelected`
- **Gifting Roboqueen**
  - [UAFRoboQueenOfferGiftInd](UAFRoboQueenOfferGiftInd.md) · `UAF_PopulateVNSector`
  - [UAFRoboQueenGift](UAFRoboQueenGift.md) · `DialogOptionSelected` — ""Awaiting input." OR "I see, what do you have for me?"…"
  - [UAFRoboQueenGiftItem1](UAFRoboQueenGiftItem1.md) · `RoboQueenAvailableGiftOptions`
  - [UAFRoboQueenGiftItem1Gifted](UAFRoboQueenGiftItem1Gifted.md) · `DialogOptionSelected` — ""Acknowledged, your kind contribution will be noted and shared equally amongst the human s…"
  - [UAFRoboQueenGiftNevermind](UAFRoboQueenGiftNevermind.md) · `RoboQueenAvailableGiftOptions`
  - [UAFRoboQueenGiftNevermindSelected](UAFRoboQueenGiftNevermindSelected.md) · `DialogOptionSelected`
- _END VNSector Stuffs_

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$AlexandraGifted` | [UAFAlexandraGiftItem1Gifted](UAFAlexandraGiftItem1Gifted.md), [UAFAlexandraGiftItem2Gifted](UAFAlexandraGiftItem2Gifted.md), [UAFAlexandraGiftItem3Gifted](UAFAlexandraGiftItem3Gifted.md), [UAFAlexandraGiftItem3Gifted_1](UAFAlexandraGiftItem3Gifted_1.md) | [UAFAlexandraOfferGiftInd](UAFAlexandraOfferGiftInd.md) |
| `$AlexandraSnackGifted` | [UAFAlexandraGiftItem3Gifted](UAFAlexandraGiftItem3Gifted.md), [UAFAlexandraGiftItem3Gifted_1](UAFAlexandraGiftItem3Gifted_1.md) | [UAFAlexandraGiftItem3](UAFAlexandraGiftItem3.md) |
| `$AlexandraSnackGiftedFirstTime` | [UAFAlexandraGiftItem3Gifted_1](UAFAlexandraGiftItem3Gifted_1.md) | [UAFAlexandraGiftItem3Gifted](UAFAlexandraGiftItem3Gifted.md), [UAFAlexandraGiftItem3Gifted_1](UAFAlexandraGiftItem3Gifted_1.md) |
| `$InariGifted` | [UAFInariGiftItem1Gifted](UAFInariGiftItem1Gifted.md), [UAFInariGiftItem2Gifted](UAFInariGiftItem2Gifted.md), [UAFInariGiftItem2Gifted_1](UAFInariGiftItem2Gifted_1.md) | [UAFInariOfferGiftInd](UAFInariOfferGiftInd.md) |
| `$InariSnackGifted` | [UAFInariGiftItem2Gifted](UAFInariGiftItem2Gifted.md), [UAFInariGiftItem2Gifted_1](UAFInariGiftItem2Gifted_1.md) | [UAFInariGiftItem2](UAFInariGiftItem2.md) |
| `$InariSnackGiftedFirstTime` | [UAFInariGiftItem2Gifted_1](UAFInariGiftItem2Gifted_1.md) | [UAFInariGiftItem2Gifted](UAFInariGiftItem2Gifted.md) |
| `$UAFQueenGifted` | [UAFQueenGiftItem1Gifted](UAFQueenGiftItem1Gifted.md) | [UAFQueenOfferGiftInd](UAFQueenOfferGiftInd.md) |
| `$UAFQueenSnackGifted` | [UAFQueenGiftItem1Gifted](UAFQueenGiftItem1Gifted.md) | [UAFQueenGiftItem1](UAFQueenGiftItem1.md) |
| `$UAFRoboQueenGifted` | [UAFRoboQueenGiftItem1Gifted](UAFRoboQueenGiftItem1Gifted.md) | [UAFRoboQueenOfferGiftInd](UAFRoboQueenOfferGiftInd.md) |
| `$UAFRoboQueenSnackGifted` | [UAFRoboQueenGiftItem1Gifted](UAFRoboQueenGiftItem1Gifted.md) | [UAFRoboQueenGiftItem1](UAFRoboQueenGiftItem1.md) |
| `$player.UAFNiaRecommendation` | – | [UAFAlexandraOfferGiftInd](UAFAlexandraOfferGiftInd.md) |
