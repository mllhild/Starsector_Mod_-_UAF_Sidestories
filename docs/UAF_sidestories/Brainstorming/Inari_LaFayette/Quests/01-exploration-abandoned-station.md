# 01 · Exploring the abandoned station above New Aurora

> Source: Gemini lines 220–292. Status: **in the game** (UAF Sidestories 0.7.0, 2026-12-24). The section "In the mod" says what the game does; the event text below it is the design draft, and the game uses shorter versions of it.

## Summary

The player's first visit to the station, in the four stages vanilla uses for abandoned stations. Two goals: show that the station was **built in the wrong order** and abandoned early, and plant the **fox-and-star emblem** of House LaFayette, half in text and half in illustrations, so Bar Event 1 can pay it off.

## In the mod

- **Hem Fayette** replaces the UAF habitat above New Aurora on game start and shows on the map from anywhere in the system.
- The first visit runs the four stages below. Stage 2 sets `$global.uaf_hemFayette_explored`.
- Stage 3 opens a two-way transfer screen: take what the work crews left (including the brass nameplate) or leave cargo of your own.
- When you leave, the vaults vent. Whatever is still inside drifts out as cargo pods, and if you left the shuttle it floats beside the station as a derelict (UAFS *Wisteria*).
- After that visit the station stores nothing until the charter in [file 12](12-hem-fayette-reconstruction.md) opens the vaults again.
- The nameplate can't be sold. Its use comes later, in the debt scene of [file 03](03-ruin-spiral.md).

## Trigger

- Player interacts with the station orbiting New Aurora for the first time.
- Each stage fires once.
- Sets `$global.uaf_hemFayette_explored = true` at stage 2 (the stage that names the project).

## Stage 1 · Approach

> Your sensor suite resolves the contact orbiting New Aurora into an anomalous silhouette. Unlike standard Domain-era derelicts, whose spines are built outward in neat, symmetrical rings, this structure looks as though it were assembled entirely out of order. Fully pressurised cargo vaults and heavy capital-grade docking clamps sit bolted onto an unfinished skeletal truss, while the reactor housing and command spire are bare girders open to vacuum.
>
> There are no running lights, no UAF transponder pings, and no patrol craft keeping watch. Yet the hull shows no battle scars, micrometeorite pitting or salvage torch marks. Construction simply stopped mid-weld, leaving an expensive, half-finished giant drifting silently above the capital world.

**Illustration 1:** wide exterior shot against New Aurora's atmosphere. Pristine cargo blocks and docking arms jut out of raw scaffolding; a faded fox-and-star emblem is painted across the main docking bulkhead.

Options: *Dock with the primary pressurised arm and explore* · *Leave the station alone*

## Stage 2 · Entering the station

> Your boarding party cycles through an airlock whose seals are still factory-fresh, into a cavernous transit concourse that smells faintly of ozone, preservative grease and stale air. Emergency strip-lights flicker on, drawing trickle power from auxiliary solar arrays, and reveal neatly stacked structural panels, unopened crates of wiring harnesses and idle zero-g welding rigs tethered to the rafters.
>
> Everywhere your beams sweep, the same crest appears: stencilled on blast doors, stamped into floor grates, printed on tarps over uninstalled life-support units. A fox-ear silhouette intertwined with a naval star, and faded lettering: PROJECT HEM FAYETTE · PRIVATE CAPITAL VENTURE. Whoever funded this place poured a fortune into top-grade engineering before walking away, or being forced out.

**Illustration 2:** an immaculate but empty corridor; a flashlight beam picks out the emblem and the "HEM FAYETTE" stencil on a bulkhead.

Options: *Inspect the cargo vaults* · *Proceed to the hangar* · *Return to your ship*

## Stage 3 · First entry into item storage

> The storage sector was clearly built first, and to extravagant standards. Rows of climate-controlled bays, automated cargo rails and reinforced lockers stretch deep into the hull, all operational and all unguarded.
>
> Most bays are empty, waiting for freight that never arrived. Near the foreman's glass-walled tally booth your crew finds what the work crews left in a hurry: a crate of vacuum-sealed UAF luxury rations, a few pallets of industrial metals, and a battered brass nameplate bearing the fox-and-star crest, torn from its wall mount and tossed onto a manifest desk. No customs officers, no security drones. A zero-cost warehouse for anyone bold enough to trust an abandoned construction site.

Optional loot: small stash of supplies and metals, 1–2 luxury goods or a UAF confection (pretzels and croissants fit Inari's canon gift).

Options: *Transfer items to or from storage* · *Head to the hangar*

## Stage 4 · First entry into ship storage

> The main hangar could berth cruisers; its magnetic mooring clamps still gleam under amber diagnostic lights. The berths are empty, save one slip near the auxiliary control tower.
>
> Inside sits an intact UAF military shuttle, powered down on its struts with its ramp half lowered. It is no wreck: its fuel cells are drained and its flight logs wiped, except the final entry, a single high-priority administrative clearance code logged before the transponder was switched off. Someone of rank, or of desperation, landed here after construction stopped, took one last look around, and left on a private transport.
>
> Beside the mooring clamp, painted on the deck beneath the fox-and-star emblem, is a dedication that was never bolted into place: "Dedicated to the UAF Navy · Funded by House LaFayette."

**Illustration 3:** the shuttle in the dim, oversized hangar, the scuffed emblem and dedication on the deck beside its landing gear.

Options: *Take the shuttle* · *Go back to the vaults* · *Return to your flagship*

## Hooks this event sets up

| Hook | Used in |
|---|---|
| `$global.uaf_hemFayette_explored` | Bar Event 1 emblem text (file 02) |
| Player owns the shuttle | Shuttle confrontation (file 02) |
| Player left cargo or the shuttle | They drift beside the station after the visit |
| The brass nameplate | Given back to Inari after paying her debts: +10 relationship (file 03) |

## Settled questions

- The old "Domain-era O'Neill cylinder" description is gone with the old entity; the new station has its own text.
- The clearance code in the shuttle log is Inari's: at the confrontation she says "its last flight log was mine".
