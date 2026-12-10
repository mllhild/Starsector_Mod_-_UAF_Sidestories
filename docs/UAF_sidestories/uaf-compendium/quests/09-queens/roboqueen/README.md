# Queen Aeria and Roboqueen: Roboqueen conversations

_[Queen Aeria and Roboqueen](../README.md) · [All quest lines](../../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

_Node names drop the shared prefix `UAFRoboQueen` (so `UAFRoboQueenXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["UAFDefaultRoboQueenIsAway"]
  n1["UAFDefaultRoboQueenDefaultFirst"]
  n2["UAFDefaultRoboQueenDefault"]
  n3["ChatResponseNeutral"]
  n4["ChatResponseFavorable"]
  n5["ChatResponseWelcoming"]
  n6["ChatResponseFriendly"]
  n7["ChatResponseCooperative"]
  n8["AskPermit"]
  n9["AskingPermit"]
  n10["AskingPermitDone"]
  s0(["▶ Trigger: PickGreeting"])
  s0 --> n0
  s0 --> n1
  s0 --> n2
  x0>"↗ VNSectorChatInd<br/>(Nia Auroria: chat hub, gifts, access levels, comm…)"]
  x0 -->|"‹Chat›"| n3
  x0 -->|"‹Chat›"| n4
  x0 -->|"‹Chat›"| n5
  x0 -->|"‹Chat›"| n6
  x0 -->|"‹Chat›"| n7
  s1(["▶ Trigger: UAF_PopulateVNSector"])
  s1 --> n8
  n8 -->|"Ask for access to the Automata Surplus market"| n9
  n9 -->|"Thank you!"| n10
  h0{{"↺ FireAll PopulateOptions"}}
  n1 -.-> h0
  n2 -.-> h0
  n10 -.-> h0
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class n0 endNode
  class s0,s1 startNode
```


## Events

- **Roboqueen Conv**
  - [UAFDefaultRoboQueenIsAway](UAFDefaultRoboQueenIsAway.md) · `PickGreeting` — "AER-1A is busy managing this station. Currently, the automata administrator is disinterest…"
  - [UAFDefaultRoboQueenDefaultFirst](UAFDefaultRoboQueenDefaultFirst.md) · `PickGreeting` — "Once you were given clearance, the Automata Queen arranged to meet you in her personal obs…"
  - [UAFDefaultRoboQueenDefault](UAFDefaultRoboQueenDefault.md) · `PickGreeting` — "Once you were given clearance, the Automata Queen arranged to meet you in her personal obs…"
  - [UAFRoboQueenChatResponseNeutral](UAFRoboQueenChatResponseNeutral.md) · `DialogOptionSelected` — ""Apologies, starfarer. This unit is currently in the process of optimising station output.…"
  - [UAFRoboQueenChatResponseFavorable](UAFRoboQueenChatResponseFavorable.md) · `DialogOptionSelected` — ""Greetings, starfarer. Your arrival is within calculations. I am glad to see you arrive sa…"
  - [UAFRoboQueenChatResponseWelcoming](UAFRoboQueenChatResponseWelcoming.md) · `DialogOptionSelected` — ""Hello, starfarer. I’m glad you arrived safely. Although I am currently implementing some …"
  - [UAFRoboQueenChatResponseFriendly](UAFRoboQueenChatResponseFriendly.md) · `DialogOptionSelected` — "On a walk around Lunamun... "$playerName, what logic drives your decisions?" AER-1A turns …"
  - [UAFRoboQueenChatResponseCooperative](UAFRoboQueenChatResponseCooperative.md) · `DialogOptionSelected` — "On one of your visits to Lunamun... "$playerName, I have prepared a special venue today." …"
  - [UAFRoboQueenAskPermit](UAFRoboQueenAskPermit.md) · `UAF_PopulateVNSector`
  - [UAFRoboQueenAskingPermit](UAFRoboQueenAskingPermit.md) · `DialogOptionSelected` — ""How bold of you to request access to the surplus market of our experimental cutting-edge …"
  - [UAFRoboQueenAskingPermitDone](UAFRoboQueenAskingPermitDone.md) · `DialogOptionSelected`
- _END Roboqueen Conv_

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$player.UAFAutomataSubmarketPermit` | [UAFRoboQueenAskingPermit](UAFRoboQueenAskingPermit.md) | [UAFRoboQueenAskPermit](UAFRoboQueenAskPermit.md) |
| `$player.UAFQueenRecommendation` | – | [UAFDefaultRoboQueenDefault](UAFDefaultRoboQueenDefault.md), [UAFDefaultRoboQueenDefaultFirst](UAFDefaultRoboQueenDefaultFirst.md), [UAFDefaultRoboQueenIsAway](UAFDefaultRoboQueenIsAway.md), [UAFRoboQueenAskPermit](UAFRoboQueenAskPermit.md) |
| `$player.metUAFRoboQueen` | [UAFDefaultRoboQueenDefaultFirst](UAFDefaultRoboQueenDefaultFirst.md) | [UAFDefaultRoboQueenDefault](UAFDefaultRoboQueenDefault.md), [UAFDefaultRoboQueenDefaultFirst](UAFDefaultRoboQueenDefaultFirst.md) |
