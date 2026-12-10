# UAFQueenPhoningMoney

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1191 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenPhoningMoney`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFQueenPayphoneMoney`.
- **Reached from:**
  - [UAFQueenIsBusyOpt2](UAFQueenIsBusyOpt2.md) (option: "Offer a huge sum of credits for an emergency meeting.")

## Conditions and variables checked

```
$id == uaf_queen
$option == UAFQueenPayphoneMoney
$player.UAFQueenPhoneMoneyFT
```

Variables / flags checked: `$id`, `$option`, `$player.UAFQueenPhoneMoneyFT`

## Text shown

> Lying, you told the secretary that you must meet the Permaisuri at once, stating that it was an emergency. After a long sigh of reluctance, he allowed you to transfer a huge sum of credits into a government account, then informed you to wait for her at the lounge. 
>
> After about half an hour, royal staff and security flooded the entrance. Aeria Charlotte emerged from the crowd and tacitly instructed them to wait as she crossed the room to you to address you alone. "Hello there, $playerName. I would appreciate if you make this quick as I have business to attend to. Is there something I can help you with?"

## Images shown

- Portrait of `(active person)`

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
ShowPersonVisual
FireAll PopulateOptions
AddRemoveCommodity credits -100000
```
