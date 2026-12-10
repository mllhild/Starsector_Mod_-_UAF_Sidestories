# UAFAlexandraClaimMaxRepRespB

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Max rep reward: Cherry Vanguard · rules.csv row 1145 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraClaimMaxRepRespB`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAlexandraClaimMaxRepCont1`.
- **Reached from:**
  - [UAFAlexandraClaimMaxRepResp](UAFAlexandraClaimMaxRepResp.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFAlexandraClaimMaxRepCont1
$id == uaf_alexandra
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "This is a Cherry Vanguard-class freighter. It will move anything, anywhere. Trust me, you wouldn't believe how big this thing is until you've seen the inside of her hollow cargo bays!" she said proudly with a wide smirk on her face. "I bet you din't know this but she is THE ship that brought us into the Sector with Solvernia as our guardian angel. The Cherry Vanguard is also capable of carrying anything and nearly everything you could possibly imagine, realistically speaking of course!"
>
> Get me $global.uafg_price credits, and her capacity, and prestige, is yours."
>
> OOC // Temporary end-game ship purchase offer for player, this will be removed when the mod's campaign is ready.

## Images shown

_No image change._

## Player options

- **"Buy it for $global.uafg_price credits"** (`UAFAlexandraClaimMaxRepBuy`)
  - Leads to: [UAFAlexandraClaimMaxRepRespBuy](UAFAlexandraClaimMaxRepRespBuy.md)
  - Availability:
    - set disabled by [UAFAlexandraClaimMaxRepDisableifNeeded](UAFAlexandraClaimMaxRepDisableifNeeded.md) when `$player.credits < $global.uafg_price; $id == uaf_alexandra`
    - tooltip: "You do not have enough credits."
- **""Maybe next time.""** (`UAFAlexandraClaimMaxRepReject`)
  - Leads to: [UAFAlexandraClaimMaxRepRespCancel](UAFAlexandraClaimMaxRepRespCancel.md)
  - Availability: always shown

Also runs: `FireBest UAFCheckAlexandraMaxRepBuyDisable` → [UAFAlexandraClaimMaxRepDisableifNeeded](UAFAlexandraClaimMaxRepDisableifNeeded.md)

## Full script

```
UAFReputationRewards SHOW_SHIP
FireBest UAFCheckAlexandraMaxRepBuyDisable
```
