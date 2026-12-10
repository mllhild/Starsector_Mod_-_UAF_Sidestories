# Tilted Dagger (Yimie & Mizuki quest): Part 3: Pursuit (finale)

_[Tilted Dagger (Yimie & Mizuki quest)](../README.md) · [All quest lines](../../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

### Chart 1: Tilted Dagger: Pursuit - Finale … Option A Failure  - Same $option so don't fuck it up

_Node names drop the shared prefix `UAFTiltedDaggerPartThree` (so `UAFTiltedDaggerPartThreeXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["UAFBarTiltedDaggerPartThreeInitialize"]
  n1["OptionStart"]
  n2["OptionStartAlt"]
  n3["OptionStartIntro"]
  n4["OptionStartCont"]
  n5["OptionStartContAlt"]
  n6["BriefingAskMizukiA"]
  n7["BriefingAskMizukiADisable"]
  n8["BriefingOptionA"]
  n9["BriefingOptionACont"]
  n10["BriefingAskMizukiB"]
  n11["BriefingAskMizukiBDisable"]
  n12["BriefingOptionB"]
  n13["BriefingOptionBCont"]
  n14["BriefingAskMizukiC"]
  n15["BriefingOptionC"]
  n16["BriefingOptionCCont"]
  n17["BriefingAskMizukiD"]
  n18["BriefingOptionD"]
  n19["BriefingOptionDEnd"]
  n20["LanunRaidBegin"]
  n21["LanunRaidBeginIntro"]
  n22["LanunRaidBeginIntroCommLink"]
  n23["LanunRaidBeginIntroEngage"]
  n24["LanunRaidPatherFleetPostBattle"]
  n25["LanunRaidPatherFleetPostBattleEnd"]
  n26["LanunRaidCommenced"]
  n27["LanunRaidCommencedStart"]
  n28["LanunRaidCommencedCont"]
  n29["LanunRaidCommencedOptionA"]
  n30["LanunRaidCommencedOptionASuccess"]
  n31["LanunRaidCommencedOptionAFail"]
  n32["LanunRaidCommencedOptionAFailCont"]
  n33["LanunRaidCommencedOptionAFailureEnd"]
  s0(["▶ Trigger: PopulateOptions"])
  s0 --> n0
  s1(["▶ Trigger: MarketPostDock"])
  s1 --> n20
  s2(["▶ Trigger: UAFTiltedDaggerPartThree_LanunPostBattle"])
  s2 --> n24
  s1 --> n26
  n0 -->|"Meet up with Yimie and Mizuki at the safehouse (if !$player.UAFTiltedDaggerPartThreeFavon…"| n1
  n0 -->|"Meet up with Yimie and Mizuki at the safehouse (if $player.UAFTiltedDaggerPartThreeFavoni…"| n2
  n1 -->|"#quot;Alright, let's go.#quot;"| n3
  n2 -->|"#quot;Yeah, let's get that traitor.#quot;"| n9
  n3 -->|"Continue (if !$player.UAFTiltedDaggerPartThreeFavoniusMizukiYimieMissionIntroSecondTime)"| n4
  n3 -->|"Continue (if $player.UAFTiltedDaggerPartThreeFavoniusMizukiYimieMissionIntroSecondTime)"| n5
  f0{{"⚙ BriefingAskMizuki"}}
  f0 -.-> n6
  f0 -.-> n10
  f0 -.-> n14
  f0 -.-> n17
  n4 -.-> f0
  f1{{"⚙ BriefingAskMizukiADisableIfNeeded"}}
  f1 -.-> n7
  n4 -.-> f1
  f2{{"⚙ BriefingAskMizukiBDisableIfNeeded"}}
  f2 -.-> n11
  n4 -.-> f2
  n5 -.-> f0
  n5 -.-> f1
  n5 -.-> f2
  n6 -->|"#quot;How'd you know the traitor was a Pather?#quot;"| n8
  n8 -->|"#quot;I see.#quot;"| n9
  n9 -.-> f0
  n9 -.-> f1
  n9 -.-> f2
  n10 -->|"#quot;Any chance they could release the data to the open market?#quot;"| n12
  n12 -->|"#quot;That's good to know.#quot;"| n13
  n13 -.-> f0
  n13 -.-> f1
  n13 -.-> f2
  n14 -->|"#quot;Let's get moving.#quot;"| n15
  n15 -->|"Leave and head towards to Lanun"| n16
  n17 -->|"#quot;I have some things to reorganize first.#quot;"| n18
  n18 -->|"Leave"| n19
  f3{{"⚙ LanunPatherEncounter"}}
  f3 -.-> n21
  n20 -.-> f3
  n21 -->|"Open the comm link"| n22
  n22 -->|"#quot;You will go down today.#quot;"| n23
  n24 -->|"Proceed down the station"| n25
  n26 -->|"#quot;Look out!#quot;"| n27
  n27 -->|"Continue"| n28
  n28 -->|"Order Yimie to take Mizuki back to the flagship"| n29
  x0>"↗ LanunRaidCommencedOptionBBad<br/>(chart 2)"]
  n28 -->|"Tell Yimie to shoot the stragglers down"| x0
  n29 -->|"#quot;I do.#quot; (if UAFRelationCheck #quot;›#quot; 10)"| n30
  n29 -->|"#quot;I do.#quot; (if UAFRelationCheck #quot;‹#quot; 10)"| n31
  x1>"↗ LanunRaidCommencedMainSuccess<br/>(chart 2)"]
  n30 -->|"Continue"| x1
  n31 -->|"Continue"| n32
  n32 -->|"Leave Lanun and return to Nur"| n33
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class n16,n19,n25,n33 endNode
  class s0,s1,s2 startNode
```

### Chart 2: Option B  Bad … Opt C

_Node names drop the shared prefix `UAFTiltedDaggerPartThreeLanunRaid` (so `UAFTiltedDaggerPartThreeLanunRaidXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["CommencedOptionBBad"]
  n1["CommencedOptionBBadCont"]
  n2["CommencedOptionBBadEnd"]
  n3["CommencedMainSuccess"]
  n4["CommencedMainSuccessOptionAFire"]
  n5["CommencedMainSuccessOptionAFireDisableIfNeeded"]
  n6["CommencedMainSuccessOptionA"]
  n7["CommencedMainSuccessOptionACont"]
  n8["CommencedMainSuccessOptionAOptA"]
  n9["CommencedMainSuccessOptionAOptAEnd"]
  n10["CommencedMainSuccessOptionAOptB"]
  n11["CommencedMainSuccessOptionAOptBEnd"]
  n12["CommencedMainSuccessOptionAOptC"]
  n13["CommencedMainSuccessOptionAOptCCont"]
  n14["CommencedMainSuccessOptionAOptCOptA"]
  n15["CommencedMainSuccessOptionAOptCOptAEnd"]
  n16["CommencedMainSuccessOptionAOptCOptB"]
  n17["CommencedMainSuccessOptionAOptCOptBEnd"]
  n18["CommencedMainSuccessOptionBFire"]
  n19["CommencedMainSuccessOptionBFireDisableIfNeeded"]
  n20["CommencedMainSuccessOptionB"]
  n21["CommencedMainSuccessOptionBOptA"]
  n22["CommencedMainSuccessOptionBOptACont"]
  n23["CommencedMainSuccessOptionBOptAEnd"]
  n24["CommencedMainSuccessOptionBOptB"]
  n25["CommencedMainSuccessOptionBOptBEnd"]
  n26["CommencedMainSuccessOptionCFire"]
  n27["CommencedMainSuccessOptionC"]
  n28["CommencedMainSuccessOptionCEnd"]
  x0>"↗ CommencedCont<br/>(chart 1)"]
  x0 -->|"Tell Yimie to shoot the stragglers down"| n0
  x1>"↗ CommencedOptionASuccess<br/>(chart 1)"]
  x1 -->|"Continue"| n3
  n0 -->|"#quot;...#quot;"| n1
  n1 -->|"Leave Lanun and return to Nur"| n2
  f0{{"⚙ UAFTiltedDaggerPartThree_LanunRaidCommencedMainConclusionSuccessOptio…"}}
  f0 -.-> n4
  f0 -.-> n18
  f0 -.-> n26
  n3 -.-> f0
  f1{{"⚙ UAFTiltedDaggerPartThree_LanunRaidCommencedMainConclusionSuccessOptio…"}}
  f1 -.-> n5
  n3 -.-> f1
  f2{{"⚙ UAFTiltedDaggerPartThree_LanunRaidCommencedMainConclusionSuccessOptio…"}}
  f2 -.-> n19
  n3 -.-> f2
  n4 -->|"Visit Yimie"| n6
  n6 -->|"#quot;Yimie.#quot;"| n7
  n7 -->|"#quot;I wanted to check in on one of my pilots.#quot;"| n8
  n7 -->|"#quot;I just wanted to see how you were holding up.#quot;"| n10
  n7 -->|"#quot;I just wanted to check in on a good officer.#quot;"| n12
  n8 -->|"Continue"| n9
  n9 -.-> f0
  n9 -.-> f1
  n9 -.-> f2
  n10 -->|"Continue"| n11
  n11 -.-> f0
  n11 -.-> f1
  n11 -.-> f2
  n12 -->|"#quot;I do.#quot;"| n13
  n13 -->|"#quot;Sure.#quot;"| n14
  n13 -->|"#quot;No can do.#quot;"| n16
  n14 -->|"Continue"| n15
  n15 -.-> f0
  n15 -.-> f1
  n15 -.-> f2
  n16 -->|"Continue"| n17
  n17 -.-> f0
  n17 -.-> f1
  n17 -.-> f2
  n18 -->|"Visit Mizuki"| n20
  n20 -->|"Nod"| n21
  n20 -->|"Refuse to get involved with Mizuki"| n24
  n21 -->|"Continue"| n22
  n22 -->|"Continue"| n23
  n23 -.-> f0
  n23 -.-> f1
  n23 -.-> f2
  n24 -->|"Continue"| n25
  n25 -.-> f0
  n25 -.-> f1
  n25 -.-> f2
  n26 -->|"Wrap things up"| n27
  n27 -->|"Continue"| n28
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class n2,n28 endNode
```

### Chart 3: Main Good Conclusion … If you pick the raid rescue option earlier

_Node names drop the shared prefix `UAFTiltedDagger` (so `UAFTiltedDaggerXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeGood"]
  n1["PartThreeInitializeReportBackToNurInitializeOption"]
  n2["PartThreeInitializeReportBackToNurGoodConclusion"]
  n3["PartThreeInitializeReportBackToNurGoodConclusionCont"]
  n4["PartThreeGoodConclusionFinaleOption"]
  n5["PartThreeInitializeReportBackToNurGoodConclusionRecruitYimie"]
  n6["PartThreeInitializeReportBackToNurGoodConclusionRecruitMizuki"]
  n7["PartThreeInitializeReportBackToNurGoodConclusionRecruitBoth"]
  n8["PartThreeInitializeReportBackToNurGoodConclusionRecruitNoBitches"]
  n9["PartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkillDisableIfN…"]
  n10["PartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkillDisableIf…"]
  n11["PartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkill"]
  n12["PartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkill"]
  n13["UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeFailure"]
  n14["UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeBad"]
  n15["PostGoodEndingAlexandraResolutionPopulate"]
  n16["PostGoodEndingAlexandraResolutionPopulate2"]
  n17["PostGoodEndingAlexandraResolutionIntro"]
  n18["PostGoodEndingAlexandraResolutionOptionADisableIfNeeded"]
  n19["PostGoodEndingAlexandraResolutionOptionA"]
  n20["PostGoodEndingAlexandraResolutionOptionB"]
  n21["UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscated"]
  n22["UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscatedInitialize"]
  n23["UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscatedOption"]
  n24["UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscatedEnd"]
  s0(["▶ Trigger: MarketPostDock"])
  s0 --> n0
  s0 --> n13
  s0 --> n14
  s1(["▶ Trigger: UAF_PopulateVNSector"])
  s1 --> n15
  s2(["▶ Trigger: UAF_VNSectorDiscussionOptions"])
  s2 --> n16
  s0 --> n21
  f0{{"⚙ PartThreeReportBackToNurOptions"}}
  f0 -.-> n1
  n0 -.-> f0
  n1 -->|"Continue"| n2
  n2 -->|"Continue"| n3
  f1{{"⚙ PartThree_GoodConclusionFinaleOption"}}
  f1 -.-> n4
  n3 -.-> f1
  n4 -->|"Continue (if $global.UAFTiltedDaggerPartThree_YimieRecruitRequirementPassed; !$global.UAF…"| n5
  n4 -->|"Continue (if !$global.UAFTiltedDaggerPartThree_YimieRecruitRequirementPassed; $global.UAF…"| n6
  n4 -->|"Continue (if $global.UAFTiltedDaggerPartThree_YimieRecruitRequirementPassed; $global.UAFT…"| n7
  n4 -->|"Continue (if !$global.UAFTiltedDaggerPartThree_YimieRecruitRequirementPassed; !$global.UA…"| n8
  n5 -->|"Ask about Yimie's mission history and combat education"| n11
  f2{{"⚙ ShowYimieSkillDisableIfNeeded"}}
  f2 -.-> n9
  n5 -.-> f2
  n6 -->|"Ask about Mizuki's mission history and combat education"| n12
  f3{{"⚙ ShowMizukiSkillDisableIfNeeded"}}
  f3 -.-> n10
  n6 -.-> f3
  n7 -->|"Ask about Yimie's mission history and combat education"| n11
  n7 -->|"Ask about Mizuki's mission history and combat education"| n12
  n7 -.-> f2
  n7 -.-> f3
  n11 -.-> f2
  n12 -.-> f3
  n15 -->|"Ask about the UAFS Resolution"| n17
  n16 -->|"Ask about the UAFS Resolution"| n17
  n17 -->|"#quot;I'll take it.#quot;"| n19
  n17 -->|"#quot;Sorry, I must decline.#quot;"| n20
  f4{{"⚙ PostGoodEndingAlexandraOptionADisableIfNeeded"}}
  f4 -.-> n18
  n17 -.-> f4
  f5{{"⚙ PartThreePostEndingResolutionConfiscated"}}
  f5 -.-> n22
  n21 -.-> f5
  n22 -->|"#quot;...#quot;"| n23
  n23 -->|"Be on your way"| n24
  h0{{"↺ FireBest MarketPostDock"}}
  n24 -.-> h0
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class n24 endNode
  class s0,s1,s2 startNode
```


## Events

- **Tilted Dagger: Pursuit - Finale**
  - [UAFBarTiltedDaggerPartThreeInitialize](UAFBarTiltedDaggerPartThreeInitialize.md) · `PopulateOptions`
  - [UAFTiltedDaggerPartThreeOptionStart](UAFTiltedDaggerPartThreeOptionStart.md) · `DialogOptionSelected` — "Mizuki's house lies in a secluded area of an untouched beachside. Vegetation grows wildly …"
  - [UAFTiltedDaggerPartThreeOptionStartAlt](UAFTiltedDaggerPartThreeOptionStartAlt.md) · `DialogOptionSelected` — "Mizuki gestures. "Well, are you coming in this time?" Yimie chuckles. "Glad you're back."…"
  - [UAFTiltedDaggerPartThreeOptionStartIntro](UAFTiltedDaggerPartThreeOptionStartIntro.md) · `DialogOptionSelected` — ""Now that everyone is on the same page, we’ve got a traitor to catch." says Mizuki. Yimie …"
  - [UAFTiltedDaggerPartThreeOptionStartCont](UAFTiltedDaggerPartThreeOptionStartCont.md) · `DialogOptionSelected` — ""Indeed. He may have gotten the jump on me aboard the Resolution, but I managed to tag him…"
  - [UAFTiltedDaggerPartThreeOptionStartContAlt](UAFTiltedDaggerPartThreeOptionStartContAlt.md) · `DialogOptionSelected` — ""We better move fast, though." Mizuki said as she took her holopad back. "I have no doubt …"
  - [UAFTiltedDaggerPartThreeBriefingAskMizukiA](UAFTiltedDaggerPartThreeBriefingAskMizukiA.md) · `UAFTiltedDaggerPartThreeBriefingAskMizuki`
  - [UAFTiltedDaggerPartThreeBriefingAskMizukiADisable](UAFTiltedDaggerPartThreeBriefingAskMizukiADisable.md) · `UAFTiltedDaggerPartThreeBriefingAskMizukiADisableIfNeeded`
  - [UAFTiltedDaggerPartThreeBriefingOptionA](UAFTiltedDaggerPartThreeBriefingOptionA.md) · `DialogOptionSelected` — ""One of the sensor analysts came to me about a strange frequency. At the time, it could ha…"
  - [UAFTiltedDaggerPartThreeBriefingOptionACont](UAFTiltedDaggerPartThreeBriefingOptionACont.md) · `DialogOptionSelected`
  - [UAFTiltedDaggerPartThreeBriefingAskMizukiB](UAFTiltedDaggerPartThreeBriefingAskMizukiB.md) · `UAFTiltedDaggerPartThreeBriefingAskMizuki`
  - [UAFTiltedDaggerPartThreeBriefingAskMizukiBDisable](UAFTiltedDaggerPartThreeBriefingAskMizukiBDisable.md) · `UAFTiltedDaggerPartThreeBriefingAskMizukiBDisableIfNeeded`
  - [UAFTiltedDaggerPartThreeBriefingOptionB](UAFTiltedDaggerPartThreeBriefingOptionB.md) · `DialogOptionSelected` — ""For now? No. Judging by their most recent comms-chatter, they’re not willing to do anyone…"
  - [UAFTiltedDaggerPartThreeBriefingOptionBCont](UAFTiltedDaggerPartThreeBriefingOptionBCont.md) · `DialogOptionSelected`
- **Mission accept/start**
  - [UAFTiltedDaggerPartThreeBriefingAskMizukiC](UAFTiltedDaggerPartThreeBriefingAskMizukiC.md) · `UAFTiltedDaggerPartThreeBriefingAskMizuki`
  - [UAFTiltedDaggerPartThreeBriefingOptionC](UAFTiltedDaggerPartThreeBriefingOptionC.md) · `DialogOptionSelected` — "The drive back to your ships smoothly matched only by the silence of the two women in the …"
  - [UAFTiltedDaggerPartThreeBriefingOptionCCont](UAFTiltedDaggerPartThreeBriefingOptionCCont.md) · `DialogOptionSelected`
- **Change player's mind**
  - [UAFTiltedDaggerPartThreeBriefingAskMizukiD](UAFTiltedDaggerPartThreeBriefingAskMizukiD.md) · `UAFTiltedDaggerPartThreeBriefingAskMizuki`
  - [UAFTiltedDaggerPartThreeBriefingOptionD](UAFTiltedDaggerPartThreeBriefingOptionD.md) · `DialogOptionSelected` — "Mizuki furrows her brows. "I understand but we don't have a lot of time to waste. Be quick…"
  - [UAFTiltedDaggerPartThreeBriefingOptionDEnd](UAFTiltedDaggerPartThreeBriefingOptionDEnd.md) · `DialogOptionSelected`
- **In Lanun**
  - [UAFTiltedDaggerPartThreeLanunRaidBegin](UAFTiltedDaggerPartThreeLanunRaidBegin.md) · `MarketPostDock` — "As you arrive in orbit, a large amount of Pather ships emerge from the station, forming a …"
  - [UAFTiltedDaggerPartThreeLanunRaidBeginIntro](UAFTiltedDaggerPartThreeLanunRaidBeginIntro.md) · `UAFTiltedDaggerPartThreeLanunPatherEncounter`
  - [UAFTiltedDaggerPartThreeLanunRaidBeginIntroCommLink](UAFTiltedDaggerPartThreeLanunRaidBeginIntroCommLink.md) · `DialogOptionSelected` — ""Heathen, your efforts to halt the will of Ludd cannot be ignored. Your assistance to thos…"
  - [UAFTiltedDaggerPartThreeLanunRaidBeginIntroEngage](UAFTiltedDaggerPartThreeLanunRaidBeginIntroEngage.md) · `DialogOptionSelected` — "You've arrived just in time! Hunt them down and make sure they cannot escape.…"
  - [UAFTiltedDaggerPartThreeLanunRaidPatherFleetPostBattle](UAFTiltedDaggerPartThreeLanunRaidPatherFleetPostBattle.md) · `UAFTiltedDaggerPartThree_LanunPostBattle` — "With any would-be escapees now spaced or stranded, you turn your attention to the listenin…"
  - [UAFTiltedDaggerPartThreeLanunRaidPatherFleetPostBattleEnd](UAFTiltedDaggerPartThreeLanunRaidPatherFleetPostBattleEnd.md) · `DialogOptionSelected`
  - [UAFTiltedDaggerPartThreeLanunRaidCommenced](UAFTiltedDaggerPartThreeLanunRaidCommenced.md) · `MarketPostDock` — "You head toward Lanun’s docking area, and after navigating towards the appropriate areas, …"
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedStart](UAFTiltedDaggerPartThreeLanunRaidCommencedStart.md) · `DialogOptionSelected` — "Yimie cries out from beside the craft. Turning, you see that she’s scrambling towards you …"
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedCont](UAFTiltedDaggerPartThreeLanunRaidCommencedCont.md) · `DialogOptionSelected` — "Returning your attention to your surroundings, you find that most of your casualties are m…"
- **Option A**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionA](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionA.md) · `DialogOptionSelected` — "You call out for a medic before trying to stem the bleeding. "Yimie! Listen to me. Mizuki'…"
- **Option A Success - Same $option so don't fuck it up**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionASuccess](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionASuccess.md) · `DialogOptionSelected` — "Yimie understandably grumbles. Mizuki is quickly stabilized and loaded into the Weapons Sy…"
- **Option A Failure  - Same $option so don't fuck it up**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFail](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFail.md) · `DialogOptionSelected` — ""Then you know I can't follow that order." The jet whines to life before roaring to chase …"
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFailCont](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFailCont.md) · `DialogOptionSelected` — "After dealing with Mizuki's body, you write your initial report of the situation to the UA…"
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFailureEnd](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFailureEnd.md) · `DialogOptionSelected`
- **Option B  Bad**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBad](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBad.md) · `DialogOptionSelected` — "Yimie takes off in pursuit, leaving you and your team to escort the fatally wounded Mizuki…"
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBadCont](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBadCont.md) · `DialogOptionSelected` — "After dealing with Mizuki's body, you write your initial report of the situation to the UA…"
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBadEnd](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBadEnd.md) · `DialogOptionSelected`
- **Main Success Conclusion - Oh my god go fuck yourself with a RUSTY rake, VENRIIII AAAAAAARGHHH**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccess](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccess.md) · `DialogOptionSelected` — "Thanks to Yimie’s immediate assistance, Mizuki gets timely surgical treatment. The rest of…"
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAFire](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAFire.md) · `UAFTiltedDaggerPartThree_LanunRaidCommencedMainConclusionSuccessOptions`
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAFireDisableIfNeeded](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAFireDisableIfNeeded.md) · `UAFTiltedDaggerPartThree_LanunRaidCommencedMainConclusionSuccessOptionADisableIfNeeded`
- **Opt A**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionA](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionA.md) · `DialogOptionSelected` — "Asking around for Yimie leads you to the hangar. As she talks to your maintainers about wh…"
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionACont](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionACont.md) · `DialogOptionSelected` — "You call out to her. "Boss!" She jumps down from the cockpit, landing toward you. "Isn’t s…"
- **Opt A - A (Yimie Recruit if picked)**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptA](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptA.md) · `DialogOptionSelected` — "Yimie becomes a shade of scarlet. "Who's your pilot!?" Realizing her overreaction, she cou…"
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptAEnd](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptAEnd.md) · `DialogOptionSelected`
- **Opt A - B (Yimie Recruit if picked)**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptB](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptB.md) · `DialogOptionSelected` — "Yimie looks away, tugging at her. "Ahem, well, as you can see I’m fine." Her bashful face …"
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptBEnd](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptBEnd.md) · `DialogOptionSelected`
- **Opt A - C (Great, another fucking branching wow fuck you)**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptC](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptC.md) · `DialogOptionSelected` — ""Thanks for checking how I was doing. Honestly… It’s been a lot, but I’m hanging in there.…"
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCCont](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCCont.md) · `DialogOptionSelected` — "You take a moment. "They’re not worth a single hair on any of us. One Mizuki could help ta…"
- **Opt A - C - A (Yimie Recruit if picked)**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCOptA](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCOptA.md) · `DialogOptionSelected` — ""Then I'll let you know when I'm sorted." Yimie beams with joy.…"
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCOptAEnd](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCOptAEnd.md) · `DialogOptionSelected`
- **Opt A - C - B**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCOptB](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCOptB.md) · `DialogOptionSelected` — ""I see..." Yimie says nothing further and goes back to her work.…"
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCOptBEnd](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCOptBEnd.md) · `DialogOptionSelected`
- **Opt B - Visit Mizuki**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBFire](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBFire.md) · `UAFTiltedDaggerPartThree_LanunRaidCommencedMainConclusionSuccessOptions`
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBFireDisableIfNeeded](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBFireDisableIfNeeded.md) · `UAFTiltedDaggerPartThree_LanunRaidCommencedMainConclusionSuccessOptionBDisableIfNeeded`
- **Opt B**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionB](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionB.md) · `DialogOptionSelected` — "Mizuki opens her eyes when she hears you come in. "Captain $playerName, we really ought to…"
- **Opt B - A (Mizuki Recruit if picked)**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptA](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptA.md) · `DialogOptionSelected` — ""Seems so," Curious, you ask half-jokingly, "So what reward do I get?" Running a fleet can…"
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptACont](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptACont.md) · `DialogOptionSelected` — "Mizuki scoffs in response. "Well, aren’t you the avaricious one?" For a brief moment you t…"
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptAEnd](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptAEnd.md) · `DialogOptionSelected`
- **Opt B - B**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptB](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptB.md) · `DialogOptionSelected` — ""No can do." You assure her you will not hold saving her life over her. "Hmph. Well, aren’…"
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptBEnd](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptBEnd.md) · `DialogOptionSelected`
- **Opt C - Wrap up and fuck off from Lanun**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionCFire](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionCFire.md) · `UAFTiltedDaggerPartThree_LanunRaidCommencedMainConclusionSuccessOptions`
- **Opt C**
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionC](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionC.md) · `DialogOptionSelected` — "Leaving Lanun goes smoothly. With the site fully processed, you order your crew to head ba…"
  - [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionCEnd](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionCEnd.md) · `DialogOptionSelected`
- _Back to Nur_
- **Main Good Conclusion**
  - [UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeGood](UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeGood.md) · `MarketPostDock` — "After making contact with your superiors, they respond with commendations and accolades fo…"
  - [UAFTiltedDaggerPartThreeInitializeReportBackToNurInitializeOption](UAFTiltedDaggerPartThreeInitializeReportBackToNurInitializeOption.md) · `UAFTiltedDaggerPartThreeReportBackToNurOptions`
  - [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusion](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusion.md) · `DialogOptionSelected` — "During what the top brass is calling the Resolution Incident, you helped clear Yimie Thomp…"
  - [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionCont](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionCont.md) · `DialogOptionSelected` — ""As for the Hyper Aria prototypes, we can't exactly put spilled milk back into a broken gl…"
  - [UAFTiltedDaggerPartThreeGoodConclusionFinaleOption](UAFTiltedDaggerPartThreeGoodConclusionFinaleOption.md) · `UAFTiltedDaggerPartThree_GoodConclusionFinaleOption`
  - [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimie](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimie.md) · `DialogOptionSelected` — "The transmission ends just as the door to your command bridge opens with a hiss. "Heard on…"
  - [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizuki](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizuki.md) · `DialogOptionSelected` — "The transmission ends just as the door to your command bridge opens with a hiss. "Try not …"
  - [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitBoth](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitBoth.md) · `DialogOptionSelected` — ""Heard one of your fancy new planes needs a crackshot pilot!" "Try not to get me killed, s…"
  - [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitNoBitches](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitNoBitches.md) · `DialogOptionSelected`
  - [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkillDisableIfNeeded](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkillDisableIfNeeded.md) · `UAFTiltedDaggerShowYimieSkillDisableIfNeeded`
  - [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkillDisableIfNeeded](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkillDisableIfNeeded.md) · `UAFTiltedDaggerShowMizukiSkillDisableIfNeeded`
  - [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkill](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkill.md) · `DialogOptionSelected` — ""Here you go, hot stuff! Don't share a lady's secrets, now!" Yimie takes out her holopad w…"
  - [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkill](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkill.md) · `DialogOptionSelected` — ""As you wish." Mizuki sends you a neatly organized document from her holopad.…"
- **Main Failure Conclusion**
  - [UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeFailure](UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeFailure.md) · `MarketPostDock` — "After making contact with your superiors, they respond with commendations and accolades fo…"
- **Main Bad Conclusion**
  - [UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeBad](UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeBad.md) · `MarketPostDock` — "As you report back to your superiors and other involved parties, you are given lukewarm co…"
  - [UAFTiltedDaggerPostGoodEndingAlexandraResolutionPopulate](UAFTiltedDaggerPostGoodEndingAlexandraResolutionPopulate.md) · `UAF_PopulateVNSector`
  - [UAFTiltedDaggerPostGoodEndingAlexandraResolutionPopulate2](UAFTiltedDaggerPostGoodEndingAlexandraResolutionPopulate2.md) · `UAF_VNSectorDiscussionOptions`
  - [UAFTiltedDaggerPostGoodEndingAlexandraResolutionIntro](UAFTiltedDaggerPostGoodEndingAlexandraResolutionIntro.md) · `DialogOptionSelected` — ""Oh? We processed it for analysis. After that, we went about ironing out those dents it ac…"
  - [UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionADisableIfNeeded](UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionADisableIfNeeded.md) · `UAFTiltedDaggerPostGoodEndingAlexandraOptionADisableIfNeeded`
  - [UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionA](UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionA.md) · `DialogOptionSelected` — ""Glad to hear it. It would have taken a bit of time to find a new captain and a crew for t…"
  - [UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionB](UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionB.md) · `DialogOptionSelected` — ""A shame. She would have made a fine addition to your fleet."…"
- **If you pick the raid rescue option earlier**
  - [UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscated](UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscated.md) · `MarketPostDock` — "As you disembark from your ship, a small group seems to be in your way. Alexandra is mid-c…"
  - [UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscatedInitialize](UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscatedInitialize.md) · `UAFTiltedDaggerPartThreePostEndingResolutionConfiscated`
  - [UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscatedOption](UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscatedOption.md) · `DialogOptionSelected` — ""Tut, tut, such a mischievous starfarer. Such a clumsy attempt at acquiring a high-end mil…"
  - [UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscatedEnd](UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscatedEnd.md) · `DialogOptionSelected`
- _Revamped Yimie Quest - Tilted Dagger END_

### Commented-out rules (disabled, not in the game)

- `#Opt A - Visit Yimie` · trigger `# More fucking branching nonsense`
- `#Post Good Ending` · trigger `#$global.UAFTiltedDaggerPartTwo_AlexandraResolutionSurrenderVoluntary`

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$global.UAFTiltedDaggerMissionPartOne_Completed` | – | [UAFBarTiltedDaggerPartThreeInitialize](UAFBarTiltedDaggerPartThreeInitialize.md) |
| `$global.UAFTiltedDaggerMissionPartThreeFavoniusMeeting` | [UAFTiltedDaggerPartThreeBriefingOptionC](UAFTiltedDaggerPartThreeBriefingOptionC.md) | [UAFBarTiltedDaggerPartThreeInitialize](UAFBarTiltedDaggerPartThreeInitialize.md), [UAFTiltedDaggerPartThreeLanunRaidBegin](UAFTiltedDaggerPartThreeLanunRaidBegin.md) |
| `$global.UAFTiltedDaggerMissionPartThree_Completed` | [UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeBad](UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeBad.md), [UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeFailure](UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeFailure.md), [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusion](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusion.md) | [UAFBarTiltedDaggerPartThreeInitialize](UAFBarTiltedDaggerPartThreeInitialize.md), [UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeBad](UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeBad.md), [UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeFailure](UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeFailure.md), [UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeGood](UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeGood.md), [UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscated](UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscated.md) |
| `$global.UAFTiltedDaggerMissionPartTwo_Completed` | – | [UAFBarTiltedDaggerPartThreeInitialize](UAFBarTiltedDaggerPartThreeInitialize.md) |
| `$global.UAFTiltedDaggerPartThree_BadConclusion` | [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBad](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBad.md) | [UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeBad](UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeBad.md), [UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeFailure](UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeFailure.md), [UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeGood](UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeGood.md) |
| `$global.UAFTiltedDaggerPartThree_FailureConclusion` | [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFail](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFail.md) | [UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeBad](UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeBad.md), [UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeFailure](UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeFailure.md), [UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeGood](UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeGood.md) |
| `$global.UAFTiltedDaggerPartThree_GoodConclusion` | [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionC](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionC.md) | [UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeBad](UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeBad.md), [UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeFailure](UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeFailure.md), [UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeGood](UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeGood.md) |
| `$global.UAFTiltedDaggerPartThree_LanunPatherTraitorKilled` | [UAFTiltedDaggerPartThreeLanunRaidPatherFleetPostBattle](UAFTiltedDaggerPartThreeLanunRaidPatherFleetPostBattle.md) | – |
| `$global.UAFTiltedDaggerPartThree_LanunPostDialog` | [UAFTiltedDaggerPartThreeLanunRaidPatherFleetPostBattle](UAFTiltedDaggerPartThreeLanunRaidPatherFleetPostBattle.md) | [UAFTiltedDaggerPartThreeLanunRaidCommenced](UAFTiltedDaggerPartThreeLanunRaidCommenced.md), [UAFTiltedDaggerPartThreeLanunRaidPatherFleetPostBattle](UAFTiltedDaggerPartThreeLanunRaidPatherFleetPostBattle.md) |
| `$global.UAFTiltedDaggerPartThree_LanunPostOperation` | [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionC](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionC.md), [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFailCont](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFailCont.md), [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBadCont](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBadCont.md) | [UAFTiltedDaggerPartThreeLanunRaidCommenced](UAFTiltedDaggerPartThreeLanunRaidCommenced.md) |
| `$global.UAFTiltedDaggerPartThree_MizukiRecruitRequirementPassed` | [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptACont](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptACont.md) | [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitBoth](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitBoth.md), [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizuki](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizuki.md), [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitNoBitches](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitNoBitches.md), [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimie](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimie.md) |
| `$global.UAFTiltedDaggerPartThree_ReturnToNur` | [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionC](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionC.md), [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFailCont](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionAFailCont.md), [UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBadCont](UAFTiltedDaggerPartThreeLanunRaidCommencedOptionBBadCont.md) | [UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeBad](UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeBad.md), [UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeFailure](UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeFailure.md), [UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeGood](UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeGood.md) |
| `$global.UAFTiltedDaggerPartThree_YimieRecruitRequirementPassed` | [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptA](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptA.md), [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptB](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptB.md), [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCOptA](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCOptA.md) | [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitBoth](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitBoth.md), [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizuki](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizuki.md), [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitNoBitches](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitNoBitches.md), [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimie](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimie.md) |
| `$global.UAFTiltedDaggerPartTwo_AlexandraResolutionSurrenderInvoluntary` | – | [UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscated](UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscated.md) |
| `$global.UAFTiltedDaggerPartTwo_AlexandraResolutionSurrenderVoluntary` | – | [UAFTiltedDaggerPostGoodEndingAlexandraResolutionPopulate](UAFTiltedDaggerPostGoodEndingAlexandraResolutionPopulate.md), [UAFTiltedDaggerPostGoodEndingAlexandraResolutionPopulate2](UAFTiltedDaggerPostGoodEndingAlexandraResolutionPopulate2.md) |
| `$global.UAFTiltedDaggerPostEndingAlexandraReprimandPlayer` | [UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscatedOption](UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscatedOption.md) | [UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscated](UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscated.md) |
| `$market.id` | – | [UAFBarTiltedDaggerPartThreeInitialize](UAFBarTiltedDaggerPartThreeInitialize.md), [UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeBad](UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeBad.md), [UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeFailure](UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeFailure.md), [UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeGood](UAFBarTiltedDaggerPartThreeInitializeReportBackToNurInitializeGood.md), [UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscated](UAFBarTiltedDaggerPartThreePostEndingUAFSResolutionConfiscated.md), [UAFTiltedDaggerPartThreeLanunRaidBegin](UAFTiltedDaggerPartThreeLanunRaidBegin.md), [UAFTiltedDaggerPartThreeLanunRaidCommenced](UAFTiltedDaggerPartThreeLanunRaidCommenced.md) |
| `$player.UAFNiaRecommendation` | – | [UAFTiltedDaggerPostGoodEndingAlexandraResolutionPopulate](UAFTiltedDaggerPostGoodEndingAlexandraResolutionPopulate.md), [UAFTiltedDaggerPostGoodEndingAlexandraResolutionPopulate2](UAFTiltedDaggerPostGoodEndingAlexandraResolutionPopulate2.md) |
| `$player.UAFTiltedDaggerMissionPartThree_AskedMizukiSkill` | [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkill](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkill.md) | [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkillDisableIfNeeded](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitMizukiShowSkillDisableIfNeeded.md) |
| `$player.UAFTiltedDaggerMissionPartThree_AskedYimieSkill` | [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkill](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkill.md) | [UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkillDisableIfNeeded](UAFTiltedDaggerPartThreeInitializeReportBackToNurGoodConclusionRecruitYimieShowSkillDisableIfNeeded.md) |
| `$player.UAFTiltedDaggerPartThreeFavoniusMizukiAskQuestionA` | [UAFTiltedDaggerPartThreeBriefingOptionA](UAFTiltedDaggerPartThreeBriefingOptionA.md) | [UAFTiltedDaggerPartThreeBriefingAskMizukiADisable](UAFTiltedDaggerPartThreeBriefingAskMizukiADisable.md) |
| `$player.UAFTiltedDaggerPartThreeFavoniusMizukiAskQuestionB` | [UAFTiltedDaggerPartThreeBriefingOptionB](UAFTiltedDaggerPartThreeBriefingOptionB.md) | [UAFTiltedDaggerPartThreeBriefingAskMizukiBDisable](UAFTiltedDaggerPartThreeBriefingAskMizukiBDisable.md) |
| `$player.UAFTiltedDaggerPartThreeFavoniusMizukiYimieMissionIntroFirstTime` | [UAFTiltedDaggerPartThreeOptionStartIntro](UAFTiltedDaggerPartThreeOptionStartIntro.md) | [UAFTiltedDaggerPartThreeOptionStart](UAFTiltedDaggerPartThreeOptionStart.md), [UAFTiltedDaggerPartThreeOptionStartAlt](UAFTiltedDaggerPartThreeOptionStartAlt.md) |
| `$player.UAFTiltedDaggerPartThreeFavoniusMizukiYimieMissionIntroSecondTime` | [UAFTiltedDaggerPartThreeOptionStartAlt](UAFTiltedDaggerPartThreeOptionStartAlt.md) | [UAFTiltedDaggerPartThreeOptionStartCont](UAFTiltedDaggerPartThreeOptionStartCont.md), [UAFTiltedDaggerPartThreeOptionStartContAlt](UAFTiltedDaggerPartThreeOptionStartContAlt.md) |
| `$player.UAFTiltedDaggerPartThreePatherBossFleetWon` | – | [UAFTiltedDaggerPartThreeLanunRaidBegin](UAFTiltedDaggerPartThreeLanunRaidBegin.md) |
| `$player.UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptionAClicked` | [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptA](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptA.md), [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptB](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptB.md), [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCOptA](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCOptA.md), [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCOptB](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAOptCOptB.md) | [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAFireDisableIfNeeded](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionAFireDisableIfNeeded.md) |
| `$player.UAFTiltedDaggerPartThree_LanunRaidCompleteMainConclusionSuccessOptionBClicked` | [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptA](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptA.md), [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptB](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBOptB.md) | [UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBFireDisableIfNeeded](UAFTiltedDaggerPartThreeLanunRaidCommencedMainSuccessOptionBFireDisableIfNeeded.md) |
| `$player.UAFTiltedDaggerPostGoodEndingAlexandraOfferAcceptDecline` | [UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionA](UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionA.md), [UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionB](UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionB.md) | [UAFTiltedDaggerPostGoodEndingAlexandraResolutionPopulate](UAFTiltedDaggerPostGoodEndingAlexandraResolutionPopulate.md), [UAFTiltedDaggerPostGoodEndingAlexandraResolutionPopulate2](UAFTiltedDaggerPostGoodEndingAlexandraResolutionPopulate2.md) |
| `$player.credits` | – | [UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionADisableIfNeeded](UAFTiltedDaggerPostGoodEndingAlexandraResolutionOptionADisableIfNeeded.md) |
