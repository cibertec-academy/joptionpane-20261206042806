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
// Ejecuta (Run) y prueba cada botón. Luego lee el código de cada botón.
public class JOptionPaneDemo extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblTitulo;
	private JButton btnMensaje;
	private JButton btnConfirmar;
	private JButton btnPedirDato;
	private JButton btnElegir;
	private JButton btnComprar;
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

		btnComprar = new JButton("5. Comprar (todo)");
		btnComprar.addActionListener(this);
		btnComprar.setBounds(175, 72, 150, 25);
		contentPane.add(btnComprar);

		btnBorrar = new JButton("Borrar");
		btnBorrar.addActionListener(this);
		btnBorrar.setBounds(340, 72, 150, 25);
		contentPane.add(btnBorrar);

		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 110, 480, 260);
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
		if (e.getSource() == btnComprar) {
			actionPerformedBtnComprar(e);
		}
		if (e.getSource() == btnBorrar) {
			actionPerformedBtnBorrar(e);
		}
	}

	// 1. showMessageDialog: solo avisa
	protected void actionPerformedBtnMensaje(ActionEvent e) {
		// Simple: título «Mensaje» e ícono de información
		JOptionPane.showMessageDialog(this, "Hola, soy un mensaje simple");

		// Con título e ícono
		JOptionPane.showMessageDialog(this, "Todo salió bien", "Información", JOptionPane.INFORMATION_MESSAGE);
		JOptionPane.showMessageDialog(this, "Ingrese un importe válido", "Error", JOptionPane.ERROR_MESSAGE);
		JOptionPane.showMessageDialog(this, "Quedan pocas unidades", "Cuidado", JOptionPane.WARNING_MESSAGE);
		JOptionPane.showMessageDialog(this, "¿Todo bien?", "Pregunta", JOptionPane.QUESTION_MESSAGE);
		JOptionPane.showMessageDialog(this, "Gracias por su compra", "Sin ícono", JOptionPane.PLAIN_MESSAGE);

		textArea.append("1. Viste 6 mensajes: simple, información, error, advertencia, pregunta y sin ícono\n");
	}

	// 2. showConfirmDialog: pregunta Sí o No y devuelve un int
	protected void actionPerformedBtnConfirmar(ActionEvent e) {
		int respuesta;
		respuesta = JOptionPane.showConfirmDialog(this, "¿Desea continuar?", "Confirmar", JOptionPane.YES_NO_OPTION);

		if (respuesta == JOptionPane.YES_OPTION) {
			textArea.append("2. Respuesta: " + respuesta + " (YES_OPTION) → eligió Sí\n");
		} else if (respuesta == JOptionPane.NO_OPTION) {
			textArea.append("2. Respuesta: " + respuesta + " (NO_OPTION) → eligió No\n");
		} else {
			textArea.append("2. Respuesta: " + respuesta + " (CLOSED_OPTION) → cerró con la X\n");
		}
	}

	// 3. showInputDialog: pide un dato y devuelve un String (o null si cancela)
	protected void actionPerformedBtnPedirDato(ActionEvent e) {
		String texto;
		texto = JOptionPane.showInputDialog(this, "¿Cuál es tu nombre?", "Ana");

		if (texto == null) {
			textArea.append("3. Tocó Cancelar → el resultado es null\n");
			return;
		}
		textArea.append("3. Escribió: " + texto + "\n");

		// Para un número: pide el texto y conviértelo con parseInt
		String s = JOptionPane.showInputDialog(this, "¿Cuántos años tienes?");
		if (s == null) {
			textArea.append("3. Tocó Cancelar en la edad\n");
			return;
		}
		if (!s.matches("[0-9]+")) {   // solo dígitos
			JOptionPane.showMessageDialog(this, "La edad debe ser un número", "Error", JOptionPane.ERROR_MESSAGE);
			return;
		}
		int edad = Integer.parseInt(s);
		textArea.append("3. Edad: " + edad + " → el próximo año tendrás " + (edad + 1) + "\n");

		// Con lista: devuelve el Object elegido (o null)
		String[] distritos = {"Lima", "Miraflores", "San Isidro", "Surco"};
		Object distrito = JOptionPane.showInputDialog(this, "¿En qué distrito vives?", "Distrito",
				JOptionPane.QUESTION_MESSAGE, null, distritos, distritos[0]);
		if (distrito != null) {
			textArea.append("3. Distrito: " + distrito + "\n");
		}
	}

	// 4. showOptionDialog: botones con tus textos; devuelve la posición (0, 1, 2…) o -1
	protected void actionPerformedBtnElegir(ActionEvent e) {
		String[] opciones = {"Efectivo", "Tarjeta", "Yape"};
		int r;
		r = JOptionPane.showOptionDialog(this, "¿Cómo paga?", "Pago", JOptionPane.DEFAULT_OPTION,
				JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

		switch (r) {
		case 0:
			textArea.append("4. Posición 0 → Efectivo\n");
			break;
		case 1:
			textArea.append("4. Posición 1 → Tarjeta\n");
			break;
		case 2:
			textArea.append("4. Posición 2 → Yape\n");
			break;
		default:
			textArea.append("4. Posición -1 → cerró con la X\n");
		}
	}

	// 5. Todo junto: comprar colchones (S/ 850.00 cada uno)
	protected void actionPerformedBtnComprar(ActionEvent e) {
		// Declaración de variables
		String s;
		int cantidad, pago, respuesta;
		double precio = 850.0, importe;
		String[] formas = {"Efectivo", "Tarjeta", "Yape"};

		// Entrada de datos
		s = JOptionPane.showInputDialog(this, "¿Cuántos colchones lleva?", "1");
		if (s == null) {
			return;   // canceló
		}
		if (!s.matches("[0-9]+") || Integer.parseInt(s) == 0) {
			JOptionPane.showMessageDialog(this, "Ingrese una cantidad mayor que 0", "Error", JOptionPane.ERROR_MESSAGE);
			return;
		}
		cantidad = Integer.parseInt(s);

		pago = JOptionPane.showOptionDialog(this, "¿Cómo paga?", "Pago", JOptionPane.DEFAULT_OPTION,
				JOptionPane.QUESTION_MESSAGE, null, formas, formas[0]);
		if (pago == -1) {
			return;   // cerró la ventanita
		}

		// Proceso de cálculo
		importe = cantidad * precio;

		respuesta = JOptionPane.showConfirmDialog(this,
				"¿Confirma " + cantidad + " colchón(es) por S/ " + importe + " con " + formas[pago] + "?",
				"Confirmar compra", JOptionPane.YES_NO_OPTION);

		// Salida de resultados
		if (respuesta == JOptionPane.YES_OPTION) {
			textArea.append("5. Compra: " + cantidad + " x S/ " + precio + " = S/ " + importe + " · " + formas[pago] + "\n");
			JOptionPane.showMessageDialog(this, "Compra registrada. ¡Gracias!", "Dulce Descanso", JOptionPane.INFORMATION_MESSAGE);
		} else {
			JOptionPane.showMessageDialog(this, "Compra cancelada", "Dulce Descanso", JOptionPane.WARNING_MESSAGE);
		}
	}

	protected void actionPerformedBtnBorrar(ActionEvent e) {
		textArea.setText("");
	}
}
