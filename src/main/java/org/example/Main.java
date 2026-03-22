package org.example;

import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Midia> listaMidias = new ArrayList<>();
        int opcao;

        do {
            String menu = "Menu de Mídias\n"
                    + "1 - Cadastrar uma mídia\n"
                    + "2 - Listar todas as mídias\n"
                    + "3 - Buscar mídia por título\n"
                    + "4 - Reproduzir uma mídia\n"
                    + "5 - Sair";

            String entrada = JOptionPane.showInputDialog(menu);

            if (entrada == null) {
                break;
            }

            opcao = Integer.parseInt(entrada);

            switch (opcao) {
                case 1:
                    cadastrarMidia(listaMidias);
                    break;

                case 2:
                    listarMidias(listaMidias);
                    break;

                case 3:
                    buscarMidia(listaMidias);
                    break;

                case 4:
                    reproduzirMidia(listaMidias);
                    break;

                case 5:
                    JOptionPane.showMessageDialog(null, "Programa encerrado.");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida.");
            }

        } while (opcao != 5);
    }

    public static void cadastrarMidia(List<Midia> listaMidias) {
        String tipoStr = JOptionPane.showInputDialog(
                "Escolha o tipo de mídia:\n1 - Música\n2 - Vídeo\n3 - Podcast");

        if (tipoStr == null) {
            return;
        }

        int tipo = Integer.parseInt(tipoStr);

        String titulo = JOptionPane.showInputDialog("Digite o título:");
        if (titulo == null) return;

        int ano = Integer.parseInt(JOptionPane.showInputDialog("Digite o ano:"));

        switch (tipo) {
            case 1:
                String artista = JOptionPane.showInputDialog("Digite o artista:");
                if (artista == null) return;

                String album = JOptionPane.showInputDialog("Digite o álbum:");
                if (album == null) return;

                listaMidias.add(new Musica(titulo, ano, artista, album));
                JOptionPane.showMessageDialog(null, "Música cadastrada com sucesso.");
                break;

            case 2:
                String diretor = JOptionPane.showInputDialog("Digite o diretor:");
                if (diretor == null) return;

                int duracao = Integer.parseInt(JOptionPane.showInputDialog("Digite a duração em minutos:"));

                listaMidias.add(new Video(titulo, ano, diretor, duracao));
                JOptionPane.showMessageDialog(null, "Vídeo cadastrado com sucesso.");
                break;

            case 3:
                String anfitriao = JOptionPane.showInputDialog("Digite o anfitrião:");
                if (anfitriao == null) return;

                int episodio = Integer.parseInt(JOptionPane.showInputDialog("Digite o número do episódio:"));

                listaMidias.add(new Podcast(titulo, ano, anfitriao, episodio));
                JOptionPane.showMessageDialog(null, "Podcast cadastrado com sucesso.");
                break;

            default:
                JOptionPane.showMessageDialog(null, "Tipo inválido.");
        }
    }

    public static void listarMidias(List<Midia> listaMidias) {
        if (listaMidias.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhuma mídia cadastrada.");
            return;
        }

        StringBuilder sb = new StringBuilder("Lista de mídias cadastradas:\n\n");

        for (Midia midia : listaMidias) {
            sb.append(midia.exibirDetalhes()).append("\n\n");
        }

        JOptionPane.showMessageDialog(null, sb.toString());
    }

    public static void buscarMidia(List<Midia> listaMidias) {
        String tituloBusca = JOptionPane.showInputDialog("Digite o título da mídia:");
        if (tituloBusca == null) return;

        for (Midia midia : listaMidias) {
            if (midia.getTitulo().equalsIgnoreCase(tituloBusca)) {
                JOptionPane.showMessageDialog(null, midia.exibirDetalhes());
                return;
            }
        }

        JOptionPane.showMessageDialog(null, "Mídia não encontrada.");
    }

    public static void reproduzirMidia(List<Midia> listaMidias) {
        String tituloBusca = JOptionPane.showInputDialog("Digite o título da mídia para reproduzir:");
        if (tituloBusca == null) return;

        for (Midia midia : listaMidias) {
            if (midia.getTitulo().equalsIgnoreCase(tituloBusca)) {
                JOptionPane.showMessageDialog(null, midia.reproduzir());
                return;
            }
        }

        JOptionPane.showMessageDialog(null, "Mídia não encontrada.");
    }
}