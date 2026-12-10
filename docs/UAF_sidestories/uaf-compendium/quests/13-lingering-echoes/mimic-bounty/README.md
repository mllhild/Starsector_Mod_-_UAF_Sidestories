# Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress: Mimic bounty docket

_[Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress](../README.md) · [All quest lines](../../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

```mermaid
flowchart TD
  n0["UAFMimicCustomBountyBlurbMHOpenText"]
  n1["UAFMimicCustomBountyBlurb"]
  n2["UAFMimicCustomBountyOfferOption"]
  n3["UAFMimicCustomBountyOfferTextContact"]
  n4["UAFMimicCustomBountyShowBounty"]
  n5["UAFMimicCustomBountyGoBackSel"]
  n6["UAFMimicCustomBountyShowBountyShowShips"]
  n7["CBUAFMimic"]
  n8["UAFMimicCustomBountyHighSel"]
  n9["UAFMimicCustomBountyNormalSel"]
  n10["UAFMimicCustomBountyLowSel"]
  n11["greetingUAFMimicFriendly"]
  n12["greetingUAFMimicHostileWeaker"]
  n13["greetingUAFMimicHostileWeakerDefiant"]
  n14["greetingUAFMimicHostileStronger"]
  n15["greetingUAFMimicNeutral"]
  x0>"↗ UafOpenMhubOptionSel<br/>(Keycard store, Sophia, crates and misc hooks)"]
  x0 -.->|"FireBest MHOpenText"| n0
  s0(["▶ Trigger: UAFMimicCustomBounty_blurb"])
  s0 --> n1
  s1(["▶ Trigger: UAFMimicCustomBounty_option"])
  s1 --> n2
  s2(["▶ Trigger: CBUAFMimicOfferDesc"])
  s2 --> n7
  s3(["▶ Trigger: OpenCommLink"])
  s3 --> n11
  s3 --> n12
  s3 --> n13
  s3 --> n14
  s3 --> n15
  n2 -->|"Ask about the anomalous missions"| n3
  n4 -->|"Continue"| n6
  n5 -->|"Ask about the predatory entity"| n8
  n5 -->|"Request to investigate the unknown contact"| n9
  n5 -->|"Inquire about the suspicious target"| n10
  n6 -->|"#quot;Let me think about it.#quot;"| n5
  f0{{"⚙ UAFMimicCustomBountyShowBounty"}}
  f0 -.-> n4
  n8 -.-> f0
  n9 -.-> f0
  n10 -.-> f0
  h0{{"↺ FireBest ContactPreMissionListText"}}
  n0 -.-> h0
  h1{{"↺ FireBest DialogOptionSelected"}}
  n3 -.-> h1
  h2{{"↺ FireAll PopulateOptions"}}
  n11 -.-> h2
  n15 -.-> h2
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class s0,s1,s2,s3 startNode
```


## Events

- **Mimic Bounty Docket**
  - [UAFMimicCustomBountyBlurbMHOpenText](UAFMimicCustomBountyBlurbMHOpenText.md) · `MHOpenText` — "$HeOrShe looks thoughtful, "Give me just a moment..." OR "Let's see here," $heOrShe taps a…"
  - [UAFMimicCustomBountyBlurb](UAFMimicCustomBountyBlurb.md) · `UAFMimicCustomBounty_blurb` — ""The Integrated High Command on New Aurora reported multiple strange situations scattered …"
  - [UAFMimicCustomBountyOfferOption](UAFMimicCustomBountyOfferOption.md) · `UAFMimicCustomBounty_option`
  - [UAFMimicCustomBountyOfferTextContact](UAFMimicCustomBountyOfferTextContact.md) · `DialogOptionSelected` — "Crow nods. The $Post pulls up a shared display with a table of intel reports. "The followi…"
- **After selecting, it goes here**
  - [UAFMimicCustomBountyShowBounty](UAFMimicCustomBountyShowBounty.md) · `UAFMimicCustomBountyShowBounty`
  - [UAFMimicCustomBountyGoBackSel](UAFMimicCustomBountyGoBackSel.md) · `DialogOptionSelected`
  - [UAFMimicCustomBountyShowBountyShowShips](UAFMimicCustomBountyShowBountyShowShips.md) · `DialogOptionSelected`
- **Main handler with scripted text below**
  - [CBUAFMimic](CBUAFMimic.md) · `CBUAFMimicOfferDesc` — "A new holoscreen appears as he taps his pen on the table gently. His face is stoic as he c…"
  - [UAFMimicCustomBountyHighSel](UAFMimicCustomBountyHighSel.md) · `DialogOptionSelected` — ""We have a situation. Some kind of entity is engaging surveyors on the fringes of the sect…"
  - [UAFMimicCustomBountyNormalSel](UAFMimicCustomBountyNormalSel.md) · `DialogOptionSelected` — ""The Automata Intelligence Command has detected the first sighting of an unknown contact i…"
  - [UAFMimicCustomBountyLowSel](UAFMimicCustomBountyLowSel.md) · `DialogOptionSelected` — ""Vice Admiral Persephone from Strategic Command has reported the presence of a wandering f…"
  - [greetingUAFMimicFriendly](greetingUAFMimicFriendly.md) · `OpenCommLink` — ""▐▐????▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?…"
  - [greetingUAFMimicHostileWeaker](greetingUAFMimicHostileWeaker.md) · `OpenCommLink` — ""▐▐????▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?…"
  - [greetingUAFMimicHostileWeakerDefiant](greetingUAFMimicHostileWeakerDefiant.md) · `OpenCommLink` — ""▐▐????▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?…"
  - [greetingUAFMimicHostileStronger](greetingUAFMimicHostileStronger.md) · `OpenCommLink` — ""▐▐????▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?…"
  - [greetingUAFMimicNeutral](greetingUAFMimicNeutral.md) · `OpenCommLink` — ""▐▐????▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?//▐▐▐?▐?▐?▐?▐?▐??▐▐?…"

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$UAFMimicCustomBounty_difficulty` | [UAFMimicCustomBountyHighSel](UAFMimicCustomBountyHighSel.md), [UAFMimicCustomBountyLowSel](UAFMimicCustomBountyLowSel.md), [UAFMimicCustomBountyNormalSel](UAFMimicCustomBountyNormalSel.md) | – |
| `$entity.ignorePlayerCommRequests` | [greetingUAFMimicHostileStronger](greetingUAFMimicHostileStronger.md), [greetingUAFMimicHostileWeaker](greetingUAFMimicHostileWeaker.md), [greetingUAFMimicHostileWeakerDefiant](greetingUAFMimicHostileWeakerDefiant.md) | – |
| `$entity.isHostile` | – | [greetingUAFMimicHostileStronger](greetingUAFMimicHostileStronger.md), [greetingUAFMimicHostileWeaker](greetingUAFMimicHostileWeaker.md), [greetingUAFMimicHostileWeakerDefiant](greetingUAFMimicHostileWeakerDefiant.md) |
| `$entity.relativeStrength` | – | [greetingUAFMimicHostileStronger](greetingUAFMimicHostileStronger.md), [greetingUAFMimicHostileWeaker](greetingUAFMimicHostileWeaker.md), [greetingUAFMimicHostileWeakerDefiant](greetingUAFMimicHostileWeakerDefiant.md) |
| `$entity.weakerThanPlayerButHolding` | – | [greetingUAFMimicHostileWeakerDefiant](greetingUAFMimicHostileWeakerDefiant.md) |
| `$faction.friendlyToPlayer` | – | [greetingUAFMimicFriendly](greetingUAFMimicFriendly.md) |
| `$faction.id` | – | [greetingUAFMimicFriendly](greetingUAFMimicFriendly.md), [greetingUAFMimicHostileStronger](greetingUAFMimicHostileStronger.md), [greetingUAFMimicHostileWeaker](greetingUAFMimicHostileWeaker.md), [greetingUAFMimicHostileWeakerDefiant](greetingUAFMimicHostileWeakerDefiant.md), [greetingUAFMimicNeutral](greetingUAFMimicNeutral.md) |
| `$faction.neutralToPlayer` | – | [greetingUAFMimicNeutral](greetingUAFMimicNeutral.md) |
| `$menuState` | [greetingUAFMimicFriendly](greetingUAFMimicFriendly.md), [greetingUAFMimicNeutral](greetingUAFMimicNeutral.md) | – |
| `$missionId` | [UAFMimicCustomBountyOfferTextContact](UAFMimicCustomBountyOfferTextContact.md) | – |
| `$option` | [UAFMimicCustomBountyOfferTextContact](UAFMimicCustomBountyOfferTextContact.md) | – |
