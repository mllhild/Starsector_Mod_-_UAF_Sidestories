# UAFRoboQueenClaimMaxRepRespB2

_Quest line: Queen Aeria and Roboqueen / Max rep rewards (Queen, Novaeria) and Neuko core exchange · rules.csv row 1531 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueenClaimMaxRepRespB2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFRoboQueenClaimMaxRepCont21`.
- **Reached from:**
  - [UAFRoboQueenClaimMaxRepResp2](UAFRoboQueenClaimMaxRepResp2.md) (option: ""Continue."")

## Conditions and variables checked

```
$option == UAFRoboQueenClaimMaxRepCont21
$id == uaf_roboqueen
```

Variables / flags checked: `$id`, `$option`

## Text shown

> She then floats downward elegantly until her feet touches the floor and walks towards you, moving past the hologram to talk to you in person. "The Roria Esvernia is a cancelled battleship project that were drafted during the Battle of Aurora. You may have heard about the rivalry between Reisen and Fusoreina to compete and eventually selected as the Auroran Federation's mainstay battleship. She is the third one, dare I say - the forgotten rival. Its uniqueness proved to be the downfall of the project as the Navy preferred something more simpler like the Reisen." 
>
> "This unit however, are well aware of its potential usefulness thanks to the said uniqueness. With enough support and ship screens, The built-in Meitou Edge Type 4 quad-barreled energnized cannons can deliver untold amount of destruction with deadly accuracy so long as it keep its distance fairly from active combat. Its also fairly mobile for a ship of its size. You will need at least $global.uafg_price credits to requisition this assault battleship to your cause." 
>
> The choice is yours, will you purchase the experimental warship?

## Images shown

_No image change._

## Player options

- **"Buy it for $global.uafg_price credits and 3 story points."** (`UAFRoboQueenClaimMaxRepBuy2`)
  - Leads to: [UAFRoboQueenClaimMaxRepRespBuy2](UAFRoboQueenClaimMaxRepRespBuy2.md)
  - Availability:
    - set disabled by [UAFRoboQueenClaimMaxRepDisableifNeeded2](UAFRoboQueenClaimMaxRepDisableifNeeded2.md) when `$player.credits < $global.uafg_price; $id == uaf_roboqueen`
    - set disabled by [UAFRoboQueenClaimMaxRepDisableifNeeded2SP](UAFRoboQueenClaimMaxRepDisableifNeeded2SP.md) when `!UAFPlayerFleet checkStoryPoint 3; $id == uaf_roboqueen`
    - tooltip: ""
    - tooltip: "You do not have enough story points."
- **""Understood, don't be a stranger - starfarer.""** (`UAFRoboQueenClaimMaxRepReject2`)
  - Leads to: [UAFRoboQueenClaimMaxRepRespCancel2](UAFRoboQueenClaimMaxRepRespCancel2.md)
  - Availability: always shown

Also runs: `FireBest UAFCheckRoboQueenMaxRepBuyDisable2` → [UAFRoboQueenClaimMaxRepDisableifNeeded2](UAFRoboQueenClaimMaxRepDisableifNeeded2.md), [UAFRoboQueenClaimMaxRepDisableifNeeded2SP](UAFRoboQueenClaimMaxRepDisableifNeeded2SP.md)

## Full script

```
UAFReputationRewards SHOW_SHIP
SetOptionColor UAFRoboQueenClaimMaxRepBuy2 "159,233,125,255"
FireBest UAFCheckRoboQueenMaxRepBuyDisable2
```
