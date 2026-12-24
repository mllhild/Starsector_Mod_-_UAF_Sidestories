# 02 · Bar Event 1: the first contract

> Source: Gemini lines 298–397 (user rules at 298–312). Status: **in the game** (UAF Sidestories 0.7.0, 2026-12-24). The section "In the mod" says what the game does; the event text below it is the design draft, and the game uses shorter versions of it.

## Summary

The player meets Inari, drunk and flirtatious, in a UAF bar. She offers a **trade** contract (player has civilian cargo ships) or a **smuggling** contract (small fleet). The House LaFayette emblem is visible in the illustration but not mentioned until the contract is signed. On return, if the player has her abandoned shuttle, she confronts them about it. Success makes her a **Low** importance contact.

## In the mod

- Inari is always in the bar on **New Aurora** at the start.
- **Trade** (45 days, 32,000 credits) if you have civilian freighters, **smuggling** (45 days, 45,000, transponder off) if the fleet is small. If neither fits she points you to Nia or Alexandra.
- A **UAF-commissioned** captain who has the shuttle can give it back at the signing (+25).
- Declining, politely or rudely (−5), starts a 60-day cooldown. A second decline sends her into the [ruin spiral](03-ruin-spiral.md).

| Outcome | Pay | Relationship |
|---|---|---|
| 1A · take the shuttle as payment | none | ±0 |
| 1B · right of salvage | full | −20, later gains −30 % |
| 1C · return it | full + 50 % of the shuttle's value | +15 |
| 2 · no shuttle in the fleet | full | +10 |

- All four make her a **Low** contact. She arrives as a potential contact that you develop in the Contacts tab.
- If you had the shuttle and sold or stored it, she finds out after three jobs and asks for an explanation: right of salvage, or its value comes out of her next payments.
- If you returned it, a short message greets you when you dock where she is.

## Trigger and requirements

- The bar on New Aurora; player not hostile to the UAF.
- `$global.uafss_inari_state == unmet`.
- Branch A if the fleet has at least one civilian cargo hull; Branch B if the fleet is small (suggested: total DP or fleet points under a threshold). If both apply, A wins. If neither applies, she suggests Nia or Alexandra.

## Flow

### Setup (bar description)

> You push through the frosted doors of the spaceport lounge and spot a striking figure in a corner booth: a tall fox-eared naval officer in a half-unbuttoned UAFNV jacket, a fur-trimmed coat over her shoulders, an empty crystal decanter beside two glasses. Her cheeks are flushed, and her smile is warm and dangerously inviting as she sizes up your coat and docking pass.

**Illustration:** Inari leaning across the table, a stack of datapads and a heavy brass signet stamp by her hand. The House LaFayette emblem is visible on the stamp. **Not mentioned in text.**

### Branch A · Trade contract

> "Now that's the stride of a captain with actual cargo bays instead of just gunports. Buy a poor, neglected logistics officer a drink, Captain? I have a surplus manifest stuck in customs limbo. Completely legitimate, terribly profitable, and far too big for the local puddle-jumpers."

### Branch B · Smuggling contract

> "Small signature, fast engines, and you don't look like the type to ask awkward questions at customs. Sit down, darling, let me pour you something strong. I have a delicate little shipment that needs to slip past a few overly curious inspectors."

Options: *Hear her out* · *Decline politely* · *Decline rudely*

### Signing (the emblem reveal)

> After some haggling, with Inari leaning close enough that you catch spiced liquor and expensive perfume, you agree. She presses her brass signet onto the transfer chit. The bar's neon catches the stamped crest beside her signature, *Inari Masoko LaFayette*: a fox-ear silhouette intertwined with a naval star.

- If `$global.uaf_hemFayette_explored`: *You pause. You have seen that exact emblem before, stencilled across the cargo bulkheads and scuffed onto the hangar deck of the half-built station above New Aurora.*
- Otherwise: *The crest looks distinctly noble, the kind of old-money seal you'd expect on a flagship bulkhead rather than a bar freight contract.*

> She notices your gaze linger, raises her glass with a wry, slightly bitter smirk, and winks. "Don't mind the fancy crest, Captain. Just make sure the cargo arrives intact."

The contract starts as a standard delivery or smuggling mission with a time limit.

## Resolution

### Outcome 1 · Success, player has the shuttle

> Her tipsy manner vanishes the instant her datapad pulls your docking manifest. Her eyes lock on the hull registration of the UAF shuttle in your roster. Her ears flatten. "You have some nerve docking here with that hull, Captain. That shuttle isn't salvage. It's private family property, and its last flight log was mine. Explain yourself before I call port security."

| Option | Line | Result |
|---|---|---|
| **1A · Take it as payment** (needs success) | You did the job to the letter; the shuttle was abandoned in an unguarded derelict with wiped transponders. You waive the fee and call it even. | "Cold-blooded, aren't you? Fine. Keep it. Just don't expect me to smile when I see it on the dock." **No payout, keep shuttle, relationship ±0, Low contact.** |
| **1B · Right of salvage** | "Abandoned hardware in an unmonitored hull is fair salvage under sector law, Lieutenant. Finders keepers." | "Spoken like every other vulture in this sector. Take your credits and get out of my sight." **Full payout, keep shuttle, −20 relationship, all future gains −30 %, Low contact (strictly business).** |
| **1C · Return it** | You slide the docking keys across. "It looked like it belonged to someone who wasn't finished with it yet." | "I... didn't think anyone in this sector still knew the meaning of decency. Take this on top of your fee. I insist." **Shuttle removed, full payout + 50 % of shuttle value, +15 relationship, Low contact.** |

### Outcome 2 · Success, no shuttle

> Inari reviews the confirmation, visibly relieved, and slides your pay across with a fresh drink. She stamps the receipt; the crest gleams under the lounge lights.

- If `$global.uaf_hemFayette_explored`: *Looking at the emblem, and at the sidelined officer nursing cheap liquor in a corner booth, the pieces fall into place. The half-built skeleton above New Aurora, the abrupt halt in construction, the family dedication on its hangar floor: all of it belongs to the woman across from you.*

**Full payout, +10 relationship, Low contact.**

### Outcome 3 · Failed or abandoned

Goes to [the ruin spiral](03-ruin-spiral.md) (cooldown, then the second-chance contract).

## Flags

`$global.uafss_inari_state` (`bar1`, then `contact`), `$global.uafss_inari_imp` = `LOW`, `$global.uafss_inari_shuttle` (`player`, `kept`, `returned`), `$global.uafss_inari_repPenalty`.

## Settled questions

- Declining: see above, 60 days, then a second decline counts as a failure.
- 1A gives no relationship on purpose; you keep a ship instead of the pay.
- A shuttle sold or stored before the report is found out later, after three jobs.
