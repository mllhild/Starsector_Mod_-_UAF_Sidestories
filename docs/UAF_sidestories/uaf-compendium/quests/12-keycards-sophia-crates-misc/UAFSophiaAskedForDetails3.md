# UAFSophiaAskedForDetails3

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1573 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSophiaAskedForDetails3`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_sophia_drink`.
- **Reached from:**
  - [UAFSophiaAskedForDetails2](UAFSophiaAskedForDetails2.md) (option: "Take a sip")

## Conditions and variables checked

```
$option == uaf_sophia_drink
```

Variables / flags checked: `$option`

## Text shown

Extra text added by script:

```
AddText "Ahh, a perfectly frozen drink. There is nothing better than that, after studying for hours and hours."
AddText "But– Now it's time to talk. I have come here because I would like to discuss a certain matter with you."
```

## Images shown

_No image change._

## Player options

- **"So, what do you want to talk about?"** (`uaf_sophia_information`)
  - Leads to: [UAFSophiaAskedForDetails4](UAFSophiaAskedForDetails4.md)
  - Availability: always shown

## Full script

```
AddText "Ahh, a perfectly frozen drink. There is nothing better than that, after studying for hours and hours."
AddText "But– Now it's time to talk. I have come here because I would like to discuss a certain matter with you."
```
