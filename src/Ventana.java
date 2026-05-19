import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Ventana {
    private JPanel panel;
    private JList lstListar;
    private JButton btnSumar;
    private JLabel lblSuma;
    private Escuderia bikers = new Escuderia();


    public void listas(){
        DefaultListModel dlm = new DefaultListModel<>();
        for(int i = 0; i< bikers.size();i ++){
            Moto aux = bikers.getValor(i);
            dlm.addElement(aux.getMarca()+ "Precio "+ aux.getPrecio());
        }
        lstListar.setModel(dlm);
    }

    public Ventana() {
        listas();
        btnSumar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lblSuma.setText("La suma total es: "+ bikers.precioTotal() + " USD");
            }
        });
        lstListar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);

                int indice = lstListar.getSelectedIndex();
                Moto aux = bikers.getValor(indice);
                JOptionPane.showMessageDialog(null,aux.toString());
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
