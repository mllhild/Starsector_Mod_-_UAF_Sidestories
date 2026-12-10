# UAFKeycardPayForpermission

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1562 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFKeycardPayForpermission`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_entry_fee_payment`.
- No rule in rules.csv offers this option; it is added by the mod's Java code or by the base game.

## Conditions and variables checked

```
$option == uaf_entry_fee_payment
```

Variables / flags checked: `$option`

Variables / flags set:

```
$global.UAFKeycardStoreUnlockedNarumi = true
```

## Text shown

> "A wise choice, starfarer-san~!" The cheerful android smiles and gestures to hand over your TriPad to her. You oblige and trust her not to do anything but confirm the transaction. God knows what kind of information is contained in that tripad of yours, as it may even jeopardize the very status quo of the Persean Sector itself. You start to sweat, and the seconds feel like minutes. The Neuko in front of you seems to be taking her sweet time processing the payment... until she breaks the awkward silence.
>
> "Ah, my apologies, starfarer-san. I was just verifying with the trade hub's official staff regarding the current currency exchange rate and prices. The transaction went through successfully, and you're now officially a member of the trade hub community - Welcome~!" Narumi returns the TriPad to you and puts the blank card in front of her slightly opened artificial lips. She softly blows onto the empty card as it slowly transforms into a brand new, colorful card with your very own name and insignia on it. There's even a personalized Neuko signature and bar code on the other side of the card too.
>
> "Please accept this green tier keycard too as our welcoming gift." She bows and hands over another card to you, which you graciously accept.
>
> You can’t help but wonder and ask if she really needed to do all that to the card. She simply giggled and backed off a single step. "Nope, I heard humans appreciate these kinds of interactions, and I was programmed to learn and give it a try. In fact, you are my first customer!" Narumi said in a happy tone. Later, she bids farewell and waves her hands as you wave goodbye to her.

Extra text added by script:

```
AddTextSmall "You have obtained clearance to the Special Economics Zone and a Green Keycard." highlight
```

## Images shown

- Sound/music: `UAFModularSFXPlayer ui_intel_log_update`

## Player options

_No options of its own._

## Full script

```
UAFKeycardPayment
UAFModularSFXPlayer ui_intel_log_update
#AddCredits -200000
UAFAddSpecial uaf_keycard_green
AddTextSmall "You have obtained clearance to the Special Economics Zone and a Green Keycard." highlight
$global.UAFKeycardStoreUnlockedNarumi = true
```
