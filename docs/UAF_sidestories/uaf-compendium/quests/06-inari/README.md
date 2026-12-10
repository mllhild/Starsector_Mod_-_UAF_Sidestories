# Inari conversations

_[All quest lines](../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

_Node names drop the shared prefix `UAFDefaultInari` (so `UAFDefaultInariXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["Gate"]
  n1["FirstGreeting"]
  n2["FirstGreetingCont"]
  n3["FirstGreetingCont2"]
  n4["FirstGreetingCont3"]
  n5["FirstGreetingCont4"]
  n6["Greeting"]
  n7["ContinueNormal"]
  n8["ContinueFriendly"]
  n9["ContinueCordial"]
  s0(["▶ Trigger: PickGreeting"])
  s0 --> n0
  s0 --> n1
  s0 --> n6
  n1 -->|"Continue"| n2
  n2 -->|"Continue"| n3
  n3 -->|"Continue"| n4
  n4 -->|"Continue"| n5
  n6 -->|"Continue (if UAFRelationCheck -1 51)"| n7
  n6 -->|"Continue (if UAFRelationCheck 50 76)"| n8
  n6 -->|"Continue (if UAFRelationCheck 75 101)"| n9
  h0{{"↺ FireAll PopulateOptions"}}
  n5 -.-> h0
  n5 -.-> h0
  n7 -.-> h0
  n8 -.-> h0
  n9 -.-> h0
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class n0 endNode
  class s0 startNode
```


## Events

- **Inari Conv**
  - [UAFDefaultInariGate](UAFDefaultInariGate.md) · `PickGreeting` — ""Access denied, we are currently limiting contact with unknown spacefarer, for more inform…"
  - [UAFDefaultInariFirstGreeting](UAFDefaultInariFirstGreeting.md) · `PickGreeting` — "You begin to make your approach towards an opulent white building with an exterior silver …"
  - [UAFDefaultInariFirstGreetingCont](UAFDefaultInariFirstGreetingCont.md) · `DialogOptionSelected` — "What sits behind that futuristic desk was a woman with hair that was lush, sunrise-gold ha…"
  - [UAFDefaultInariFirstGreetingCont2](UAFDefaultInariFirstGreetingCont2.md) · `DialogOptionSelected` — "She smiles cordially as she nods with approval "Nia was right about you being a captain of…"
  - [UAFDefaultInariFirstGreetingCont3](UAFDefaultInariFirstGreetingCont3.md) · `DialogOptionSelected` — "She steps aside and gestures towards the window and the view behind her. From where you ar…"
  - [UAFDefaultInariFirstGreetingCont4](UAFDefaultInariFirstGreetingCont4.md) · `DialogOptionSelected` — ""It took us years to elevate this station to the paradise we live in now and the queen has…"
  - [UAFDefaultInariGreeting](UAFDefaultInariGreeting.md) · `PickGreeting` — "You wait for your turn to be called in when the secretary finally tells you that Inari may…"
  - [UAFDefaultInariContinueNormal](UAFDefaultInariContinueNormal.md) · `DialogOptionSelected` — "Inari looks at you professionally "Greetings to you captain $playerName, what is it you wi…"
  - [UAFDefaultInariContinueFriendly](UAFDefaultInariContinueFriendly.md) · `DialogOptionSelected` — "You watch Inari quickly fix up her uniform as you enter. "Apologise captain, just doing my…"
  - [UAFDefaultInariContinueCordial](UAFDefaultInariContinueCordial.md) · `DialogOptionSelected` — "She turns to you with a joyful smile, her tail shoot up in excitement when she notices you…"
- _END Inari Conv_

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$player.UAFNiaRecommendation` | – | [UAFDefaultInariFirstGreeting](UAFDefaultInariFirstGreeting.md), [UAFDefaultInariGate](UAFDefaultInariGate.md), [UAFDefaultInariGreeting](UAFDefaultInariGreeting.md) |
| `$player.metUAFInari` | [UAFDefaultInariFirstGreetingCont](UAFDefaultInariFirstGreetingCont.md), [UAFDefaultInariFirstGreetingCont2](UAFDefaultInariFirstGreetingCont2.md), [UAFDefaultInariFirstGreetingCont3](UAFDefaultInariFirstGreetingCont3.md), [UAFDefaultInariFirstGreetingCont4](UAFDefaultInariFirstGreetingCont4.md) | [UAFDefaultInariFirstGreeting](UAFDefaultInariFirstGreeting.md), [UAFDefaultInariGreeting](UAFDefaultInariGreeting.md) |
