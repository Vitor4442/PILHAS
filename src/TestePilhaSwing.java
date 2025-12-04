import javax.swing.*;
import java.awt.*;

public class TestePilhaSwing {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PilhaFrame();
        });
    }
    
    static class PilhaFrame extends JFrame {
        private Pilha pilha;
        private JTextField campoElemento;
        private JTextArea areaPilha;

        public PilhaFrame() {
            this.pilha = new Pilha(5);

            setTitle("Teste de Pilha");
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setSize(400, 300);
            setLocationRelativeTo(null);
            setLayout(new BorderLayout());

            JPanel painelSuperior = new JPanel();
            painelSuperior.setLayout(new FlowLayout());

            campoElemento = new JTextField(10);
            JButton botaoEmpilhar = new JButton("Empilhar");
            JButton botaoDesempilhar = new JButton("Desempilhar");
            JButton botaoAtualizar = new JButton("Atualizar exibição");

            painelSuperior.add(new JLabel("Elemento:"));
            painelSuperior.add(campoElemento);
            painelSuperior.add(botaoEmpilhar);
            painelSuperior.add(botaoDesempilhar);
            painelSuperior.add(botaoAtualizar);

            add(painelSuperior, BorderLayout.NORTH);
            
            areaPilha = new JTextArea();
            areaPilha.setEditable(false);
            JScrollPane scroll = new JScrollPane(areaPilha);
            add(scroll, BorderLayout.CENTER);
            
            botaoEmpilhar.addActionListener(e -> {
                String texto = campoElemento.getText().trim();
                if (texto.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                            "Digite algum valor para empilhar.",
                            "Aviso",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }
                pilha.empilhar(texto);
                campoElemento.setText("");
                atualizarArea();
            });

            botaoDesempilhar.addActionListener(e -> {
                Object valor = pilha.desempilhar();
                if (valor == null) {
                    JOptionPane.showMessageDialog(this,
                            "Pilha vazia. Nada para desempilhar.",
                            "Aviso",
                            JOptionPane.WARNING_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Desempilhado: " + valor,
                            "Sucesso",
                            JOptionPane.INFORMATION_MESSAGE);
                }
                atualizarArea();
            });

            botaoAtualizar.addActionListener(e -> atualizarArea());

         
            atualizarArea();
            setVisible(true);
        }

        private void atualizarArea() {
            areaPilha.setText(pilha.exibeComoString());
        }
    }
}
