# UAFKeycardStoreRumorsBarEventStart

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1550 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFKeycardStoreRumorsBarEventStart`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `UAFKeycardStoreRumorsStart`.
- **Reached from:**
  - [UAFKeycardStoreRumorsBarEvent](UAFKeycardStoreRumorsBarEvent.md) (bar event: "Take a seat near the group and listen")

## Conditions and variables checked

```
$option == UAFKeycardStoreRumorsStart
```

Variables / flags checked: `$option`

## Text shown

> "Hey, you guys ever heard of a special economic zone on Favonius?"
>
> A guy takes a huge gulp of his drink, "Yeah? Pray tell, what's so special about it? A more expensive corpo-tourist trap?"
>
> "According to the info I got, they have exclusive deals specific to that area. I heard someone was even able to snag top-of-the-line, factory-fresh assets from there. But… there's a catch."

## Images shown

- Portrait of `uaf_keycard_store_rumor_npc_a`
- Second portrait `uaf_keycard_store_rumor_npc_b`
- Third portrait `uaf_keycard_store_rumor_npc_c`

## Player options

- **"Continue listening"** (`UAFKeycardStoreRumorsCont`)
  - Leads to: [UAFKeycardStoreRumorsBarEventCont](UAFKeycardStoreRumorsBarEventCont.md)
  - Availability: always shown

## Full script

```
ShowPersonVisual false uaf_keycard_store_rumor_npc_a
ShowSecondPerson uaf_keycard_store_rumor_npc_b
ShowThirdPerson uaf_keycard_store_rumor_npc_c
SetTextHighlights "Favonius"
```
