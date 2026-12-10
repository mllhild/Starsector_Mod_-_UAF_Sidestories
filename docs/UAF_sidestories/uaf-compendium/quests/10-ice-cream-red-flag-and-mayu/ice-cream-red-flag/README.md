# Ice Cream Red Flag event and Mayu: Favonius ice cream / Red Flag event

_[Ice Cream Red Flag event and Mayu](../README.md) · [All quest lines](../../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

_Node names drop the shared prefix `UAFFavoniusIceCreamRedFlagEvent` (so `UAFFavoniusIceCreamRedFlagEventXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["UAFFavoniusIceCream"]
  n1["UAFFavoniusIceCreamStart"]
  n2["UAFFavoniusIceCreamWait"]
  n3["UAFFavoniusIceCreamWaitDenied"]
  n4["UAFFavoniusIceCreamDone"]
  n5["UAFFavoniusIceCreamRedFlagEvent"]
  n6["Intro"]
  n7["Choice"]
  n8["Callout"]
  n9["CalloutCont"]
  n10["PeacefulChoice"]
  n11["Converges"]
  n12["ConvergesCont"]
  n13["ConvergesCont1"]
  n14["ConvergesCont2"]
  n15["ConvergesCont3"]
  n16["ConvergesCont8"]
  n17["ConvergesRecieveQG1"]
  n18["ConvergesRecieveQG2"]
  n19["ConvergesReceivedCont"]
  n20["ConvergesReceivedCont1"]
  n21["ConvergesReceivedCont2"]
  n22["ConvergesReceivedCont3"]
  n23["ConvergesReceivedCont4"]
  n24["ConvergesReceivedCont5"]
  n25["ConvergesReceivedCont6"]
  n26["ConvergesReceivedEND"]
  s0(["▶ Trigger: AddBarEvents"])
  s0 --> n0
  s1(["▶ Trigger: PopulateOptions"])
  s1 --> n5
  n0 -->|"Check out a crowded booth at the Favonius Beach."| n1
  n1 -->|"Wait in line patiently (if $market.id == uaf_favonius_station_market; !$player.UAFReceive…"| n2
  n1 -->|"Wait in line patiently (if $market.id == uaf_favonius_station_market; $player.UAFReceived…"| n3
  n1 -->|"Nevermind"| n4
  n2 -->|"Say thank you and return to the bar."| n4
  n3 -->|"Escape From Favonius and extract through this conveniently placed exit point."| n4
  n5 -->|"Visit the ice cream booth at the Favonius Beach"| n6
  n6 -->|"Head to your destination"| n7
  n7 -->|"#quot;Hey, don't cut the line.#quot;"| n8
  n7 -->|"Give the man a nice right hook"| n10
  n8 -->|"Push him away"| n9
  n9 -->|"Continue"| n11
  n10 -->|"Continue"| n11
  n11 -->|"#quot;!?#quot;"| n12
  n12 -->|"Continue"| n13
  n13 -->|"Watch the scene unfold"| n14
  n14 -->|"#quot;...#quot;"| n15
  n15 -->|"Get back in line for ice cream"| n16
  n16 -->|"#quot;Why did they allow you to cut the line?#quot;"| n17
  n16 -->|"#quot;Thank you.#quot;"| n18
  n17 -->|"#quot;Who exactly are you?#quot;"| n19
  n18 -->|"#quot;Who exactly are you?#quot;"| n19
  n19 -->|"Shake her hand"| n20
  n20 -->|"#quot;Pleased to meet you, then.#quot;"| n21
  n21 -->|"Say nothing and keep listening"| n22
  n22 -->|"#quot;Going somewhere?#quot;"| n23
  n23 -->|"Receive her comm ID details"| n24
  n24 -->|"Finish your ice cream"| n25
  n25 -->|"Leave"| n26
  h0{{"↺ FireAll PopulateOptions"}}
  n4 -.-> h0
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class n26 endNode
  class s0,s1 startNode
```


## Events

- **Favonius Event**
  - [UAFFavoniusIceCream](UAFFavoniusIceCream.md) · `AddBarEvents`
  - [UAFFavoniusIceCreamStart](UAFFavoniusIceCreamStart.md) · `DialogOptionSelected` — "People left and right are lining up to wait for their turn to approach the booth. You also…"
  - [UAFFavoniusIceCreamWait](UAFFavoniusIceCreamWait.md) · `DialogOptionSelected` — "After what felt like forever, you finally get to the front of the queue. You are greeted w…"
  - [UAFFavoniusIceCreamWaitDenied](UAFFavoniusIceCreamWaitDenied.md) · `DialogOptionSelected` — ""Welcome, here you- ...wait a minute. I remember you!" said the ice cream vendor. "Hey! Yo…"
  - [UAFFavoniusIceCreamDone](UAFFavoniusIceCreamDone.md) · `DialogOptionSelected`
- _End Favonius Event_
- **Ice Cream Red Flag Event**
  - [UAFFavoniusIceCreamRedFlagEvent](UAFFavoniusIceCreamRedFlagEvent.md) · `PopulateOptions`
  - [UAFFavoniusIceCreamRedFlagEventIntro](UAFFavoniusIceCreamRedFlagEventIntro.md) · `DialogOptionSelected`
  - [UAFFavoniusIceCreamRedFlagEventChoice](UAFFavoniusIceCreamRedFlagEventChoice.md) · `DialogOptionSelected` — "The line snakes across the plaza, a testament to the Queen's Gambit's fame. The heat remai…"
  - [UAFFavoniusIceCreamRedFlagEventCallout](UAFFavoniusIceCreamRedFlagEventCallout.md) · `DialogOptionSelected` — "The man whirls, eyes bloodshot, before grabbing your collar. "You got a problem, punk?" he…"
  - [UAFFavoniusIceCreamRedFlagEventCalloutCont](UAFFavoniusIceCreamRedFlagEventCalloutCont.md) · `DialogOptionSelected` — "You shove back harder than expected. The man staggers, loses his footing, and lands with a…"
  - [UAFFavoniusIceCreamRedFlagEventPeacefulChoice](UAFFavoniusIceCreamRedFlagEventPeacefulChoice.md) · `DialogOptionSelected` — "You tap his shoulder. The moment he turns, you unleash a punch – a solid right hook that s…"
  - [UAFFavoniusIceCreamRedFlagEventConverges](UAFFavoniusIceCreamRedFlagEventConverges.md) · `DialogOptionSelected` — ""Please cease this immediately." The voice cuts through the air, crisp and clear. Both you…"
  - [UAFFavoniusIceCreamRedFlagEventConvergesCont](UAFFavoniusIceCreamRedFlagEventConvergesCont.md) · `DialogOptionSelected` — "Her words fall on deaf ears. The man lunges at her, shouting, "Shut up!" However, moving w…"
  - [UAFFavoniusIceCreamRedFlagEventConvergesCont1](UAFFavoniusIceCreamRedFlagEventConvergesCont1.md) · `DialogOptionSelected` — "The woman wrenches his arm behind his back, a sharp twist that leaves him struggling. "Fav…"
  - [UAFFavoniusIceCreamRedFlagEventConvergesCont2](UAFFavoniusIceCreamRedFlagEventConvergesCont2.md) · `DialogOptionSelected` — "Before he can finish his protest, the white-haired woman suddenly breaks one of his finger…"
  - [UAFFavoniusIceCreamRedFlagEventConvergesCont3](UAFFavoniusIceCreamRedFlagEventConvergesCont3.md) · `DialogOptionSelected` — "Moments later, Favonius Security arrives wielding shock batons. The woman releases the whi…"
  - [UAFFavoniusIceCreamRedFlagEventConvergesCont8](UAFFavoniusIceCreamRedFlagEventConvergesCont8.md) · `DialogOptionSelected` — "As you settle down, you watch as she approaches the booth. From her bag, she produces a ba…"
  - [UAFFavoniusIceCreamRedFlagEventConvergesRecieveQG1](UAFFavoniusIceCreamRedFlagEventConvergesRecieveQG1.md) · `DialogOptionSelected` — "Her smile suddenly becomes vacant. "I'll leave it to your own imagination." She returns to…"
  - [UAFFavoniusIceCreamRedFlagEventConvergesRecieveQG2](UAFFavoniusIceCreamRedFlagEventConvergesRecieveQG2.md) · `DialogOptionSelected` — ""You're welcome." She gives you a vacant grin. Her strange expression returns to her previ…"
  - [UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont](UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont.md) · `DialogOptionSelected` — "She pauses, setting down her own Queen's Gambit. "How rude of me! I am Mei Yu, Researcher,…"
  - [UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont1](UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont1.md) · `DialogOptionSelected` — "You return her firm handshake. Mei Yu's smile widens as she meets your eyes. Her reddish-p…"
  - [UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont2](UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont2.md) · `DialogOptionSelected` — ""Likewise," you say. Her smile remains, yet you only feel unease. "Quite a surprise, findi…"
  - [UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont3](UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont3.md) · `DialogOptionSelected` — "She savors another spoonful of her Queen's Gambit. "This never gets old. Ah! Being off-dut…"
  - [UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont4](UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont4.md) · `DialogOptionSelected` — ""Sadly, duty calls." She gives an apologetic shrug. A few taps on her holophone, and your …"
  - [UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont5](UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont5.md) · `DialogOptionSelected` — "She stands up to leave. "I bid you farewell, $playerName. Till we meet again." She walks a…"
  - [UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont6](UAFFavoniusIceCreamRedFlagEventConvergesReceivedCont6.md) · `DialogOptionSelected` — "After a bit of pondering, you make a mental note that you need to be wary of her. Soon, ho…"
  - [UAFFavoniusIceCreamRedFlagEventConvergesReceivedEND](UAFFavoniusIceCreamRedFlagEventConvergesReceivedEND.md) · `DialogOptionSelected`
- _END Ice Cream Red Flag Event_

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$faction.id` | – | [UAFFavoniusIceCream](UAFFavoniusIceCream.md), [UAFFavoniusIceCreamRedFlagEvent](UAFFavoniusIceCreamRedFlagEvent.md) |
| `$global.UAFHasTakenIceCream` | [UAFFavoniusIceCreamWait](UAFFavoniusIceCreamWait.md) | [UAFFavoniusIceCreamRedFlagEvent](UAFFavoniusIceCreamRedFlagEvent.md) |
| `$global.UAFRedFlagEventMet` | [UAFFavoniusIceCreamRedFlagEventChoice](UAFFavoniusIceCreamRedFlagEventChoice.md) | [UAFFavoniusIceCreamRedFlagEvent](UAFFavoniusIceCreamRedFlagEvent.md), [UAFFavoniusIceCreamRedFlagEventChoice](UAFFavoniusIceCreamRedFlagEventChoice.md), [UAFFavoniusIceCreamRedFlagEventIntro](UAFFavoniusIceCreamRedFlagEventIntro.md) |
| `$market.id` | – | [UAFFavoniusIceCream](UAFFavoniusIceCream.md), [UAFFavoniusIceCreamRedFlagEvent](UAFFavoniusIceCreamRedFlagEvent.md), [UAFFavoniusIceCreamStart](UAFFavoniusIceCreamStart.md), [UAFFavoniusIceCreamWait](UAFFavoniusIceCreamWait.md), [UAFFavoniusIceCreamWaitDenied](UAFFavoniusIceCreamWaitDenied.md) |
| `$player.UAFReceivedIceCream` | [UAFFavoniusIceCreamWait](UAFFavoniusIceCreamWait.md) | [UAFFavoniusIceCreamWait](UAFFavoniusIceCreamWait.md), [UAFFavoniusIceCreamWaitDenied](UAFFavoniusIceCreamWaitDenied.md) |
