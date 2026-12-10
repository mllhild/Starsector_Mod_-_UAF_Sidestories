# UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont2

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 547 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont2`.
- **Reached from:**
  - [UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont1](UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont1.md) (option: "Observe her carefully")

## Conditions and variables checked

```
$option == UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont2
```

Variables / flags checked: `$option`

## Text shown

> She picks it up, however, she fumbles and thus drops more tools from her pocket. "Oops, my bad. Hehe..." Feigning ignorance about her earlier clumsiness, she continues to fumble. This time it's a Leucotome - a surgical instrument used for performing leucotomies (also known as lobotomies) and other forms of psychosurgery.
>
> Now, you start to feel in danger. Why would anyone carry a tool like that? You begin to devise your escape while she is occupied.

## Images shown

_No image change._

## Player options

- **"Run and don't look back"** (`UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont3`)
  - Leads to: [UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont3](UAFMysteriousKittenChaseMiddleAreaPathDeadEndAltCont3.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "lobotomy"
```
