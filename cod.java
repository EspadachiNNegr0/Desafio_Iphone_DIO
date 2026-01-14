public class IPhone implements ReprodutorMusical, AparelhoTelefonico, NavegadorInternet {

    // Métodos de ReprodutorMusical
    public void tocar() {
        System.out.println("Reproduzindo música...");
    }
    public void pausar() {
        System.out.println("Música pausada.");
    }
    public void selecionarMusica(String musica) {
        System.out.println("Música selecionada: " + musica);
    }

    // Métodos de AparelhoTelefonico
    public void ligar(String numero) {
        System.out.println("Ligando para: " + numero);
    }
    public void atender() {
        System.out.println("Atendendo chamada.");
    }
    public void iniciarCorreioVoz() {
        System.out.println("Iniciando correio de voz.");
    }

    // Métodos de NavegadorInternet
    public void exibirPagina(String url) {
        System.out.println("Exibindo página: " + url);
    }
    public void adicionarNovaAba() {
        System.out.println("Nova aba adicionada.");
    }
    public void atualizarPagina() {
        System.out.println("Página atualizada.");
    }

    // Teste rápido
    public static void main(String[] args) {
        IPhone meuIphone = new IPhone();
        
        System.out.println("--- Testando iPhone ---");
        meuIphone.selecionarMusica("Beat It - Michael Jackson");
        meuIphone.ligar("11999999999");
        meuIphone.exibirPagina("www.google.com");
    }
}

public interface ReprodutorMusical {
    void tocar();
    void pausar();
    void selecionarMusica(String musica);
}
public interface AparelhoTelefonico {
    void ligar(String numero);
    void atender();
    void iniciarCorreioVoz();
}
public interface NavegadorInternet {
    void exibirPagina(String url);
    void adicionarNovaAba();
    void atualizarPagina();
}
