# UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont1

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1659 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFLingeringEchoesMissionReturnToNewAurora_BarEventConvergeCont1`.
- **Reached from:**
  - [UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont](UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont.md) (option: ""..."")

## Conditions and variables checked

```
$option == UAFLingeringEchoesMissionReturnToNewAurora_BarEventConvergeCont1
```

Variables / flags checked: `$option`

## Text shown

> Vice Admiral Naggy raises a question. "Could these entities be some variant of the Remnants? Or the new ‘threats’ that come from the Abyssal Shore beyond the Caeli System?" A holographic display lights up, showing the mapped regions around Auroran space. He points his finger towards the western side of Caeli.
>
> "No… it can’t be." Lyora shakes her head, recalling the fight. "They may have been ghostly but they fought like we did. UAF doctrine at its basic."
>
> "The commodore is correct, they are something different. An entity that can accurately replicate technology and organisms indistinguishable from the originals has found its way here." Crow's voice is cold and callous.
>
> Mantis raises her head, revealing a cold stare. Her dark blue eyes are placid, gazing toward an unknown horizon.

## Images shown

- Conversation with (portrait) `uaf_admiral_naggy_na`
- Second portrait `uaf_commodore_lyora`
- Third portrait `uaf_rear_admiral_davos_tamor`

## Player options

- **"Continue"** (`UAFLingeringEchoesMissionReturnToNewAurora_BarEventConvergeCont2`)
  - Leads to: [UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont2](UAFBarLingeringEchoesReturnToNewAuroraDebriefConvergeCont2.md)
  - Availability: always shown

## Full script

```
BeginConversation uaf_admiral_naggy_na true true
ShowSecondPerson uaf_commodore_lyora
ShowThirdPerson uaf_rear_admiral_davos_tamor
```
