# UAFDefaultNiaGreeting

_Quest line: Mysterious Kitten (cat chase minigame) · rules.csv row 479 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultNiaGreeting`

## How it starts / trigger

- **Trigger:** `PickGreeting`
- Fired by the game or the mod's Java code whenever `PickGreeting` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_niaauroria
$player.metUAFNiaAuroria
UAFRelationCheck -1 51
```

Variables / flags checked: `$id`, `$player.metUAFNiaAuroria`

Condition commands: `UAFRelationCheck`

## Text shown

> "Well, speak." The woman with a tied-up white hair appears shortly after you insert your queue ticket. She seems disinterested with you, better talk quickly.
> OR
> The woman with tied-up white hair appears after a brief static, she appears to be busy with documents can be seen piling behind her, maybe you should speak.
> OR
> The woman with tied-up white hair appears after a brief static. There are piles of documents seen behind her, but for some reason, one of the pile falls over to topple the other document piles.
>
> "Ahhh!!! Inna!!!"
> "Nya!"

_`OR` lines separate random variants; the game shows one of them._

## Images shown

- Portrait of `(active person)`

## Player options

- **"Cut the comm link"** (`cutCommLinkPolite`)
  - Leads to: standard game option (closes the comm link or returns to the market menu)
  - Availability: always shown

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
ShowPersonVisual
FireAll PopulateOptions
SetShortcut cutCommLinkPolite "ESCAPE"
SetTextHighlights "Nya!"
```
