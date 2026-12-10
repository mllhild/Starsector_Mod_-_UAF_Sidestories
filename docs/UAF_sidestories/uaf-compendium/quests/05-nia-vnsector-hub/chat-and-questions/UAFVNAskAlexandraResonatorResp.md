# UAFVNAskAlexandraResonatorResp

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 710 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFVNAskAlexandraResonatorResp`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFVNAskResonatorOption`.
- **Reached from:**
  - [UAFVNAskAlexandraResonatorInd](UAFVNAskAlexandraResonatorInd.md) (option: ""Can I commission you for the Acoustic Resonator Device?"")

## Conditions and variables checked

```
$option == UAFVNAskResonatorOption
$id == uaf_alexandra
UAFRelationCheck ">" 19
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

Variables / flags set:

```
$player.UAFAcquiredResonator = true
```

## Text shown

> "Sure thing, since you have proved yourself useful to the station, I'll gladly help you procure the item." Alexandra whispers to one of her bodyguards, who promptly activated a communication device on their person, relaying contingency codes to their peers.
>
> "Please reclaim it from the General Commissioner. I gave them a heads-up." Alexandra smiles at you.

Extra text added by script:

```
AddTextSmall "You've acquired The Acoustic Resonator." highlight
```

## Images shown

_No image change._

## Player options

- **""Thank you!""** (`UAFVNBackOption`)
  - Leads to: [UAFVNBack](UAFVNBack.md)
  - Availability: always shown

## Full script

```
$player.UAFAcquiredResonator = true
SetTextHighlightColors story
AddTextSmall "You've acquired The Acoustic Resonator." highlight
```
