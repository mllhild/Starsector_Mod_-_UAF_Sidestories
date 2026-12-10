# UAFAlexandraClaimRepNeoyselifB2

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 981 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraClaimRepNeoyselifB2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAlexandraClaimNeoyselifCont1`.
- **Reached from:**
  - [UAFAlexandraClaimRepNeoyselif2](UAFAlexandraClaimRepNeoyselif2.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFAlexandraClaimNeoyselifCont1
$id == uaf_alexandra
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "This freighter is the Neoyselif Romeo. A prototype 'combat freighter', she's meant to have that little extra security from pesky raiders. With engines this fast, decent armour placement, and some teeth, pirates will think twice before going after this vessel. I hope she serves you well. Consider it as a... guardian angel of sorts for your trades against the dangers of the sector. I hope we continue to do business together, starfarer. Good help is terribly hard to find."
>
> "The Neoyselif combat freighter will cost you $global.uafg_price credits. Is the price acceptable?"

Extra text added by script:

```
AddTextSmall "// Temporary end-game ship purchase offer for player. This will be removed when the mod's campaign is ready." gray
```

## Images shown

_No image change._

## Player options

- **"Buy it for $global.uafg_price credits and 3 story points"** (`UAFAlexandraClaimNeoyselifBuy`)
  - Leads to: [UAFAlexandraClaimRepNeoyselifRespBuy](UAFAlexandraClaimRepNeoyselifRespBuy.md)
  - Availability:
    - set disabled by [UAFAlexandraClaimRepNeoyselifDisableifNeeded](UAFAlexandraClaimRepNeoyselifDisableifNeeded.md) when `$player.credits < $global.uafg_price; $id == uaf_alexandra`
    - set disabled by [UAFAlexandraClaimRepNeoyselifDisableifNeeded3SP](UAFAlexandraClaimRepNeoyselifDisableifNeeded3SP.md) when `!UAFPlayerFleet checkStoryPoint 3; $id == uaf_alexandra`
    - tooltip: "You do not have enough credits."
    - tooltip: "You do not have enough story points."
- **"Decline"** (`UAFAlexandraClaimNeoyselifReject`)
  - Leads to: [UAFAlexandraClaimRepNeoyselifRespCancel](UAFAlexandraClaimRepNeoyselifRespCancel.md)
  - Availability: always shown

Also runs: `FireBest UAFCheckAlexandraNeoyselifBuyDisable` → [UAFAlexandraClaimRepNeoyselifDisableifNeeded](UAFAlexandraClaimRepNeoyselifDisableifNeeded.md), [UAFAlexandraClaimRepNeoyselifDisableifNeeded3SP](UAFAlexandraClaimRepNeoyselifDisableifNeeded3SP.md)

## Full script

```
SetOptionColor UAFAlexandraClaimNeoyselifBuy "159,233,125,255"
UAFReputationRewards SHOW_SHIP
FireBest UAFCheckAlexandraNeoyselifBuyDisable
SetTextHighlights $global.uafg_price credits
AddTextSmall "// Temporary end-game ship purchase offer for player. This will be removed when the mod's campaign is ready." gray
```
