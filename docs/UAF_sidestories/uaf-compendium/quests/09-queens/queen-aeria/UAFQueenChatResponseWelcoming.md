# UAFQueenChatResponseWelcoming

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1221 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenChatResponseWelcoming`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_VNS_Converse`.
- **Reached from:**
  - [VNSectorChatInd](../../05-nia-vnsector-hub/chat-and-questions/VNSectorChatInd.md) (option: "<Chat>") _[Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions]_

## Conditions and variables checked

```
$option == UAF_VNS_Converse score:100
$id == uaf_queen
UAFRelationCheck ">" 24
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> "Hello $playerName. I hope you don't mind if I address you by your first name?" The Permaisuri asks curiously, her head slightly tilting. "Ah, is that so? Very well then, I shall remember your name. $playerName the starfarer."
> OR
> "Hegemony? Officially speaking, the United Aurora Federation and the Hegemony are in a state of cold war. We have encountered each other before and exchanged fire but not to the point of full scale conflict. Thanks to the diplomatic efforts of both sides, we're able to somewhat keep the fragile peace together so long as no one is making any offensives." Aeria drops her pen and looks beyond the window, analysing the view as the sun sets behind her. "I have heard a thing or two about them. They are remnants of a glorious past and have now managed to regroup as a formidable faction. They are also actively trying to keep the status quo between all the major polities out there. There are conflicting reports about them, both good and bad but one thing is for certain - they do not sound like peacekeepers to me."
>
> "We've also recognized the existence of a sub-organization called the Iron Shell. They served as the diplomatic middleman between our two nations and peacekeeper forces to keep us in check. I would like to meet this person called Kim Quy someday. She sounds like someone I can talk to.. or trust even, should she reciprocate it." 
> OR
> "Tri-Tachyon Corporation?" The Permaisuri explains while browsing through her folders. "My intelligence service reported them as some form of mega corporation with cutting-edge military power to back their influence across the Persean Sector. We've also learned about their existence even before the Departure. Some of the invading ships during the Battle of Aurora were identified as Tri-Tachyon ships, such as the Paragon-class battleship and Wolf-class frigate just to name a few. That initially made us suspect them as the primary invaders of our home dimension but it is clear that is no longer the case. Even so, there's something off about them and I don't like it. Officially, their creations have proven to be the most dangerous threat to our existence but we won't shy away from diplomacy if the opportunity ever arises." Aeria continues to scan through additional documents. It is probably better if you do not ask about what’s in them.
> OR
> "The Sindrian Diktat? I have heard disturbing reports about them and none are positive. Half of the report stated they are a splinter faction that liberated themselves from the Hegemony's iron grip and formed their own military dictatorship under the leadership of Supreme Executor Phillip Andrada. The other half stated quite a different story..." Aeria covers her face with a hand and shakes her head in disbelief.
>
> "Apparently the same person decided to go on with his wild dream and formed a mega corporation specializing in fusion fuel distribution and manufacturing? Or some lobster addict surrounded with fiercely zealous fanatics and avid followers? It made me question the integrity of my intelligence bureau and to be honest, I don't really know anymore... it's unbelievable." She groans and rolls her eyes. She then giggles and points her finger at an advertisement poster hanging on the wall next to her. It's Andrada himself with a glorious pair of sunglasses. "Oh, and bear with me here. Apparently his title is even more ridiculous..." Aeria clears her throat first and takes a deep breath before trying her best to say it with a straight face. "The Magnanimous, Excellent, Glorious, and Auspicious Supreme Chief Overlord President Executive Gas Station Manager Phillip Andrada! Hahaha!... Uhh... Umm…" She clears her throat. "Please don't mention this to anyone. I have a reputation to uphold."
> OR
> "The Persean League? We haven't learned much about them up until now. We only know they're a somewhat loose coalition of independent planets and systems who were un-aligned with any of the major core powers, especially against Hegemony influence. My intuition tells me that they're merely banded together as a matter of convenience and desperation rather than a genuine cooperation between themselves. There lies a puppet master, capable of commanding them at will with their far reaching strings… I can feel it."
> OR
> "The Independents have always been welcome to trade and establish businesses within Auroran space. We're officially aware of the generalized categorization of them and we've taken necessary measures to ensure there is nothing to worry about. So long as they respect the rules and conditions established by our planetary governments, our doors are open. With caution, of course."
> OR
> "Luddics... I guess we couldn't really escape from fanatical religious movements even when we caught ourselves in a whole alternate dimension. We don't have any meaningful intelligence about them other than the obvious fact that we're at open war with them, escalated on their end. Their casus belli is absolute since they found out about us using... supposedly forbidden technologies such as artificial intelligence and more. We tried our best to resolve the situation but to no avail, they responded with terror and unrivalled zeal. Calling us heretics and telling us to repent before it's too late. Personally... I think I might acknowledge their warning and do my own investigation first. Something must've happened in the Persean Sector a long time ago. Otherwise, such fanaticism wouldn't exist.. we also have undeniable evidence of them using such forbidden tech themselves though, so perhaps they are hypocrites? Only time will tell."
> OR
> "Pirates. A stereotype for wild, unpredictable men and women with nothing to lose. All notable factions have declared them as hostiles to be killed on sight. So have we, officially, but... my heart gave me a different perspective. What if some of them were forced into piracy because they had no other options? It's undeniable that some have done terrible things for joy, power, and ultimately, survival. Since it's obvious that Persean Sector is a harsh world that will show no mercy to anyone and anything, I can't help but wonder..." Aeria sighs and looks away frowning.
>
> "I wonder if we could somehow offer a way out for the desperate few?" 
> OR
> As you arrive at the hangar, you notice your friend making her way towards you.
> "$playerName, it is good that you managed to arrive safely. Have you had anything to eat? I’ll have someone prepare something for you right away?" In a few minutes, a freshly made sandwich, cold cuts and cheese arrive. The usual tea and fresh biscuits makes its appearance as well. The crew members grin at you and your companion, some daring to whistle and cheer. This is quickly shut down by the officer cadre, but even they too, can't help but smile. Aeria asks if something is wrong. You shake your head quietly and continue eating.
> OR
> You arrive for your usual tea and biscuits with the Queen, and she wastes no time before asking you of your current plans and misadventures.
>
> "I too had a misadventure once as well. Once I was an avid collector of cute little Auroran stuffed dolls and there was this particular one that was missing from my collection." She chuckles at herself. "Unable to wait any longer, I snuck out to buy it. I was lost in the city for hours. I was so happy when a kind old lady helped me find my way to the store I was looking for. My staff gave me such a scolding when I returned home!" She laughs.
>
> You laugh too, asking if you can see her prized collection.
> "No." She simply says. "No, you cannot."
> As the conversation dies, you both awkwardly enjoy your refreshments in silence.
> OR
> You manage to catch the queen before her meal time and decide to join her for lunch. You enjoy your meal, the conversation taking a turn toward music and favourite songs.
> "That reminds me of a music box I once had. It was a gift from a family member, you see. She made it herself. It had a very beautiful silver swan, turning, as if taking off for the first time from a pool of water. It is a shame I can no longer remember the melody it once played. It must have been beautiful, I’m sure. Forgive me for prattling on." She looks at you, misty-eyed.
> OR
> The office is quiet when you enter. You glance at the desk, devoid of papers. A pot of tea has gone cold, and the biscuits lack their signature smell of freshness. You quickly look for the owner of the office, and you find her as she stands gazing out the window, posture stern. Yet it seems odd. You wait for a moment that feels like hours. The Royal Guard marines remain motionless. As do you.
> "Many years ago, starfarer, I was once a child like that one." She gestures out the window. "She was a curious girl, full of naive wonder. I pray no one else has to make the decisions she had to." Realizing Aeria was referring to herself, you are stunned. The rest of your visit is spent in silence before she permits you to leave.

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
