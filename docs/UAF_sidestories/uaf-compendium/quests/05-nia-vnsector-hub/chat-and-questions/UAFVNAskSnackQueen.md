# UAFVNAskSnackQueen

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 715 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFVNAskSnackQueen`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFVNAskSnackOption`.
- **Reached from:**
  - [UAFVNAskSnackInd](UAFVNAskSnackInd.md) (option: ""What's your favourite snack?"")

## Conditions and variables checked

```
$option == UAFVNAskSnackOption
$id == uaf_queen
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "Why do you ask? Do you wish to excite me with sweets, like you did with the other officials?" 
>
> The queen giggled with a warm smile while pointing her pen at the general direction of the Vermilion Station, referring to a certain someone. "Hehe, I know you've been using your charisma to gain the trust of my subjects." She drops her pen and taps on her desk, causing a  holodisplay to materialize. As the Permaisuri scrolls through, you gather that she's looking at a list of past and present staff members.
>
> "Well... If you're that generous. I suppose you could donate some delightful pastries to my local administrative office here in New November. How about a bit of everything from that famous bakery shop, Interdimensional Confectionary? A couple hundred boxes would do nicely. Hmm... 400 cakes, 200 donuts and 200 pretzels should do nicely. I'm sure you could figure it out somehow." Aeria giggles wondering if you'll accept her simple challenge.

## Images shown

_No image change._

## Player options

- **""I will consult my quartermaster, your majesty.""** (`UAFVNBackOption`)
  - Leads to: [UAFVNBack](UAFVNBack.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "400", "200", "200"
```
