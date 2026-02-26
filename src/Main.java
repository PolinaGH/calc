import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class SimpleGUI
{
    static void calc_GUI()
    {
// Создаем и настраиваем каркас (окно) приложения
        JFrame frame = new JFrame("Simple Calc");

        Image icon = new javax.swing.ImageIcon("C:/Users/wPC/IdeaProjects/calc/src/iconPlus3.png").getImage();
        frame.setIconImage(icon);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(250, 460);

// Создаем панели для размещения компонентов
        JPanel panelParent = new JPanel();
        JPanel panelExpr = new JPanel();
        JPanel panelNums = new JPanel();
        JPanel panelOper = new JPanel();

        panelParent.setLayout(null);
        panelExpr.setLayout(new BorderLayout());
        panelNums.setLayout(new GridLayout(4, 3, 10, 10));
        panelOper.setLayout(new FlowLayout(FlowLayout.CENTER));

        panelExpr.setBounds(12, 15,  210, 30);
        panelOper.setBounds(30, 70,  180, 70);
        panelNums.setBounds(18, 180, 200, 220);

// Добавляем компоненты
        JLabel labelExp = new JLabel("Expression:");
        JTextField tF = new JTextField(10);
        tF.setHorizontalAlignment(JTextField.RIGHT); //текст справа

        ActionListener listenerEnter = new ActionListener()  //реакция на Enter
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {    tF.setText(EventHandler.processEnter(tF.getText()));    }
        };
        tF.addActionListener(listenerEnter);

        tF.addKeyListener(new KeyAdapter() { // формат ввода
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if ( ((c < '0') || (c > '9')) && c != '+' && c != '-' && c != '*' && c != ':') {
                    e.consume();  // игнорим введенные буквы и пробел
                }
            }
        });

        JButton buttonUp = new JButton("∧");
        buttonUp.addActionListener(new ActionListener()
        {  public void actionPerformed(ActionEvent e) {    tF.setText(EventHandler.stepUp());  }    });

        JButton buttonDn = new JButton("∨");
        buttonDn.addActionListener(new ActionListener()
        {  public void actionPerformed(ActionEvent e) {    tF.setText(EventHandler.stepDown());  }    });

        JButton button0 = new JButton("0");
        button0.addActionListener(new ActionListener()
        {  public void actionPerformed(ActionEvent e) {    tF.setText(tF.getText() + "0");  }    });

        JButton button1 = new JButton("1");
        button1.addActionListener(new ActionListener()
        {  public void actionPerformed(ActionEvent e) {    tF.setText(tF.getText() + "1");  }    });

        JButton button2 = new JButton("2");
        button2.addActionListener(new ActionListener()
        {  public void actionPerformed(ActionEvent e) {    tF.setText(tF.getText() + "2");  }    });

        JButton button3 = new JButton("3");
        button3.addActionListener(new ActionListener()
        {  public void actionPerformed(ActionEvent e) {    tF.setText(tF.getText() + "3");  }    });

        JButton button4 = new JButton("4");
        button4.addActionListener(new ActionListener()
        {  public void actionPerformed(ActionEvent e) {    tF.setText(tF.getText() + "4");  }    });

        JButton button5 = new JButton("5");
        button5.addActionListener(new ActionListener()
        {  public void actionPerformed(ActionEvent e) {    tF.setText(tF.getText() + "5");  }    });

        JButton button6 = new JButton("6");
        button6.addActionListener(new ActionListener()
        {  public void actionPerformed(ActionEvent e) {    tF.setText(tF.getText() + "6");  }    });

        JButton button7 = new JButton("7");
        button7.addActionListener(new ActionListener()
        {  public void actionPerformed(ActionEvent e) {    tF.setText(tF.getText() + "7");  }    });

        JButton button8 = new JButton("8");
        button8.addActionListener(new ActionListener()
        {  public void actionPerformed(ActionEvent e) {    tF.setText(tF.getText() + "8");  }    });

        JButton button9 = new JButton("9");
        button9.addActionListener(new ActionListener()
        {  public void actionPerformed(ActionEvent e) {    tF.setText(tF.getText() + "9");  }    });

        JButton buttonAdd = new JButton("+");
        buttonAdd.addActionListener(new ActionListener()
        {  public void actionPerformed(ActionEvent e) {    tF.setText(tF.getText() + "+");  }    });

        JButton buttonSub = new JButton("-");
        buttonSub.addActionListener(new ActionListener()
        {  public void actionPerformed(ActionEvent e) {    tF.setText(tF.getText() + "-");  }    });

        JButton buttonMul = new JButton("*");
        buttonMul.addActionListener(new ActionListener()
        {  public void actionPerformed(ActionEvent e) {    tF.setText(tF.getText() + "*");  }    });

        JButton buttonDiv = new JButton("/");
        buttonDiv.addActionListener(new ActionListener()
        {  public void actionPerformed(ActionEvent e) {    tF.setText(tF.getText() + ":");  }    });

        JButton buttonClc = new JButton(" Calc ");
        buttonClc.addActionListener(listenerEnter);

        JButton buttonErs = new JButton("Clear");
        buttonErs.addActionListener(new ActionListener()
        {  public void actionPerformed(ActionEvent e) {    tF.setText("");  }    });

// Добавляем компоненты на панель
        panelExpr.add(labelExp, BorderLayout.WEST);
        panelExpr.add(tF, BorderLayout.EAST);

        panelNums.add(button1);
        panelNums.add(button2);
        panelNums.add(button3);
        panelNums.add(button4);
        panelNums.add(button5);
        panelNums.add(button6);
        panelNums.add(button7);
        panelNums.add(button8);
        panelNums.add(button9);
        panelNums.add(buttonUp);
        panelNums.add(button0);
        panelNums.add(buttonDn);

        panelOper.add(buttonClc);
        panelOper.add(buttonErs);
        panelOper.add(buttonAdd);
        panelOper.add(buttonSub);
        panelOper.add(buttonMul);
        panelOper.add(buttonDiv);

// Добавляем панели на главную панель и панель в окно
        //frame.getContentPane().add(panelNums);
        //frame.getContentPane().add(panelOper);
        //frame.getContentPane().add(panelExpr);
        panelParent.add(panelExpr);
        panelParent.add(panelOper);
        panelParent.add(panelNums);
        frame.getContentPane().add(panelParent);

// Отображаем окно
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        //frame.setLocation(500,100);
        frame.setVisible(true);
    }
}

public class Main {
    public static void main(String[] args)
    {
        SimpleGUI.calc_GUI();
    }
}