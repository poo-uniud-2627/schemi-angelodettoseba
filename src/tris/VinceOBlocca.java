// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import griglia.Griglia;
import java.util.ArrayList;
import java.util.List;

/**
 * Il computer che vince se può, altrimenti blocca. Fra le mosse valide sceglie,
 * in quest'ordine: 1. una mossa che vince la partita; 2. se non c'è, una mossa
 * che vince un tris piccolo; 3. se non c'è, una mossa che blocca: una casella
 * dove l'avversario, se ci giocasse lui, vincerebbe quel tris piccolo; 4. se
 * non c'è, una mossa valida qualunque. Se a un passo le mosse buone sono più di
 * una, ne sceglie una qualunque.
 */
public class VinceOBlocca implements Giocatore {

    @Override
    public Mossa scegli(UltimateTris partita) {
        Segno attuale = partita.getTurno();
        Segno altro = attuale.altro();
        List<Mossa> valide = mosseValide(partita);

        for (Mossa m : valide) {
            if (vince(partita, m, attuale)) {
                return m;
            }
        }

        for (Mossa m : valide) {
            if (vinceTrisPiccolo(partita, m, attuale)) {
                return m;
            }
        }

        for (Mossa m : valide) {
            if (vinceTrisPiccolo(partita, m, altro)) {
                return m;
            }
        }

        return valide.get(0);
    }

    private List<Mossa> mosseValide(UltimateTris partita) {
        List<Mossa> valide = new ArrayList<>();
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (partita.isValida(rg, cg, r, c)) {
                            valide.add(new Mossa(rg, cg, r, c));
                        }
                    }
                }
            }
        }
        return valide;
    }

    private boolean vinceTrisPiccolo(UltimateTris partita, Mossa m, Segno segno) {
        Griglia<Segno> g = new Griglia<>(3, 3);
        int rg = m.rigaGrande();
        int cg = m.colonnaGrande();
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Segno s = partita.get(rg, cg, r, c);
                if (s != null) {
                    g.metti(r, c, s);
                }
            }
        }
        g.metti(m.riga(), m.colonna(), segno);
        return g.tris() == segno;
    }

    private boolean vince(UltimateTris partita, Mossa m, Segno s) {
        if (!vinceTrisPiccolo(partita, m, s)) {
            return false;
        }
        Griglia<Segno> vincitori = new Griglia<>(3, 3);
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                Segno w = partita.getVincitore(rg, cg);
                if (w != null) {
                    vincitori.metti(rg, cg, w);
                }
            }
        }
        vincitori.metti(m.rigaGrande(), m.colonnaGrande(), s);
        return vincitori.tris() == s;
    }

}
