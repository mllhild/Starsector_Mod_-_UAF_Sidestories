# UAFFavoniusIceCreamRedFlagEventConvergesCont8

_Quest line: Ice Cream Red Flag event and Mayu / Favonius ice cream / Red Flag event · rules.csv row 1277 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFFavoniusIceCreamRedFlagEventConvergesCont8`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `FavoniusRedFlagEventConvergeCont4`.
- **Reached from:**
  - [UAFFavoniusIceCreamRedFlagEventConvergesCont3](UAFFavoniusIceCreamRedFlagEventConvergesCont3.md) (option: "Get back in line for ice cream")

## Conditions and variables checked

```
$option == FavoniusRedFlagEventConvergeCont4
```

Variables / flags checked: `$option`

## Text shown

> As you settle down, you watch as she approaches the booth. From her bag, she produces a badge — a holoflash of some insignia, too fast to recognize. The crew reacts strangely: first confusion, then a sharp, almost fearful obedience. They hastily prepare two servings of the Queen's Gambit.
>
> After a short while, she comes to you with a gentle smile on her face. "Here! A special Queen's Gambit, just for you!" She thrusts an ice cream into your hand.

## Images shown

_No image change._

## Player options

- **""Why did they allow you to cut the line?""** (`FavoniusRedFlagEventReceiveIceCream1`)
  - Leads to: [UAFFavoniusIceCreamRedFlagEventConvergesRecieveQG1](UAFFavoniusIceCreamRedFlagEventConvergesRecieveQG1.md)
  - Availability: always shown
- **""Thank you.""** (`FavoniusRedFlagEventReceiveIceCream2`)
  - Leads to: [UAFFavoniusIceCreamRedFlagEventConvergesRecieveQG2](UAFFavoniusIceCreamRedFlagEventConvergesRecieveQG2.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "holoflash of some insignia"
```
