package com.example.LiterAlura.model;

public enum Idioma {
    en("[en]", "Ingles"),
    es("[es]", "Español"),
    fr("[fr]", "Frances"),
    pt("[pt]", "Portugues");

    private String iGutendex;
    private String idiomaEspanol;

    Idioma(String idiomaGutendex, String idiomaEspanol){
        this.iGutendex = idiomaGutendex;
        this.idiomaEspanol = idiomaEspanol;

    }

    public static Idioma fromString(String text){
        for (Idioma idioma : Idioma.values()){
            if (idioma.iGutendex.equalsIgnoreCase(text)){
                return idioma;
            }
        }
        throw new IllegalArgumentException("Ningun idioma encontrado: " + text);
    }

    public static Idioma fromEspanol(String text){
        for (Idioma idioma : Idioma.values()){
            if (idioma.idiomaEspanol.equalsIgnoreCase(text)){
                return idioma;
            }
        }
        throw new IllegalArgumentException("Ningun idioma encontrado: " + text);
    }

    public String getiGutendex() {
        return iGutendex;
    }

    public String getIdiomaEspanol() {
        return idiomaEspanol;
    }

}