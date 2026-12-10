# UAFDefaultRoboQueenDefaultFirst

_Quest line: Queen Aeria and Roboqueen / Roboqueen conversations · rules.csv row 1168 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultRoboQueenDefaultFirst`

## How it starts / trigger

- **Trigger:** `PickGreeting`
- Fired by the game or the mod's Java code whenever `PickGreeting` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_roboqueen score:100
$player.UAFQueenRecommendation
!$player.metUAFRoboQueen
```

Variables / flags checked: `$id`, `$player.UAFQueenRecommendation`, `$player.metUAFRoboQueen`

Variables / flags set:

```
$player.metUAFRoboQueen = true
```

## Text shown

> Once you were given clearance, the Automata Queen arranged to meet you in her personal observation chamber. From it, one could oversee the entire Lunamun command center. Despite the station's artificial gravity that kept you grounded, AER-1A was hovering graciously in the middle of the room several feet from the floor. Her chasis were veiled in sharp cyan light from the holographic displays orbiting her, and other faint rays from the city that the station oversaw. As the distance between the two of you closed, you had to tilt your head upwards to keep her in view.
>
> A vivid red crystal at the center of her chest caught your eye. You remember that most Auroran androids had their cores concealed and protected behind dense armor plating. If the crystal was indeed AER-1A's core, an object imperative to her survival, you wondered what its lack of protection could imply.
>
> "Welcome, Starfarer. How can the Automata Expeditionary Division be of service to you?"

## Images shown

- Portrait of `(active person)`

## Player options

_No options of its own._

Also runs: `FireAll PopulateOptions` (generic/shared menu trigger)

## Full script

```
ShowPersonVisual
FireAll PopulateOptions
AddPotentialContact
AdjustRepActivePerson WELCOMING 1
$player.metUAFRoboQueen = true
```
