#version 330 core
in vec2 uv;
out vec4 color;
uniform sampler2D source;
uniform float threshold;
void main(){vec3 rgb=texture(source,uv).rgb;float l=dot(rgb,vec3(0.2126,0.7152,0.0722));color=vec4(rgb*smoothstep(threshold,threshold+0.1,l),1.0);}
