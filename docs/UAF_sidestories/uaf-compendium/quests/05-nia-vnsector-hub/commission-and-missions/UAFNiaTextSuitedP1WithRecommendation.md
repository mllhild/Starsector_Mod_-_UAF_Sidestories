# UAFNiaTextSuitedP1WithRecommendation

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Commission, pardon, mission list · rules.csv row 852 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaTextSuitedP1WithRecommendation`

## How it starts / trigger

- **Trigger:** `CMSNTextSuitedPart1Rec`
- **Reached from:**
  - [UAFNiaAskForCommissionOptCriteriaMetRec](UAFNiaAskForCommissionOptCriteriaMetRec.md) (script: "FireBest CMSNTextSuitedPart1Rec")

## Conditions and variables checked

```
$id == uaf_niaauroria
```

Variables / flags checked: `$id`

## Text shown

> "According to the record and the papers you have submitted along with the recommendation you received from $global.UAF_RecommendationSeal, you are one of the suitable candidate to accept our commission, however, I must remind you that UAF Commission doesn't come in lightly and it's a heavy responsibility to take on.
>
> You have to remain vigilant as UAF might have more enemies than you expected should you accept this commission.
>
> Also, you are free to resign, of course, as you're just a freelance contractor and not permanently attached to the federation. Personally I wouldn't recommend backing off from your word though."

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
SetTextHighlights "$global.UAF_RecommendationSeal"
```
