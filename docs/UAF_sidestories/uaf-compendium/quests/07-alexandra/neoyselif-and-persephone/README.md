# Alexandra: conversations, missions, Persephone, rep rewards: Neoyselif, Purcellyra and Persephone Natasya

_[Alexandra: conversations, missions, Persephone, rep rewards](../README.md) · [All quest lines](../../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

### Chart 1: Neoyselif Romeo … Main Options

```mermaid
flowchart TD
  n0["UAFAlexandraClaimRepNeoyselifInd"]
  n1["UAFAlexandraClaimRepNeoyselif2"]
  n2["UAFAlexandraClaimRepNeoyselifB2"]
  n3["UAFAlexandraClaimRepNeoyselifDisableifNeeded"]
  n4["UAFAlexandraClaimRepNeoyselifDisableifNeeded3SP"]
  n5["UAFAlexandraClaimRepNeoyselifRespBuy"]
  n6["UAFAlexandraClaimRepNeoyselifRespCancel"]
  n7["UAFAlexandraClaimMaxRepInd2"]
  n8["UAFAlexandraClaimMaxRepResp2"]
  n9["UAFAlexandraClaimMaxRepRespB2"]
  n10["UAFAlexandraClaimMaxRepDisableifNeeded2"]
  n11["UAFAlexandraClaimMaxRepDisableifNeeded2SP"]
  n12["UAFAlexandraClaimMaxRepRespBuy2"]
  n13["UAFAlexandraClaimMaxRepRespCancel2"]
  n14["UAFDefaultAlexandraPersephoneContentInd2"]
  n15["UAFDefaultAlexandraPersephoneStartIntro"]
  n16["UAFDefaultAlexandraPersephoneStartCont"]
  n17["UAFDefaultAlexandraPersephoneStartCont1"]
  n18["UAFDefaultAlexandraPersephoneStartDrinccChoices"]
  n19["UAFDefaultAlexandraPersephoneStartDrinccChoicesYes"]
  n20["UAFDefaultAlexandraPersephoneStartDrinccChoicesNo"]
  n21["UAFDefaultAlexandraPersephoneStartDrinkChoicesAfter"]
  n22["UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont"]
  n23["UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont1"]
  n24["UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont2"]
  n25["UAFDefaultAlexandraPersephoneQuestions"]
  n26["UAFDefaultAlexandraPersephoneQuestionsChoices"]
  n27["UAFDefaultAlexandraPersephoneQuestionAnswerChoiceA"]
  n28["UAFDefaultAlexandraPersephoneQuestionAnswerChoiceB"]
  n29["UAFDefaultAlexandraPersephoneQuestionAnswerChoiceC"]
  n30["UAFDefaultAlexandraPersephoneQuestionAnswerSkip"]
  n31["UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionA"]
  n32["UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionB"]
  n33["UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionC"]
  s0(["▶ Trigger: UAF_PopulateVNSector"])
  s0 --> n0
  s0 --> n7
  s0 --> n14
  n0 -->|"XL-Class Combat Freighter"| n1
  n1 -->|"Continue"| n2
  n2 -->|"Buy it for $global.uafg_price credits and 3 story points"| n5
  n2 -->|"Decline"| n6
  f0{{"⚙ UAFCheckAlexandraNeoyselifBuyDisable"}}
  f0 -.-> n3
  f0 -.-> n4
  n2 -.-> f0
  n7 -->|"Ask about the strategic battlecruiser"| n8
  n8 -->|"Play along and continue"| n9
  n9 -->|"Buy it for $global.uafg_price credits and 3 story points"| n12
  n9 -->|"You changed your mind and decided not to acquire the battlecruiser just yet"| n13
  f1{{"⚙ UAFCheckAlexandraMaxRepBuyDisable2"}}
  f1 -.-> n10
  f1 -.-> n11
  n9 -.-> f1
  n14 -->|"She wants you to meet someone"| n15
  n15 -->|"Continue"| n16
  n16 -->|"Continue"| n17
  n17 -->|"#quot;...#quot;"| n18
  n18 -->|"#quot;With pleasure.#quot; (Accept the drink.)"| n19
  n18 -->|"#quot;Not right now.#quot; (Decline the drink.)"| n20
  n19 -->|"Continue"| n21
  n20 -->|"Continue"| n21
  n21 -->|"Continue"| n22
  n22 -->|"Continue"| n23
  n23 -->|"Continue"| n24
  n24 -->|"Continue"| n25
  n25 -->|"#quot;Okay.#quot;"| n26
  f2{{"⚙ UAFPersephoneInfoAsk"}}
  f2 -.-> n27
  f2 -.-> n28
  f2 -.-> n29
  f2 -.-> n30
  n26 -.-> f2
  n27 -->|"Ask about herself"| n31
  n28 -->|"Ask about her military career"| n32
  n29 -->|"Ask about her personal life"| n33
  x0>"↗ UAFDefaultAlexandraPersephoneAfterQuestions<br/>(chart 4)"]
  n30 -->|"#quot;I have no more questions.#quot;"| x0
  x1>"↗ UAFDefaultAlexandraPersephoneQuestionAnswerChoice1<br/>(chart 2)"]
  f3{{"⚙ UAFPersephoneInfoAskHerself"}}
  f3 -.-> x1
  x2>"↗ UAFDefaultAlexandraPersephoneQuestionAnswerChoice1Disable<br/>(chart 2)"]
  f3 -.-> x2
  x3>"↗ UAFDefaultAlexandraPersephoneQuestionAnswerChoice2<br/>(chart 2)"]
  f3 -.-> x3
  x4>"↗ UAFDefaultAlexandraPersephoneQuestionAnswerChoice2Disable<br/>(chart 2)"]
  f3 -.-> x4
  x5>"↗ UAFDefaultAlexandraPersephoneQuestionAnswerChoice5<br/>(chart 2)"]
  f3 -.-> x5
  x6>"↗ UAFDefaultAlexandraPersephoneQuestionAnswerChoice5Disable<br/>(chart 2)"]
  f3 -.-> x6
  x7>"↗ UAFDefaultAlexandraPersephoneQuestionAnswerChoice6<br/>(chart 2)"]
  f3 -.-> x7
  x8>"↗ UAFDefaultAlexandraPersephoneQuestionAnswerChoice6Disable<br/>(chart 2)"]
  f3 -.-> x8
  x9>"↗ UAFDefaultAlexandraPersephoneQuestionAnswerChoiceHerselfESC<br/>(chart 2)"]
  f3 -.-> x9
  n31 -.-> f3
  x10>"↗ UAFDefaultAlexandraPersephoneQuestionAnswerChoice0<br/>(chart 2)"]
  f4{{"⚙ UAFPersephoneInfoAskCareer"}}
  f4 -.-> x10
  x11>"↗ UAFDefaultAlexandraPersephoneQuestionAnswerChoice0Disable<br/>(chart 2)"]
  f4 -.-> x11
  x12>"↗ UAFDefaultAlexandraPersephoneQuestionAnswerChoice7<br/>(chart 2)"]
  f4 -.-> x12
  x13>"↗ UAFDefaultAlexandraPersephoneQuestionAnswerChoice7Disable<br/>(chart 2)"]
  f4 -.-> x13
  x14>"↗ UAFDefaultAlexandraPersephoneQuestionAnswerChoiceCareerfESC<br/>(chart 2)"]
  f4 -.-> x14
  n32 -.-> f4
  x15>"↗ UAFDefaultAlexandraPersephoneQuestionAnswerChoice3<br/>(chart 2)"]
  f5{{"⚙ UAFPersephoneInfoAskPersonal"}}
  f5 -.-> x15
  x16>"↗ UAFDefaultAlexandraPersephoneQuestionAnswerChoice3Disable<br/>(chart 2)"]
  f5 -.-> x16
  x17>"↗ UAFDefaultAlexandraPersephoneQuestionAnswerChoice4<br/>(chart 2)"]
  f5 -.-> x17
  x18>"↗ UAFDefaultAlexandraPersephoneQuestionAnswerChoice4Disable<br/>(chart 2)"]
  f5 -.-> x18
  x19>"↗ UAFDefaultAlexandraPersephoneQuestionAnswerChoicePersonalESC<br/>(chart 2)"]
  f5 -.-> x19
  n33 -.-> f5
  h0{{"↺ FireAll UAF_PopulateVNSector"}}
  n5 -.-> h0
  n6 -.-> h0
  n12 -.-> h0
  n13 -.-> h0
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class s0 startNode
```

### Chart 2: Herself … Herself

_Node names drop the shared prefix `UAFDefaultAlexandraPersephone` (so `UAFDefaultAlexandraPersephoneXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["QuestionAnswerChoice1"]
  n1["QuestionAnswerChoice1Disable"]
  n2["QuestionAnswerChoice2"]
  n3["QuestionAnswerChoice2Disable"]
  n4["QuestionAnswerChoice5"]
  n5["QuestionAnswerChoice5Disable"]
  n6["QuestionAnswerChoice6"]
  n7["QuestionAnswerChoice6Disable"]
  n8["QuestionAnswerChoiceHerselfESC"]
  n9["QuestionAnswerChoice0"]
  n10["QuestionAnswerChoice0Disable"]
  n11["QuestionAnswerChoice7"]
  n12["QuestionAnswerChoice7Disable"]
  n13["QuestionAnswerChoiceCareerfESC"]
  n14["QuestionAnswerChoice3"]
  n15["QuestionAnswerChoice3Disable"]
  n16["QuestionAnswerChoice4"]
  n17["QuestionAnswerChoice4Disable"]
  n18["QuestionAnswerChoicePersonalESC"]
  n19["QuestionAnswer1"]
  n20["QuestionAnswer1End"]
  n21["QuestionAnswer2"]
  n22["QuestionAnswer2End"]
  n23["QuestionAnswer2a"]
  n24["QuestionAnswer2aEnd"]
  n25["QuestionAnswer5"]
  n26["QuestionAnswer5End"]
  n27["QuestionAnswer6"]
  n28["QuestionAnswer6End"]
  x0>"↗ QuestionAnswerChoiceOptionA<br/>(chart 1)"]
  x0 -.->|"FireAll UAFPersephoneInfoAskHerself"| n0
  x0 -.->|"FireAll UAFPersephoneInfoAskHerself"| n1
  x0 -.->|"FireAll UAFPersephoneInfoAskHerself"| n2
  x0 -.->|"FireAll UAFPersephoneInfoAskHerself"| n3
  x0 -.->|"FireAll UAFPersephoneInfoAskHerself"| n4
  x0 -.->|"FireAll UAFPersephoneInfoAskHerself"| n5
  x0 -.->|"FireAll UAFPersephoneInfoAskHerself"| n6
  x0 -.->|"FireAll UAFPersephoneInfoAskHerself"| n7
  x0 -.->|"FireAll UAFPersephoneInfoAskHerself"| n8
  x1>"↗ QuestionAnswerChoiceOptionB<br/>(chart 1)"]
  x1 -.->|"FireAll UAFPersephoneInfoAskCareer"| n9
  x1 -.->|"FireAll UAFPersephoneInfoAskCareer"| n10
  x1 -.->|"FireAll UAFPersephoneInfoAskCareer"| n11
  x1 -.->|"FireAll UAFPersephoneInfoAskCareer"| n12
  x1 -.->|"FireAll UAFPersephoneInfoAskCareer"| n13
  x2>"↗ QuestionAnswerChoiceOptionC<br/>(chart 1)"]
  x2 -.->|"FireAll UAFPersephoneInfoAskPersonal"| n14
  x2 -.->|"FireAll UAFPersephoneInfoAskPersonal"| n15
  x2 -.->|"FireAll UAFPersephoneInfoAskPersonal"| n16
  x2 -.->|"FireAll UAFPersephoneInfoAskPersonal"| n17
  x2 -.->|"FireAll UAFPersephoneInfoAskPersonal"| n18
  n0 -->|"#quot;Tell me about your combat history.#quot;"| n19
  n2 -->|"#quot;What are your hobbies?#quot;"| n21
  n4 -->|"#quot;How did you grow up?#quot;"| n25
  n6 -->|"#quot;Tell me about yourself.#quot;"| n27
  x3>"↗ QuestionsChoices<br/>(chart 1)"]
  n8 -->|"Back"| x3
  x4>"↗ QuestionAnswer0<br/>(chart 3)"]
  n9 -->|"#quot;What are your skills?#quot;"| x4
  x5>"↗ QuestionAnswer7<br/>(chart 4)"]
  n11 -->|"#quot;What do you think of your own ship?#quot;"| x5
  n13 -->|"Back"| x3
  x6>"↗ QuestionAnswer3<br/>(chart 3)"]
  n14 -->|"#quot;Tell me about your family.#quot;"| x6
  x7>"↗ QuestionAnswer4<br/>(chart 3)"]
  n16 -->|"#quot;Do you have any loved ones?#quot;"| x7
  n18 -->|"Back"| x3
  n19 -->|"#quot;That's quite interesting.#quot;"| n20
  x8>"↗ QuestionAnswerChoiceA<br/>(chart 1)"]
  f0{{"⚙ UAFPersephoneInfoAsk"}}
  f0 -.-> x8
  x9>"↗ QuestionAnswerChoiceB<br/>(chart 1)"]
  f0 -.-> x9
  x10>"↗ QuestionAnswerChoiceC<br/>(chart 1)"]
  f0 -.-> x10
  x11>"↗ QuestionAnswerSkip<br/>(chart 1)"]
  f0 -.-> x11
  n20 -.-> f0
  n21 -->|"#quot;Yes.#quot;"| n23
  n21 -->|"#quot;Nevermind.#quot;"| n22
  n22 -.-> f0
  n23 -->|"#quot;Oh...#quot;"| n24
  n24 -.-> f0
  n25 -->|"#quot;I see.#quot;"| n26
  n26 -.-> f0
  n27 -->|"#quot;Right, haha...#quot;"| n28
  n28 -.-> f0
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
```

### Chart 3: Career … Personal

_Node names drop the shared prefix `UAFDefaultAlexandraPersephone` (so `UAFDefaultAlexandraPersephoneXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["QuestionAnswer3"]
  n1["QuestionAnswer3End"]
  n2["QuestionAnswer3a"]
  n3["QuestionAnswer3aEnd"]
  n4["QuestionAnswer3b"]
  n5["QuestionAnswer3bEnd"]
  n6["QuestionAnswer3c"]
  n7["QuestionAnswer3cEnd"]
  n8["QuestionAnswer4"]
  n9["QuestionAnswer4End"]
  n10["QuestionAnswer4a"]
  n11["QuestionAnswer4aEnd"]
  n12["QuestionAnswer4b"]
  n13["QuestionAnswer4bEnd"]
  n14["QuestionAnswer4c"]
  n15["QuestionAnswer4cEnd"]
  n16["QuestionAnswer0"]
  n17["QuestionAnswer0End"]
  x0>"↗ QuestionAnswerChoice3<br/>(chart 2)"]
  x0 -->|"#quot;Tell me about your family.#quot;"| n0
  x1>"↗ QuestionAnswerChoice4<br/>(chart 2)"]
  x1 -->|"#quot;Do you have any loved ones?#quot;"| n8
  x2>"↗ QuestionAnswerChoice0<br/>(chart 2)"]
  x2 -->|"#quot;What are your skills?#quot;"| n16
  n0 -->|"#quot;Yes.#quot;"| n2
  n0 -->|"#quot;Nevermind.#quot;"| n1
  x3>"↗ QuestionAnswerChoiceA<br/>(chart 1)"]
  f0{{"⚙ UAFPersephoneInfoAsk"}}
  f0 -.-> x3
  x4>"↗ QuestionAnswerChoiceB<br/>(chart 1)"]
  f0 -.-> x4
  x5>"↗ QuestionAnswerChoiceC<br/>(chart 1)"]
  f0 -.-> x5
  x6>"↗ QuestionAnswerSkip<br/>(chart 1)"]
  f0 -.-> x6
  n1 -.-> f0
  n2 -->|"#quot;Yes.#quot;"| n4
  n2 -->|"#quot;Nevermind.#quot;"| n3
  n3 -.-> f0
  n4 -->|"#quot;Yes.#quot;"| n6
  n4 -->|"#quot;Nevermind.#quot;"| n5
  n5 -.-> f0
  n6 -->|"#quot;...#quot;"| n7
  n7 -.-> f0
  n8 -->|"#quot;Yes.#quot;"| n10
  n8 -->|"#quot;Nevermind.#quot;"| n9
  n9 -.-> f0
  n10 -->|"#quot;Yes.#quot;"| n12
  n10 -->|"#quot;Nevermind.#quot;"| n11
  n11 -.-> f0
  n12 -->|"#quot;Yes.#quot;"| n14
  n12 -->|"#quot;Nevermind.#quot;"| n13
  n13 -.-> f0
  n14 -->|"#quot;...#quot;"| n15
  n15 -.-> f0
  n16 -->|"#quot;You're quite the officer.#quot;"| n17
  n17 -.-> f0
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
```

### Chart 4: Hidden … Again

_Node names drop the shared prefix `UAFDefaultAlexandraPersephone` (so `UAFDefaultAlexandraPersephoneXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["QuestionAnswer7"]
  n1["QuestionAnswer7End"]
  n2["QuestionAnswer7a"]
  n3["QuestionAnswer7aEnd"]
  n4["AfterQuestions"]
  n5["AlexBackChoices"]
  n6["AlexBackChoicesOpt0"]
  n7["AlexBackChoicesOpt0InsistedFamily"]
  n8["AlexBackChoicesOpt0InsistedLoved"]
  n9["AlexBackChoicesOpt0InsistedTwice"]
  n10["AlexBackChoicesOpt1"]
  n11["AlexBackChoicesOpt1InsistedFamily"]
  n12["AlexBackChoicesOpt1InsistedLoved"]
  n13["AlexBackChoicesOpt1InsistedTwice"]
  n14["AlexBackAnswered"]
  n15["DisableifNeeded2"]
  n16["DisableifNeeded2SP"]
  n17["RecruitCont"]
  n18["RecruitCont1"]
  n19["RecruitCont2"]
  n20["RecruitCont3"]
  n21["RecruitContEND"]
  n22["ChangeMind"]
  n23["ChangeMindEND"]
  n24["ContentAgain"]
  n25["StartIntroAgain"]
  n26["StartIntroAgainCont"]
  n27["AlexBackAnsweredAgain"]
  n28["DisableifNeeded2Again"]
  n29["DisableifNeeded2SPAgain"]
  n30["RecruitContAgain"]
  n31["ChangeMindAgain"]
  n32["ChangeMindAgainEND"]
  x0>"↗ QuestionAnswerChoice7<br/>(chart 2)"]
  x0 -->|"#quot;What do you think of your own ship?#quot;"| n0
  x1>"↗ QuestionAnswerSkip<br/>(chart 1)"]
  x1 -->|"#quot;I have no more questions.#quot;"| n4
  s0(["▶ Trigger: PopulateOptions"])
  s0 --> n24
  n0 -->|"#quot;What do you mean?#quot;"| n2
  n0 -->|"#quot;I see...#quot;"| n1
  x2>"↗ QuestionAnswerChoiceA<br/>(chart 1)"]
  f0{{"⚙ UAFPersephoneInfoAsk"}}
  f0 -.-> x2
  x3>"↗ QuestionAnswerChoiceB<br/>(chart 1)"]
  f0 -.-> x3
  x4>"↗ QuestionAnswerChoiceC<br/>(chart 1)"]
  f0 -.-> x4
  f0 -.-> x1
  n1 -.-> f0
  n2 -->|"#quot;Right...#quot;"| n3
  n3 -.-> f0
  n4 -->|"Keep it cool"| n5
  n5 -->|"#quot;I think we’ll get along well.#quot;"| n6
  n5 -->|"#quot;I think we’ll get along well.#quot; (if $player.insistedFamily)"| n7
  n5 -->|"#quot;I think we’ll get along well.#quot; (if $player.insistedLovedOnes)"| n8
  n5 -->|"#quot;I think we’ll get along well.#quot; (if $player.insistedFamily; $player.insistedLovedOnes)"| n9
  n5 -->|"#quot;She is... something.#quot;"| n10
  n5 -->|"#quot;She is... something.#quot; (if $player.insistedFamily)"| n11
  n5 -->|"#quot;She is... something.#quot; (if $player.insistedLovedOnes)"| n12
  n5 -->|"#quot;She is... something.#quot; (if $player.insistedFamily; $player.insistedLovedOnes)"| n13
  n6 -->|"Continue"| n14
  n7 -->|"Continue"| n14
  n8 -->|"Continue"| n14
  n9 -->|"Continue"| n14
  n10 -->|"Continue"| n14
  n11 -->|"Continue"| n14
  n12 -->|"Continue"| n14
  n13 -->|"Continue"| n14
  n14 -->|"#quot;I’ve decided to take her on as an officer in my fleet.#quot;"| n17
  n14 -->|"#quot;I’ll consider it. Please give me more time to decide.#quot;"| n22
  f1{{"⚙ RecruitDisable2"}}
  f1 -.-> n15
  f1 -.-> n16
  n14 -.-> f1
  n17 -->|"#quot;I hope so too.#quot;"| n18
  n18 -->|"Continue"| n19
  n19 -->|"Continue"| n20
  n20 -->|"Leave"| n21
  n22 -->|"Leave"| n23
  n22 -->|"Leave"| n32
  n24 -->|"Ask about Persephone"| n25
  n25 -->|"#quot;I understand.#quot;"| n26
  n26 -->|"Continue"| n27
  n27 -->|"#quot;I’ve decided to take her on as an officer in my fleet.#quot;"| n30
  n27 -->|"Decline"| n31
  f2{{"⚙ RecruitDisable2Again"}}
  f2 -.-> n28
  f2 -.-> n29
  n27 -.-> f2
  n30 -->|"#quot;I hope so too.#quot;"| n18
  n31 -->|"Leave"| n23
  n31 -->|"Leave"| n32
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class n21,n23,n32 endNode
  class s0 startNode
```


## Events

- **Neoyselif Romeo**
  - [UAFAlexandraClaimRepNeoyselifInd](UAFAlexandraClaimRepNeoyselifInd.md) · `UAF_PopulateVNSector`
  - [UAFAlexandraClaimRepNeoyselif2](UAFAlexandraClaimRepNeoyselif2.md) · `DialogOptionSelected` — ""Starfarer, a word. You handled yourself well. You have earned your keep and a modicum of …"
  - [UAFAlexandraClaimRepNeoyselifB2](UAFAlexandraClaimRepNeoyselifB2.md) · `DialogOptionSelected` — ""This freighter is the Neoyselif Romeo. A prototype 'combat freighter', she's meant to hav…"
  - [UAFAlexandraClaimRepNeoyselifDisableifNeeded](UAFAlexandraClaimRepNeoyselifDisableifNeeded.md) · `UAFCheckAlexandraNeoyselifBuyDisable`
  - [UAFAlexandraClaimRepNeoyselifDisableifNeeded3SP](UAFAlexandraClaimRepNeoyselifDisableifNeeded3SP.md) · `UAFCheckAlexandraNeoyselifBuyDisable`
  - [UAFAlexandraClaimRepNeoyselifRespBuy](UAFAlexandraClaimRepNeoyselifRespBuy.md) · `DialogOptionSelected`
  - [UAFAlexandraClaimRepNeoyselifRespCancel](UAFAlexandraClaimRepNeoyselifRespCancel.md) · `DialogOptionSelected`
- _Alexandra - Purcellyra & Persephone_
- **Natasya Flagship**
  - [UAFAlexandraClaimMaxRepInd2](UAFAlexandraClaimMaxRepInd2.md) · `UAF_PopulateVNSector`
  - [UAFAlexandraClaimMaxRepResp2](UAFAlexandraClaimMaxRepResp2.md) · `DialogOptionSelected` — ""Ah, hello again $playerName, you're back already? I noticed you've been coming back to me…"
  - [UAFAlexandraClaimMaxRepRespB2](UAFAlexandraClaimMaxRepRespB2.md) · `DialogOptionSelected` — ""You see that ship over there? That's Rear Admiral Persephone Natasya's flagship, the Song…"
  - [UAFAlexandraClaimMaxRepDisableifNeeded2](UAFAlexandraClaimMaxRepDisableifNeeded2.md) · `UAFCheckAlexandraMaxRepBuyDisable2`
  - [UAFAlexandraClaimMaxRepDisableifNeeded2SP](UAFAlexandraClaimMaxRepDisableifNeeded2SP.md) · `UAFCheckAlexandraMaxRepBuyDisable2`
  - [UAFAlexandraClaimMaxRepRespBuy2](UAFAlexandraClaimMaxRepRespBuy2.md) · `DialogOptionSelected`
  - [UAFAlexandraClaimMaxRepRespCancel2](UAFAlexandraClaimMaxRepRespCancel2.md) · `DialogOptionSelected`
- **Special Officer - Persephone Natasya**
  - [UAFDefaultAlexandraPersephoneContentInd2](UAFDefaultAlexandraPersephoneContentInd2.md) · `UAF_PopulateVNSector`
  - [UAFDefaultAlexandraPersephoneStartIntro](UAFDefaultAlexandraPersephoneStartIntro.md) · `DialogOptionSelected` — "You arrive at the administration section of the station, navigating toward her so-called p…"
  - [UAFDefaultAlexandraPersephoneStartCont](UAFDefaultAlexandraPersephoneStartCont.md) · `DialogOptionSelected` — "The air is thick with the smell of alcohol, and already you see emptied bottles of Eventid…"
  - [UAFDefaultAlexandraPersephoneStartCont1](UAFDefaultAlexandraPersephoneStartCont1.md) · `DialogOptionSelected` — "You recognize Alexandra immediately, dark hair framing her blazing golden eyes. Behind Ale…"
  - [UAFDefaultAlexandraPersephoneStartDrinccChoices](UAFDefaultAlexandraPersephoneStartDrinccChoices.md) · `DialogOptionSelected` — ""Thanks for meeting me on such short notice." She smiles at you as she finds glasses for t…"
  - [UAFDefaultAlexandraPersephoneStartDrinccChoicesYes](UAFDefaultAlexandraPersephoneStartDrinccChoicesYes.md) · `DialogOptionSelected` — ""Attaboy!" She clears her glass with ease.…"
  - [UAFDefaultAlexandraPersephoneStartDrinccChoicesNo](UAFDefaultAlexandraPersephoneStartDrinccChoicesNo.md) · `DialogOptionSelected` — ""Don’t like my selection of drinks or something?" She gives an icy look before taking a sw…"
  - [UAFDefaultAlexandraPersephoneStartDrinkChoicesAfter](UAFDefaultAlexandraPersephoneStartDrinkChoicesAfter.md) · `DialogOptionSelected` — "She seats herself at her desk, pouring a glass for herself. "To business, then." Her lips …"
  - [UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont](UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont.md) · `DialogOptionSelected` — ""I would like to offer you the Vice Admiral’s services. Take her into your fleet, let her …"
  - [UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont1](UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont1.md) · `DialogOptionSelected` — ""A couple of suggestions, $playerName." She puts an arm around you. "One. Try not to ask t…"
  - [UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont2](UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont2.md) · `DialogOptionSelected` — ""Well, I’m sure you two have a lot to discuss. I shall leave you two to get acquainted." S…"
  - [UAFDefaultAlexandraPersephoneQuestions](UAFDefaultAlexandraPersephoneQuestions.md) · `DialogOptionSelected` — "The Vice Admiral turns around. Her smile is mirthless as she strides toward you. At around…"
  - [UAFDefaultAlexandraPersephoneQuestionsChoices](UAFDefaultAlexandraPersephoneQuestionsChoices.md) · `DialogOptionSelected` — ""So, what do you want to know?" She stares at you, unamused. OR "What else do you to want …"
- **Main Options**
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceA](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceA.md) · `UAFPersephoneInfoAsk`
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceB](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceB.md) · `UAFPersephoneInfoAsk`
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceC](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceC.md) · `UAFPersephoneInfoAsk`
  - [UAFDefaultAlexandraPersephoneQuestionAnswerSkip](UAFDefaultAlexandraPersephoneQuestionAnswerSkip.md) · `UAFPersephoneInfoAsk`
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionA](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionA.md) · `DialogOptionSelected`
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionB](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionB.md) · `DialogOptionSelected`
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionC](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceOptionC.md) · `DialogOptionSelected`
- **Herself**
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoice1](UAFDefaultAlexandraPersephoneQuestionAnswerChoice1.md) · `UAFPersephoneInfoAskHerself`
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoice1Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice1Disable.md) · `UAFPersephoneInfoAskHerself`
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoice2](UAFDefaultAlexandraPersephoneQuestionAnswerChoice2.md) · `UAFPersephoneInfoAskHerself`
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoice2Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice2Disable.md) · `UAFPersephoneInfoAskHerself`
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoice5](UAFDefaultAlexandraPersephoneQuestionAnswerChoice5.md) · `UAFPersephoneInfoAskHerself`
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoice5Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice5Disable.md) · `UAFPersephoneInfoAskHerself`
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoice6](UAFDefaultAlexandraPersephoneQuestionAnswerChoice6.md) · `UAFPersephoneInfoAskHerself`
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoice6Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice6Disable.md) · `UAFPersephoneInfoAskHerself`
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceHerselfESC](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceHerselfESC.md) · `UAFPersephoneInfoAskHerself`
- **Career**
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoice0](UAFDefaultAlexandraPersephoneQuestionAnswerChoice0.md) · `UAFPersephoneInfoAskCareer`
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoice0Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice0Disable.md) · `UAFPersephoneInfoAskCareer`
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoice7](UAFDefaultAlexandraPersephoneQuestionAnswerChoice7.md) · `UAFPersephoneInfoAskCareer`
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoice7Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice7Disable.md) · `UAFPersephoneInfoAskCareer`
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoiceCareerfESC](UAFDefaultAlexandraPersephoneQuestionAnswerChoiceCareerfESC.md) · `UAFPersephoneInfoAskCareer`
- **Personal**
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoice3](UAFDefaultAlexandraPersephoneQuestionAnswerChoice3.md) · `UAFPersephoneInfoAskPersonal`
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoice3Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice3Disable.md) · `UAFPersephoneInfoAskPersonal`
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoice4](UAFDefaultAlexandraPersephoneQuestionAnswerChoice4.md) · `UAFPersephoneInfoAskPersonal`
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoice4Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice4Disable.md) · `UAFPersephoneInfoAskPersonal`
  - [UAFDefaultAlexandraPersephoneQuestionAnswerChoicePersonalESC](UAFDefaultAlexandraPersephoneQuestionAnswerChoicePersonalESC.md) · `UAFPersephoneInfoAskPersonal`
- **Herself**
  - [UAFDefaultAlexandraPersephoneQuestionAnswer1](UAFDefaultAlexandraPersephoneQuestionAnswer1.md) · `DialogOptionSelected` — ""I’ve fought in numerous engagements, though most are search and destroy missions. I’ve do…"
  - [UAFDefaultAlexandraPersephoneQuestionAnswer1End](UAFDefaultAlexandraPersephoneQuestionAnswer1End.md) · `DialogOptionSelected`
  - [UAFDefaultAlexandraPersephoneQuestionAnswer2](UAFDefaultAlexandraPersephoneQuestionAnswer2.md) · `DialogOptionSelected` — ""Do you really want to know?" Persephone’s voice is a soft playful whisper, yet her eyes a…"
  - [UAFDefaultAlexandraPersephoneQuestionAnswer2End](UAFDefaultAlexandraPersephoneQuestionAnswer2End.md) · `DialogOptionSelected`
  - [UAFDefaultAlexandraPersephoneQuestionAnswer2a](UAFDefaultAlexandraPersephoneQuestionAnswer2a.md) · `DialogOptionSelected` — "Her lips curl upward, eyes bemused. "Firing missiles."…"
  - [UAFDefaultAlexandraPersephoneQuestionAnswer2aEnd](UAFDefaultAlexandraPersephoneQuestionAnswer2aEnd.md) · `DialogOptionSelected`
  - [UAFDefaultAlexandraPersephoneQuestionAnswer5](UAFDefaultAlexandraPersephoneQuestionAnswer5.md) · `DialogOptionSelected` — ""By surviving." She says matter of factly.…"
  - [UAFDefaultAlexandraPersephoneQuestionAnswer5End](UAFDefaultAlexandraPersephoneQuestionAnswer5End.md) · `DialogOptionSelected`
  - [UAFDefaultAlexandraPersephoneQuestionAnswer6](UAFDefaultAlexandraPersephoneQuestionAnswer6.md) · `DialogOptionSelected` — ""You already know my name. What else is there to talk about?"…"
  - [UAFDefaultAlexandraPersephoneQuestionAnswer6End](UAFDefaultAlexandraPersephoneQuestionAnswer6End.md) · `DialogOptionSelected`
- **Career**
  - [UAFDefaultAlexandraPersephoneQuestionAnswer3](UAFDefaultAlexandraPersephoneQuestionAnswer3.md) · `DialogOptionSelected` — ""Do you really want to know?" Her voice slices into your ear, and her eyes glower.…"
  - [UAFDefaultAlexandraPersephoneQuestionAnswer3End](UAFDefaultAlexandraPersephoneQuestionAnswer3End.md) · `DialogOptionSelected`
  - [UAFDefaultAlexandraPersephoneQuestionAnswer3a](UAFDefaultAlexandraPersephoneQuestionAnswer3a.md) · `DialogOptionSelected` — ""Truly?" She asks, inching closer, her smile slightly too wide to be natural.…"
  - [UAFDefaultAlexandraPersephoneQuestionAnswer3aEnd](UAFDefaultAlexandraPersephoneQuestionAnswer3aEnd.md) · `DialogOptionSelected`
  - [UAFDefaultAlexandraPersephoneQuestionAnswer3b](UAFDefaultAlexandraPersephoneQuestionAnswer3b.md) · `DialogOptionSelected` — ""You really want to know?" She squeezes tight against the glass. Her eyes seem aglow with …"
  - [UAFDefaultAlexandraPersephoneQuestionAnswer3bEnd](UAFDefaultAlexandraPersephoneQuestionAnswer3bEnd.md) · `DialogOptionSelected`
  - [UAFDefaultAlexandraPersephoneQuestionAnswer3c](UAFDefaultAlexandraPersephoneQuestionAnswer3c.md) · `DialogOptionSelected` — ""Pity." There are cold daggers in her smile. "How you managed to gain Alexandra’s favor is…"
  - [UAFDefaultAlexandraPersephoneQuestionAnswer3cEnd](UAFDefaultAlexandraPersephoneQuestionAnswer3cEnd.md) · `DialogOptionSelected`
  - [UAFDefaultAlexandraPersephoneQuestionAnswer4](UAFDefaultAlexandraPersephoneQuestionAnswer4.md) · `DialogOptionSelected` — ""Do you really want to know?" Her voice slices into your ear, and her eyes glower.…"
  - [UAFDefaultAlexandraPersephoneQuestionAnswer4End](UAFDefaultAlexandraPersephoneQuestionAnswer4End.md) · `DialogOptionSelected`
  - [UAFDefaultAlexandraPersephoneQuestionAnswer4a](UAFDefaultAlexandraPersephoneQuestionAnswer4a.md) · `DialogOptionSelected` — ""Truly?" She asks, inching closer, her smile slightly too wide to be natural.…"
  - [UAFDefaultAlexandraPersephoneQuestionAnswer4aEnd](UAFDefaultAlexandraPersephoneQuestionAnswer4aEnd.md) · `DialogOptionSelected`
  - [UAFDefaultAlexandraPersephoneQuestionAnswer4b](UAFDefaultAlexandraPersephoneQuestionAnswer4b.md) · `DialogOptionSelected` — ""You really want to know?" She squeezes tight against the glass. Her eyes seem aglow with …"
  - [UAFDefaultAlexandraPersephoneQuestionAnswer4bEnd](UAFDefaultAlexandraPersephoneQuestionAnswer4bEnd.md) · `DialogOptionSelected`
  - [UAFDefaultAlexandraPersephoneQuestionAnswer4c](UAFDefaultAlexandraPersephoneQuestionAnswer4c.md) · `DialogOptionSelected` — ""Enough!" Her voice is deceptively soft. The smiling officer squints ever so slightly. "I …"
  - [UAFDefaultAlexandraPersephoneQuestionAnswer4cEnd](UAFDefaultAlexandraPersephoneQuestionAnswer4cEnd.md) · `DialogOptionSelected`
- **Personal**
  - [UAFDefaultAlexandraPersephoneQuestionAnswer0](UAFDefaultAlexandraPersephoneQuestionAnswer0.md) · `DialogOptionSelected` — "You carefully peruse each detail of her skills. You ask her more questions to establish wh…"
  - [UAFDefaultAlexandraPersephoneQuestionAnswer0End](UAFDefaultAlexandraPersephoneQuestionAnswer0End.md) · `DialogOptionSelected`
- **Hidden**
  - [UAFDefaultAlexandraPersephoneQuestionAnswer7](UAFDefaultAlexandraPersephoneQuestionAnswer7.md) · `DialogOptionSelected` — ""It serves its purpose." She says bluntly. "And I think it suits me."…"
  - [UAFDefaultAlexandraPersephoneQuestionAnswer7End](UAFDefaultAlexandraPersephoneQuestionAnswer7End.md) · `DialogOptionSelected`
  - [UAFDefaultAlexandraPersephoneQuestionAnswer7a](UAFDefaultAlexandraPersephoneQuestionAnswer7a.md) · `DialogOptionSelected` — ""It helps with my hobby." She gives an unsettling smirk.…"
  - [UAFDefaultAlexandraPersephoneQuestionAnswer7aEnd](UAFDefaultAlexandraPersephoneQuestionAnswer7aEnd.md) · `DialogOptionSelected`
  - [UAFDefaultAlexandraPersephoneAfterQuestions](UAFDefaultAlexandraPersephoneAfterQuestions.md) · `DialogOptionSelected` — ""Done? Very well." With little else to converse about, you awkwardly enjoy your drink with…"
  - [UAFDefaultAlexandraPersephoneAlexBackChoices](UAFDefaultAlexandraPersephoneAlexBackChoices.md) · `DialogOptionSelected` — "After some time Alexandra returns, the bottle emptied. "So what do you think?" She asks, h…"
  - [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0.md) · `DialogOptionSelected` — "She chuckles. "I certainly hope so."…"
  - [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedFamily](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedFamily.md) · `DialogOptionSelected` — ""But $playerName, how insipid of you. You still asked sensitive questions despite my warni…"
  - [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedLoved](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedLoved.md) · `DialogOptionSelected` — ""But $playerName, how insipid of you. You still asked sensitive questions despite my warni…"
  - [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedTwice](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedTwice.md) · `DialogOptionSelected` — ""But $playerName, how insipid of you. You still asked sensitive questions despite my warni…"
  - [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1.md) · `DialogOptionSelected` — "She chuckles. "Don’t take it to heart. She just has no time for nonsense."…"
  - [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedFamily](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedFamily.md) · `DialogOptionSelected` — ""But $playerName, how insipid of you. You still asked sensitive questions despite my warni…"
  - [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedLoved](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedLoved.md) · `DialogOptionSelected` — ""But $playerName, how insipid of you. You still asked sensitive questions despite my warni…"
  - [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedTwice](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedTwice.md) · `DialogOptionSelected` — ""But $playerName, how insipid of you. You still asked sensitive questions despite my warni…"
  - [UAFDefaultAlexandraPersephoneAlexBackAnswered](UAFDefaultAlexandraPersephoneAlexBackAnswered.md) · `DialogOptionSelected` — ""And the final decision?"…"
  - [UAFDefaultAlexandraPersephoneDisableifNeeded2](UAFDefaultAlexandraPersephoneDisableifNeeded2.md) · `UAFDefaultAlexandraPersephoneRecruitDisable2`
  - [UAFDefaultAlexandraPersephoneDisableifNeeded2SP](UAFDefaultAlexandraPersephoneDisableifNeeded2SP.md) · `UAFDefaultAlexandraPersephoneRecruitDisable2`
  - [UAFDefaultAlexandraPersephoneRecruitCont](UAFDefaultAlexandraPersephoneRecruitCont.md) · `DialogOptionSelected` — ""Excellent! You won’t regret it." Alexandra downs a glass in celebration.…"
  - [UAFDefaultAlexandraPersephoneRecruitCont1](UAFDefaultAlexandraPersephoneRecruitCont1.md) · `DialogOptionSelected` — "After concluding, you, Alexandra and Persephone meet at the dock where the Vice Admiral is…"
  - [UAFDefaultAlexandraPersephoneRecruitCont2](UAFDefaultAlexandraPersephoneRecruitCont2.md) · `DialogOptionSelected` — "Alexandra sees you off, yelling. "Take care of each other! Don’t forget to get me some boo…"
  - [UAFDefaultAlexandraPersephoneRecruitCont3](UAFDefaultAlexandraPersephoneRecruitCont3.md) · `DialogOptionSelected` — "You head to your own shuttle, a new officer added to your command. As your craft takes off…"
  - [UAFDefaultAlexandraPersephoneRecruitContEND](UAFDefaultAlexandraPersephoneRecruitContEND.md) · `DialogOptionSelected`
  - [UAFDefaultAlexandraPersephoneChangeMind](UAFDefaultAlexandraPersephoneChangeMind.md) · `DialogOptionSelected` — "Alexandra sighs. "Of course you would need to think it over. Very well. Don’t take too lon…"
  - [UAFDefaultAlexandraPersephoneChangeMindEND](UAFDefaultAlexandraPersephoneChangeMindEND.md) · `DialogOptionSelected`
- **Again**
  - [UAFDefaultAlexandraPersephoneContentAgain](UAFDefaultAlexandraPersephoneContentAgain.md) · `PopulateOptions`
  - [UAFDefaultAlexandraPersephoneStartIntroAgain](UAFDefaultAlexandraPersephoneStartIntroAgain.md) · `DialogOptionSelected` — ""Ah, $playerName. I hope you can conclude the matter of taking Persephone into your fleet.…"
  - [UAFDefaultAlexandraPersephoneStartIntroAgainCont](UAFDefaultAlexandraPersephoneStartIntroAgainCont.md) · `DialogOptionSelected` — "Alexandra taps her holopad and a holoscreen of the Vice Admiral Natasya materializes on th…"
  - [UAFDefaultAlexandraPersephoneAlexBackAnsweredAgain](UAFDefaultAlexandraPersephoneAlexBackAnsweredAgain.md) · `DialogOptionSelected` — ""So, what will it be this time? I hope you've think hard enough, captain."…"
  - [UAFDefaultAlexandraPersephoneDisableifNeeded2Again](UAFDefaultAlexandraPersephoneDisableifNeeded2Again.md) · `UAFDefaultAlexandraPersephoneRecruitDisable2Again`
  - [UAFDefaultAlexandraPersephoneDisableifNeeded2SPAgain](UAFDefaultAlexandraPersephoneDisableifNeeded2SPAgain.md) · `UAFDefaultAlexandraPersephoneRecruitDisable2Again`
  - [UAFDefaultAlexandraPersephoneRecruitContAgain](UAFDefaultAlexandraPersephoneRecruitContAgain.md) · `DialogOptionSelected` — ""Excellent! You won’t regret it." Alexandra downs a glass in celebration.…"
  - [UAFDefaultAlexandraPersephoneChangeMindAgain](UAFDefaultAlexandraPersephoneChangeMindAgain.md) · `DialogOptionSelected` — "Alexandra gives a deep sigh. "That will not be necessary. I shall tell the Vice Admiral to…"
  - [UAFDefaultAlexandraPersephoneChangeMindAgainEND](UAFDefaultAlexandraPersephoneChangeMindAgainEND.md) · `DialogOptionSelected`
- _END Persephone Event_

### Commented-out rules (disabled, not in the game)

- `#UAFAlexandraClaimRepNeoyselif` · trigger `UAF_VNSectorDiscussionOptions`
- `#UAFDefaultAlexandraPersephoneContent` · trigger `PopulateOptions`

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$global.AlexandraPersephoneRecruit` | – | [UAFDefaultAlexandraPersephoneStartIntro](UAFDefaultAlexandraPersephoneStartIntro.md) |
| `$global.AlexandraPersephoneRecruitFirstTime` | [UAFDefaultAlexandraPersephoneRecruitCont](UAFDefaultAlexandraPersephoneRecruitCont.md) | [UAFDefaultAlexandraPersephoneContentAgain](UAFDefaultAlexandraPersephoneContentAgain.md) |
| `$global.AlexandraPersephoneRecruitIntro` | [UAFDefaultAlexandraPersephoneStartDrinkChoicesAfter](UAFDefaultAlexandraPersephoneStartDrinkChoicesAfter.md) | [UAFDefaultAlexandraPersephoneContentAgain](UAFDefaultAlexandraPersephoneContentAgain.md), [UAFDefaultAlexandraPersephoneContentInd2](UAFDefaultAlexandraPersephoneContentInd2.md) |
| `$global.AlexandraPersephoneRecruitSecondTime` | [UAFDefaultAlexandraPersephoneChangeMindAgain](UAFDefaultAlexandraPersephoneChangeMindAgain.md), [UAFDefaultAlexandraPersephoneRecruitContAgain](UAFDefaultAlexandraPersephoneRecruitContAgain.md) | [UAFDefaultAlexandraPersephoneContentAgain](UAFDefaultAlexandraPersephoneContentAgain.md), [UAFDefaultAlexandraPersephoneStartIntroAgain](UAFDefaultAlexandraPersephoneStartIntroAgain.md) |
| `$global.UAFAlexandraClaimMaxRep2` | [UAFAlexandraClaimMaxRepRespBuy2](UAFAlexandraClaimMaxRepRespBuy2.md) | [UAFAlexandraClaimMaxRepInd2](UAFAlexandraClaimMaxRepInd2.md), [UAFDefaultAlexandraPersephoneContentAgain](UAFDefaultAlexandraPersephoneContentAgain.md), [UAFDefaultAlexandraPersephoneContentInd2](UAFDefaultAlexandraPersephoneContentInd2.md) |
| `$global.UAFAlexandraClaimNeoyselif` | [UAFAlexandraClaimRepNeoyselifRespBuy](UAFAlexandraClaimRepNeoyselifRespBuy.md) | [UAFAlexandraClaimRepNeoyselifInd](UAFAlexandraClaimRepNeoyselifInd.md) |
| `$global.uafg_price` | – | [UAFAlexandraClaimMaxRepDisableifNeeded2](UAFAlexandraClaimMaxRepDisableifNeeded2.md), [UAFAlexandraClaimRepNeoyselifDisableifNeeded](UAFAlexandraClaimRepNeoyselifDisableifNeeded.md) |
| `$player.UAFAlexandraClaimMaxRep2` | – | [UAFAlexandraClaimMaxRepResp2](UAFAlexandraClaimMaxRepResp2.md) |
| `$player.UAFAlexandraClaimNeoyselif` | – | [UAFAlexandraClaimRepNeoyselif2](UAFAlexandraClaimRepNeoyselif2.md) |
| `$player.UAFNiaRecommendation` | – | [UAFAlexandraClaimMaxRepInd2](UAFAlexandraClaimMaxRepInd2.md), [UAFAlexandraClaimRepNeoyselifInd](UAFAlexandraClaimRepNeoyselifInd.md), [UAFDefaultAlexandraPersephoneContentAgain](UAFDefaultAlexandraPersephoneContentAgain.md), [UAFDefaultAlexandraPersephoneContentInd2](UAFDefaultAlexandraPersephoneContentInd2.md) |
| `$player.credits` | – | [UAFAlexandraClaimMaxRepDisableifNeeded2](UAFAlexandraClaimMaxRepDisableifNeeded2.md), [UAFAlexandraClaimRepNeoyselifDisableifNeeded](UAFAlexandraClaimRepNeoyselifDisableifNeeded.md), [UAFDefaultAlexandraPersephoneDisableifNeeded2](UAFDefaultAlexandraPersephoneDisableifNeeded2.md), [UAFDefaultAlexandraPersephoneDisableifNeeded2Again](UAFDefaultAlexandraPersephoneDisableifNeeded2Again.md) |
| `$player.insistedFamily` | [UAFDefaultAlexandraPersephoneQuestionAnswer3c](UAFDefaultAlexandraPersephoneQuestionAnswer3c.md) | [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedFamily](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedFamily.md), [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedTwice](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedTwice.md), [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedFamily](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedFamily.md), [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedTwice](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedTwice.md) |
| `$player.insistedLovedOnes` | [UAFDefaultAlexandraPersephoneQuestionAnswer4c](UAFDefaultAlexandraPersephoneQuestionAnswer4c.md) | [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedLoved](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedLoved.md), [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedTwice](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt0InsistedTwice.md), [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedLoved](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedLoved.md), [UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedTwice](UAFDefaultAlexandraPersephoneAlexBackChoicesOpt1InsistedTwice.md) |
| `$player.metAskedChoice0` | [UAFDefaultAlexandraPersephoneQuestionAnswer0](UAFDefaultAlexandraPersephoneQuestionAnswer0.md) | [UAFDefaultAlexandraPersephoneQuestionAnswerChoice0Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice0Disable.md) |
| `$player.metAskedChoice1` | [UAFDefaultAlexandraPersephoneQuestionAnswer1](UAFDefaultAlexandraPersephoneQuestionAnswer1.md) | [UAFDefaultAlexandraPersephoneQuestionAnswerChoice1Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice1Disable.md) |
| `$player.metAskedChoice2` | [UAFDefaultAlexandraPersephoneQuestionAnswer2](UAFDefaultAlexandraPersephoneQuestionAnswer2.md) | [UAFDefaultAlexandraPersephoneQuestionAnswerChoice2Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice2Disable.md) |
| `$player.metAskedChoice3` | [UAFDefaultAlexandraPersephoneQuestionAnswer3](UAFDefaultAlexandraPersephoneQuestionAnswer3.md) | [UAFDefaultAlexandraPersephoneQuestionAnswerChoice3Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice3Disable.md) |
| `$player.metAskedChoice4` | [UAFDefaultAlexandraPersephoneQuestionAnswer4](UAFDefaultAlexandraPersephoneQuestionAnswer4.md) | [UAFDefaultAlexandraPersephoneQuestionAnswerChoice4Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice4Disable.md) |
| `$player.metAskedChoice5` | [UAFDefaultAlexandraPersephoneQuestionAnswer5](UAFDefaultAlexandraPersephoneQuestionAnswer5.md) | [UAFDefaultAlexandraPersephoneQuestionAnswerChoice5Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice5Disable.md) |
| `$player.metAskedChoice6` | [UAFDefaultAlexandraPersephoneQuestionAnswer6](UAFDefaultAlexandraPersephoneQuestionAnswer6.md) | [UAFDefaultAlexandraPersephoneQuestionAnswerChoice6Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice6Disable.md) |
| `$player.metAskedChoice7` | [UAFDefaultAlexandraPersephoneQuestionAnswer7](UAFDefaultAlexandraPersephoneQuestionAnswer7.md) | [UAFDefaultAlexandraPersephoneQuestionAnswerChoice7Disable](UAFDefaultAlexandraPersephoneQuestionAnswerChoice7Disable.md) |
