# Ice Cream Red Flag event and Mayu: Mei Yu / Nonayen hidden rewards

_[Ice Cream Red Flag event and Mayu](../README.md) · [All quest lines](../../README.md)_

## Flow chart

**How to read the chart:** green rounded boxes are entry points (the game event that starts it). Boxes are rules.csv events. Solid arrows are player options (the label is the option text). Dotted arrows through a ⚙ hexagon are script calls (`FireBest`/`FireAll <trigger>`): the source runs that trigger, and the rules that trigger can match hang below it (the rule whose conditions fit is the one that runs). Hexagons marked ↺ are shared menu triggers (for example `PopulateOptions` re-shows the current menu). Red boxes close the dialog. Flag-shaped boxes marked ↗ are events in another chart, part or quest line. Large parts are split into several charts following the developer's section comments.

_Node names drop the shared prefix `mayuUAFHiddenReward` (so `mayuUAFHiddenRewardXyz` shows as `Xyz`)._

```mermaid
flowchart TD
  n0["Start"]
  n1["mayuUAFHiddenReward"]
  n2["Begin"]
  n3["Cont"]
  n4["Cont1"]
  n5["Cont2"]
  n6["Cont3"]
  n7["ContEnd"]
  n8["2Start"]
  n9["mayuUAFHiddenReward2"]
  n10["2Begin"]
  n11["2Cont"]
  n12["2Cont1"]
  n13["2ContEnd"]
  s0(["▶ Trigger: PopulateOptions"])
  s0 --> n0
  s0 --> n8
  n0 -->|"She has something to discuss with you"| n1
  n1 -->|"#quot;What do you mean?#quot;"| n2
  n2 -->|"#quot;Really?#quot;"| n3
  n3 -->|"Open the file"| n4
  n4 -->|"Continue"| n5
  n5 -->|"#quot;The ship looks unique and strong, indeed.#quot;"| n6
  n6 -->|"Thank her and leave"| n7
  n8 -->|"Ask about the Nonayen (YRN)'s Blueprint"| n9
  n9 -->|"#quot;So, I can have it?#quot;"| n10
  n10 -->|"Accept the file transfer"| n11
  n11 -->|"#quot;I will and thank you.#quot;"| n12
  n12 -->|"Leave"| n13
  classDef endNode fill:#f9d6d5,stroke:#b03a2e
  classDef startNode fill:#d5f5e3,stroke:#1e8449
  class n7,n13 endNode
  class s0 startNode
```


## Events

- **Nonayen**
  - [mayuUAFHiddenRewardStart](mayuUAFHiddenRewardStart.md) · `PopulateOptions`
  - [mayuUAFHiddenReward](mayuUAFHiddenReward.md) · `DialogOptionSelected` — ""Did you know that you are the top patron of our orbital works?"…"
  - [mayuUAFHiddenRewardBegin](mayuUAFHiddenRewardBegin.md) · `DialogOptionSelected` — ""That means, I want to reward you for your contributions and patronage."…"
  - [mayuUAFHiddenRewardCont](mayuUAFHiddenRewardCont.md) · `DialogOptionSelected` — ""Yes, the reward is a prototype ship called Nonayen-class capital ship. I'll send you the …"
  - [mayuUAFHiddenRewardCont1](mayuUAFHiddenRewardCont1.md) · `DialogOptionSelected` — "The complete details of Nonayen and its technical data and specification has been laid out…"
  - [mayuUAFHiddenRewardCont2](mayuUAFHiddenRewardCont2.md) · `DialogOptionSelected` — ""What do you think? I believe she will be a great help to your fleet and to the federation…"
  - [mayuUAFHiddenRewardCont3](mayuUAFHiddenRewardCont3.md) · `DialogOptionSelected` — ""That's true. I already sent an order to the staff of our shipyard; they will send you the…"
  - [mayuUAFHiddenRewardContEnd](mayuUAFHiddenRewardContEnd.md) · `DialogOptionSelected`
- **Nonayen BP**
  - [mayuUAFHiddenReward2Start](mayuUAFHiddenReward2Start.md) · `PopulateOptions`
  - [mayuUAFHiddenReward2](mayuUAFHiddenReward2.md) · `DialogOptionSelected` — "Mei Yu tilts her head and answers. "The Nonayen's blueprint? I guess you are more than qua…"
  - [mayuUAFHiddenReward2Begin](mayuUAFHiddenReward2Begin.md) · `DialogOptionSelected` — ""Of course!" She smiles in response. "The Auroran High command gave me authorization to ha…"
  - [mayuUAFHiddenReward2Cont](mayuUAFHiddenReward2Cont.md) · `DialogOptionSelected` — "After a short while, the Nonayen's blueprint data has been successfully transferred to you…"
  - [mayuUAFHiddenReward2Cont1](mayuUAFHiddenReward2Cont1.md) · `DialogOptionSelected` — ""You are welcome! Know that we expect more greater things from you, captain." She gives yo…"
  - [mayuUAFHiddenReward2ContEnd](mayuUAFHiddenReward2ContEnd.md) · `DialogOptionSelected`
- _END Mayu Comm Channel_

## Flags and variables

| Variable / flag | Set in | Checked in |
|---|---|---|
| `$MeiYuPresent1` | [mayuUAFHiddenReward](mayuUAFHiddenReward.md) | [mayuUAFHiddenReward2Start](mayuUAFHiddenReward2Start.md), [mayuUAFHiddenRewardStart](mayuUAFHiddenRewardStart.md) |
| `$MeiYuPresent2` | [mayuUAFHiddenReward2](mayuUAFHiddenReward2.md) | [mayuUAFHiddenReward2Start](mayuUAFHiddenReward2Start.md) |
| `$market.id` | – | [mayuUAFHiddenReward2Start](mayuUAFHiddenReward2Start.md), [mayuUAFHiddenRewardStart](mayuUAFHiddenRewardStart.md) |
