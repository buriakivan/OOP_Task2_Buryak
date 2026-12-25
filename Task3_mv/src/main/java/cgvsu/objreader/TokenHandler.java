package cgvsu.objreader;

import java.util.ArrayList;

public interface TokenHandler {
    String token();
    void handle(ArrayList<String> words, int lineInd, ObjReader.ReadContext ctx);
}