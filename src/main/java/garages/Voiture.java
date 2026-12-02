
package garages;

import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Représente une voiture qui peut être stationnée dans des garages.
 */
@Getter
@RequiredArgsConstructor
@ToString
public class Voiture {

    @NonNull
    private final String immatriculation;

    @ToString.Exclude
    private final List<Stationnement> myStationnements = new ArrayList<>();

    /**
     * Fait entrer la voiture au garage.
     */
    public void entreAuGarage(Garage g) throws IllegalStateException {

        if (estDansUnGarage()) {
            throw new IllegalStateException("La voiture est déjà dans un garage");
        }

        Stationnement s = new Stationnement(this, g);

        myStationnements.add(s);
    }

    /**
     * Fait sortir la voiture du garage.
     */
    public void sortDuGarage() throws IllegalStateException {

        if (!estDansUnGarage()) {
            throw new IllegalStateException("La voiture n'est pas dans un garage");
        }

        Stationnement dernier = myStationnements.get(myStationnements.size() - 1);

        dernier.terminer();
    }

    /**
     * Retourne les garages visités par la voiture.
     */
    public Set<Garage> garagesVisites() {

        Set<Garage> garages = new LinkedHashSet<>();

        for (Stationnement s : myStationnements) {
            garages.add(s.getGarageVisite());
        }

        return garages;
    }

    /**
     * Vérifie si la voiture est actuellement dans un garage.
     */
    public boolean estDansUnGarage() {

        if (myStationnements.isEmpty()) {
            return false;
        }

        Stationnement dernier = myStationnements.get(myStationnements.size() - 1);

        if (dernier.estEnCours()) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Affiche les stationnements de chaque garage visité.
     */
    public void imprimeStationnements(PrintStream out) {

        for (Garage garage : garagesVisites()) {

            out.println(garage + ":");

            for (Stationnement s : myStationnements) {

                if (s.getGarageVisite().equals(garage)) {
                    out.println("\t" + s);
                }
            }
        }
    }
}
