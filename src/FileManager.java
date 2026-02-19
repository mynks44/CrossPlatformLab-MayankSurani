/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author suran
 */
public class FileManager {

    private String fileName;
    private int fileCount;

    public FileManager(String fileName) {
        this.fileName = fileName;
        this.fileCount = 0;
    }

    public void addFile() {
        fileCount++;
    }

    public int getFileCount() {
        return fileCount;
    }

    public String getFileName() {
        return fileName;
    }
}