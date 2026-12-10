# Mysterious Kitten (cat chase minigame)

_[All quest lines](../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

### Chart 1: Kitten Business … Left Path

_Node names drop the shared prefix `UAFMysterious` (so `UAFMysteriousXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["UAFNiaFirstGreeting"]
  n1["UAFPlayerSawKitten"]
  n2["UAFPlayerSawKittenAgain"]
  n3["UAFNiaAskedAboutKitten"]
  n4["UAFNiaAskedAboutKittenAgain"]
  n5["UAFDefaultNiaGreeting"]
  n6["UAFDefaultNiaGreetingFriendly"]
  n7["UAFDefaultNiaGreetingCooperative"]
  n8["UAFDefaultNiaShutOff"]
  n9["Kitten"]
  n10["KittenSeen"]
  n11["KittenApproach"]
  n12["KittenChaseIt"]
  n13["KittenChaseOutside"]
  n14["KittenChaseBarOutside"]
  n15["KittenChaseBarOutsideAlt"]
  n16["KittenChaseContinue"]
  n17["KittenChaseBack"]
  n18["KittenChaseLeftArea"]
  n19["KittenChaseLeftAreaDeadEndPath"]
  n20["KittenChaseLeftAreaDeadEndPathDead"]
  n21["KittenChaseLeftAreaAnotherFork"]
  n22["KittenChaseLeftArea1"]
  n23["KittenChaseLeftArea2"]
  n24["KittenChaseLeftArea3"]
  n25["KittenChaseLeftArea4"]
  n26["KittenChaseLeftArea5RightPathway"]
  n27["KittenChaseLeftArea5RightPathwayDeadEnd"]
  n28["KittenChaseLeftArea5RightPathwayDeadEndAlt"]
  n29["KittenChaseLeftArea5RightPathwayDeadEndAltCont"]
  n30["KittenChaseLeftArea5RightPathwayDeadEndAltCont1"]
  n31["KittenChaseLeftArea5RightPathwayDeadEndAltCont2"]
  s0(["▶ Trigger: PickGreeting"])
  s0 --> n0
  s1(["▶ Trigger: PopulateOptions"])
  s1 --> n1
  s1 --> n2
  s0 --> n5
  s0 --> n6
  s0 --> n7
  s0 --> n8
  s2(["▶ Trigger: AddBarEvents"])
  s2 --> n9
  s1 --> n13
  n1 -->|"#quot;Is that what I think it is?!#quot;"| n3
  n2 -->|"#quot;I can see her being adventurous again..#quot;"| n4
  n9 -->|"Approach the shadowy silhouette"| n10
  n10 -->|"Attempt to capture it"| n11
  n11 -->|"#quot;Not so fast!#quot;"| n12
  n13 -->|"Chase the kitten (if !$player.uaf_cat_first_encounter_start)"| n14
  n13 -->|"Chase the kitten (if $player.uaf_cat_first_encounter_start)"| n15
  n14 -->|"Continue chasing the kitten"| n16
  n14 -->|"Go back"| n17
  n15 -->|"Continue chasing the kitten"| n16
  n15 -->|"Go back"| n17
  n16 -->|"Left Path"| n18
  x0>"↗ KittenChaseMiddleAreaPath<br/>(chart 2)"]
  n16 -->|"Middle Path"| x0
  x1>"↗ KittenChaseRightAreaStart<br/>(chart 3)"]
  n16 -->|"Right Path"| x1
  n16 -->|"Back"| n17
  n18 -->|"Left Path"| n19
  n18 -->|"Upward Path"| n21
  n18 -->|"Downward path (Return to start)"| n16
  n19 -->|"Move leftward"| n20
  n19 -->|"Move rightward"| n18
  n20 -->|"Return to previous path"| n19
  n21 -->|"Left Upward Path"| n24
  n21 -->|"Upward Path"| n22
  n21 -->|"Downward Path"| n18
  n22 -->|"Keep walking forward"| n23
  n22 -->|"Move downward"| n21
  n23 -->|"Return to previous path"| n22
  n24 -->|"Proceed forward"| n25
  n24 -->|"Proceed downward"| n21
  x2>"↗ KittenChaseLeftArea5<br/>(chart 2)"]
  n25 -->|"Left Path"| x2
  n25 -->|"Right Path"| n26
  n25 -->|"Move downward"| n24
  n26 -->|"Leftward Path"| n25
  n26 -->|"Rightward Path"| n27
  n26 -->|"Rightward Path (if UAFVN Random 30 100; !$player.UAFCatMinigameWingPerseEncounter)"| n28
  n27 -->|"Go back"| n26
  n28 -->|"#quot;!!!#quot;"| n29
  n29 -->|"#quot;Huh? What!?#quot;"| n30
  n30 -->|"Run and don't look back"| n31
  n31 -->|"Keep running"| n26
  h0{{"↺ FireAll PopulateOptions"}}
  n0 -.-> h0
  n3 -.-> h0
  n4 -.-> h0
  n5 -.-> h0
  n6 -.-> h0
  n7 -.-> h0
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class n17 endNode
  class s0,s1,s2 startNode
```

### Chart 2: BP Heap … Middle Path

_Node names drop the shared prefix `UAFMysteriousKittenChase` (so `UAFMysteriousKittenChaseXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["LeftArea5"]
  n1["LeftArea6"]
  n2["UAFCatMinigameBPDisableifNeeded2SP"]
  n3["UAFCatMinigameBPDisableifNeeded3SP"]
  n4["LeftArea6WingBPAcquireA"]
  n5["LeftArea6WingBPAcquireB"]
  n6["LeftArea6WingBPAcquireBPickup"]
  n7["LeftArea6WingBPAcquireC"]
  n8["LeftArea6WingBPAcquireCPickup"]
  n9["LeftArea6aWingAcquired"]
  n10["MiddleAreaPath"]
  n11["MiddleAreaPathDeadEnd"]
  n12["MiddleAreaPathDeadEndAlt"]
  n13["MiddleAreaPathDeadEndAltCont"]
  n14["MiddleAreaPathDeadEndAltCont1"]
  n15["MiddleAreaPathDeadEndAltCont2"]
  n16["MiddleAreaPathDeadEndAltCont3"]
  s0(["▶ Trigger: UAFCatMinigameBPOptionBDisable"])
  s0 --> n2
  s1(["▶ Trigger: UAFCatMinigameBPOptionCDisable"])
  s1 --> n3
  n0 -->|"Left Path (if !$player.UAFCatMinigameWingBPAcquire)"| n1
  n0 -->|"Left Path (if $player.UAFCatMinigameWingBPAcquire)"| n9
  x0>"↗ LeftArea4<br/>(chart 1)"]
  n0 -->|"Right Path"| x0
  n1 -->|"Investigate the pile of rubbish"| n4
  n1 -->|"Contact somebody for help (Consumes 2 SP)"| n5
  n1 -->|"Open a can of seafood paste and hope to lure it out (Consumes 3 SP)"| n7
  n1 -->|"Go back"| n0
  n4 -->|"Go back"| n0
  n5 -->|"Continue"| n6
  n6 -->|"Go back"| n0
  n7 -->|"Take a closer look and pick it up"| n8
  n8 -->|"Go back"| n0
  n9 -->|"Go back"| n0
  n10 -->|"Move upward"| n11
  n10 -->|"Move upward (if UAFVN Random 20 100; !$player.UAFCatMinigameWingSophiaEncounter)"| n12
  x1>"↗ Continue<br/>(chart 1)"]
  n10 -->|"Move downward (Return to start)"| x1
  n11 -->|"Go back"| n10
  n12 -->|"#quot;Who are you? Why do you know my name!?#quot;"| n13
  n13 -->|"#quot;Subject? 621? Huh?#quot;"| n14
  n14 -->|"Observe her carefully"| n15
  n15 -->|"Run and don't look back"| n16
  n16 -->|"Keep running"| n10
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class s0,s1 startNode
```

### Chart 3: Right Path

_Node names drop the shared prefix `UAFMysteriousKittenChase` (so `UAFMysteriousKittenChaseXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["RightAreaStart"]
  n1["RightAreaStartUpwardPath"]
  n2["RightAreaStartUpwardPathDeadEnd"]
  n3["RightAreaStartUpwardPathDeadEndAlt"]
  n4["RightAreaStartUpwardPathDeadEndAltCont"]
  n5["RightAreaStartUpwardPathDeadEndAltCont1"]
  n6["RightAreaStartUpwardPathDeadEndAltCont2a"]
  n7["RightAreaStartUpwardPathDeadEndAltCont2b"]
  n8["RightAreaStartUpwardPathDeadEndAltCont2c"]
  n9["RightAreaStartUpwardPathDeadEndAltCont3"]
  n10["RightAreaARightFork"]
  n11["RightAreaARightForkDownward"]
  n12["RightAreaARightForkDownwardIntersection"]
  n13["RightAreaARightForkDownwardRightPathway"]
  n14["RightAreaARightForkDownwardRightPathwayDeadEnd"]
  n15["RightAreaARightForkDownwardRightPathwayDeadEndLogAcquire"]
  n16["RightAreaARightForkDownwardRightPathwayDeadEndLogAcquired"]
  n17["BeginAreaA2UpwardPath"]
  n18["BeginAreaA2UpwardPathwayIntersection"]
  n19["BeginAreaA2UpwardPathwayIntersectionRight"]
  n20["BeginAreaA2UpwardPathwayIntersectionRightUpwardEnd"]
  n21["EndStart"]
  n22["EndStartBuilding"]
  n23["EndStartBuildingNia"]
  n24["EndStartBuildingNiaAsk"]
  n25["EndStartBuildingNiaAskReply"]
  n26["EndStartBuildingNiaAskCont1"]
  n27["EndStartBuildingNiaAskCont2"]
  n28["EndStartBuildingNiaAskCont3"]
  n29["EndStartBuildingNiaAskCont4"]
  n30["EndStartBuildingNiaAskCont5"]
  n31["EndStartBuildingNiaAskCont6"]
  n32["EndStartBuildingNiaAskCont7"]
  n33["EndStartBuildingNiaAskCont7ALTEnding"]
  n34["EndStartBuildingNiaAskCont7ALTEndingCont"]
  n35["EndStartBuildingNiaAskCont7ALTEndingCont1"]
  n36["EndStartBuildingNiaAskCont8"]
  n37["EndStartBuildingNiaAskContEnd"]
  n0 -->|"Upward Path"| n1
  n0 -->|"Right Path"| n10
  x0>"↗ Continue<br/>(chart 1)"]
  n0 -->|"Downward path (Return to start)"| x0
  n1 -->|"Upward Path"| n2
  n1 -->|"Upward Path (if UAFVN Random 30 100; $player.UAFCatMinigameWingSolvPosterAcquire; !$playe…"| n3
  n1 -->|"Downward Path"| n0
  n2 -->|"Go back"| n1
  n3 -->|"Turn around slowly"| n4
  n4 -->|"#quot;Huh?#quot;"| n5
  n5 -->|"#quot;Yes, I did saw it and I am loving every part of it!#quot;"| n6
  n5 -->|"#quot;You mean your weight on the weighing scale?#quot;"| n7
  n5 -->|"#quot;Ligma.#quot;"| n8
  n6 -->|"Dodge and escape!"| n9
  n7 -->|"Dodge and escape!"| n9
  n8 -->|"Dodge and escape!"| n9
  n9 -->|"Keep running"| n1
  n10 -->|"Upward Path"| n17
  n10 -->|"Left Path"| n0
  n10 -->|"Downward Path"| n11
  n11 -->|"Upward Path"| n10
  n11 -->|"Downward Path"| n12
  n12 -->|"Upward Path"| n11
  n12 -->|"Right Path"| n13
  n13 -->|"Left Path"| n12
  n13 -->|"Right Path (if !$player.UAFCatMinigameWingSolvPosterAcquire)"| n14
  n13 -->|"Right Path (if $player.UAFCatMinigameWingSolvPosterAcquire)"| n16
  n14 -->|"Pick up the tattered poster"| n15
  n14 -->|"Go back"| n13
  n15 -->|"Go back"| n13
  n16 -->|"Go back"| n13
  n17 -->|"Upward Path"| n18
  n17 -->|"Downward Path"| n10
  n18 -->|"Right Path"| n19
  n18 -->|"Downward Path"| n17
  n19 -->|"Upward Path"| n20
  n19 -->|"Left Path"| n18
  n20 -->|"Attempt to catch it"| n21
  n20 -->|"Go back (Return to previous path)"| n19
  n21 -->|"Walk up towards the structure"| n22
  n22 -->|"#quot;...Nia Aurora?#quot;"| n23
  n23 -->|"Explain that you are chasing a kitten"| n24
  n24 -->|"#quot;I guess so... but what is this place?#quot;"| n25
  n25 -->|"#quot;A strikecraft?#quot;"| n26
  n26 -->|"Continue"| n27
  n27 -->|"#quot;The Lynx? What happened here?#quot;"| n28
  n28 -->|"#quot;That sounds troublesome.#quot;"| n29
  n29 -->|"Open the file"| n30
  n30 -->|"#quot;Okay then, what can I do to help?#quot;"| n31
  n31 -->|"#quot;Understood, I can pretty much do that.#quot; (if !$player.UAFCatMinigameWingBPAcquireLynxBP)"| n32
  n31 -->|"#quot;Understood, I can pretty much do that.#quot; (if $player.UAFCatMinigameWingBPAcquireLynxBP)"| n33
  n32 -->|"Continue"| n36
  n33 -->|"Tell Nia about the strange blueprint"| n34
  n34 -->|"#quot;Very generous of you. I'll take good care of it.#quot;"| n35
  n35 -->|"#quot;Don't worry, I won't.#quot;"| n36
  n36 -->|"Leave"| n37
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class n37 endNode
```


## Events

- **Kitten Business**
  - [UAFNiaFirstGreeting](UAFNiaFirstGreeting.md) · `PickGreeting`
  - [UAFPlayerSawKitten](UAFPlayerSawKitten.md) · `PopulateOptions`
  - [UAFPlayerSawKittenAgain](UAFPlayerSawKittenAgain.md) · `PopulateOptions`
  - [UAFNiaAskedAboutKitten](UAFNiaAskedAboutKitten.md) · `DialogOptionSelected`
  - [UAFNiaAskedAboutKittenAgain](UAFNiaAskedAboutKittenAgain.md) · `DialogOptionSelected`
  - [UAFDefaultNiaGreeting](UAFDefaultNiaGreeting.md) · `PickGreeting` — ""Well, speak." The woman with a tied-up white hair appears shortly after you insert your q…"
  - [UAFDefaultNiaGreetingFriendly](UAFDefaultNiaGreetingFriendly.md) · `PickGreeting` — ""Speak." The woman with a tied-up white hair says in strict manner, appearing to not looki…"
  - [UAFDefaultNiaGreetingCooperative](UAFDefaultNiaGreetingCooperative.md) · `PickGreeting` — "You wait for a moment after you submitted the queue ticket, a brief static appears in the …"
  - [UAFDefaultNiaShutOff](UAFDefaultNiaShutOff.md) · `PickGreeting` — "Your queue ticket to direct line with administrator was rejected. OR Securities came into …"
- **Are you kitten me?**
  - [UAFMysteriousKitten](UAFMysteriousKitten.md) · `AddBarEvents` — "Mysterious silhouette appears among the pipelines, it seems small yet feels dangerous, as …"
  - [UAFMysteriousKittenSeen](UAFMysteriousKittenSeen.md) · `DialogOptionSelected` — "It quickly jumps away, faster than anything you have ever witnessed. You are now left wond…"
  - [UAFMysteriousKittenApproach](UAFMysteriousKittenApproach.md) · `DialogOptionSelected` — "As you approach the kitten, it scurries away like a bolt of lightning. You decided to play…"
  - [UAFMysteriousKittenChaseIt](UAFMysteriousKittenChaseIt.md) · `DialogOptionSelected` — "The little furball exits via the back of the bar. It is now aware that you are after it.…"
- _SetShortcut sampleMoveUp "VK_KP_UP" VK_UP
#SetShortcut sampleMoveDown "VK_KP_DOWN" VK_DOWN
#SetShortcut sampleMoveLeft "VK_KP_LEFT" VK_LEFT
#SetShortcut sampleMoveRight "VK_KP_RIGHT" VK_RIGHT_
- **Begin**
  - [UAFMysteriousKittenChaseOutside](UAFMysteriousKittenChaseOutside.md) · `PopulateOptions`
  - [UAFMysteriousKittenChaseBarOutside](UAFMysteriousKittenChaseBarOutside.md) · `DialogOptionSelected` — "With your nimbleness, you catch up to the kitten. However, it's not giving you any time to…"
  - [UAFMysteriousKittenChaseBarOutsideAlt](UAFMysteriousKittenChaseBarOutsideAlt.md) · `DialogOptionSelected` — "You returned to the back alley and the cat is nowhere to be seen.…"
  - [UAFMysteriousKittenChaseContinue](UAFMysteriousKittenChaseContinue.md) · `DialogOptionSelected` — "You lost sight of the kitten. There are three paths before you. Which way you will go?…"
  - [UAFMysteriousKittenChaseBack](UAFMysteriousKittenChaseBack.md) · `DialogOptionSelected`
- **Left Path**
  - [UAFMysteriousKittenChaseLeftArea](UAFMysteriousKittenChaseLeftArea.md) · `DialogOptionSelected` — "The kitten is nowhere to be found.…"
  - [UAFMysteriousKittenChaseLeftAreaDeadEndPath](UAFMysteriousKittenChaseLeftAreaDeadEndPath.md) · `DialogOptionSelected` — "You continue trudging this path.…"
  - [UAFMysteriousKittenChaseLeftAreaDeadEndPathDead](UAFMysteriousKittenChaseLeftAreaDeadEndPathDead.md) · `DialogOptionSelected` — "It's a dead end.…"
  - [UAFMysteriousKittenChaseLeftAreaAnotherFork](UAFMysteriousKittenChaseLeftAreaAnotherFork.md) · `DialogOptionSelected` — "The kitten is nowhere to be found.…"
  - [UAFMysteriousKittenChaseLeftArea1](UAFMysteriousKittenChaseLeftArea1.md) · `DialogOptionSelected` — "You continue trudging this path.…"
  - [UAFMysteriousKittenChaseLeftArea2](UAFMysteriousKittenChaseLeftArea2.md) · `DialogOptionSelected` — "It's a dead end.…"
  - [UAFMysteriousKittenChaseLeftArea3](UAFMysteriousKittenChaseLeftArea3.md) · `DialogOptionSelected` — "You continue trudging this passageway.…"
  - [UAFMysteriousKittenChaseLeftArea4](UAFMysteriousKittenChaseLeftArea4.md) · `DialogOptionSelected` — "There are two pathways here, left and right.…"
  - [UAFMysteriousKittenChaseLeftArea5RightPathway](UAFMysteriousKittenChaseLeftArea5RightPathway.md) · `DialogOptionSelected` — "You continue trudging this passageway.…"
  - [UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEnd](UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEnd.md) · `DialogOptionSelected` — "It's a dead end.…"
  - [UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAlt](UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAlt.md) · `DialogOptionSelected` — "It's a dead end but something is written on the wall. It says... [The chances of you getti…"
  - [UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont](UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont.md) · `DialogOptionSelected` — "Standing before you is a sharply dressed woman in military garb. Her lavender hair Her wor…"
  - [UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont1](UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont1.md) · `DialogOptionSelected` — ""It is theorized that it takes 28 stab wounds to kill someone in record time. Would you li…"
  - [UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont2](UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont2.md) · `DialogOptionSelected` — "With all of your might and heightened sense of self-preservation, you run away from her wi…"
- **BP Heap**
  - [UAFMysteriousKittenChaseLeftArea5](UAFMysteriousKittenChaseLeftArea5.md) · `DialogOptionSelected` — "You continue trudging this passageway.…"
  - [UAFMysteriousKittenChaseLeftArea6](UAFMysteriousKittenChaseLeftArea6.md) · `DialogOptionSelected` — "You find yourself at a dead end. However, you see a pile of electronics. Looking at it, yo…"
  - [UAFCatMinigameBPDisableifNeeded2SP](UAFCatMinigameBPDisableifNeeded2SP.md) · `UAFCatMinigameBPOptionBDisable`
  - [UAFCatMinigameBPDisableifNeeded3SP](UAFCatMinigameBPDisableifNeeded3SP.md) · `UAFCatMinigameBPOptionCDisable`
  - [UAFMysteriousKittenChaseLeftArea6WingBPAcquireA](UAFMysteriousKittenChaseLeftArea6WingBPAcquireA.md) · `DialogOptionSelected` — "Curious, you rummage through the pile only to discover that there is a functional blueprin…"
  - [UAFMysteriousKittenChaseLeftArea6WingBPAcquireB](UAFMysteriousKittenChaseLeftArea6WingBPAcquireB.md) · `DialogOptionSelected` — "Curious, you rummage through the pile only to discover that there's a data storage device.…"
  - [UAFMysteriousKittenChaseLeftArea6WingBPAcquireBPickup](UAFMysteriousKittenChaseLeftArea6WingBPAcquireBPickup.md) · `DialogOptionSelected` — "A few minutes later, they successfully gain access and extract the protected file. "It's d…"
  - [UAFMysteriousKittenChaseLeftArea6WingBPAcquireC](UAFMysteriousKittenChaseLeftArea6WingBPAcquireC.md) · `DialogOptionSelected` — "After placing the opened can of seafood paste on the ground, you hide behind stacks of box…"
  - [UAFMysteriousKittenChaseLeftArea6WingBPAcquireCPickup](UAFMysteriousKittenChaseLeftArea6WingBPAcquireCPickup.md) · `DialogOptionSelected` — "You pick up the object and give it a thorough inspection. It turns out to be a blueprint o…"
  - [UAFMysteriousKittenChaseLeftArea6aWingAcquired](UAFMysteriousKittenChaseLeftArea6aWingAcquired.md) · `DialogOptionSelected` — "It's a dead end. Nope, there's only trash here.…"
- **Middle Path**
  - [UAFMysteriousKittenChaseMiddleAreaPath](UAFMysteriousKittenChaseMiddleAreaPath.md) · `DialogOptionSelected` — "You continue trudging this path.…"
  - [UAFMysteriousKittenChaseMiddleAreaPathDeadEnd](UAFMysteriousKittenChaseMiddleAreaPathDeadEnd.md) · `DialogOptionSelected` — "It's a dead end.…"
  - [UAFMysteriousKittenChaseMiddleAreaPathDeadEndAlt](UAFMysteriousKittenChaseMiddleAreaPathDeadEndAlt.md) · `DialogOptionSelected` — "It's a dead end. But something isn't right. It's eerily quiet. You are now fully aware tha…"
  - [UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont](UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont.md) · `DialogOptionSelected` — "She continues walking towards you and stops. The strange woman holds a... notebook? Wait, …"
  - [UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont1](UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont1.md) · `DialogOptionSelected` — ""I-I understand if you are confused but I've been dying to meet you in person. I'm Sophia!…"
  - [UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont2](UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont2.md) · `DialogOptionSelected` — "She picks it up, however, she fumbles and thus drops more tools from her pocket. "Oops, my…"
  - [UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont3](UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont3.md) · `DialogOptionSelected` — "Only a fool would not take this opportunity to escape from such a dangerous person. Withou…"
- **Right Path**
  - [UAFMysteriousKittenChaseRightAreaStart](UAFMysteriousKittenChaseRightAreaStart.md) · `DialogOptionSelected` — "The kitten is nowhere to be found.…"
  - [UAFMysteriousKittenChaseRightAreaStartUpwardPath](UAFMysteriousKittenChaseRightAreaStartUpwardPath.md) · `DialogOptionSelected` — "You continue trudging this path.…"
  - [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEnd](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEnd.md) · `DialogOptionSelected` — "It's a dead end.…"
  - [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAlt](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAlt.md) · `DialogOptionSelected` — "It's a dead end. But suddenly, you feel a presence behind you. You turn around to confirm …"
  - [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont.md) · `DialogOptionSelected` — "What you see is a woman in military uniform adorned with multitudes of medals. One glance …"
  - [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont1](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont1.md) · `DialogOptionSelected` — ""Don't HUH me! I know what you did!" You have no idea who she is and what she's talking ab…"
  - [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2a](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2a.md) · `DialogOptionSelected` — ""You... bastard! That's it!" She quickly pulls out a pistol from her coat and aims it at y…"
  - [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2b](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2b.md) · `DialogOptionSelected` — ""Wha-!? Those numbers are a lie! You hear me!? A LIE!" She quickly pulls out a pistol from…"
  - [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2c](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2c.md) · `DialogOptionSelected` — ""Ligma what? I have enough of your nonsense!" She quickly pulls out a pistol from her coat…"
  - [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont3](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont3.md) · `DialogOptionSelected` — "The shot has been fired. Luckily for you. You manage to dodge the point blank shot. The ag…"
  - [UAFMysteriousKittenChaseRightAreaARightFork](UAFMysteriousKittenChaseRightAreaARightFork.md) · `DialogOptionSelected` — "The kitten is nowhere to be found.…"
  - [UAFMysteriousKittenChaseRightAreaARightForkDownward](UAFMysteriousKittenChaseRightAreaARightForkDownward.md) · `DialogOptionSelected` — "You continue trudging this path.…"
  - [UAFMysteriousKittenChaseRightAreaARightForkDownwardIntersection](UAFMysteriousKittenChaseRightAreaARightForkDownwardIntersection.md) · `DialogOptionSelected` — "The path continues.…"
  - [UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathway](UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathway.md) · `DialogOptionSelected` — "You continue trudging this path.…"
  - [UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEnd](UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEnd.md) · `DialogOptionSelected` — "It appears that you've met a dead end. After looking around, a peculiar worn-out poster pi…"
  - [UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEndLogAcquire](UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEndLogAcquire.md) · `DialogOptionSelected` — "Upon closer inspection, while tattered, the quality of the poster is still clear enough to…"
  - [UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEndLogAcquired](UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEndLogAcquired.md) · `DialogOptionSelected` — "It's a dead end. There's nothing of value left here for you.…"
  - [UAFMysteriousKittenChaseBeginAreaA2UpwardPath](UAFMysteriousKittenChaseBeginAreaA2UpwardPath.md) · `DialogOptionSelected` — "You continue trudging this path.…"
  - [UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersection](UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersection.md) · `DialogOptionSelected` — "You continue trudging this path.…"
  - [UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRight](UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRight.md) · `DialogOptionSelected` — "You continue trudging this path. There are left and upward paths.…"
  - [UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRightUpwardEnd](UAFMysteriousKittenChaseBeginAreaA2UpwardPathwayIntersectionRightUpwardEnd.md) · `DialogOptionSelected` — "Finally, after traversing the maze-like alleyway, you spot the elusive creature. Fortunate…"
  - [UAFMysteriousKittenChaseEndStart](UAFMysteriousKittenChaseEndStart.md) · `DialogOptionSelected` — "You carefully approach the kitten, you begin to tip-toe so as not to alert the little crea…"
  - [UAFMysteriousKittenChaseEndStartBuilding](UAFMysteriousKittenChaseEndStartBuilding.md) · `DialogOptionSelected` — "As you approach the structure, you notice that you aren't alone. You see a woman looking u…"
  - [UAFMysteriousKittenChaseEndStartBuildingNia](UAFMysteriousKittenChaseEndStartBuildingNia.md) · `DialogOptionSelected` — "She looks in your direction after hearing your voice. She gives you a complicated expressi…"
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAsk](UAFMysteriousKittenChaseEndStartBuildingNiaAsk.md) · `DialogOptionSelected` — "Nia Aurora smiles, amused at the idea of you ending up here because of a kitten. "My, that…"
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAskReply](UAFMysteriousKittenChaseEndStartBuildingNiaAskReply.md) · `DialogOptionSelected` — "Nia looks up at the structure again and answers your question. "Hmm... I suppose you're tr…"
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont1](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont1.md) · `DialogOptionSelected` — ""Yes, a strikecraft. It would be better if you see it for yourself. Come with me." You fol…"
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont2](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont2.md) · `DialogOptionSelected` — "The lights automatically light up one by one as you walk through the corridors. The interi…"
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont3](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont3.md) · `DialogOptionSelected` — ""During my days in the Auroran R&D division, my research team came up with the idea for a …"
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont4](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont4.md) · `DialogOptionSelected` — "Nia sighs bitterly. "Indeed. Her weapon systems are complete, but her most crucial part is…"
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont5](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont5.md) · `DialogOptionSelected` — ""Her modular weapon systems are already functional except for the subsystems." Nia ponders…"
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont6](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont6.md) · `DialogOptionSelected` — ""I'm so glad that you are willing to help. Well then, what you must do is quite simple. Yo…"
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7.md) · `DialogOptionSelected` — ""Wonderful! I'll make the arrangements so she can join your fleet. It won't take long. Cap…"
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7ALTEnding](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7ALTEnding.md) · `DialogOptionSelected` — ""Wonderful! I'll make the arrangements so she can join your fleet. It won't take long. Cap…"
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7ALTEndingCont](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7ALTEndingCont.md) · `DialogOptionSelected` — "Nia giggles in response. "I see. To think you would find this blueprint in the trash heap …"
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7ALTEndingCont1](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7ALTEndingCont1.md) · `DialogOptionSelected` — ""Indeed, you will. The Lynx is important to me so do your best. Additionally, the file tra…"
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont8](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont8.md) · `DialogOptionSelected` — "You chat with Nia for another hour, further discussing the Lynx as well as Nia's past hist…"
  - [UAFMysteriousKittenChaseEndStartBuildingNiaAskContEnd](UAFMysteriousKittenChaseEndStartBuildingNiaAskContEnd.md) · `DialogOptionSelected`
- _Shitpost ver._

### Commented-out rules (disabled, not in the game)

- `#UAFMysteriousKitten` · trigger `AddBarEvents`
- `#UAFMysteriousKittenSeen` · trigger `DialogOptionSelected`
- `#UAFMysteriousKittenEncounter` · trigger `AddBarEvents`
- `#UAFMysteriousKittenChaseBar` · trigger `DialogOptionSelected`
- `#UAFMysteriousKittenReturnToBar` · trigger `DialogOptionSelected`
- `#UAFMysteriousKittenChaseLeftAreaDeadEndPathDeadAlt` · trigger `DialogOptionSelected`
- `#UAFMysteriousKittenChaseLeftAreaDeadEndPathDeadAltCont` · trigger `DialogOptionSelected`
- `#UAFMysteriousKittenChaseEndStartBuildingNia` · trigger `DialogOptionSelected`
- `#UAFMysteriousKittenChaseEndStartBuildingNiaAsk` · trigger `DialogOptionSelected`
- `#UAFMysteriousKittenChaseEndStartBuildingNiaAskShot` · trigger `DialogOptionSelected`
- `#UAFMysteriousKittenChaseEndStartBuildingNiaAskDemoEnd` · trigger `DialogOptionSelected`

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$entity.isHostile` | – | [UAFDefaultNiaShutOff](UAFDefaultNiaShutOff.md) |
| `$global.UAFNiaLynxQuestTrigger` | – | [UAFMysteriousKitten](UAFMysteriousKitten.md) |
| `$global.UAFProjectLynxMissionFindTheCat` | [UAFMysteriousKittenChaseIt](UAFMysteriousKittenChaseIt.md) | – |
| `$global.uaf_kitten_problem` | [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont8](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont8.md) | [UAFMysteriousKitten](UAFMysteriousKitten.md), [UAFMysteriousKittenApproach](UAFMysteriousKittenApproach.md), [UAFMysteriousKittenChaseOutside](UAFMysteriousKittenChaseOutside.md) |
| `$hasAsked` | [UAFPlayerSawKitten](UAFPlayerSawKitten.md), [UAFPlayerSawKittenAgain](UAFPlayerSawKittenAgain.md) | [UAFPlayerSawKitten](UAFPlayerSawKitten.md), [UAFPlayerSawKittenAgain](UAFPlayerSawKittenAgain.md) |
| `$market.id` | – | [UAFMysteriousKitten](UAFMysteriousKitten.md), [UAFMysteriousKittenChaseOutside](UAFMysteriousKittenChaseOutside.md) |
| `$niaContact` | [UAFNiaAskedAboutKitten](UAFNiaAskedAboutKitten.md) | – |
| `$player.UAFCatMinigameWingBPAcquire` | [UAFMysteriousKittenChaseLeftArea6WingBPAcquireA](UAFMysteriousKittenChaseLeftArea6WingBPAcquireA.md), [UAFMysteriousKittenChaseLeftArea6WingBPAcquireBPickup](UAFMysteriousKittenChaseLeftArea6WingBPAcquireBPickup.md), [UAFMysteriousKittenChaseLeftArea6WingBPAcquireCPickup](UAFMysteriousKittenChaseLeftArea6WingBPAcquireCPickup.md) | [UAFMysteriousKittenChaseLeftArea6](UAFMysteriousKittenChaseLeftArea6.md), [UAFMysteriousKittenChaseLeftArea6aWingAcquired](UAFMysteriousKittenChaseLeftArea6aWingAcquired.md) |
| `$player.UAFCatMinigameWingBPAcquireLynxBP` | [UAFMysteriousKittenChaseLeftArea6WingBPAcquireCPickup](UAFMysteriousKittenChaseLeftArea6WingBPAcquireCPickup.md) | [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7.md), [UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7ALTEnding](UAFMysteriousKittenChaseEndStartBuildingNiaAskCont7ALTEnding.md) |
| `$player.UAFCatMinigameWingPerseEncounter` | [UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont1](UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAltCont1.md) | [UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAlt](UAFMysteriousKittenChaseLeftArea5RightPathwayDeadEndAlt.md) |
| `$player.UAFCatMinigameWingSolvEncounter` | [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2a](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2a.md), [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2b](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2b.md), [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2c](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAltCont2c.md) | [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAlt](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAlt.md) |
| `$player.UAFCatMinigameWingSolvPosterAcquire` | [UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEndLogAcquire](UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEndLogAcquire.md) | [UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEnd](UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEnd.md), [UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEndLogAcquired](UAFMysteriousKittenChaseRightAreaARightForkDownwardRightPathwayDeadEndLogAcquired.md), [UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAlt](UAFMysteriousKittenChaseRightAreaStartUpwardPathDeadEndAlt.md) |
| `$player.UAFCatMinigameWingSophiaEncounter` | [UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont3](UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont3.md) | [UAFMysteriousKittenChaseMiddleAreaPathDeadEndAlt](UAFMysteriousKittenChaseMiddleAreaPathDeadEndAlt.md) |
| `$player.UAFSeenMysteriousFigure` | [UAFMysteriousKittenSeen](UAFMysteriousKittenSeen.md) | [UAFMysteriousKitten](UAFMysteriousKitten.md) |
| `$player.metUAFNiaAuroria` | [UAFNiaFirstGreeting](UAFNiaFirstGreeting.md) | [UAFDefaultNiaGreeting](UAFDefaultNiaGreeting.md), [UAFDefaultNiaGreetingCooperative](UAFDefaultNiaGreetingCooperative.md), [UAFDefaultNiaGreetingFriendly](UAFDefaultNiaGreetingFriendly.md), [UAFNiaFirstGreeting](UAFNiaFirstGreeting.md) |
| `$player.sawNiaKittenAlready` | [UAFNiaAskedAboutKitten](UAFNiaAskedAboutKitten.md) | [UAFPlayerSawKitten](UAFPlayerSawKitten.md), [UAFPlayerSawKittenAgain](UAFPlayerSawKittenAgain.md) |
| `$player.uaf_cat_first_encounter_start` | [UAFMysteriousKittenChaseBarOutside](UAFMysteriousKittenChaseBarOutside.md) | [UAFMysteriousKittenChaseBarOutside](UAFMysteriousKittenChaseBarOutside.md), [UAFMysteriousKittenChaseBarOutsideAlt](UAFMysteriousKittenChaseBarOutsideAlt.md) |
| `$player.uaf_seen_again` | [UAFMysteriousKittenApproach](UAFMysteriousKittenApproach.md) | [UAFMysteriousKitten](UAFMysteriousKitten.md), [UAFMysteriousKittenApproach](UAFMysteriousKittenApproach.md), [UAFMysteriousKittenChaseOutside](UAFMysteriousKittenChaseOutside.md) |
