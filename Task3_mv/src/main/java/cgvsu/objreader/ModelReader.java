package cgvsu.objreader;

import cgvsu.model.Model;

public interface ModelReader {
    Model readFromFile(String path);
    Model read(String content);
}