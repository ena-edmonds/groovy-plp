package minesweeper

class Tile {
    boolean bomb
    boolean visible
    boolean flagged
    int bombsNear
    int x
    int y

    // constructor
    public Tile(x, y) {
        this.bomb = false
        this.visible = false
        this.flagged = false
        this.bombsNear = 0
        this.x = x
        this.y = y
    }

    // single required getter, all others and their setters are implicit thanks to the Groovy compiler!
    def getCoordinates() { return [x, y] }

    // default methods
    String toString() {
        if(flagged) return "[F]"
        if(visible) return "[$bombsNear]"
        return "[ ]"
    }

    boolean asBoolean() { bomb }
}