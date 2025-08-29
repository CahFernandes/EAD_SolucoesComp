import java.util.Date;
import java.nio.charset.StandardCharsets;

public class Evento {
    private String nome;
    private String endereco;
    private String descricao;
    private String categoria;
    private Date data;

    public Evento(String nome, String endereco, String descricao, String categoria, Date data) {
        this.nome = converterUtf8(nome);
        this.endereco = converterUtf8(endereco);
        this.descricao = converterUtf8(descricao);
        this.categoria = converterUtf8(categoria);
        this.data = data;
    }

    private String converterUtf8(String texto) {
        if (texto == null) return null;
        byte[] bytes = texto.getBytes(StandardCharsets.UTF_8);
        return new String(bytes, StandardCharsets.UTF_8);
    }

    public String getNome() { return nome; }
    public String getEndereco() { return endereco; }
    public String getDescricao() { return descricao; }
    public String getCategoria() { return categoria; }
    public Date getData() { return data; }

    @Override
    public String toString() {
        return "\nEvento: " + nome +
               "\nEndereço: " + endereco +
               "\nDescrição: " + descricao +
               "\nCategoria: " + categoria +
               "\nData: " + data + "\n";
    }
}
