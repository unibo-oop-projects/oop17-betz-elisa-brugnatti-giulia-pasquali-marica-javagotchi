package javagotchi.model.minigame;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang3.Pair;

/**
 * 
 * @author marica
 *
 */
public class GameTableImpl implements GameTable {

    private static final int ROW = 5;
    private static final int COL = 4;
    private final List<Pair<Integer, Integer>> coords = new ArrayList<>();

    @Override
    public final Pair<Integer, Integer> getDimensionGame() {
        return Pair.of(ROW, COL);
    }

    @Override
    public final List<Pair<Integer, Integer>> getCoords() {
        return this.coords;
    }

    @Override
    public final void add(final Pair<Integer, Integer> p) {
        this.coords.add(p);
    }

    @Override
    public final List<Pair<Integer, Integer>> move() {
        for (int i = 0; i < this.coords.size(); i++) {
            int riga = this.coords.get(i).left;
            final int colonna = this.coords.get(i).right;
            riga++;
            this.coords.remove(i);
            this.coords.add(i, Pair.of(riga >= ROW ? 0 : riga, colonna));
        }
        return this.coords;
    }

    @Override
    public final int getInitialRow() {
        return ROW - 2;
    }

    @Override
    public final boolean isValStart(final int rowStart) {
        return rowStart == this.getInitialRow();
    }

}
