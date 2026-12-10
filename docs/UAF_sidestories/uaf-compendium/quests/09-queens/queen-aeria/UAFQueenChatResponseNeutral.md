# UAFQueenChatResponseNeutral

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1219 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenChatResponseNeutral`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_VNS_Converse`.
- **Reached from:**
  - [VNSectorChatInd](../../05-nia-vnsector-hub/chat-and-questions/VNSectorChatInd.md) (option: "<Chat>") _[Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions]_

## Conditions and variables checked

```
$option == UAF_VNS_Converse score:100
$id == uaf_queen
UAFRelationCheck ">" 0
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> "My apologies, starfarer. My schedule doesn't allow for idle chatter for the time being. Anything else you have in mind?"
> OR
> "What can the United Auroran Federation do for you, starfarer?" The blue haired queen asks, looking at you.
> OR
> "Have you visited New November City yet? It is the crown jewel of our little civilization out here in this side of the Persean Sector. We have dedicated tourism and commercial zones for outsiders to trade with us." She gestures towards the south-east coastal corner of the city limits near the spaceport.
> OR
> "Welcome, starfarer. I hope you are having a nice day. Would you like a cup of tea?" The queen asks and serves two cups of hot sweet tea on the table for both herself and you.
> OR
> You decide to have a small chat with Aeria as she continues to work and execute her duties as the queen.
> OR
> "Greetings Starfarer, I wish you well." You have a polite conversation over darjeeling tea and a pack of freshly opened biscuits. "Oh, how the time flies. Forgive me, I must be returning. I thank you for taking the time to see me when you can."
> OR
> Upon your visit, you're escorted to a different door entirely. On the way, her assistant explains a code of conduct. He teaches proper etiquette while having an audience with the Permaisuri, and though some are quite flamboyant, those of the military are ones you are all too familiar with. He leaves you at a door, simple and ornate in contrast to the first wooden door you saw on the planet.
>
> You enter, as two of her Royal Guards. The room has the scent of freshly baked biscuits, a vase of flowers brightens up the room. The Auroran queen is engrossed in her work, stacks of paper and folders stand upon her desk. You hear the scratching of the pen as she commits herself to it. She glances up at you, stopping herself.
>
> "I apologize that I kept you waiting. Please, have a seat." She gestures to one of two chairs directly in front of her desk.
>
> The two of you have idle chatter and while it is mostly you doing the talking, she listens earnestly to your weals and woes. An hour is instantly gone and soon you are escorted back to your ship, the memory of baked biscuits and a scratching pen still lingering in your mind.
> OR
> "Our Royal Confectionery Industry is one of the finest upon this side of the sector. Starfarer, I dare to say you should try some at once." She gives you a small platter to sample each pastry and treat. Your visit is spent indulging in all manner of sucrose delights.
> OR
> "Starfarer, I understand that this sector can be quite the troubling and dangerous place. Therefore, in the interest of safety, I suppose it is necessary to defend oneself against pirates. I hope you do not bear these weapons needlessly and without just cause, starfarer." Her lips are curled upward like always, but her eyes are the strongest you have seen.
> OR
> "Flattery will get you nowhere, starfarer." Her smile is beautiful as it is distant. "I hope  your words are not as empty as those that have come before you."

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
