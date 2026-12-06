package ui;

import data.Board;
import data.Location;
import data.Stone;
import service.Game;
import service.HumanPlayer;
import service.InvalidMoveException;
import service.Player;
import service.State;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

// 화면(GUI)만 맡는 클래스. 규칙과 판 상태는 Game에게 맡긴다.
public class OmokView extends JFrame {
    private static final int CELL = 40;                     // 칸 간격(px)
    private static final int MARGIN = 34;                   // 판 가장자리 여백(px)
    private static final int STONE = CELL - 6;              // 돌 지름(px)

    // 색상 (여기만 바꾸면 전체 느낌이 바뀐다)
    private static final Color BACKGROUND = new Color(0xF4F2EE);    // 창 배경
    private static final Color BOARD = new Color(0xE6D5B3);         // 판 색
    private static final Color LINE = new Color(0x8A7656);          // 줄 색
    private static final Color HIGHLIGHT = new Color(0xE0533D);     // 마지막 수 강조색

    private Game game;
    private Player blackPlayer;
    private Player whitePlayer;

    private final BoardPanel boardPanel = new BoardPanel();
    private final JLabel statusLabel = new JLabel("", SwingConstants.CENTER);
    private final JRadioButton pvpButton = new JRadioButton("사람 vs 사람", true);
    private final JRadioButton pvaButton = new JRadioButton("사람 vs AI");
    private final JTextField blackNameField = new JTextField("흑", 8);
    private final JTextField whiteNameField = new JTextField("백", 8);

    public OmokView() {
        setTitle("오목");
        getContentPane().setBackground(BACKGROUND);
        setLayout(new BorderLayout(5, 5));

        // 메뉴바: 게임 -> 새 게임 / 종료
        JMenuBar menuBar = new JMenuBar();
        JMenu gameMenu = new JMenu("게임");
        JMenuItem newItem = new JMenuItem("새 게임");
        JMenuItem exitItem = new JMenuItem("종료");
        newItem.addActionListener(e -> newGame());
        exitItem.addActionListener(e -> System.exit(0));
        gameMenu.add(newItem);
        gameMenu.addSeparator();
        gameMenu.add(exitItem);
        menuBar.add(gameMenu);
        setJMenuBar(menuBar);

        // 위쪽: 현재 상태 표시 (글자 앞에 차례인 돌 아이콘)
        statusLabel.setFont(statusLabel.getFont().deriveFont(Font.BOLD, 17f));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(12, 0, 0, 0));
        statusLabel.setIconTextGap(8);

        // 오른쪽 ①: 모드 선택 (사람 vs AI는 아직 준비 중이라 비활성화)
        ButtonGroup modeGroup = new ButtonGroup();
        modeGroup.add(pvpButton);
        modeGroup.add(pvaButton);
        pvaButton.setEnabled(false);
        // 모드가 실제로 바뀌었을 때만 새 게임을 시작한다.
        // (ActionListener는 이미 선택된 버튼을 다시 눌러도 불려서 판이 날아가므로 ItemListener를 쓴다.)
        pvpButton.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                newGame();
            }
        });
        pvaButton.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                newGame();
            }
        });

        JPanel modePanel = new JPanel(new GridLayout(0, 1));
        modePanel.setBorder(BorderFactory.createTitledBorder("모드"));
        modePanel.add(pvpButton);
        modePanel.add(pvaButton);

        // 오른쪽 ②: 플레이어 이름 (새 게임을 시작할 때 적용)
        JPanel namePanel = new JPanel(new GridLayout(2, 2, 5, 5));
        namePanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("이름 (새 게임부터 적용)"),
                BorderFactory.createEmptyBorder(3, 5, 5, 5)));
        namePanel.add(new JLabel("흑", new StoneIcon(Stone.BLACK, 14), SwingConstants.LEFT));
        namePanel.add(blackNameField);
        namePanel.add(new JLabel("백", new StoneIcon(Stone.WHITE, 14), SwingConstants.LEFT));
        namePanel.add(whiteNameField);

        JPanel rightTop = new JPanel();
        rightTop.setLayout(new BoxLayout(rightTop, BoxLayout.Y_AXIS));
        rightTop.add(modePanel);
        rightTop.add(Box.createVerticalStrut(10));
        rightTop.add(namePanel);

        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 12));
        rightPanel.add(rightTop, BorderLayout.NORTH);           // 위쪽에 붙여 둔다

        // 배경색이 비치도록 패널들을 투명하게
        for (JComponent c : new JComponent[]{modePanel, namePanel, rightTop, rightPanel, pvpButton, pvaButton}) {
            c.setOpaque(false);
        }

        add(statusLabel, BorderLayout.NORTH);
        add(boardPanel, BorderLayout.CENTER);                   // 가운데: 바둑판
        add(rightPanel, BorderLayout.EAST);

        newGame();

        pack();
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void newGame() {
        if (pvaButton.isSelected()) {
            // TODO: AI 구현 후 여기서 AIPlayer로 게임을 만든다.
            //       (쉬움/어려움 선택 UI도 이 근처에 추가하면 된다.)
            return;
        }
        blackPlayer = new HumanPlayer(nameOf(blackNameField, "흑"), Stone.BLACK);
        whitePlayer = new HumanPlayer(nameOf(whiteNameField, "백"), Stone.WHITE);
        game = new Game(blackPlayer, whitePlayer);
        updateStatus();
        boardPanel.repaint();
    }

    // 입력칸이 비어 있으면 기본 이름을 쓴다.
    private String nameOf(JTextField field, String defaultName) {
        String name = field.getText().trim();
        return name.isEmpty() ? defaultName : name;
    }

    // 마우스로 누른 칸에 돌을 놓는다.
    private void handleClick(int x, int y) {
        if (game.getState() != State.PLAYING) {
            return;                                             // 끝난 게임에서는 클릭 무시
        }

        Location loc = toLocation(x, y);
        if (loc == null) {
            return;                                             // 판 바깥 클릭은 무시
        }

        try {
            game.play(loc);
        } catch (InvalidMoveException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
            return;
        }

        updateStatus();
        boardPanel.repaint();

        if (game.getState() != State.PLAYING) {
            int answer = JOptionPane.showConfirmDialog(this,
                    resultMessage() + " 다시 하시겠습니까?", "게임 종료", JOptionPane.YES_NO_OPTION);
            if (answer == JOptionPane.YES_OPTION) {
                newGame();
            }
            // 아니오(또는 창 닫기)면 판을 그대로 둔다.
        }
    }

    // 픽셀 좌표를 가장 가까운 교차점으로 바꾼다. 판 바깥이면 null.
    private Location toLocation(int x, int y) {
        int col = Math.round((x - MARGIN) / (float) CELL);
        int row = Math.round((y - MARGIN) / (float) CELL);
        if (row < 0 || row >= Board.SIZE || col < 0 || col >= Board.SIZE) {
            return null;
        }
        return new Location(row, col);
    }

    private void updateStatus() {
        if (game.getState() == State.PLAYING) {
            Player p = game.getCurrent();
            statusLabel.setIcon(new StoneIcon(p.color, 18));
            statusLabel.setText(displayName(p) + " 차례입니다.");
        } else {
            statusLabel.setIcon(null);
            statusLabel.setText(resultMessage());
        }
    }

    private String resultMessage() {
        return switch (game.getState()) {
            case BLACK_WIN -> displayName(blackPlayer) + " 승리!";
            case WHITE_WIN -> displayName(whitePlayer) + " 승리!";
            case DRAW -> "무승부!";
            case PLAYING -> "";
        };
    }

    // "이지민(흑)" 처럼 보여준다. 이름이 그냥 "흑"/"백"이면 그대로.
    private String displayName(Player p) {
        String colorName = (p.color == Stone.BLACK) ? "흑" : "백";
        return p.name.equals(colorName) ? colorName : p.name + "(" + colorName + ")";
    }

    // 돌 하나를 그린다. 판과 아이콘에서 같이 쓴다.
    // (cx, cy)는 돌의 중심, alpha는 투명도(1이면 불투명).
    private static void paintStone(Graphics2D g2, Stone s, int cx, int cy, int d, float alpha) {
        Graphics2D g = (Graphics2D) g2.create();                // 설정이 밖으로 새지 않게 복사본 사용
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
        int x = cx - d / 2;
        int y = cy - d / 2;

        // 그림자: 오른쪽 아래로 살짝 비켜서 반투명 검정
        g.setColor(new Color(0, 0, 0, 45));
        g.fillOval(x + 1, y + 2, d, d);

        // 본체: 왼쪽 위가 밝은 원형 그라데이션 → 입체감
        Color light = (s == Stone.BLACK) ? new Color(0x5C5C5C) : Color.WHITE;
        Color dark = (s == Stone.BLACK) ? new Color(0x111111) : new Color(0xD5D5D5);
        Point focus = new Point(x + d / 3, y + d / 3);
        g.setPaint(new RadialGradientPaint(focus, d * 0.75f, new float[]{0f, 1f}, new Color[]{light, dark}));
        g.fillOval(x, y, d, d);

        // 흰 돌은 판에 묻히지 않게 얇은 테두리
        if (s == Stone.WHITE) {
            g.setColor(new Color(0, 0, 0, 50));
            g.drawOval(x, y, d, d);
        }
        g.dispose();
    }

    // 상태 표시줄, 이름 칸에 쓰는 작은 돌 아이콘
    private static class StoneIcon implements Icon {
        private final Stone stone;
        private final int size;

        StoneIcon(Stone stone, int size) {
            this.stone = stone;
            this.size = size;
        }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            paintStone((Graphics2D) g, stone, x + size / 2, y + size / 2, size - 2, 1f);
        }

        @Override
        public int getIconWidth() {
            return size;
        }

        @Override
        public int getIconHeight() {
            return size;
        }
    }

    // 바둑판을 그리고 클릭을 받는 패널
    private class BoardPanel extends JPanel {
        private Location hover;                                 // 마우스가 올라가 있는 교차점

        BoardPanel() {
            int size = MARGIN * 2 + CELL * (Board.SIZE - 1);
            setPreferredSize(new Dimension(size + 20, size + 20)); // 판 둘레 여백 10px씩
            setOpaque(false);

            MouseAdapter mouse = new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    handleClick(e.getX() - 10, e.getY() - 10);
                    updateHover(e);
                }

                @Override
                public void mouseMoved(MouseEvent e) {
                    updateHover(e);
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hover = null;
                    repaint();
                }
            };
            addMouseListener(mouse);
            addMouseMotionListener(mouse);
        }

        private void updateHover(MouseEvent e) {
            hover = toLocation(e.getX() - 10, e.getY() - 10);
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.translate(10, 10);                               // 판 둘레 여백만큼 원점 이동

            drawBoard(g2);
            drawGrid(g2);
            drawStones(g2);
            drawHover(g2);
            g2.dispose();
        }

        // 둥근 모서리 판 + 아래쪽에 옅은 그림자
        private void drawBoard(Graphics2D g2) {
            int size = MARGIN * 2 + CELL * (Board.SIZE - 1);
            g2.setColor(new Color(0, 0, 0, 25));
            g2.fillRoundRect(0, 3, size, size, 20, 20);
            g2.setColor(BOARD);
            g2.fillRoundRect(0, 0, size, size, 20, 20);
        }

        private void drawGrid(Graphics2D g2) {
            int end = xOf(Board.SIZE - 1);
            g2.setColor(LINE);
            for (int i = 0; i < Board.SIZE; i++) {
                int p = xOf(i);
                g2.drawLine(MARGIN, p, end, p);                 // 가로줄
                g2.drawLine(p, MARGIN, p, end);                 // 세로줄
            }

            // 화점(3-3, 3-11, 7-7, 11-3, 11-11)
            int[] stars = {3, Board.SIZE / 2, Board.SIZE - 4};
            for (int r : stars) {
                for (int c : stars) {
                    if ((r == Board.SIZE / 2) != (c == Board.SIZE / 2)) {
                        continue;                               // 가운데 줄의 변 화점은 생략
                    }
                    g2.fillOval(xOf(c) - 3, yOf(r) - 3, 7, 7);
                }
            }
        }

        private void drawStones(Graphics2D g2) {
            Location last = game.getLastLoc();
            for (int r = 0; r < Board.SIZE; r++) {
                for (int c = 0; c < Board.SIZE; c++) {
                    Stone s = game.getStone(new Location(r, c));
                    if (s.isEmpty()) {
                        continue;
                    }
                    paintStone(g2, s, xOf(c), yOf(r), STONE, 1f);

                    // 마지막 수는 둥근 네모 테두리로 강조한다.
                    // Location에 equals가 없으므로 row, col을 따로 비교한다.
                    if (last != null && r == last.row && c == last.col) {
                        int box = STONE + 6;
                        g2.setColor(HIGHLIGHT);
                        g2.setStroke(new BasicStroke(2.5f));
                        g2.drawRoundRect(xOf(c) - box / 2, yOf(r) - box / 2, box, box, 10, 10);
                        g2.setStroke(new BasicStroke(1f));
                    }
                }
            }
        }

        // 마우스가 올라간 빈 칸에 놓일 돌을 반투명하게 미리 보여준다.
        private void drawHover(Graphics2D g2) {
            if (hover == null || game.getState() != State.PLAYING) {
                return;
            }
            if (!game.getStone(hover).isEmpty()) {
                return;
            }
            paintStone(g2, game.getCurrent().color, xOf(hover.col), yOf(hover.row), STONE, 0.4f);
        }

        private int xOf(int col) {
            return MARGIN + CELL * col;
        }

        private int yOf(int row) {
            return MARGIN + CELL * row;
        }
    }
}
