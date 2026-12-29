#version 330 core
in vec2 uv;
out vec4 color;
uniform sampler2D source;
uniform vec2 texelDirection;
void main(){
 color=texture(source,uv)*0.227027;
 color+=(texture(source,uv+texelDirection*1.384615)+texture(source,uv-texelDirection*1.384615))*0.316216;
 color+=(texture(source,uv+texelDirection*3.230769)+texture(source,uv-texelDirection*3.230769))*0.070270;
}
