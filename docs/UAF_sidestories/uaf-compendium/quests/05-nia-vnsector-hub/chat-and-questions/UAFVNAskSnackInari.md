# UAFVNAskSnackInari

_Quest line: Nia Auroria: chat hub, gifts, access levels, commission, missions / Chat, snacks and market questions · rules.csv row 717 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFVNAskSnackInari`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFVNAskSnackOption`.
- **Reached from:**
  - [UAFVNAskSnackInd](UAFVNAskSnackInd.md) (option: ""What's your favourite snack?"")

## Conditions and variables checked

```
$option == UAFVNAskSnackOption
$id == uaf_inari
```

Variables / flags checked: `$id`, `$option`

## Text shown

> "Favorite snacks, you say?" 
>
> She presses her finger on her lips, pondering. "Usually, I enjoy more refined things like Blue Lobster Thermidor or any imported luxury goods that traders normally bring into the station, but if you must ask what is my little part-time treat, it's chocolate."  
>
> She chuckles as she place her hands down on her lap. "The divine taste of from my home planet's aromatic chocolate sets my heart adrift. From November City's famous mochas to the filled chocolates of Casavenca." She taps her finger on her chin and clears her throat, furling her brows and smirking with interest.
>
> "If you're offering, I'd love to have 350 Pretzels & Croissant bundles to share with the members of my administrative offices."

## Images shown

_No image change._

## Player options

- **""I see, thanks!""** (`UAFVNBackOption`)
  - Leads to: [UAFVNBack](UAFVNBack.md)
  - Availability: always shown

## Full script

```
SetTextHighlights "350"
```
