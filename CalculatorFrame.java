import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Objects;

public class CalculatorFrame extends  JFrame{
    String savedOp = "";
    String right = "";
    String left = "";
    CalculatorPanel p =null;
    JButton one = new JButton("1");
    JButton two = new JButton("2");
    JButton three = new JButton("3");
    JButton four = new JButton("4");
    JButton five = new JButton("5");
    JButton six = new JButton("6");
    JButton seven = new JButton("7");
    JButton eight = new JButton("8");
    JButton nine = new JButton("9");
    JButton zero = new JButton("0");

    JButton decimal = new JButton(".");
    JButton sign = new JButton("+/-");
    JButton equal = new JButton("=");
    JButton clear = new JButton("C");
    JButton add = new JButton("+");
    JButton subtract = new JButton("-");
    JButton multiply = new JButton("*");
    JButton divide = new JButton("/");

    JTextArea input = new JTextArea();
    JTextArea display = new JTextArea();


    public CalculatorFrame()
    {
        super("Calculator");
        setSize(500,400);
        p = new CalculatorPanel(500,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(null);
        pack();

        Insets insets = getInsets();
        int width = p.getWidth() + insets.left+insets.right;
        int height = p.getHeight() + insets.top + insets.bottom;
        setPreferredSize(new Dimension (width,height));
        add(p);
        pack();
        setVisible(true);

        one.setBounds(20,90,60,60);
        two.setBounds(100,90,60,60);
        three.setBounds(180,90,60,60);
        four.setBounds(260,90,60,60);
        five.setBounds(20,170,60,60);
        six.setBounds(100,170,60,60);
        seven.setBounds(180,170,60,60);
        eight.setBounds(260,170,60,60);
        nine.setBounds(20,250,60,60);
        zero.setBounds(100,250,140,60);
        decimal.setBounds(260,250,60,60);
        sign.setBounds(340, 90,60,60);
        equal.setBounds(20,330,460,60);
        clear.setBounds(420,90,60,60);
        add.setBounds(340,170,60,60);
        subtract.setBounds(340,250,60,60);
        multiply.setBounds(420,170,60,60);
        divide.setBounds(420,250,60,60);
        display.setBounds(20,5,460,25);
        input.setBounds(20,30,460,50);
        input.setEditable(false);
        display.setEditable(false);

        one.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {

                doMath("1");
            }
        });
        two.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {

                doMath("2");
            }
        });
        three.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {

                doMath("3");
            }
        });
        four.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                doMath("4");
            }
        });
        five.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {

                doMath("5");
            }
        });
        six.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {

                doMath("6");
            }
        });
        seven.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                doMath("7");
            }
        });
        eight.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {

                doMath("8");
            }
        });
        nine.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {

                doMath("9");
            }
        });
        zero.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {

                doMath("0");
            }
        });

        decimal.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {


                doMath(".");
            }
        });
        multiply.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {

                doMath("*");
            }
        });
        add.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                doMath("+");
            }
        });
        subtract.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {

                doMath("-");
            }
        });
        divide.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {

                doMath("/");
            }
        });
        equal.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {

                doMath("=");
            }
        });
        clear.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {

                doMath("c");
            }
        });
        sign.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {

                doMath("opp");
            }
        });
        add(one);
        add(two);
        add(three);
        add(four);
        add(five);
        add(six);
        add(seven);
        add(eight);
        add(nine);
        add(zero);
        add(decimal);
        add(sign);
        add(equal);
        add(clear);
        add(add);
        add(subtract);
        add(multiply);
        add(divide);
        add(display);
        add(input);
        add(p);
        setVisible(true);

    }
    public void doMath(String temp)
    {
        if(Character.isDigit(temp.charAt(0)))
        {
            right += (temp);
        }
        else if(temp.equals("."))
        {
            if(!input.getText().contains("."))
                right += temp;
        }
        else if(temp.equals("c"))
        {
            right = "";
            left = "";
            savedOp = "";
        }
        else if(temp.equals("+"))
        {
            if (!Objects.equals(right, "") && !Objects.equals(left, ""))
            {
                evaluate();
                right = "";
                savedOp = "+";
            }

            if(!Objects.equals(savedOp, ""))
            {
                savedOp = "+";
            }
            else {
                left = right;
                right = "";
                savedOp = "+";
                //evaluate();
            }

        }
        else if(temp.equals("-"))
        {

            if (!Objects.equals(right, "") && !Objects.equals(left, ""))
            {
                evaluate();
                right = "";
                savedOp = "-";
            }

            if(!Objects.equals(savedOp, ""))
            {
                savedOp = "-";
            }
            else {
                left = right;
                right = "";
                savedOp = "-";
                //evaluate();
            }
        }
        else if(temp.equals("*"))
        {

            if (!Objects.equals(right, "") && !Objects.equals(left, ""))
            {
                evaluate();
                right = "";
                savedOp = "*";
            }

            if(!Objects.equals(savedOp, ""))
            {
                savedOp = "*";
            }
            else {
                left = right;
                right = "";
                savedOp = "*";
                //evaluate();
            }
        }
        else if(temp.equals("/"))
        {

            if (!Objects.equals(right, "") && !Objects.equals(left, ""))
            {
                evaluate();
                right = "";
                savedOp = "/";
            }

            if(!Objects.equals(savedOp, ""))
            {
                savedOp = "/";
            }
            else {
                left = right;
                right = "";
                savedOp = "/";
                //evaluate();
            }
        }
        else if(temp.equals("="))
       {
//            if(!Objects.equals(savedOp, ""))
//            {
//                savedOp = "";
//            }
            evaluate();
            right = left;
            left = "";
            savedOp = "";
        }
        else if(temp.equals("opp"))
        {
            //change sign
            if(Objects.equals(input.getText(), ""))
            {
                right+= "-";
            }
            else {
                //doesnt work
                double t = Double.parseDouble(right);
                if (t < 0) {
                    //t = Math.abs(t);
                    right= right.substring(1);
                }
                if (t > 0) {
                    t -= t * 2;
                    right = t + "";
                }
            }
        }

        if(right.contains(".") && right.indexOf(".")+1 == right.length() -1 && right.charAt(right.indexOf(".")+1) == '0')
        {
            right = right.substring(0,right.indexOf("."));
        }
        if(left.contains(".") && left.indexOf(".")+1 == left.length() -1 && left.charAt(left.indexOf(".")+1) == '0')
        {
            left = left.substring(0,left.indexOf("."));
        }

        input.setComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
        input.setFont(new Font("Ariel", Font.PLAIN, 25));
        input.setText(right);
        display.setText(left +" " + savedOp);
        System.out.println(left + "    " + right);

    }

    //evaluate after multiple operations no equal

    public void evaluate()
    {
        //if(input.getText().contains("."))
        {
            double num = Double.parseDouble(left);
            double rightNum =  Double.parseDouble(right);

            if(savedOp.equals("+"))
            {
                num = num+rightNum;
                left = num + "";
            }
            if(savedOp.equals("-"))
            {
                num = num-rightNum;
                left = num + "";
            }
            if(savedOp.equals("*"))
            {
                num = num*rightNum;
                left = num + "";
            }
            if(savedOp.equals("/"))
            {
                num = num/rightNum;
                left = num + "";
            }
        }

//        else {
//
//            int number = Integer.parseInt(left);
//            int rightNumber = Integer.parseInt(right);
//            if (savedOp.equals("+")) {
//                number = number + rightNumber;
//                left = number + "";
//            }
//            if (savedOp.equals("-")) {
//                number = number - rightNumber;
//                left = number + "";
//            }
//            if (savedOp.equals("*")) {
//                number = number * rightNumber;
//                left = number + "";
//            }
//            if (savedOp.equals("/")) {
//                number = number / rightNumber;
//                left = number + "";
//            }
//        }
    }
}



