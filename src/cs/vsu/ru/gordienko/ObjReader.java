package cs.vsu.ru.gordienko;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class ObjReader {

    public static Model read(String path) throws IOException {
        return parse(Files.readAllLines(Paths.get(path)));
    }

    public static Model parse(List<String> lines) {
        Model model = new Model();
        for (String line : lines) {
            line = line.trim();
            if (line.startsWith("v ")) {
                model.vertices.add(line.substring(2).trim());
            } else if (line.startsWith("vt ")) {
                model.textureVertices.add(line.substring(3).trim());
            } else if (line.startsWith("vn ")) {
                model.normals.add(line.substring(3).trim());
            } else if (line.startsWith("f ")) {
                String[] words = line.substring(2).trim().split("\\s+");
                int[][] polygon = new int[words.length][3];
                for (int i = 0; i < words.length; i++) {
                    String[] p = words[i].split("/", -1); // "1", "1/2", "1/2/3", "1//3"
                    polygon[i][0] = index(p[0], model.vertices.size());
                    if (p.length > 1) polygon[i][1] = index(p[1], model.textureVertices.size());
                    if (p.length > 2) polygon[i][2] = index(p[2], model.normals.size());
                }
                model.polygons.add(polygon);
            }
        }
        return model;
    }

    private static int index(String s, int count) {
        if (s.isEmpty()) return 0;
        int n = Integer.parseInt(s);
        return n < 0 ? count + n + 1 : n;
    }
}

