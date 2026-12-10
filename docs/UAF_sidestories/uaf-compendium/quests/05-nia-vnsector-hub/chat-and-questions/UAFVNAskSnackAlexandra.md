# UAFVNAskSnackAlexandra

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 714 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFVNAskSnackAlexandra`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFVNAskSnackOption`.
- **Reached from:**
  - [UAFVNAskSnackInd](UAFVNAskSnackInd.md) (option: ""What's your favourite snack?"")

## Conditions and variables checked

```
$option == UAFVNAskSnackOption
$id == uaf_alexandra
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "I don't have a particular snack in mind, but I heard that while Choco Lava Cake from Auroria is a delicacy, their donuts are far more popular and easier to store on Nur. Sadly, as you already know, the world I'm running doesn't have the best facilities to produce them locally."
>
> "It would be quite fortunate to be able to treat 200 of my bodyguards to some nice donuts. Perhaps rewarding 500 members of my highest-performing staff with a pastry that reminds them of home would help me immensely. They deserve a good cake, wouldn't you agree?"
>
> Even when asked about herself, her mind never seemed to stray far from the welfare of her workers. Although, her attempt to get you to do all the financing and delivery is as blatant as it is good-humored.

## Images shown

_No image change._

## Player options

- **""I'll see what I can do. Thank you for your time, Lady Alexandra.""** (`UAFVNBackOption`)
  - Leads to: [UAFVNBack](UAFVNBack.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "Choco Lava Cake", "200", "500"
```
