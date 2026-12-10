# UAFddroOfferTextContact1

_Quest line: Alexandra: conversations, missions, Persephone, rep rewards / Contact missions (extraction, dead drop, spysat, procurement) · rules.csv row 954 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFddroOfferTextContact1`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_ddro_start`.
- **Reached from:**
  - [UAFddroOfferOption](UAFddroOfferOption.md) (option: "Ask about the secret package delivery (Special)")

## Conditions and variables checked

```
$option == uaf_ddro_start
```

Variables / flags checked: `$option`

Variables / flags set:

```
$missionId = UAFAlexandraDeadDropMission
```

## Text shown

> $PersonName looks you over silently for a moment, then nods, seemingly satisfied.
>
> "I don't want any questions, it's a simple task. Deliver this item to the specified location in $ddro_systemName, $ddro_dist light-years away. Don't be seen making the drop, and don't tell anyone about it. The reward is $ddro_reward credits." $HeOrShe taps at $hisOrHer datapad and your display is overlaid with $ddro_aOrAnThing. 
>
> "That is all there is to it. Do you accept my terms?"

## Images shown

_No image change._

## Player options

- **"Accept"** (`contact_accept`)
  - Leads to: no rule in rules.csv (handled by Java code or the base game)
  - Availability: always shown
- **"Decline"** (`contact_decline`)
  - Leads to: no rule in rules.csv (handled by Java code or the base game)
  - Availability: always shown

## Full script

```
$missionId = UAFAlexandraDeadDropMission
Highlight $ddro_dist $ddro_reward $ddro_aOrAnThing
Call $ddro_ref showMap "Destination: $ddro_systemName"
```
