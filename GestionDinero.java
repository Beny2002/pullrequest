public class GestionDinero {

    public static void gastarDinero(Personaje p, int cantidad) {

        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser positiva.");
            return;
        }

        if (p.getDinero() < cantidad) {
            System.out.println(p.getNom() + " no tiene suficiente dinero para gastar " + cantidad + "$.");
        } else {
            p.setDinero(p.getDinero() - cantidad);
            System.out.println(p.getNom() + " gasta " + cantidad + "$ en ropa nueva.");
        }
    }
}
