class Caderno {
    String corCapa;
    int numeroFolhas;
    String tamanho;
    String marca;

    Caderno(String corCapa, int numeroFolhas, String tamanho, String marca) {
        this.corCapa = corCapa;
        this.numeroFolhas = numeroFolhas;
        this.tamanho = tamanho;
        this.marca = marca;
    }

    void abrir() { System.out.println("O caderno foi aberto."); }
    void escrever() { System.out.println("Escrevendo no caderno..."); }
    void rasgarFolha() { System.out.println("Uma folha foi rasgada."); }
}

class Videogame {
    String marca;
    String modelo;
    int armazenamento;
    String cor;

    Videogame(String marca, String modelo, int armazenamento, String cor) {
        this.marca = marca;
        this.modelo = modelo;
        this.armazenamento = armazenamento;
        this.cor = cor;
    }

    void ligar() { System.out.println("Videogame ligado."); }
    void executarJogo() { System.out.println("Iniciando o jogo..."); }
    void desligar() { System.out.println("Videogame desligado."); }
}

class FoneDeOuvido {
    String tipo;
    String cor;
    String marca;
    String conexao;

    FoneDeOuvido(String tipo, String cor, String marca, String conexao) {
        this.tipo = tipo;
        this.cor = cor;
        this.marca = marca;
        this.conexao = conexao;
    }

    void tocarMusica() { System.out.println("Reproduzindo música..."); }
    void pausar() { System.out.println("Música pausada."); }
    void aumentarVolume() { System.out.println("Volume aumentado."); }
}

class Gabinete {
    String tamanho;
    String cor;
    String material;
    int ventoinhas;

    Gabinete(String tamanho, String cor, String material, int ventoinhas) {
        this.tamanho = tamanho;
        this.cor = cor;
        this.material = material;
        this.ventoinhas = ventoinhas;
    }

    void ligarLed() { System.out.println("LEDs do gabinete ligados."); }
    void resfriar() { System.out.println("Resfriando os componentes."); }
}

class Mouse {
    String tipo;
    String cor;
    int dpi;
    String marca;

    Mouse(String tipo, String cor, int dpi, String marca) {
        this.tipo = tipo;
        this.cor = cor;
        this.dpi = dpi;
        this.marca = marca;
    }

    void clicar() { System.out.println("Mouse clicado."); }
    void mover() { System.out.println("Cursor movido."); }
}

class Carregador {
    int potencia;
    String tipoCabo;
    int voltagem;
    String marca;

    Carregador(int potencia, String tipoCabo, int voltagem, String marca) {
        this.potencia = potencia;
        this.tipoCabo = tipoCabo;
        this.voltagem = voltagem;
        this.marca = marca;
    }

    void carregar() { System.out.println("Carregando dispositivo..."); }
    void desconectar() { System.out.println("Carregador desconectado."); }
}

class Camisa {
    String cor;
    String tamanho;
    String tecido;
    String marca;

    Camisa(String cor, String tamanho, String tecido, String marca) {
        this.cor = cor;
        this.tamanho = tamanho;
        this.tecido = tecido;
        this.marca = marca;
    }

    void vestir() { System.out.println("Camisa vestida."); }
    void lavar() { System.out.println("Camisa lavada."); }
}

class Chinelo {
    String cor;
    int numero;
    String material;
    String marca;

    Chinelo(String cor, int numero, String material, String marca) {
        this.cor = cor;
        this.numero = numero;
        this.material = material;
        this.marca = marca;
    }

    void calcar() { System.out.println("Chinelo calçado."); }
    void tirar() { System.out.println("Chinelo tirado."); }
}

class Toalha {
    String cor;
    String tamanho;
    String material;
    String espessura;

    Toalha(String cor, String tamanho, String material, String espessura) {
        this.cor = cor;
        this.tamanho = tamanho;
        this.material = material;
        this.espessura = espessura;
    }

    void enxugar() { System.out.println("Usando a toalha para se enxugar."); }
    void lavar() { System.out.println("Toalha lavada."); }
}

class Copo {
    String material;
    String cor;
    int capacidade;
    String formato;

    Copo(String material, String cor, int capacidade, String formato) {
        this.material = material;
        this.cor = cor;
        this.capacidade = capacidade;
        this.formato = formato;
    }

    void encher() { System.out.println("Copo cheio."); }
    void esvaziar() { System.out.println("Copo esvaziado."); }
}

public class Main {
    public static void main(String[] args) {

        Caderno caderno = new Caderno("Azul", 200, "A4", "Tilibra");
        Videogame videogame = new Videogame("Sony", "PS5", 1000, "Branco");
        FoneDeOuvido fone = new FoneDeOuvido("Headset", "Preto", "HyperX", "Bluetooth");
        Gabinete gabinete = new Gabinete("ATX", "Preto", "Aço", 3);
        Mouse mouse = new Mouse("Sem fio", "Preto", 1600, "Logitech");
        Carregador carregador = new Carregador(30, "USB-C", 220, "Samsung");
        Camisa camisa = new Camisa("Branca", "M", "Algodão", "Hering");
        Chinelo chinelo = new Chinelo("Azul", 42, "Borracha", "Havaianas");
        Toalha toalha = new Toalha("Branca", "Grande", "Algodão", "Grossa");
        Copo copo = new Copo("Vidro", "Transparente", 300, "Cilíndrico");

        caderno.abrir();
        videogame.ligar();
        fone.tocarMusica();
        gabinete.ligarLed();
        mouse.clicar();
        carregador.carregar();
        camisa.vestir();
        chinelo.calcar();
        toalha.enxugar();
        copo.encher();
    }
}
