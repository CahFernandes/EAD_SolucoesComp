import java.util.*;
import java.nio.charset.StandardCharsets;

public class Usuario {
    private String nome;
    private String numCPF;
    private Date dtNasc;
    private String endereco;    
    private Integer telefone;
    
    public Usuario(String nome, String numCPF, Date dtNasc, String endereco, Integer telefone) {
        this.nome = converterUtf8(nome);
        this.numCPF = numCPF;
        this.dtNasc = dtNasc;
        this.endereco = converterUtf8(endereco);
        this.telefone = telefone;        
    }

    private String converterUtf8(String texto) {
        if (texto == null) return null;
        byte[] bytes = texto.getBytes(StandardCharsets.UTF_8);
        return new String(bytes, StandardCharsets.UTF_8);
    }

    public String getNome() { return nome; }
    public String getEndereco() { return endereco; }
    public String getnumCPF() { return numCPF; }
    public Integer gettelefone() { return telefone; }
    public Date getdtNasc() { return dtNasc; }

    @Override
    public String toString() {
        return "\nEvento: " + nome +
               "\nCPF: " + numCPF +
               "\nTelefone: " + telefone +
               "\nData Nasc: " + dtNasc + 
               "\nEndereço: " + endereco + "\n";
    }
}
