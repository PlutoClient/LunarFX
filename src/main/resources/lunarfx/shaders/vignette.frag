#version 330 core
in vec2 uv;
out vec4 color;
uniform sampler2D source;
uniform float strength;
uniform float aspect;
uniform float radius;
uniform float softness;
void main() {
    vec2 p = uv - vec2(0.5);
    p.x *= max(aspect, 0.001);
    float d = length(p);
    float edge = smoothstep(radius, radius + max(softness, 0.001), d);
    vec4 base = texture(source, uv);
    color = vec4(base.rgb * (1.0 - edge * clamp(strength, 0.0, 1.0)), base.a);
}
