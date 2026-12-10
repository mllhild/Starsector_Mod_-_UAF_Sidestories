# Queen Aeria and Roboqueen: Queen Aeria conversations and Automata High Command access

_[Queen Aeria and Roboqueen](../README.md) · [All quest lines](../../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

_Node names drop the shared prefix `UAFQueen` (so `UAFQueenXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["UAFDefaultQueenGated"]
  n1["GateOK"]
  n2["NotBusy"]
  n3["NotBusyFirstTime"]
  n4["IsBusy"]
  n5["IsBusyOpt1"]
  n6["IsBusyOpt2"]
  n7["PhoningMoney"]
  n8["PhoningMoneyFirstTime"]
  n9["Phoning"]
  n10["PhoningFirstTime"]
  n11["GateReject"]
  n12["DefaultGreetings"]
  n13["DefaultGreetings40"]
  n14["DefaultGreetings75"]
  n15["LeaveAltPolite"]
  n16["LeaveAlt"]
  n17["AskPermit"]
  n18["AskingPermit"]
  n19["AskingPermitIce"]
  n20["AskingPermitIceResponse"]
  n21["AskingPermitDone"]
  n22["AskAccessRoboInd"]
  n23["AskAccessRoboResponse"]
  n24["AskAccessRoboResponse2"]
  n25["AskAccessRoboGrant"]
  n26["AskAccessRoboResponseB"]
  n27["ChatResponseNeutral"]
  n28["ChatResponseFavorable"]
  n29["ChatResponseWelcoming"]
  n30["ChatResponseFriendly"]
  n31["ChatResponseCooperative"]
  s0(["▶ Trigger: PickGreeting"])
  s0 --> n0
  s0 --> n12
  s0 --> n13
  s0 --> n14
  s1(["▶ Option added by Java code: cutCommLinkPolite"])
  s1 --> n15
  s2(["▶ Option added by Java code: cutCommLink"])
  s2 --> n16
  s3(["▶ Trigger: UAF_PopulateVNSector"])
  s3 --> n17
  s3 --> n22
  x0>"↗ VNSectorChatInd<br/>(Nia Auroria: chat hub, gifts, access levels, comm…)"]
  x0 -->|"‹Chat›"| n27
  x0 -->|"‹Chat›"| n28
  x0 -->|"‹Chat›"| n29
  x0 -->|"‹Chat›"| n30
  x0 -->|"‹Chat›"| n31
  f0{{"⚙ GateCheck"}}
  f0 -.-> n1
  f0 -.-> n11
  n0 -.-> f0
  f1{{"⚙ BusyCheck"}}
  f1 -.-> n2
  f1 -.-> n3
  f1 -.-> n4
  n1 -.-> f1
  f2{{"⚙ BusyCheckOpt"}}
  f2 -.-> n5
  f2 -.-> n6
  n4 -.-> f2
  n5 -->|"Use the Forbidden Hotline Service. (if $id == uaf_queen; $player.UAFQueenPhoneFT)"| n9
  n5 -->|"Use the Forbidden Hotline Service. (if $id == uaf_queen; !$player.UAFQueenPhoneFT)"| n10
  n6 -->|"Offer a huge sum of credits for an emergency meeting. (if $id == uaf_queen; $player.UAFQu…"| n7
  n6 -->|"Offer a huge sum of credits for an emergency meeting. (if $id == uaf_queen; !$player.UAFQ…"| n8
  n12 -.-> f0
  n13 -.-> f0
  n14 -.-> f0
  n17 -->|"Ask for access for the November Surplus Logistics"| n18
  n17 -->|"Ask for access for the November Surplus Logistics (if PlayerHasCargo uaf_vanilla_ice_crea…"| n19
  n18 -->|"Nevermind"| n21
  n19 -->|"Offer her the Queen's Gambit"| n20
  n19 -->|"Nevermind"| n21
  n20 -->|"Express your grattitude and leave her to enjoy the ice cream."| n21
  n22 -->|"Request access to Automata High Command (if $id == uaf_queen)"| n23
  n22 -->|"Request access to Automata High Command (if $id == uaf_queen; $player.betrayedUAF)"| n26
  n23 -->|"Continue"| n24
  n24 -->|"Say thank you and cut the comm link."| n25
  n26 -->|"Say thank you and cut the comm link."| n25
  h0{{"↺ FireAll PopulateOptions"}}
  n2 -.-> h0
  n3 -.-> h0
  n7 -.-> h0
  n8 -.-> h0
  n9 -.-> h0
  n10 -.-> h0
  n21 -.-> h0
  n25 -.-> h0
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class n15,n16 endNode
  class s0,s1,s2,s3 startNode
```


## Events

- **Queen Conv**
  - [UAFDefaultQueenGated](UAFDefaultQueenGated.md) · `PickGreeting`
  - [UAFQueenGateOK](UAFQueenGateOK.md) · `GateCheck` — ""Access granted. Please proceed to the space elevator to begin the descent into Aurora." =…"
  - [UAFQueenNotBusy](UAFQueenNotBusy.md) · `BusyCheck` — "You knocked on the door three times and waited until a voice from within broke the silence…"
  - [UAFQueenNotBusyFirstTime](UAFQueenNotBusyFirstTime.md) · `BusyCheck` — "You knocked on the door three times and waited until a voice from within broke the silence…"
  - [UAFQueenIsBusy](UAFQueenIsBusy.md) · `BusyCheck`
  - [UAFQueenIsBusyOpt1](UAFQueenIsBusyOpt1.md) · `BusyCheckOpt`
  - [UAFQueenIsBusyOpt2](UAFQueenIsBusyOpt2.md) · `BusyCheckOpt`
  - [UAFQueenPhoningMoney](UAFQueenPhoningMoney.md) · `DialogOptionSelected` — "Lying, you told the secretary that you must meet the Permaisuri at once, stating that it w…"
  - [UAFQueenPhoningMoneyFirstTime](UAFQueenPhoningMoneyFirstTime.md) · `DialogOptionSelected` — "When you arrived at the office to meet the Permaisuri, you were informed by her secretary …"
  - [UAFQueenPhoning](UAFQueenPhoning.md) · `DialogOptionSelected` — "You decided to use the forbidden line again and rely on your charisma to get what you need…"
  - [UAFQueenPhoningFirstTime](UAFQueenPhoningFirstTime.md) · `DialogOptionSelected` — "You felt like you couldn't waste any more time waiting in orbit to meet the Permaisuri. Fe…"
  - [UAFQueenGateReject](UAFQueenGateReject.md) · `GateCheck`
  - [UAFQueenDefaultGreetings](UAFQueenDefaultGreetings.md) · `PickGreeting`
  - [UAFQueenDefaultGreetings40](UAFQueenDefaultGreetings40.md) · `PickGreeting`
  - [UAFQueenDefaultGreetings75](UAFQueenDefaultGreetings75.md) · `PickGreeting`
  - [UAFQueenLeaveAltPolite](UAFQueenLeaveAltPolite.md) · `DialogOptionSelected`
  - [UAFQueenLeaveAlt](UAFQueenLeaveAlt.md) · `DialogOptionSelected`
  - [UAFQueenAskPermit](UAFQueenAskPermit.md) · `UAF_PopulateVNSector`
  - [UAFQueenAskingPermit](UAFQueenAskingPermit.md) · `DialogOptionSelected` — ""I see that you would like to requisition some of our proprietary military assets, but unf…"
  - [UAFQueenAskingPermitIce](UAFQueenAskingPermitIce.md) · `DialogOptionSelected` — ""Ah, you're still interested in the accessing the surplus market? Well, my offer still sta…"
  - [UAFQueenAskingPermitIceResponse](UAFQueenAskingPermitIceResponse.md) · `DialogOptionSelected` — "The Permaisuri smiled happily when you arrived with the Queen's Gambit in hand. Despite ty…"
  - [UAFQueenAskingPermitDone](UAFQueenAskingPermitDone.md) · `DialogOptionSelected`
- **Request access to Automata High Command**
  - [UAFQueenAskAccessRoboInd](UAFQueenAskAccessRoboInd.md) · `UAF_PopulateVNSector`
  - [UAFQueenAskAccessRoboResponse](UAFQueenAskAccessRoboResponse.md) · `DialogOptionSelected` — "You transmit a message through the appropriate channels, relaying your request to access t…"
  - [UAFQueenAskAccessRoboResponse2](UAFQueenAskAccessRoboResponse2.md) · `DialogOptionSelected` — ""Starfarer. You’ve sent quite the formal request. May I ask why you wish to see the Robo-Q…"
  - [UAFQueenAskAccessRoboGrant](UAFQueenAskAccessRoboGrant.md) · `DialogOptionSelected` — "Again you wait, and after half an hour has passed, the Permaisuri contacts you again. "The…"
  - [UAFQueenAskAccessRoboResponseB](UAFQueenAskAccessRoboResponseB.md) · `DialogOptionSelected` — "Again you wait, and after half an hour has passed, the Permaisuri contacts you again. "The…"
  - [UAFQueenChatResponseNeutral](UAFQueenChatResponseNeutral.md) · `DialogOptionSelected` — ""My apologies, starfarer. My schedule doesn't allow for idle chatter for the time being. A…"
  - [UAFQueenChatResponseFavorable](UAFQueenChatResponseFavorable.md) · `DialogOptionSelected` — ""Welcome back, starfarer. My assistant has informed me of your arrival, so I took the libe…"
  - [UAFQueenChatResponseWelcoming](UAFQueenChatResponseWelcoming.md) · `DialogOptionSelected` — ""Hello $playerName. I hope you don't mind if I address you by your first name?" The Permai…"
  - [UAFQueenChatResponseFriendly](UAFQueenChatResponseFriendly.md) · `DialogOptionSelected` — "She welcomes you with a warm smile and serves you tea and biscuits as usual. She is deligh…"
  - [UAFQueenChatResponseCooperative](UAFQueenChatResponseCooperative.md) · `DialogOptionSelected` — ""How is it going, Captain $playerName? I hope you are doing well." OR "I am very thankful …"
- _END Queen Conv_

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$global.isQueenBusy` | – | [UAFQueenIsBusy](UAFQueenIsBusy.md), [UAFQueenIsBusyOpt1](UAFQueenIsBusyOpt1.md), [UAFQueenIsBusyOpt2](UAFQueenIsBusyOpt2.md), [UAFQueenNotBusy](UAFQueenNotBusy.md), [UAFQueenNotBusyFirstTime](UAFQueenNotBusyFirstTime.md) |
| `$player.UAFNiaRecommendation2` | – | [UAFQueenGateOK](UAFQueenGateOK.md) |
| `$player.UAFNovemberSubmarketPermit` | [UAFQueenAskingPermitIceResponse](UAFQueenAskingPermitIceResponse.md) | [UAFQueenAskPermit](UAFQueenAskPermit.md) |
| `$player.UAFQueenPhoneFT` | [UAFQueenPhoningFirstTime](UAFQueenPhoningFirstTime.md) | [UAFQueenPhoning](UAFQueenPhoning.md), [UAFQueenPhoningFirstTime](UAFQueenPhoningFirstTime.md) |
| `$player.UAFQueenPhoneMoneyFT` | [UAFQueenPhoningMoneyFirstTime](UAFQueenPhoningMoneyFirstTime.md) | [UAFQueenPhoningMoney](UAFQueenPhoningMoney.md), [UAFQueenPhoningMoneyFirstTime](UAFQueenPhoningMoneyFirstTime.md) |
| `$player.UAFQueenRecommendation` | – | [UAFQueenAskAccessRoboInd](UAFQueenAskAccessRoboInd.md) |
| `$player.betrayedUAF` | – | [UAFQueenAskAccessRoboResponseB](UAFQueenAskAccessRoboResponseB.md) |
| `$player.metUAFQueen` | [UAFQueenNotBusyFirstTime](UAFQueenNotBusyFirstTime.md), [UAFQueenPhoningFirstTime](UAFQueenPhoningFirstTime.md), [UAFQueenPhoningMoneyFirstTime](UAFQueenPhoningMoneyFirstTime.md) | [UAFDefaultQueenGated](UAFDefaultQueenGated.md), [UAFQueenDefaultGreetings](UAFQueenDefaultGreetings.md), [UAFQueenDefaultGreetings40](UAFQueenDefaultGreetings40.md), [UAFQueenDefaultGreetings75](UAFQueenDefaultGreetings75.md), [UAFQueenNotBusy](UAFQueenNotBusy.md), [UAFQueenNotBusyFirstTime](UAFQueenNotBusyFirstTime.md) |
