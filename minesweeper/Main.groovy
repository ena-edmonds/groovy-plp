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

class Grid {
    private tiles;
    private width;
    private height;
    private bombs_total;
    private bombs_found;
    private false_flags;
    private to_click;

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
        for(i in 0..width-1) for(j in 0..height-1) tiles[i][j] = new Tile(i, j)
        Random r = new Random()
        for(i in 1..bombs_total) {
            def chosen_x = []
            def chosen_y = []

            def rx = r.nextInt(width)
            def ry = r.nextInt(height)

            while(chosen_x.contains(rx)) rx = r.nextInt(width)
            while(chosen_y.contains(ry)) ry = r.nextInt(height)

            chosen_x.add(rx)
            chosen_y.add(ry)

            tiles[rx][ry].setBomb(true)
        }
        this.bombs_found = 0
        this.false_flags = 0
        this.to_click = (width * height)-bombs_total
        setSurrounding()
    }

    // getters
    public getHeight() {height}
    public getWidth() {width}
    public Tile getTile(x, y) {return tiles[x][y]}
    
    // other methods
    public inBounds(x, y) {return (x >= 0 && x < getWidth()) && (y >= 0 && y < getHeight())}

    public getSurrounding(x, y) {
        def nearby = []
        for(i in x-1..x+1) for(j in y-1..y+1) if(inBounds(i, j) && !(i==x && j==y)) nearby.add(getTile(i, j))
        return nearby
    }

    def setSurrounding() {
        for(i in 0..getWidth()-1) for(j in 0..getHeight()-1) {
            def near = 0
            for(Tile t : getSurrounding(i, j)) if(t.isBomb()) near++
            tiles[i][j].setBombsNear(near)
        }
    }

    public click(x, y) {
        Tile temp = getTile(x, y)
        if(temp.isFlagged()) {
            println("Tile is flagged! Cannot click until unflagged.")
            return temp;
        }
        if(temp.isVisible()) return temp
        tiles[x][y].setVisible(true)
        to_click--
        if(temp.getBombsNear() == 0) for(Tile t : getSurrounding(x, y) as Tile[]) {
            click(t.getCoordinates()[0], t.getCoordinates()[1])
        }
        return temp
    }

    public flag(x, y) {
        if(tiles[x][y].isFlagged()) {
            unflag(x, y)
            return
        }
        tiles[x][y].setFlagged(true)
        if(tiles[x][y].isBomb()) bombs_found++
        else false_flags++
    }

    public unflag(x, y) {
        if(!tiles[x][y].isFlagged()) {
            flag(x, y)
            return
        }
        tiles[x][y].setFlagged(false)
        if(tiles[x][y].isBomb()) bombs_found--
        else false_flags--
    }

    public cleared() {bombs_total == bombs_found && false_flags == 0 && to_click == 0}

    def displayBoard() {
        println("========================================")
        print("     ")
        for(i in 0..getWidth()-1) {
            if(i < 10) print(i + "  ")
            else print(i + " ")
        }
        println("")
        for(j in 0..getHeight()-1) {
            if(j < 10) print(j + " | ")
            else print(j + "| ")
            for(i in 0..getWidth()-1) print(tiles[i][j])
            println("")
        }
        println("Total bombs on board: " + bombs_total)
    }
}

class Game {
    static def game
    static def active

    static start(int d) {
        game = new Grid(d) 
        active = true
    }
    static showGame() {game.displayBoard()}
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

void main() {
    println("Welcome to Minesweeper!")
    println("Please input a difficulty 0-2: ")
    def diff = System.in.newReader().readLine() as Integer
    Game.start(diff)
    while(!Game.won()) {
        Game.showGame()
        println("Do you want to click (C) or flag (F)? ")
        def choice = System.in.newReader().readLine()
        choice = choice.toUpperCase().trim()
        println("Where do you want to perform this action? Please input X, Y coordinates: ")
        def coords = System.in.newReader().readLine().split(",?\\s*")
        def x = coords[0] as Integer
        def y = coords[coords.length-1] as Integer
        if(choice.equals("C") || choice.equals("CLICK")) def t = Game.click(x, y)
        else if(choice.equals("F") || choice.equals("FLAG")) Game.flag(x, y)
        else println("ERROR: Invalid move! Please retry")
    }
}