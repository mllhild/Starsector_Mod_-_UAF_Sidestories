# Fleet greetings, Nia commission intro, keycard turn-in

_[All quest lines](../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

```mermaid
flowchart TD
  n0["greetingUAFFriendly"]
  n1["greetingUAFHostileWeaker"]
  n2["greetingUAFHostileWeakerDefiant"]
  n3["greetingUAFHostileStronger"]
  n4["greetingUAFNeutral"]
  n5["cmsn_meetsCriteria_uaf"]
  n6["UAFCMSNAskNia"]
  n7["UAFCMSNAskNiaAlso"]
  n8["CMSNTextRejectHostile_uaf"]
  n9["CMSNTextHasOther_uaf"]
  n10["CMSNTextUnsuited_uaf"]
  n11["CMSNTextSuitedPart1_uaf"]
  n12["CMSNTextSuitedPart2_uaf"]
  n13["CMSNTextWelcomePart1_uaf"]
  n14["CMSNTextWelcomePart2_uaf"]
  n15["CMSNTextChangeMind_uaf"]
  n16["CMSNResignAskToConfirm_uaf"]
  n17["CMSNResignConfirmed_uaf"]
  n18["CMSNResignCancelled_uaf"]
  n19["uafkeycard_turnInOption_General"]
  n20["uafkeycard_disableTurnInOption"]
  n21["uafkeycard_turnInOptionSelGeneric"]
  n22["uafkeycard_playerHasOption"]
  n23["uafkeycard_turnInOptionSelected"]
  n24["uafkeycard_turnInResponseDefault"]
  n25["uafkeycard_neverMindOption"]
  n26["uafkeycard_neverMindOptionSelected"]
  s0(["▶ Trigger: OpenCommLink"])
  s0 --> n0
  s0 --> n1
  s0 --> n2
  s0 --> n3
  s0 --> n4
  x0>"↗ UAFNiaAskForCommissionOpt<br/>(Nia Auroria: chat hub, gifts, access levels, comm…)"]
  x0 -->|"#quot;I'd like to be commissioned by United Aurora Federation#quot;"| n5
  x1>"↗ uaf_cmsn_askForCommissionOpt<br/>(Keycard store, Sophia, crates and misc hooks)"]
  x1 -->|"#quot;I'd like to be commissioned by UAF#quot;"| n5
  s1(["▶ Trigger: CMSNTextRejectHostile"])
  s1 --> n8
  s2(["▶ Trigger: CMSNTextHasOther"])
  s2 --> n9
  s3(["▶ Trigger: CMSNTextUnsuited"])
  s3 --> n10
  s4(["▶ Trigger: CMSNTextSuitedPart1"])
  s4 --> n11
  s5(["▶ Trigger: CMSNTextSuitedPart2"])
  s5 --> n12
  s6(["▶ Trigger: CMSNTextWelcomePart1"])
  s6 --> n13
  s7(["▶ Trigger: CMSNTextWelcomePart2"])
  s7 --> n14
  s8(["▶ Trigger: CMSNTextChangeMind"])
  s8 --> n15
  s9(["▶ Trigger: CMSNResignAskToConfirm"])
  s9 --> n16
  s10(["▶ Trigger: CMSNResignConfirmed"])
  s10 --> n17
  s11(["▶ Trigger: CMSNResignCancelled"])
  s11 --> n18
  s12(["▶ Trigger: PopulateOptions"])
  s12 --> n19
  s13(["▶ Trigger: UAFKeycardTurnedIn"])
  s13 --> n24
  f0{{"⚙ CMSNAskNia"}}
  f0 -.-> n6
  f0 -.-> n7
  n5 -.-> f0
  n19 -->|"#quot;I'd like to turn in these UAF Keycards that I've acquired...#quot;"| n21
  f1{{"⚙ DisableTurnInUAFKeycardOptionIfNeeded"}}
  f1 -.-> n20
  n19 -.-> f1
  f2{{"⚙ PopulateUAFKeycardTurnInOptions"}}
  f2 -.-> n22
  f2 -.-> n25
  n21 -.-> f2
  n22 -->|"Select Keycard to turn in"| n23
  n25 -->|"#quot;Never mind, I don't actually have any.#quot;"| n26
  h0{{"↺ FireAll PopulateOptions"}}
  n0 -.-> h0
  n4 -.-> h0
  n24 -.-> h0
  n26 -.-> h0
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class s0,s1,s2,s3,s4,s5,s6,s7,s8,s9,s10,s11,s12,s13 startNode
```


## Events

- **UAF Fleet Greeting Lines**
  - [greetingUAFFriendly](greetingUAFFriendly.md) · `OpenCommLink` — ""UAF-type DNS Code received and confirmed over secured channel, greetings $playerName - I …"
  - [greetingUAFHostileWeaker](greetingUAFHostileWeaker.md) · `OpenCommLink` — ""Send out the signal and call for reinforcement! We may not be enough to bring you down, b…"
  - [greetingUAFHostileWeakerDefiant](greetingUAFHostileWeakerDefiant.md) · `OpenCommLink` — ""The Auroran Navy does not surrender that easily, we will fight you to the very end. For t…"
  - [greetingUAFHostileStronger](greetingUAFHostileStronger.md) · `OpenCommLink` — ""Attention, hostile fleet - you are outnumbered and cannot win this fight. Surrender immed…"
  - [greetingUAFNeutral](greetingUAFNeutral.md) · `OpenCommLink` — ""Domain-type AIS Code confirmed, this is $personRank $personName of the Aurorian Federatio…"
- **Nia Auora**
  - [cmsn_meetsCriteria_uaf](cmsn_meetsCriteria_uaf.md) · `DialogOptionSelected`
  - [UAFCMSNAskNia](UAFCMSNAskNia.md) · `CMSNAskNia` — ""Ah, I see - you're certainly qualified to participate in our program according to your mo…"
  - [UAFCMSNAskNiaAlso](UAFCMSNAskNiaAlso.md) · `CMSNAskNia` — ""One last thing, you might want to get a cake down in the station market as a gift to The …"
  - [CMSNTextRejectHostile_uaf](CMSNTextRejectHostile_uaf.md) · `CMSNTextRejectHostile` — ""You do realize that we are known for out vast Intelligence network right? And that there …"
  - [CMSNTextHasOther_uaf](CMSNTextHasOther_uaf.md) · `CMSNTextHasOther` — ""Your file mention a current association with $theOtherCommissionFaction, and frankly ther…"
  - [CMSNTextUnsuited_uaf](CMSNTextUnsuited_uaf.md) · `CMSNTextUnsuited` — ""While expanding our network of collaborators is of utmost importance to $TheFaction, we c…"
  - [CMSNTextSuitedPart1_uaf](CMSNTextSuitedPart1_uaf.md) · `CMSNTextSuitedPart1` — ""Ah, I see - you're certainly qualified to participate in our program according to your mo…"
  - [CMSNTextSuitedPart2_uaf](CMSNTextSuitedPart2_uaf.md) · `CMSNTextSuitedPart2` — ""However, due to our 'out-of-this-sector' nature - the local politics and relations might …"
  - [CMSNTextWelcomePart1_uaf](CMSNTextWelcomePart1_uaf.md) · `CMSNTextWelcomePart1` — ""Splendid! Welcome to the UAF and thank you for joining us. In return, you will be given a…"
  - [CMSNTextWelcomePart2_uaf](CMSNTextWelcomePart2_uaf.md) · `CMSNTextWelcomePart2` — ""Ah hold on, I've received a message.. Aeria Charlotte wishes to send her personal gratitu…"
  - [CMSNTextChangeMind_uaf](CMSNTextChangeMind_uaf.md) · `CMSNTextChangeMind` — ""Understandable, this option would remain open for you. Should you ever return in foreseea…"
  - [CMSNResignAskToConfirm_uaf](CMSNResignAskToConfirm_uaf.md) · `CMSNResignAskToConfirm` — ""Are you sure, Captain $playerName? Not everyone have the privilege to come up this far. T…"
  - [CMSNResignConfirmed_uaf](CMSNResignConfirmed_uaf.md) · `CMSNResignConfirmed` — ""I see.. what a shame. Your resignation is confirmed. Good luck and fair seas."…"
  - [CMSNResignCancelled_uaf](CMSNResignCancelled_uaf.md) · `CMSNResignCancelled` — ""I'm glad you've changed your mind. If you haven't given up on us. So will we."…"
- **Keycard Turn-in**
  - [uafkeycard_turnInOption_General](uafkeycard_turnInOption_General.md) · `PopulateOptions`
  - [uafkeycard_disableTurnInOption](uafkeycard_disableTurnInOption.md) · `DisableTurnInUAFKeycardOptionIfNeeded`
  - [uafkeycard_turnInOptionSelGeneric](uafkeycard_turnInOptionSelGeneric.md) · `DialogOptionSelected` — ""A fascinating offer. Why, if one of the major factions caught you with these, they might …"
  - [uafkeycard_playerHasOption](uafkeycard_playerHasOption.md) · `PopulateUAFKeycardTurnInOptions`
  - [uafkeycard_turnInOptionSelected](uafkeycard_turnInOptionSelected.md) · `DialogOptionSelected`
  - [uafkeycard_turnInResponseDefault](uafkeycard_turnInResponseDefault.md) · `UAFKeycardTurnedIn` — "$PersonRank $personLastName thanks you and the conversation moves on to other matters.…"
  - [uafkeycard_neverMindOption](uafkeycard_neverMindOption.md) · `PopulateUAFKeycardTurnInOptions`
  - [uafkeycard_neverMindOptionSelected](uafkeycard_neverMindOptionSelected.md) · `DialogOptionSelected` — ""Well, too bad then."…"
- _END UAF Fleet Greeting Lines_

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$entity.ignorePlayerCommRequests` | [greetingUAFHostileStronger](greetingUAFHostileStronger.md), [greetingUAFHostileWeaker](greetingUAFHostileWeaker.md), [greetingUAFHostileWeakerDefiant](greetingUAFHostileWeakerDefiant.md) | – |
| `$entity.isHostile` | – | [greetingUAFHostileStronger](greetingUAFHostileStronger.md), [greetingUAFHostileWeaker](greetingUAFHostileWeaker.md), [greetingUAFHostileWeakerDefiant](greetingUAFHostileWeakerDefiant.md) |
| `$entity.relativeStrength` | – | [greetingUAFHostileStronger](greetingUAFHostileStronger.md), [greetingUAFHostileWeaker](greetingUAFHostileWeaker.md), [greetingUAFHostileWeakerDefiant](greetingUAFHostileWeakerDefiant.md) |
| `$entity.weakerThanPlayerButHolding` | – | [greetingUAFHostileWeakerDefiant](greetingUAFHostileWeakerDefiant.md) |
| `$faction.friendlyToPlayer` | – | [greetingUAFFriendly](greetingUAFFriendly.md) |
| `$faction.id` | – | [CMSNResignAskToConfirm_uaf](CMSNResignAskToConfirm_uaf.md), [CMSNResignCancelled_uaf](CMSNResignCancelled_uaf.md), [CMSNResignConfirmed_uaf](CMSNResignConfirmed_uaf.md), [CMSNTextChangeMind_uaf](CMSNTextChangeMind_uaf.md), [CMSNTextHasOther_uaf](CMSNTextHasOther_uaf.md), [CMSNTextRejectHostile_uaf](CMSNTextRejectHostile_uaf.md), [CMSNTextSuitedPart1_uaf](CMSNTextSuitedPart1_uaf.md), [CMSNTextSuitedPart2_uaf](CMSNTextSuitedPart2_uaf.md), [CMSNTextUnsuited_uaf](CMSNTextUnsuited_uaf.md), [CMSNTextWelcomePart1_uaf](CMSNTextWelcomePart1_uaf.md), [CMSNTextWelcomePart2_uaf](CMSNTextWelcomePart2_uaf.md), [UAFCMSNAskNia](UAFCMSNAskNia.md), [UAFCMSNAskNiaAlso](UAFCMSNAskNiaAlso.md), [cmsn_meetsCriteria_uaf](cmsn_meetsCriteria_uaf.md), [greetingUAFFriendly](greetingUAFFriendly.md), [greetingUAFHostileStronger](greetingUAFHostileStronger.md), [greetingUAFHostileWeaker](greetingUAFHostileWeaker.md), [greetingUAFHostileWeakerDefiant](greetingUAFHostileWeakerDefiant.md), [greetingUAFNeutral](greetingUAFNeutral.md) |
| `$faction.neutralToPlayer` | – | [greetingUAFNeutral](greetingUAFNeutral.md) |
| `$market.id` | – | [UAFCMSNAskNiaAlso](UAFCMSNAskNiaAlso.md) |
| `$menuState` | [greetingUAFFriendly](greetingUAFFriendly.md), [greetingUAFNeutral](greetingUAFNeutral.md) | – |
| `$player.hasUAFRecommendation` | [UAFCMSNAskNia](UAFCMSNAskNia.md) | – |
