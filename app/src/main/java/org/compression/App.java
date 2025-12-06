package org.compression;

public class App {

  public static void main(String[] args) {
    Huffman huffman = new Huffman();
    String encodedText = huffman.compress("hello world!");
    System.out.println("Compressed: " + encodedText);

    String originalText = huffman.decompress(encodedText, huffman.getTable());
    System.out.println("Decompressed: " + originalText);
  }
}
