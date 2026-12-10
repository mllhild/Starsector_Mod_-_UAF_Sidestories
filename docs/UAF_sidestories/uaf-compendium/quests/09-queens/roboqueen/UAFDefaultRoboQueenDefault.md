# UAFDefaultRoboQueenDefault

_Quest line: Queen Aeria and Roboqueen / Roboqueen conversations · rules.csv row 1169 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultRoboQueenDefault`

## How it starts / trigger

- **Trigger:** `PickGreeting`
- Fired by the game or the mod's Java code whenever `PickGreeting` runs and the conditions below are true.

## Conditions and variables checked

```
$id == uaf_roboqueen score:100
$player.UAFQueenRecommendation
$player.metUAFRoboQueen
```

Variables / flags checked: `$id`, `$player.UAFQueenRecommendation`, `$player.metUAFRoboQueen`

## Text shown

> Once you were given clearance, the Automata Queen arranged to meet you in her personal observation chamber. From it, one could oversee the entire Lunamun command center. Despite the station's artificial gravity that kept you grounded, AER-1A was hovering graciously in the middle of the room several feet from the floor. Her chasis were veiled in sharp cyan light from the holographic displays orbiting her, and other faint rays from the city that the station oversaw. As the distance between the two of you closed, you had to tilt your head upwards to keep her in view.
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
```
