package Programa;

import Dominio.Filme;

public class filmeTest {
    public static void main(String[] args) {
        Filme[] filmes = new Filme[3];

        filmes[0] = new Filme("Homem aranha", "Ação");
        filmes[1] = new Filme("Patati-Patata", "Comédia");
        filmes[2] = new Filme("Creed", "Ação");

        for(Filme f : filmes){
            System.out.println("\nnome: " + f.getNome() + ", Gênero: " + f.getGenero() + ".");
        }
    }
}
