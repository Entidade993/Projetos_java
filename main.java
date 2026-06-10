import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.GridLayout;
import java.awt.Font;

public class main {
    public static void main(String[] args) {
        new CalculadoraJanela();
    }
}

class CalculadoraJanela {
    private JFrame janela;
    private JTextField visor;
    private JPanel panelBotoes;
    
    private double primeiroNumero = 0;
    private String operacao = "";
    private boolean limparVisor = false;

    public CalculadoraJanela() {
        criarJanela();
        criarVisor();
        criarBotoes();
        
        janela.setVisible(true);
    }

    private void criarJanela() {
        janela = new JFrame("Calculadora");
        janela.setSize(400, 500);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLayout(null);
    }

    private void criarVisor() {
        visor = new JTextField();
        visor.setBounds(30, 30, 340, 50);
        visor.setFont(new Font("Arial", Font.PLAIN, 24));
        visor.setEditable(false);
        janela.add(visor);
    }

    private void criarBotoes() {
        panelBotoes = new JPanel();
        panelBotoes.setBounds(30, 100, 340, 350);
        panelBotoes.setLayout(new GridLayout(4, 4, 10, 10));
        
        String[] botoes = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", "C", "=", "+"
        };
        
        for (String texto : botoes) {
            JButton botao = new JButton(texto);
            botao.setFont(new Font("Arial", Font.PLAIN, 24));
            botao.addActionListener(e -> botaoClicado(texto));
            panelBotoes.add(botao);
        }
        
        janela.add(panelBotoes);
    }

    private void botaoClicado(String texto) {
        if (texto.matches("[0-9]")) {
            if (limparVisor) {
                visor.setText("");
                limparVisor = false;
            }
            visor.setText(visor.getText() + texto);
        } else if (texto.equals("C")) {
            visor.setText("");
            primeiroNumero = 0;
            operacao = "";
            limparVisor = false;
        } else if (texto.equals("=")) {
            double segundoNumero = Double.parseDouble(visor.getText());
            double resultado = 0;
            
            switch (operacao) {
                case "+": resultado = primeiroNumero + segundoNumero; break;
                case "-": resultado = primeiroNumero - segundoNumero; break;
                case "*": resultado = primeiroNumero * segundoNumero; break;
                case "/": resultado = primeiroNumero / segundoNumero; break;
                default: return;
            }
            
            visor.setText(String.valueOf(resultado));
            primeiroNumero = resultado;
            limparVisor = true;
        } else {
            primeiroNumero = Double.parseDouble(visor.getText());
            operacao = texto;
            limparVisor = true;
        }
    }
}