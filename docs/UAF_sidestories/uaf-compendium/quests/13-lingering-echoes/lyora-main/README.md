# Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress: Lingering Echoes main and Lyora

_[Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress](../README.md) · [All quest lines](../../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

_Node names drop the shared prefix `UAFBarLingeringEchoes` (so `UAFBarLingeringEchoesXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["BarVarA"]
  n1["BarVarB"]
  n2["BarPrelude"]
  n3["BarStartVarA"]
  n4["BarStartVarB"]
  n5["BarStartVarAOpt1A"]
  n6["BarStartVarAOpt2A"]
  n7["BarAfterStart"]
  n8["Ready"]
  n9["TimeForPreperations"]
  n10["TimeReturnToBar"]
  n11["BarReturnAfterPreperations"]
  n12["BarAfterReady"]
  n13["BarAfterReady2"]
  n14["BarMoreInfoAboutTarget"]
  n15["BarMoreInfoAboutTargetAlt"]
  n16["BarExpectationsPart1"]
  n17["BarExpectationsPart2"]
  n18["BarLeaveVIPRoomNoLyoraShip"]
  n19["BarLeaveVIPRoomHasLyoraShip"]
  n20["LyoraHiddenDialog"]
  n21["LyoraHiddenDialogCont"]
  n22["PreEncounterDialog"]
  n23["PreEncounterDialogCont"]
  n24["PreEncounterDialogCont1"]
  n25["PreEncounterDialogCont2"]
  n26["PreEncounterDialogEnd"]
  n27["PostEncounterDialog"]
  n28["PostEncounterDialogAlt"]
  n29["ReturnToNewAuroraLyoraFleetAlive"]
  n30["ReturnToNewAuroraLyoraFleetUnalive"]
  n31["ReturnToNewAuroraStart"]
  n32["ReturnToNewAuroraStartOptions"]
  n33["ReturnToNewAuroraStartOptionA"]
  n34["ReturnToNewAuroraStartOptionB"]
  n35["ReturnToNewAuroraStartOptionC"]
  n36["ReturnToNewAuroraStartOptionD"]
  n37["ReturnToNewAuroraDebriefConverge"]
  n38["ReturnToNewAuroraDebriefConvergeCont"]
  n39["ReturnToNewAuroraDebriefConvergeCont1"]
  n40["ReturnToNewAuroraDebriefConvergeCont2"]
  n41["ReturnToNewAuroraDebriefConvergeCont3"]
  n42["Epilogue"]
  n43["EpilogueCont"]
  n44["End"]
  s0(["▶ Trigger: AddBarEvents"])
  s0 --> n0
  s0 --> n1
  s1(["▶ Trigger: UAFLingeringEchoes_LyoraHiddenDialog"])
  s1 --> n20
  s2(["▶ Trigger: UAFLingeringEchoes_AnomalyPreEncounter"])
  s2 --> n22
  s3(["▶ Trigger: UAFLingeringEchoes_AnomalyPostEncounter"])
  s3 --> n27
  s4(["▶ Trigger: UAFLingeringEchoes_AnomalyPostEncounterAlt"])
  s4 --> n28
  s0 --> n29
  s0 --> n30
  n0 -->|"Enter the VIP Section"| n2
  n1 -->|"Enter the VIP Section"| n4
  n2 -->|"Proceed"| n3
  n3 -->|"#quot;Hello there. Pleased to meet you, ma'am.#quot;"| n5
  n3 -->|"#quot;Ah... I think I know where this is going.#quot;"| n6
  n4 -->|"#quot;I have returned and readied as best as I could.#quot;"| n11
  n5 -->|"Continue"| n7
  n6 -->|"Continue"| n7
  n7 -->|"#quot;I'm ready.#quot;"| n8
  n7 -->|"#quot;I need more time to prepare.#quot;"| n9
  n8 -->|"Continue listening"| n12
  n9 -->|"Return to bar"| n10
  n11 -->|"Continue"| n12
  n12 -->|"#quot;...#quot;"| n13
  n13 -->|"#quot;Tell me more about this target.#quot;"| n14
  n13 -->|"#quot;Tell me more about this target.#quot; (if $faction.rel == FRIENDLY)"| n15
  n14 -->|"Ask what to expect"| n16
  n15 -->|"Ask what to expect"| n16
  n16 -->|"Continue"| n17
  n17 -->|"#quot;Alright.#quot; (if !UAFHasShip uaf_lyora_prototype)"| n18
  n17 -->|"#quot;Alright.#quot; (if UAFHasShip uaf_lyora_prototype)"| n19
  n18 -->|"Return to bar"| n10
  n19 -->|"Return to bar"| n10
  n20 -->|"(Maybe I'll be able to ask her about it in the future…)"| n21
  n22 -->|"Accept the comm link request"| n23
  n23 -->|"#quot;What's wrong!?#quot;"| n24
  n24 -->|"#quot;What's going on?#quot;"| n25
  n25 -->|"#quot;Maybe it's the survivors?#quot;"| n26
  n29 -->|"Enter the VIP Section"| n31
  n30 -->|"Enter the VIP Section"| n31
  n31 -->|"Continue"| n32
  n32 -->|"#quot;What's with the nicknames?#quot;"| n33
  n32 -->|"#quot;Which fleet do you serve with?#quot;"| n34
  n32 -->|"#quot;Hello, beautiful!#quot;"| n35
  n32 -->|"Present your report to Crow and Mantis"| n36
  n33 -->|"#quot;I see...#quot;"| n37
  n34 -->|"#quot;Is that so... understood.#quot;"| n37
  n35 -->|"#quot;...#quot;"| n37
  n36 -->|"Continue"| n37
  n37 -->|"#quot;Mimics?#quot;"| n38
  n38 -->|"#quot;...#quot;"| n39
  n39 -->|"Continue"| n40
  n40 -->|"Turn around..."| n41
  n41 -->|"Exit the room"| n42
  n42 -->|"#quot;...#quot;"| n43
  n43 -->|"Leave"| n44
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class n10,n44 endNode
  class s0,s1,s2,s3,s4 startNode
```


## Events

- **UAF Lingering Echoes**
  - [UAFBarLingeringEchoesBarVarA](UAFBarLingeringEchoesBarVarA.md) · `AddBarEvents`
  - [UAFBarLingeringEchoesBarVarB](UAFBarLingeringEchoesBarVarB.md) · `AddBarEvents`
  - [UAFBarLingeringEchoesBarPrelude](UAFBarLingeringEchoesBarPrelude.md) · `DialogOptionSelected` — "This primary mission is a time sensitive situation and considered to be hard difficulty. D…"
  - [UAFBarLingeringEchoesBarStartVarA](UAFBarLingeringEchoesBarStartVarA.md) · `DialogOptionSelected` — "A nice secluded spot, just outside the bar grants you a breathtaking view over New Novembe…"
  - [UAFBarLingeringEchoesBarStartVarB](UAFBarLingeringEchoesBarStartVarB.md) · `DialogOptionSelected` — "A nice secluded spot, just outside the bar grants you a breathtaking view over New Novembe…"
  - [UAFBarLingeringEchoesBarStartVarAOpt1A](UAFBarLingeringEchoesBarStartVarAOpt1A.md) · `DialogOptionSelected` — ""Woah there, kind sir. We only just met and you’re already calling me, 'madam'?" The golde…"
  - [UAFBarLingeringEchoesBarStartVarAOpt2A](UAFBarLingeringEchoesBarStartVarAOpt2A.md) · `DialogOptionSelected` — ""Oh my, you can sense it already can't you? It’s almost as if you can tell there’s so much…"
  - [UAFBarLingeringEchoesBarAfterStart](UAFBarLingeringEchoesBarAfterStart.md) · `DialogOptionSelected` — ""Ahem. Allow me to introduce ourselves. I am Vice Admiral Naggy of the 3rd Misthaven Fleet…"
  - [UAFBarLingeringEchoesReady](UAFBarLingeringEchoesReady.md) · `DialogOptionSelected` — ""Excellent. Without further ado, let's begin the briefing."…"
  - [UAFBarLingeringEchoesTimeForPreperations](UAFBarLingeringEchoesTimeForPreperations.md) · `DialogOptionSelected` — ""I understand, Starfarer. According to the intel available to us, the 'Beekeepers' confirm…"
  - [UAFBarLingeringEchoesTimeReturnToBar](UAFBarLingeringEchoesTimeReturnToBar.md) · `DialogOptionSelected`
  - [UAFBarLingeringEchoesBarReturnAfterPreperations](UAFBarLingeringEchoesBarReturnAfterPreperations.md) · `DialogOptionSelected` — ""Welcome back, Starfarer. What convenient timing! There’s been an update regarding the mis…"
  - [UAFBarLingeringEchoesBarAfterReady](UAFBarLingeringEchoesBarAfterReady.md) · `DialogOptionSelected` — "Naggy instructs the Neuko maid to clear the room and give you three some privacy. The beac…"
  - [UAFBarLingeringEchoesBarAfterReady2](UAFBarLingeringEchoesBarAfterReady2.md) · `DialogOptionSelected` — ""We have confirmed sightings of the target fleet. They’re currently lingering around Caeli…"
  - [UAFBarLingeringEchoesBarMoreInfoAboutTarget](UAFBarLingeringEchoesBarMoreInfoAboutTarget.md) · `DialogOptionSelected` — ""I'm afraid we're unable to share any more than that. I'm sorry but this is for the sake o…"
  - [UAFBarLingeringEchoesBarMoreInfoAboutTargetAlt](UAFBarLingeringEchoesBarMoreInfoAboutTargetAlt.md) · `DialogOptionSelected` — "The Vice Admiral hesitates at first but shares more details to you that are otherwise clas…"
  - [UAFBarLingeringEchoesBarExpectationsPart1](UAFBarLingeringEchoesBarExpectationsPart1.md) · `DialogOptionSelected` — ""I will leave that to Commodore Lyora. I have already overstayed my welcome and I must ret…"
  - [UAFBarLingeringEchoesBarExpectationsPart2](UAFBarLingeringEchoesBarExpectationsPart2.md) · `DialogOptionSelected` — ""Well then, Starfarer. You might want to double check if your point defenses are up and re…"
  - [UAFBarLingeringEchoesBarLeaveVIPRoomNoLyoraShip](UAFBarLingeringEchoesBarLeaveVIPRoomNoLyoraShip.md) · `DialogOptionSelected` — "You finish your drink before saying your goodbyes, leaving Lyora alone to enjoy the sunset…"
  - [UAFBarLingeringEchoesBarLeaveVIPRoomHasLyoraShip](UAFBarLingeringEchoesBarLeaveVIPRoomHasLyoraShip.md) · `DialogOptionSelected` — "You finish your drink before saying your goodbyes, leaving Lyora alone to enjoy the sunset…"
- **Lyora's hidden dialog**
  - [UAFBarLingeringEchoesLyoraHiddenDialog](UAFBarLingeringEchoesLyoraHiddenDialog.md) · `UAFLingeringEchoes_LyoraHiddenDialog` — ""Greetings, Starfarer. I see you're sporting yourself a prototype destroyer. The Lyora cla…"
  - [UAFBarLingeringEchoesLyoraHiddenDialogCont](UAFBarLingeringEchoesLyoraHiddenDialogCont.md) · `DialogOptionSelected` — "Before you can get lost in your inner monologue, your executive officer reminds you that y…"
- **Flashpoint Corridor event**
  - [UAFBarLingeringEchoesPreEncounterDialog](UAFBarLingeringEchoesPreEncounterDialog.md) · `UAFLingeringEchoes_AnomalyPreEncounter` — "You receive an incoming transmission from Commodore Lyora. She is requesting to establish …"
  - [UAFBarLingeringEchoesPreEncounterDialogCont](UAFBarLingeringEchoesPreEncounterDialogCont.md) · `DialogOptionSelected` — "After accepting the request, Commodore Lyora appears on your comm screen, clearly unsettle…"
  - [UAFBarLingeringEchoesPreEncounterDialogCont1](UAFBarLingeringEchoesPreEncounterDialogCont1.md) · `DialogOptionSelected` — ""That ship, I recognize it... It's the UAFS Mamiya. But, we've seen her wreck. I have eyes…"
  - [UAFBarLingeringEchoesPreEncounterDialogCont2](UAFBarLingeringEchoesPreEncounterDialogCont2.md) · `DialogOptionSelected` — ""My comms officer just reported a surge of energy coming from the central area of the debr…"
  - [UAFBarLingeringEchoesPreEncounterDialogEnd](UAFBarLingeringEchoesPreEncounterDialogEnd.md) · `DialogOptionSelected` — ""That can't be right. The ship signatures are unique to the UAFS Mamiya and its escorts, a…"
  - [UAFBarLingeringEchoesPostEncounterDialog](UAFBarLingeringEchoesPostEncounterDialog.md) · `UAFLingeringEchoes_AnomalyPostEncounter` — ""Attention, this is the UAFS Omega Lioness of the… *static* ... Squadron. We’ve… *static* …"
- **Lyora fleet destroyed but she won't die**
  - [UAFBarLingeringEchoesPostEncounterDialogAlt](UAFBarLingeringEchoesPostEncounterDialogAlt.md) · `UAFLingeringEchoes_AnomalyPostEncounterAlt` — "Despite their valiant efforts, the squadron suffers significant losses and is forced to re…"
- **Return to New Aurora**
  - [UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetAlive](UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetAlive.md) · `AddBarEvents`
  - [UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetUnalive](UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetUnalive.md) · `AddBarEvents`
  - [UAFBarLingeringEchoesReturnToNewAuroraStart](UAFBarLingeringEchoesReturnToNewAuroraStart.md) · `DialogOptionSelected` — "Vice Admiral Naggy has been waiting to debrief you in person. However, he is not alone as …"
  - [UAFBarLingeringEchoesReturnToNewAuroraStartOptions](UAFBarLingeringEchoesReturnToNewAuroraStartOptions.md) · `DialogOptionSelected` — ""Starfarer. I’d like to introduce you to-" The man in white interrupts Naggy as he raises …"
  - [UAFBarLingeringEchoesReturnToNewAuroraStartOptionA](UAFBarLingeringEchoesReturnToNewAuroraStartOptionA.md) · `DialogOptionSelected` — ""Protocols. That is all you need to know for now," he said with a calm and stoic demeanor.…"
  - [UAFBarLingeringEchoesReturnToNewAuroraStartOptionB](UAFBarLingeringEchoesReturnToNewAuroraStartOptionB.md) · `DialogOptionSelected` — ""We serve the one and only. Her Royal Majesty, The Permaisuri Aeria Charlotte the Third. O…"
  - [UAFBarLingeringEchoesReturnToNewAuroraStartOptionC](UAFBarLingeringEchoesReturnToNewAuroraStartOptionC.md) · `DialogOptionSelected` — "The two in white glare at you with contempt, voiding what warmth they had for you. You gla…"
  - [UAFBarLingeringEchoesReturnToNewAuroraStartOptionD](UAFBarLingeringEchoesReturnToNewAuroraStartOptionD.md) · `DialogOptionSelected` — "You put down the TriPad and slide it over to the stern man first. Crow takes it and carefu…"
  - [UAFBarLingeringEchoesReturnToNewAuroraDebriefConverge](UAFBarLingeringEchoesReturnToNewAuroraDebriefConverge.md) · `DialogOptionSelected` — "Crow's voice was slightly coarse on the ears. "As we suspected, this is yet another isolat…"
  - [UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont](UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont.md) · `DialogOptionSelected` — ""From what we currently have, thanks to the combined efforts of Persephone’s STRACOM and E…"
  - [UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont1](UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont1.md) · `DialogOptionSelected` — "Vice Admiral Naggy raises a question. "Could these entities be some variant of the Remnant…"
  - [UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont2](UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont2.md) · `DialogOptionSelected` — "An uneasy silence keeps the atmosphere cold. Vice Admiral Naggy was the first to break the…"
  - [UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont3](UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont3.md) · `DialogOptionSelected` — ""As you can see, the Federation’s survival may depend on how much we can learn about these…"
  - [UAFBarLingeringEchoesEpilogue](UAFBarLingeringEchoesEpilogue.md) · `DialogOptionSelected` — "As you near your craft, you see someone waiting for you. The Commodore seems to have regai…"
  - [UAFBarLingeringEchoesEpilogueCont](UAFBarLingeringEchoesEpilogueCont.md) · `DialogOptionSelected` — "Remembering herself, she clears her throat. "Anyway, just wanted to say thanks for pulling…"
  - [UAFBarLingeringEchoesEnd](UAFBarLingeringEchoesEnd.md) · `DialogOptionSelected`

### Commented-out rules (disabled, not in the game)

- `#Post encounter dialogs` · trigger `#Lyora Survives`

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$faction.id` | – | [UAFBarLingeringEchoesBarVarA](UAFBarLingeringEchoesBarVarA.md), [UAFBarLingeringEchoesBarVarB](UAFBarLingeringEchoesBarVarB.md) |
| `$faction.rel` | – | [UAFBarLingeringEchoesBarMoreInfoAboutTargetAlt](UAFBarLingeringEchoesBarMoreInfoAboutTargetAlt.md) |
| `$global.UAFKeycardStoreUnlockedNarumi` | – | [UAFBarLingeringEchoesBarVarA](UAFBarLingeringEchoesBarVarA.md), [UAFBarLingeringEchoesBarVarB](UAFBarLingeringEchoesBarVarB.md) |
| `$global.UAFLingeringEchoesFireLyoraHiddenDialog` | [UAFBarLingeringEchoesLyoraHiddenDialogCont](UAFBarLingeringEchoesLyoraHiddenDialogCont.md) | [UAFBarLingeringEchoesLyoraHiddenDialog](UAFBarLingeringEchoesLyoraHiddenDialog.md) |
| `$global.UAFLingeringEchoesFirePostMimicEncounterDialogActivated` | [UAFBarLingeringEchoesPostEncounterDialog](UAFBarLingeringEchoesPostEncounterDialog.md), [UAFBarLingeringEchoesPostEncounterDialogAlt](UAFBarLingeringEchoesPostEncounterDialogAlt.md) | [UAFBarLingeringEchoesPostEncounterDialog](UAFBarLingeringEchoesPostEncounterDialog.md), [UAFBarLingeringEchoesPostEncounterDialogAlt](UAFBarLingeringEchoesPostEncounterDialogAlt.md) |
| `$global.UAFLingeringEchoesFirePreMimicEncounterDialogActivated` | [UAFBarLingeringEchoesPreEncounterDialogEnd](UAFBarLingeringEchoesPreEncounterDialogEnd.md) | [UAFBarLingeringEchoesPreEncounterDialog](UAFBarLingeringEchoesPreEncounterDialog.md) |
| `$global.UAFLingeringEchoesLyoraReachedNewAuroraSafely` | – | [UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetAlive](UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetAlive.md) |
| `$global.UAFLingeringEchoesMissionCompleted` | [UAFBarLingeringEchoesEpilogue](UAFBarLingeringEchoesEpilogue.md) | [UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetAlive](UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetAlive.md), [UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetUnalive](UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetUnalive.md) |
| `$global.UAFLingeringEchoesMissionIntroduction` | [UAFBarLingeringEchoesBarLeaveVIPRoomHasLyoraShip](UAFBarLingeringEchoesBarLeaveVIPRoomHasLyoraShip.md), [UAFBarLingeringEchoesBarLeaveVIPRoomNoLyoraShip](UAFBarLingeringEchoesBarLeaveVIPRoomNoLyoraShip.md) | [UAFBarLingeringEchoesBarVarA](UAFBarLingeringEchoesBarVarA.md), [UAFBarLingeringEchoesBarVarB](UAFBarLingeringEchoesBarVarB.md) |
| `$global.UAFLingeringEchoesPart1RouteAEnd` | – | [UAFBarLingeringEchoesBarVarA](UAFBarLingeringEchoesBarVarA.md), [UAFBarLingeringEchoesBarVarB](UAFBarLingeringEchoesBarVarB.md) |
| `$global.UAFLingeringEchoesPart1RouteBEnd` | – | [UAFBarLingeringEchoesBarVarA](UAFBarLingeringEchoesBarVarA.md), [UAFBarLingeringEchoesBarVarB](UAFBarLingeringEchoesBarVarB.md) |
| `$global.UAFLingeringEchoesRunnedOutOfTime` | – | [UAFBarLingeringEchoesBarVarB](UAFBarLingeringEchoesBarVarB.md) |
| `$global.UAFLingeringEchoesStartNotif` | – | [UAFBarLingeringEchoesBarVarA](UAFBarLingeringEchoesBarVarA.md), [UAFBarLingeringEchoesBarVarB](UAFBarLingeringEchoesBarVarB.md) |
| `$global.UAFLingeringEchoesTriggerLyoraHiddenDialog` | [UAFBarLingeringEchoesBarLeaveVIPRoomHasLyoraShip](UAFBarLingeringEchoesBarLeaveVIPRoomHasLyoraShip.md) | – |
| `$global.UAFLingeringEchoes_LyoraFleetAlive` | – | [UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetAlive](UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetAlive.md), [UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetUnalive](UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetUnalive.md) |
| `$global.UAFLingeringEchoes_ReturnToNewAurora` | [UAFBarLingeringEchoesPostEncounterDialog](UAFBarLingeringEchoesPostEncounterDialog.md), [UAFBarLingeringEchoesPostEncounterDialogAlt](UAFBarLingeringEchoesPostEncounterDialogAlt.md) | [UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetAlive](UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetAlive.md), [UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetUnalive](UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetUnalive.md) |
| `$market.id` | – | [UAFBarLingeringEchoesBarVarA](UAFBarLingeringEchoesBarVarA.md), [UAFBarLingeringEchoesBarVarB](UAFBarLingeringEchoesBarVarB.md), [UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetAlive](UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetAlive.md), [UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetUnalive](UAFBarLingeringEchoesReturnToNewAuroraLyoraFleetUnalive.md) |
