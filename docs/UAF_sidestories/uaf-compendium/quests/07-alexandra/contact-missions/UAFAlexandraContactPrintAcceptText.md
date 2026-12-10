# UAFAlexandraContactPrintAcceptText

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Contact missions (extraction, dead drop, spysat, procurement) · rules.csv row 943 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraContactPrintAcceptText`

## How it starts / trigger

- **Trigger:** `ContactPrintAcceptText`
- Fired by the game or the mod's Java code whenever `ContactPrintAcceptText` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_alexandra score:100
$player.UAFNiaRecommendation
```

Variables / flags checked: `$id`, `$player.UAFNiaRecommendation`

## Text shown

> "Alright, thanks for taking one burden off of us, hopefully you'll do well."
> OR
> "I know you won't disappoint me, $playerName" She smiled at you after you accepts.
> OR
> "Best of luck! I'll be here in the station if you need me"
> OR
> "Alright, thanks. We should have a tea together sometimes in the palace" She smiles happily.

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
