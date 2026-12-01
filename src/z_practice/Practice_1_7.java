package z_practice;

import javax.swing.*;
import java.awt.*;

public class Practice_1_7 extends JFrame {
    /*
    private int count = 0;
    private JLabel countLabel = new JLabel("0번 눌렀어요", SwingConstants.CENTER);
    private JButton clickBtn = new JButton("눌러보세요.");
    */
    /*
    private JTextField nameField = new JTextField(12);
    private JPasswordField pwField = new JPasswordField(12);
    private JTextArea logArea = new JTextArea(5, 24);
    private JButton okBtn = new JButton("확인");
    */
    /*
    private JComboBox<String> menuBox = new JComboBox<>(new String[]{"아메리카노", "라떼", "아이스티"});
    private JRadioButton smallBtn = new JRadioButton("레귤러", true);
    private JRadioButton largeBtn = new JRadioButton("라지");
    private JCheckBox shotBox = new JCheckBox("샷 추가");
    private JCheckBox syrupBox = new JCheckBox("시럽 추가");
    private JButton orderBtn = new JButton("주문하기");
    private JLabel resultLabel = new JLabel("메뉴를 골라주세요", SwingConstants.RIGHT);
    */
    /*
    private DefaultListModel<String> todoModel = new DefaultListModel<>();
    private JList<String> todoList = new JList<>(todoModel);
    private JTextField inputField = new JTextField(15);
    private JButton addBtn = new JButton("추가");
    private JButton removeBtn = new JButton("선택 삭제");
    */

    private JLabel statusLabel = new JLabel("메뉴나 버튼을 눌러 보세요", SwingConstants.CENTER);

    public Practice_1_7() {
        setTitle("20221590 이지민");

        setLayout(new BorderLayout());

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("파일");
        JMenuItem newItem = new JMenuItem("새로 만들기");
        JMenuItem exitItem = new JMenuItem("종료");
        newItem.addActionListener(e -> statusLabel.setText("새로 만들기를 눌렀어요"));
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(newItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);

        JButton msgBtn = new JButton("알림");
        JButton confirmBtn = new JButton("확인");
        JButton inputBtn = new JButton("입력");

        msgBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "저장"));
        confirmBtn.addActionListener(e -> {
            int answer = JOptionPane.showConfirmDialog(this, "정말 삭제할까요?");
            if (answer == JOptionPane.YES_OPTION) {
                statusLabel.setText("삭제했어요.");
            }
        });
        inputBtn.addActionListener(e -> {
            String name = JOptionPane.showInputDialog(this, "이름을 입력하세요");
            if (name != null) {
                statusLabel.setText(name + "님 안녕하세요");
            }
        });
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(msgBtn);
        buttonPanel.add(confirmBtn);
        buttonPanel.add(inputBtn);

        add(statusLabel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        /*
        setLayout(new FlowLayout());
        for (int i = 1; i <= 5; i++) {
            add(new JButton("버튼" + i));
        }

        setLayout(new BorderLayout());
        add(new JButton("NORTH"), BorderLayout.NORTH);
        add(new JButton("SOUTH"), BorderLayout.SOUTH);
        add(new JButton("WEST"), BorderLayout.WEST);
        add(new JButton("EAST"), BorderLayout.EAST);
        add(new JButton("CENTER"), BorderLayout.CENTER);

        setLayout(new GridLayout(0, 7, 5, 5));   // 2행 3열, 칸 사이 간격 5
        for (int i = 1; i <= 5; i++) {
            add(new JButton("버튼 " + i));
        }
        */

        /*
        String[] colums = { "학번", "이름", "학과" };
        DefaultTableModel model = new DefaultTableModel(colums, 0);
        model.addRow(new Object[]{ "20221590", "이지민", "컴퓨터학과" });
        model.addRow(new Object[]{ "20260001", "김자바", "HCI사이언스" });
        model.addRow(new Object[]{ "20260002", "박객체", "데이터사이언스" });

        JTable table = new JTable(model);
        add(new JScrollPane(table));
        */

        /*
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel();
        inputPanel.add(inputField);
        inputPanel.add(addBtn);

        addBtn.addActionListener(e -> {
            String text = inputField.getText().trim();
            if (!text.isEmpty()) {
                todoModel.addElement(text);
                inputField.setText("");
            }
        });

        removeBtn.addActionListener(e -> {
            int index = todoList.getSelectedIndex();
            if (index != -1) {
                todoModel.remove(index);
            }
        });

        add(inputPanel, BorderLayout.NORTH);
        add(new JScrollPane(todoList), BorderLayout.CENTER);
        add(removeBtn, BorderLayout.SOUTH);
        */

        /*
        setLayout(new GridLayout(5, 2));

        JPanel menuPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        menuPanel.add(new JLabel("메뉴"));
        menuPanel.add(menuBox);

        ButtonGroup sizeGroup = new ButtonGroup();
        sizeGroup.add(smallBtn);
        sizeGroup.add(largeBtn);
        JPanel sizePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        sizePanel.add(smallBtn);
        sizePanel.add(largeBtn);

        JPanel optionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        optionPanel.add(shotBox);
        optionPanel.add(syrupBox);

        orderBtn.addActionListener(e -> {
            String menu = (String) menuBox.getSelectedItem();
            String size = smallBtn.isSelected() ? "레귤러" : "라지";
            String option = "";
            if (shotBox.isSelected()) option += " + 샷";
            if (syrupBox.isSelected()) option += " + 시럽";
            resultLabel.setText("주문: " + menu + ", " + size + option);
        });

        add(menuPanel);
        add(sizePanel);
        add(optionPanel);
        add(orderBtn);
        add(resultLabel);
        */

        /*
        setLayout(new BorderLayout(5, 5));

        countLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 24));
        clickBtn.addActionListener(e -> {
            count++;
            countLabel.setText(count + "번 눌렀어요");
        });

        JPanel formPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        formPanel.add(new JLabel("이름"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("비번"));
        formPanel.add(pwField);

        logArea.setEditable(false);
        logArea.setLineWrap(true);
        okBtn.addActionListener(e -> {
            String name = nameField.getText();
            int pwLength = pwField.getPassword().length;
            logArea.append(name + "님, 비번 " + pwLength + "자리를 입력했어요.\n");
            nameField.setText("");
            pwField.setText("");
        });

        add(formPanel, BorderLayout.NORTH);
        add(new JScrollPane(logArea), BorderLayout.CENTER);
        add(okBtn, BorderLayout.SOUTH);
         */

        /*
        add(countLabel, BorderLayout.CENTER);
        add(clickButton, BorderLayout.SOUTH);
        */

        pack();
        /* setSize(420, 120); */
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater( () -> new Practice_1_7().setVisible(true) );
    }
}