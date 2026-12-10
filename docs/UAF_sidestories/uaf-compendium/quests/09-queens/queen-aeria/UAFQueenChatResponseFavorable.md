# UAFQueenChatResponseFavorable

_Quest line: Queen Aeria and Roboqueen / Queen Aeria conversations and Automata High Command access · rules.csv row 1220 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFQueenChatResponseFavorable`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAF_VNS_Converse`.
- **Reached from:**
  - [VNSectorChatInd](../../05-nia-vnsector-hub/chat-and-questions/VNSectorChatInd.md) (option: "<Chat>") _[Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions]_

## Conditions and variables checked

```
$option == UAF_VNS_Converse score:100
$id == uaf_queen
UAFRelationCheck ">" 9
```

Variables / flags checked: `$id`, `$option`

Condition commands: `UAFRelationCheck`

## Text shown

> "Welcome back, starfarer. My assistant has informed me of your arrival, so I took the liberty of serving you some hot tea. Does it not remind you of when we first met?" She smiles slightly and lays down a pack of biscuits next to the tea cup. "Oh and with biscuits too perhaps?"
> OR
> "My, my, starfarer. Is it just me or have you been enjoying my company lately?" She lets out a sigh and shakes her head. Realizing her informality, she apologizes. "Please forgive me for my breach of protocol, I merely jest." 
> OR
> "Have you visited Favonius yet? It is the second habitable world that we colonized recently and redeveloped into a resort world. It is a great place for you and your crew to relax and enjoy life for a moment. I understand it is an unforgiving environment out there beyond Auroran space.. so perhaps allow yourself a moment to breathe and recompose yourself?" Aeria’s recommendation is accompanied by a pamphlet. Judging from the cover alone, it feels like paradise.
> OR
> "My apologies, starfarer. I do not think we know each other well enough for us to talk a bit more about ourselves." She says with a forced smile. 
> OR
> "I hope you are putting in a good word about us to the people in the core worlds, starfarer. The United Auroran Federation is not here to invade. We are stranded with no way out and would appreciate any assistance they could offer." Aeria sighs. She seems to be worried about the safety of her people.
> OR
> "I am pleased you dropped by." Her gaze is warm. "The tea is still hot, would you care for a cup?" She persuades you to participate in a delightful moment of respite. The tea puts you at ease, and the biscuits are soothing to the senses. You depart for your shuttle, her cheerful voice wishing you a safe journey.
> OR
> You try to compliment one of her achievements. "Again? You really are persistent." She chuckles before saying. "A tip, starfarer: Women find pushy individuals annoying." You quickly try to change the topic and thankfully, she seems to have forgotten your blunder.
> OR
> "As thanks for visiting, if anything is out of stock in our market, kindly let me know and I shall reserve it for you. You can pay me back when you return." She says during one of your tea breaks.

_`OR` lines separate random variants; the game shows one of them._

## Images shown

_No image change._

## Player options

_No options of its own._

## Full script

```
(empty)
```
