package cs.vsu.ru.gordienko;

import java.io.IOException;
import java.io.PrintWriter;

public class ObjWriter {

    public static void write(Model model, String path) throws IOException {
        try (PrintWriter out = new PrintWriter(path, "UTF-8")) {
            for (String v : model.vertices) out.println("v " + v);
            for (String vt : model.textureVertices) out.println("vt " + vt);
            for (String vn : model.normals) out.println("vn " + vn);
            for (int[][] polygon : model.polygons) {
                StringBuilder sb = new StringBuilder("f");
                for (int[] c : polygon) {
                    sb.append(' ').append(c[0]);
                    if (c[1] != 0 || c[2] != 0) {
                        sb.append('/');
                        if (c[1] != 0) sb.append(c[1]);
                        if (c[2] != 0) sb.append('/').append(c[2]);
                    }
                }
                out.println(sb);
            }
        }
    }
}

