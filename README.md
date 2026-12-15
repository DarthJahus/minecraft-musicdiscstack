# Music Disc Stack

Music discs stack to **16**.

## Installation
- Required on the server;
- Optional on the client:
  without it, players:
  - can see and take stacks
  - cannot keep the discs stacked
  - cannot create stacks.

## Behavior
- Only identical discs stack together.
- The jukebox takes one disc from the stack to play it; the rest of the stack stays put.
- Hoppers move one disc at a time from a stack.
- Renaming a stack in an anvil keeps the stack intact.

## 26.4: chest above the jukebox (expected behavior)
- The jukebox takes the discs from the chest above it, and returns them to the chest when the music stops.
- A whole stack goes in: the chest content is a playlist, and also a storage for the discs.
- If one wants a disc to be read twice, he can simply divide the stack into two slots.

One code base, one build, for 26.3 and 26.4.

## License
Apache-2.0
