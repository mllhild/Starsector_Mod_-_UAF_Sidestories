# UAFSophiaAskedForDetails2

_Quest line: Keycard store, Sophia, crates and misc hooks · rules.csv row 1572 · [back to chart](README.md)_

## Event name (rules.csv id)

`UAFSophiaAskedForDetails2`

## How it starts / trigger

- **Trigger:** `DialogOptionSelected`
- Fires when the player picks option `uaf_sophia_appear`.
- **Reached from:**
  - [UAFSophiaAskedForDetails](UAFSophiaAskedForDetails.md) (option: "Continiue")

## Conditions and variables checked

```
$option == uaf_sophia_appear
```

Variables / flags checked: `$option`

## Text shown

Extra text added by script:

```
AddText "Hello, my name is Sophia Raasyak. You can just call me Sophia, if you prefer."
AddText "Your drinks arrive just in time." highlight
AddText "Oh, good huh? Our drinks are here. Let's have a sip before we talk further"
```

## Images shown

- `SaveCurrentVisual`
- Conversation with (portrait) `uaf_admin_sophia`

## Player options

- **"Take a sip"** (`uaf_sophia_drink`)
  - Leads to: [UAFSophiaAskedForDetails3](UAFSophiaAskedForDetails3.md)
  - Availability: always shown

## Full script

```
SaveCurrentVisual
BeginConversation uaf_admin_sophia
AddText "Hello, my name is Sophia Raasyak. You can just call me Sophia, if you prefer."
AddText "Your drinks arrive just in time." highlight
AddText "Oh, good huh? Our drinks are here. Let's have a sip before we talk further"
```
