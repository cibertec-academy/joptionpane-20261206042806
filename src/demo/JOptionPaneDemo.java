package demo;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;

// Semana 6 · Sesión 11 · JOptionPane
// Ejecuta (Run) y prueba cada botón: cada uno abre una ventanita distinta.
public class JOptionPaneDemo extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblTitulo;
	private JButton btnMensaje;
	private JButton btnConfirmar;
	private JButton btnPedirDato;
	private JButton btnElegir;
	private JButton btnError;
	private JButton btnAdvertencia;
	private JButton btnBorrar;
	private JScrollPane scrollPane;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			JOptionPaneDemo frame = new JOptionPaneDemo();
			frame.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the frame.
	 */
	public JOptionPaneDemo() {
		setTitle("Ventanitas JOptionPane");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 520, 420);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		lblTitulo = new JLabel("Prueba cada ventanita:");
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblTitulo.setBounds(10, 10, 300, 23);
		contentPane.add(lblTitulo);

		btnMensaje = new JButton("1. Mensaje");
		btnMensaje.addActionListener(this);
		btnMensaje.setBounds(10, 40, 150, 25);
		contentPane.add(btnMensaje);

		btnConfirmar = new JButton("2. Confirmar");
		btnConfirmar.addActionListener(this);
		btnConfirmar.setBounds(175, 40, 150, 25);
		contentPane.add(btnConfirmar);

		btnPedirDato = new JButton("3. Pedir dato");
		btnPedirDato.addActionListener(this);
		btnPedirDato.setBounds(340, 40, 150, 25);
		contentPane.add(btnPedirDato);

		btnElegir = new JButton("4. Elegir");
		btnElegir.addActionListener(this);
		btnElegir.setBounds(10, 72, 150, 25);
		contentPane.add(btnElegir);

		btnError = new JButton("5. Error");
		btnError.addActionListener(this);
		btnError.setBounds(175, 72, 150, 25);
		contentPane.add(btnError);

		btnAdvertencia = new JButton("6. Advertencia");
		btnAdvertencia.addActionListener(this);
		btnAdvertencia.setBounds(340, 72, 150, 25);
		contentPane.add(btnAdvertencia);

		btnBorrar = new JButton("Borrar");
		btnBorrar.addActionListener(this);
		btnBorrar.setBounds(10, 104, 150, 25);
		contentPane.add(btnBorrar);

		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 142, 480, 230);
		contentPane.add(scrollPane);

		textArea = new JTextArea();
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
		scrollPane.setViewportView(textArea);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnMensaje) {
			actionPerformedBtnMensaje(e);
		}
		if (e.getSource() == btnConfirmar) {
			actionPerformedBtnConfirmar(e);
		}
		if (e.getSource() == btnPedirDato) {
			actionPerformedBtnPedirDato(e);
		}
		if (e.getSource() == btnElegir) {
			actionPerformedBtnElegir(e);
		}
		if (e.getSource() == btnError) {
			actionPerformedBtnError(e);
		}
		if (e.getSource() == btnAdvertencia) {
			actionPerformedBtnAdvertencia(e);
		}
		if (e.getSource() == btnBorrar) {
			actionPerformedBtnBorrar(e);
		}
	}

	// 1. showMessageDialog: solo avisa
	protected void actionPerformedBtnMensaje(ActionEvent e) {
		JOptionPane.showMessageDialog(this, "Hola, soy un mensaje");
	}

	// 2. showConfirmDialog: pregunta Sí o No
	protected void actionPerformedBtnConfirmar(ActionEvent e) {
		int respuesta;
		respuesta = JOptionPane.showConfirmDialog(this, "¿Desea continuar?");
		textArea.append("Confirmar devolvió: " + respuesta + "\n");
	}

	// 3. showInputDialog: pide un dato
	protected void actionPerformedBtnPedirDato(ActionEvent e) {
		String nombre;
		nombre = JOptionPane.showInputDialog(this, "¿Cuál es tu nombre?");
		textArea.append("Pedir dato devolvió: " + nombre + "\n");
	}

	// 4. showOptionDialog: botones con tus textos
	protected void actionPerformedBtnElegir(ActionEvent e) {
		String[] opciones = {"Efectivo", "Tarjeta", "Yape"};
		int posicion;
		posicion = JOptionPane.showOptionDialog(this, "¿Cómo paga?", "Pago", JOptionPane.DEFAULT_OPTION,
				JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);
		textArea.append("Elegir devolvió: " + posicion + "\n");
	}

	// 5. Mensaje de error: ícono rojo
	protected void actionPerformedBtnError(ActionEvent e) {
		JOptionPane.showMessageDialog(this, "Ingrese un importe válido", "Error", JOptionPane.ERROR_MESSAGE);
	}

	// 6. Mensaje de advertencia: ícono amarillo
	protected void actionPerformedBtnAdvertencia(ActionEvent e) {
		JOptionPane.showMessageDialog(this, "Quedan pocas unidades", "Advertencia", JOptionPane.WARNING_MESSAGE);
	}

	protected void actionPerformedBtnBorrar(ActionEvent e) {
		textArea.setText("");
	}
}
