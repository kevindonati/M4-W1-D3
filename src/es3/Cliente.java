package es3;

import java.util.Random;

public class Cliente {
    private int codiceCliente;
    private String nomeCognome;
    private String email;
    private String dataIscrizione;

    public Cliente(String nomeCognome, String email, String dataIscrizione) {
        Random random = new Random();
        this.codiceCliente = random.nextInt(1, 99999999);
        this.nomeCognome = nomeCognome;
        this.email = email;
        this.dataIscrizione = dataIscrizione;
    }

    @Override
    public String toString() {
        return "Cliente{\n" +
                "codiceCliente=" + codiceCliente +
                ", \nnomeCognome='" + nomeCognome + '\'' +
                ", \nemail='" + email + '\'' +
                ", \ndataIscrizione='" + dataIscrizione + '\'' +
                '}';
    }
}
