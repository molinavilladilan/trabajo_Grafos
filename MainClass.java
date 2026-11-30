public class MainClass {

    public static void main(String[] args) {

        // CASO 1: GRAFO NO DIRIGIDO SIN ETIQUETAS
        System.out.println("CASO 1: CONEXIONES ENTRE CIUDADES");

        Grafo_LA<String> ciudades = new Grafo_LA<>(false);

        Nodo<String> cali = new Nodo<>(0, "Cali");
        Nodo<String> medellin = new Nodo<>(1, "Medellin");
        Nodo<String> bogota = new Nodo<>(2, "Bogota");
        Nodo<String> ibague = new Nodo<>(3, "Ibague");
        Nodo<String> popayan = new Nodo<>(4, "Popayan");
        Nodo<String> pereira = new Nodo<>(5, "Pereira");

        ciudades.agregarNodo(cali);
        ciudades.agregarNodo(medellin);
        ciudades.agregarNodo(bogota);
        ciudades.agregarNodo(ibague);
        ciudades.agregarNodo(popayan);
        ciudades.agregarNodo(pereira);

        ciudades.agregarArista(cali, medellin);
        ciudades.agregarArista(cali, bogota);
        ciudades.agregarArista(cali, ibague);
        ciudades.agregarArista(cali, popayan);
        ciudades.agregarArista(cali, pereira);

        ciudades.mostrarGrafo();


        // CASO 2: GRAFO DIRIGIDO SIN ETIQUETAS
        System.out.println("\nCASO 2: RED SOCIAL INSTAGRAM");

        Grafo_LA<String> instagram = new Grafo_LA<>(true);

        Nodo<String> dilan = new Nodo<>(0, "Dilan");
        Nodo<String> niyereth = new Nodo<>(1, "Niyereth");
        Nodo<String> juanda = new Nodo<>(2, "Juanda");
        Nodo<String> nba = new Nodo<>(3, "NBA");
        Nodo<String> rockstar = new Nodo<>(4, "Rockstar Games");

        instagram.agregarNodo(dilan);
        instagram.agregarNodo(niyereth);
        instagram.agregarNodo(juanda);
        instagram.agregarNodo(nba);
        instagram.agregarNodo(rockstar);

        instagram.agregarArista(dilan, nba);
        instagram.agregarArista(dilan, rockstar);
        instagram.agregarArista(dilan, niyereth);
        instagram.agregarArista(dilan, juanda);
        instagram.agregarArista(niyereth, dilan);
        instagram.agregarArista(juanda, dilan);

        instagram.mostrarGrafo();


        // CASO 3: GRAFO DIRIGIDO CON ETIQUETAS
        System.out.println("\nCASO 3: RUTAS DE ENVIO Y PRECIOS");

        Grafo_LA<String> envios = new Grafo_LA<>(true);

        Nodo<String> cali2 = new Nodo<>(0, "Cali");
        Nodo<String> medellin2 = new Nodo<>(1, "Medellin");
        Nodo<String> bogota2 = new Nodo<>(2, "Bogota");
        Nodo<String> ibague2 = new Nodo<>(3, "Ibague");
        Nodo<String> popayan2 = new Nodo<>(4, "Popayan");
        Nodo<String> pereira2 = new Nodo<>(5, "Pereira");

        envios.agregarNodo(cali2);
        envios.agregarNodo(medellin2);
        envios.agregarNodo(bogota2);
        envios.agregarNodo(ibague2);
        envios.agregarNodo(popayan2);
        envios.agregarNodo(pereira2);

        envios.agregarArista(cali2, medellin2, 7000);
        envios.agregarArista(bogota2, cali2, 5000);
        envios.agregarArista(bogota2, medellin2, 7000);
        envios.agregarArista(medellin2, bogota2, 7000);
        envios.agregarArista(cali2, ibague2, 12000);
        envios.agregarArista(ibague2, pereira2, 38000);
        envios.agregarArista(cali2, popayan2, 8000);
        envios.agregarArista(cali2, pereira2, 8000);

        envios.mostrarGrafo();
    }
}