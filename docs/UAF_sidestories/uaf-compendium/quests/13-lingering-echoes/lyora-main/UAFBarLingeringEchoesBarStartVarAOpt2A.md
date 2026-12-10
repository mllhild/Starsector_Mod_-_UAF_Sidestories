# UAFBarLingeringEchoesBarStartVarAOpt2A

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1613 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesBarStartVarAOpt2A`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_Lingering_Echoes_GreetingB`.
- **Reached from:**
  - [UAFBarLingeringEchoesBarStartVarA](UAFBarLingeringEchoesBarStartVarA.md) (option: ""Ah... I think I know where this is going."")

## Conditions and variables checked

```
$option == UAF_Lingering_Echoes_GreetingB
```

Variables / flags checked: `$option`

## Text shown

> "Oh my, you can sense it already can't you? It’s almost as if you can tell there’s so much more than just enjoying the beverages here, isn't there? You’re pretty sharp, I'll give you that." The golden-haired woman smirks, looking impressed. She seems to feel optimistic about you.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAF_LingeringEcho_Greeting_Continue`)
  - Leads to: [UAFBarLingeringEchoesBarAfterStart](UAFBarLingeringEchoesBarAfterStart.md)
  - Availability: always shown

## Full script

```
#UAFLingeringEchoesTextHandle UAF_Ahh_Shit_Here_We_Go_Again
```
