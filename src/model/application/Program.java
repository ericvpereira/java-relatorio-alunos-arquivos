package model.application;

import model.entities.Aluno;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Program {
    public static void main(String[] args) {

        List <Aluno> alunos = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("c:\\temp\\dados-alunos.csv"))) {
            String line;;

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
        System.out.println("====LISTA DE ALUNOS====");

        Collections.sort(alunos);

        for (Aluno aluno : alunos) {
            System.out.printf("Nome: %s | Nota: %.2f%n", aluno.getNome(), aluno.getNota());
        }

    }
}
