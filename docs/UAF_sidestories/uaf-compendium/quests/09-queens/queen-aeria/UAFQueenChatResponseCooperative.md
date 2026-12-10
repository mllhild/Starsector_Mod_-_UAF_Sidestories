# UAFQueenChatResponseCooperative

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1223 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenChatResponseCooperative`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_VNS_Converse`.
- **Reached from:**
  - [VNSectorChatInd](../../05-nia-vnsector-hub/chat-and-questions/VNSectorChatInd.md) (option: "<Chat>") _[Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions]_

## Conditions and variables checked

```
$option == UAF_VNS_Converse score:100
$id == uaf_queen
UAFRelationCheck ">" 75
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> "How is it going, Captain $playerName? I hope you are doing well."
> OR
> "I am very thankful for your contributions to UAF. I honestly hope that your relationship with us will remain steadfast and unending." As you fill her in, she continues to be amazed at the strangeness of your adventures. Captivated, you have your usual conversation with the Permaisuri. Upon the end of your meeting, she wishes for your continued success.
> OR
> Upon your arrival, your foot has not left the disembarkment ramp when you are suddenly ambushed. A lone figure crashes into you, and your reflexes quickly reach for your sidearm. Your security team jumps into action, trying to pry the masked assailant off of you. "Wait!" You hear someone yell, the voice ringing with familiarity. "It is I!" The assailant lowers her face mask, revealing the porcelain face of Permaisuri Aeria Charlotte III. Realizing she’s merely wearing a dark-haired wig you quickly tell your guards to stand down. Looking behind her, she asks you to quickly follow her. She drags you by the hand into an access tunnel, "No guards!" She declares she is trusting you with her life, she asks for the same from you. 
>
> You reluctantly tell your guards to stay behind. After a brief maze-run, she finds a car in a vehicle depot, rapidly unlocking its doors. You both get in and with a key that might have been stolen, she drives away. A pair of Auroran military police vehicles reach the garage moments after you make your exit, somehow getting away unnoticed. 
> After some distance, she takes off her mask, laughing. "I have not had fun like this in ages! Where do you wish to go? What do you wish to see?" She asks excitedly, still out of breath. You give the choice to her.
>
> "You know what I have always wanted to do? Just eat at a restaurant in the middle of nowhere. No work. No rabble. Nothing but food and good company." Her face is clearly jubilant. 
>
> "Care to join me, $playerName?" You find no reason to refuse. The two of you enjoy a lovely casual dinner, located in one of New Aurora’s agricultural zones. She seems almost like a different person from the dignified monarch that you are accustomed to. Her laugh seems louder, and her smile is the widest you have ever seen. However all things must come to an end, the meal put to an end by an exasperated assistant. The occupants, though few in number, cannot help but stare and murmur. Though he has no words but the gasps in his breath, Aeria pities the man and reluctantly accompanies him, no doubt back to the palace. Before she departs, she flashes you a gleeful smile, nudging your shoulder. No doubt this would be a day to remember.
> OR
> As your shuttle attempts to dock at New November City, you receive a message on your handheld terminal. It only provides you with a set of coordinates, the words ‘business-casual’, and a time: twenty minutes from now. Curious, you decide to meet, making sure to bring a sizable security detail as backup. You survey the area, finding the location of a well-populated café. You and your team, disperse amongst the youthful crowd, their chatter filled with banalities alien to you. As you try to look for an open seat in the packed café, someone grabs your arm. 
>
> "You arrived!" She says in an excited whisper. "I always wanted to see what it was like in a café. Students over there rushing to meet their deadlines. Aspiring artists seeking new inspiration. Professionals talking about progress. The sound of people all hoping for a better tomorrow is music to my ears." Though her eyes were covered by sunglasses you can make out the chromatic cybernetic eyes of the queen. You sit down slowly, trying your best not to attract attention. You see her, dressed in a sleeveless top and a pencil skirt. Though disguised by a woman’s beret and tied into a ponytail, her hair is a clear marker of her identity. She enjoys what you assume to be fresh coffee, a cheeky smile on her lips.
>
> She takes a sip of her coffee. "Ah. Is it not sweet, $playerName?" You decide to join her and stand to order your coffee, enjoying the atmosphere. Though the noise is a din, there is a charm to the sound. Finding her striking, you compliment her outfit.
>
> "I… I was wondering if my choice of clothes were appropriate." She looks away bashfully, red in the face. She twiddles with her hair, trying to calm her nerves. "Someone of my stature often gets gawked at, out in public. I appreciate your honesty, $playerName."
>
> Aeria does not hesitate to contribute to the ambience surrounding you. "Indulge me, $playerName. What are your hopes for the future?" You cannot seem to recall the last time someone asked you that.
>
> Time blurs into a happy moment of coffee and conversation.
> OR
> As you arrive to offload your cargo for local markets, you get a call from Aeria to head for a nearby park ASAP and to come alone. Fearing the worst, you delegate the situation to your crew, and have an extraction team on standby, ready to launch. You manage to secure transport and rush to the park. You search for Aeria in a sea of people, when you hear someone call out, "$playerName?"
>
> You turn around behind you, and find Aeria in a long summer dress, a wide-brimmed hat protecting her from the sun’s rays. You are full of questions. After she helps you get a change of clothes from one of the nearby boutiques, you situate yourselves on a picnic table that Aeria has managed to reserve. You see slides and a variety of pools. Men and women all clad in swimsuits. You focus on Aeria, her hair billowing in the wind. "I decided to get some fresh air. It is quite the coincidence you arrived when you did." You doubt the odds of that.
>
> "As a matter of fact, I prepared some extra sandwiches for today, I hope it is to your liking. I hope I can help you eat better meals, while you are here." Her eyes plead with you to try one. Eating into fresh produce truly makes a difference in the final product. The taste of fresh tomatoes, the crispness of farm-grown lettuce, and the spice and succulence of the roasted chicken is truly indulgent. It does not take long for your portions to be devoured. 
>
> "Hungry were we?" She laughs. After your meal, the two of you go sightseeing. She implores you to interact with the waterside attractions, yet you remain curious why she won’t herself. "I wanted to." She hesitates. "I am afraid a swimsuit does not suit me." She shakes her head.
> "Worry not about me. Go, allow me to live vicariously through you." You pause. Sensing your hesitation, she continues. "Go, enjoy it." She beams at you and you celebrate in the waters to your heart’s content. 
>
> As the sun sets and you make your way to leave, Aeria speaks. "It was fun watching you play in the water, $playerName. I hope one day you will bring those close to you to enjoy this place." You make a mental note to set aside a budget for the extraction team to visit.
> OR
> The moment your ship is within communication range, an urgent message arrives. "Captain $playerName, I have a favor to ask." Apparently, the officer who was supposed to be her escort to the ball was suddenly injured and she urgently needed someone to fill in. Time was short, and though inexperienced with formal events, you are familiar with military ceremonies and decorum. You also had the trust of Aeria Charlotte III herself, such was explained to you. And so, you made planetfall with a small five-man squad. The Permaisuri assured of your safety, yet you always wanted a few of your people planetside just to be safe. As soon as the shuttle landed, she herded you and your subordinates into a limousine, caught up in her pace, once again.
>
> "I have always wanted to try picking outfits for someone. I do hope you don’t mind." You tell your squad to put up with Aeria’s requests for the time being. Measurements are taken, fabrics are chosen, cloth is sewn, and suits are made. Though you were uncertain at first, the outfits provided to you and your comrades give a wide range of movement.
>
> "Impressed? They give decent personal protection as well." Aeria said proudly. "Dare I say, you people look splendid!" Pleased with herself, you escort her to the ball. Located in the great hall of the Auroran palace, it is one of the events where esteemed guests interact and foster rapport. The Permaisuri will be expected to make an appearance. As the starfarer, your reputation within the United Auroran Federation preceded you. As you walked those glamorous steps toward the great hall, you and Aeria //Try "the queen" or "Aeria"// were the center of attention.
>
> Thankfully, Aeria’s assistant had imparted enough knowledge on social protocol and you manage to survive the evening, netting even a few admirers and fans. But as the hour grew late, you opted to retire for the evening. You and Aeria take respite on one of the balconies nearby, the cool evening air alleviating your weariness.
>
> "I appreciate you coming to my aid, $playerName. Forgive me for using your fame during your time here." She said sheepishly, clearly tired. You delay your retirement a little longer. Aeria gifted some remaining Auroran vintages for which your crew was ever grateful.
>
> "I know such events might be pointless to you. But traditions such as these bind us to each other… and to our home." Her stern speech masks her drowsiness. "I hope you understand that my request shows how esteemed you are within this world. Good night." Before you can say more, she walks away to the care of two Royal Guard marines.
>
> "Good night, Your Majesty."
> OR
> It is late one evening on your ship when you receive a communique from Aeria, discovering she is right outside your ship. She awaits with a few bottles in hand, her mixed security team of DNS-types and protective agents forming a steady perimeter. Joining you are familiar women. One stern, one demure, one arrogant, one grounded, and one vacantly smiling. "I hoped this would be a good time to form bonds. I was told by Solvernia that this was one of the more effective ways of achieving that goal." Aeria says. And with that the festivities begin. As the night crawls on, the liquor flows, and emotions are inevitably vented. What happens next is anyone’s guess. 
>
> You wake the next morning, groggy and sluggish. Pain wracks your entire being and your head feels as though it’s tearing itself apart. After a trip to the medbay, your medics inform you that you received massive blunt force trauma to the face. Multiple defensive wounds are located over your legs and arms. After asking Aeria, she only asks for your forgiveness and hopes you will continue to participate in future gatherings. Asking your crew, the logs from that evening indicate there was an alarm across your fleet as the Solvernia suddenly engaged weapons, locking onto your flagship. Thankfully it disengaged after a few hours. Inquiring further might be dangerous to your health, and you decide to let sleeping dogs lie.
> OR
> "I wish to thank you, $playerName." She says during your tea visit. "I have never had someone who I valued like family before. You know full well my place and position, and I value your loyalty. Believe me when I say you are one of my most treasured companions, $playerName. Though this galaxy may be vast, and our homes surrounded by perils, I pray that when you grow old and weary, as we all inevitably do, you will find a small place of solace and find peace in these turbulent times." She looks at you, like a mother looking at their own child. "You will always be welcome here." You let the moment pass in silence, unsure of what to say at first.
>
> "Thank you. For being with me." Your words linger as you take your leave. 
> OR
> When next you enter the office with the familiar scents and sounds you have become accustomed to, something catches your eye. On Aeria’s desk sits a small plushie doll, about ten centimeters in height. Its eyes were of chromatic thread, and hair of sky blue, dressed regally in an outfit befitting the Permaisuri.
>
> "Ah! I see you noticed it. Is it not wonderful?" Aeria asks in delight. "They call it my mini-me." Her eyes gleam as she looks at it. You wonder if she can perhaps rebuild her collection in due time.
> OR
> On a routine visit to New Auroria…
>
> "$playerName! It is good to see you!" She stands to receive you, guiding you toward a nearby table. She gestures to the small silver box at the table’s center, about five centimeters in width and about ten in length.  "I finally finished tuning the strings!"
>
> Excited as she lifts the lid, a wondrous melody escapes beckoning you closer. It was a soft tune, full of complex notes. The silver swan sculpture within was exquisite, with detailed ripples of water frozen in time rippling beneath its stretching wings. Hope, sorrow, bitterness, relief, you had never heard a song quite like it. As the music box plays, the two of you stand there listening to the soundscape, transfixed. You almost fail to notice her sobs. You place a hand on her shoulder, as the tune continues flying into the air, on and on.
> OR
> "$playerName, I am glad that we have been able to survive, and even thrive, here." She says after sharing some biscuits with you. "Though we all dearly miss our home, I am thankful that we still have hearths to give us shelter." Perhaps, the Aurorans will return one day. Perhaps she might even live to see it.

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
