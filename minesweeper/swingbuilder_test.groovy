// AI CODE: FROM DIA (which uses Claude), FOR TESTING!!!

import groovy.swing.SwingBuilder
import javax.swing.*
import java.awt.*

def swing = new SwingBuilder()
def BLUE  = new Color(100, 160, 255)
def RED   = new Color(255, 120, 120)

// ---- Grid options: add or change entries here ----
def options = [
    [title: 'Small',  rows: 5,  cols: 5,  size: 60],
    [title: 'Medium', rows: 10, cols: 10, size: 40],
    [title: 'Large',  rows: 20, cols: 30, size: 25],
]

// Size of the biggest grid in pixels, plus some padding around it
int padding = 20
int maxW = options.collect { it.cols * it.size }.max() + padding * 2
int maxH = options.collect { it.rows * it.size }.max() + padding * 2

// ---------- Builds a new grid panel ----------
def buildGrid = { int rows, int cols, int boxSize ->
    Component lastClicked = null

    swing.panel {
        gridLayout(rows: rows, columns: cols)
        rows.times { r ->
            cols.times { c ->
                panel(preferredSize: new Dimension(boxSize, boxSize),
                      background: Color.WHITE,
                      border: BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                      toolTipText: "($c, $r)",
                      mouseClicked: { e ->
                          if (SwingUtilities.isRightMouseButton(e)) {
                              e.source.background = RED
                              println "Right-clicked: x=$c, y=$r"
                              swing.status.text = "Right-clicked: x=$c, y=$r"
                          } else if (SwingUtilities.isLeftMouseButton(e)) {
                              if (lastClicked?.background != RED) lastClicked?.background = Color.WHITE
                              e.source.background = BLUE
                              lastClicked = e.source
                              println "Left-clicked: x=$c, y=$r"
                              swing.status.text = "Left-clicked: x=$c, y=$r"
                          }
                      })
            }
        }
    }
}

// ---------- Switching between cards ----------
def showGrid = { opt ->
    def holder = swing.gridHolder
    holder.removeAll()                                   // throw away the old grid
    holder.add(buildGrid(opt.rows, opt.cols, opt.size))  // GridBagLayout centres it
    holder.revalidate()
    holder.repaint()

    swing.status.text = 'Click a box'
    swing.mainFrame.title = "${opt.title} – ${opt.cols} x ${opt.rows}"
    swing.cards.layout.show(swing.cards, 'grid')
}

def showMenu = {
    swing.mainFrame.title = 'Choose a grid'
    swing.cards.layout.show(swing.cards, 'menu')
}

// ---------- Build the window ----------
swing.edt {
    frame(id: 'mainFrame',
          title: 'Choose a grid',
          resizable: false,
          defaultCloseOperation: WindowConstants. EXIT_ON_CLOSE) {

        panel(id: 'cards') {
            cardLayout()

            // ----- Card 1: menu -----
            panel(constraints: 'menu') {
                gridBagLayout()                      // centres the inner panel
                panel {
                    gridLayout(rows: options.size() + 1, columns: 1, vgap: 8)
                    label(text: 'Pick a grid size:',
                          horizontalAlignment: SwingConstants.CENTER,
                          font: new Font('SansSerif', Font.BOLD, 16))
                    options.each { opt ->
                        button(text: "${opt.title} (${opt.cols} x ${opt.rows})",
                               actionPerformed: { showGrid(opt) })
                    }
                }
            }

            // ----- Card 2: grid -----
            panel(constraints: 'grid') {
                borderLayout()

                panel(id: 'gridHolder',
                      constraints: BorderLayout.CENTER,
                      preferredSize: new Dimension(maxW, maxH)) {
                    gridBagLayout()                  // centres whatever grid is added
                }

                panel(constraints: BorderLayout.SOUTH) {
                    borderLayout()
                    label(id: 'status', text: 'Click a box',
                          constraints: BorderLayout.CENTER,
                          border: BorderFactory.createEmptyBorder(4, 6, 4, 6))
                    button(text: 'Back to menu',
                           constraints: BorderLayout.EAST,
                           actionPerformed: { showMenu() })
                }
            }
        }
    }

    mainFrame.pack()                          // size the window to the largest card
    mainFrame.locationRelativeTo = null       // centre it on screen
    mainFrame.visible = true
}