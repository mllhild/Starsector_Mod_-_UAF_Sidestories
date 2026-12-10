# UAFQueenAskingPermitIceResponse

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1207 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenAskingPermitIceResponse`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFQueenPermitAskIceCream`.
- **Reached from:**
  - [UAFQueenAskingPermitIce](UAFQueenAskingPermitIce.md) (option: "Offer her the Queen's Gambit")

## Conditions and variables checked

```
$option == UAFQueenPermitAskIceCream
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.UAFNovemberSubmarketPermit = true
```

## Text shown

> The Permaisuri smiled happily when you arrived with the Queen's Gambit in hand. Despite typically being very cordial, just the sight of the coveted treat sent her bouncing around the office like a spoiled princess. 
>
> "Thank you! Did you get this all the way from Favonius?" She hardly finished the question before tasting it. You didn't bother questioning why she had a spoon in her desk. Aurora truly was a unique civilization.
>
> "Did you know the ice cream was named after me after I announced the opening of a resort world? It was nice of them to do so! Though, I'm yet to understand why they referred to it as a 'gambit'. Could it be because-" Aeria froze for a beat, then drowned whatever hostile thought she had in more ice cream. "Anyway, congratulations! You have been granted access to our November Surplus market. I hope you find our hardware to be useful to your cause."
>
> You gave your thanks to the Permaisuri and smiled until you realized her dessert was nearly finished. You figured it would probably be best to leave now, and not after the bowl was empty.

## Images shown

_No image change._

## Player options

- **"Express your grattitude and leave her to enjoy the ice cream."** (`UAFQueenAskDone`)
  - Leads to: [UAFQueenAskingPermitDone](UAFQueenAskingPermitDone.md)
  - Availability: always shown

## Full script

```
$player.UAFNovemberSubmarketPermit = true
AddRemoveCommodity uaf_vanilla_ice_cream -1
```
