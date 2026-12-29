#version 330 core
in vec2 uv;
out vec4 color;
uniform sampler2D scene;
uniform sampler2D blurredHighlights;
uniform float strength;
void main(){vec4 base=texture(scene,uv);color=vec4(base.rgb+texture(blurredHighlights,uv).rgb*max(strength,0.0),base.a);}
