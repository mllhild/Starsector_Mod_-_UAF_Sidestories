# UAFAlexandraClaimRepNeoyselif2

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 980 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraClaimRepNeoyselif2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAlexandraClaimNeoyselif`.
- **Reached from:**
  - [UAFAlexandraClaimRepNeoyselifInd](UAFAlexandraClaimRepNeoyselifInd.md) (option: "XL-Class Combat Freighter")

## Conditions and variables checked

```
$option == UAFAlexandraClaimNeoyselif
$id == uaf_alexandra
!$player.UAFAlexandraClaimNeoyselif
```

Variables / flags checked: `$id`, `$option`, `$player.UAFAlexandraClaimNeoyselif`

## Text shown

> "Starfarer, a word. You handled yourself well. You have earned your keep and a modicum of my trust. Do value it. It is not so easily regained once spent." Alexandra flashes her sword with a smile. "Now then, my gracious Permaisuri believes in just rewards for honest work. I am bound to follow her example."

## Images shown

- Portrait of `(active person)`

## Player options

- **"Continue"** (`UAFAlexandraClaimNeoyselifCont1`)
  - Leads to: [UAFAlexandraClaimRepNeoyselifB2](UAFAlexandraClaimRepNeoyselifB2.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual
UAFReputationRewards START_QUEST uaf_neoyselif_romeo_standard "UAFS Chocolava" 1500000
```
