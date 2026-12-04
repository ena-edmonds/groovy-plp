package minesweeper

import minesweeper.*
import groovy.swing.SwingBuilder
import javax.swing.*
import java.awt.*

class Gui {
    def swing          // SwingBuilder object that makes the GUI
    def difficulties   // list of difficulties and their parameters
    def width          // window width in px
    def height         // window height in px

    Gui() {
        this.swing = new SwingBuilder()
        this.difficulties = [
            [level: "Easy",   bombs: 10, rows: 9,  cols: 9,  size: 50], // name, bombs, dimensions, tile size in px
            [level: "Medium", bombs: 40, rows: 16, cols: 16, size: 35],
            [level: "Hard",   bombs: 99, rows: 30, cols: 16, size: 20]
        ]
        this.width = 680
        this.height = 790
    }

    // Redraw the grid for the current game's difficulty
    def update() {
        def b = Game.getGame().getBombsTotal()
        showGrid(difficulties.find { it.bombs == b } ?: difficulties[0])
    }

    // Build a panel of tiles reflecting the current game state
    def gridBuilder(int rows, int cols, int tileSize) {
        swing.panel {
            gridLayout(rows: rows, columns: cols)
            rows.times { r ->
                cols.times { c ->
                    def tile = Game.getGame().getTile(c, r)
                    def bg = Color.LIGHT_GRAY
                    def text = ''
                    if (tile.isVisible()) {
                        bg = Color.WHITE
                        text = tile.getBombsNear().toString()
                    } else if (tile.isFlagged()) {
                        bg = Color.WHITE
                        text = 'F'
                    }

                    panel(preferredSize: new Dimension(tileSize, tileSize),
                          background: bg,
                          border: BorderFactory.createLineBorder(Color.BLACK),
                          toolTipText: "($c, $r)",
                          mouseClicked: { e ->
                              if (SwingUtilities.isLeftMouseButton(e)) {
                                  Game.click(c, r)
                                  update()
                              } else if (SwingUtilities.isRightMouseButton(e)) {
                                  Game.flag(c, r)
                                  update()
                              }
                          }) {
                        borderLayout()
                        label(text: text,
                              horizontalAlignment: SwingConstants.CENTER,
                              font: new Font('SansSerif', Font.BOLD, 16))
                    }
                }
            }
        }
    }

    def showGrid(opt) {
        def holder = swing.gridHolder
        holder.removeAll()
        holder.add(gridBuilder(opt.rows, opt.cols, opt.size))
        holder.revalidate()
        holder.repaint()

        swing.mainFrame.title = "${opt.level} – ${opt.cols} x ${opt.rows}"
        swing.cards.layout.show(swing.cards, 'grid')
    }

    def showMenu() {
        swing.mainFrame.title = 'Minesweeper'
        swing.cards.layout.show(swing.cards, 'menu')
    }

    def startGui() {
        // copy fields into locals so the builder closures resolve them unambiguously
        def opts = difficulties
        def w = width
        def h = height
        def gui = this

        swing.edt {
            frame(id: 'mainFrame',
                  title: 'Minesweeper',
                  resizable: false,
                  defaultCloseOperation: WindowConstants.EXIT_ON_CLOSE) {

                panel(id: 'cards') {
                    cardLayout()

                    // ----- Card 1: menu -----
                    panel(constraints: 'menu') {
                        gridBagLayout()   // centres the inner panel
                        panel {
                            gridLayout(rows: opts.size() + 1, columns: 1, vgap: 8)
                            label(text: 'Pick a difficulty level:',
                                  horizontalAlignment: SwingConstants.CENTER,
                                  font: new Font('SansSerif', Font.BOLD, 16))
                            opts.each { opt ->
                                button(text: "${opt.level} (${opt.cols} x ${opt.rows})",
                                       actionPerformed: { gui.showGrid(opt) })
                            }
                        }
                    }

                    // ----- Card 2: grid -----
                    panel(constraints: 'grid') {
                        borderLayout()

                        panel(id: 'gridHolder',
                              constraints: BorderLayout.CENTER,
                              preferredSize: new Dimension(w, h)) {
                            gridBagLayout()   // centres whatever grid is added
                        }

                        panel(constraints: BorderLayout.SOUTH) {
                            borderLayout()
                            label(id: 'status', text: 'Click a box',
                                  constraints: BorderLayout.CENTER,
                                  border: BorderFactory.createEmptyBorder(4, 6, 4, 6))
                            button(text: 'Back to menu',
                                   constraints: BorderLayout.EAST,
                                   actionPerformed: { gui.showMenu() })
                        }
                    }
                }
            }

            mainFrame.pack()                     // size the window to the largest card
            mainFrame.locationRelativeTo = null  // centre it on screen
            mainFrame.visible = true
        }
    }
}