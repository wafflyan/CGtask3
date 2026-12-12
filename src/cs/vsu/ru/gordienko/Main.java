package cs.vsu.ru.gordienko;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(System.in);

        System.out.print("Путь к входному .obj: ");
        Model model = ObjReader.read(in.nextLine().trim());
        System.out.println("Вершин: " + model.vertices.size() + ", полигонов: " + model.polygons.size());

        System.out.print("Номера вершин для удаления");
        Set<Integer> toDelete = new HashSet<>();
        for (String s : in.nextLine().trim().split("\\s+")) {
            if (s.isEmpty()) continue;
            int n = Integer.parseInt(s);
            if (n < 1 || n > model.vertices.size()) {
                System.out.println("Вершины " + n + " нет");
            } else {
                toDelete.add(n);
            }
        }

        VertexRemover.remove(model, toDelete);
        System.out.println("Осталось вершин: " + model.vertices.size() + ", полигонов: " + model.polygons.size());

        System.out.print("Путь к выходному .obj: ");
        ObjWriter.write(model, in.nextLine().trim());
        System.out.println("Готово");
    }
}
