# UAFSophiaAskedForDetails5

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1575 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSophiaAskedForDetails5`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_sophia_more_info`.
- **Reached from:**
  - [UAFSophiaAskedForDetails4](UAFSophiaAskedForDetails4.md) (option: "What is offer then?")

## Conditions and variables checked

```
$option == uaf_sophia_more_info
```

Variables / flags checked: `$option`

## Text shown

Extra text added by script:

```
AddText " would like to join your ranks as one of your colony administrators. I already have vast knowledge of lost technologies of the Domain, which would be very beneficial to you."
AddText "I do not require your money. I am merely a scientist first and foremost. You simply giving me the ability to chase after technology is already a reward."
```

## Images shown

_No image change._

## Player options

- **"Accept"** (`uaf_sophia_accept`)
  - Leads to: [UAfFSophiaAccept](UAfFSophiaAccept.md)
  - Availability: always shown
- **"Refuse"** (`uaf_sophia_refuse`)
  - Leads to: [UAFSophiaDecline](UAFSophiaDecline.md)
  - Availability: always shown

## Full script

```
AddText " would like to join your ranks as one of your colony administrators. I already have vast knowledge of lost technologies of the Domain, which would be very beneficial to you."
AddText "I do not require your money. I am merely a scientist first and foremost. You simply giving me the ability to chase after technology is already a reward."
UAFSophiaSkillDisplay
```
