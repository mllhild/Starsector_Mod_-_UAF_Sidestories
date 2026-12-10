# UAFAlexandraClaimMaxRepRespB2

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 992 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraClaimMaxRepRespB2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAlexandraClaimMaxRepCont21`.
- **Reached from:**
  - [UAFAlexandraClaimMaxRepResp2](UAFAlexandraClaimMaxRepResp2.md) (option: "Play along and continue")

## Conditions and variables checked

```
$option == UAFAlexandraClaimMaxRepCont21
$id == uaf_alexandra
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "You see that ship over there? That's Rear Admiral Persephone Natasya's flagship, the Songbird. A former Purcellyra, the first of its class chosen to be reborn as something more versatile and.. let's say.. more than just a ceremonial ship. This ship class was named in the honor of the admiral herself to commemorate her diligent service as the commanding officer of a veteran experimental strike squadron that took part during the Battle of Aurora." she explains while showing you the way to the ship's dock. "I heard a lot of rumors about her. She doesn't look nor feel right to me. I'd reckon something must've snapped her and unleashed the vengeful spirit within her.."
>
> "Anyway, I am authorized to allow you to be the first to give her some proper trial by fire. She is fresh off the dry dock as you can see with how shiny her paint jobs are even from out here. Get me $global.uafg_price credits, and I'll make the call." Alexandra said and patted you on your shoulder as she walked past and back towards her office. "...oh and don't worry about her. She isn't here, yet."

## Images shown

_No image change._

## Player options

- **"Buy it for $global.uafg_price credits and 3 story points"** (`UAFAlexandraClaimMaxRepBuy2`)
  - Leads to: [UAFAlexandraClaimMaxRepRespBuy2](UAFAlexandraClaimMaxRepRespBuy2.md)
  - Availability:
    - set disabled by [UAFAlexandraClaimMaxRepDisableifNeeded2](UAFAlexandraClaimMaxRepDisableifNeeded2.md) when `$player.credits < $global.uafg_price; $id == uaf_alexandra`
    - set disabled by [UAFAlexandraClaimMaxRepDisableifNeeded2SP](UAFAlexandraClaimMaxRepDisableifNeeded2SP.md) when `!UAFPlayerFleet checkStoryPoint 3; $id == uaf_alexandra`
    - tooltip: "You do not have enough credits."
    - tooltip: "You do not have enough story points."
- **"You changed your mind and decided not to acquire the battlecruiser just yet"** (`UAFAlexandraClaimMaxRepReject2`)
  - Leads to: [UAFAlexandraClaimMaxRepRespCancel2](UAFAlexandraClaimMaxRepRespCancel2.md)
  - Availability: always shown

Also runs: `FireBest UAFCheckAlexandraMaxRepBuyDisable2` → [UAFAlexandraClaimMaxRepDisableifNeeded2](UAFAlexandraClaimMaxRepDisableifNeeded2.md), [UAFAlexandraClaimMaxRepDisableifNeeded2SP](UAFAlexandraClaimMaxRepDisableifNeeded2SP.md)

## Full script

```
SetOptionColor UAFAlexandraClaimMaxRepBuy2 "159,233,125,255"
UAFReputationRewards SHOW_SHIP
FireBest UAFCheckAlexandraMaxRepBuyDisable2
```
