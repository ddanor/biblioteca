package com.biblioteca.servei;

@Service
public class IsbnService {
    public Llibre buscarDadesExptenes(String isbn) {
        String url = "https://openlibrary.org/api/books?bibkeys=ISBN:" + isbn + "&format=json&jscmd=data";
        RestTemplate restTemplate = new RestTemplate();
        // Aquí parsejaries el JSON retornat i ompliries un objecte Llibre
        return llibreTrobat;
    }
}