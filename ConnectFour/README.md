# Connect Four (LLD)

Two-player Connect Four low-level design implementation in Java.

## Reference
- [Hello Interview — Connect Four Problem Breakdown](https://www.hellointerview.com/learn/low-level-design/problem-breakdowns/connect-four#verification)

## Classes
- `ConnectFour` — CLI entry point and game loop
- `Game` — manages turns, move validation, win/draw transitions, undo history, and board visualisation
- `Board` — manages the grid, disc placement, full-board check, and 4-in-a-row win detection
- `Player` — represents a player with a `DiscColor` and optional name
- `Move` — records a move (`player`, `row`, `col`) for undo support
- `DiscColor` — `RED`, `BLUE`
- `GameState` — `IN_PROGRESS`, `WON`, `DRAW`
