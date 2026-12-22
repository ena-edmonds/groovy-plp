import minesweeper.*

void main() {
    println("Welcome to Minesweeper!")
    println("Please input 0 for GUI mode, or anything else for CLI mode: ")
    if(System.in.newReader().readLine().equals("0")) Gui.start()
    else cliMode()
}

// CLI MODE
void cliMode() {
    def lost = false

    println("Welcome to Minesweeper!")
    println("Please input a difficulty 0-2: ")
    def game = new Grid(System.in.newReader().readLine() as Integer)

    while(!(game.cleared() || lost)) {
        game.show()

        println("Input a move in the format of an action click (C) or flag (F), followed by space-separated x y coordinates: ")
        def choice = System.in.newReader().readLine().toUpperCase().trim().split(",?\\s*")
        def x = (choice[2] as Integer) - 1
        def y = (choice[choice.length-1] as Integer) - 1

        if(game.inBounds(x, y)) {
            if(choice[0].equals("C") || choice.equals("CLICK")) lost = game.click(x, y)
            else if(choice[0].equals("F") || choice.equals("FLAG")) game.flag(x, y)
            else println("ERROR: Invalid move! Please retry")
        } else println("ERROR: Coordinates out of bounds! Please retry")
    }
    if(lost) println("Game Over! Clicked a bomb!")
    else println("All bombs cleared! You won!")
}