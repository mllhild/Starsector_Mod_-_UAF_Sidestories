# UAFTouristWarMemorialInteriorMiddlePlaqueFirstVisit

_Quest line: Favonius: affiliate program and war memorial / Tourism war memorial · rules.csv row 1236 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFTouristWarMemorialInteriorMiddlePlaqueFirstVisit`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFWarMemorialMiddlePlaqueOption`.
- **Reached from:**
  - [UAFTouristWarMemorialVisit](UAFTouristWarMemorialVisit.md) (option: "The plaque in the middle")

## Conditions and variables checked

```
$option == UAFWarMemorialMiddlePlaqueOption
!$player.UAFWarMemorialMiddlePlauqeFirstVisit
```

Variables / flags checked: `$option`, `$player.UAFWarMemorialMiddlePlauqeFirstVisit`

Variables / flags set:

```
$player.UAFWarMemorialMiddlePlauqeFirstVisit = true
```

## Text shown

> In the center of the room is a plaque detailing the history of the Tourism War. Apparently two different core worlders were at odds with each other over a popular stand… (seriously?) When hostility broke out, both sides called in reinforcements, which met in orbit and engaged each other. Stray shots damaged ships from other factions, dragging them into the conflict. The sheer number of ships wrecked caused massive damage to the planet as debris fell out of orbit and came crashing down on the resort world…
>
> You shake your head at the sheer absurdity of the story. Thankfully, it seems the UAF was able to get everything under control again. For now at least.

## Images shown

_No image change._

## Player options

- **"Return"** (`UAFWarMemorialInteriorVisitOptionMain`)
  - Leads to: [UAFTouristWarMemorialVisit](UAFTouristWarMemorialVisit.md)
  - Availability: always shown

## Full script

```
$player.UAFWarMemorialMiddlePlauqeFirstVisit = true
AdjustRep uaf 1
```
