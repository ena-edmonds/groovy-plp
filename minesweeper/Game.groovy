package minesweeper

class Game {
    static def game
    static def active

    static start(int d) {
        game = new Grid(d) 
        active = true
    }
    static showGame() {game.displayBoard()}
    static getGame() {return game}
    static getActive() {active}
    static won() {
        if(game.cleared()) {
            active = false
            println("All bombs cleared! You win!")
            return true
        } else {
            return false
        }
    }
    static lost() {
        active = false
        println("Clicked a bomb! Game over!")
    }
    static click(x, y) {
        if(!game.inBounds(x, y)) {
            println("Chosen coordinates are out of bounds! Please try again.")
            return;
        }
        if(game.click(x, y).isFlagged()) return;
        if(game.click(x, y).isBomb()) lost()
    }
    static flag(x, y) {
        if(!game.inBounds(x, y)) {
            println("Chosen coordinates are out of bounds! Please try again.")
            return;
        }
        game.flag(x, y)
    }
}