import javax.swing.*;
import java.util.*;
import java.awt.*;
import javax.swing.border.*;

     //                                                       monday

class Demo1 {
    public static void main(String[] args) {


      
			JFrame frame = new JFrame("Water Level Observer");
			
				JSlider slider = new JSlider(JSlider.VERTICAL, 0, 100, 0);
				slider.setBorder(new EmptyBorder(10, 50, 10, 10));
				frame.add(BorderLayout.WEST, slider);      
			  
			
			
				JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
					JPanel waterCard = new JPanel();
							JLabel display1 = new JLabel("Water Level: 0");
							JButton button1 = new JButton("Veiw Detail");
							
					JPanel alamCard = new JPanel();
							JLabel display2 = new JLabel("Alarm: OFF");
							JButton button2 = new JButton("Veiw Detail");
							
					JPanel damCard = new JPanel();
							JLabel display3 = new JLabel("Splitter: OFF");
							JButton button3 = new JButton("Veiw Detail");
							
					JPanel smsCard = new JPanel();
							JLabel display4 = new JLabel("SMS: Normal");
							JButton button4 = new JButton("Veiw Detail");


  
        ControlRoom controlRoom = new ControlRoom();

  
        Display waterDisplay = new Display();
        Alarm alarm = new Alarm();
        Splitter splitter = new Splitter();
        SMSSender sms = new SMSSender();

        controlRoom.addWaterLevelObserver(waterDisplay);
        controlRoom.addWaterLevelObserver(alarm);
        controlRoom.addWaterLevelObserver(splitter);
        controlRoom.addWaterLevelObserver(sms);

        // +++++  keep the four main dashboard cards updated
        controlRoom.addWaterLevelObserver(new WaterDashboard(
            display1, display2, display3, display4
        ));


        // ++++++++++  buttons underneath the labels

        waterCard.setLayout(new BorderLayout(10, 10));
        waterCard.add(display1, BorderLayout.CENTER);
        waterCard.add(button1, BorderLayout.SOUTH);

        alamCard.setLayout(new BorderLayout(10, 10));
        alamCard.add(display2, BorderLayout.CENTER);
        alamCard.add(button2, BorderLayout.SOUTH);

        damCard.setLayout(new BorderLayout(10, 10));
        damCard.add(display3, BorderLayout.CENTER);
        damCard.add(button3, BorderLayout.SOUTH);

        smsCard.setLayout(new BorderLayout(10, 10));
        smsCard.add(display4, BorderLayout.CENTER);
        smsCard.add(button4, BorderLayout.SOUTH);



        panel.add(waterCard);
        panel.add(alamCard);
        panel.add(damCard);
        panel.add(smsCard);


        frame.add(panel);


        // ++++++++++  Button under the first panel  click actions ++++ 

				// +++++   Open the water display ob  win 
				button1.addActionListener(e -> {
					waterDisplay.showWindow(controlRoom.getWaterLevel());
				});

				// +++++  Open the alarm obser
				button2.addActionListener(e -> {
					alarm.showWindow(controlRoom.getWaterLevel());
				});

				// +++++         Open  spliter  window
				button3.addActionListener(e -> {
					splitter.showWindow(controlRoom.getWaterLevel());
				});

				// +++++  Open the SMS obse  window
				button4.addActionListener(e -> {
					sms.showWindow(controlRoom.getWaterLevel());
				});


				// ++++++++++  Slider updates the control room

				slider.addChangeListener(e -> {
					controlRoom.setWaterLevel(slider.getValue());
				});

				frame.setSize(400, 300);
				frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				frame.setLocationRelativeTo(null);
				frame.setVisible(true);
			}
		}



class WaterLevelObserver {
    public void update(int waterLevel) {
    }
}



class ControlRoom {
    private WaterLevelObserver[] observers = new WaterLevelObserver[0];
    private int waterLevel = 0;

    public void addWaterLevelObserver(WaterLevelObserver observer) {
        WaterLevelObserver[] temp = new WaterLevelObserver[observers.length + 1];

        for (int i = 0; i < observers.length; i++) {
            temp[i] = observers[i];
        }

        temp[observers.length] = observer;
        observers = temp;
    }

    public int getWaterLevel() {
        return waterLevel;
    }

    public void setWaterLevel(int waterLevel) {
        this.waterLevel = waterLevel;

        for (WaterLevelObserver observer : observers) {
            observer.update(waterLevel);
        }
    }
}



class Display extends WaterLevelObserver {
    private JFrame frame;
    private JLabel label;

    public void showWindow(int waterLevel) {
        // +++++             Create the window only when the button is clicked
        if (frame == null) {
            frame = new JFrame("Water Level Details");
            label = new JLabel();
            label.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            frame.add(label);
            frame.setSize(350, 200);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        }

        //                Show the latest water level
        update(waterLevel);
        frame.setVisible(true);
    }

    public void update(int waterLevel) {
        // ++++               Update the label when the slider changes
        if (label != null) {
            label.setText("Water Level: " + waterLevel);
        }
    }
}


// +++++ Alarm observer
class Alarm extends WaterLevelObserver {
    private JFrame frame;
    private JLabel label;




    public void showWindow(int waterLevel) {
        // +++++        Create the alarm window when press buttoin 
			if (frame == null) {
				frame = new JFrame("Alarm Details");
				label = new JLabel();
				label.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
				frame.add(label);
				frame.setSize(350, 200);
				frame.setLocationRelativeTo(null);
				frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
			}



        // +++++       Show the current alarm status
        update(waterLevel);
        frame.setVisible(true);
    }
     

    public void update(int waterLevel) {
			// +++++  Update the alarm status
			if (label != null) {
				if (waterLevel > 60) {
					label.setText("Alarm: ON");
				} else {
					label.setText("Alarm: OFF");
				}
			}
		}
	}


// ++++         Splitter observer
class Splitter extends WaterLevelObserver {
    private JFrame frame;
    private JLabel label;

    public void showWindow(int waterLevel) {
        // +++++             Create the spliter window when prss
      
			if (frame == null) {
				frame = new JFrame("Splitter Details");
				label = new JLabel();
				label.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
				frame.add(label);
				frame.setSize(350, 200);
				frame.setLocationRelativeTo(null);
				frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        }


			// +++++  Show the current splitter status
			update(waterLevel);
			frame.setVisible(true);
    }



    public void update(int waterLevel) {
        // +++++  Update the splitter status
        if (label != null) {
            if (waterLevel > 75) {
                label.setText("Splitter: ON");
            } else {
                label.setText("Splitter: OFF");
            }
        }
    }
}


// ++++   SMS

class SMSSender extends WaterLevelObserver {
    private JFrame frame;
    private JLabel label;

    public void showWindow(int waterLevel) {
        // +++++      Create the sms window when prss 
        if (frame == null) {
            frame = new JFrame("SMS Details");
            label = new JLabel();
            label.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            frame.add(label);
            frame.setSize(350, 200);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        }

        // ++++   Show the current sms massage
        
        update(waterLevel);
        frame.setVisible(true);
    }

    public void update(int waterLevel) {
        // +++++        Update the sms message
        if (label != null) {
            label.setText(getMessage(waterLevel));
        }
    }
     
     
//       msg if else 
		public String getMessage(int waterLevel) {
				  
			if (waterLevel > 75) {
				return "<html>IMMEDIATE ACTIONS REQUIRED:<br>Evacuate Low-Lying Areas:</html>";
			} else if (waterLevel > 60) {
				return "Water level are Rising";
			} else {
				return "Normal";
			}
		}
	}
	
	
	
	
	




// +++ ++       Observer for the four dashboard cards
class WaterDashboard extends WaterLevelObserver {
    private JLabel display1;
    private JLabel display2;
    private JLabel display3;
    private JLabel display4;
     

			public WaterDashboard(JLabel display1, JLabel display2,
								  JLabel display3, JLabel display4) {
				this.display1 = display1;
				this.display2 = display2;
				this.display3 = display3;
				this.display4 = display4;
			}

    public void update(int waterLevel) {
		
        // ++++    Update the water-level card
        display1.setText("Water Level: " + waterLevel);



			// +++++  Update the alarm card
			if (waterLevel > 60) {
				display2.setText("Alarm: ON");
			} else {
				display2.setText("Alarm: OFF");
			}



        // +++++ A Update   the spliter    card
        
			if (waterLevel > 75) {
				display3.setText("Spliter: ON");
			} else {
				display3.setText("Splitter: OFF");
			}
			

        // +++++  Update the sms    card
        SMSSender sms = new SMSSender();
        display4.setText(sms.getMessage(waterLevel));
    }
}
