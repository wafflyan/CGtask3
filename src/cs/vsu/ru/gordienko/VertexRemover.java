package cs.vsu.ru.gordienko;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class VertexRemover {

    public static void remove(Model model, Set<Integer> toDelete) {
        List<int[][]> kept = new ArrayList<>();
        for (int[][] polygon : model.polygons) {
            boolean bad = false;
            for (int[] corner : polygon) {
                if (toDelete.contains(corner[0])) bad = true;
            }
            if (!bad) kept.add(polygon);
        }
        model.polygons = kept;

        int[] newNumber = new int[model.vertices.size() + 1];
        List<String> newVertices = new ArrayList<>();
        for (int old = 1; old <= model.vertices.size(); old++) {
            if (!toDelete.contains(old)) {
                newVertices.add(model.vertices.get(old - 1));
                newNumber[old] = newVertices.size();
            }
        }
        model.vertices = newVertices;

        for (int[][] polygon : model.polygons) {
            for (int[] corner : polygon) {
                corner[0] = newNumber[corner[0]];
            }
        }
    }
}
