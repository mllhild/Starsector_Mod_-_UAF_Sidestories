# Solvernia (Solvy) chat and recruitment

_[All quest lines](../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

_Node names drop the shared prefix `UAFSolvy` (so `UAFSolvyXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["Regards"]
  n1["RegardsResponse"]
  n2["Chat"]
  n3["ChatInitiator"]
  n4["Chat1"]
  n5["Chat1Neutral"]
  n6["Chat1Favorable"]
  n7["Chat1Welcoming"]
  n8["Chat1Friendly"]
  n9["Chat2"]
  n10["Chat2Response"]
  n11["Chat3"]
  n12["Chat3ResponseFavorable"]
  n13["Chat3ResponseWelcoming"]
  n14["Chat3ResponseFriendly"]
  n15["HireGate"]
  n16["ChatExit"]
  n17["ChatExitDone"]
  n18["HireCheckFactionRelation"]
  n19["HireCheckSolvShipReward"]
  n20["HireIntroduction"]
  n21["HireIntroductionCont"]
  n22["HireIntroductionProveYourself"]
  n23["HireCheckSP"]
  n24["HireCheckDonuts"]
  n25["HireHaveRequirements"]
  n26["HireHaveRequirementsCont"]
  n27["HireRecruitedCG"]
  n28["HirePostCG"]
  n29["HireEND"]
  n30["HireChangeMind"]
  n31["HireChangeMindEND"]
  n32["UAFNiaAfterRegards"]
  n33["UAFNiaAfterRegardsA"]
  n34["UAFNiaAfterRegardsA1"]
  n35["UAFNiaAfterRegardsA2"]
  n36["UAFNiaAfterRegardsA3a"]
  n37["UAFNiaAfterRegardsA3b"]
  s0(["▶ Trigger: PopulateOptions"])
  s0 --> n0
  s0 --> n2
  s1(["▶ Trigger: UAF_PopulateVNSector"])
  s1 --> n32
  n0 -->|"#quot;Nia Aurora sends her regards and a gift to you from the Bureau.#quot;"| n1
  n2 -->|"Initiate small talks"| n3
  f0{{"⚙ PopulateSolvyChatOptions"}}
  f0 -.-> n4
  f0 -.-> n9
  f0 -.-> n11
  f0 -.-> n15
  f0 -.-> n16
  n3 -.-> f0
  n4 -->|"#quot;Greetings, Admiral!#quot; (if $id == uaf_capt_solvernia; UAFRelationCheck #quot;‹#quot; 11)"| n5
  n4 -->|"#quot;Greetings, Admiral!#quot; (if $id == uaf_capt_solvernia; UAFRelationCheck #quot;›#quot; 10; UAFRelation…"| n6
  n4 -->|"#quot;Greetings, Admiral!#quot; (if $id == uaf_capt_solvernia; UAFRelationCheck #quot;›#quot; 25; UAFRelation…"| n7
  n4 -->|"#quot;Greetings, Admiral!#quot; (if $id == uaf_capt_solvernia; UAFRelationCheck #quot;›#quot; 50)"| n8
  n9 -->|"#quot;What's your favorite snack?#quot;"| n10
  n11 -->|"#quot;I have returned with the pastries you asked for!#quot; (if #id == uaf_capt_solvernia; UAFRela…"| n12
  n11 -->|"#quot;I have returned with the pastries you asked for!#quot; (if #id == uaf_capt_solvernia; UAFRela…"| n13
  n11 -->|"#quot;I have returned with the pastries you asked for!#quot; (if #id == uaf_capt_solvernia; UAFRela…"| n14
  n15 -->|"Ask Solvernia to join your fleet"| n20
  f1{{"⚙ CheckSolvyHireableGate"}}
  f1 -.-> n18
  f1 -.-> n19
  n15 -.-> f1
  n16 -->|"#quot;Nevermind.#quot;"| n17
  n20 -->|"#quot;Yes, I am serious about it.#quot;"| n21
  n21 -->|"#quot;Uhhh... How can I prove that to you?#quot;"| n22
  n22 -->|"#quot;I have returned with a shipload of donuts, ma’am.#quot;"| n25
  n22 -->|"#quot;Sorry, I don't have it right now.#quot;"| n30
  f2{{"⚙ CheckSolvyHireable"}}
  f2 -.-> n23
  f2 -.-> n24
  n22 -.-> f2
  n25 -->|"Continue"| n26
  n26 -->|"#quot;That’s good news indeed. welcome to the fleet, Solvernia!#quot;"| n27
  n27 -->|"The End."| n28
  n28 -->|"Leave"| n29
  n30 -->|"Leave"| n31
  n32 -->|"I've met Solvernia and sent your regards to her"| n33
  n33 -->|"She seemed to be doing fine."| n34
  n33 -->|"She was looking flustered."| n35
  n33 -->|"She is beautiful. (if $id == uaf_niaauroria; UAFRelationCheck #quot;‹#quot; 65)"| n36
  n33 -->|"She is beautiful. (if $id == uaf_niaauroria; UAFRelationCheck #quot;›#quot; 64)"| n37
  h0{{"↺ FireAll PopulateOptions"}}
  n1 -.-> h0
  n5 -.-> h0
  n6 -.-> h0
  n7 -.-> h0
  n8 -.-> h0
  n10 -.-> h0
  n12 -.-> h0
  n13 -.-> h0
  n14 -.-> h0
  n17 -.-> h0
  n29 -.-> h0
  n31 -.-> h0
  n34 -.-> h0
  n35 -.-> h0
  n36 -.-> h0
  n37 -.-> h0
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class s0,s1 startNode
```


## Events

- **Regards**
  - [UAFSolvyRegards](UAFSolvyRegards.md) · `PopulateOptions`
  - [UAFSolvyRegardsResponse](UAFSolvyRegardsResponse.md) · `DialogOptionSelected` — "Solvernia froze and stumbled over her words. Despite everything you've heard of her to thi…"
  - [UAFSolvyChat](UAFSolvyChat.md) · `PopulateOptions`
  - [UAFSolvyChatInitiator](UAFSolvyChatInitiator.md) · `DialogOptionSelected`
  - [UAFSolvyChat1](UAFSolvyChat1.md) · `PopulateSolvyChatOptions`
  - [UAFSolvyChat1Neutral](UAFSolvyChat1Neutral.md) · `DialogOptionSelected` — ""What do you want?" the admiral asked while staring at you. OR "Greetings, starfarer." the…"
  - [UAFSolvyChat1Favorable](UAFSolvyChat1Favorable.md) · `DialogOptionSelected` — ""Huh, its you again. What brings you here again? Are you aware of the established restrict…"
  - [UAFSolvyChat1Welcoming](UAFSolvyChat1Welcoming.md) · `DialogOptionSelected` — ""You sure visit me often nowadays, what is it do you need?" Solvernia mumbles while having…"
  - [UAFSolvyChat1Friendly](UAFSolvyChat1Friendly.md) · `DialogOptionSelected` — ""Again huh...? Why do you keep visiting me like this? Geez, what is it do you want? What i…"
  - [UAFSolvyChat2](UAFSolvyChat2.md) · `PopulateSolvyChatOptions`
  - [UAFSolvyChat2Response](UAFSolvyChat2Response.md) · `DialogOptionSelected` — ""My favourite snack huh?" Solvernia raises an eyebrow and turns around, glancing over the …"
  - [UAFSolvyChat3](UAFSolvyChat3.md) · `PopulateSolvyChatOptions`
  - [UAFSolvyChat3ResponseFavorable](UAFSolvyChat3ResponseFavorable.md) · `DialogOptionSelected` — ""My, thank you. You didn't have to bring me these, you know?" Solvernia says and smiles wh…"
  - [UAFSolvyChat3ResponseWelcoming](UAFSolvyChat3ResponseWelcoming.md) · `DialogOptionSelected` — ""My, thank you. You didn't have to bring me these, you know?" Solvernia says and smiles wh…"
  - [UAFSolvyChat3ResponseFriendly](UAFSolvyChat3ResponseFriendly.md) · `DialogOptionSelected` — ""Hmm? Donuts? Is it time for break already?" She seems to be happy seeing you with the don…"
- _Old Solvy recruitment rules_
- _END Old Solvy recruitment rules_
- **Solvy's recruitment start**
  - [UAFSolvyHireGate](UAFSolvyHireGate.md) · `PopulateSolvyChatOptions`
  - [UAFSolvyChatExit](UAFSolvyChatExit.md) · `PopulateSolvyChatOptions`
  - [UAFSolvyChatExitDone](UAFSolvyChatExitDone.md) · `DialogOptionSelected`
- **Below are the prerequisites to unlock her recruitment option**
  - [UAFSolvyHireCheckFactionRelation](UAFSolvyHireCheckFactionRelation.md) · `CheckSolvyHireableGate`
  - [UAFSolvyHireCheckSolvShipReward](UAFSolvyHireCheckSolvShipReward.md) · `CheckSolvyHireableGate`
- **Once all initial reqs are met, you will proceed here**
  - [UAFSolvyHireIntroduction](UAFSolvyHireIntroduction.md) · `DialogOptionSelected` — "Solvernia sputtered her drink, coughing as she heard the offer to join your fleet. "You, w…"
  - [UAFSolvyHireIntroductionCont](UAFSolvyHireIntroductionCont.md) · `DialogOptionSelected` — "She squinted her eyes and glared for a brief moment as if she were looking straight into y…"
  - [UAFSolvyHireIntroductionProveYourself](UAFSolvyHireIntroductionProveYourself.md) · `DialogOptionSelected` — ""3000 units of freshly baked chocolate donuts! Deliver them to these coordinates personall…"
- **Recruitment checker**
  - [UAFSolvyHireCheckSP](UAFSolvyHireCheckSP.md) · `CheckSolvyHireable`
  - [UAFSolvyHireCheckDonuts](UAFSolvyHireCheckDonuts.md) · `CheckSolvyHireable`
- **Proceed to the next scenario - Recruitment happens here and the CG**
  - [UAFSolvyHireHaveRequirements](UAFSolvyHireHaveRequirements.md) · `DialogOptionSelected` — ""Welcome back, $playerName. I see you have successfully returned with the donut acquisitio…"
  - [UAFSolvyHireHaveRequirementsCont](UAFSolvyHireHaveRequirementsCont.md) · `DialogOptionSelected` — ""I have good news, my request for temporary transfer was approved by the high command~" Sh…"
  - [UAFSolvyHireRecruitedCG](UAFSolvyHireRecruitedCG.md) · `DialogOptionSelected` — "Solvernia giggled with joy. She grabbed your hand and dragged you gently over to the obser…"
  - [UAFSolvyHirePostCG](UAFSolvyHirePostCG.md) · `DialogOptionSelected` — "DEV -CY // Congratulations for making up this far! I hope you enjoyed the mod and its cont…"
  - [UAFSolvyHireEND](UAFSolvyHireEND.md) · `DialogOptionSelected`
- **If the player decided to recruit her later**
  - [UAFSolvyHireChangeMind](UAFSolvyHireChangeMind.md) · `DialogOptionSelected` — ""Is that so? I understand. I will wait for your return then." OR "You don't have it? Then …"
  - [UAFSolvyHireChangeMindEND](UAFSolvyHireChangeMindEND.md) · `DialogOptionSelected`
- **END Solvy's Recruitment**
  - [UAFNiaAfterRegards](UAFNiaAfterRegards.md) · `UAF_PopulateVNSector`
  - [UAFNiaAfterRegardsA](UAFNiaAfterRegardsA.md) · `DialogOptionSelected` — ""Oh you did? Did she say anything to you? She's been doing fine, right?" For a moment, the…"
  - [UAFNiaAfterRegardsA1](UAFNiaAfterRegardsA1.md) · `DialogOptionSelected` — ""I am glad to hear that, I was afraid being the fleet commander of her own battlegroup fle…"
  - [UAFNiaAfterRegardsA2](UAFNiaAfterRegardsA2.md) · `DialogOptionSelected` — ""She does?" the administrator looks at you and chuckles shortly after. "Hahah.. I guess sh…"
  - [UAFNiaAfterRegardsA3a](UAFNiaAfterRegardsA3a.md) · `DialogOptionSelected` — ""Now now, I get that my daughter can enchant spacefaring adventurers such as you, $playerN…"
  - [UAFNiaAfterRegardsA3b](UAFNiaAfterRegardsA3b.md) · `DialogOptionSelected` — ""Oh? interested in my daughter?" the administrator scoffs, Ina leapt onto the table and se…"
- _End Regards_

### Commented-out rules (disabled, not in the game)

- `#UAFSolvyHire` · trigger `PopulateSolvyChatOptions`
- `#UAFSolvyHireCheckSP` · trigger `CheckSolvyHireable`
- `#UAFSolvyHireCheckDonuts` · trigger `CheckSolvyHireable`
- `#UAFSolvyHirePick` · trigger `DialogOptionSelected`
- `#UAFSolvyChatExit` · trigger `PopulateSolvyChatOptions`
- `#UAFSolvyChatExitDone` · trigger `DialogOptionSelected`

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$global.SolverniaShipGET` | – | [UAFSolvyHireCheckSolvShipReward](UAFSolvyHireCheckSolvShipReward.md) |
| `$global.UAFSolverniaCaptRecruited` | [UAFSolvyHireHaveRequirements](UAFSolvyHireHaveRequirements.md) | [UAFSolvyHireGate](UAFSolvyHireGate.md), [UAFSolvyHireIntroduction](UAFSolvyHireIntroduction.md), [UAFSolvyHireIntroductionCont](UAFSolvyHireIntroductionCont.md), [UAFSolvyHireIntroductionProveYourself](UAFSolvyHireIntroductionProveYourself.md) |
| `$player.UAFGiftSolverniaDonuts` | [UAFSolvyChat3ResponseFavorable](UAFSolvyChat3ResponseFavorable.md), [UAFSolvyChat3ResponseFriendly](UAFSolvyChat3ResponseFriendly.md), [UAFSolvyChat3ResponseWelcoming](UAFSolvyChat3ResponseWelcoming.md) | [UAFSolvyChat3](UAFSolvyChat3.md) |
| `$player.UAFHasInitiatedSmallTalk` | [UAFSolvyChat1Favorable](UAFSolvyChat1Favorable.md), [UAFSolvyChat1Friendly](UAFSolvyChat1Friendly.md), [UAFSolvyChat1Neutral](UAFSolvyChat1Neutral.md), [UAFSolvyChat1Welcoming](UAFSolvyChat1Welcoming.md), [UAFSolvyChat2Response](UAFSolvyChat2Response.md) | [UAFSolvyChat](UAFSolvyChat.md) |
| `$player.UAFNiaSendingRegards` | [UAFSolvyRegardsResponse](UAFSolvyRegardsResponse.md) | [UAFSolvyRegards](UAFSolvyRegards.md) |
| `$player.UAFNiaSentRegards` | [UAFSolvyRegardsResponse](UAFSolvyRegardsResponse.md) | [UAFNiaAfterRegards](UAFNiaAfterRegards.md), [UAFSolvyHireGate](UAFSolvyHireGate.md), [UAFSolvyRegards](UAFSolvyRegards.md) |
| `$player.UAFNiaSentRegardsReport` | [UAFNiaAfterRegardsA1](UAFNiaAfterRegardsA1.md), [UAFNiaAfterRegardsA2](UAFNiaAfterRegardsA2.md), [UAFNiaAfterRegardsA3a](UAFNiaAfterRegardsA3a.md), [UAFNiaAfterRegardsA3b](UAFNiaAfterRegardsA3b.md) | [UAFNiaAfterRegards](UAFNiaAfterRegards.md), [UAFSolvyChat](UAFSolvyChat.md), [UAFSolvyHireGate](UAFSolvyHireGate.md) |
| `$player.UAFNiaToldHiDone` | [UAFNiaAfterRegardsA1](UAFNiaAfterRegardsA1.md), [UAFNiaAfterRegardsA2](UAFNiaAfterRegardsA2.md), [UAFNiaAfterRegardsA3a](UAFNiaAfterRegardsA3a.md), [UAFNiaAfterRegardsA3b](UAFNiaAfterRegardsA3b.md) | – |
| `$player.UAFUsedSolvyChat2` | [UAFSolvyChat2Response](UAFSolvyChat2Response.md) | [UAFSolvyChat2](UAFSolvyChat2.md), [UAFSolvyChat3](UAFSolvyChat3.md) |
