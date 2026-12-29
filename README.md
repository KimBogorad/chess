# Java Chess

A local two-player chess game written in plain Java, with no external libraries. The rules engine is separate from the display, so the same game can run in a graphical window or in the terminal.

![The game board after a few opening moves](docs/screenshot.png)

## Features

**Rules**

- Legal movement for every piece. A move that leaves your own king in check is rejected.
- Check, checkmate and stalemate detection
- Castling on both sides, en passant and pawn promotion
- Draw by insufficient material

**Playing**

- Graphical board (Swing): click a piece, then click its destination. The board turns to face the player whose turn it is.
- Terminal board: type moves in standard chess notation, such as `e4`, `Nf3`, `exd5`, `O-O` or `e8=Q`.
- When two pieces can reach the same square but one of them is pinned, the engine picks the legal one by itself.

## Run the game

You need [Java 17 or newer](https://adoptium.net/). Check your version with `java -version`.

1. Download [`ChessGame.jar`](https://github.com/KimBogorad/chess/raw/master/ChessGame.jar).
2. Double-click it, or run this in the folder you saved it to:

```
java -jar ChessGame.jar
```

### Build from source

Run these from the project folder, in a terminal such as Git Bash, macOS or Linux:

```
git clone https://github.com/KimBogorad/chess.git
cd chess
javac --release 17 -d bin $(find src -name "*.java")
cp -r src/com/chess/resources bin/com/chess/
java -cp bin com.chess.game.Main
```

To package a new JAR:

```
jar cfm ChessGame.jar manifest.txt -C bin .
```

The game opens the graphical board. To play in the terminal, change `new SwingView()` to `new ConsoleView()` in `Main.java` and build again.

## Project structure

```
src/com/chess/
├── game/
│   ├── Main.java             Entry point: creates the game, view and parser
│   ├── GameController.java   Passes each move from the view to the game
│   ├── Game.java             Turns, legal moves, check, mate and draws
│   └── MoveRecord.java       One played move (for the move history, in progress)
├── board/
│   ├── Board.java            The 8x8 grid and the squares each piece can reach
│   └── Position.java         A row and column on the board
├── pieces/
│   ├── GamePiece.java        Abstract base class for all pieces
│   └── King, Queen, Rook, Bishop, Knight, Pawn
├── moves/
│   ├── Move.java             Abstract base class: execute and undo
│   ├── StandardMove, CastlingMove, EnPassantMove, PromotionMove
│   └── MoveFactory.java      Creates the right kind of move
├── parser/
│   ├── Parser.java           Reads chess notation
│   └── ParsedIntent.java     The move the player asked for
├── view/
│   ├── ChessView.java        Interface that every display implements
│   ├── SwingView.java        Graphical board
│   └── ConsoleView.java      Terminal board
├── enums/                    PieceType, PieceColor, GameStatus, MoveFlag, CastlingType
└── resources/images/         Piece images
```

### Class hierarchy

```
GamePiece (abstract)      Move (abstract)         ChessView (interface)
├── King                  ├── StandardMove        ├── SwingView
├── Queen                 ├── CastlingMove        └── ConsoleView
├── Rook                  ├── EnPassantMove
├── Bishop                └── PromotionMove
├── Knight
└── Pawn
```

### How a move works

1. The view sends the move as text, for example `Nf3`.
2. `Parser` turns the text into a `ParsedIntent`.
3. `MoveFactory` finds the pieces that could make the move and creates a `Move` for each.
4. `Game` executes each candidate, checks whether the king is in check, and undoes it.
5. If exactly one legal move is left, it is played and the game status is updated.

## Known issues

- Castling does not check that the squares between the king and rook are empty, and it misses pawns that attack the square the king crosses.
- For one turn after a pawn moves two squares, the square it skipped blocks queens, rooks and bishops.
- On the graphical board, some moves are misread: a pawn move can move a different pawn, and two identical pieces on the same file cannot be told apart.
- The terminal board keeps asking for moves after the game ends.

## Not supported yet

- Draws by threefold repetition and by the fifty-move rule
- Choosing the promotion piece on the graphical board (it always becomes a queen)
- Move history, undo, clocks and a computer opponent
