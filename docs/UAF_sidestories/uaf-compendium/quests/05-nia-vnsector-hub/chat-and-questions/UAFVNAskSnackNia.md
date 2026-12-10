# UAFVNAskSnackNia

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 713 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFVNAskSnackNia`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFVNAskSnackOption`.
- **Reached from:**
  - [UAFVNAskSnackInd](UAFVNAskSnackInd.md) (option: ""What's your favourite snack?"")

## Conditions and variables checked

```
$option == UAFVNAskSnackOption
$id == uaf_niaauroria
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "Hmm. But of course, it would have to be the Choco Lava Cake from New Aurora. That pastry is a common dessert for our people. I think every Auroran has fond memories partaking in it with loved ones."
>
> She pauses for a beat, pondering.
>
> "It would be nice if I can share them with my staff on the station. I'd need 300 of them, but sadly I can't seem to make the time to get them myself."

## Images shown

_No image change._

## Player options

- **""I see. Thank you for indulging my curiosity.""** (`UAFVNBackOption`)
  - Leads to: [UAFVNBack](UAFVNBack.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "Choco Lava Cake", "300"
```
