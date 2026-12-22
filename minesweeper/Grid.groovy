package minesweeper

class Grid {
    private tiles
    int width
    int height
    int bombsTotal
    int bombsFound
    int falseFlags
    int toClick

    // constructor
    public Grid(int d) {

        // a switch case determines grid size and bomb total based on difficulty chosen
        switch(d) {
            case 1:
                this.bombsTotal = 40 // medium, 16x16 with 40 bombs
                this.width = 16
                this.height = 16
                break
            case 2:
                this.bombsTotal = 99 // hard, 30x16 with 99 bombs
                this.width = 30
                this.height = 16
                break
            default: // easy difficulty is also defaulted to if any other number is input
                this.bombsTotal = 10 // easy, 9x9 with 10 bombs
                this.width = 9
                this.height = 9
                break
        }

        // initialize the tile grid and populate it first with empty tiles, then randomly picks bombsTotal tiles to make bombs
        this.tiles = new Tile[width][height]
        for(i in 0..width-1) for(j in 0..height-1) tiles[i][j] = new Tile(i, j)
        setBombs()

        this.bombsFound = 0
        this.falseFlags = 0
        this.toClick = (width * height) - bombsTotal // tiles left to click, a game is not won until all bombs are flagged AND all non-bomb tiles have been revealed
        setSurrounding() // populate all tiles with information about how many bombs are nearby now that they've been placed
    }

    // getters and checkers
    public Tile getTile(x, y) {return tiles[x][y]}

    public inBounds(x, y) {return (x >= 0 && x < getWidth()) && (y >= 0 && y < getHeight())}
    public cleared() {bombsTotal == bombsFound && falseFlags == 0 && toClick == 0}

    public getSurrounding(x, y) {
        def nearby = []
        for(i in x-1..x+1) for(j in y-1..y+1) if(inBounds(i, j) && !(i==x && j==y)) nearby.add(getTile(i, j))
        return nearby
    }

    def show() {
        println("========================================")
        print("    ")
        for(i in 1..getWidth()) { // column numbers
            if(i < 10) print("$i  ")
            else print("$i ")
        }
        println("")
        for(j in 1..getHeight()) { // row numbers + the actual tiles
            if(j < 10) print("$j  ")
            else print("$j ")
            for(i in 1..getWidth()) print("["+tiles[i-1][j-1]+"]")
            println("")
        }
        println("Total bombs on board: $bombsTotal")
    }

    // interactors
    private setBombs() { // randomly place the bombs around the grid
        Random r = new Random()
        for(i in 1..bombsTotal) {
            def chosenX = []
            def chosenY = []

            def rx = r.nextInt(width)
            def ry = r.nextInt(height)

            while(chosenX.contains(rx)) rx = r.nextInt(width)
            while(chosenY.contains(ry)) ry = r.nextInt(height)

            chosenX.add(rx)
            chosenY.add(ry)

            tiles[rx][ry].setBomb(true)
        }
    }

    private setSurrounding() { // set up the bombsNear value for every tile on the grid
        for(i in 0..getWidth()-1) for(j in 0..getHeight()-1) {
            def near = 0
            for(Tile t : getSurrounding(i, j)) if(t) near++
            tiles[i][j].setBombsNear(near)
        }
    }

    def click(x, y) {  // returns true if a bomb is clicked, false otherwise
        if(!inBounds(x, y) || tiles[x][y].isVisible()) return false
        if(tiles[x][y].getFlagged()) return false
        tiles[x][y].setVisible(true)
        toClick--
        if(!tiles[x][y].getBombsNear()) for(Tile t : getSurrounding(x, y) as Tile[]) click(t.getCoordinates())
        return tiles[x][y].asBoolean()
    }

    def flag(x, y) { // does not return, sets a tile to be flagged, or unflags it if already flagged
        if(tiles[x][y].getVisible()) return
        if(tiles[x][y].getFlagged()) {
            unflag(x, y)
            return
        }
        tiles[x][y].setFlagged(true)
        if(tiles[x][y]) bombsFound++
        else falseFlags++
    }

    def unflag(x, y) { // if attempting to flag an already flagged tile, unflag it
        tiles[x][y].setFlagged(false)
        if(tiles[x][y]) bombsFound--
        else falseFlags--
    }
}