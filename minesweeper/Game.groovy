package minesweeper

class Game {
    static game

    // constructor
    static start(int d) { game = new Grid(d) }

    // state getters
    static showGame() { game.displayBoard() }
    static getGame() { game }

    static won() {
        if(game.cleared()) {
            println("All bombs cleared! You win!")
            return true
        } else return false
    }
    static lost() { println("Clicked a bomb! Game over!") }

    // game interaction
    static click(x, y) {
        if(!game.inBounds(x, y)) {
            println("Chosen coordinates are out of bounds! Please try again.")
            return
        }
        if(game.click(x, y).isFlagged()) return
        if(game.click(x, y).isBomb()) lost()
    }
    
    static flag(x, y) {
        if(!game.inBounds(x, y)) {
            println("Chosen coordinates are out of bounds! Please try again.")
            return
        }
        game.flag(x, y)
    }
}