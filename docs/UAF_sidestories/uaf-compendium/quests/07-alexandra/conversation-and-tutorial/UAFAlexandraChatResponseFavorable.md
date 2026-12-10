# UAFAlexandraChatResponseFavorable

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Conversation and tutorial delivery mission · rules.csv row 914 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFAlexandraChatResponseFavorable`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_VNS_Converse`.
- **Reached from:**
  - [VNSectorChatInd](../../05-nia-vnsector-hub/chat-and-questions/VNSectorChatInd.md) (option: "<Chat>") _[Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions]_

## Conditions and variables checked

```
$option == UAF_VNS_Converse score:100
$id == uaf_alexandra
UAFRelationCheck ">" 9
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> During one of your visits to the administrator’s office, you try to greet Yamato.
>
> "You trying to butter me up, buttercup?" She says coldly. "I’ll give you a ten second head start before I let these two loose after you." She gestures towards her guards. Their faces might not show it, but they clearly seem itchy for a chase.
> OR
> "About hijacking those ships. Keep that to yourself. Wouldn’t want anything unfortunate to happen to you." The air itself seems to shill with the icy glare she gives you. After what feels like an eternity, she cracks a smile, and slides a drink into your hand. "I jest. But seriously, keep it to yourself."
> OR
> "I’m sorry, Starfarer. Can you wait a few hours? I have a problem that needs fixing. I’ll take you to a bar later, my treat!" Before you can respond she cuts off the transmission.
> OR
> You make your way to the bar that Alexandra mentioned. You have gotten a feel for Nur Station’s seedy atmosphere and its unusual administrator. Despite this, you had established a working relationship and getting invited to drinks was not uncommon. 
>
> As you round the final corner to the bar, the atmosphere seems to change, and a chill runs down your spine as a cold wind shoots through the alley. For being this close to a bar, the area is eerily empty. You press forward with caution, your hand ready on your side-arm. As the wind dies down, you barely make out the noise of footsteps following you. You whip around and fire at your would be assailant… Except they are much closer than you expected, blocking your arm and causing your shot to ricochet down the alley. "Nice reflexes. But you’re late." Chided Alexandra. "Sorry if I spooked you, although given where we are, I shouldn’t be too surprised you’re on edge. C’mon, the drinks are waiting." She practically drags you into the bar. The two of you enjoy your time, although you can’t help but feel like you’re being watched, and judging by her frequent glances around the bar, Alexandra can feel it too.
> OR
> You ask a pair of the guards to meet with Alexandra. After consulting each other briefly, one of them agrees to take you to her, and motions for you to follow. He leads you deeper in, and as you walk, you notice the usual gaudy decorations become more and more sparse, the voices of other people echoing throughout the halls grow dimmer, until at some point they seem to disappear altogether. The warm light of the lobby appears to have been replaced with harsh fluorescent lighting. The only sounds now were the footsteps of you and your escort.
>
> Then came the scream. It rang throughout the hallway, echoing off the cold, featureless walls, stopping you in your tracks. A second one rings out, and your blood runs cold. As your mind races through several scenarios at where you could be headed, you notice that the screams have stopped… as had the guard you were with, waiting on you. As he hasn’t made any attempt to harm or arrest you, you come to the dreadful realisation that this was normal in this section of the palace, and the relief that whatever it was, you weren’t going to participate.
>
> Or so you had hoped. The guard had led you to a steel door, and through it you could hear more muffled screaming. As well as the familiar voice of Alexandra. You can barely make out any words before you hear a loud snap, and more muffled screaming drowns her out. The guard orders you to wait here, and enters the chamber, and for a brief moment, you can hear Alexandra loud and clear. Betrayal. Or at least that’s what you were able to put together before the heavy steel door slammed shut, muffling the sound again.
>
> After what seemed like hours, the muffled screams finally died down. Despite being fully alert, the eerie silence causes you to jump as Alexandra opens the door. "Apologies for the wait. A certain problem needed fixing. Fancy a drink?" She hands you what you assume to be a freshly poured glass. You start to question what that was about, before discretion gets the better of you. Sometimes it’s better to leave those things be, and you down the drink in hopes of taking your mind off the whole ordeal.
> OR
> "Thanks for the booze. I’ll be sure to reward you later down the line. Also, could you deliver a message to the Permaisuri for me?" She twiddles her thumbs as she gives her request. "Payment? Just put it on my tab. Do it for me, won’t you?" You’re about to question why, when an ice cold glare cuts you off.
> OR
> "Starfarer, if anyone you run into asks about my activities, kindly keep a woman’s secrets." She smiles politely as she cuts comms. At the dock, a UAF official takes you away for interrogation. However, thanks to Alexandra’s warning, you give nothing away. After an hour, he reluctantly lets you go.
> OR
> "Hello, starfarer." She says over comms. "The Permaisuri, I hope she said something good about me?" You try to dance around her question for a few minutes.

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
