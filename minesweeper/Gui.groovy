package minesweeper

import groovy.swing.SwingBuilder
import javax.swing.*
import java.awt.*
import java.awt.event.*
import minesweeper.*

class Gui {
    static void start() {
        def swing = new SwingBuilder()
        def gameOver
        def buttons = []

        JPanel tilePanel
        JFrame frame
        JLabel bombLabel
        Grid game
        int diff = 0

        def redraw = {
            game.height.times { row -> 
                game.width.times { col -> 
                    def tile = game.getTile(col, row)
                    def button = buttons[row][col]

                    button.text = tile.toString().equals("0") ? "" : tile.toString() // display whatever information you'd see on the CLI mode on the button representing the tile
                    button.background = tile.visible ? Color.LIGHT_GRAY : Color.WHITE // darken slightly if clicked to make number more visible
                    
                    switch(tile.toString()) {
                        case ["1"]: button.setForeground(Color.BLUE); break
                        case ["2"]: button.setForeground(Color.GREEN); break
                        case ["3", "4"]: button.setForeground(Color.ORANGE); break
                        case ["5", "6", "7", "8", "F"]: button.setForeground(Color.RED); break
                        default: button.setForeground(Color.BLACK)
                    }
                }
            }
            tilePanel.repaint() // redraw the window after setting everything up above
        }

        def buildGrid = { int difficulty ->
            diff = difficulty
            game = new Grid(difficulty)
            bombLabel.text = "Bombs on board: $game.bombsTotal   "
            buttons = []
            tilePanel.removeAll()
            tilePanel.layout = new GridLayout(game.height, game.width) // game.height and game.width are also groovy ways to do implicit getter calls! - ena

            game.height.times { row ->
                def rowButtons = []
                game.width.times { col ->
                    def tile = new JButton()
                    tile.preferredSize = new Dimension(30, 30)
                    tile.margin = new Insets(0, 0, 0, 0)

                    tile.addMouseListener(new MouseAdapter() {
                        void mousePressed(MouseEvent e) {
                            if(SwingUtilities.isLeftMouseButton(e)) {
                                if(game.click(col, row)) { gameOver("Game Over! Clicked a bomb!"); return }
                            } else if(SwingUtilities.isRightMouseButton(e)) { game.flag(col, row) }
                            if(game.cleared()) { gameOver("All bombs cleared! You Win!"); return }
                            redraw()
                        }
                    })
                    rowButtons.add(tile)
                    tilePanel.add(tile)
                }   
                buttons.add(rowButtons)
            }
            redraw()
            tilePanel.revalidate()
            frame.pack()
        }

        gameOver = { String message ->
            tilePanel.removeAll()
            tilePanel.layout = new GridBagLayout()

            def gbc = new GridBagConstraints()
            gbc.gridx = 0
            gbc.insets = new Insets(10, 10, 10, 10)

            def label = new JLabel(message)
            label.font = label.font.deriveFont(Font.BOLD, 16f)
            gbc.gridy = 0
            tilePanel.add(label, gbc)

            tilePanel.revalidate()
            tilePanel.repaint()
        }

        swing.edt {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName())
            frame = swing.frame(title: "Minesweeper", defaultCloseOperation: JFrame.EXIT_ON_CLOSE) {
                menuBar {
                    menu(text: "Difficulty") {
                        menuItem(text: "Easy",   actionPerformed: { buildGrid(0) })
                        menuItem(text: "Medium", actionPerformed: { buildGrid(1) })
                        menuItem(text: "Hard",   actionPerformed: { buildGrid(2) })
                    }
                    hglue() // "glue" is a space filler in JSwing apparently, pushes stuff further over using invisible text - ena
                    bombLabel = label(text: '')
                }
                tilePanel = panel()
            }
            buildGrid(0)
            frame.locationRelativeTo = null
            frame.visible = true
        }
    }
}