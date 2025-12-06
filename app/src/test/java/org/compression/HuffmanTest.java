package org.compression;

import static org.junit.jupiter.api.Assertions.*;

import org.compression.Huffman;
import org.compression.Node;
import org.junit.jupiter.api.Test;

class HuffmanTest {

  @Test
  void huffmanHasACompressor() {
    Huffman classUnderTest = new Huffman();
    assertNotNull(
      classUnderTest.compress(""),
      "huffman should have a compressor"
    );
  }

  @Test
  void huffmanHasADecompressor() {
    Huffman classUnderTest = new Huffman();
    assertNotNull(
      classUnderTest.decompress("", new Node(0)),
      "huffman should have a decompressor"
    );
  }

  @Test
  void huffmanCompressesRight() {
    Huffman classUnderTest = new Huffman();
    assertEquals(
      "0110001101011111000101110111100001101",
      classUnderTest.compress("hello world!"),
      "huffman compressor isn't compressing right"
    );
  }

  @Test
  void huffmanDecompressesRight() {
    Huffman classUnderTest = new Huffman();
    // [12,5,6,2,3,3L,4,1D,1E,1W,2, , ,2,2O, , , , , , ,1H,1R, , , , ,1_,1!]
    Node node38 = new Node('!', 1);
    Node node37 = new Node(' ', 1);
    Node node32 = new Node('r', 1);
    Node node31 = new Node('h', 1);
    Node node14 = new Node('o', 2);
    Node node13 = new Node(node37, node38);
    Node node10 = new Node(node31, node32);
    Node node9 = new Node('w', 1);
    Node node8 = new Node('e', 1);
    Node node7 = new Node('d', 1);
    Node node6 = new Node(node13, node14);
    Node node5 = new Node('l', 3);
    Node node4 = new Node(node9, node10);
    Node node3 = new Node(node7, node8);
    Node node2 = new Node(node5, node6);
    Node node1 = new Node(node3, node4);
    Node node0 = new Node(node1, node2);
    assertEquals(
      "hello world!",
      classUnderTest.decompress("0110001101011111000101110111100001101", node0),
      "huffman should have a decompressor"
    );
  }
}
