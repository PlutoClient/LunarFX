package lunarfx;

import java.util.List;
import java.util.Objects;

/** Immutable indexed triangle mesh in world coordinates. */
public record Mesh(List<Vertex> vertices, List<Integer> indices) {
    public record Vertex(Vec3 position, double u, double v, int color) {
        public Vertex {
            Objects.requireNonNull(position);
            if (!Double.isFinite(u) || !Double.isFinite(v))
                throw new IllegalArgumentException("texture coordinates");
        }
    }

    public Mesh {
        vertices = List.copyOf(vertices);
        indices = List.copyOf(indices);
        if (indices.size() % 3 != 0)
            throw new IllegalArgumentException("triangle indices");
        for (int index : indices)
            if (index < 0 || index >= vertices.size())
                throw new IllegalArgumentException("index out of bounds");
    }

    public int triangleCount() {
        return indices.size() / 3;
    }

    public Mesh translated(Vec3 offset) {
        return new Mesh(vertices.stream().map(v -> new Vertex(
            v.position().add(offset), v.u(), v.v(), v.color())).toList(), indices);
    }
}
