# UAFQueenChatResponseFriendly

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1222 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenChatResponseFriendly`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_VNS_Converse`.
- **Reached from:**
  - [VNSectorChatInd](../../05-nia-vnsector-hub/chat-and-questions/VNSectorChatInd.md) (option: "<Chat>") _[Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions]_

## Conditions and variables checked

```
$option == UAF_VNS_Converse score:100
$id == uaf_queen
UAFRelationCheck ">" 49
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> She welcomes you with a warm smile and serves you tea and biscuits as usual. She is delighted to have your company, as she admits that her role as the Permaisuri of the Auroran Federation does not really allow her to freely socialize. She feels lonely.
> OR
> "$playerName, may I bore you with a fact about myself? You may know my full title as Permaisuri Aeria Charlotte the Third, correct? There's also the 'Visionary Dreamer of the Stars and Beyond'. In my heart, I strived to be an explorer and always admired the stars from my humble little balcony. I was only a princess, back then. To be honest, I envy you, starfarer. I wish I had your wings of freedom and fly unto the sea of stars, free from any obligations to the world around you. You can do whatever you see fit."
>
> She forces a smile, her eyes vacant. Her mask finally cracks beneath the weight of the Federation, revealing that she has been despondent and isolated this whole time.
> OR
> As you are keeping her company in her office, she breaks the silence. "You know, $playerName, sometimes I wonder if my life was destined to be this way from the very beginning."
> OR
> "I was just visiting one of the nearby hospitals and…" She cannot seem to look at you. "Please… please take care, $playerName." As she is on the verge of tears, you help her to her office, helping her calm down with a cup of tea. She lays back in her seat, falling into the soft arms of unconsciousness. You keep watch for a moment, before making your exit. You notify Aeria’s assistant to bring her a blanket.
> OR
> "I apologize for my remark about seeing my doll collection." She abruptly starts one meeting. She finds it hard to look at you, clearly remorseful. "Such a thing is… no longer possible, I’m afraid." Her smile now is uneasy. "Were it so easy, I would have loved to show it to you." She chuckles.
>
> "Kindly settle for my embarrassment of my childish self." Relieved at last, she then asks about your misadventures, and surprises you by asking if anyone else has caught your attention in her domain. You try your best not to sputter your tea.
> OR
> As you enter her office, you smell something burning and find the blue-haired woman with peculiar goggles and  tweezers, with various gears, gyros and levers strewn across the desk. At your raised eyebrow, she responds cheerfully. "Oh, Captain $playerName! Good to see you in good health!" She beckons you to come closer, and you can see she is working on a clockwork device.
>
> "Remember that music box I told you about? Though it is a shame I cannot recreate the tune, I thought of remaking a music box in the exact same style. Though it shan’t be the exact one from my memory, the joy from having it shall live on." She beams happily. "Don’t you think that’s wonderful?"
> OR
> You find her, standing looking out the window. Her eyes are trained on a phantom horizon. "Starfarer." She greets you, stoically. A moment or two passes. "We have tried to make our way of life here as best as we can. But I will never stop trying to look for a way back toward our homeworld." She casts a pleading gaze at you. "I have considered you one of my most precious comrades and trusted friends. Please, should you find any leads to bring us back, no matter how minor, please… Let me know." You think you see tears in her eyes. Or perhaps it was just a trick of the light.

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
