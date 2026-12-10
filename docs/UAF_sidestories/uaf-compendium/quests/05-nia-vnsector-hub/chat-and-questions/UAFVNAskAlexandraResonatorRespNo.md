# UAFVNAskAlexandraResonatorRespNo

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 709 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFVNAskAlexandraResonatorRespNo`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFVNAskResonatorOption`.
- **Reached from:**
  - [UAFVNAskAlexandraResonatorInd](UAFVNAskAlexandraResonatorInd.md) (option: ""Can I commission you for the Acoustic Resonator Device?"")

## Conditions and variables checked

```
$option == UAFVNAskResonatorOption
$id == uaf_alexandra
UAFRelationCheck "<" 20
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> "Sadly, we can't just give such experimental devices to anybody. However, if you prove yourself to be useful to the station, I may reconsider." Alexandra said while inspecting the logs given by her supervisor.
>
> You should probably come back later and ask her again when your relation with her has improved.

## Images shown

_No image change._

## Player options

- **""I see, thanks!""** (`UAFVNBackOption`)
  - Leads to: [UAFVNBack](UAFVNBack.md)
  - Availability: always shown

## Full script

```
(empty)
```
