# UAFRoboQueenChatResponseFriendly

_Quest line: Queen Aeria and Roboqueen / Roboqueen conversations · rules.csv row 1174 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueenChatResponseFriendly`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_VNS_Converse`.
- **Reached from:**
  - [VNSectorChatInd](../../05-nia-vnsector-hub/chat-and-questions/VNSectorChatInd.md) (option: "<Chat>") _[Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions]_

## Conditions and variables checked

```
$option == UAF_VNS_Converse score:100
$id == uaf_roboqueen
UAFRelationCheck ">" 49
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> On a walk around Lunamun...
>
> "$playerName, what logic drives your decisions?" AER-1A turns to you with robotic precision. Her blank visor, void of all holograms, seems judging, as if seeing past and through you to an unknown depth and degree that only she was capable of.
>
> "Your exponential growth is only matched by your equally exponential impact on the space you inhabit. Such a tenacious variable is exceedingly rare in this hostile environment."
> OR
> As you enjoy your visit to Lunamun, you, AER-1A, and your security team find yourselves in one of Lunamun’s cafés. A vast dome of metal bars and transparent triangular panels gives you an excellent view of Lunamun’s surface. Like a beautiful gem, New Aurora slowly turns on its axis, a blue sphere with layers of green and white glistening off in the distance.
>
> "$playerName, what do you think of New Aurora? Do you find it beautiful? Idyllic? Or perhaps you detest its naiveté, its weakness?"
>
> AER-1A is looking directly at you, still floating perfectly in mid-air.
>
> "Why do you choose to side with the UAF? Is it because of idealism? A sense of purpose? Or are your motivations more… pragmatic? Mercenary?"
> OR
> AER-1A walks you through a Neuko storage facility. Rows of inactive Neukos are standing by in maintenance. You notice that instead of being a single assembled construct, Neukos are instead a collection of major components loosely connected by ball joints. They seem to be held together through magnetism, with no body part actually making contact with one another.
>
> "As you can see, the modularity of the Neukos ensures ease of maintenance and customizability, ensuring cost-efficiency and market satisfaction."
>
> Curious, you ask why she would show you a valuable trade secret. As if expecting this, she responds.
>
> "Because I wish to ask you to what extent do you consider yourself… you. How would you define the existence that is $playerName? What experiences and components make up the entity known as the starfarer?"
> OR
> "$playerName." AER-1A hovers toward you. "It is good to see you. May I request I speak with you alone?"
>
> You sense your security team tense up.
>
> "Worry not. We’ll only need to be a few paces away, and I request you momentarily disable your commlink with your security team."
>
> Though you feel uneasy, the numbers difference is quite clear. With some reluctance you accompany the Neuko, your footsteps heavy during the walk. You and AER-1A move a few paces away, still very much within view, and therefore within shooting distance, of your security team.
>
> "I will ask of you a favor. Do check in with the Permaisuri from time to time. Even if when you have become old and frail, do visit her until you are no longer able."
> OR
> You and AER-1A are overlooking a city center, the multi-colored fluorescence saturating the urban landscape and the surrounding rocky terrain. You and your team had just finished having lunch at a nearby Lunamun restaurant when AER-1A said she wanted to take you somewhere.
>
> From atop an observation deck, it provides a perfect vantage point toward the city and its people. Most citizens forego traveling outside in vacuum-sealed suits and instead travel within the interiors. Tunnels and sealed walkways bridge the structures together. For extensive travel, a subway system connects even the most distant of facilities. Occasionally, you see the odd maintenance unit or military patrol. The city seemed practically deserted from the outside. You ask AER-1A why she brought you here.
>
> "I wanted to see your reaction." AER-1A had no holograms conveying emotions. "I’ve heard it described as beautiful. Appealing locations according to my research can incite dynamic reactions in humans."
>
> "Am I trying to quantify beauty?" She utters your question precisely as you are about to ask it, as though she were reading your mind. "No. Seeing the elation on those I bring here is part of my purpose. It is a capacity I was designed for."
>
> "Who designed you?"
>
> "I’m sorry, $playerName. That is classified. Though I thank you for your concern."
>
> You and AER-1A take in the scenery.

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
