package test;

import cs.vsu.ru.gordienko.Model;
import cs.vsu.ru.gordienko.VertexRemover;
import org.junit.Test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import static org.junit.Assert.*;

public class VertexRemoverTest {

    private Model createTestModel() {
        Model model = new Model();
        model.vertices.add("v1");
        model.vertices.add("v2");
        model.vertices.add("v3");
        model.vertices.add("v4");

        int[][] polygon1 = {{1, 0, 0}, {2, 0, 0}, {3, 0, 0}};
        int[][] polygon2 = {{2, 0, 0}, {3, 0, 0}, {4, 0, 0}};

        model.polygons.add(polygon1);
        model.polygons.add(polygon2);
        return model;
    }

    @Test
    public void testRemoveUsedVertex() {
        Model model = createTestModel();
        Set<Integer> toDelete = new HashSet<>(Arrays.asList(1));
        VertexRemover.remove(model, toDelete);
        assertEquals(3, model.vertices.size());
        assertEquals(1, model.polygons.size());
    }

    @Test
    public void testRemoveUnusedVertex() {
        Model model = createTestModel();
        model.vertices.add("v5");
        Set<Integer> toDelete = new HashSet<>(Arrays.asList(5));
        VertexRemover.remove(model, toDelete);
        assertEquals(4, model.vertices.size());
        assertEquals(2, model.polygons.size());
    }

    @Test
    public void testRemoveAllVertices() {
        Model model = createTestModel();
        Set<Integer> toDelete = new HashSet<>(Arrays.asList(1, 2, 3, 4));
        VertexRemover.remove(model, toDelete);
        assertEquals(0, model.vertices.size());
        assertEquals(0, model.polygons.size());
    }

    @Test
    public void testRemoveNonExistentVertex() {
        Model model = createTestModel();
        Set<Integer> toDelete = new HashSet<>(Arrays.asList(99));
        VertexRemover.remove(model, toDelete);
        assertEquals(4, model.vertices.size());
        assertEquals(2, model.polygons.size());
    }
}