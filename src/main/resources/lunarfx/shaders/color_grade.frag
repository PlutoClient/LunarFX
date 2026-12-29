#version 330 core
in vec2 uv;
out vec4 color;
uniform sampler2D source;
uniform float exposure;
uniform float saturation;
uniform float contrast;
void main() {
    vec4 base = texture(source, uv);
    vec3 rgb = base.rgb * exp2(clamp(exposure, -8.0, 8.0));
    float luminance = dot(rgb, vec3(0.2126, 0.7152, 0.0722));
    rgb = mix(vec3(luminance), rgb, max(saturation, 0.0));
    rgb = (rgb - 0.5) * max(contrast, 0.0) + 0.5;
    color = vec4(max(rgb, vec3(0.0)), base.a);
}
