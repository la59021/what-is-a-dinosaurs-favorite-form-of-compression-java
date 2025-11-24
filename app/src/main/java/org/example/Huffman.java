package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.PriorityQueue;

public class Huffman {

  class Node implements Comparator<Node>, Comparable<Node> {

    private Character key;
    private int freqency;
    private Node left_child, right_child;

    public Node(int _freqency) {
      this.key = null;
      this.freqency = _freqency;
      this.left_child = null;
      this.right_child = null;
    }

    public Node(Node _left_child, Node _right_child) {
      this.left_child = _left_child;
      this.right_child = _right_child;
      this.freqency = left_child.getFreqency() + right_child.getFreqency();
    }

    public Node(char _char, int _freqency) {
      this.key = _char;
      this.freqency = _freqency;
      this.left_child = null;
      this.right_child = null;
    }

    public void freqencyUp() {
      this.freqency++;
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

    public char getChar() {
      return this.key;
    }

    public void setFreqency(int _freqency) {
      this.freqency = _freqency;
    }

    public void setLeftNode(Node _left_child) {
      this.left_child = _left_child;
    }

    public void setRightNode(Node _right_child) {
      this.right_child = _right_child;
    }

    public void setChar(char _char) {
      this.key = _char;
    }

    public boolean hasChar() {
      return this.key != null;
    }

    public int compare(Node a, Node b) {
      return a.compareTo(b);
    }

    public int compareTo(Node other) {
      if (Integer.compare(freqency, other.getFreqency()) != 0) {
        return Integer.compare(freqency, other.getFreqency());
      } else if (this.hasChar() && other.hasChar()) {
        return Character.compare(this.getChar(), other.getChar());
      } else if (this.hasChar() || other.hasChar()) {
        return this.hasChar() ? 1 : 0;
      } else {
        return 0;
      }
    }

    public String toString() {
      String output = (this.key != null) ? this.key + "" : "freq";
      return output + ":" + this.freqency;
    }
  }

  class TableEntry {

    public int freqency;
    public String code;

    public TableEntry(int _freqency, String _code) {
      this.freqency = _freqency;
      this.code = _code;
    }
  }

  private HashMap<Character, Integer> frequencies;
  private HashMap<Character, String> char_aliases;

  public Huffman() {
    this.frequencies = null;
    this.char_aliases = null;
  }

  public String compress(String input) {
    this.frequencies = new HashMap<>();
    this.char_aliases = new HashMap<>();
    this.mapChars(input);
    PriorityQueue<Node> freqency_queue = new PriorityQueue<Node>();
    this.frequencies.forEach((key, freq) ->
        freqency_queue.add(new Node(key, freq))
      );
    System.out.println(freqency_queue);
    while (freqency_queue.size() > 1) {
      freqency_queue.add(
        new Node(freqency_queue.poll(), freqency_queue.poll())
      );
      System.out.println(freqency_queue);
    }
    this.createAliases(freqency_queue.poll(), "");
    System.out.println(this.frequencies);
    System.out.println(this.char_aliases);
    String output = "";
    for (char c : input.toCharArray()) {
      output += this.char_aliases.get(c);
    }
    return output;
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

  public HashMap<Character, TableEntry> getTable() {
    if (this.frequencies != null && this.char_aliases != null) {
      HashMap<Character, TableEntry> table = new HashMap<>();
      this.frequencies.forEach((key, freq) ->
          table.put(
            key,
            new TableEntry(
              this.frequencies.get(key),
              this.char_aliases.get(key)
            )
          )
        );
      return table;
    } else {
      return null;
    }
  }
}
