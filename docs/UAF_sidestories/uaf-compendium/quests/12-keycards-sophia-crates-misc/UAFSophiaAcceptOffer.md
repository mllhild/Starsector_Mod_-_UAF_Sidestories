# UAFSophiaAcceptOffer

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1570 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSophiaAcceptOffer`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_sophia_drink_accept`.
- **Reached from:**
  - [UAFSophiaEncounter](UAFSophiaEncounter.md) (option: "Accept her drink")

## Conditions and variables checked

```
$option == uaf_sophia_drink_accept
```

Variables / flags checked: `$option`

## Text shown

Extra text added by script:

```
AddText "Ahh glad to hear. I knew you were an intresting person ,starfarer. Barman, for us two strongest drinks you have."
AddText "While you both wait for drinks you stare at that woman, basically ordered a drink, for you. There is but one question pondering your mind"
```

## Images shown

_No image change._

## Player options

- **"Who are you?"** (`uaf_sophia_introduce`)
  - Leads to: [UAFSophiaAskedForDetails](UAFSophiaAskedForDetails.md)
  - Availability: always shown

## Full script

```
AddText "Ahh glad to hear. I knew you were an intresting person ,starfarer. Barman, for us two strongest drinks you have."
AddText "While you both wait for drinks you stare at that woman, basically ordered a drink, for you. There is but one question pondering your mind"
```
