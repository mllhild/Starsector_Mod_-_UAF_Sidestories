# UAFNiaAskAccessOmniscanAcquiredB

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Access levels 1-3 and Omniscan · rules.csv row 834 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFNiaAskAccessOmniscanAcquiredB`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFNiaAskAccessOmniscanB`.
- **Reached from:**
  - [UAFNiaAskAccessOmniscanAcquired](UAFNiaAskAccessOmniscanAcquired.md) (option: "Go towards the docking bay")

## Conditions and variables checked

```
$option == UAFNiaAskAccessOmniscanB
```

Variables / flags checked: `$option`

Variables / flags set:

```
unset $player.UAFAcquireResonatorStart
unset $player.UAFAcquiredResonator
```

## Text shown

> "Here at last." You can see the figure of The Administrator already waiting on the docking bay with some of her fully armed bodyguards. "I do this because I trust that you won't misuse this ability." She stares at you and continues, she gets inside the eyeseau towards the command room and promptly activates the dormant function of Eyeseau. 
>
> Not long after, a message appears on the screen. "Omniscan Activated!"
>
> "Remember, with this, I placed a great amount of my trust in you, don't let me down." She gets off the command room and left you with the new feature.

## Images shown

_No image change._

## Player options

- **"Thank her"** (`UAFNiaAskAccessOmniscanDone`)
  - Leads to: [UAFNiaAskAccessOmniscanAcquiredC](UAFNiaAskAccessOmniscanAcquiredC.md)
  - Availability: always shown

## Full script

```
AddAbility uaf_omniscan
unset $player.UAFAcquireResonatorStart
unset $player.UAFAcquiredResonator
```
