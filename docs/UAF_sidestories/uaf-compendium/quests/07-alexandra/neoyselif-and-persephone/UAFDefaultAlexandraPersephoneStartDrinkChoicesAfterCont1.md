# UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont1

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Neoyselif, Purcellyra and Persephone Natasya · rules.csv row 1013 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFDefaultAlexandraPersephoneDrinkChoicesAfterCont1`.
- **Reached from:**
  - [UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont](UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont.md) (option: "Continue")

## Conditions and variables checked

```
$option == UAFDefaultAlexandraPersephoneDrinkChoicesAfterCont1
```

Variables / flags checked: `$option`

## Text shown

> "A couple of suggestions, $playerName." She puts an arm around you. "One. Try not to ask too many personal questions." You try to ask why, but she shuts you down before continuing. "Two. Do not ask about her loved ones. Maybe she’ll tell you one day, but it will be on her terms. Three. Do not mention the Permaisuri in her presence unless the chain of command demands it. Or else..." She shakes her head, making it clear unpleasant things would be in store. Another drink passes Alexandra’s lips, punctuated by a sigh of relief. "I know she can be a handful but do your best. I know she will be an asset to your cause." She looks at you, half-commanding, half-pleading.
>
> "You get a capable officer, I get to keep you around longer. It’s a win-win." Alexandra gives you an encouraging expression while filling another glass.

## Images shown

_No image change._

## Player options

- **"Continue"** (`UAFDefaultAlexandraPersephoneDrinkChoicesAfterCont2`)
  - Leads to: [UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont2](UAFDefaultAlexandraPersephoneStartDrinkChoicesAfterCont2.md)
  - Availability: always shown

## Full script

```
(empty)
```
