# UAFAlexandraChatResponseWelcoming

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Conversation and tutorial delivery mission · rules.csv row 915 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraChatResponseWelcoming`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_VNS_Converse`.
- **Reached from:**
  - [VNSectorChatInd](../../05-nia-vnsector-hub/chat-and-questions/VNSectorChatInd.md) (option: "<Chat>") _[Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions]_

## Conditions and variables checked

```
$option == UAF_VNS_Converse score:100
$id == uaf_alexandra
UAFRelationCheck ">" 24
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> "Why do I boost and hijack ships? Can’t a woman have some fun now and again? In fact, you want to try and take one tonight?" She cuts the comms before you can respond, but you could have sworn you saw a cat-like grin on her face as the screen went black.
> OR
> "You need a drinking buddy?" You open your mouth to decline but close it as you see Alexandra’s unamused face. "Be at the palace in an hour. See you there." Despite her stern expression, Alexandra almost sounded like she was looking forward to it.
> OR
> "Do I hate the UAF?" She repeats your question as she ponders the answer over drinks. "I suppose I might come off that way. No, I do not. Nothing could make me betray my queen." Her eyes are alive with conviction toward her words.
> OR
> "Why is it called a palace? Because it’s the center of my kingdom, you know." She gestures all around her. "This bar is merely a part of my domain. These drinks on the table, merely products of my kingdom. Perhaps one day, you’ll live long enough to attend one of my parties!" She gives a boisterous laugh.
> OR
> "Favonius? It’s the sparkling Jewel of the Federation. A beautiful resort world, I must say. I tried inviting the Permaisuri to accompany me there but…" Alexandra pouts for a bit, but it doesn’t last long. "Anyway, I shall continue to work hard to earn her favor. What rank are you? Have you been promoted yet? Help me set a meeting!"
> OR
> Over drinks you accidentally compliment her. She gives a hearty laugh.
>
> "Sorry, $playerName. I only have eyes for my Permaisuri." She says sadly. "You’re lucky! If I was wearing pants, I could hunt you down in a heartbeat! Ugh! Waiter! Another round!" She drinks away her frustration. You wonder if this means she’ll start calling you by your name in the near future.
> OR
> It was late in the evening and you, Alexandra, and your security teams were on the way back to the palace. You and the administrator were trading stories as usual.
>
> "Hearing of your escapades has been quite the experience. I don’t get to see much beyond this space station. Don’t get me wrong, I have quite the paid leave stacked up, however there is no point in leaving if there is no one to share the moment with." She let’s out a sigh as she grabs your arm, nuzzling herself onto you. "My parents used to tell me stories growing up. They were full of brave warriors and scenic battles. They were so proud to tell me of our heritage." Alexandra looked up. Perhaps she was looking at the stars beyond?
> OR
> "No. No. No. No." Alexandra is taking shots of varying dark liquids. "No. Dammit! Oh, you’re here. Don’t mind me, just trying out different hot chocolates." She says matter of factly. 
> "The recipe was lost during a pirate raid and I have been trying to recreate it since. One day I’ll torch that station of theirs to ashes." For a moment she seethes with rage, clenching her teeth. Remembering your presence, she composes herself by pouring a drink. She apologizes, rescheduling your meeting to a later time.
> OR
> Once again, Alexandra invites you to a bar in a seedy location. You are accompanied by a squad of guards this time. You notice the noise from nearby people gets more and more distant the closer you get to the agreed upon location. You keep your side-arm ready as you feel yourself being watched. After going around a corner, two of your guards in front of you go down, and you take cover back the way you came. You hear no gunshots but hear the projectiles as they land. Micro-needles, so smooth they were almost invisible, shatter upon where you had been a moment ago. You call for reinforcements from your fleet just as two gunshots ring out further down the corridor you were travelling. 
>
> "You can come out!" Recognizing Alexandra’s voice, you do so with your side-arm ready to fire. You see her, rifle in hand, surrounded by what you assume to be her guards in full-gear. "Apologies, we knew they were tailing you for quite a while. We needed time to get their whole cell." She gives you a cursory look, making sure you were not injured. After more of her people come to secure and clear the scene you then continue on for drinks, your crew upset they were used as bait.

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
