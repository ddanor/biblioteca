// defineix la classe llibre, spring el farà servir per crear la bd
package com.biblioteca.model;

@Entity
public class Llibre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String isbn;
    private String titol;
    private String autor;
    private String imatgeUrl;
    private String ubicacio;
    private String propietari;

}
