# UAFAlexandraClaimMaxRepResp

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Max rep reward: Cherry Vanguard · rules.csv row 1144 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraClaimMaxRepResp`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAlexandraClaimMaxRep`.
- **Reached from:**
  - [UAFAlexandraClaimMaxRepInd](UAFAlexandraClaimMaxRepInd.md) (option: "Ask about the XXL-Class Hyper Freighter")

## Conditions and variables checked

```
$option == UAFAlexandraClaimMaxRep
$id == uaf_alexandra
!$player.UAFAlexandraClaimMaxRep
```

Variables / flags checked: `$id`, `$option`, `$player.UAFAlexandraClaimMaxRep`

## Text shown

> "Hey. I've got something that you're going to want to look at. It'll probably make your life a hell of a lot easier, and maybe even more exciting." Alexandra said with excitement in her voice as she leads you to the other side of the room. "Trust me, it'll be easier to just show you rather than describing it."

## Images shown

- Portrait of `(active person)`

## Player options

- **"Continue"** (`UAFAlexandraClaimMaxRepCont1`)
  - Leads to: [UAFAlexandraClaimMaxRepRespB](UAFAlexandraClaimMaxRepRespB.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual
UAFReputationRewards START_QUEST uaf_cherry_core_elite "UAFS Universal Hauler" 60000000
```
