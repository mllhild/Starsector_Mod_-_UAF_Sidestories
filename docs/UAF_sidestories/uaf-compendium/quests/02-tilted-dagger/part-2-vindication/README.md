# Tilted Dagger (Yimie & Mizuki quest): Part 2: Vindication

_[Tilted Dagger (Yimie & Mizuki quest)](../README.md) · [All quest lines](../../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

### Chart 1: Tilted Dagger: Vindication … Method D - With Nexerelin nonsense

_Node names drop the shared prefix `UAFTiltedDaggerPartTwoMizukiMission` (so `UAFTiltedDaggerPartTwoMizukiMissionXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["UAFBarTiltedDaggerPartTwoInitialize"]
  n1["UAFBarTiltedDaggerPartTwoInitializeAlt"]
  n2["UAFTiltedDaggerPartTwoOptionStartPrelude"]
  n3["UAFTiltedDaggerPartTwoOptionStart"]
  n4["UAFTiltedDaggerPartTwoOptionStartAlt"]
  n5["UAFTiltedDaggerPartTwoOptionStartMissionAccepted"]
  n6["BriefingNeedMoreTime"]
  n7["BriefingNeedMoreTimeEnd"]
  n8["Briefing"]
  n9["BriefingCont"]
  n10["MethodA"]
  n11["MethodARaidStartTransponderCheckDisableIfNeeded"]
  n12["MethodARaidStart"]
  n13["MethodARaidFinishedA"]
  n14["MethodARaidFinishedB"]
  n15["MethodBInfiltration"]
  n16["MethodBInfiltrationFinished"]
  n17["MethodBRaidSkillCheckDisableIfNeeded"]
  n18["MethodBRaidMarineCheckDisableIfNeeded"]
  n19["MethodCContactAlexandra"]
  n20["MethodCContactActiveDisableIfNeeded"]
  n21["MethodCContactActiveResolutionDisableIfNeeded"]
  n22["UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionADisableIfNeeded"]
  n23["UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionA"]
  n24["UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionB"]
  n25["UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionConverged"]
  n26["MethodCContactAlexandraResolutionBegin"]
  n27["MethodCContactAlexandraResolutionOptA"]
  n28["MethodCContactAlexandraResolutionOptB"]
  n29["MethodCContactAlexandraFinished"]
  n30["MethodDNexerelinGovernorshipNonsense"]
  n31["MethodDNexerelinGovernorshipNonsenseDisableIfNeeded"]
  n32["MethodDNexerelinGovernorshipNonsenseIfOwnDisableIfNeeded"]
  n33["MethodDNexerelinGovernorshipNonsenseCont"]
  n34["MethodDNexerelinGovernorshipNonsenseFinished"]
  s0(["▶ Trigger: AddBarEvents"])
  s0 --> n0
  s0 --> n1
  s1(["▶ Trigger: UAFTiltedDaggerPartTwoNurRaidFinishedA"])
  s1 --> n13
  s2(["▶ Trigger: UAFTiltedDaggerPartTwoNurRaidFinishedB"])
  s2 --> n14
  n0 -->|"Rendezvous with Mizuki to discuss your next steps"| n2
  n1 -->|"Rendezvous with Mizuki to discuss your next steps (if !$player.UAFTiltedDaggerPartTwoNurM…"| n3
  n1 -->|"Rendezvous with Mizuki to discuss your next steps"| n4
  n1 -->|"Rendezvous with Mizuki to discuss your next steps"| n5
  n2 -->|"Proceed (if !$player.UAFTiltedDaggerPartTwoNurMizukiMissionIntroFirstTime)"| n3
  n2 -->|"Proceed"| n4
  n2 -->|"Proceed"| n5
  n3 -->|"#quot;Yes, let's do it.#quot;"| n8
  n3 -->|"#quot;I need time to prepare.#quot;"| n6
  n4 -->|"#quot;Yes. Let's start now.#quot;"| n8
  n4 -->|"#quot;I'm sorry, I still need time to prepare.#quot;"| n6
  n5 -->|"#quot;Yes. Let's start now.#quot;"| n8
  n5 -->|"#quot;I'm sorry, I still need time to prepare.#quot;"| n6
  n6 -->|"Leave"| n7
  n8 -->|"Continue listening"| n9
  n9 -->|"Full-frontal assault"| n10
  n9 -->|"Infiltration"| n15
  n9 -->|"Contact Alexandra"| n19
  n9 -->|"Order Yimie's transfer to your custody"| n30
  n9 -->|"#quot;I still need more time to prepare.#quot;"| n6
  f0{{"⚙ MethodA_RaidStartTransponderCheckDisableIfNeeded"}}
  f0 -.-> n11
  n9 -.-> f0
  f1{{"⚙ MethodB_RaidSkillCheckDisableIfNeeded"}}
  f1 -.-> n17
  n9 -.-> f1
  f2{{"⚙ MethodB_RaidMarineCheckDisableIfNeeded"}}
  f2 -.-> n18
  n9 -.-> f2
  f3{{"⚙ MethodC_AlexandraContactCheckDisableIfNeeded"}}
  f3 -.-> n20
  f3 -.-> n21
  n9 -.-> f3
  f4{{"⚙ MethodD_NexerelinGovernorshipCheckDisableIfNeeded"}}
  f4 -.-> n31
  f4 -.-> n32
  n9 -.-> f4
  n10 -->|"Start the raid"| n12
  n15 -->|"Continue"| n16
  n19 -->|"You explain to her that you’re confident in her innocence"| n23
  n19 -->|"You explain to her that you have leads on another suspect"| n24
  f5{{"⚙ UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionA_Alexand…"}}
  f5 -.-> n22
  n19 -.-> f5
  n23 -->|"#quot;Is there anything you can do?#quot;"| n25
  n24 -->|"#quot;Is there anything you can do?#quot;"| n25
  n25 -->|"Continue"| n26
  n26 -->|"Surrender the UAFS Resolution"| n27
  n26 -->|"Decline Alexandra's request"| n28
  n27 -->|"Continue"| n29
  n27 -->|"Continue"| n34
  n28 -->|"Continue"| n29
  n28 -->|"Continue"| n34
  n30 -->|"Proceed to the holding facility"| n33
  n33 -->|"Continue"| n29
  n33 -->|"Continue"| n34
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class n7 endNode
  class s0,s1,s2 startNode
```

### Chart 2: Yimie Rescued Converge … Post Confrontation Convergence

_Node names drop the shared prefix `UAFTiltedDaggerPartTwoMizukiMission` (so `UAFTiltedDaggerPartTwoMizukiMissionXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["UAFTiltedDaggerPartTwo_YimieRescued"]
  n1["YimieRescuedCont"]
  n2["YimieRescuedRestrainRoute"]
  n3["YimieRescuedRestrainRouteCont"]
  n4["YimieRescuedRestrainRouteCont1"]
  n5["YimieRescuedRestrainRouteOptionA"]
  n6["YimieRescuedRestrainRouteOptionB"]
  n7["YimieRescuedRestrainRouteOptionBadEndAlt"]
  n8["YimieRescuedRestrainRouteOptionBadEnd"]
  n9["YimieRescuedLeaveHerBeRoute"]
  n10["YimieRescuedLeaveHerBeRouteOptionTrustYimie"]
  n11["YimieRescuedLeaveHerBeRouteOptionAskMoreQuestions"]
  n12["YimieRescuedLeaveHerBeRoutePostInitialQuestions"]
  n13["YimieRescuedLeaveHerBeRoutePostInitialQuestionsCont"]
  n14["YimieRescuedLeaveHerBeRoutePostInitialQuestionsCont1"]
  n15["YimieRescuedLeaveHerBeRouteConfrontOptionA"]
  n16["YimieRescuedLeaveHerBeRouteConfrontOptionB"]
  n17["YimieRescuedLeaveHerBeRouteConfrontOptionC"]
  n18["YimieRescuedLeaveHerBeRouteConfrontOptionD"]
  n19["YimieRescuedLeaveHerBeRouteConfrontOptionDCont"]
  n20["YimieRescuedLeaveHerBeRouteConfrontOptionDBadEnd"]
  n21["YimieRescuedLeaveHerBeRouteConfrontOptionDBadEndAlt"]
  n22["YimieRescuedLeaveHerBeRouteConfrontOptionE"]
  n23["YimieRescuedLeaveHerBeRouteConfrontOptionECont"]
  n24["YimieRescuedLeaveHerBeRouteConfrontOptionEBadEnd"]
  n25["YimieRescuedLeaveHerBeRouteConfrontOptionEBadEndAlt"]
  n26["YimieRescuedLeaveHerBeRouteConfrontOptionF"]
  n27["YimieRescuedPostConfrontation"]
  n28["YimieRescuedPostConfrontationAlt"]
  n29["YimieRescuedPostConfrontationYimieDisableIfNeeded"]
  n30["YimieRescuedPostConfrontationMizukiDisableIfNeeded"]
  s0(["▶ Trigger: UAFTiltedDaggerPartTwo_YimieRescued"])
  s0 --> n0
  n0 -->|"Continue"| n1
  n1 -->|"Restrain Yimie"| n2
  n1 -->|"Leave her be"| n9
  n2 -->|"Continue"| n3
  n3 -->|"Try to calm her down"| n4
  n4 -->|"#quot;I'm trying to get your wings back, Yimie.#quot;"| n5
  n4 -->|"#quot;Commander Thompson, she's not the enemy.#quot;"| n6
  n5 -->|"Continue (if !$player.UAFTiltedDaggerPartTwoPostConfrontationMetYimieMizuki)"| n27
  n5 -->|"Continue (if $player.UAFTiltedDaggerPartTwoPostConfrontationMetYimieMizuki)"| n28
  n6 -->|"Throw her in the ship's prison cell (if $player.UAFTiltedDaggerPartTwoMethodCMetAlexandra)"| n7
  n6 -->|"Throw her in the ship's prison cell"| n8
  n9 -->|"#quot;Do you trust Yimie?#quot;"| n10
  n9 -->|"#quot;Anything I should know about?#quot;"| n11
  n10 -->|"#quot;I see...#quot;"| n12
  n11 -->|"#quot;Oh...#quot;"| n12
  n12 -->|"Continue"| n13
  n13 -->|"#quot;!!!#quot;"| n14
  n14 -->|"#quot;Commander Thompson, she is not the enemy.#quot;"| n15
  n14 -->|"#quot;I am on Mizuki's side.#quot;"| n16
  n14 -->|"#quot;Drawing a gun is not the sign of guilt-free conscience.#quot;"| n17
  n14 -->|"#quot;Commander Thompson, don't make this worse than it already is.#quot;"| n18
  n14 -->|"Signal to shoot Yimie"| n22
  n14 -->|"#quot;Yimie… Please hear us out.#quot;"| n26
  n15 -->|"Continue (if !$player.UAFTiltedDaggerPartTwoPostConfrontationMetYimieMizuki)"| n27
  n15 -->|"Continue (if $player.UAFTiltedDaggerPartTwoPostConfrontationMetYimieMizuki)"| n28
  n16 -->|"Continue (if !$player.UAFTiltedDaggerPartTwoPostConfrontationMetYimieMizuki)"| n27
  n16 -->|"Continue (if $player.UAFTiltedDaggerPartTwoPostConfrontationMetYimieMizuki)"| n28
  n17 -->|"Continue (if !$player.UAFTiltedDaggerPartTwoPostConfrontationMetYimieMizuki)"| n27
  n17 -->|"Continue (if $player.UAFTiltedDaggerPartTwoPostConfrontationMetYimieMizuki)"| n28
  n18 -->|"#quot;Don't do this.#quot;"| n19
  n19 -->|"#quot;...#quot;"| n20
  n19 -->|"#quot;...#quot; (if $player.UAFTiltedDaggerPartTwoMethodCMetAlexandra)"| n21
  n22 -->|"#quot;...#quot;"| n23
  n23 -->|"Continue"| n24
  n23 -->|"Continue (if $player.UAFTiltedDaggerPartTwoMethodCMetAlexandra)"| n25
  n26 -->|"Continue (if !$player.UAFTiltedDaggerPartTwoPostConfrontationMetYimieMizuki)"| n27
  n26 -->|"Continue (if $player.UAFTiltedDaggerPartTwoPostConfrontationMetYimieMizuki)"| n28
  x0>"↗ YimieRescuedPostConfrontationTalkYimie<br/>(chart 3)"]
  n27 -->|"Talk to Yimie"| x0
  x1>"↗ YimieRescuedPostConfrontationTalkYimieWith5PlusRep<br/>(chart 3)"]
  n27 -->|"Talk to Yimie (if UAFRelationCheck #quot;›#quot; 5)"| x1
  x2>"↗ YimieRescuedPostConfrontationTalkYimieWith10PlusRep<br/>(chart 3)"]
  n27 -->|"Talk to Yimie (if UAFRelationCheck #quot;›#quot; 10)"| x2
  x3>"↗ YimieRescuedPostConfrontationTalkMizuki<br/>(chart 4)"]
  n27 -->|"Talk to Mizuki (if !$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontati…"| x3
  x4>"↗ YimieRescuedPostConfrontationTalkMizukiAlt<br/>(chart 4)"]
  n27 -->|"Talk to Mizuki (if $player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontatio…"| x4
  x5>"↗ YimieRescuedPostConfrontationProceedTheHunt<br/>(chart 4)"]
  n27 -->|"#quot;I need more time to prepare.#quot;"| x5
  n28 -->|"Talk to Yimie"| x0
  n28 -->|"Talk to Yimie (if UAFRelationCheck #quot;›#quot; 5)"| x1
  n28 -->|"Talk to Yimie (if UAFRelationCheck #quot;›#quot; 10)"| x2
  n28 -->|"Talk to Mizuki (if !$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontati…"| x3
  n28 -->|"Talk to Mizuki (if $player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontatio…"| x4
  n28 -->|"#quot;I need more time to prepare.#quot;"| x5
  f0{{"⚙ UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationYimie"}}
  f0 -.-> n29
  n28 -.-> f0
  f1{{"⚙ UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationMizuki"}}
  f1 -.-> n30
  n28 -.-> f1
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class s0 startNode
```

### Chart 3: Yimie

_Node names drop the shared prefix `UAFTiltedDaggerPartTwoMizukiMission` (so `UAFTiltedDaggerPartTwoMizukiMissionXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["YimieRescuedPostConfrontationTalkYimie"]
  n1["YimieRescuedPostConfrontationTalkYimieWith5PlusRep"]
  n2["YimieRescuedPostConfrontationTalkYimieWith10PlusRep"]
  n3["YimieRescuedPostConfrontationTalkYimieOptions"]
  n4["YimieRescuedPostConfrontationTalkYimieOptionsCallYimieDisableIfNeeded"]
  n5["YimieRescuedPostConfrontationTalkYimieOptionsCallYimie"]
  n6["YimieRescuedPostConfrontationTalkYimieOptionsCallYimieCont"]
  n7["YimieRescuedPostConfrontationTalkYimieOptionsCallYimie10"]
  n8["YimieRescuedPostConfrontationTalkYimieOptionsCallYimie10Cont"]
  n9["YimieRescuedPostConfrontationTalkYimieOptionsCallYimie15"]
  n10["YimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont"]
  n11["YimieRescuedPostConfrontationTalkYimieOptionsCallYimie15ContAlt"]
  n12["YimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont1"]
  n13["YimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont2"]
  n14["YimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont3"]
  n15["YimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont4"]
  n16["YimieRescuedPostConfrontationTalkYimieOptionsCallYimieEsc"]
  x0>"↗ YimieRescuedPostConfrontation<br/>(chart 2)"]
  x0 -->|"Talk to Yimie"| n0
  x1>"↗ YimieRescuedPostConfrontationAlt<br/>(chart 2)"]
  x1 -->|"Talk to Yimie"| n0
  x0 -->|"Talk to Yimie"| n1
  x1 -->|"Talk to Yimie"| n1
  x0 -->|"Talk to Yimie"| n2
  x1 -->|"Talk to Yimie"| n2
  f0{{"⚙ UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkYi…"}}
  f0 -.-> n3
  f0 -.-> n16
  n0 -.-> f0
  n1 -.-> f0
  n2 -.-> f0
  n3 -->|"#quot;Yimie.#quot;"| n5
  n3 -->|"#quot;Yimie.#quot; (if UAFRelationCheck #quot;›#quot; 10)"| n7
  n3 -->|"#quot;Yimie.#quot; (if UAFRelationCheck #quot;›#quot; 15)"| n9
  f1{{"⚙ UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkYi…"}}
  f1 -.-> n4
  n3 -.-> f1
  n5 -->|"#quot;...#quot;"| n6
  n6 -.-> f0
  n7 -->|"#quot;You’re welcome.#quot;"| n8
  n8 -.-> f0
  n9 -->|"#quot;You’re welcome.#quot;"| n10
  n9 -->|"#quot;You’re welcome.#quot; (if $player.UAFTiltedDaggerPartTwoLeaveYimieBeAskAnythingAbout)"| n11
  n10 -.-> f0
  n11 -->|"#quot;Can you tell me about Test Flight Six?#quot;"| n12
  n12 -->|"#quot;Sounds like quite the kill.#quot;"| n13
  n13 -->|"#quot;There’s more to this story, isn’t there?#quot;"| n14
  n14 -->|"Continue listening"| n15
  n15 -.-> f0
  n16 -->|"Back (if !$player.UAFTiltedDaggerPartTwoPostConfrontationMetYimieMizuki)"| x0
  n16 -->|"Back (if $player.UAFTiltedDaggerPartTwoPostConfrontationMetYimieMizuki)"| x1
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
```

### Chart 4: Mizuki … Surrendered already or cleverly hidden somewhere

_Node names drop the shared prefix `UAFTiltedDaggerPartTwoMizukiMission` (so `UAFTiltedDaggerPartTwoMizukiMissionXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["YimieRescuedPostConfrontationTalkMizuki"]
  n1["YimieRescuedPostConfrontationTalkMizukiAlt"]
  n2["YimieRescuedPostConfrontationTalkMizukiOptionsA"]
  n3["YimieRescuedPostConfrontationTalkMizukiOptionsSelectedADisableIfNeeded"]
  n4["YimieRescuedPostConfrontationTalkMizukiOptionsSelectedA"]
  n5["YimieRescuedPostConfrontationTalkMizukiOptionsSelectedACont"]
  n6["YimieRescuedPostConfrontationTalkMizukiOptionsB"]
  n7["YimieRescuedPostConfrontationTalkMizukiOptionsSelectedBDisableIfNeeded"]
  n8["YimieRescuedPostConfrontationTalkMizukiOptionsSelectedB"]
  n9["YimieRescuedPostConfrontationTalkMizukiOptionsSelectedBCont"]
  n10["YimieRescuedPostConfrontationTalkMizukiOptionsC"]
  n11["YimieRescuedPostConfrontationTalkMizukiOptionsSelectedCDisableIfNeeded"]
  n12["YimieRescuedPostConfrontationTalkMizukiOptionsSelectedC"]
  n13["YimieRescuedPostConfrontationTalkMizukiOptionsSelectedCCont"]
  n14["YimieRescuedPostConfrontationTalkYimieOptionsCallMizukiEsc"]
  n15["YimieRescuedPostConfrontationProceedTheHunt"]
  n16["YimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandra"]
  n17["YimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandraVoysMeyl"]
  n18["YimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandraEnd"]
  n19["YimieRescuedPostConfrontationEndMetAlexandra"]
  n20["YimieRescuedPostConfrontationEndNoZeppy"]
  x0>"↗ YimieRescuedPostConfrontation<br/>(chart 2)"]
  x0 -->|"Talk to Mizuki"| n0
  x1>"↗ YimieRescuedPostConfrontationAlt<br/>(chart 2)"]
  x1 -->|"Talk to Mizuki"| n0
  x0 -->|"Talk to Mizuki"| n1
  x1 -->|"Talk to Mizuki"| n1
  x0 -->|"#quot;I need more time to prepare.#quot;"| n15
  x1 -->|"#quot;I need more time to prepare.#quot;"| n15
  f0{{"⚙ UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMi…"}}
  f0 -.-> n2
  f0 -.-> n3
  f0 -.-> n6
  f0 -.-> n7
  f0 -.-> n10
  f0 -.-> n11
  f0 -.-> n14
  n0 -.-> f0
  n1 -.-> f0
  n2 -->|"#quot;Level with me. Tell me about yourself. And don’t dress it up.#quot;"| n4
  n4 -->|"#quot;I see.#quot;"| n5
  n5 -.-> f0
  n6 -->|"#quot;Why the attitude?#quot;"| n8
  n8 -->|"#quot;Fair enough.#quot;"| n9
  n9 -.-> f0
  n10 -->|"#quot;You didn’t actually sell us out did you?#quot;"| n12
  n12 -->|"#quot;Okay, I believe you.#quot;"| n13
  n13 -.-> f0
  n14 -->|"Back (if !$player.UAFTiltedDaggerPartTwoPostConfrontationMetYimieMizuki)"| x0
  n14 -->|"Back (if $player.UAFTiltedDaggerPartTwoPostConfrontationMetYimieMizuki)"| x1
  n15 -->|"#quot;I won't.#quot; (if !$global.UAFTiltedDaggerPartTwo_AlexandraResolutionSurrender score:1000; P…"| n16
  n15 -->|"#quot;I won't.#quot; (if $global.UAFTiltedDaggerPartTwo_AlexandraResolutionSurrender; #!PlayerFleet…"| n19
  n15 -->|"#quot;I won't.#quot; (if !PlayerFleetHasShipWithId UAF_Tilted_Dagger_Zepporia; !$global.UAFTiltedDa…"| n20
  n16 -->|"Open the message"| n17
  n17 -->|"Close the message"| n18
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
```


## Events

- **Tilted Dagger: Vindication**
  - [UAFBarTiltedDaggerPartTwoInitialize](UAFBarTiltedDaggerPartTwoInitialize.md) · `AddBarEvents`
  - [UAFBarTiltedDaggerPartTwoInitializeAlt](UAFBarTiltedDaggerPartTwoInitializeAlt.md) · `AddBarEvents`
  - [UAFTiltedDaggerPartTwoOptionStartPrelude](UAFTiltedDaggerPartTwoOptionStartPrelude.md) · `DialogOptionSelected` — "This mission is a time sensitive situation and requires your utmost attention. Do you want…"
  - [UAFTiltedDaggerPartTwoOptionStart](UAFTiltedDaggerPartTwoOptionStart.md) · `DialogOptionSelected` — "You head over to Mizuki’s table and have a seat. She immediately begins filling you in on …"
  - [UAFTiltedDaggerPartTwoOptionStartAlt](UAFTiltedDaggerPartTwoOptionStartAlt.md) · `DialogOptionSelected` — "You head over to Mizuki’s table and have a seat. She gave you a stern look. "I believe tha…"
  - [UAFTiltedDaggerPartTwoOptionStartMissionAccepted](UAFTiltedDaggerPartTwoOptionStartMissionAccepted.md) · `DialogOptionSelected` — "You head over to Mizuki’s table and have a seat. You can tell that she's annoyed. "Have yo…"
  - [UAFTiltedDaggerPartTwoMizukiMissionBriefingNeedMoreTime](UAFTiltedDaggerPartTwoMizukiMissionBriefingNeedMoreTime.md) · `DialogOptionSelected` — ""I know everyone needs time, but right now, it's not on our side." OR "Do not test my pati…"
  - [UAFTiltedDaggerPartTwoMizukiMissionBriefingNeedMoreTimeEnd](UAFTiltedDaggerPartTwoMizukiMissionBriefingNeedMoreTimeEnd.md) · `DialogOptionSelected`
- **Mission intel tracker will pop here**
  - [UAFTiltedDaggerPartTwoMizukiMissionBriefing](UAFTiltedDaggerPartTwoMizukiMissionBriefing.md) · `DialogOptionSelected` — ""Yimie is being held in a holding facility near the spaceport. Relatively speaking, it’s r…"
- **Present the players number of options and time to prepare**
  - [UAFTiltedDaggerPartTwoMizukiMissionBriefingCont](UAFTiltedDaggerPartTwoMizukiMissionBriefingCont.md) · `DialogOptionSelected` — ""Firstly, a full-frontal assault. I’d estimate we’d need somewhere around several companie…"
- **Method A - Raid**
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodA](UAFTiltedDaggerPartTwoMizukiMissionMethodA.md) · `DialogOptionSelected` — "You are confident in your fleet's ground teams and begin planning a frontal assault.…"
- **Add a checker for a hard cap 150 marines or so**
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodARaidStartTransponderCheckDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionMethodARaidStartTransponderCheckDisableIfNeeded.md) · `UAFTiltedDaggerPartTwoMizukiMissionMethodA_RaidStartTransponderCheckDisableIfNeeded`
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodARaidStart](UAFTiltedDaggerPartTwoMizukiMissionMethodARaidStart.md) · `DialogOptionSelected` — "The troops do a thorough check of their gear before making for their transports and it isn…"
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodARaidFinishedA](UAFTiltedDaggerPartTwoMizukiMissionMethodARaidFinishedA.md) · `UAFTiltedDaggerPartTwoNurRaidFinishedA` — "Yimie Thompson has been extracted. Unfortunately, it's impossible to keep an operation of …"
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodARaidFinishedB](UAFTiltedDaggerPartTwoMizukiMissionMethodARaidFinishedB.md) · `UAFTiltedDaggerPartTwoNurRaidFinishedB` — "Yimie Thompson has been extracted. Unfortunately, it's impossible to keep an operation of …"
- **Method B - Infiltration**
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodBInfiltration](UAFTiltedDaggerPartTwoMizukiMissionMethodBInfiltration.md) · `DialogOptionSelected` — "You decide a swift infiltration will work. You watch as your infiltration team's shuttle m…"
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodBInfiltrationFinished](UAFTiltedDaggerPartTwoMizukiMissionMethodBInfiltrationFinished.md) · `DialogOptionSelected` — "A group of heavily armed private security mercenaries flood out of the shuttle and secure …"
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodBRaidSkillCheckDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionMethodBRaidSkillCheckDisableIfNeeded.md) · `UAFTiltedDaggerPartTwoMizukiMissionMethodB_RaidSkillCheckDisableIfNeeded`
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodBRaidMarineCheckDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionMethodBRaidMarineCheckDisableIfNeeded.md) · `UAFTiltedDaggerPartTwoMizukiMissionMethodB_RaidMarineCheckDisableIfNeeded`
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandra](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandra.md) · `DialogOptionSelected` — "You tell Mizuki you’d like to try something first. Leaving Mizuki to plot out plan B, you …"
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactActiveDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactActiveDisableIfNeeded.md) · `UAFTiltedDaggerPartTwoMizukiMissionMethodC_AlexandraContactCheckDisableIfNeeded`
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactActiveResolutionDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactActiveResolutionDisableIfNeeded.md) · `UAFTiltedDaggerPartTwoMizukiMissionMethodC_AlexandraContactCheckDisableIfNeeded`
  - [UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionADisableIfNeeded](UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionADisableIfNeeded.md) · `UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionA_AlexandraDisableIfNeeded`
  - [UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionA](UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionA.md) · `DialogOptionSelected` — ""Clearly… Why else would you?" She ponders for a moment. "Still," Her eyes study you for a…"
  - [UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionB](UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionB.md) · `DialogOptionSelected` — "Alexandra raises an eyebrow, "Really now?" She folds her arms. "That puts me in a difficul…"
  - [UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionConverged](UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionConverged.md) · `DialogOptionSelected` — ""Tell you what, you can continue your investigation on the condition that one of my men is…"
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionBegin](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionBegin.md) · `DialogOptionSelected` — ""Ah. Before you go, I have another matter to discuss with you. I see you have the Resoluti…"
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionOptA](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionOptA.md) · `DialogOptionSelected` — ""You have my thanks, starfarer. My people will secure it immediately and ensure a smooth t…"
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionOptB](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionOptB.md) · `DialogOptionSelected` — ""I see... That will be all then, starfarer. Do see yourself out." After only a few minutes…"
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraFinished](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraFinished.md) · `DialogOptionSelected` — "With Yimie now in your custody, you rendezvous with Mizuki aboard your flagship.…"
- **Method D - With Nexerelin nonsense**
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsense](UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsense.md) · `DialogOptionSelected` — "After contemplating for a moment, you tell her that such a hassle isn’t really necessary. …"
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseDisableIfNeeded.md) · `UAFTiltedDaggerPartTwoMizukiMissionMethodD_NexerelinGovernorshipCheckDisableIfNeeded`
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseIfOwnDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseIfOwnDisableIfNeeded.md) · `UAFTiltedDaggerPartTwoMizukiMissionMethodD_NexerelinGovernorshipCheckDisableIfNeeded`
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseCont](UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseCont.md) · `DialogOptionSelected` — "The guards salute you as you stride straight through the front door and to the holding are…"
  - [UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseFinished](UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseFinished.md) · `DialogOptionSelected` — "With Yimie now in your custody, you rendezvous with Mizuki aboard your flagship…"
- **Yimie Rescued Converge**
  - [UAFTiltedDaggerPartTwo_YimieRescued](UAFTiltedDaggerPartTwo_YimieRescued.md) · `UAFTiltedDaggerPartTwo_YimieRescued` — "You decide to process Yimie through medical before meeting her with Mizuki, giving you a m…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedCont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedCont.md) · `DialogOptionSelected` — "A few moments pass on the bridge of your flagship when you hear your security chief call y…"
- **Restrained Yimie route**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRoute](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRoute.md) · `DialogOptionSelected` — "Before you can ask Mizuki to tell you more. The electronic door slides open with a whoosh.…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteCont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteCont.md) · `DialogOptionSelected` — "Yimie enters the bridge, displeased. "And here I thought you trusted me, $playerName?!" Sh…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteCont1](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteCont1.md) · `DialogOptionSelected` — ""Stay back!" Yimie yells. With her right hand, she holds a marine’s sidearm. Her other han…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionA](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionA.md) · `DialogOptionSelected` — "A long, tense moment passes. Everything on the bridge seems frozen in time, save for Yimie…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionB](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionB.md) · `DialogOptionSelected` — "Something within Yimie snaps at that very moment, and she pulls the trigger. With a resoun…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionBadEndAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionBadEndAlt.md) · `DialogOptionSelected` — "Leaving her in the brig could cause some problems later down the line, so you ditch her so…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionBadEnd](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionBadEnd.md) · `DialogOptionSelected` — "Leaving her in the brig could cause some problems later down the line, so you ditch her so…"
- **Leave Yimie be route**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoute](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoute.md) · `DialogOptionSelected` — ""Understood, $PlayerSirOrMadam." The security chief relays your orders to the marines guar…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteOptionTrustYimie](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteOptionTrustYimie.md) · `DialogOptionSelected` — "She gives you a brief glance before looking straight ahead. "...She's a good pilot. I have…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteOptionAskMoreQuestions](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteOptionAskMoreQuestions.md) · `DialogOptionSelected` — "She ponders for a moment. "Test Flight Six. Before the Resolution, she and another pilot w…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestions](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestions.md) · `DialogOptionSelected` — "Before you can ask Mizuki to tell you more. The electronic door slides open with a whoosh.…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestionsCont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestionsCont.md) · `DialogOptionSelected` — "Yimie swaggers in, flanked by two marines and smiling brightly at you. She jogs toward you…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestionsCont1](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRoutePostInitialQuestionsCont1.md) · `DialogOptionSelected` — "Her dialogue is cut short by Yimie’s fist. Your security chief orders the marines to separ…"
- **Goddamnit Venri, this is fucking cancer, I hope you step on a LEGO - Mayu**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionA](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionA.md) · `DialogOptionSelected` — "She hesitates, the rage still etched on her face. "You would go this far to give her the b…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionB](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionB.md) · `DialogOptionSelected` — ""Then whose fault is it? Mine!?" Her fingers tighten slightly on the trigger. "And I suppo…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionC](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionC.md) · `DialogOptionSelected` — "Yimie scoffs. "If it means taking this traitor down with me, then it'll all be worth it." …"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionD](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionD.md) · `DialogOptionSelected` — "Yimie’s eyes lock onto her target. For a moment you see her stiffen at your words. Her fac…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDCont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDCont.md) · `DialogOptionSelected` — ""Don't do anything you’ll regret." Mizuki says, hands held high. "I won’t." She says as th…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDBadEnd](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDBadEnd.md) · `DialogOptionSelected` — "Yimie Thompson and Mizuki Yamazaki are dead.…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDBadEndAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDBadEndAlt.md) · `DialogOptionSelected` — "Yimie Thompson and Mizuki Yamazaki are dead. Alexandra Yamato has been informed of this in…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionE](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionE.md) · `DialogOptionSelected` — "The moment you give the hand gesture ordering your security to open fire, Yimie is the fir…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionECont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionECont.md) · `DialogOptionSelected` — "As your crew sorts through the aftermath of the situation, you report the incident back to…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionEBadEnd](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionEBadEnd.md) · `DialogOptionSelected` — "Yimie Thompson and Mizuki Yamazaki are dead.…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionEBadEndAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionEBadEndAlt.md) · `DialogOptionSelected` — "Yimie Thompson and Mizuki Yamazaki are dead. Alexandra Yamato has been informed of this in…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionF](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionF.md) · `DialogOptionSelected` — "She hesitates, the rage still etched on her face. "You would go this far to give her the b…"
- **Post Confrontation Convergence**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontation](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontation.md) · `DialogOptionSelected` — "After a moment of looking at her, she slumps down, a complex expression on her face. The m…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationAlt.md) · `DialogOptionSelected` — "Yimie and Mizuki appears to be busy with their own thing, Mizuki is prepping up her combat…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationYimieDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationYimieDisableIfNeeded.md) · `UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationYimie`
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationMizukiDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationMizukiDisableIfNeeded.md) · `UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationMizuki`
- **Yimie**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimie](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimie.md) · `DialogOptionSelected` — "As you approach, Yimie sees you after getting looked at by the medical team. "Thanks." She…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieWith5PlusRep](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieWith5PlusRep.md) · `DialogOptionSelected` — "As you approach, Yimie sees you after getting looked at by the medical team. "Thanks." She…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieWith10PlusRep](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieWith10PlusRep.md) · `DialogOptionSelected` — "As you approach, Yimie sees you after getting looked at by the medical team. "Thanks." She…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptions](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptions.md) · `UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkYimieOptions`
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimieDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimieDisableIfNeeded.md) · `UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkYimieOptionsDisableIfNeeded`
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie.md) · `DialogOptionSelected` — "She turns to you, meeting your gaze, eyes filled with complex thoughts. "I…" Her mouth ope…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimieCont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimieCont.md) · `DialogOptionSelected`
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie10](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie10.md) · `DialogOptionSelected` — "She turns to you, meeting your gaze, eyes filled with complex thoughts. "I…" Her mouth ope…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie10Cont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie10Cont.md) · `DialogOptionSelected`
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15.md) · `DialogOptionSelected` — "She turns to you, meeting your gaze, eyes filled with complex thoughts. "I…" Her mouth ope…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont.md) · `DialogOptionSelected` — "Yimie looks quite embarassed.…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15ContAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15ContAlt.md) · `DialogOptionSelected` — "Yimie looks quite embarassed.…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont1](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont1.md) · `DialogOptionSelected` — "Yimie makes a complex face. "We were just racing. Earlier patrols cleared the test flight …"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont2](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont2.md) · `DialogOptionSelected` — "Yimie sighs.…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont3](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont3.md) · `DialogOptionSelected` — ""You catch on quick." Yimie says regretfully. "Ian was never the same after that. He’d fre…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont4](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15Cont4.md) · `DialogOptionSelected` — ""If I had been faster, I would have been there first. Maybe Ian wouldn’t have lost his tri…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimieEsc](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimieEsc.md) · `UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkYimieOptions`
- **Mizuki**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizuki](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizuki.md) · `DialogOptionSelected` — "As you approach Mizuki who looks just a little bit worse for wear. She gives you a look, b…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiAlt.md) · `DialogOptionSelected` — "She crosses her arm. "So, was there anything else you want to talk about?"…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsA](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsA.md) · `UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizukiOptions`
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedADisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedADisableIfNeeded.md) · `UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizukiOptions`
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedA](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedA.md) · `DialogOptionSelected` — ""Busybody, aren’t you?" She says exasperated. "Fine, I’ll bite. My family was military. Ha…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedACont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedACont.md) · `DialogOptionSelected`
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsB](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsB.md) · `UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizukiOptions`
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedBDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedBDisableIfNeeded.md) · `UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizukiOptions`
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedB](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedB.md) · `DialogOptionSelected` — ""You know how it is," she says looking up at you. "You’re in command. You need to act a ce…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedBCont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedBCont.md) · `DialogOptionSelected`
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsC](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsC.md) · `UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizukiOptions`
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedCDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedCDisableIfNeeded.md) · `UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizukiOptions`
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedC](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedC.md) · `DialogOptionSelected` — ""If I said 'no', would you believe me?" Mizuki raises an eyebrow. "Whether or not you beli…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedCCont](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedCCont.md) · `DialogOptionSelected`
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallMizukiEsc](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallMizukiEsc.md) · `UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizukiOptions`
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationProceedTheHunt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationProceedTheHunt.md) · `DialogOptionSelected` — "With the tension between the two officers lightened, you let them know that you need to ma…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandra](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandra.md) · `DialogOptionSelected` — "You receive a chime on your TriPad. "$PlayerSirOrMadam, Aurorans have seized the Resolutio…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandraVoysMeyl](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandraVoysMeyl.md) · `DialogOptionSelected`
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandraEnd](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandraEnd.md) · `DialogOptionSelected` — "The message ends, and with it, so does your custody of the Resolution.…"
- **Surrendered already or cleverly hidden somewhere**
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndMetAlexandra](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndMetAlexandra.md) · `DialogOptionSelected` — "It doesn't take long for the crew to get settled after the confrontation is over. You have…"
  - [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndNoZeppy](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndNoZeppy.md) · `DialogOptionSelected` — "It doesn't take long for the crew to get settled after the confrontation is over. You have…"

### Commented-out rules (disabled, not in the game)

- `#Method C - Contact Alexandra` · trigger `#Requires the UAFS Resolution - apply the surrender dialog later`

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$global.UAFTiltedDaggerMissionPartOne_Completed` | – | [UAFBarTiltedDaggerPartTwoInitialize](UAFBarTiltedDaggerPartTwoInitialize.md), [UAFBarTiltedDaggerPartTwoInitializeAlt](UAFBarTiltedDaggerPartTwoInitializeAlt.md) |
| `$global.UAFTiltedDaggerMissionPartTwo_Completed` | [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontation](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontation.md) | [UAFBarTiltedDaggerPartTwoInitialize](UAFBarTiltedDaggerPartTwoInitialize.md), [UAFBarTiltedDaggerPartTwoInitializeAlt](UAFBarTiltedDaggerPartTwoInitializeAlt.md) |
| `$global.UAFTiltedDaggerMissionPartTwo_Failed` | [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDBadEnd](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDBadEnd.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDBadEndAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDBadEndAlt.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionEBadEnd](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionEBadEnd.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionEBadEndAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionEBadEndAlt.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionBadEnd](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionBadEnd.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionBadEndAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionBadEndAlt.md) | – |
| `$global.UAFTiltedDaggerMissionPartTwo_FailedYimieAndMizukiDead` | [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionEBadEnd](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionEBadEnd.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionEBadEndAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionEBadEndAlt.md) | – |
| `$global.UAFTiltedDaggerMissionPartTwo_FailedYimieApprehended` | [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionBadEnd](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionBadEnd.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionBadEndAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionBadEndAlt.md) | – |
| `$global.UAFTiltedDaggerMissionPartTwo_FailedYimieReckless` | [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDBadEnd](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDBadEnd.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDBadEndAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDBadEndAlt.md) | – |
| `$global.UAFTiltedDaggerPartTwo_AlexandraResolutionSurrender` | [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraFinished](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraFinished.md) | [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandra](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandra.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndMetAlexandra](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndMetAlexandra.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndNoZeppy](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndNoZeppy.md) |
| `$global.UAFTiltedDaggerPartTwo_AlexandraResolutionSurrenderInvoluntary` | [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionOptB](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionOptB.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandraEnd](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationEndHasZeppyButNotMetAlexandraEnd.md) | – |
| `$global.UAFTiltedDaggerPartTwo_AlexandraResolutionSurrenderVoluntary` | [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionOptA](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandraResolutionOptA.md) | – |
| `$global.UAFTiltedDaggerPartTwo_MizukiNurYimieRescued` | [UAFTiltedDaggerPartTwoMizukiMissionMethodARaidFinishedA](UAFTiltedDaggerPartTwoMizukiMissionMethodARaidFinishedA.md), [UAFTiltedDaggerPartTwoMizukiMissionMethodARaidFinishedB](UAFTiltedDaggerPartTwoMizukiMissionMethodARaidFinishedB.md), [UAFTiltedDaggerPartTwoMizukiMissionMethodBInfiltrationFinished](UAFTiltedDaggerPartTwoMizukiMissionMethodBInfiltrationFinished.md), [UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseCont](UAFTiltedDaggerPartTwoMizukiMissionMethodDNexerelinGovernorshipNonsenseCont.md), [UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionConverged](UAFTiltedDaggerPartTwoMizukiNurMissionOperationMethodCOptionConverged.md) | [UAFBarTiltedDaggerPartTwoInitialize](UAFBarTiltedDaggerPartTwoInitialize.md), [UAFBarTiltedDaggerPartTwoInitializeAlt](UAFBarTiltedDaggerPartTwoInitializeAlt.md) |
| `$global.UAFTiltedDaggerPartTwo_MizukiNurYimieRescuedDebrief` | [UAFTiltedDaggerPartTwo_YimieRescued](UAFTiltedDaggerPartTwo_YimieRescued.md) | [UAFTiltedDaggerPartTwo_YimieRescued](UAFTiltedDaggerPartTwo_YimieRescued.md) |
| `$market.id` | – | [UAFBarTiltedDaggerPartTwoInitialize](UAFBarTiltedDaggerPartTwoInitialize.md), [UAFBarTiltedDaggerPartTwoInitializeAlt](UAFBarTiltedDaggerPartTwoInitializeAlt.md) |
| `$player.UAFTiltedDaggerIntroPreludeFirstTime` | [UAFTiltedDaggerPartTwoOptionStartPrelude](UAFTiltedDaggerPartTwoOptionStartPrelude.md) | [UAFBarTiltedDaggerPartTwoInitialize](UAFBarTiltedDaggerPartTwoInitialize.md), [UAFBarTiltedDaggerPartTwoInitializeAlt](UAFBarTiltedDaggerPartTwoInitializeAlt.md) |
| `$player.UAFTiltedDaggerPartTwoLeaveYimieBeAskAnythingAbout` | [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteOptionAskMoreQuestions](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteOptionAskMoreQuestions.md) | [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15ContAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15ContAlt.md) |
| `$player.UAFTiltedDaggerPartTwoMethodCMetAlexandra` | [UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandra](UAFTiltedDaggerPartTwoMizukiMissionMethodCContactAlexandra.md) | [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDBadEndAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionDBadEndAlt.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionEBadEndAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedLeaveHerBeRouteConfrontOptionEBadEndAlt.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionBadEndAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedRestrainRouteOptionBadEndAlt.md) |
| `$player.UAFTiltedDaggerPartTwoNurMizukiMissionIntroFirstTime` | [UAFTiltedDaggerPartTwoOptionStart](UAFTiltedDaggerPartTwoOptionStart.md) | [UAFTiltedDaggerPartTwoOptionStart](UAFTiltedDaggerPartTwoOptionStart.md) |
| `$player.UAFTiltedDaggerPartTwoPostConfrontationMetYimieMizuki` | [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontation](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontation.md) | [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontation](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontation.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationAlt.md) |
| `$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationCallYimieName` | [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie10](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie10.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimie15.md) | [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimieDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptionsCallYimieDisableIfNeeded.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationYimieDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationYimieDisableIfNeeded.md) |
| `$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationMizukiAsked` | – | [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizuki](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizuki.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiAlt](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiAlt.md) |
| `$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizuki` | [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedA](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedA.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedB](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedB.md), [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedC](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedC.md) | [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationMizukiDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationMizukiDisableIfNeeded.md) |
| `$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizukiA` | [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedA](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedA.md) | [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedADisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedADisableIfNeeded.md) |
| `$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizukiB` | [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedB](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedB.md) | [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedBDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedBDisableIfNeeded.md) |
| `$player.UAFTiltedDaggerPartTwoYimiePostRescueOperationPostConfrontationTalkMizukiC` | [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedC](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedC.md) | [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedCDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkMizukiOptionsSelectedCDisableIfNeeded.md) |
| `$player.UAFTiltedDaggerPartTwo_YimiePostRescueOperationPostConfrontationCallYimieName` | – | [UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptions](UAFTiltedDaggerPartTwoMizukiMissionYimieRescuedPostConfrontationTalkYimieOptions.md) |
| `$player.transponderOn` | – | [UAFTiltedDaggerPartTwoMizukiMissionMethodARaidStartTransponderCheckDisableIfNeeded](UAFTiltedDaggerPartTwoMizukiMissionMethodARaidStartTransponderCheckDisableIfNeeded.md) |
| `$raidContinueTrigger` | [UAFTiltedDaggerPartTwoMizukiMissionMethodARaidStart](UAFTiltedDaggerPartTwoMizukiMissionMethodARaidStart.md) | – |
| `$raidDifficulty` | [UAFTiltedDaggerPartTwoMizukiMissionMethodARaidStart](UAFTiltedDaggerPartTwoMizukiMissionMethodARaidStart.md) | – |
| `$raidGoBackTrigger` | [UAFTiltedDaggerPartTwoMizukiMissionMethodARaidStart](UAFTiltedDaggerPartTwoMizukiMissionMethodARaidStart.md) | – |
| `$raidRestrictToTrigger` | [UAFTiltedDaggerPartTwoMizukiMissionMethodARaidStart](UAFTiltedDaggerPartTwoMizukiMissionMethodARaidStart.md) | – |
