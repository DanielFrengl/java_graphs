import javax.swing.*;
import java.awt.*;
import java.util.List;

public class EraseWindow extends JFrame {
    MainWindow mainWindow;

    JScrollPane deleteList;
    JList list;
    JButton btSmazat, btClose;
    JPanel controlPanel, listPanel;


    public EraseWindow(MainWindow mainWindow) {
        super("Vyberte vrcholy k smazani");
        this.mainWindow = mainWindow;
        setDefaultCloseOperation(HIDE_ON_CLOSE);
        setSize(300, 400);
        initGUI();
        btSmazat.addActionListener(e -> {
            List<Object> selected = list.getSelectedValuesList();
            for (Object o : selected) {
                if (o instanceof String) {
                    mainWindow.removeVertex((String) o);
                }
            }
            refreshList();
        });
        btClose.addActionListener(e -> setVisible(false));
    }

    private void initGUI() {
        listPanel = new JPanel(new BorderLayout());
        list = new JList<>();
        list.setModel(new DefaultListModel<>());
        deleteList = new JScrollPane(list);
        listPanel.add(deleteList, BorderLayout.CENTER);

        controlPanel = new JPanel();
        btSmazat = new JButton("Smazat vybrane");
        btClose = new JButton("Zavrit");
        controlPanel.add(btSmazat);
        controlPanel.add(btClose);

        add(listPanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);
    }

    public void refreshList() {
        DefaultListModel<String> model = (DefaultListModel<String>) list.getModel();
        model.clear();
        for (String label : mainWindow.getVertexes().keySet()) {
            model.addElement(label);
        }
    }

}
