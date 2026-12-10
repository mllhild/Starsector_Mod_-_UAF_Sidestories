# UAFAlexandraClaimMaxRepResp2

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 991 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraClaimMaxRepResp2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFAlexandraClaimMaxRep2`.
- **Reached from:**
  - [UAFAlexandraClaimMaxRepInd2](UAFAlexandraClaimMaxRepInd2.md) (option: "Ask about the strategic battlecruiser")

## Conditions and variables checked

```
$option == UAFAlexandraClaimMaxRep2
$id == uaf_alexandra
!$player.UAFAlexandraClaimMaxRep2
```

Variables / flags checked: `$id`, `$option`, `$player.UAFAlexandraClaimMaxRep2`

## Text shown

> "Ah, hello again $playerName, you're back already? I noticed you've been coming back to me lately for more things to do~ Perhaps, you've taken interest in me as your favorite?" Alexandra smirks and points at the calendar next to her where she marked the days you visited her. "Well, if that's the case then I have something in mind for you as a reward for your loyalty to our cause. Follow me to the space port please."

## Images shown

- Portrait of `(active person)`

## Player options

- **"Play along and continue"** (`UAFAlexandraClaimMaxRepCont21`)
  - Leads to: [UAFAlexandraClaimMaxRepRespB2](UAFAlexandraClaimMaxRepRespB2.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual
UAFReputationRewards START_QUEST uaf_yrn_songbird_flagship "UAFS Songbird" 2250000
```
