# Nia Auroria: chat hub, gifts, access levels, commission, missions: Chat, snacks and market questions

_[Nia Auroria: chat hub, gifts, access levels, commission, missions](../README.md) · [All quest lines](../../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

```mermaid
flowchart TD
  n0["UAFConversationIndStart"]
  n1["UAFConversationStart"]
  n2["VNSectorChatInd"]
  n3["VNSectorCancelOutInd"]
  n4["VNSectorCancelInd"]
  n5["UAFVNBack"]
  n6["UAFVNAskSnackInd"]
  n7["UAFVNAskMarketRoboInd"]
  n8["UAFVNAskMarketRoboResp"]
  n9["UAFVNAskMarketQueenInd"]
  n10["UAFVNAskMarketQueenResp"]
  n11["UAFVNAskAlexandraResonatorInd"]
  n12["UAFVNAskAlexandraResonatorRespNo"]
  n13["UAFVNAskAlexandraResonatorResp"]
  n14["UAFVNAskSnackNia"]
  n15["UAFVNAskSnackAlexandra"]
  n16["UAFVNAskSnackQueen"]
  n17["UAFVNAskSnackRoboQueen"]
  n18["UAFVNAskSnackInari"]
  n19["UAFVNAskSnackGeneral"]
  n20["VNSectorChatResponseGenInd"]
  n21["UAFNiaChatResponseNeutral"]
  n22["UAFNiaChatResponseFavorable"]
  n23["UAFNiaChatResponseWelcoming"]
  n24["UAFNiaChatResponseFriendly"]
  n25["UAFNiaChatResponseCooperative"]
  n26["UAFNiaOfferGiftInd"]
  n27["UAFNiaGift"]
  n28["UAFNiaGiftItem1"]
  n29["UAFNiaGiftItem1Gifted"]
  n30["UAFNiaGiftItem2"]
  n31["UAFNiaGiftItem2Gifted"]
  n32["UAFNiaGiftItem3"]
  n33["UAFNiaGiftItem3Gifted_1"]
  n34["UAFNiaGiftItem3Gifted"]
  n35["UAFNiaGiftNevermind"]
  n36["UAFNiaGiftNevermindSelected"]
  s0(["▶ Trigger: PopulateOptions"])
  s0 --> n0
  s1(["▶ Trigger: UAF_PopulateVNSector"])
  s1 --> n2
  s1 --> n3
  s1 --> n6
  s1 --> n7
  s1 --> n9
  s1 --> n11
  s1 --> n26
  n0 -->|"Try to spark a conversation with $personFirstName"| n1
  n2 -->|"‹Chat›"| n20
  n2 -->|"‹Chat› (if $id == uaf_niaauroria; UAFRelationCheck #quot;›#quot; 0)"| n21
  n2 -->|"‹Chat› (if $id == uaf_niaauroria; UAFRelationCheck #quot;›#quot; 9)"| n22
  n2 -->|"‹Chat› (if $id == uaf_niaauroria; UAFRelationCheck #quot;›#quot; 24)"| n23
  n2 -->|"‹Chat› (if $id == uaf_niaauroria; UAFRelationCheck #quot;›#quot; 49)"| n24
  n2 -->|"‹Chat› (if $id == uaf_niaauroria; UAFRelationCheck #quot;›#quot; 75)"| n25
  x0>"↗ UAFAlexandraChatResponseNeutral<br/>(Alexandra: conversations, missions, Persephone, r…)"]
  n2 -->|"‹Chat› (if $id == uaf_alexandra; UAFRelationCheck #quot;›#quot; 0)"| x0
  x1>"↗ UAFAlexandraChatResponseFavorable<br/>(Alexandra: conversations, missions, Persephone, r…)"]
  n2 -->|"‹Chat› (if $id == uaf_alexandra; UAFRelationCheck #quot;›#quot; 9)"| x1
  x2>"↗ UAFAlexandraChatResponseWelcoming<br/>(Alexandra: conversations, missions, Persephone, r…)"]
  n2 -->|"‹Chat› (if $id == uaf_alexandra; UAFRelationCheck #quot;›#quot; 24)"| x2
  x3>"↗ UAFAlexandraChatResponseFriendly<br/>(Alexandra: conversations, missions, Persephone, r…)"]
  n2 -->|"‹Chat› (if $id == uaf_alexandra; UAFRelationCheck #quot;›#quot; 49)"| x3
  x4>"↗ UAFAlexandraChatResponseCooperative<br/>(Alexandra: conversations, missions, Persephone, r…)"]
  n2 -->|"‹Chat› (if $id == uaf_alexandra; UAFRelationCheck #quot;›#quot; 75)"| x4
  x5>"↗ UAFRoboQueenChatResponseNeutral<br/>(Queen Aeria and Roboqueen / Roboqueen conversatio…)"]
  n2 -->|"‹Chat› (if $id == uaf_roboqueen; UAFRelationCheck #quot;›#quot; 0)"| x5
  x6>"↗ UAFRoboQueenChatResponseFavorable<br/>(Queen Aeria and Roboqueen / Roboqueen conversatio…)"]
  n2 -->|"‹Chat› (if $id == uaf_roboqueen; UAFRelationCheck #quot;›#quot; 9)"| x6
  x7>"↗ UAFRoboQueenChatResponseWelcoming<br/>(Queen Aeria and Roboqueen / Roboqueen conversatio…)"]
  n2 -->|"‹Chat› (if $id == uaf_roboqueen; UAFRelationCheck #quot;›#quot; 24)"| x7
  x8>"↗ UAFRoboQueenChatResponseFriendly<br/>(Queen Aeria and Roboqueen / Roboqueen conversatio…)"]
  n2 -->|"‹Chat› (if $id == uaf_roboqueen; UAFRelationCheck #quot;›#quot; 49)"| x8
  x9>"↗ UAFRoboQueenChatResponseCooperative<br/>(Queen Aeria and Roboqueen / Roboqueen conversatio…)"]
  n2 -->|"‹Chat› (if $id == uaf_roboqueen; UAFRelationCheck #quot;›#quot; 75)"| x9
  x10>"↗ UAFQueenChatResponseNeutral<br/>(Queen Aeria and Roboqueen / Queen Aeria conversat…)"]
  n2 -->|"‹Chat› (if $id == uaf_queen; UAFRelationCheck #quot;›#quot; 0)"| x10
  x11>"↗ UAFQueenChatResponseFavorable<br/>(Queen Aeria and Roboqueen / Queen Aeria conversat…)"]
  n2 -->|"‹Chat› (if $id == uaf_queen; UAFRelationCheck #quot;›#quot; 9)"| x11
  x12>"↗ UAFQueenChatResponseWelcoming<br/>(Queen Aeria and Roboqueen / Queen Aeria conversat…)"]
  n2 -->|"‹Chat› (if $id == uaf_queen; UAFRelationCheck #quot;›#quot; 24)"| x12
  x13>"↗ UAFQueenChatResponseFriendly<br/>(Queen Aeria and Roboqueen / Queen Aeria conversat…)"]
  n2 -->|"‹Chat› (if $id == uaf_queen; UAFRelationCheck #quot;›#quot; 49)"| x13
  x14>"↗ UAFQueenChatResponseCooperative<br/>(Queen Aeria and Roboqueen / Queen Aeria conversat…)"]
  n2 -->|"‹Chat› (if $id == uaf_queen; UAFRelationCheck #quot;›#quot; 75)"| x14
  x15>"↗ UAFMayuVNSectorChatReplyDefault<br/>(Ice Cream Red Flag event and Mayu / Mayu comm cha…)"]
  n2 -->|"‹Chat› (if $id == uaf_mayu score:100)"| x15
  x16>"↗ UAF_VNSectorHaveYouHeardReply<br/>(Market flavour text and VNSector framework)"]
  n2 -->|"‹Chat›"| x16
  n3 -->|"Talk about something else"| n4
  n6 -->|"#quot;What's your favourite snack?#quot; (if $id == uaf_niaauroria)"| n14
  n6 -->|"#quot;What's your favourite snack?#quot; (if $id == uaf_alexandra)"| n15
  n6 -->|"#quot;What's your favourite snack?#quot; (if $id == uaf_queen)"| n16
  n6 -->|"#quot;What's your favourite snack?#quot; (if $id == uaf_roboqueen)"| n17
  n6 -->|"#quot;What's your favourite snack?#quot; (if $id == uaf_inari)"| n18
  n6 -->|"#quot;What's your favourite snack?#quot;"| n19
  n7 -->|"#quot;How to gain access to Automata Logistics?#quot;"| n8
  n8 -->|"#quot;I see, thanks!#quot;"| n5
  n9 -->|"#quot;How to gain access to November Auxillary?#quot;"| n10
  n10 -->|"#quot;I see, thanks!#quot;"| n5
  n11 -->|"#quot;Can I commission you for the Acoustic Resonator Device?#quot; (if $id == uaf_alexandra; UAFRe…"| n12
  n11 -->|"#quot;Can I commission you for the Acoustic Resonator Device?#quot; (if $id == uaf_alexandra; UAFRe…"| n13
  n12 -->|"#quot;I see, thanks!#quot;"| n5
  n13 -->|"#quot;Thank you!#quot;"| n5
  n14 -->|"#quot;I see. Thank you for indulging my curiosity.#quot;"| n5
  n15 -->|"#quot;I'll see what I can do. Thank you for your time, Lady Alexandra.#quot;"| n5
  n16 -->|"#quot;I will consult my quartermaster, your majesty.#quot;"| n5
  n17 -->|"#quot;Thank you for your time.#quot;"| n5
  n18 -->|"#quot;I see, thanks!#quot;"| n5
  n19 -->|"#quot;Okay.#quot;"| n5
  n26 -->|"Offer gifts to Nia Aurora"| n27
  f0{{"⚙ NiaAvailableGiftOptions"}}
  f0 -.-> n28
  f0 -.-> n30
  f0 -.-> n32
  f0 -.-> n35
  n27 -.-> f0
  n28 -->|"#quot;Would you like a cake I brought from New Aurora?#quot;"| n29
  n30 -->|"#quot;I happened to have a stack of cat food, do you want it?#quot;"| n31
  n32 -->|"#quot;I have a snack package for you#quot; (if PlayerHasCargo uaf_bakery_choco_lava 300)"| n33
  n32 -->|"#quot;I have a snack package for you#quot; (if PlayerHasCargo uaf_bakery_choco_lava 300; $NiaSnackG…"| n34
  n35 -->|"#quot;Never mind, its nothing.#quot;"| n36
  h0{{"↺ FireAll UAF_PopulateVNSector"}}
  n1 -.-> h0
  h1{{"↺ FireAll PopulateOptions"}}
  n4 -.-> h1
  n5 -.-> h0
  n20 -.-> h0
  n29 -.-> h1
  n31 -.-> h1
  n33 -.-> h1
  n34 -.-> h1
  n36 -.-> h0
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class s0,s1 startNode
```


## Events

- **Stand Alone VNSector Elements**
  - [UAFConversationIndStart](UAFConversationIndStart.md) · `PopulateOptions`
  - [UAFConversationStart](UAFConversationStart.md) · `DialogOptionSelected`
  - [VNSectorChatInd](VNSectorChatInd.md) · `UAF_PopulateVNSector`
  - [VNSectorCancelOutInd](VNSectorCancelOutInd.md) · `UAF_PopulateVNSector`
  - [VNSectorCancelInd](VNSectorCancelInd.md) · `DialogOptionSelected`
  - [UAFVNBack](UAFVNBack.md) · `DialogOptionSelected`
  - [UAFVNAskSnackInd](UAFVNAskSnackInd.md) · `UAF_PopulateVNSector`
- **Roboqueen - Inquire Automata Logistics**
  - [UAFVNAskMarketRoboInd](UAFVNAskMarketRoboInd.md) · `UAF_PopulateVNSector`
  - [UAFVNAskMarketRoboResp](UAFVNAskMarketRoboResp.md) · `DialogOptionSelected` — ""You're required to be commissioned by the Auroran Federation Navy and be in good relation…"
- **Queen Aeria - Inquire November Market**
  - [UAFVNAskMarketQueenInd](UAFVNAskMarketQueenInd.md) · `UAF_PopulateVNSector`
  - [UAFVNAskMarketQueenResp](UAFVNAskMarketQueenResp.md) · `DialogOptionSelected` — ""I see you'd like to gain access to the November Surplus Logistics Hub. I think it would b…"
- **Alexandra - Inquire Resonator**
  - [UAFVNAskAlexandraResonatorInd](UAFVNAskAlexandraResonatorInd.md) · `UAF_PopulateVNSector`
  - [UAFVNAskAlexandraResonatorRespNo](UAFVNAskAlexandraResonatorRespNo.md) · `DialogOptionSelected` — ""Sadly, we can't just give such experimental devices to anybody. However, if you prove you…"
  - [UAFVNAskAlexandraResonatorResp](UAFVNAskAlexandraResonatorResp.md) · `DialogOptionSelected` — ""Sure thing, since you have proved yourself useful to the station, I'll gladly help you pr…"
- **Snacks Questions**
  - [UAFVNAskSnackNia](UAFVNAskSnackNia.md) · `DialogOptionSelected` — ""Hmm. But of course, it would have to be the Choco Lava Cake from New Aurora. That pastry …"
  - [UAFVNAskSnackAlexandra](UAFVNAskSnackAlexandra.md) · `DialogOptionSelected` — ""I don't have a particular snack in mind, but I heard that while Choco Lava Cake from Auro…"
  - [UAFVNAskSnackQueen](UAFVNAskSnackQueen.md) · `DialogOptionSelected` — ""Why do you ask? Do you wish to excite me with sweets, like you did with the other officia…"
  - [UAFVNAskSnackRoboQueen](UAFVNAskSnackRoboQueen.md) · `DialogOptionSelected` — ""What a strange inquiry. This unit does not require any consumable or external power sourc…"
  - [UAFVNAskSnackInari](UAFVNAskSnackInari.md) · `DialogOptionSelected` — ""Favorite snacks, you say?" She presses her finger on her lips, pondering. "Usually, I enj…"
  - [UAFVNAskSnackGeneral](UAFVNAskSnackGeneral.md) · `DialogOptionSelected` — ""Favorite snack? No, I'm not interested in that."…"
- **VNSector Stuffs**
  - [VNSectorChatResponseGenInd](VNSectorChatResponseGenInd.md) · `DialogOptionSelected` — "$name wonders what to say, but has come up with nothing. OR $name gives a blank stare. OR …"
- **UAF Nia Chat Interactions**
  - [UAFNiaChatResponseNeutral](UAFNiaChatResponseNeutral.md) · `DialogOptionSelected` — ""Unfortunately, I don't have the luxury of time for an idle chatter like this." OR "I'd ra…"
  - [UAFNiaChatResponseFavorable](UAFNiaChatResponseFavorable.md) · `DialogOptionSelected` — ""Ah, Captain $playerName. Did you know that the best bakeries in the system are located at…"
  - [UAFNiaChatResponseWelcoming](UAFNiaChatResponseWelcoming.md) · `DialogOptionSelected` — ""Hello Captain $playerName. How are you faring these days?" OR "I really need a long vacat…"
  - [UAFNiaChatResponseFriendly](UAFNiaChatResponseFriendly.md) · `DialogOptionSelected` — ""There was a ruckus at the starport last week. It was about the smuggled choco-lava cake a…"
  - [UAFNiaChatResponseCooperative](UAFNiaChatResponseCooperative.md) · `DialogOptionSelected` — ""How's it going Captain $playerName? I hope you are doing fine." OR "I am very thankful to…"
  - [UAFNiaOfferGiftInd](UAFNiaOfferGiftInd.md) · `UAF_PopulateVNSector`
  - [UAFNiaGift](UAFNiaGift.md) · `DialogOptionSelected` — ""What is it?" OR "What do you want?"…"
  - [UAFNiaGiftItem1](UAFNiaGiftItem1.md) · `NiaAvailableGiftOptions`
  - [UAFNiaGiftItem1Gifted](UAFNiaGiftItem1Gifted.md) · `DialogOptionSelected` — "Upon hearing your offer, a basket appears below the monitor for you to put the goods in. A…"
  - [UAFNiaGiftItem2](UAFNiaGiftItem2.md) · `NiaAvailableGiftOptions`
  - [UAFNiaGiftItem2Gifted](UAFNiaGiftItem2Gifted.md) · `DialogOptionSelected` — ""Ah? cat food for Inna, you said? well, put it in the basket, truthfully, I already have s…"
  - [UAFNiaGiftItem3](UAFNiaGiftItem3.md) · `NiaAvailableGiftOptions`
  - [UAFNiaGiftItem3Gifted_1](UAFNiaGiftItem3Gifted_1.md) · `DialogOptionSelected` — ""Oh, wow, you really get so many Choco lava." She seems to be taken by surprise seeing you…"
  - [UAFNiaGiftItem3Gifted](UAFNiaGiftItem3Gifted.md) · `DialogOptionSelected` — ""Ah, I-. I mean, me and my staff has been waiting for another of your package, thanks agai…"
  - [UAFNiaGiftNevermind](UAFNiaGiftNevermind.md) · `NiaAvailableGiftOptions`
  - [UAFNiaGiftNevermindSelected](UAFNiaGiftNevermindSelected.md) · `DialogOptionSelected`

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$NiaGifted` | [UAFNiaGiftItem1Gifted](UAFNiaGiftItem1Gifted.md), [UAFNiaGiftItem2Gifted](UAFNiaGiftItem2Gifted.md), [UAFNiaGiftItem3Gifted](UAFNiaGiftItem3Gifted.md), [UAFNiaGiftItem3Gifted_1](UAFNiaGiftItem3Gifted_1.md) | [UAFNiaOfferGiftInd](UAFNiaOfferGiftInd.md) |
| `$NiaSnackGifted` | [UAFNiaGiftItem3Gifted](UAFNiaGiftItem3Gifted.md), [UAFNiaGiftItem3Gifted_1](UAFNiaGiftItem3Gifted_1.md) | [UAFNiaGiftItem3](UAFNiaGiftItem3.md) |
| `$NiaSnackGiftedFirstTime` | [UAFNiaGiftItem3Gifted_1](UAFNiaGiftItem3Gifted_1.md) | [UAFNiaGiftItem3Gifted](UAFNiaGiftItem3Gifted.md) |
| `$player.UAFAcquireResonatorStart` | – | [UAFVNAskAlexandraResonatorInd](UAFVNAskAlexandraResonatorInd.md) |
| `$player.UAFAcquiredResonator` | [UAFVNAskAlexandraResonatorResp](UAFVNAskAlexandraResonatorResp.md) | [UAFVNAskAlexandraResonatorInd](UAFVNAskAlexandraResonatorInd.md) |
| `$player.UAFAutomataSubmarketPermit` | – | [UAFVNAskMarketRoboInd](UAFVNAskMarketRoboInd.md) |
| `$player.UAFNovemberSubmarketPermit` | – | [UAFVNAskMarketQueenInd](UAFVNAskMarketQueenInd.md) |
| `$player.sawNiaKittenAlready` | – | [UAFNiaGiftItem2](UAFNiaGiftItem2.md) |
