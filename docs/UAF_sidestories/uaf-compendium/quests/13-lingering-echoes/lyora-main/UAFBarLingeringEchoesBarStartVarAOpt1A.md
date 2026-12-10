# UAFBarLingeringEchoesBarStartVarAOpt1A

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1612 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesBarStartVarAOpt1A`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_Lingering_Echoes_GreetingA`.
- **Reached from:**
  - [UAFBarLingeringEchoesBarStartVarA](UAFBarLingeringEchoesBarStartVarA.md) (option: ""Hello there. Pleased to meet you, ma'am."")

## Conditions and variables checked

```
$option == UAF_Lingering_Echoes_GreetingA
```

Variables / flags checked: `$option`

## Text shown

> "Woah there, kind sir. We only just met and you’re already calling me, 'madam'?" The golden-haired woman can't help but laugh. "No need to be so formal with me, Captain."

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAF_LingeringEcho_Greeting_Continue`)
  - Leads to: [UAFBarLingeringEchoesBarAfterStart](UAFBarLingeringEchoesBarAfterStart.md)
  - Availability: always shown

## Full script

```
#UAFLingeringEchoesTextHandle UAF_Lingering_Echoes_GreetingA
```
