package org.compression;

import java.util.Comparator;
import java.util.HashMap;
import java.util.PriorityQueue;

public class Huffman {

  private Node root;
  private HashMap<Character, Integer> frequencies;
  private HashMap<Character, String> char_aliases;

  public Huffman() {
    this.root = null;
    this.frequencies = null;
    this.char_aliases = null;
  }

  public String compress(String input) {
    if (input == null) {
      return "";
    } else if (input.length() <= 0) {
      return "";
    } else {
      this.frequencies = new HashMap<>();
      this.char_aliases = new HashMap<>();
      this.mapChars(input);
      PriorityQueue<Node> frequency_queue = new PriorityQueue<>(
        Comparator.comparing(Node::getFrequency)
      );
      this.frequencies.forEach((key, freq) ->
          frequency_queue.add(new Node(key, freq))
        );
      while (frequency_queue.size() > 1) {
        frequency_queue.add(
          new Node(frequency_queue.poll(), frequency_queue.poll())
        );
      }
      this.root = frequency_queue.poll();
      this.createAliases(this.root, "");
      String output = "";
      for (char c : input.toCharArray()) {
        output += this.char_aliases.get(c);
      }
      return output;
    }
  }

  public String decompress(String output, Node _root) {
    String input = "";
    Node node = this.root;
    for (char c : output.toCharArray()) {
      node = (c == '0') ? node.getLeftNode() : node.getRightNode();
      if (node.hasChar()) {
        input += node.getChar();
        node = _root;
      }
    }
    return input;
  }

  private void mapChars(String input) {
    for (char c : input.toCharArray()) {
      if (this.frequencies.containsKey(c)) {
        int value = this.frequencies.get(c) + 1;
        this.frequencies.replace(c, value);
      } else {
        this.frequencies.put(c, 1);
      }
    }
  }

  private void createAliases(Node node, String code) {
    if (node.hasChar()) {
      this.char_aliases.put(node.getChar(), code);
    } else {
      createAliases(node.getLeftNode(), code + "0");
      createAliases(node.getRightNode(), code + "1");
    }
  }

  public Node getTable() {
    return this.root != null ? this.root : null;
  }
}
