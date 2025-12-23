package model.application;

import model.entities.Aluno;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Program {
    public static void main(String[] args) {

        List <Aluno> alunos = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("c:\\temp\\dados-alunos.csv"))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] values = line.split(";");

                String nome = values[0];
                double nota = Double.parseDouble(values[1]);

                Aluno aluno = new Aluno(nome, nota);
                alunos.add(aluno);

            }
        }
        catch (IOException e) {
            System.out.println("Erro ao ler arquivo");
        }
        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno encontrado");
            return;
        }

        double soma = 0.0;
        double maior = alunos.get(0).getNota();
        double menor = alunos.get(0).getNota();

        for (Aluno a : alunos) {
            soma += a.getNota();
            if (a.getNota() > maior) {
                maior = a.getNota();
            }
            if (a.getNota() < menor) {
                menor = a.getNota();
            }
        }

        double media = soma / alunos.size();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("c:\\temp\\relatorio.txt"))) {
            bw.write("RELATÓRIO DA TURMA");
            bw.newLine();
            bw.write("=================");
            bw.newLine();
            bw.newLine();

            bw.write("Quantidade de alunos: " + alunos.size());
            bw.newLine();
            bw.write(String.format("Média da turma: %.2f", media));
            bw.newLine();
            bw.write(String.format("Maior nota %.2f", maior));
            bw.newLine();
            bw.write(String.format("Menor nota: %.2f", menor));
            bw.newLine();

            System.out.println("Relatório gerado com sucesso!");

        }
        catch (IOException e) {
            System.out.println("Erro ao criar relatorio");
        }

    }
}
