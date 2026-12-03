class Grid {
    private tiles;
    private width;
    private height;
    private bombs_total;
    private bombs_found;

    public Grid(int d) {
        switch(d) {
            case 1:
                this.bombs_total = 40; // medium, 16x16 with 40 bombs
                this.width = 16;
                this.height = 16;
                break;
            case 2:
                this.bombs_total = 99; // hard, 30x16 with 99 bombs
                this.width = 30;
                this.height = 16;
                break;
            default: // easy difficulty is also defaulted to if any other number is input
                this.bombs_total = 10; // easy, 9x9 with 10 bombs
                this.width = 9;
                this.height = 9;
                break;
        }
        this.tiles = new Tile[width][height]
        this.bombs_found = 0
        setSurrounding()
    }

    // getters
    public getHeight() {height}
    public getWidth() {width}
    public getTile(x, y) {tiles[x][y]}
    
    // other methods
    def inBounds(x, y) {return (x < 0 || x >= getWidth()) || (y < 0 || y >= getHeight())}

    public getSurrounding(x, y) {
        def nearby = []
        for(i in x) for(j in y) if(inBounds(i, j)) nearby.add(getTile(i, j))
        return nearby
    }

    def setSurrounding() {
        for(i in getWidth()) for(j in getHeight()) {
            near = 0
            for(Tile t : getSurrounding(i, j)) if(t.isBomb()) near++
            tiles[i][j].setBombsNear(near)
        }
    }

    public click(x, y) {
        Tile temp = getTile(x, y)
        if(temp.isFlagged()) {
            println("Tile is flagged, please unflag to click!")
            break
        }
        tiles[x][y].setVisible(true)
        if(temp.getBombsNear == 0) for(Tile t : getSurrounding(x, y)) click(t)
        return temp
    }

    public flag(x, y) {
        if(tiles[x][y].isFlagged) {
            unflag(x, y)
            return
        }
        tiles[x][y].setFlagged(true)
        if(tiles[x][y].isBomb()) incFound()
    }

    public unflag(x, y) {
        if(!tiles[x][y].isFlagged) {
            flag(x, y)
            return
        }
        tiles[x][y].setFlagged(false)
        if(tiles[x][y].isBomb()) decFound()
    }

    public incFound() {bombs_found++}
    public decFound() {bombs_found--}
    public cleared() {bombs_total == bombs_found}

    def toString() {
        println("========================================")
        for(j in getHeight()) {
            for(i in getWidth()) println(tiles[i][j])
            println("")
        }
        println("Total bombs on board: " + bombs_total)
    }
}