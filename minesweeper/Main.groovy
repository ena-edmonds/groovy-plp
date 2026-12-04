import minesweeper.*

// void main() {
//     println("Welcome to Minesweeper!")
//     println("Please input a difficulty 0-2: ")
//     def diff = System.in.newReader().readLine() as Integer
//     Game.start(diff)
//     while(!Game.won()) {
//         Game.showGame()
//         println("Input a move in the format of an action click (C) or flag (F), followed by space-separated x y coordiantes: ")
//         def choice = System.in.newReader().readLine()
//         choice = choice.toUpperCase().trim().split(",?\\s*")
//         def x = choice[2] as Integer
//         def y = choice[choice.length-1] as Integer
//         if(choice[0].equals("C") || choice.equals("CLICK")) def t = Game.click(x, y)
//         else if(choice[0].equals("F") || choice.equals("FLAG")) Game.flag(x, y)
//         else println("ERROR: Invalid move! Please retry")
//     }
// } d

void main() {
    def g = Gui()
    //g.startGui()
}