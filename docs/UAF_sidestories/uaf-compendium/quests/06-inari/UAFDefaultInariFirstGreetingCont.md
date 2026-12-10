# UAFDefaultInariFirstGreetingCont

_Quest line: Inari conversations · rules.csv row 884 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultInariFirstGreetingCont`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `InariGreetingCont`.
- **Reached from:**
  - [UAFDefaultInariFirstGreeting](UAFDefaultInariFirstGreeting.md) (option: "Continue")

## Conditions and variables checked

```
$option == InariGreetingCont
```

Variables / flags checked: `$option`

Variables / flags set:

```
$player.metUAFInari = true
```

## Text shown

> What sits behind that futuristic desk was a woman with hair that was lush, sunrise-gold hair, an elegant face that gives off a tender smile, a fit well-formed figure with a close-fitting uniform that appears to be custom-made compared to the standard uniforms you have seen so far, and a personality radiates with ladylike temperament. You get a good look at her features and what was more baffling was that this woman that sits before you has both large pointed ears and a very soft, fluffy, well-groomed tail that swings left and right casually like a fox; similar to her hair color. She suddenly clears her throat and sits straight to address you.
>
> "Welcome $playerName, I have heard of a freelance captain rising in popularity within the UAF, My files describe you to be steadfast and courageous at your best when the situation demands it with a more loose connection with the other factions, truly a free spirit compared to the other ruling factions of the universe."

## Images shown

- Portrait of `(active person)`

## Player options

- **"Continue"** (`InariGreetingCont2`)
  - Leads to: [UAFDefaultInariFirstGreetingCont2](UAFDefaultInariFirstGreetingCont2.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual
$player.metUAFInari = true
```
