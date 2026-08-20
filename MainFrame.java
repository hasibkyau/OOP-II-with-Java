import java.awt.EventQueue;

public class MainFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textName;
	private JTextField textAge;
	JLabel lblInfo;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainFrame frame = new MainFrame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MainFrame() {
		setTitle("Voting Machine");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("Enter Your Name");
		lblNewLabel_1.setBounds(53, 61, 89, 13);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel = new JLabel("Enter Your Age");
		lblNewLabel.setBounds(53, 113, 89, 13);
		contentPane.add(lblNewLabel);
		
		textName = new JTextField();
		textName.setBounds(154, 58, 187, 18);
		contentPane.add(textName);
		textName.setColumns(10);
		
		textAge = new JTextField();
		textAge.setBounds(159, 110, 182, 18);
		contentPane.add(textAge);
		textAge.setColumns(10);
		
		JButton btnOk = new JButton("OK");
		btnOk.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String n = textName.getText();
				int age = Integer.parseInt(textAge.getText());
				
				if(age < 18) {
					lblInfo.setText(n + " You are not eligible for Vote!");
				}else {
					lblInfo.setText(n + " You are eligible for Vote!");
				}
			}
		});
		btnOk.setBounds(77, 161, 84, 20);
		contentPane.add(btnOk);
		
		JButton btnReset = new JButton("Reset");
		btnReset.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textName.setText("");
				textAge.setText("");
			}
		});
		btnReset.setBounds(221, 161, 84, 20);
		contentPane.add(btnReset);
		
		lblInfo = new JLabel("");
		lblInfo.setBounds(23, 223, 368, 12);
		contentPane.add(lblInfo);

	}
}
