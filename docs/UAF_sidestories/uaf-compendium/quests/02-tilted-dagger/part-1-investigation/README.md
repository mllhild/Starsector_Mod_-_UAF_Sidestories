# Tilted Dagger (Yimie & Mizuki quest): Part 1: Investigation

_[Tilted Dagger (Yimie & Mizuki quest)](../README.md) · [All quest lines](../../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

### Chart 1: (no section header) … Main Option C Bad end - DONE

_Node names drop the shared prefix `UAFTiltedDaggerPartOne` (so `UAFTiltedDaggerPartOneXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["UAFBarTiltedDaggerPartOneInitialize"]
  n1["OptionStart"]
  n2["YimieIntroduction"]
  n3["YimieIntroductionAsk"]
  n4["YimieIntroductionDecide"]
  n5["YimieOptionA"]
  n6["YimieOptionAEnd"]
  n7["YimieOptionB"]
  n8["YimieOptionBShakehand"]
  n9["YimieOptionBRefuse"]
  n10["YimieOptionBContinue"]
  n11["YimieOptionBEnd"]
  n12["YimieOptionC"]
  n13["YimieOptionCEnd"]
  n14["EntiarisMarauderFleetEncounter"]
  n15["EntiarisMarauderFleetEncounterAlt"]
  n16["EntiarisMarauderFleetDialogAlt"]
  n17["EntiarisMarauderFleetOptions"]
  n18["EntiarisMarauderFleetOptionA"]
  n19["EntiarisMarauderFleetOptionB"]
  n20["PirateEncounterOptionBNegotiateADisableIfNeeded"]
  n21["PirateEncounterOptionBNegotiateBDisableIfNeeded"]
  n22["PirateEncounterOptionBNegotiateCDisableIfNeeded"]
  n23["PirateEncounterOptionBNegotiateEDisableKantaProtIfNeeded"]
  n24["EntiarisMarauderFleetOptionBNegoA"]
  n25["EntiarisMarauderFleetOptionBNegoB"]
  n26["EntiarisMarauderFleetOptionBNegoBCont"]
  n27["EntiarisMarauderFleetOptionBNegoC"]
  n28["EntiarisMarauderFleetOptionBNegoCCont"]
  n29["EntiarisMarauderFleetOptionBNegoE"]
  n30["EntiarisMarauderFleetOptionBNegoECont"]
  n31["EntiarisMarauderFleetOptionC"]
  n32["EntiarisMarauderFleetOptionCCont"]
  s0(["▶ Trigger: AddBarEvents"])
  s0 --> n0
  s1(["▶ Trigger: BeginFleetEncounter"])
  s1 --> n14
  s1 --> n15
  s2(["▶ Trigger: OpenCommLink"])
  s2 --> n16
  s2 --> n17
  n0 -->|"Attempt to communicate with the nervous pilot"| n1
  n1 -->|"Continue"| n2
  n2 -->|"Ask what happened"| n3
  n3 -->|"Continue listening"| n4
  n4 -->|"Promise to find someone or something to prove her innocence"| n5
  n4 -->|"Say you can look into it"| n7
  n4 -->|"Pull away, saying that this is none of your business"| n12
  n5 -->|"Leave"| n6
  n7 -->|"Shake her hand"| n8
  n7 -->|"Politely refuse"| n9
  n8 -->|"Continue"| n10
  n9 -->|"Continue"| n10
  n10 -->|"Leave and head towards the coordinates"| n11
  n12 -->|"Forget what you saw and leave"| n13
  n17 -->|"Meet the enemy head on"| n18
  n17 -->|"Attempt to negotiate a deal"| n19
  n17 -->|"Break off the search attempt and come back later"| n31
  n19 -->|"500,000 credits for the wreck of the ship"| n24
  n19 -->|"250,000 credits for the crew"| n25
  n19 -->|"750,000 credits for both the ship and the crew"| n27
  n19 -->|"Too expensive, just kill them"| n18
  n19 -->|"#quot;I have no time for negotiations. Move aside, unless you wish for Kanta to hear about thi…"| n29
  f0{{"⚙ _PirateEncounterOptionBNegotiateADisableCredits"}}
  f0 -.-> n20
  n19 -.-> f0
  f1{{"⚙ _PirateEncounterOptionBNegotiateBDisableCredits"}}
  f1 -.-> n21
  n19 -.-> f1
  f2{{"⚙ _PirateEncounterOptionBNegotiateCDisableCredits"}}
  f2 -.-> n22
  n19 -.-> f2
  f3{{"⚙ _PirateEncounterOptionBNegotiateEDisableKantaProt"}}
  f3 -.-> n23
  n19 -.-> f3
  n25 -->|"Continue"| n26
  n27 -->|"Continue"| n28
  n29 -->|"Continue"| n30
  n31 -->|"Continue"| n32
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class n6,n11,n13,n16 endNode
  class s0,s1,s2 startNode
```

### Chart 2: UAFS Resolution Scenario - Mizuki-chan entrance … Main

_Node names drop the shared prefix `UAFTiltedDaggerPartOneWreckage` (so `UAFTiltedDaggerPartOneWreckageXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["OpenDialog"]
  n1["OptionsAmbushDead"]
  n2["AltOptionsMaraudersStillAlive"]
  n3["DefeatedMaraudersDead"]
  n4["PirateAcceptedNegotations"]
  n5["OptionsBoardDecider"]
  n6["OptionsBoardDeciderAlt"]
  n7["OptionsBoardDeciderNegotiated"]
  n8["OptionsBoardNoEncounter"]
  n9["OptionsBoardEncounter"]
  n10["OptionsBoardNoEncounterAndMarauderDefeated"]
  n11["OptionsCancel"]
  n12["OptionsBoardInside"]
  n13["OptionsBoardInsideCont"]
  n14["MizukiOptionA"]
  n15["MizukiOptionACont"]
  n16["MizukiOptionB"]
  n17["MizukiOptionBCont"]
  n18["MizukiOptionBEnd"]
  n19["MizukiOptionC"]
  n20["MizukiConverge"]
  n21["MizukiConvergeBelieve"]
  n22["MizukiConvergeDoubt"]
  n23["MizukiConvergeCont"]
  n24["MizukiConvergeSalvage"]
  n25["UAFTiltedDaggerPartOneNurMizukiLanding"]
  n26["UAFTiltedDaggerPartOneNurMizukiLandingOption1"]
  n27["UAFTiltedDaggerPartOneNurMizukiLandingOption1Disable"]
  n28["UAFTiltedDaggerPartOneNurMizukiLandingMainOption1"]
  s0(["▶ Trigger: OpenInteractionDialog"])
  s0 --> n0
  s1(["▶ Trigger: MarketPostDock"])
  s1 --> n25
  f0{{"⚙ UAFTiltedDaggerResolutionWreckageOptions"}}
  f0 -.-> n1
  f0 -.-> n2
  f0 -.-> n3
  f0 -.-> n4
  n0 -.-> f0
  n1 -->|"Approach the wreckage again"| n5
  n1 -->|"Approach the wreckage again (if $player.UAFTiltedDaggerPartOnePirateFleetAmbushWon)"| n6
  n1 -->|"Approach the wreckage again (if $global.UAFTiltedDaggerPartOnePirateAcceptedNegotiation)"| n7
  n1 -->|"Leave for now"| n11
  n2 -->|"Move closer to the wreckage"| n5
  n2 -->|"Move closer to the wreckage (if $player.UAFTiltedDaggerPartOnePirateFleetAmbushWon)"| n6
  n2 -->|"Move closer to the wreckage (if $global.UAFTiltedDaggerPartOnePirateAcceptedNegotiation)"| n7
  n2 -->|"Leave for now"| n11
  n3 -->|"Proceed with the investigation"| n5
  n3 -->|"Proceed with the investigation (if $player.UAFTiltedDaggerPartOnePirateFleetAmbushWon)"| n6
  n3 -->|"Proceed with the investigation (if $global.UAFTiltedDaggerPartOnePirateAcceptedNegotiatio…"| n7
  n3 -->|"Leave for now"| n11
  n4 -->|"Proceed with the investigation"| n5
  n4 -->|"Proceed with the investigation (if $player.UAFTiltedDaggerPartOnePirateFleetAmbushWon)"| n6
  n4 -->|"Proceed with the investigation (if $global.UAFTiltedDaggerPartOnePirateAcceptedNegotiatio…"| n7
  n4 -->|"Leave for now"| n11
  n5 -->|"Continue"| n8
  n5 -->|"Continue (if !$player.UAFTiltedDaggerPartOnePirateFleetAmbushWon; !$global.UAFTiltedDagge…"| n9
  n5 -->|"Continue (if !$global.UAFTiltedDaggerPartOne_EntiarisMarauderFleetAlive)"| n10
  n6 -->|"Continue"| n8
  n6 -->|"Continue (if !$player.UAFTiltedDaggerPartOnePirateFleetAmbushWon; !$global.UAFTiltedDagge…"| n9
  n6 -->|"Continue (if !$global.UAFTiltedDaggerPartOne_EntiarisMarauderFleetAlive)"| n10
  n7 -->|"Continue"| n8
  n7 -->|"Continue (if !$player.UAFTiltedDaggerPartOnePirateFleetAmbushWon; !$global.UAFTiltedDagge…"| n9
  n7 -->|"Continue (if !$global.UAFTiltedDaggerPartOne_EntiarisMarauderFleetAlive)"| n10
  n8 -->|"Search the Resolution"| n12
  n10 -->|"Search the Resolution"| n12
  n12 -->|"Open it"| n13
  n13 -->|"#quot;Commander Thompson sent us.#quot;"| n14
  n13 -->|"#quot;Just drop the grenade and we'll talk.#quot;"| n16
  n13 -->|"Rush in and take her by surprise"| n19
  n14 -->|"#quot;She came to Lunamun chasing Captain Mizuki, now the MPs are searching for her for treaso…"| n15
  n14 -->|"#quot;Just drop the grenade and we'll talk.#quot;"| n16
  n15 -->|"You fill her in on why you’re here."| n20
  n16 -->|"Continue"| n17
  n17 -->|"Leave"| n18
  n19 -->|"You fill her in on why you’re here."| n20
  n20 -->|"Believe her"| n21
  n20 -->|"Doubt her"| n22
  n21 -->|"Continue"| n23
  n22 -->|"Continue"| n23
  n23 -->|"Proceed to salvage UAFS Resolution"| n24
  f1{{"⚙ UAFTiltedDaggerPartOneNurLandingMizukiMainOptions"}}
  f1 -.-> n26
  f1 -.-> n27
  x0>"↗ UAFTiltedDaggerPartOneNurMizukiLandingOption2<br/>(chart 3)"]
  f1 -.-> x0
  n25 -.-> f1
  n26 -->|"Ask her a few questions"| n28
  x1>"↗ UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice1<br/>(chart 3)"]
  f2{{"⚙ UAFTiltedDaggerPartOneAskMizuki"}}
  f2 -.-> x1
  x2>"↗ UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice1Disable<br/>(chart 3)"]
  f2 -.-> x2
  x3>"↗ UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice2<br/>(chart 3)"]
  f2 -.-> x3
  x4>"↗ UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice2Disable<br/>(chart 3)"]
  f2 -.-> x4
  x5>"↗ UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice3<br/>(chart 3)"]
  f2 -.-> x5
  x6>"↗ UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice3Disable<br/>(chart 3)"]
  f2 -.-> x6
  x7>"↗ UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice4<br/>(chart 3)"]
  f2 -.-> x7
  x8>"↗ UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice4Disable<br/>(chart 3)"]
  f2 -.-> x8
  x9>"↗ UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice5<br/>(chart 3)"]
  f2 -.-> x9
  x10>"↗ UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice5Disable<br/>(chart 3)"]
  f2 -.-> x10
  x11>"↗ UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice6<br/>(chart 3)"]
  f2 -.-> x11
  n28 -.-> f2
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class n11,n18 endNode
  class s0,s1 startNode
```

### Chart 3: Mizuki Q/A … Option B - Mizuki leaves and end part one

_Node names drop the shared prefix `UAFTiltedDaggerPartOneNurMizuki` (so `UAFTiltedDaggerPartOneNurMizukiXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["LandingQuestionChoice1"]
  n1["LandingQuestionAnswerChoice1Disable"]
  n2["LandingQuestionAnswer1"]
  n3["LandingQuestionAnswer1End"]
  n4["LandingQuestionChoice2"]
  n5["LandingQuestionAnswerChoice2Disable"]
  n6["LandingQuestionAnswer2"]
  n7["LandingQuestionAnswer2End"]
  n8["LandingQuestionChoice3"]
  n9["LandingQuestionAnswerChoice3Disable"]
  n10["LandingQuestionAnswer3"]
  n11["LandingQuestionAnswer3End"]
  n12["LandingQuestionChoice4"]
  n13["LandingQuestionAnswerChoice4Disable"]
  n14["LandingQuestionAnswer4"]
  n15["LandingQuestionAnswer4End"]
  n16["LandingQuestionChoice5"]
  n17["LandingQuestionAnswerChoice5Disable"]
  n18["LandingQuestionAnswer5"]
  n19["LandingQuestionAnswer5End"]
  n20["LandingQuestionChoice6"]
  n21["LandingQuestionAnswer6"]
  n22["LandingQuestionAnswer6End"]
  n23["LandingOption2"]
  n24["LandingOption2Cont"]
  n25["LandingOption2End"]
  n0 -->|"#quot;Tell me more about yourself.#quot;"| n2
  n2 -->|"#quot;I see...#quot;"| n3
  f0{{"⚙ UAFTiltedDaggerPartOneAskMizuki"}}
  f0 -.-> n0
  f0 -.-> n1
  f0 -.-> n4
  f0 -.-> n5
  f0 -.-> n8
  f0 -.-> n9
  f0 -.-> n12
  f0 -.-> n13
  f0 -.-> n16
  f0 -.-> n17
  f0 -.-> n20
  n3 -.-> f0
  n4 -->|"#quot;What is your relation to Yimie?#quot;"| n6
  n6 -->|"#quot;Interesting.#quot;"| n7
  n7 -.-> f0
  n8 -->|"#quot;How was Yimie’s relation with the crew of the Resolution?#quot;"| n10
  n10 -->|"Continue"| n11
  n11 -.-> f0
  n12 -->|"#quot;Did you and Yimie get along?#quot;"| n14
  n14 -->|"#quot;The bigger picture, huh.#quot;"| n15
  n15 -.-> f0
  n16 -->|"#quot;Why do we need to get Yimie?#quot;"| n18
  n18 -->|"#quot;So, she's that important. Understood.#quot;"| n19
  n19 -.-> f0
  n20 -->|"#quot;We’re done here.#quot;"| n21
  n21 -->|"Back"| n22
  x0>"↗ LandingOption1<br/>(chart 2)"]
  f1{{"⚙ UAFTiltedDaggerPartOneNurLandingMizukiMainOptions"}}
  f1 -.-> x0
  x1>"↗ LandingOption1Disable<br/>(chart 2)"]
  f1 -.-> x1
  f1 -.-> n23
  n22 -.-> f1
  n23 -->|"#quot;I'll meet you there.#quot;"| n24
  n24 -->|"Proceed to the space port"| n25
  h0{{"↺ FireBest MarketPostDock"}}
  n25 -.-> h0
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class n25 endNode
```


## Events

- **(no section header)**
  - [UAFBarTiltedDaggerPartOneInitialize](UAFBarTiltedDaggerPartOneInitialize.md) · `AddBarEvents`
  - [UAFTiltedDaggerPartOneOptionStart](UAFTiltedDaggerPartOneOptionStart.md) · `DialogOptionSelected` — "As you approach the pilot, before you can even open your mouth, she grabs you and pulls yo…"
  - [UAFTiltedDaggerPartOneYimieIntroduction](UAFTiltedDaggerPartOneYimieIntroduction.md) · `DialogOptionSelected` — "After taking some twisting paths and going down a few levels, you let go. A deep sigh esca…"
  - [UAFTiltedDaggerPartOneYimieIntroductionAsk](UAFTiltedDaggerPartOneYimieIntroductionAsk.md) · `DialogOptionSelected` — "After giving your name, you ask about her situation. "We had our suspicions when we left p…"
  - [UAFTiltedDaggerPartOneYimieIntroductionDecide](UAFTiltedDaggerPartOneYimieIntroductionDecide.md) · `DialogOptionSelected` — "Yimie's fingers dig into her arms as she clenches. "She left before me to get some help. B…"
  - [UAFTiltedDaggerPartOneYimieOptionA](UAFTiltedDaggerPartOneYimieOptionA.md) · `DialogOptionSelected` — "You take Yimie’s arm and pull her close. Draping your coat over her shoulders, you swiftly…"
  - [UAFTiltedDaggerPartOneYimieOptionAEnd](UAFTiltedDaggerPartOneYimieOptionAEnd.md) · `DialogOptionSelected`
  - [UAFTiltedDaggerPartOneYimieOptionB](UAFTiltedDaggerPartOneYimieOptionB.md) · `DialogOptionSelected` — "You react quickly, tying her hair and taking her glasses. The two of you head for a side e…"
  - [UAFTiltedDaggerPartOneYimieOptionBShakehand](UAFTiltedDaggerPartOneYimieOptionBShakehand.md) · `DialogOptionSelected` — "You take her hand firmly and she gives you a pained yet earnest smile.…"
  - [UAFTiltedDaggerPartOneYimieOptionBRefuse](UAFTiltedDaggerPartOneYimieOptionBRefuse.md) · `DialogOptionSelected` — "She puts her hand back down and you see a look of disappointment in her eyes.…"
  - [UAFTiltedDaggerPartOneYimieOptionBContinue](UAFTiltedDaggerPartOneYimieOptionBContinue.md) · `DialogOptionSelected` — "You know she's taking a risk, putting her fate in your hands. But you reassure her that yo…"
  - [UAFTiltedDaggerPartOneYimieOptionBEnd](UAFTiltedDaggerPartOneYimieOptionBEnd.md) · `DialogOptionSelected`
  - [UAFTiltedDaggerPartOneYimieOptionC](UAFTiltedDaggerPartOneYimieOptionC.md) · `DialogOptionSelected` — "You shake off her grip as you head for the door. "W-wait!" Yimie cries out. At that very m…"
  - [UAFTiltedDaggerPartOneYimieOptionCEnd](UAFTiltedDaggerPartOneYimieOptionCEnd.md) · `DialogOptionSelected`
- **Entiaris Marauder Fleet**
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetEncounter](UAFTiltedDaggerPartOneEntiarisMarauderFleetEncounter.md) · `BeginFleetEncounter`
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetEncounterAlt](UAFTiltedDaggerPartOneEntiarisMarauderFleetEncounterAlt.md) · `BeginFleetEncounter`
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetDialogAlt](UAFTiltedDaggerPartOneEntiarisMarauderFleetDialogAlt.md) · `OpenCommLink`
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptions](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptions.md) · `OpenCommLink` — ""Well, well, well. What do we have here? A rat snooping around!"…"
- **Main choice A - Done**
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionA](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionA.md) · `DialogOptionSelected` — "The pirates immediately go on the offensive. Their vanguard flies haphazardly, eager to dr…"
- **Main Option B and nesting sub options and conditions**
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB.md) · `DialogOptionSelected` — "As much as you want to blast these pirate scum you need both the wreck and whatever they’v…"
- **500,000 credits check**
  - [UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateADisableIfNeeded](UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateADisableIfNeeded.md) · `UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateADisableCredits`
- **250,000 credits check**
  - [UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateBDisableIfNeeded](UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateBDisableIfNeeded.md) · `UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateBDisableCredits`
- **700,000 credits check**
  - [UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateCDisableIfNeeded](UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateCDisableIfNeeded.md) · `UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateCDisableCredits`
- **Kanta Prot/SP Checker**
  - [UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateEDisableKantaProtIfNeeded](UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateEDisableKantaProtIfNeeded.md) · `UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateEDisableKantaProt`
- **Option B sub option A**
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoA](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoA.md) · `DialogOptionSelected` — ""Alright, I'll send word to the crew to leave the wreck. Getting paid to leave a ship alon…"
- **Sub option B Bad end**
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoB](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoB.md) · `DialogOptionSelected` — ""You've got yourself a deal." You hear a chime. A series of photos enters your TriPad disp…"
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoBCont](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoBCont.md) · `DialogOptionSelected` — "A ping on your TriPad shows a system news headline reporting a pilot has been arrested for…"
- **Sub option C**
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoC](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoC.md) · `DialogOptionSelected` — "The pirate lets out a whistle. "Gotta be our biggest payday! Pleasure running into you, ca…"
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoCCont](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoCCont.md) · `DialogOptionSelected` — "The pirate fleet stands down.…"
- **Sub option E - Need Kanta's protection - DONE**
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoE](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoE.md) · `DialogOptionSelected` — "The leader squints, then their eyes widen as they realize who you are. "M-My apologies. We…"
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoECont](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoECont.md) · `DialogOptionSelected` — "The pirate fleet stands down.…"
- **Main Option C Bad end - DONE**
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionC](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionC.md) · `DialogOptionSelected` — "You'd rather not deal with the pirates at this time. You pull away, as do the pirates. How…"
  - [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionCCont](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionCCont.md) · `DialogOptionSelected` — "You failed the mission.…"
- **UAFS Resolution Scenario - Mizuki-chan entrance**
  - [UAFTiltedDaggerPartOneWreckageOpenDialog](UAFTiltedDaggerPartOneWreckageOpenDialog.md) · `OpenInteractionDialog`
  - [UAFTiltedDaggerPartOneWreckageOptionsAmbushDead](UAFTiltedDaggerPartOneWreckageOptionsAmbushDead.md) · `UAFTiltedDaggerResolutionWreckageOptions`
  - [UAFTiltedDaggerPartOneWreckageAltOptionsMaraudersStillAlive](UAFTiltedDaggerPartOneWreckageAltOptionsMaraudersStillAlive.md) · `UAFTiltedDaggerResolutionWreckageOptions`
  - [UAFTiltedDaggerPartOneWreckageDefeatedMaraudersDead](UAFTiltedDaggerPartOneWreckageDefeatedMaraudersDead.md) · `UAFTiltedDaggerResolutionWreckageOptions`
  - [UAFTiltedDaggerPartOneWreckagePirateAcceptedNegotations](UAFTiltedDaggerPartOneWreckagePirateAcceptedNegotations.md) · `UAFTiltedDaggerResolutionWreckageOptions`
- **Aboard UAFS Resolution**
  - [UAFTiltedDaggerPartOneWreckageOptionsBoardDecider](UAFTiltedDaggerPartOneWreckageOptionsBoardDecider.md) · `DialogOptionSelected` — "As your fleet move closer to the wreckage, your bridge comms warned you that there might b…"
  - [UAFTiltedDaggerPartOneWreckageOptionsBoardDeciderAlt](UAFTiltedDaggerPartOneWreckageOptionsBoardDeciderAlt.md) · `DialogOptionSelected` — "Having the ambush pirate fleet eliminated, your fleet closes its distance to the wreckage …"
  - [UAFTiltedDaggerPartOneWreckageOptionsBoardDeciderNegotiated](UAFTiltedDaggerPartOneWreckageOptionsBoardDeciderNegotiated.md) · `DialogOptionSelected` — "With no more distractions and possible danger, your own salvagers readies themselves.…"
  - [UAFTiltedDaggerPartOneWreckageOptionsBoardNoEncounter](UAFTiltedDaggerPartOneWreckageOptionsBoardNoEncounter.md) · `DialogOptionSelected` — "You are about to prepare a shuttle towards the wreckage. You assembled the boarding team w…"
  - [UAFTiltedDaggerPartOneWreckageOptionsBoardEncounter](UAFTiltedDaggerPartOneWreckageOptionsBoardEncounter.md) · `DialogOptionSelected` — "You are about to prepare a shuttle towards the wreckage, however, your communications offi…"
  - [UAFTiltedDaggerPartOneWreckageOptionsBoardNoEncounterAndMarauderDefeated](UAFTiltedDaggerPartOneWreckageOptionsBoardNoEncounterAndMarauderDefeated.md) · `DialogOptionSelected` — "You assembled the boarding team who will go with you. After several equipment checks, you …"
  - [UAFTiltedDaggerPartOneWreckageOptionsCancel](UAFTiltedDaggerPartOneWreckageOptionsCancel.md) · `DialogOptionSelected`
  - [UAFTiltedDaggerPartOneWreckageOptionsBoardInside](UAFTiltedDaggerPartOneWreckageOptionsBoardInside.md) · `DialogOptionSelected` — "As you and your teams thoroughly comb the ship, they report back several objects of note. …"
  - [UAFTiltedDaggerPartOneWreckageOptionsBoardInsideCont](UAFTiltedDaggerPartOneWreckageOptionsBoardInsideCont.md) · `DialogOptionSelected` — "Your security team rallies behind you as your salvagers get to work cutting the lock. As s…"
  - [UAFTiltedDaggerPartOneWreckageMizukiOptionA](UAFTiltedDaggerPartOneWreckageMizukiOptionA.md) · `DialogOptionSelected` — "The woman scoffs. "That wallflower sent you? Yeah and I'm the Queen of Yuria. Come in and …"
  - [UAFTiltedDaggerPartOneWreckageMizukiOptionACont](UAFTiltedDaggerPartOneWreckageMizukiOptionACont.md) · `DialogOptionSelected` — ""She came searching for m- But I’ve been here this entire time! Who told her I-...! That g…"
- **Fail state**
  - [UAFTiltedDaggerPartOneWreckageMizukiOptionB](UAFTiltedDaggerPartOneWreckageMizukiOptionB.md) · `DialogOptionSelected` — ""Hah, alright… sure. What else do I gotta lose?" Your salvagers prep the door just in case…"
  - [UAFTiltedDaggerPartOneWreckageMizukiOptionBCont](UAFTiltedDaggerPartOneWreckageMizukiOptionBCont.md) · `DialogOptionSelected` — "Violence has left and only silence remains. Turns out, the crew who died earlier has sever…"
  - [UAFTiltedDaggerPartOneWreckageMizukiOptionBEnd](UAFTiltedDaggerPartOneWreckageMizukiOptionBEnd.md) · `DialogOptionSelected`
- **C - With Story Points and rep up**
  - [UAFTiltedDaggerPartOneWreckageMizukiOptionC](UAFTiltedDaggerPartOneWreckageMizukiOptionC.md) · `DialogOptionSelected` — "You bolt into the hatch. Surprised, she begins to shift her aim to you as you enter, but y…"
- **Convergence - put the fucking countdown timer script here - will last till you rescue Yimie**
  - [UAFTiltedDaggerPartOneWreckageMizukiConverge](UAFTiltedDaggerPartOneWreckageMizukiConverge.md) · `DialogOptionSelected` — ""I am Captain Mizuki Yamazaki, a former Aviation Officer aboard the UAFS Resolution." She …"
  - [UAFTiltedDaggerPartOneWreckageMizukiConvergeBelieve](UAFTiltedDaggerPartOneWreckageMizukiConvergeBelieve.md) · `DialogOptionSelected` — "As she says this, a ping comes in on your TriPad. Yimie's been cornered. Mizuki smirks. "W…"
  - [UAFTiltedDaggerPartOneWreckageMizukiConvergeDoubt](UAFTiltedDaggerPartOneWreckageMizukiConvergeDoubt.md) · `DialogOptionSelected` — "As she says this, a ping comes in on your TriPad. Yimie's been cornered. Mizuki smirks. "W…"
  - [UAFTiltedDaggerPartOneWreckageMizukiConvergeCont](UAFTiltedDaggerPartOneWreckageMizukiConvergeCont.md) · `DialogOptionSelected` — "Afterwards, you make preparations and charted your course to Nur which is located at Caeli…"
  - [UAFTiltedDaggerPartOneWreckageMizukiConvergeSalvage](UAFTiltedDaggerPartOneWreckageMizukiConvergeSalvage.md) · `DialogOptionSelected`
- **At Nur Planet**
  - [UAFTiltedDaggerPartOneNurMizukiLanding](UAFTiltedDaggerPartOneNurMizukiLanding.md) · `MarketPostDock` — "Upon arrival at the space port, Mizuki turns to you. "We need to come up with a plan of ac…"
- **Option A - Ask Mizuki questions**
  - [UAFTiltedDaggerPartOneNurMizukiLandingOption1](UAFTiltedDaggerPartOneNurMizukiLandingOption1.md) · `UAFTiltedDaggerPartOneNurLandingMizukiMainOptions`
  - [UAFTiltedDaggerPartOneNurMizukiLandingOption1Disable](UAFTiltedDaggerPartOneNurMizukiLandingOption1Disable.md) · `UAFTiltedDaggerPartOneNurLandingMizukiMainOptions`
- **Main**
  - [UAFTiltedDaggerPartOneNurMizukiLandingMainOption1](UAFTiltedDaggerPartOneNurMizukiLandingMainOption1.md) · `DialogOptionSelected` — "Mizuki makes a face. "Just make your questions quick."…"
- **Mizuki Q/A**
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice1](UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice1.md) · `UAFTiltedDaggerPartOneAskMizuki`
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice1Disable](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice1Disable.md) · `UAFTiltedDaggerPartOneAskMizuki`
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer1](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer1.md) · `DialogOptionSelected` — ""Average family. Unremarkable childhood. Stable career path." She scoffs. "Anything else?"…"
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer1End](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer1End.md) · `DialogOptionSelected`
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice2](UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice2.md) · `UAFTiltedDaggerPartOneAskMizuki`
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice2Disable](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice2Disable.md) · `UAFTiltedDaggerPartOneAskMizuki`
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer2](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer2.md) · `DialogOptionSelected` — "She gives you an aloof gaze, trying to pierce towards your intentions. "She was a subordin…"
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer2End](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer2End.md) · `DialogOptionSelected`
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice3](UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice3.md) · `UAFTiltedDaggerPartOneAskMizuki`
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice3Disable](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice3Disable.md) · `UAFTiltedDaggerPartOneAskMizuki`
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer3](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer3.md) · `DialogOptionSelected` — ""She wasn't exactly disliked but she could often be found by herself during down time. Fig…"
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer3End](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer3End.md) · `DialogOptionSelected`
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice4](UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice4.md) · `UAFTiltedDaggerPartOneAskMizuki`
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice4Disable](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice4Disable.md) · `UAFTiltedDaggerPartOneAskMizuki`
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer4](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer4.md) · `DialogOptionSelected` — "Mizuki sharpens her gaze. "She wasn't always willing to look at the bigger picture."…"
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer4End](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer4End.md) · `DialogOptionSelected`
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice5](UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice5.md) · `UAFTiltedDaggerPartOneAskMizuki`
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice5Disable](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice5Disable.md) · `UAFTiltedDaggerPartOneAskMizuki`
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer5](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer5.md) · `DialogOptionSelected` — ""Because we do not have time to do things by the book. Every second that passes, the furth…"
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer5End](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer5End.md) · `DialogOptionSelected`
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice6](UAFTiltedDaggerPartOneNurMizukiLandingQuestionChoice6.md) · `UAFTiltedDaggerPartOneAskMizuki`
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer6](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer6.md) · `DialogOptionSelected` — ""Mm."…"
  - [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer6End](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer6End.md) · `DialogOptionSelected`
- **Option B - Mizuki leaves and end part one**
  - [UAFTiltedDaggerPartOneNurMizukiLandingOption2](UAFTiltedDaggerPartOneNurMizukiLandingOption2.md) · `UAFTiltedDaggerPartOneNurLandingMizukiMainOptions`
  - [UAFTiltedDaggerPartOneNurMizukiLandingOption2Cont](UAFTiltedDaggerPartOneNurMizukiLandingOption2Cont.md) · `DialogOptionSelected` — "Mizuki gives you a nod before leaving to track down Yimie. "Do keep in mind the things we …"
  - [UAFTiltedDaggerPartOneNurMizukiLandingOption2End](UAFTiltedDaggerPartOneNurMizukiLandingOption2End.md) · `DialogOptionSelected`
- _Tilted Dagger: Investigation END_

### Commented-out rules (disabled, not in the game)

- `#Revamped Yimie Quest - Tilted Dagger Part One` · trigger `#LET'S GET THIS SHIT DONE ONCE AND FOR ALL`
- `#UAFTiltedDaggerPartOneOptionStartUAFrel50` · trigger `DialogOptionSelected`
- `#UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateEDisableSPIfNeeded` · trigger `UAFTiltedDaggerPartOne_PirateEncounterOptionBNegotiateEDisableSP`
- `#UAFTiltedDaggerPartOneWreckageMizukiOptionCDisableSPIfNeeded` · trigger `UAFTiltedDaggerPartOne_WreckageMizukiOptionCDisableSP`

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$UAF_TiltedDaggerPartOnePirateFleet` | – | [UAFTiltedDaggerPartOneEntiarisMarauderFleetDialogAlt](UAFTiltedDaggerPartOneEntiarisMarauderFleetDialogAlt.md), [UAFTiltedDaggerPartOneEntiarisMarauderFleetEncounter](UAFTiltedDaggerPartOneEntiarisMarauderFleetEncounter.md), [UAFTiltedDaggerPartOneEntiarisMarauderFleetEncounterAlt](UAFTiltedDaggerPartOneEntiarisMarauderFleetEncounterAlt.md) |
| `$entity.UAF_TiltedDaggerPartOnePirateFleet` | – | [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptions](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptions.md) |
| `$entity.ignorePlayerCommRequests` | [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionA](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionA.md) | [UAFTiltedDaggerPartOneEntiarisMarauderFleetDialogAlt](UAFTiltedDaggerPartOneEntiarisMarauderFleetDialogAlt.md) |
| `$faction.id` | – | [UAFBarTiltedDaggerPartOneInitialize](UAFBarTiltedDaggerPartOneInitialize.md) |
| `$global.UAFKeycardStoreUnlockedNarumi` | – | [UAFBarTiltedDaggerPartOneInitialize](UAFBarTiltedDaggerPartOneInitialize.md) |
| `$global.UAFLingeringEchoesMissionCompleted` | – | [UAFBarTiltedDaggerPartOneInitialize](UAFBarTiltedDaggerPartOneInitialize.md) |
| `$global.UAFTiltedDaggerMissionPartOne_Completed` | [UAFTiltedDaggerPartOneNurMizukiLandingOption2Cont](UAFTiltedDaggerPartOneNurMizukiLandingOption2Cont.md) | – |
| `$global.UAFTiltedDaggerMission_Failed` | [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoBCont](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoBCont.md), [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionCCont](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionCCont.md), [UAFTiltedDaggerPartOneWreckageMizukiOptionBCont](UAFTiltedDaggerPartOneWreckageMizukiOptionBCont.md) | – |
| `$global.UAFTiltedDaggerPart1ProceedToWreckage` | [UAFTiltedDaggerPartOneYimieOptionA](UAFTiltedDaggerPartOneYimieOptionA.md), [UAFTiltedDaggerPartOneYimieOptionBContinue](UAFTiltedDaggerPartOneYimieOptionBContinue.md) | [UAFTiltedDaggerPartOneWreckageAltOptionsMaraudersStillAlive](UAFTiltedDaggerPartOneWreckageAltOptionsMaraudersStillAlive.md), [UAFTiltedDaggerPartOneWreckageDefeatedMaraudersDead](UAFTiltedDaggerPartOneWreckageDefeatedMaraudersDead.md), [UAFTiltedDaggerPartOneWreckageOpenDialog](UAFTiltedDaggerPartOneWreckageOpenDialog.md), [UAFTiltedDaggerPartOneWreckageOptionsAmbushDead](UAFTiltedDaggerPartOneWreckageOptionsAmbushDead.md), [UAFTiltedDaggerPartOneWreckagePirateAcceptedNegotations](UAFTiltedDaggerPartOneWreckagePirateAcceptedNegotations.md) |
| `$global.UAFTiltedDaggerPart1RouteAEnd` | [UAFTiltedDaggerPartOneYimieOptionA](UAFTiltedDaggerPartOneYimieOptionA.md) | [UAFBarTiltedDaggerPartOneInitialize](UAFBarTiltedDaggerPartOneInitialize.md) |
| `$global.UAFTiltedDaggerPart1RouteBEnd` | [UAFTiltedDaggerPartOneYimieOptionBContinue](UAFTiltedDaggerPartOneYimieOptionBContinue.md) | [UAFBarTiltedDaggerPartOneInitialize](UAFBarTiltedDaggerPartOneInitialize.md) |
| `$global.UAFTiltedDaggerPart1RouteCEnd` | [UAFTiltedDaggerPartOneYimieOptionC](UAFTiltedDaggerPartOneYimieOptionC.md) | [UAFBarTiltedDaggerPartOneInitialize](UAFBarTiltedDaggerPartOneInitialize.md) |
| `$global.UAFTiltedDaggerPartOneNurMizukiLeaving` | [UAFTiltedDaggerPartOneNurMizukiLandingOption2Cont](UAFTiltedDaggerPartOneNurMizukiLandingOption2Cont.md) | [UAFTiltedDaggerPartOneNurMizukiLanding](UAFTiltedDaggerPartOneNurMizukiLanding.md) |
| `$global.UAFTiltedDaggerPartOnePirateAcceptedNegotiation` | [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoA](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoA.md), [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoC](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoC.md), [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoE](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionBNegoE.md) | [UAFTiltedDaggerPartOneWreckageAltOptionsMaraudersStillAlive](UAFTiltedDaggerPartOneWreckageAltOptionsMaraudersStillAlive.md), [UAFTiltedDaggerPartOneWreckageDefeatedMaraudersDead](UAFTiltedDaggerPartOneWreckageDefeatedMaraudersDead.md), [UAFTiltedDaggerPartOneWreckageOptionsBoardDeciderNegotiated](UAFTiltedDaggerPartOneWreckageOptionsBoardDeciderNegotiated.md), [UAFTiltedDaggerPartOneWreckageOptionsBoardEncounter](UAFTiltedDaggerPartOneWreckageOptionsBoardEncounter.md), [UAFTiltedDaggerPartOneWreckagePirateAcceptedNegotations](UAFTiltedDaggerPartOneWreckagePirateAcceptedNegotations.md) |
| `$global.UAFTiltedDaggerPartOnePirateFleetMainOptionA` | [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionA](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionA.md) | [UAFTiltedDaggerPartOneEntiarisMarauderFleetDialogAlt](UAFTiltedDaggerPartOneEntiarisMarauderFleetDialogAlt.md), [UAFTiltedDaggerPartOneEntiarisMarauderFleetEncounter](UAFTiltedDaggerPartOneEntiarisMarauderFleetEncounter.md), [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptions](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptions.md) |
| `$global.UAFTiltedDaggerPartOnePirateFleetMainOptionB` | [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionB.md) | [UAFTiltedDaggerPartOneEntiarisMarauderFleetEncounter](UAFTiltedDaggerPartOneEntiarisMarauderFleetEncounter.md), [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptions](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptions.md) |
| `$global.UAFTiltedDaggerPartOnePirateFleetMainOptionC` | [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionC](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptionC.md) | [UAFTiltedDaggerPartOneEntiarisMarauderFleetEncounter](UAFTiltedDaggerPartOneEntiarisMarauderFleetEncounter.md), [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptions](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptions.md) |
| `$global.UAFTiltedDaggerPartOneWreckageInteraction` | [UAFTiltedDaggerPartOneWreckageMizukiConvergeCont](UAFTiltedDaggerPartOneWreckageMizukiConvergeCont.md), [UAFTiltedDaggerPartOneWreckageMizukiOptionB](UAFTiltedDaggerPartOneWreckageMizukiOptionB.md) | [UAFTiltedDaggerPartOneEntiarisMarauderFleetEncounter](UAFTiltedDaggerPartOneEntiarisMarauderFleetEncounter.md), [UAFTiltedDaggerPartOneEntiarisMarauderFleetOptions](UAFTiltedDaggerPartOneEntiarisMarauderFleetOptions.md), [UAFTiltedDaggerPartOneNurMizukiLanding](UAFTiltedDaggerPartOneNurMizukiLanding.md), [UAFTiltedDaggerPartOneWreckageAltOptionsMaraudersStillAlive](UAFTiltedDaggerPartOneWreckageAltOptionsMaraudersStillAlive.md), [UAFTiltedDaggerPartOneWreckageDefeatedMaraudersDead](UAFTiltedDaggerPartOneWreckageDefeatedMaraudersDead.md), [UAFTiltedDaggerPartOneWreckageOpenDialog](UAFTiltedDaggerPartOneWreckageOpenDialog.md), [UAFTiltedDaggerPartOneWreckageOptionsAmbushDead](UAFTiltedDaggerPartOneWreckageOptionsAmbushDead.md), [UAFTiltedDaggerPartOneWreckagePirateAcceptedNegotations](UAFTiltedDaggerPartOneWreckagePirateAcceptedNegotations.md) |
| `$global.UAFTiltedDaggerPartOne_EntiarisMarauderFleetAlive` | – | [UAFTiltedDaggerPartOneWreckageAltOptionsMaraudersStillAlive](UAFTiltedDaggerPartOneWreckageAltOptionsMaraudersStillAlive.md), [UAFTiltedDaggerPartOneWreckageDefeatedMaraudersDead](UAFTiltedDaggerPartOneWreckageDefeatedMaraudersDead.md), [UAFTiltedDaggerPartOneWreckageOptionsBoardEncounter](UAFTiltedDaggerPartOneWreckageOptionsBoardEncounter.md), [UAFTiltedDaggerPartOneWreckageOptionsBoardNoEncounterAndMarauderDefeated](UAFTiltedDaggerPartOneWreckageOptionsBoardNoEncounterAndMarauderDefeated.md) |
| `$global.UAFTiltedDaggerPartOne_GoToNur` | [UAFTiltedDaggerPartOneWreckageMizukiConvergeCont](UAFTiltedDaggerPartOneWreckageMizukiConvergeCont.md) | – |
| `$market.id` | – | [UAFBarTiltedDaggerPartOneInitialize](UAFBarTiltedDaggerPartOneInitialize.md), [UAFTiltedDaggerPartOneNurMizukiLanding](UAFTiltedDaggerPartOneNurMizukiLanding.md) |
| `$player.UAFMizukiAskedChoice1` | [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer1](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer1.md) | [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice1Disable](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice1Disable.md) |
| `$player.UAFMizukiAskedChoice2` | [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer2](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer2.md) | [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice2Disable](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice2Disable.md) |
| `$player.UAFMizukiAskedChoice3` | [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer3](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer3.md) | [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice3Disable](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice3Disable.md) |
| `$player.UAFMizukiAskedChoice4` | [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer4](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer4.md) | [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice4Disable](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice4Disable.md) |
| `$player.UAFMizukiAskedChoice5` | [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer5](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer5.md) | [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice5Disable](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswerChoice5Disable.md) |
| `$player.UAFMizukiAskedChoice6` | [UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer6](UAFTiltedDaggerPartOneNurMizukiLandingQuestionAnswer6.md) | [UAFTiltedDaggerPartOneNurMizukiLandingOption1Disable](UAFTiltedDaggerPartOneNurMizukiLandingOption1Disable.md) |
| `$player.UAFTiltedDaggerHasMetYimie` | [UAFTiltedDaggerPartOneOptionStart](UAFTiltedDaggerPartOneOptionStart.md) | [UAFBarTiltedDaggerPartOneInitialize](UAFBarTiltedDaggerPartOneInitialize.md) |
| `$player.UAFTiltedDaggerPartOnePirateFleetAmbushWon` | – | [UAFTiltedDaggerPartOneWreckageAltOptionsMaraudersStillAlive](UAFTiltedDaggerPartOneWreckageAltOptionsMaraudersStillAlive.md), [UAFTiltedDaggerPartOneWreckageOptionsAmbushDead](UAFTiltedDaggerPartOneWreckageOptionsAmbushDead.md), [UAFTiltedDaggerPartOneWreckageOptionsBoardDeciderAlt](UAFTiltedDaggerPartOneWreckageOptionsBoardDeciderAlt.md), [UAFTiltedDaggerPartOneWreckageOptionsBoardEncounter](UAFTiltedDaggerPartOneWreckageOptionsBoardEncounter.md) |
| `$player.credits` | – | [UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateADisableIfNeeded](UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateADisableIfNeeded.md), [UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateBDisableIfNeeded](UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateBDisableIfNeeded.md), [UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateCDisableIfNeeded](UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateCDisableIfNeeded.md) |
| `$player.kantaProtection` | – | [UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateEDisableKantaProtIfNeeded](UAFTiltedDaggerPartOnePirateEncounterOptionBNegotiateEDisableKantaProtIfNeeded.md) |
