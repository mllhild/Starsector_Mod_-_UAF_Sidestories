# UAFBarLingeringEchoesBarAfterReady2

_Quest line: Lingering Echoes (Lyora), Davos 'The Crow', Mimic bounty, Black Sorceress / Lingering Echoes main and Lyora · rules.csv row 1622 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFBarLingeringEchoesBarAfterReady2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_LingeringEcho_Continue3`.
- **Reached from:**
  - [UAFBarLingeringEchoesBarAfterReady](UAFBarLingeringEchoesBarAfterReady.md) (option: ""..."")

## Conditions and variables checked

```
$option == UAF_LingeringEcho_Continue3
```

Variables / flags checked: `$option`

## Text shown

> "We have confirmed sightings of the target fleet. They’re currently lingering around Caeli. They were last spotted coming in from the Flashpoint Corridor, at the northern outer ring of the Caeli system."
>
> The Commodore is shocked when she hears it, her eye widening. "Caeli?! That close? How come STRACOM failed to notify us much sooner?" 
>
> Naggy goes through the pages again and again, double checking between the past and present intel reports. "STRACOM didn't fail us. I’m sure they’re as clueless as us. Persephone wouldn’t allow such a mistake."
>
> Lyora asks with a raised eyebrow. "Then what about Solvernia? Is she aware of such a threat being so close to New Aurora?"
>
> Naggy furrows his brows in suspicion. "As far as I’m aware, the Warrior Princess was not aware of this. She would’ve said something to me a long time ago if she knew. So far, only you, the Starfarer, and I know about this. Something isn’t right but we can’t risk alerting the others at the risk of an intelligence leak."

## Images shown

_No image change._

## Player options

- **""Tell me more about this target.""** (`UAF_LingeringEcho_MoreIntel`)
  - Leads to: [UAFBarLingeringEchoesBarMoreInfoAboutTarget](UAFBarLingeringEchoesBarMoreInfoAboutTarget.md), [UAFBarLingeringEchoesBarMoreInfoAboutTargetAlt](UAFBarLingeringEchoesBarMoreInfoAboutTargetAlt.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "at the northern outer ring of the Caeli system"
BeginMission UAFLingeringEchoesMission
```
