package org.example;

import java.util.*;

class Time implements Comparable<Time> {
    String nome;
    String fatec;
    int resolvidos;
    int tempo;

    public Time(String nome, String fatec, int resolvidos, int tempo) {
        this.nome = nome.trim();
        this.fatec = fatec.trim();
        this.resolvidos = resolvidos;
        this.tempo = tempo;
    }

    // desempate: mais resolvidos primeiro, depois menor tempo
    @Override
    public int compareTo(Time outro) {
        if (this.resolvidos != outro.resolvidos) {
            return Integer.compare(outro.resolvidos, this.resolvidos);
        }
        return Integer.compare(this.tempo, outro.tempo);
    }

    // prova de poo
    @Override
    public String toString() {
        return nome + " - " + fatec + " (" + resolvidos + "," + tempo + ")";
    }
}

public class scoreboard {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) return;

        String fatecSede = sc.nextLine().trim();
        String[] vagas = sc.nextLine().trim().split("\\s+");
        int V = Integer.parseInt(vagas[0]);
        int VeS = Integer.parseInt(vagas[1]);
        int NT = Integer.parseInt(sc.nextLine().trim());

        List<Time> todosTimes = new ArrayList<>();

        // ED "|"
        for (int i = 0; i < NT; i++) {
            String linha = sc.nextLine();
            String[] partes = linha.split("\\|");

            String nome = partes[0];
            String fatec = partes[1];
            int resolvidos = Integer.parseInt(partes[2].trim());
            int tempo = Integer.parseInt(partes[3].trim());

            todosTimes.add(new Time(nome, fatec, resolvidos, tempo));
        }

        List<Time> validos = new ArrayList<>();
        List<Time> desclassificados = new ArrayList<>();

        for (Time t : todosTimes) {
            if (t.resolvidos == 0) {
                desclassificados.add(t);
            } else {
                validos.add(t);
            }
        }

        Collections.sort(validos);

        List<Time> classificados = new ArrayList<>();
        Set<String> fatecsComRepresentante = new HashSet<>();
        int vagasSedeRestantes = VeS + 1;

        Iterator<Time> it = validos.iterator();
        while (it.hasNext() && vagasSedeRestantes > 0) {
            Time t = it.next();
            if (t.fatec.equals(fatecSede)) {
                classificados.add(t);
                fatecsComRepresentante.add(t.fatec);
                it.remove();
                vagasSedeRestantes--;
            }
        }

        it = validos.iterator();
        while (it.hasNext()) {
            Time t = it.next();
            if (!fatecsComRepresentante.contains(t.fatec)) {
                classificados.add(t);
                fatecsComRepresentante.add(t.fatec);
                it.remove();
            }
        }

        int vagasLivres = V - classificados.size();
        it = validos.iterator();
        while (it.hasNext() && vagasLivres > 0) {
            classificados.add(it.next());
            it.remove();
            vagasLivres--;
        }

        List<Time> espera = new ArrayList<>(validos);

        classificados.sort(Comparator.comparing((Time t) -> t.nome));
        desclassificados.sort(Comparator.comparing((Time t) -> t.nome));

        System.out.println("Classificados para a Final");
        for (Time t : classificados) {
            System.out.println(t);
        }

        System.out.println();
        System.out.println("Lista de Espera");
        for (Time t : espera) {
            System.out.println(t);
        }

        System.out.println();
        System.out.println("Desclassificados");
        for (Time t : desclassificados) {
            System.out.println(t);
        }

        System.out.println();
        System.out.println("Apuracao concluida!");

        sc.close();
    }
}