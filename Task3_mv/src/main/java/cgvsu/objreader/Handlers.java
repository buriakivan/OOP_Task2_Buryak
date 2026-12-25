package cgvsu.objreader;

import cgvsu.model.Polygon;

import java.util.ArrayList;

public class Handlers {
    // пустой контейнер — нужен, чтобы файл был public
}

class VertexHandler implements TokenHandler {
    @Override
    public String token() { return "v"; }

    @Override
    public void handle(ArrayList<String> words, int lineInd, ObjReader.ReadContext ctx) {
        ctx.model.vertices.add(ObjReader.parseVertex(words, lineInd));
    }
}

class TextureVertexHandler implements TokenHandler {
    @Override
    public String token() { return "vt"; }

    @Override
    public void handle(ArrayList<String> words, int lineInd, ObjReader.ReadContext ctx) {
        ctx.model.textureVertices.add(ObjReader.parseTextureVertex(words, lineInd));
    }
}

class NormalHandler implements TokenHandler {
    @Override
    public String token() { return "vn"; }

    @Override
    public void handle(ArrayList<String> words, int lineInd, ObjReader.ReadContext ctx) {
        ctx.model.normals.add(ObjReader.parseNormal(words, lineInd));
    }
}

class FaceHandler implements TokenHandler {
    @Override
    public String token() { return "f"; }

    @Override
    public void handle(ArrayList<String> words, int lineInd, ObjReader.ReadContext ctx) {
        Polygon p = ObjReader.parseFace(words, lineInd,
                ctx.model.vertices.size(),
                ctx.model.textureVertices.size(),
                ctx.model.normals.size());
        ctx.model.polygons.add(p);
        ctx.polygonLines.add(lineInd);
    }
}