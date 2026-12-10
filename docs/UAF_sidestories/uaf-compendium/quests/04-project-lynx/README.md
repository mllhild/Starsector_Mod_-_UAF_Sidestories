# Project Lynx upgrades and final mission

_[All quest lines](../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

### Chart 1: Lynx Upgrades Level One

_Node names drop the shared prefix `UAFNiaLynxUpgradeLevelOne` (so `UAFNiaLynxUpgradeLevelOneXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["Populate"]
  n1["Intro"]
  n2["IntroCont"]
  n3["CheckCanAffordCC"]
  n4["DisableCC"]
  n5["CheckCanAffordKC"]
  n6["DisableKC"]
  n7["Proceed"]
  n8["ProceedCont"]
  n9["ProceedCont1"]
  n10["End"]
  n11["ESC"]
  s0(["▶ Trigger: PopulateOptions"])
  s0 --> n0
  n0 -->|"Ask about the Lynx's missing functions"| n1
  n1 -->|"#quot;Alright.#quot;"| n2
  n2 -->|"#quot;I have prepared everything.#quot;"| n7
  n2 -->|"#quot;Nevermind.#quot;"| n11
  f0{{"⚙ LynxUpgradeLevelOneCheckCanAffordCC"}}
  f0 -.-> n3
  n2 -.-> f0
  f1{{"⚙ LynxUpgradeLevelOneDisableOptionIfNeededCC"}}
  f1 -.-> n4
  n2 -.-> f1
  f2{{"⚙ LynxUpgradeLevelOneCheckCanAffordKC"}}
  f2 -.-> n5
  n2 -.-> f2
  f3{{"⚙ LynxUpgradeLevelOneDisableOptionIfNeededKC"}}
  f3 -.-> n6
  n2 -.-> f3
  n7 -->|"Continue"| n8
  n8 -->|"#quot;I see. Thanks!#quot;"| n9
  n9 -->|"Thank her then cut the comm link"| n10
  h0{{"↺ FireAll PopulateOptions"}}
  n11 -.-> h0
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class n10 endNode
  class s0 startNode
```

### Chart 2: Lynx Upgrades Level Two

_Node names drop the shared prefix `UAFNiaLynxUpgradeLevelTwo` (so `UAFNiaLynxUpgradeLevelTwoXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["Populate"]
  n1["Intro"]
  n2["IntroCont"]
  n3["IntroCont1"]
  n4["IntroCont2"]
  n5["IntroEnd"]
  n6["NDYRandomScientist"]
  n7["NDYRandomScientistAlt"]
  n8["NDYPopulate"]
  n9["NDYIntro"]
  n10["NDYIntroCont"]
  n11["NDYIntroCont1"]
  n12["NDYCheckCanAfford"]
  n13["NDYDisableOption"]
  n14["NDYCheckCanAffordKC"]
  n15["NDYDisableKC"]
  n16["NDYPopulateAlt"]
  n17["NDYSendMaterialsAlt"]
  n18["NDYSendMaterialsPrepare"]
  n19["UAFNiaLynxUpgradeStageTwoNDYSendMaterials"]
  n20["UAFNiaLynxUpgradeStageTwoNDYMaterialsSent"]
  n21["UAFNiaLynxUpgradeStageTwoNDYMaterialsSentCont"]
  n22["UAFNiaLynxUpgradeStageTwoNDYEnd"]
  n23["NDYLackMaterials"]
  n24["NDYLackMaterialsLeave"]
  n25["ReturnPopulate"]
  n26["ReturnIntro"]
  n27["ReturnIntroCont"]
  n28["ReturnIntroCont1"]
  n29["ReturnIntroCont2"]
  n30["End"]
  s0(["▶ Trigger: PopulateOptions"])
  s0 --> n0
  s1(["▶ Trigger: PickGreeting"])
  s1 --> n6
  s1 --> n7
  s0 --> n8
  s0 --> n16
  s0 --> n25
  n0 -->|"Nia wants to discuss the development of the Lynx"| n1
  n1 -->|"#quot;Is it about the Lynx's next ability?#quot;"| n2
  n2 -->|"#quot;I see. So, I just need to meet her?#quot;"| n3
  n3 -->|"#quot;Where can I find her?#quot;"| n4
  n4 -->|"Cut the comm link"| n5
  n8 -->|"Send her the introductory letter and data chip"| n9
  n9 -->|"#quot;Christine?#quot;"| n10
  n10 -->|"#quot;What do I need to do?#quot;"| n11
  n11 -->|"Tell her that you have the materials"| n18
  n11 -->|"#quot;I don't have these yet.#quot;"| n23
  f0{{"⚙ NDYCheckCanAfford"}}
  f0 -.-> n12
  n11 -.-> f0
  f1{{"⚙ NDYDisableOptionIfNeeded"}}
  f1 -.-> n13
  n11 -.-> f1
  f2{{"⚙ UAFLynxUpgradeLevelTwoNDYCheckCanAffordCC"}}
  f2 -.-> n14
  n11 -.-> f2
  f3{{"⚙ UAFLynxUpgradeLevelTwoNDYDisableOptionIfNeededCC"}}
  f3 -.-> n15
  n11 -.-> f3
  n16 -->|"Inform her about the materials you have"| n17
  n17 -->|"Prepare the materials"| n18
  n17 -->|"#quot;I'm still lacking materials.#quot;"| n23
  n17 -.-> f0
  n17 -.-> f1
  n17 -.-> f2
  n17 -.-> f3
  n18 -->|"Send the materials"| n19
  n19 -->|"#quot;The black box? What's that?#quot;"| n20
  n20 -->|"#quot;…#quot;"| n21
  n21 -->|"Thank her and cut the comm link"| n22
  n23 -->|"Leave"| n24
  n25 -->|"#quot;I got what you asked for from Nova Drive Yards.#quot;"| n26
  n26 -->|"Send the black box and the Lynx"| n27
  n27 -->|"Open the file"| n28
  n28 -->|"#quot;This looks great!#quot;"| n29
  n29 -->|"Thank her and leave"| n30
  h0{{"↺ FireAll PopulateOptions"}}
  n6 -.-> h0
  n7 -.-> h0
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class n5,n22,n24,n30 endNode
  class s0,s1 startNode
```

### Chart 3: Lynx Final Upgrade … Lynx Final Mission Traitor Fleet

_Node names drop the shared prefix `UAFNiaLynxUpgradeLevelFinal` (so `UAFNiaLynxUpgradeLevelFinalXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["Populate"]
  n1["Intro"]
  n2["IntroCont"]
  n3["IntroCont1"]
  n4["IntroCont2"]
  n5["IntroCont3"]
  n6["IntroCont4"]
  n7["IntroEnd"]
  n8["TheodoreFleetEncounter"]
  n9["TheodoreFleetEncounterAlt"]
  n10["TheodoreFleetDialogAlt"]
  n11["TheodoreFleetOptions"]
  n12["TheodoreFleetOptionFight"]
  n13["TheodoreFleetPostBattle"]
  n14["TheodoreFleetPostBattleEnd"]
  n15["ReturnToVermilionPopulate"]
  n16["ReturnToVermilionIntro"]
  n17["ReturnToVermilionIntroCont"]
  n18["ReturnToVermilionIntroCont1"]
  n19["ReturnToVermilionIntroCont2"]
  n20["ReturnToVermilionIntroCont3"]
  n21["End"]
  s0(["▶ Trigger: PopulateOptions"])
  s0 --> n0
  s1(["▶ Trigger: BeginFleetEncounter"])
  s1 --> n8
  s1 --> n9
  s2(["▶ Trigger: OpenCommLink"])
  s2 --> n10
  s2 --> n11
  s3(["▶ Trigger: UAFProjectLynxFinalMission_CohenPostBattle"])
  s3 --> n13
  s0 --> n15
  n0 -->|"Nia seems troubled by something"| n1
  n1 -->|"#quot;Any leads about the identity of the thief?#quot;"| n2
  n2 -->|"Continue listening"| n3
  n3 -->|"#quot;From the looks of it, you hid the Lynx well.#quot;"| n4
  n4 -->|"#quot;Alright, I'll hunt him down. Tell me his location.#quot;"| n5
  n5 -->|"#quot;Got it, I'll be on my way.#quot;"| n6
  n6 -->|"Cut the comm link and leave"| n7
  n11 -->|"#quot;You will pay for your treason.#quot;"| n12
  n13 -->|"Leave"| n14
  n15 -->|"Inform Nia about the aftermath of the manhunt"| n16
  n16 -->|"#quot;Do I need to do anything else?#quot;"| n17
  n17 -->|"#quot;So, the last upgrade can be done right now?#quot;"| n18
  n18 -->|"Read the information"| n19
  n19 -->|"Continue"| n20
  n20 -->|"Cut the comm link and leave"| n21
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class n7,n10,n14,n21 endNode
  class s0,s1,s2,s3 startNode
```


## Events

- **Lynx Upgrades Level One**
  - [UAFNiaLynxUpgradeLevelOnePopulate](UAFNiaLynxUpgradeLevelOnePopulate.md) · `PopulateOptions`
  - [UAFNiaLynxUpgradeLevelOneIntro](UAFNiaLynxUpgradeLevelOneIntro.md) · `DialogOptionSelected` — ""Hmm, let's look at the most viable..." Nia taps her console. "The initial one can be deve…"
  - [UAFNiaLynxUpgradeLevelOneIntroCont](UAFNiaLynxUpgradeLevelOneIntroCont.md) · `DialogOptionSelected` — ""Here is a list of items that I need you to procure for me."…"
  - [UAFNiaLynxUpgradeLevelOneCheckCanAffordCC](UAFNiaLynxUpgradeLevelOneCheckCanAffordCC.md) · `LynxUpgradeLevelOneCheckCanAffordCC`
  - [UAFNiaLynxUpgradeLevelOneDisableCC](UAFNiaLynxUpgradeLevelOneDisableCC.md) · `LynxUpgradeLevelOneDisableOptionIfNeededCC`
  - [UAFNiaLynxUpgradeLevelOneCheckCanAffordKC](UAFNiaLynxUpgradeLevelOneCheckCanAffordKC.md) · `LynxUpgradeLevelOneCheckCanAffordKC`
  - [UAFNiaLynxUpgradeLevelOneDisableKC](UAFNiaLynxUpgradeLevelOneDisableKC.md) · `LynxUpgradeLevelOneDisableOptionIfNeededKC`
  - [UAFNiaLynxUpgradeLevelOneProceed](UAFNiaLynxUpgradeLevelOneProceed.md) · `DialogOptionSelected` — ""Excellent! Have them sent to my hangar. Since you've already gathered the necessary resou…"
  - [UAFNiaLynxUpgradeLevelOneProceedCont](UAFNiaLynxUpgradeLevelOneProceedCont.md) · `DialogOptionSelected` — ""The first of the Lynx's abilities has now been implemented. A wonderful first step toward…"
  - [UAFNiaLynxUpgradeLevelOneProceedCont1](UAFNiaLynxUpgradeLevelOneProceedCont1.md) · `DialogOptionSelected` — ""No," Nia shakes her head. "Thank you, captain."…"
  - [UAFNiaLynxUpgradeLevelOneEnd](UAFNiaLynxUpgradeLevelOneEnd.md) · `DialogOptionSelected`
  - [UAFNiaLynxUpgradeLevelOneESC](UAFNiaLynxUpgradeLevelOneESC.md) · `DialogOptionSelected`
- **Lynx Upgrades Level Two**
  - [UAFNiaLynxUpgradeLevelTwoPopulate](UAFNiaLynxUpgradeLevelTwoPopulate.md) · `PopulateOptions`
  - [UAFNiaLynxUpgradeLevelTwoIntro](UAFNiaLynxUpgradeLevelTwoIntro.md) · `DialogOptionSelected` — ""It appears that leaving the Lynx in your hands was indeed the best decision." "Well then,…"
  - [UAFNiaLynxUpgradeLevelTwoIntroCont](UAFNiaLynxUpgradeLevelTwoIntroCont.md) · `DialogOptionSelected` — "Nia's eyes crinkle in amusement. "You are correct. But unlike the first one, you will need…"
  - [UAFNiaLynxUpgradeLevelTwoIntroCont1](UAFNiaLynxUpgradeLevelTwoIntroCont1.md) · `DialogOptionSelected` — ""You need to give her this data chip. I'll write you an introductory letter so she won't t…"
  - [UAFNiaLynxUpgradeLevelTwoIntroCont2](UAFNiaLynxUpgradeLevelTwoIntroCont2.md) · `DialogOptionSelected` — ""Currently, she resides in Nova Drive Yards located in this star system. I'll also give yo…"
  - [UAFNiaLynxUpgradeLevelTwoIntroEnd](UAFNiaLynxUpgradeLevelTwoIntroEnd.md) · `DialogOptionSelected`
  - [UAFNiaLynxUpgradeLevelTwoNDYRandomScientist](UAFNiaLynxUpgradeLevelTwoNDYRandomScientist.md) · `PickGreeting` — "After a few seconds, the connection was successfully established. "This is $personName spe…"
  - [UAFNiaLynxUpgradeLevelTwoNDYRandomScientistAlt](UAFNiaLynxUpgradeLevelTwoNDYRandomScientistAlt.md) · `PickGreeting` — "After a few seconds, the connection was successfully established. "This is $personName spe…"
  - [UAFNiaLynxUpgradeLevelTwoNDYPopulate](UAFNiaLynxUpgradeLevelTwoNDYPopulate.md) · `PopulateOptions`
  - [UAFNiaLynxUpgradeLevelTwoNDYIntro](UAFNiaLynxUpgradeLevelTwoNDYIntro.md) · `DialogOptionSelected` — "She looks at you with extreme suspicion. You see her look off screen, no doubt reading Nia…"
  - [UAFNiaLynxUpgradeLevelTwoNDYIntroCont](UAFNiaLynxUpgradeLevelTwoNDYIntroCont.md) · `DialogOptionSelected` — ""I mean Administrator Aurora." She clears her throat, dismissing your question. "Anyway, I…"
  - [UAFNiaLynxUpgradeLevelTwoNDYIntroCont1](UAFNiaLynxUpgradeLevelTwoNDYIntroCont1.md) · `DialogOptionSelected` — ""It's nothing too complicated; I just need you to bring me certain materials and also conf…"
  - [UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford](UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford.md) · `UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford`
  - [UAFNiaLynxUpgradeLevelTwoNDYDisableOption](UAFNiaLynxUpgradeLevelTwoNDYDisableOption.md) · `UAFNiaLynxUpgradeLevelTwoNDYDisableOptionIfNeeded`
  - [UAFNiaLynxUpgradeLevelTwoNDYCheckCanAffordKC](UAFNiaLynxUpgradeLevelTwoNDYCheckCanAffordKC.md) · `UAFLynxUpgradeLevelTwoNDYCheckCanAffordCC`
  - [UAFNiaLynxUpgradeLevelTwoNDYDisableKC](UAFNiaLynxUpgradeLevelTwoNDYDisableKC.md) · `UAFLynxUpgradeLevelTwoNDYDisableOptionIfNeededCC`
  - [UAFNiaLynxUpgradeLevelTwoNDYPopulateAlt](UAFNiaLynxUpgradeLevelTwoNDYPopulateAlt.md) · `PopulateOptions`
  - [UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsAlt](UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsAlt.md) · `DialogOptionSelected` — ""Here are the list of requirements if you need a refresher."…"
  - [UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsPrepare](UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsPrepare.md) · `DialogOptionSelected` — ""You have all the materials? Send it down to me and I'll get things started."…"
  - [UAFNiaLynxUpgradeStageTwoNDYSendMaterials](UAFNiaLynxUpgradeStageTwoNDYSendMaterials.md) · `DialogOptionSelected` — "You sent everything she asked of you. Not long after, she confirms the receipt of the mate…"
  - [UAFNiaLynxUpgradeStageTwoNDYMaterialsSent](UAFNiaLynxUpgradeStageTwoNDYMaterialsSent.md) · `DialogOptionSelected` — ""It's a computational matrix contained in a sub-processor. This is the reason why I asked …"
  - [UAFNiaLynxUpgradeStageTwoNDYMaterialsSentCont](UAFNiaLynxUpgradeStageTwoNDYMaterialsSentCont.md) · `DialogOptionSelected` — ""You can leave me alone now since your business here is done. I have an endless amount of …"
  - [UAFNiaLynxUpgradeStageTwoNDYEnd](UAFNiaLynxUpgradeStageTwoNDYEnd.md) · `DialogOptionSelected`
  - [UAFNiaLynxUpgradeLevelTwoNDYLackMaterials](UAFNiaLynxUpgradeLevelTwoNDYLackMaterials.md) · `DialogOptionSelected` — ""Is that so? Well, what are you waiting for? Get these materials; otherwise, I won't be ab…"
  - [UAFNiaLynxUpgradeLevelTwoNDYLackMaterialsLeave](UAFNiaLynxUpgradeLevelTwoNDYLackMaterialsLeave.md) · `DialogOptionSelected`
  - [UAFNiaLynxUpgradeLevelTwoReturnPopulate](UAFNiaLynxUpgradeLevelTwoReturnPopulate.md) · `PopulateOptions`
  - [UAFNiaLynxUpgradeLevelTwoReturnIntro](UAFNiaLynxUpgradeLevelTwoReturnIntro.md) · `DialogOptionSelected` — "You explain to her what happened at Nova Drive Yards. "She really does quick work, even no…"
  - [UAFNiaLynxUpgradeLevelTwoReturnIntroCont](UAFNiaLynxUpgradeLevelTwoReturnIntroCont.md) · `DialogOptionSelected` — "The Lynx was towed into Vermilion Station's service bay. "I'll complete the last step. Wor…"
  - [UAFNiaLynxUpgradeLevelTwoReturnIntroCont1](UAFNiaLynxUpgradeLevelTwoReturnIntroCont1.md) · `DialogOptionSelected` — "Detailed information of the Second Wind function appears on your screen.…"
  - [UAFNiaLynxUpgradeLevelTwoReturnIntroCont2](UAFNiaLynxUpgradeLevelTwoReturnIntroCont2.md) · `DialogOptionSelected` — ""Indeed. I'm quite sure it will be useful to you, captain. I would like to thank you again…"
  - [UAFNiaLynxUpgradeLevelTwoEnd](UAFNiaLynxUpgradeLevelTwoEnd.md) · `DialogOptionSelected`
- **Lynx Final Upgrade**
  - [UAFNiaLynxUpgradeLevelFinalPopulate](UAFNiaLynxUpgradeLevelFinalPopulate.md) · `PopulateOptions`
  - [UAFNiaLynxUpgradeLevelFinalIntro](UAFNiaLynxUpgradeLevelFinalIntro.md) · `DialogOptionSelected` — "You ask Nia why she looks distressed. She turns to you, a grim look on her face. "We have …"
  - [UAFNiaLynxUpgradeLevelFinalIntroCont](UAFNiaLynxUpgradeLevelFinalIntroCont.md) · `DialogOptionSelected` — ""Yes, in fact, I know who it is," she says decisively, sharply, almost mechanically so. "H…"
  - [UAFNiaLynxUpgradeLevelFinalIntroCont1](UAFNiaLynxUpgradeLevelFinalIntroCont1.md) · `DialogOptionSelected` — ""Prior to that, he was heavily involved in Project LYNX; however instead of generating bet…"
  - [UAFNiaLynxUpgradeLevelFinalIntroCont2](UAFNiaLynxUpgradeLevelFinalIntroCont2.md) · `DialogOptionSelected` — ""Untrue. I just couldn't let it go. I kept working, kept hoping... banking on the slim pro…"
  - [UAFNiaLynxUpgradeLevelFinalIntroCont3](UAFNiaLynxUpgradeLevelFinalIntroCont3.md) · `DialogOptionSelected` — "Nia's face brightens slightly. "Very good." Nia taps her console again, eager to send you …"
  - [UAFNiaLynxUpgradeLevelFinalIntroCont4](UAFNiaLynxUpgradeLevelFinalIntroCont4.md) · `DialogOptionSelected` — ""Thank you, captain. Good hunting." For once Nia does not give you her usual smile but a l…"
  - [UAFNiaLynxUpgradeLevelFinalIntroEnd](UAFNiaLynxUpgradeLevelFinalIntroEnd.md) · `DialogOptionSelected`
- **Lynx Final Mission Traitor Fleet**
  - [UAFNiaLynxUpgradeLevelFinalTheodoreFleetEncounter](UAFNiaLynxUpgradeLevelFinalTheodoreFleetEncounter.md) · `BeginFleetEncounter`
  - [UAFNiaLynxUpgradeLevelFinalTheodoreFleetEncounterAlt](UAFNiaLynxUpgradeLevelFinalTheodoreFleetEncounterAlt.md) · `BeginFleetEncounter`
  - [UAFNiaLynxUpgradeLevelFinalTheodoreFleetDialogAlt](UAFNiaLynxUpgradeLevelFinalTheodoreFleetDialogAlt.md) · `OpenCommLink`
  - [UAFNiaLynxUpgradeLevelFinalTheodoreFleetOptions](UAFNiaLynxUpgradeLevelFinalTheodoreFleetOptions.md) · `OpenCommLink` — ""Hmm, what's this? Did someone from the Federation send you to chase me?" He raises his br…"
  - [UAFNiaLynxUpgradeLevelFinalTheodoreFleetOptionFight](UAFNiaLynxUpgradeLevelFinalTheodoreFleetOptionFight.md) · `DialogOptionSelected` — "The man sneers at your response. "Do your worst! Those fools from the Federation are too s…"
  - [UAFNiaLynxUpgradeLevelFinalTheodoreFleetPostBattle](UAFNiaLynxUpgradeLevelFinalTheodoreFleetPostBattle.md) · `UAFProjectLynxFinalMission_CohenPostBattle` — "After destroying Cohen's flagship, your salvagers get to work leaving no piece of debris u…"
  - [UAFNiaLynxUpgradeLevelFinalTheodoreFleetPostBattleEnd](UAFNiaLynxUpgradeLevelFinalTheodoreFleetPostBattleEnd.md) · `DialogOptionSelected`
  - [UAFNiaLynxUpgradeLevelFinalReturnToVermilionPopulate](UAFNiaLynxUpgradeLevelFinalReturnToVermilionPopulate.md) · `PopulateOptions`
  - [UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntro](UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntro.md) · `DialogOptionSelected` — ""I see. So, you managed to retrieve the stolen data and documents. Excellent work, captain…"
  - [UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont](UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont.md) · `DialogOptionSelected` — ""I appreciate your initiative, but no need to worry about any extra work. Theodore seemed …"
  - [UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont1](UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont1.md) · `DialogOptionSelected` — ""Yes. I'm doing the final checks and removing any possible margin of error as we speak. Gi…"
  - [UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont2](UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont2.md) · `DialogOptionSelected` — ""I'm going to install the program remotely into the Lynx, no need to send it to the statio…"
  - [UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont3](UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont3.md) · `DialogOptionSelected` — ""And there you have it. I didn't expect that this day would come. I have witnessed its com…"
  - [UAFNiaLynxUpgradeLevelFinalEnd](UAFNiaLynxUpgradeLevelFinalEnd.md) · `DialogOptionSelected`

### Commented-out rules (disabled, not in the game)

- `#END Kitten - Lynx Business` · trigger `#UAFVN Random 50 100`

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$LynxUpgradeLevelOneCanProvideCC` | [UAFNiaLynxUpgradeLevelOneCheckCanAffordCC](UAFNiaLynxUpgradeLevelOneCheckCanAffordCC.md) | [UAFNiaLynxUpgradeLevelOneDisableCC](UAFNiaLynxUpgradeLevelOneDisableCC.md) |
| `$LynxUpgradeLevelOneCanProvideKC` | [UAFNiaLynxUpgradeLevelOneCheckCanAffordKC](UAFNiaLynxUpgradeLevelOneCheckCanAffordKC.md) | [UAFNiaLynxUpgradeLevelOneDisableKC](UAFNiaLynxUpgradeLevelOneDisableKC.md) |
| `$LynxUpgradeLevelTwoCanProvideCC` | [UAFNiaLynxUpgradeLevelTwoNDYCheckCanAffordKC](UAFNiaLynxUpgradeLevelTwoNDYCheckCanAffordKC.md) | [UAFNiaLynxUpgradeLevelTwoNDYDisableKC](UAFNiaLynxUpgradeLevelTwoNDYDisableKC.md) |
| `$UAFRandomScientistFirstInteraction` | [UAFNiaLynxUpgradeLevelTwoNDYIntroCont](UAFNiaLynxUpgradeLevelTwoNDYIntroCont.md) | [UAFNiaLynxUpgradeLevelTwoNDYPopulate](UAFNiaLynxUpgradeLevelTwoNDYPopulate.md), [UAFNiaLynxUpgradeLevelTwoNDYPopulateAlt](UAFNiaLynxUpgradeLevelTwoNDYPopulateAlt.md), [UAFNiaLynxUpgradeLevelTwoNDYRandomScientist](UAFNiaLynxUpgradeLevelTwoNDYRandomScientist.md), [UAFNiaLynxUpgradeLevelTwoNDYRandomScientistAlt](UAFNiaLynxUpgradeLevelTwoNDYRandomScientistAlt.md), [UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsAlt](UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsAlt.md) |
| `$UAF_ProjectLynxTraitorFleet` | – | [UAFNiaLynxUpgradeLevelFinalTheodoreFleetDialogAlt](UAFNiaLynxUpgradeLevelFinalTheodoreFleetDialogAlt.md), [UAFNiaLynxUpgradeLevelFinalTheodoreFleetEncounter](UAFNiaLynxUpgradeLevelFinalTheodoreFleetEncounter.md), [UAFNiaLynxUpgradeLevelFinalTheodoreFleetEncounterAlt](UAFNiaLynxUpgradeLevelFinalTheodoreFleetEncounterAlt.md) |
| `$canProvideMatsLynxNDY` | [UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford](UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford.md) | [UAFNiaLynxUpgradeLevelTwoNDYDisableOption](UAFNiaLynxUpgradeLevelTwoNDYDisableOption.md) |
| `$entity.UAF_ProjectLynxTraitorFleet` | – | [UAFNiaLynxUpgradeLevelFinalTheodoreFleetOptions](UAFNiaLynxUpgradeLevelFinalTheodoreFleetOptions.md) |
| `$entity.ignorePlayerCommRequests` | [UAFNiaLynxUpgradeLevelFinalTheodoreFleetOptionFight](UAFNiaLynxUpgradeLevelFinalTheodoreFleetOptionFight.md) | [UAFNiaLynxUpgradeLevelFinalTheodoreFleetDialogAlt](UAFNiaLynxUpgradeLevelFinalTheodoreFleetDialogAlt.md) |
| `$global.UAFLynxUpgradeLevelFinal` | [UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont3](UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont3.md) | [UAFNiaLynxUpgradeLevelFinalReturnToVermilionPopulate](UAFNiaLynxUpgradeLevelFinalReturnToVermilionPopulate.md) |
| `$global.UAFLynxUpgradeLevelFinalIntro` | [UAFNiaLynxUpgradeLevelFinalIntroCont4](UAFNiaLynxUpgradeLevelFinalIntroCont4.md) | [UAFNiaLynxUpgradeLevelFinalPopulate](UAFNiaLynxUpgradeLevelFinalPopulate.md) |
| `$global.UAFLynxUpgradeLevelFinalReturnToVermilion` | [UAFNiaLynxUpgradeLevelFinalTheodoreFleetPostBattle](UAFNiaLynxUpgradeLevelFinalTheodoreFleetPostBattle.md) | – |
| `$global.UAFLynxUpgradeLevelOne` | [UAFNiaLynxUpgradeLevelOneProceedCont](UAFNiaLynxUpgradeLevelOneProceedCont.md) | [UAFNiaLynxUpgradeLevelOnePopulate](UAFNiaLynxUpgradeLevelOnePopulate.md), [UAFNiaLynxUpgradeLevelTwoPopulate](UAFNiaLynxUpgradeLevelTwoPopulate.md) |
| `$global.UAFLynxUpgradeLevelTwo` | [UAFNiaLynxUpgradeLevelTwoReturnIntroCont1](UAFNiaLynxUpgradeLevelTwoReturnIntroCont1.md) | [UAFNiaLynxUpgradeLevelFinalPopulate](UAFNiaLynxUpgradeLevelFinalPopulate.md), [UAFNiaLynxUpgradeLevelTwoReturnPopulate](UAFNiaLynxUpgradeLevelTwoReturnPopulate.md) |
| `$global.UAFLynxUpgradeLevelTwoIntro` | [UAFNiaLynxUpgradeLevelTwoIntroCont2](UAFNiaLynxUpgradeLevelTwoIntroCont2.md) | [UAFNiaLynxUpgradeLevelTwoNDYPopulate](UAFNiaLynxUpgradeLevelTwoNDYPopulate.md), [UAFNiaLynxUpgradeLevelTwoNDYPopulateAlt](UAFNiaLynxUpgradeLevelTwoNDYPopulateAlt.md), [UAFNiaLynxUpgradeLevelTwoPopulate](UAFNiaLynxUpgradeLevelTwoPopulate.md) |
| `$global.UAFLynxUpgradeLevelTwoNDY` | [UAFNiaLynxUpgradeStageTwoNDYMaterialsSentCont](UAFNiaLynxUpgradeStageTwoNDYMaterialsSentCont.md) | [UAFNiaLynxUpgradeLevelTwoNDYPopulate](UAFNiaLynxUpgradeLevelTwoNDYPopulate.md), [UAFNiaLynxUpgradeLevelTwoNDYPopulateAlt](UAFNiaLynxUpgradeLevelTwoNDYPopulateAlt.md), [UAFNiaLynxUpgradeLevelTwoReturnPopulate](UAFNiaLynxUpgradeLevelTwoReturnPopulate.md) |
| `$global.UAFProjectLynxCohenFleetDialog` | [UAFNiaLynxUpgradeLevelFinalTheodoreFleetOptionFight](UAFNiaLynxUpgradeLevelFinalTheodoreFleetOptionFight.md) | [UAFNiaLynxUpgradeLevelFinalTheodoreFleetDialogAlt](UAFNiaLynxUpgradeLevelFinalTheodoreFleetDialogAlt.md), [UAFNiaLynxUpgradeLevelFinalTheodoreFleetEncounter](UAFNiaLynxUpgradeLevelFinalTheodoreFleetEncounter.md), [UAFNiaLynxUpgradeLevelFinalTheodoreFleetOptions](UAFNiaLynxUpgradeLevelFinalTheodoreFleetOptions.md) |
| `$global.UAFProjectLynxFinalMissionCohenFleetIsDead` | – | [UAFNiaLynxUpgradeLevelFinalReturnToVermilionPopulate](UAFNiaLynxUpgradeLevelFinalReturnToVermilionPopulate.md) |
| `$global.UAFProjectLynxFinalMissionPostCohenBattleDialog` | [UAFNiaLynxUpgradeLevelFinalTheodoreFleetPostBattle](UAFNiaLynxUpgradeLevelFinalTheodoreFleetPostBattle.md) | [UAFNiaLynxUpgradeLevelFinalTheodoreFleetPostBattle](UAFNiaLynxUpgradeLevelFinalTheodoreFleetPostBattle.md) |
| `$global.UAFProjectLynxMissionUpgradeOneProvideMaterials` | [UAFNiaLynxUpgradeLevelOneIntro](UAFNiaLynxUpgradeLevelOneIntro.md) | – |
| `$global.UAFProjectLynxMissionUpgradeTwoProvideMaterials` | [UAFNiaLynxUpgradeLevelTwoNDYIntroCont1](UAFNiaLynxUpgradeLevelTwoNDYIntroCont1.md) | – |
| `$global.uafLynxUnlockedFirstAbility` | [UAFNiaLynxUpgradeLevelOneProceedCont1](UAFNiaLynxUpgradeLevelOneProceedCont1.md) | – |
| `$global.uafLynxUnlockedSecondAbility` | [UAFNiaLynxUpgradeLevelTwoReturnIntroCont2](UAFNiaLynxUpgradeLevelTwoReturnIntroCont2.md) | – |
| `$global.uafLynxUnlockedThirdAbility` | [UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont2](UAFNiaLynxUpgradeLevelFinalReturnToVermilionIntroCont2.md) | – |
| `$global.uaf_kitten_problem` | – | [UAFNiaLynxUpgradeLevelFinalPopulate](UAFNiaLynxUpgradeLevelFinalPopulate.md), [UAFNiaLynxUpgradeLevelOnePopulate](UAFNiaLynxUpgradeLevelOnePopulate.md), [UAFNiaLynxUpgradeLevelTwoPopulate](UAFNiaLynxUpgradeLevelTwoPopulate.md) |
| `$player.rare_metals` | – | [UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford](UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford.md) |
| `$player.volatiles` | – | [UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford](UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford.md) |
| `$raremetalsReqNDYLynx` | [UAFNiaLynxUpgradeLevelTwoNDYIntroCont1](UAFNiaLynxUpgradeLevelTwoNDYIntroCont1.md), [UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsAlt](UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsAlt.md) | [UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford](UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford.md) |
| `$volatilesReqNDYLynx` | [UAFNiaLynxUpgradeLevelTwoNDYIntroCont1](UAFNiaLynxUpgradeLevelTwoNDYIntroCont1.md), [UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsAlt](UAFNiaLynxUpgradeLevelTwoNDYSendMaterialsAlt.md) | [UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford](UAFNiaLynxUpgradeLevelTwoNDYCheckCanAfford.md) |
