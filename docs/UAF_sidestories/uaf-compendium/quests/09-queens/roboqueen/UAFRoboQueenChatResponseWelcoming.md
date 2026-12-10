# UAFRoboQueenChatResponseWelcoming

_Quest line: Queen Aeria and Roboqueen / Roboqueen conversations · rules.csv row 1173 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueenChatResponseWelcoming`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_VNS_Converse`.
- **Reached from:**
  - [VNSectorChatInd](../../05-nia-vnsector-hub/chat-and-questions/VNSectorChatInd.md) (option: "<Chat>") _[Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions]_

## Conditions and variables checked

```
$option == UAF_VNS_Converse score:100
$id == uaf_roboqueen
UAFRelationCheck ">" 24
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> "Hello, starfarer. I’m glad you arrived safely. Although I am currently implementing some optimizations, they are low on the priority list and can be completed without my supervision. I can accommodate you for precisely two hours before tasks that require my attention are initiated. I look forward to spending some time with you, $playerName."
>
> You are guided toward Lunamun’s surface, its highways, roads, and industrial centers lit up by the light of civilization. 
>
> An azure Neuko floats weightlessly near the landing pad, the tendrils from her hair swishing as if in an invisible ocean. The shuttle touches down on the barren surface, shaking the ship for a brief moment before you start taking off your seatbelts. Your guards put on their sealed suits, checking weapons before disembarking.
>
> You are greeted by the rugged surface of Lunamun. Your hearing dulls as the absence of air mutes sounds save for those coming from within your suit. A musical chime coming from your commlink grabs your attention, and you turn toward the approaching ethereal Nueko.
>
> "Hello, $playerName." Her expressionless face clashes with the softness in her synthetic voice. "It is a pleasure to greet you in person."
>
> AER-1A, seeming more like an alien aquatic lifeform than an artificial android, glides toward you. She is free and at home in the vacuum of space. There is a serenity about her form, enhanced by her defiance of gravity. Looking down at you, she seems to study you for a moment.
>
> "Come. I shall facilitate all arrangements during your stay for a seamless experience." She says with some glee. Holograms depicting stylized eyes depict a happy expression on her visor, as she guides you briefly on your visit to Lunamun.
> OR
> "Hello, $playerName. I have some time to spare. Tell me, what do you think about the UAF?" She eagerly awaits your opinion. You give your honest opinion, and AER-1A listens to every word patiently and without anxiety. When you finish, she takes her leave ending only with.
>
> "Thank you for your time, $playerName. I look forward to talking to you, once again."
> OR
> "Hello, $playerName." AER-1A’s synthetic voice had an almost musical lilt to it this time. "I shall await your imminent arrival. Be at ease."
>
> True to her word, your landing is smooth and without delay. Once again, the ethereal AER-1A hovers toward you.
>
> "I am pleased to see you." Holograms she developed convey her smiling over her steely exterior. She accompanies you as she takes you around Lunamun.
> OR
> On one of your visits, you ask what her role is in the UAF. 
>
> "I am in charge of monitoring and maintaining Neukos across the Federation. In addition I also help maintain Lunamun’s industries and bases."
>
> She paused as she executed a perfect ninety-degree angle turn toward you. She is silent for a moment. Contemplating a response perhaps? Or is she just accommodating you as a human? 
>
> "I hope you find that answer satisfactory."
> OR
> On one of your visits to Lunamun…
>
> "My best memory? Subjective statements are not this unit’s strong suit. If I were to review them as a human would, my best memories are seeing the smiles of the citizens of the UAF."
>
> You ask for clarification.
>
> "All of our efforts, Neuko or otherwise, are to further this objective.That is simply the best way to put it."
>
> You continue travelling around Lunamun.
> OR
> "Analyzing... Analysis of starfarer complete. How are you feeling, starfarer? I expect you will be satisfied with your time on Lunamun."
> OR
> "Favonius is a resort-world located in the nearby Caeli constellation. I recommend it as a place to relieve stress and improve mental and physical health." She says cheerfully. "If you wish I can arrange for reservations immediately.
>
> You begin to plan out a vacation in your head when she chimes, "Provided you can afford the expenses, of course." Holograms depict a smile across her visor.
>
> At this point, you realize she’s joking.

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
