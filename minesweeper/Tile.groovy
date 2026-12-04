package minesweeper

class Tile {
    private bomb;
    private visible;
    private flagged;
    private bombs_near;
    private x;
    private y;

    public Tile(int x, int y) {
        this.bomb = false;
        this.visible = false;
        this.flagged = false;
        this.bombs_near = 0;
        this.x = x;
        this.y = y;
    }

    // getters
    boolean isBomb() { bomb; }
    boolean isVisible() { visible; }
    boolean isFlagged() { flagged; }
    int getBombsNear() { return bombs_near; }
    def getCoordinates() { return [x, y]; }

    // setters
    def setBomb(boolean b) { bomb =  b; }
    def setVisible(boolean v) { visible = v; }
    def setFlagged(boolean f) { flagged = f; }
    def setBombsNear(int n) { bombs_near = n; }

    // toString
    String toString() {
        //if(bomb) return "[B]"
        if(flagged) return "[F]"
        if(visible) return "[" + getBombsNear() + "]";
        return "[ ]";
    }
}