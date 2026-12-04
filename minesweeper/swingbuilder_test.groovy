// AI CODE: FROM DIA (which uses Claude), FOR TESTING!!!

import groovy.swing.SwingBuilder
import javax.swing.*
import java.awt.BorderLayout as BL

def swing = new SwingBuilder()
def model = new DefaultListModel()

swing.edt {   // build the UI on the Event Dispatch Thread
    lookAndFeel 'system'

    frame(title: 'SwingBuilder Demo',
          size: [350, 300],
          locationRelativeTo: null,
          defaultCloseOperation: WindowConstants.EXIT_ON_CLOSE,
          show: true) {

        borderLayout()

        // Top: input row
        panel(constraints: BL.NORTH) {
            flowLayout()
            label 'Name:'
            textField(id: 'nameField', columns: 15,
                      actionPerformed: { addName() })   // Enter key
            button(text: 'Add', actionPerformed: { addName() })
        }

        // Center: scrollable list
        scrollPane(constraints: BL.CENTER) {
            list(id: 'nameList', model: model)
        }

        // Bottom: status + clear button
        panel(constraints: BL.SOUTH) {
            flowLayout()
            label(id: 'status', text: 'Items: 0')
            button(text: 'Clear', actionPerformed: {
                model.clear()
                status.text = 'Items: 0'
            })
        }
    }
}

// Helper that reads the components by their ids
def addName() {
    def text = swing.nameField.text?.trim()
    if (text) {
        model.addElement(text)
        swing.nameField.text = ''
        swing.status.text = "Items: ${model.size()}"
    }
}