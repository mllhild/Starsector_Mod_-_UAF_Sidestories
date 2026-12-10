# UAFRoboQueenChatResponseCooperative

_Quest line: Queen Aeria and Roboqueen / Roboqueen conversations · rules.csv row 1175 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFRoboQueenChatResponseCooperative`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_VNS_Converse`.
- **Reached from:**
  - [VNSectorChatInd](../../05-nia-vnsector-hub/chat-and-questions/VNSectorChatInd.md) (option: "<Chat>") _[Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions]_

## Conditions and variables checked

```
$option == UAF_VNS_Converse score:100
$id == uaf_roboqueen
UAFRelationCheck ">" 75
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> On one of your visits to Lunamun...
>
> "$playerName, I have prepared a special venue today." Behind AER-1A is a rover capable of seating eight people. Enough for you and your security team. You and the rest climb aboard, however, when you try to operate the vehicle, it remains unresponsive.
>
> "That will be unnecessary, I have already given the course to the vehicle. There is no need to trouble yourself." As if on cue, the vehicle starts on its own, and you are on your way.
>
> The Robo-Queen leads you out into the lunar valleys, quite a distance away from your shuttle. The trip is initially silent, save for your breathing and occasional mutterings from your team over comms, but AER-1A decides to liven up your trip. She broadcasts music over the comms. You expect protest but not one security member complains.
>
> "Comm check, still hearing me?" You ask them over the music playing in your space suit.
> "A-firm." The rest of your security detail give similar answers. Feeling grateful you give your thanks to her.
> "Thank you, AER-1A. They really appreciate your kindness." 
>
>  With her usual unnatural grace, she turns toward you.
> "Thanks is not necessary. As always, I shall ensure you enjoy your stay. However, today is unique."
>
> "What do you mean?"
>
> "I cannot answer that question."
>
> "You can’t answer why today is unique?"
>
> "Today is special."
>
> "Why?"
>
> "That’s classified."
>
> Though puzzled you decide to let it slide until you reach your destination. Like an oasis on a desert world, you see something alien in the landscape of uneven terrain and moondust. A perfect transparent dome lies beneath the open starry sky. As you get closer, you see a small circular door, big enough for a human to enter. The vehicle stops, and you disembark.
>
> "Welcome. Please, make yourselves at home." She smiles, the holographic blush making her a cheerful light in the darkness out here. The door opens into an airlock which seals you in and fills with air. After AER-1A says it is safe to breathe, you and your team take off your helmets. The next door creaks and opens with a hiss. The interior of the dome is idyllic, grass of some kind lines the ground. A piece of checkered cloth is spread out. On it are baskets and baskets of food. Bread, porridge, soups, biscuits, and many other dishes you cannot name. It was a feast.
>
> "Go ahead, feel free to have as much as you like."
>
> Your escorts look to you, asking for permission, and sensing no harm, you decide to let them lounge about. You enjoy yourself, the music now barely audible. Everyone chats amongst themselves, though refraining from the wine. You can’t help but feel at ease at this meal in this alien oasis beneath the stars. You look for your host, who is patiently watching you.
>
> "Care to join us?"
>
> "If you would have me, I would gladly participate."
>
> You converse with AER-1A until the meal is finished.
> OR
> During one of your visits to repair and resupply on Lunamun, you ask AER-1A a question.
>
> "AER-1A, why are you so interested in my responses?"
>
> "Because you are a variable with high potential." She says without hesitation.
>
> "I’ve asked this before but what do you mean by variable?"
>
> "You are an existence whose potential outcomes are dynamic. Your position in this sector will cause rippling effects that may shake the polities of this sector to their most basic levels."
>
> "You are saying I’m important?" You ask with some pride.
>
> "I am saying you could be if you so desired."
>
> You’re feeling a little smug when something occurs to you. Had it been anyone else, you might not have given it a second thought. But machines need evidence to develop a pattern. These aren’t some words of encouragement, but a mechanical statement of fact. Another question comes to mind. 
>
> "How long have you been observing me?" You ask with alarm.
>
> "Ever since you arrived." Her response is without delay.
>
> "Am I being monitored right now?" She confirms with complete honesty. Disturbed, you ask how far. 
>
> "That is classified." Her face is unmoving. Pushing down brewing concerns you try and redirect your approach.
>
> "Why are you telling me this?" You ask trying to ascertain her motives.
>
> "Because your trust is valuable."
>
> "Why do you need my trust?"
>
> "That is classified." Another brick wall in the conversation.  She asks for your trust, but still refuses to divulge her secrets. Even those that directly involve you.
>
> "What do you need me for?"
>
> "To help the UAF."
>
> You ask her to explain but all she gives you are the same requests she hands you routinely. It doesn’t add up for whatever grand scheme you’ve found yourself involved in.
>
> "So you just want me to trust you?"
>
> "Correct."
>
> "Why?"
>
> "To help the UAF."
>
> "Why do you need me to help the UAF?"
>
> "That’s classified." There are those words again. It’s becoming clear that there is another force at play, whether that be a person or some vague directive, you cannot tell. What’s more, she’s deflecting any attempts to directly discern the truth.  You decide on a more roundabout approach with an open-ended question.
>
> "What can you tell me about what you plan for me to do?"
>
> "Whatever your choice, I cannot force you to help the UAF. My purpose is to ensure the optimum chances of its continuation and the peace of its population. I can only ask that you help the UAF. Help the Permaisuri. That is my request of you."
>
> You aren’t quite satisfied with the answer. The who’s and why’s still remain unanswered, the end goal vague and all-encompassing, but at least you know she will aid you so long as your interests align.
> OR
> On a visit to Lunamun, you revealed to AER-1A that your next step would be Favonius…
>
> "I wish you a lovely time, $playerName. Do enjoy some vanilla ice cream for me."
>
> For a moment, you think she sounds sad.
>
> "Would like one?" You offer, feeling a bit sorry for her.
>
> "Yes, however, I would not be able to enjoy it. I am grateful for the offer, $playerName. Thank you."
>
> Her holograms on her face depict a beaming smile. 
>
> You decide to get her a vanilla ice cream-themed souvenir while you’re there.
> OR
> "Hobbies? The Permaisuri introduced me to making paper airplanes. When I asked how such a pastime would serve me in my duties, she simply smiled. Supposedly ‘doing so makes wishes come true.’ As for whether or not it does, I make one or two when an opportunity arises."
>
> She finishes one in almost an instant, letting it fly, soaring off into the vastness of space.

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
