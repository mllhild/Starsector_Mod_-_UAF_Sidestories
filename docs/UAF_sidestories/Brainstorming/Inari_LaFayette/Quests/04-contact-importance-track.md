# 04 · Contact importance track and bar loop

> Source: Gemini lines 27–31, 146–149, 324–328 (user), 411–421, 503–508. Status: **in the game** (UAF Sidestories 0.7.0, 2026-12-24). This file describes the game, not the draft.

## Summary

Inari is meant to be the first NPC whose **contact importance changes** during play. It goes Very Low → Low → Medium → High. Importance decides which chain she can start and where she is found. The size of her jobs depends on a second value, her **Connections**.

## Tiers

| Tier | Reached by | Lost by | Unlocks |
|---|---|---|---|
| **Very Low** | Second-chance contract succeeds, or you pay her debts (file 03); or Chain 2 fails the first time (file 06) | Chain 1 fails → contact lost | Chain 1 at 20 Connections |
| **Low** | Bar Event 1 succeeds (default start); or Chain 1 completed from Very Low | Chain 2 fails → Very Low | Chain 1 at 20 Connections, or straight to Chain 2 at 45 |
| **Medium** | Chain 2 completed; or rescued from pirate-held Entiaris while it was UAF (file 08) | Chain 2 second failure → contact gone | Chain 3 at 70 Connections. A dismissed Inari is also Medium, at Nia's on Vermilion, but offers no jobs |
| **High** | UAF conquers Entiaris while she is Medium and she becomes governor (file 07) | Entiaris lost (file 08) → Medium; player takes Entiaris (file 09) | Governing missions on Entiaris; at 80+ she resigns and runs a colony of yours |


## Greetings and relationship

She greets you by relationship: 75 Adoring, 50 Enamored, 25 Welcoming, 10 Favorable, −9 to 9 Neutral, −10 Suspicious, −25 Inhospitable, −50 Hostile, −75 Vengeful. **From −25 down she gives you no work.**

- Gifts, every 30 days: 10 croissants or pretzels, or 10 Choco Lava Cakes, for +5.
- Small talk: about the station and about where she lives, +3 once each.
- Finished jobs raise it, a failed job costs −5.

## Jobs

She stays on New Aurora as a contact. Her board offers what fits your fleet, and each offer stays up for 30 days.

| Job | What it is |
|---|---|
| Freight | Cheap bulk goods in large amounts to a UAF or allied port |
| Smuggling | Contraband (organs, drugs, heavy armaments, gamma cores, Domain-grade parts, Semibreve launchers) with the transponder off |
| Pick-up smuggling | Collect the goods somewhere else first, then deliver |
| Bounty | Destroy a fleet |
| Contract negotiation | See below |

## Connections

Connections are the size of her network. They set how many jobs she gives, how big and dangerous they are, and when the upgrade chains open. They replaced the old rule of 5 quest points per chain.

| Connections | Tier | Opens |
|---|---|---|
| 0 | A few old friends | |
| 20 | Regional network | [Upgrade Chain 1](05-upgrade-chain-1-black-market.md) |
| 45 | Federation-wide network | [Upgrade Chain 2](06-upgrade-chain-2-auroran-politics.md); she asks you to save the mansion |
| 60 | | Buying back the mansion |
| 70 | Sector-wide network | [Upgrade Chain 3](07-upgrade-chain-3-entiaris-governorship.md) |
| 100 | Sector-wide network, with enemies to match | Harder jobs: shorter deadlines, more raiders, bounty targets with escorts |
| 150 | Power broker of the Sector | |
| 250 | A shadow ministry | Soft cap at 500 |

- **Jobs at once:** 1, 2 from 35, 3 from 70, 4 past 100, 5 past 200.
- **Raiders** go after her deliveries more often (up to 60 % at 100, 85 % beyond) and get stronger with every point.

| Source | Connections |
|---|---|
| Normal job | +1 |
| Contract negotiation, trade / back-channel | +5 / +6 |
| Trip with Inari to an old friend | +12 each |
| Introducing her through one of your other trade contacts | +2 to +12, once per contact |
| Hem Fayette, Phase 1 / restored | +10 / +25 |
| Buying back the mansion | +10 |

### Contract negotiations

One at a time, 90 days. She sends you to a representative of another faction. If the UAF stands at +10 or better with them it is an official **trade contract**; otherwise it is a **back-channel**, met with the transponder off. They want a favour first (goods they lack, or raiders cleared), or a signing bonus of 60 % of the reward (at least 10,000 credits).

### Trips with Inari aboard

She rides along as a passenger to meet an old friend, 120 days per trip. You need relationship 10+. The friend and Inari each gain +5, and Connections go up by 12. While she is aboard you can visit her on the Fleet tab, Passengers channel.

| Friend | Where | Connections needed |
|---|---|---|
| Nia Auroria | Vermilion | 15 |
| Alexandra | Nur | 30 |
| Rena "Miss Choco Lava" Jac-Al | Favonius | 50 |

## The LaFayette mansion

Thirty rooms on the cliffs above the capital, lost to the family's debts and due for demolition in **cycle 212**.

1. At relationship 10 you can ask where she lives.
2. At Connections 45 and relationship 25 she shows you the demolition permit and asks for help.
3. At Connections 60 you can buy it for **1,500,000 credits**: +20 relationship, +10 Connections. She refuses the deed, because the court would eat her alive, so the house stays yours.
4. You can visit it from New Aurora and **retire there**. It is also an option in the vanilla retirement dialogue.
5. 20 days later she asks a favour that depends on who she is by then:

| Inari is | She asks for |
|---|---|
| Very Low contact on Aoi | A visit to the gardens |
| Low | One room, rented |
| Medium | A wing |
| High | The whole house |
| Elsewhere (governor, administrator) | Permission to visit the gardens |
| Officer or partner | Shore leave at the next Aoi docking; the more levels she has, the more confidently she asks |

Granting it gives +5, and shore leave +5 more when it happens. Refusing costs −3.

## Settled rules

- Importance never rises from relationship alone, only through the chains and Entiaris. **Very High** is not for Inari; it belongs to faction leaders.
- A **Low** contact can start Chain 2 without Chain 1. A **Very Low** contact has to do Chain 1 first.
- Without the conquest of Entiaris she stays **Medium** for good. There is no time limit.
- Contact work ends when she is an officer, partner or crew. As your administrator she stays a contact at the colony she runs.
- `$global.uafss_inari_qp` still counts finished jobs, but nothing depends on it any more.
