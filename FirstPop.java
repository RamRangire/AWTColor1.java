

import java.awt.*;
//import java.awt.event.*;

class FirstDrop extends Frame //implements Actionlistener
{
	Label l1,l2;
	TextField t1;
	Button b1,b2;

	FirstDrop(String title)
	{

		super(title);

		setResizable(true);
		setLayout(null);

		l1=new Label("enter my name : ");
		l1.setBounds(60,160,130,50);
		this.add(l1);

		l2=new Label("");
		l2.setBounds(260,160,130,50);
		this.add(l2);




		//setBackground(Color.pink);

		setSize(298,230);
		setVisible(true);
}
}

class FirstPop
{
public static void main(String args[])
{
  new FirstDrop(" My Frame");

 // FirstDrop f = new FirstDrop(" My Frame");
}
}