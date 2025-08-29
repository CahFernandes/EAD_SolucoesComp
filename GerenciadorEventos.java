import java.util.Date;
import java.util.Calendar;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.text.SimpleDateFormat;

public class GerenciadorEventos {
    private List<Evento> eventos = new ArrayList<>();
    private static final String FILE_NAME = "events.data";
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    public GerenciadorEventos() {
        carregarEventos();
    }

    public void adicionarEvento(Evento e) {
        eventos.add(e);
        salvarEventos();
        System.out.println("Evento cadastrado com sucesso!");
    }

    public void listarEventos() {
        if (eventos.isEmpty()) {
            System.out.println("Nenhum evento cadastrado.");
            return;
        }
        for (Evento e : eventos) {
            System.out.println(e);
        }
    }

    public void buscarPorCategoria(String categoria) {
        boolean encontrado = false;
        for (Evento e : eventos) {
            if (e.getCategoria().equalsIgnoreCase(categoria)) {
                System.out.println(e);
                encontrado = true;
            }
        }
        if (!encontrado) System.out.println("Nenhum evento encontrado nesta categoria.");
    }

    public void notificarEventosProximos() {
        Date hoje = new Date();
        Calendar cal = Calendar.getInstance();
        cal.setTime(hoje);
        cal.add(Calendar.DAY_OF_MONTH, 2); // próximos 2 dias
        Date limite = cal.getTime();

        boolean encontrou = false;
        for (Evento e : eventos) {
            Date agora = e.getData();
            SimpleDateFormat apenasData = new SimpleDateFormat("dd/MM/yyyy");
            String data = apenasData.format(agora);

            // Separar Hora
            SimpleDateFormat apenasHora = new SimpleDateFormat("HH:mm");
            String hora = apenasHora.format(agora);


            if (e.getData().after(hoje) && e.getData().before(limite)) {
                System.out.println("Notificação: O evento " + e.getNome() + 
                                   " acontecerá em breve no endereço: " + e.getEndereco() + 
                                   " no dia " + data + " às " + hora);
                encontrou = true;
            }
        }
        if (!encontrou) System.out.println("Nenhum evento próximo.");
    }

    private void salvarEventos() {
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(FILE_NAME), StandardCharsets.UTF_8))) {
            for (Evento e : eventos) {
                String linha = e.getNome() + ";" + e.getEndereco() + ";" + 
                               e.getDescricao() + ";" + e.getCategoria() + ";" + 
                               sdf.format(e.getData());
                bw.write(linha);
                bw.newLine();
            }
        } catch (IOException ex) {
            System.out.println("Erro ao salvar eventos: " + ex.getMessage());
        }
    }

    // 🔹 Carrega os eventos do arquivo
    private void carregarEventos() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(FILE_NAME), StandardCharsets.UTF_8))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] partes = linha.split(";");
                if (partes.length == 5) {
                    String nome = partes[0];
                    String endereco = partes[1];
                    String descricao = partes[2];
                    String categoria = partes[3];
                    Date data = sdf.parse(partes[4]);

                    eventos.add(new Evento(nome, endereco, descricao, categoria, data));
                }
            }
        } catch (Exception ex) {
            System.out.println("Erro ao carregar eventos: " + ex.getMessage());
        }
    }
}
