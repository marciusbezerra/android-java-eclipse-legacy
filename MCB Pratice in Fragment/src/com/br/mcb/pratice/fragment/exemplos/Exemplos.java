package com.br.mcb.pratice.fragment.exemplos;

import java.util.ArrayList;
import java.util.List;

public class Exemplos {
	
	public final static String HOME = "Home";
	public final static String BLUETOOTH = "Bluetooth";
	public final static String FILMES_RSS = "Filmes_Rss";
	public final static String EXEMPLO_ID = "Exemplo_Id";
	public final static String FLICKR_XML = "Flickr_Xml";
	public final static String MAKE_EXCEL = "Make_Excel"; 

    public static class Exemplo {

        public String id;
        public String title;

        public Exemplo(String id, String title) {
            this.id = id;
            this.title = title;
        }

        @Override
        public String toString() {
            return title;
        }
    }

    public static List<Exemplo> ListaExemplos = new ArrayList<Exemplo>();

    static {
        addItem(new Exemplo(HOME, "Início"));
        addItem(new Exemplo(BLUETOOTH, "Técnicas de Bluetooth"));
        addItem(new Exemplo(FILMES_RSS, "Filmes (RSS)"));
        addItem(new Exemplo(FLICKR_XML, "Flickr (WebService XML)"));
        addItem(new Exemplo(MAKE_EXCEL, "Excel (JExcel API)"));
    }
    
    private static void addItem(Exemplo exemplo) {
        ListaExemplos.add(exemplo);
    }
}
