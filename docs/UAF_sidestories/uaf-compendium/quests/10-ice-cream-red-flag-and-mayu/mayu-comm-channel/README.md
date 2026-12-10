# Ice Cream Red Flag event and Mayu: Mayu comm channel and Orbital Works services

_[Ice Cream Red Flag event and Mayu](../README.md) · [All quest lines](../../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

### Chart 1: (no section header) … Confirm KC

```mermaid
flowchart TD
  n0["UAFdefaultMayuGreeting"]
  n1["UAFdefaultMayuGreetingHiredAlt"]
  n2["UAFdefaultMayuLeaveAlt"]
  n3["UAFdefaultMayuLeave"]
  n4["UAFMayuChatterIdleDefault"]
  n5["UAFMayuChatterIdleSelectedDefault"]
  n6["UAFMayuVNSectorChatReplyDefault"]
  n7["UAFMayuHire"]
  n8["UAFMayuHireIntro"]
  n9["UAFMayuHireIntroCont"]
  n10["UAFMayuHireIntroCont1"]
  n11["UAFMayuHireIntroCont2"]
  n12["UAFMayuHireIntroCont3"]
  n13["UAFMayuHireDisableifNeeded2SP"]
  n14["UAFMayuHired"]
  n15["UAFMayuHireCont"]
  n16["UAFMayuHireCont1"]
  n17["UAFMayuHireContEND"]
  n18["UAFMayuHireSecondTime"]
  n19["UAFMayuHireChangeMind"]
  n20["UAFMayuHireConvEnd"]
  n21["mayuUAFServiceBay"]
  n22["mayuUAFServiceBayOptions"]
  n23["mayuUAFServiceBayOptionsNevermind"]
  n24["mayuUAFServiceBayOptionsInformation"]
  n25["mayuUAFServiceBayOptionsInformationBack"]
  n26["mayuSmodService_disableOptionNoSmod"]
  n27["mayuSmodService_disableOptionNoGreenKeycard"]
  n28["mayuUAFServiceBaySmodOptionSelector"]
  n29["mayuUAFServiceBaySmodOptionSelectKC"]
  n30["mayuUAFServiceBaySmodOptionSelectCC"]
  n31["mayuUAFServiceBaySmodOptionKCSelectProceed"]
  n32["mayuUAFServiceBaySmodOptionCCSelectProceed"]
  n33["mayuUAFServiceBaySmodOptionCCSelectRemover"]
  n34["mayuUAFServiceBaySmodOptionKCSelectRemover"]
  s0(["▶ Trigger: PickGreeting"])
  s0 --> n0
  s0 --> n1
  s1(["▶ Option added by Java code: cutCommLink"])
  s1 --> n2
  s2(["▶ Option added by Java code: MayuCutCommLink"])
  s2 --> n3
  s3(["▶ Trigger: PopulateOptions"])
  s3 --> n4
  x0>"↗ VNSectorChatInd<br/>(Nia Auroria: chat hub, gifts, access levels, comm…)"]
  x0 -->|"‹Chat›"| n6
  s3 --> n7
  s3 --> n18
  s3 --> n21
  n4 -->|"‹Chat›"| n5
  n7 -->|"Ask her how she knows your comms ID"| n8
  n8 -->|"#quot;...What is it this time?#quot;"| n9
  n9 -->|"#quot;Aren't you a researcher?#quot; (discourage her)"| n10
  n10 -->|"#quot;But the Federation wouldn't endanger such a talent.#quot; (keep discouraging her)"| n11
  n11 -->|"Open the file"| n12
  n12 -->|"#quot;Sure... you can join my fleet.#quot; (Recruit her for 2 story points)"| n14
  n12 -->|"#quot;Not now, I need time to think.#quot;"| n19
  f0{{"⚙ UAFDefaultMayuRecruitDisable2"}}
  f0 -.-> n13
  n12 -.-> f0
  n14 -->|"#quot;...#quot;"| n15
  n15 -->|"#quot;Looking forward to having you aboard. Welcome to the crew...#quot;"| n16
  n16 -->|"Leave"| n17
  n18 -->|"Ask her skill set again"| n12
  n19 -->|"Cut the comm link"| n20
  n21 -->|"Gain access to Nova Drive Yards Service Bay"| n22
  n22 -->|"Select a ship for S-mod removal"| n28
  x1>"↗ mayuUAFServiceBayDmodOptionSelector<br/>(chart 2)"]
  n22 -->|"Select a ship for D-mod removal"| x1
  n22 -->|"#quot;I want to know how it works.#quot;"| n24
  n22 -->|"#quot;Nothing. I changed my mind.#quot;"| n23
  f1{{"⚙ UAFDisableIfPlayerHasNoValidSmodShips"}}
  f1 -.-> n26
  n22 -.-> f1
  x2>"↗ mayuDmodService_disableOptionNoDmod<br/>(chart 2)"]
  f2{{"⚙ UAFDisableIfPlayerHasNoValidDmodShips"}}
  f2 -.-> x2
  n22 -.-> f2
  n24 -->|"Close the manual"| n25
  n28 -->|"Spend Keycard to remove S-mod"| n29
  n28 -->|"Spend Confectionary Coins to remove S-mod"| n30
  n28 -->|"Return"| n23
  f3{{"⚙ UAFDisableIfPlayerHasNoGreenKeycardSMOD"}}
  f3 -.-> n27
  n28 -.-> f3
  n29 -->|"Proceed"| n31
  n29 -->|"Select another ship"| n28
  n29 -->|"#quot;Sorry, I changed my mind.#quot;"| n23
  n30 -->|"Proceed"| n32
  n30 -->|"Select another ship"| n28
  n30 -->|"#quot;Sorry, I changed my mind.#quot;"| n23
  n31 -->|"Confirm"| n34
  n31 -->|"Select another ship"| n28
  n31 -->|"#quot;Sorry, I changed my mind.#quot;"| n23
  n32 -->|"Confirm"| n33
  n32 -->|"Select another ship"| n28
  n32 -->|"#quot;Sorry, I changed my mind.#quot;"| n23
  h0{{"↺ FireAll PopulateOptions"}}
  n0 -.-> h0
  n1 -.-> h0
  n23 -.-> h0
  n25 -.-> h0
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class n2,n3,n17,n20 endNode
  class s0,s1,s2,s3 startNode
```

### Chart 2: Continue … Human Crewed Conversion

```mermaid
flowchart TD
  n0["mayuUAFServiceBaySmodOptionSelectRemoverContinue"]
  n1["mayuUAFServiceBaySmodOptionSelectProceedCancelShipSelection"]
  n2["mayuUAFServiceBaySmodOptionSelectRemoverNotEnoughContinue"]
  n3["mayuUAFServiceBaySmodOptionNevermind"]
  n4["mayuDmodService_disableOptionNoDmod"]
  n5["mayuDmodService_disableOptionNoOrangeKeycard"]
  n6["mayuUAFServiceBayDmodOptionSelector"]
  n7["mayuUAFServiceBayDmodOptionSelectKC"]
  n8["mayuUAFServiceBayDmodOptionSelectCC"]
  n9["mayuUAFServiceBayDmodOptionKCSelectProceed"]
  n10["mayuUAFServiceBayDmodOptionCCSelectProceed"]
  n11["mayuUAFServiceBayDmodOptionCCSelectRemover"]
  n12["mayuUAFServiceBayDmodOptionKCSelectRemover"]
  n13["mayuUAFServiceBayDmodOptionSelectRemoverContinue"]
  n14["mayuUAFServiceBayDmodOptionSelectProceedCancelShipSelection"]
  n15["mayuUAFServiceBayDmodOptionSelectRemoverNotEnoughContinue"]
  n16["mayuUAFServiceBayDmodOptionNevermind"]
  n17["mayuUAFADCS"]
  n18["mayuUAFADCSOptions"]
  n19["mayuUAFADCSOptionsNevermind"]
  n20["mayuUAFADCSOptionsInformation"]
  n21["mayuUAFADCSOptionsInformationBack"]
  n22["mayuUAFADCSHumanCrewConversion_disableOptionNoAutomatedShips"]
  n23["mayuUAFADCSHumanCrewConversionOptionSelect"]
  n24["mayuUAFADCSHumanCrewConversionOptionSelectProceed"]
  n25["mayuUAFADCSHumanCrewConversionOptionSelectProceedCancelShipSelection"]
  n26["mayuUAFADCSHumanCrewConversionOptionSelectRemover"]
  n27["mayuUAFADCSHumanCrewConversionOptionSelectRemoverContinue"]
  n28["mayuUAFADCSHumanCrewConversionOptionSelectRemoverNotEnoughContinue"]
  n29["mayuUAFADCSHumanCrewConversionOptionNevermind"]
  s0(["▶ Trigger: UAFPostSmodRemoval"])
  s0 --> n0
  s1(["▶ Trigger: UAFCancelledFleetMemberPickingSmod"])
  s1 --> n1
  s2(["▶ Trigger: UAFNotEnoughRequirementsSmodRemoval"])
  s2 --> n2
  s3(["▶ Option added by Java code: uaf_OWSescapeSmod"])
  s3 --> n3
  x0>"↗ mayuUAFServiceBayOptions<br/>(chart 1)"]
  x0 -.->|"FireBest UAFDisableIfPlayerHasNoValidDmodShips"| n4
  s4(["▶ Trigger: UAFPostDmodRemoval"])
  s4 --> n13
  s5(["▶ Trigger: UAFCancelledFleetMemberPickingDmod"])
  s5 --> n14
  s6(["▶ Trigger: UAFNotEnoughRequirementsDmodRemoval"])
  s6 --> n15
  s7(["▶ Option added by Java code: uaf_OWSescapeDmod"])
  s7 --> n16
  s8(["▶ Trigger: PopulateOptions"])
  s8 --> n17
  s9(["▶ Trigger: UAFCancelledFleetMemberPickingHumanConversion"])
  s9 --> n25
  s10(["▶ Trigger: UAFADCSPostAutomatedRemoval"])
  s10 --> n27
  s11(["▶ Trigger: UAFNotEnoughRequirementHumanConversion"])
  s11 --> n28
  s12(["▶ Option added by Java code: uaf_ADCSescapeHumanConversion"])
  s12 --> n29
  n0 -->|"#quot;That's great!#quot;"| x0
  x1>"↗ mayuUAFServiceBaySmodOptionSelector<br/>(chart 1)"]
  n1 -->|"Select another ship"| x1
  x2>"↗ mayuUAFServiceBayOptionsNevermind<br/>(chart 1)"]
  n1 -->|"#quot;I changed my mind.#quot;"| x2
  n2 -->|"Continue"| x0
  n6 -->|"Spend Keycard to remove D-mod"| n7
  n6 -->|"Spend Confectionary Coins to remove D-mod"| n8
  n6 -->|"Return"| x2
  f0{{"⚙ UAFDisableIfPlayerHasNoOrangeKeycardDMOD"}}
  f0 -.-> n5
  n6 -.-> f0
  n7 -->|"Proceed"| n9
  n7 -->|"Select another ship"| n6
  n7 -->|"#quot;Sorry, I changed my mind.#quot;"| x2
  n8 -->|"Proceed"| n10
  n8 -->|"Select another ship"| n6
  n8 -->|"#quot;Sorry, I changed my mind.#quot;"| x2
  n9 -->|"Confirm"| n12
  n9 -->|"Select another ship"| n6
  n9 -->|"#quot;Sorry, I changed my mind.#quot;"| x2
  n10 -->|"Confirm"| n11
  n10 -->|"Select another ship"| n6
  n10 -->|"#quot;Sorry, I changed my mind.#quot;"| x2
  n13 -->|"#quot;That's great, thanks!#quot;"| x0
  n14 -->|"Select another ship"| n6
  n14 -->|"#quot;I changed my mind.#quot;"| x2
  n15 -->|"Continue"| x0
  n17 -->|"Automata Directive Conversion Service"| n18
  n18 -->|"Select an Automata ship for crew conversion"| n23
  x3>"↗ mayuUAFADCSAutomatedConversionOptionSelect<br/>(chart 3)"]
  n18 -->|"Select an Automata ship for automation"| x3
  n18 -->|"#quot;I want to know how the conversion works.#quot;"| n20
  n18 -->|"Cancel"| n19
  f1{{"⚙ UAFDisableIfPlayerHasNoValidAutomatedAutomata"}}
  f1 -.-> n22
  n18 -.-> f1
  x4>"↗ mayuUAFADCSAutomatedConversion_disableOptionNoAutomated<br/>(chart 3)"]
  f2{{"⚙ UAFDisableIfPlayerHasNoValidNonAutomatedAutomata"}}
  f2 -.-> x4
  n18 -.-> f2
  n20 -->|"Close the manual"| n21
  n23 -->|"Review your choice then proceed"| n24
  n24 -->|"Convert the ship"| n26
  n24 -->|"Select another ship"| n23
  n24 -->|"#quot;Sorry, I changed my mind.#quot;"| n19
  n25 -->|"Select another ship"| n23
  n25 -->|"#quot;I changed my mind.#quot;"| x2
  n27 -->|"Continue"| n18
  n28 -->|"Return"| n18
  h0{{"↺ FireAll PopulateOptions"}}
  n3 -.-> h0
  n16 -.-> h0
  n19 -.-> h0
  n21 -.-> h0
  n29 -.-> h0
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class s0,s1,s2,s3,s4,s5,s6,s7,s8,s9,s10,s11,s12 startNode
```

### Chart 3: Revert to being Automated

_Node names drop the shared prefix `mayuUAFADCSAutomatedConversion` (so `mayuUAFADCSAutomatedConversionXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["_disableOptionNoAutomated"]
  n1["OptionSelect"]
  n2["OptionSelectProceed"]
  n3["OptionSelectProceedCancelShipSelection"]
  n4["OptionSelectRemover"]
  n5["OptionSelectRemoverContinue"]
  n6["OptionSelectRemoverNotEnoughContinue"]
  n7["OptionNevermind"]
  x0>"↗ mayuUAFADCSOptions<br/>(chart 2)"]
  x0 -.->|"FireBest UAFDisableIfPlayerHasNoValidNonAutomatedAutomata"| n0
  s0(["▶ Trigger: UAFCancelledFleetMemberPickingAutomatedReverter"])
  s0 --> n3
  s1(["▶ Trigger: UAFADCSPostAutomatedReverter"])
  s1 --> n5
  s2(["▶ Trigger: UAFNotEnoughRequirementAutomatedReverter"])
  s2 --> n6
  s3(["▶ Option added by Java code: uaf_ADCSescapeAutomatedReverter"])
  s3 --> n7
  n1 -->|"Review your choice then proceed"| n2
  n2 -->|"Automate the ship"| n4
  n2 -->|"Select another ship"| n1
  x1>"↗ mayuUAFServiceBayOptionsNevermind<br/>(chart 1)"]
  n2 -->|"#quot;Sorry, I changed my mind.#quot;"| x1
  n3 -->|"Select another ship"| n1
  n3 -->|"#quot;I changed my mind.#quot;"| x1
  n5 -->|"Continue"| x0
  n6 -->|"Continue"| x0
  h0{{"↺ FireAll PopulateOptions"}}
  n7 -.-> h0
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class s0,s1,s2,s3 startNode
```


## Events

- **(no section header)**
  - [UAFdefaultMayuGreeting](UAFdefaultMayuGreeting.md) · `PickGreeting` — ""Hello, captain $playerName. I've been expecting you." OR "Oh, it's nice to see you again,…"
  - [UAFdefaultMayuGreetingHiredAlt](UAFdefaultMayuGreetingHiredAlt.md) · `PickGreeting` — ""Hello, captain $playerName. How may I help you?" OR "Captain $playerName, welcome to Nova…"
  - [UAFdefaultMayuLeaveAlt](UAFdefaultMayuLeaveAlt.md) · `DialogOptionSelected`
  - [UAFdefaultMayuLeave](UAFdefaultMayuLeave.md) · `DialogOptionSelected`
  - [UAFMayuChatterIdleDefault](UAFMayuChatterIdleDefault.md) · `PopulateOptions`
  - [UAFMayuChatterIdleSelectedDefault](UAFMayuChatterIdleSelectedDefault.md) · `DialogOptionSelected` — ""Why am I staring at you? Could it be that you're shy?" She gives a half-suppressed laugh.…"
  - [UAFMayuVNSectorChatReplyDefault](UAFMayuVNSectorChatReplyDefault.md) · `DialogOptionSelected` — ""Why am I staring at you? Could it be that you're shy?" She gives a half-suppressed laugh.…"
  - [UAFMayuHire](UAFMayuHire.md) · `PopulateOptions`
  - [UAFMayuHireIntro](UAFMayuHireIntro.md) · `DialogOptionSelected` — ""Why? Is it really that strange? You're so... well known." She softly giggles before dismi…"
  - [UAFMayuHireIntroCont](UAFMayuHireIntroCont.md) · `DialogOptionSelected` — ""I told you before, no? Researcher from UAF's Research and Development department? I recei…"
  - [UAFMayuHireIntroCont1](UAFMayuHireIntroCont1.md) · `DialogOptionSelected` — ""True, but danger is part of the deal, is it not?" Her smile remains, but her eyes are sha…"
  - [UAFMayuHireIntroCont2](UAFMayuHireIntroCont2.md) · `DialogOptionSelected` — "She blinks, looking surprised by your concern. Yet, before you can press further, she cont…"
  - [UAFMayuHireIntroCont3](UAFMayuHireIntroCont3.md) · `DialogOptionSelected` — "You study the file. Her skills are certainly undeniable. She meets your probing gaze with …"
  - [UAFMayuHireDisableifNeeded2SP](UAFMayuHireDisableifNeeded2SP.md) · `UAFDefaultMayuRecruitDisable2`
  - [UAFMayuHired](UAFMayuHired.md) · `DialogOptionSelected` — ""Excellent! I'll be ready momentarily." The connection cuts off before you can object. Sud…"
  - [UAFMayuHireCont](UAFMayuHireCont.md) · `DialogOptionSelected` — "Moments later, word arrives: Mei Yu is on her way to the bridge. You clear her with guards…"
  - [UAFMayuHireCont1](UAFMayuHireCont1.md) · `DialogOptionSelected` — "Despite her bright smile and breezy attitude, you catch a strange look in her eyes – focus…"
  - [UAFMayuHireContEND](UAFMayuHireContEND.md) · `DialogOptionSelected`
  - [UAFMayuHireSecondTime](UAFMayuHireSecondTime.md) · `PopulateOptions`
  - [UAFMayuHireChangeMind](UAFMayuHireChangeMind.md) · `DialogOptionSelected`
  - [UAFMayuHireConvEnd](UAFMayuHireConvEnd.md) · `DialogOptionSelected`
- **Mayu Service Bay**
  - [mayuUAFServiceBay](mayuUAFServiceBay.md) · `PopulateOptions`
  - [mayuUAFServiceBayOptions](mayuUAFServiceBayOptions.md) · `DialogOptionSelected` — ""Okay then. So, what can I do for your starships?" OR "Alright, what do you want me to do?…"
  - [mayuUAFServiceBayOptionsNevermind](mayuUAFServiceBayOptionsNevermind.md) · `DialogOptionSelected`
  - [mayuUAFServiceBayOptionsInformation](mayuUAFServiceBayOptionsInformation.md) · `DialogOptionSelected`
  - [mayuUAFServiceBayOptionsInformationBack](mayuUAFServiceBayOptionsInformationBack.md) · `DialogOptionSelected`
- **S-mod**
  - [mayuSmodService_disableOptionNoSmod](mayuSmodService_disableOptionNoSmod.md) · `UAFDisableIfPlayerHasNoValidSmodShips`
  - [mayuSmodService_disableOptionNoGreenKeycard](mayuSmodService_disableOptionNoGreenKeycard.md) · `UAFDisableIfPlayerHasNoGreenKeycardSMOD`
  - [mayuUAFServiceBaySmodOptionSelector](mayuUAFServiceBaySmodOptionSelector.md) · `DialogOptionSelected` — "Select your preferred payment method for this service.…"
  - [mayuUAFServiceBaySmodOptionSelectKC](mayuUAFServiceBaySmodOptionSelectKC.md) · `DialogOptionSelected`
  - [mayuUAFServiceBaySmodOptionSelectCC](mayuUAFServiceBaySmodOptionSelectCC.md) · `DialogOptionSelected`
- **Keycard Option**
  - [mayuUAFServiceBaySmodOptionKCSelectProceed](mayuUAFServiceBaySmodOptionKCSelectProceed.md) · `DialogOptionSelected` — ""Please make sure you picked the right ship. Once you confirmed everything, you cannot und…"
- **Confectionary Coins**
  - [mayuUAFServiceBaySmodOptionCCSelectProceed](mayuUAFServiceBaySmodOptionCCSelectProceed.md) · `DialogOptionSelected` — ""Please make sure you picked the right ship. Once you confirmed everything, you cannot und…"
- **Confirm CC**
  - [mayuUAFServiceBaySmodOptionCCSelectRemover](mayuUAFServiceBaySmodOptionCCSelectRemover.md) · `DialogOptionSelected`
- **Confirm KC**
  - [mayuUAFServiceBaySmodOptionKCSelectRemover](mayuUAFServiceBaySmodOptionKCSelectRemover.md) · `DialogOptionSelected`
- **Continue**
  - [mayuUAFServiceBaySmodOptionSelectRemoverContinue](mayuUAFServiceBaySmodOptionSelectRemoverContinue.md) · `UAFPostSmodRemoval` — ""S-mod removal operation is complete! Your ship will be returned to your fleet shortly."…"
  - [mayuUAFServiceBaySmodOptionSelectProceedCancelShipSelection](mayuUAFServiceBaySmodOptionSelectProceedCancelShipSelection.md) · `UAFCancelledFleetMemberPickingSmod` — ""Oh my, picked the wrong ship?" She gives you a vacant smile. "Don't worry, you are allowe…"
  - [mayuUAFServiceBaySmodOptionSelectRemoverNotEnoughContinue](mayuUAFServiceBaySmodOptionSelectRemoverNotEnoughContinue.md) · `UAFNotEnoughRequirementsSmodRemoval` — "Mei Yu gave you a blank stare. "I'd be right happy to do it for you, but there's still a f…"
  - [mayuUAFServiceBaySmodOptionNevermind](mayuUAFServiceBaySmodOptionNevermind.md) · `DialogOptionSelected`
- **D-mod**
  - [mayuDmodService_disableOptionNoDmod](mayuDmodService_disableOptionNoDmod.md) · `UAFDisableIfPlayerHasNoValidDmodShips`
  - [mayuDmodService_disableOptionNoOrangeKeycard](mayuDmodService_disableOptionNoOrangeKeycard.md) · `UAFDisableIfPlayerHasNoOrangeKeycardDMOD`
  - [mayuUAFServiceBayDmodOptionSelector](mayuUAFServiceBayDmodOptionSelector.md) · `DialogOptionSelected` — "Select your preferred payment method for this service.…"
  - [mayuUAFServiceBayDmodOptionSelectKC](mayuUAFServiceBayDmodOptionSelectKC.md) · `DialogOptionSelected`
  - [mayuUAFServiceBayDmodOptionSelectCC](mayuUAFServiceBayDmodOptionSelectCC.md) · `DialogOptionSelected`
- **Keycard Option**
  - [mayuUAFServiceBayDmodOptionKCSelectProceed](mayuUAFServiceBayDmodOptionKCSelectProceed.md) · `DialogOptionSelected` — ""Please make sure you picked the right ship. Once you confirmed everything, you cannot und…"
- **Confectionary Coins**
  - [mayuUAFServiceBayDmodOptionCCSelectProceed](mayuUAFServiceBayDmodOptionCCSelectProceed.md) · `DialogOptionSelected` — ""Please make sure you picked the right ship. Once you confirmed everything, you cannot und…"
- **Confirm CC**
  - [mayuUAFServiceBayDmodOptionCCSelectRemover](mayuUAFServiceBayDmodOptionCCSelectRemover.md) · `DialogOptionSelected`
- **Confirm KC**
  - [mayuUAFServiceBayDmodOptionKCSelectRemover](mayuUAFServiceBayDmodOptionKCSelectRemover.md) · `DialogOptionSelected`
- **Continue**
  - [mayuUAFServiceBayDmodOptionSelectRemoverContinue](mayuUAFServiceBayDmodOptionSelectRemoverContinue.md) · `UAFPostDmodRemoval` — ""D-mod removal successful! Your ship will be returned to your fleet after a short while. L…"
  - [mayuUAFServiceBayDmodOptionSelectProceedCancelShipSelection](mayuUAFServiceBayDmodOptionSelectProceedCancelShipSelection.md) · `UAFCancelledFleetMemberPickingDmod` — ""Oh my, picked the wrong ship?" She gives you a vacant smile. "Don't worry, you are allowe…"
  - [mayuUAFServiceBayDmodOptionSelectRemoverNotEnoughContinue](mayuUAFServiceBayDmodOptionSelectRemoverNotEnoughContinue.md) · `UAFNotEnoughRequirementsDmodRemoval` — "Mei Yu gave you a blank stare. "I'd be right happy to do it for you, but there's still a f…"
  - [mayuUAFServiceBayDmodOptionNevermind](mayuUAFServiceBayDmodOptionNevermind.md) · `DialogOptionSelected`
- **Automata Directive Conversion Service**
  - [mayuUAFADCS](mayuUAFADCS.md) · `PopulateOptions`
  - [mayuUAFADCSOptions](mayuUAFADCSOptions.md) · `DialogOptionSelected` — ""You have been authorized to avail this service for Auroran Automata ships." OR "What can …"
  - [mayuUAFADCSOptionsNevermind](mayuUAFADCSOptionsNevermind.md) · `DialogOptionSelected`
  - [mayuUAFADCSOptionsInformation](mayuUAFADCSOptionsInformation.md) · `DialogOptionSelected`
  - [mayuUAFADCSOptionsInformationBack](mayuUAFADCSOptionsInformationBack.md) · `DialogOptionSelected`
- **Human Crewed Conversion**
  - [mayuUAFADCSHumanCrewConversion_disableOptionNoAutomatedShips](mayuUAFADCSHumanCrewConversion_disableOptionNoAutomatedShips.md) · `UAFDisableIfPlayerHasNoValidAutomatedAutomata`
  - [mayuUAFADCSHumanCrewConversionOptionSelect](mayuUAFADCSHumanCrewConversionOptionSelect.md) · `DialogOptionSelected`
  - [mayuUAFADCSHumanCrewConversionOptionSelectProceed](mayuUAFADCSHumanCrewConversionOptionSelectProceed.md) · `DialogOptionSelected` — ""Please make sure you picked the right ship. Once you confirmed everything, you can not un…"
  - [mayuUAFADCSHumanCrewConversionOptionSelectProceedCancelShipSelection](mayuUAFADCSHumanCrewConversionOptionSelectProceedCancelShipSelection.md) · `UAFCancelledFleetMemberPickingHumanConversion` — ""Oh my, picked the wrong ship?" She gives you a vacant smile. "Don't worry, you are allowe…"
  - [mayuUAFADCSHumanCrewConversionOptionSelectRemover](mayuUAFADCSHumanCrewConversionOptionSelectRemover.md) · `DialogOptionSelected`
  - [mayuUAFADCSHumanCrewConversionOptionSelectRemoverContinue](mayuUAFADCSHumanCrewConversionOptionSelectRemoverContinue.md) · `UAFADCSPostAutomatedRemoval` — "Mei Yu gleefully reported the result. "Crew conversion is now complete. Your ship will be …"
  - [mayuUAFADCSHumanCrewConversionOptionSelectRemoverNotEnoughContinue](mayuUAFADCSHumanCrewConversionOptionSelectRemoverNotEnoughContinue.md) · `UAFNotEnoughRequirementHumanConversion` — "Mei Yu gave you a blank stare. "I'd be right happy to do it but... there's still a fee, ev…"
  - [mayuUAFADCSHumanCrewConversionOptionNevermind](mayuUAFADCSHumanCrewConversionOptionNevermind.md) · `DialogOptionSelected`
- **Revert to being Automated**
  - [mayuUAFADCSAutomatedConversion_disableOptionNoAutomated](mayuUAFADCSAutomatedConversion_disableOptionNoAutomated.md) · `UAFDisableIfPlayerHasNoValidNonAutomatedAutomata`
  - [mayuUAFADCSAutomatedConversionOptionSelect](mayuUAFADCSAutomatedConversionOptionSelect.md) · `DialogOptionSelected`
  - [mayuUAFADCSAutomatedConversionOptionSelectProceed](mayuUAFADCSAutomatedConversionOptionSelectProceed.md) · `DialogOptionSelected` — ""Please make sure you picked the right ship. Once you confirmed everything, you can not un…"
  - [mayuUAFADCSAutomatedConversionOptionSelectProceedCancelShipSelection](mayuUAFADCSAutomatedConversionOptionSelectProceedCancelShipSelection.md) · `UAFCancelledFleetMemberPickingAutomatedReverter` — ""Oh my, picked the wrong ship?" She gives you a vacant smile. "Don't worry, you are allowe…"
  - [mayuUAFADCSAutomatedConversionOptionSelectRemover](mayuUAFADCSAutomatedConversionOptionSelectRemover.md) · `DialogOptionSelected`
  - [mayuUAFADCSAutomatedConversionOptionSelectRemoverContinue](mayuUAFADCSAutomatedConversionOptionSelectRemoverContinue.md) · `UAFADCSPostAutomatedReverter` — "Mei Yu gleefully reported the result. "Ship automation is now complete. Your ship will be …"
  - [mayuUAFADCSAutomatedConversionOptionSelectRemoverNotEnoughContinue](mayuUAFADCSAutomatedConversionOptionSelectRemoverNotEnoughContinue.md) · `UAFNotEnoughRequirementAutomatedReverter` — "Mei Yu gave you a blank stare. "I'd be right happy to do it for you, but there's still a f…"
  - [mayuUAFADCSAutomatedConversionOptionNevermind](mayuUAFADCSAutomatedConversionOptionNevermind.md) · `DialogOptionSelected`
- _Mei Yu hidden rewards_

### Commented-out rules (disabled, not in the game)

- `#Mayu Comm Channel - Post Red Flag event` · trigger `"Oh, leaving so soon? I see."
OR
"Till we meet again, captain."
OR
"I'll be right here if you ever need me."`
- `#UAFMayuHireChangeMind` · trigger `DialogOptionSelected`
- `#mayuUAFADCSHumanCrewConversion_disableOptionNoConfectionaryCoins` · trigger `UAFDisableIfPlayerHasNoValidAutomatedAutomata`

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$GreenKeyCardReqSMODRemoval` | [mayuUAFServiceBaySmodOptionKCSelectProceed](mayuUAFServiceBaySmodOptionKCSelectProceed.md) | – |
| `$OrangeKeyCardReqDMODRemoval` | [mayuUAFServiceBayDmodOptionKCSelectProceed](mayuUAFServiceBayDmodOptionKCSelectProceed.md) | – |
| `$global.MayuHired` | [UAFMayuHireCont](UAFMayuHireCont.md) | [UAFMayuHire](UAFMayuHire.md), [UAFMayuHireSecondTime](UAFMayuHireSecondTime.md), [UAFdefaultMayuGreeting](UAFdefaultMayuGreeting.md), [UAFdefaultMayuGreetingHiredAlt](UAFdefaultMayuGreetingHiredAlt.md) |
| `$global.MayuHiredIntro` | [UAFMayuHireIntroCont2](UAFMayuHireIntroCont2.md) | [UAFMayuHire](UAFMayuHire.md), [UAFMayuHireIntro](UAFMayuHireIntro.md), [UAFMayuHireIntroCont](UAFMayuHireIntroCont.md), [UAFMayuHireIntroCont1](UAFMayuHireIntroCont1.md), [UAFMayuHireIntroCont2](UAFMayuHireIntroCont2.md), [UAFMayuHireSecondTime](UAFMayuHireSecondTime.md) |
| `$global.UAFRedFlagEventMet` | – | [UAFMayuHire](UAFMayuHire.md), [UAFMayuHireSecondTime](UAFMayuHireSecondTime.md) |
| `$market.id` | – | [mayuUAFADCS](mayuUAFADCS.md), [mayuUAFServiceBay](mayuUAFServiceBay.md) |
| `$personFaction.id` | – | [mayuUAFServiceBay](mayuUAFServiceBay.md) |
