package com.origami.sgm.entities.view;

import java.util.Arrays;

public class PlatformFile {

    private String path;
    private String name;
    private Integer size;
    private byte[] bytes;

    public PlatformFile() {
    }

    public PlatformFile(String path, String name, Integer size) {
        this.path = path;
        this.name = name;
        this.size = size;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getSize() {
        return size;
    }

    public void setSize(Integer size) {
        this.size = size;
    }

    public byte[] getBytes() {
        return bytes;
    }

    public void setBytes(byte[] bytes) {
        this.bytes = bytes;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    @Override
    public String toString() {
        return "PlatformFile{" +
                "path='" + path + '\'' +
                ", name='" + name + '\'' +
                ", size=" + size +
                ", bytes=" + (bytes == null? 0 : bytes.length) +
                '}';
    }
}
