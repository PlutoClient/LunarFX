package lunarfx;

import java.util.ArrayList;

public final class MeshFactory {
    private MeshFactory() {}

    /** Builds a textured annulus in the XZ plane with upward winding. */
    public static Mesh annulus(double inner, double outer, int segments, int color) {
        if (!Double.isFinite(inner) || !Double.isFinite(outer)
            || inner < 0 || outer <= inner || segments < 3 || segments > 4096)
            throw new IllegalArgumentException("annulus");
        var vertices = new ArrayList<Mesh.Vertex>();
        var indices = new ArrayList<Integer>();
        for (int i = 0; i <= segments; i++) {
            double u = i / (double)segments;
            double a = i == segments ? 0 : u * Math.PI * 2;
            double x = Math.cos(a);
            double z = Math.sin(a);
            vertices.add(new Mesh.Vertex(new Vec3(x*inner,0,z*inner),u,0,color));
            vertices.add(new Mesh.Vertex(new Vec3(x*outer,0,z*outer),u,1,color));
            if (i < segments) {
                int k = i*2;
                indices.add(k);
                indices.add(k+2);
                indices.add(k+1);
                indices.add(k+1);
                indices.add(k+2);
                indices.add(k+3);
            }
        }
        return new Mesh(vertices, indices);
    }
}
