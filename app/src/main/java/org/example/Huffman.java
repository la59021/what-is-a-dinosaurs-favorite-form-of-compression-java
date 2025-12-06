package org.example;

import java.util.Comparator;
import java.util.HashMap;
import java.util.PriorityQueue;

public class Huffman {

  class Node implements Comparable<Node> {

    private Character character;
    private int freqency;
    private Node left_child, right_child;

    public Node(int _freqency) {
      this.character = null;
      this.freqency = _freqency;
      this.left_child = null;
      this.right_child = null;
    }

    public Node(Node _left_child, Node _right_child) {
      this.character = null;
      this.left_child = _left_child;
      this.right_child = _right_child;
      this.freqency = left_child.getFreqency() + right_child.getFreqency();
    }

    public Node(char _character, int _freqency) {
      this.character = _character;
      this.freqency = _freqency;
      this.left_child = null;
      this.right_child = null;
    }

    public boolean hasChar() {
      return this.character != null;
    }

    public Character getChar() {
      return this.character;
    }

    public int getFreqency() {
      return this.freqency;
    }

    public Node getLeftNode() {
      return this.left_child;
    }

    public Node getRightNode() {
      return this.right_child;
    }

    public int compareTo(Node other) {
      return Integer.compare(freqency, other.getFreqency());
    }

    public String toString() {
      String output = (this.hasChar())
        ? String.valueOf(this.character)
        : "freq";
      return output + " : " + this.freqency;
    }
  }

  private Node root;
  private HashMap<Character, Integer> frequencies;
  private HashMap<Character, String> char_aliases;

  public Huffman() {
    this.root = null;
    this.frequencies = null;
    this.char_aliases = null;
  }

  public String compress(String input) {
    this.frequencies = new HashMap<>();
    this.char_aliases = new HashMap<>();
    this.mapChars(input);
    PriorityQueue<Node> freqency_queue = new PriorityQueue<>(
      Comparator.comparing(Node::getFreqency)
    );
    this.frequencies.forEach((key, freq) ->
        freqency_queue.add(new Node(key, freq))
      );
    while (freqency_queue.size() > 1) {
      freqency_queue.add(
        new Node(freqency_queue.poll(), freqency_queue.poll())
      );
    }
    this.root = freqency_queue.poll();
    this.createAliases(this.root, "");
    String output = "";
    for (char c : input.toCharArray()) {
      output += this.char_aliases.get(c);
    }
    return output;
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
