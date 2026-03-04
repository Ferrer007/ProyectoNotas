package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import entidades.Estudiante;
import clases.Procesos;
import clases.ModeloDatos;

public class VentanaPromedio extends JFrame implements ActionListener {

    private JTextField txtDoc, txtNombre, txtMateria, txtNota1, txtNota2, txtNota3;
    private JButton btnCalcular, btnLimpiar, btnConsultar, btnEliminar, btnActualizar, btnListar;
    private JLabel lblResultado;
    private JTextArea areaLista;

    private Procesos procesos;
    private ModeloDatos modelo;

    public VentanaPromedio() {

        procesos = new Procesos();
        modelo = new ModeloDatos();

        setTitle("Sistema Control de Notas");
        setSize(750, 500);
        setLayout(null);
        setLocationRelativeTo(null);

        iniciarComponentes();
    }

    private void iniciarComponentes() {

        add(new JLabel("Documento:")).setBounds(20, 20, 100, 20);
        txtDoc = new JTextField();
        txtDoc.setBounds(120, 20, 150, 20);
        add(txtDoc);

        add(new JLabel("Nombre:")).setBounds(20, 50, 100, 20);
        txtNombre = new JTextField();
        txtNombre.setBounds(120, 50, 150, 20);
        add(txtNombre);

        add(new JLabel("Materia:")).setBounds(20, 80, 100, 20);
        txtMateria = new JTextField();
        txtMateria.setBounds(120, 80, 150, 20);
        add(txtMateria);

        add(new JLabel("Nota1:")).setBounds(20, 110, 100, 20);
        txtNota1 = new JTextField();
        txtNota1.setBounds(120, 110, 150, 20);
        add(txtNota1);

        add(new JLabel("Nota2:")).setBounds(20, 140, 100, 20);
        txtNota2 = new JTextField();
        txtNota2.setBounds(120, 140, 150, 20);
        add(txtNota2);

        add(new JLabel("Nota3:")).setBounds(20, 170, 100, 20);
        txtNota3 = new JTextField();
        txtNota3.setBounds(120, 170, 150, 20);
        add(txtNota3);

        btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(20, 210, 120, 25);
        add(btnCalcular);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(150, 210, 120, 25);
        add(btnLimpiar);

        btnConsultar = new JButton("Consultar");
        btnConsultar.setBounds(20, 250, 120, 25);
        add(btnConsultar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(150, 250, 120, 25);
        add(btnEliminar);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(20, 290, 120, 25);
        add(btnActualizar);

        btnListar = new JButton("Listar");
        btnListar.setBounds(150, 290, 120, 25);
        add(btnListar);

        lblResultado = new JLabel("Resultado:");
        lblResultado.setBounds(20, 330, 400, 25);
        add(lblResultado);

        areaLista = new JTextArea();
        areaLista.setBounds(350, 20, 350, 400);
        add(areaLista);

        // Listeners
        btnCalcular.addActionListener(this);
        btnLimpiar.addActionListener(this);
        btnConsultar.addActionListener(this);
        btnEliminar.addActionListener(this);
        btnActualizar.addActionListener(this);
        btnListar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnCalcular) {
            calcular();
        } else if (e.getSource() == btnLimpiar) {
            limpiar();
        } else if (e.getSource() == btnConsultar) {
            consultar();
        } else if (e.getSource() == btnEliminar) {
            JOptionPane.showMessageDialog(this,
                    modelo.eliminar(txtDoc.getText()));
        } else if (e.getSource() == btnActualizar) {
            calcular();
            JOptionPane.showMessageDialog(this, "Actualizado");
        } else if (e.getSource() == btnListar) {
            areaLista.setText(modelo.listar());
        }
    }

    private void calcular() {

        try {
            Estudiante est = new Estudiante(
                    txtDoc.getText(),
                    txtNombre.getText(),
                    txtMateria.getText(),
                    Double.parseDouble(txtNota1.getText()),
                    Double.parseDouble(txtNota2.getText()),
                    Double.parseDouble(txtNota3.getText()));

            double prom = procesos.calcularPromedio(est);

            if (prom != -1) {

                modelo.registrar(est);

                if (prom >= 3.5) {
                    lblResultado.setText("Gana con promedio: " + prom);
                    lblResultado.setForeground(Color.BLUE);
                } else {
                    lblResultado.setText("Pierde con promedio: " + prom);
                    lblResultado.setForeground(Color.RED);
                }

            } else {
                lblResultado.setText("Notas inválidas (0-5)");
                lblResultado.setForeground(Color.RED);
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error en datos");
        }
    }

    private void consultar() {
        Estudiante est = modelo.consultar(txtDoc.getText());
        if (est != null) {
            lblResultado.setText("Promedio: " + est.getPromedio());
        } else {
            lblResultado.setText("No encontrado");
        }
    }

    private void limpiar() {
        txtDoc.setText("");
        txtNombre.setText("");
        txtMateria.setText("");
        txtNota1.setText("");
        txtNota2.setText("");
        txtNota3.setText("");
        lblResultado.setText("Resultado:");
        areaLista.setText("");
    }
}
