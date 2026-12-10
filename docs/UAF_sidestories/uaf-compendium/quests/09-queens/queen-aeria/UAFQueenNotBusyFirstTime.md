# UAFQueenNotBusyFirstTime

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1186 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenNotBusyFirstTime`

## How it starts / trigger

- **Trigger:** `BusyCheck`
- **Reached from:**
  - [UAFQueenGateOK](UAFQueenGateOK.md) (script: "FireBest BusyCheck")

## Conditions and variables checked

```
!$global.isQueenBusy
!$player.metUAFQueen
```

Variables / flags checked: `$global.isQueenBusy`, `$player.metUAFQueen`

Variables / flags set:

```
$player.metUAFQueen = true
```

## Text shown

> You knocked on the door three times and waited until a voice from within broke the silence. 
>
> "Ingress." The Permaisuri sang in sync with the door's locks as it clicked open. Stepping inside, you felt an acoustic difference between the Monarch's office and the rest of the building. Everything in the room was shaped and positioned perfectly in order to resonate with her voice's cloudlike tones. "Welcome to New Aurora, $playerName. It's a true joy to meet the selfless ally of the Federation I've heard so much about this cycle. In fact, you've been surprising me ever since your first flights in our systems. I would be delighted to work more closely with you from now on."
>
> "If you haven't already, please feel free to visit Favonius and take a moment to relax. There is an ongoing program there to help fellow starfarers take their minds off the stress of hyperspace, and the ice cream is the most coveted in this or any other universe." Aeria said and opened up a map, pointing at a water world not far from the Aoi system.
>
> "Now, is there something I can help you with?"
> OR
> Upon your visit, you're escorted to a different door entirely. On the way, her assistant explains a code of conduct. He teaches proper etiquette while having an audience with the Permaisuri, and though some are quite flamboyant, those of the military are ones you are all too familiar with. He leaves you at a door, simple and ornate in contrast to the first wooden door you saw on the planet.
>
> You enter, as two of her Royal Guards. The room has the scent of freshly baked biscuits, a vase of flowers brightens up the room. The Auroran queen is engrossed in her work, stacks of paper and folders stand upon her desk. You hear the scratching of the pen as she commits herself to it. She glances up at you, stopping herself.
>
> "I apologize that I kept you waiting. Please, have a seat." She gestures to one of two chairs directly in front of her desk.
> The two of you have idle chatter and while it is mostly you doing the talking, she listens earnestly to your weals and woes. An hour is instantly gone and soon you are escorted back to your ship, the memory of baked biscuits and a scratching pen still lingering in your mind.

_`OR` lines separate random variants; the game shows one of them._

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
$player.metUAFQueen = true
```
