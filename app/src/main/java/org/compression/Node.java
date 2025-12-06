package org.compression;

public class Node implements Comparable<Node> {

  private Character character;
  private int frequency;
  private Node left_child, right_child;

  public Node(int _frequency) {
    this.character = null;
    this.frequency = _frequency;
    this.left_child = null;
    this.right_child = null;
  }

  public Node(Node _left_child, Node _right_child) {
    this.character = null;
    this.left_child = _left_child;
    this.right_child = _right_child;
    this.frequency = left_child.getFrequency() + right_child.getFrequency();
  }

  public Node(char _character, int _frequency) {
    this.character = _character;
    this.frequency = _frequency;
    this.left_child = null;
    this.right_child = null;
  }

  public boolean hasChar() {
    return this.character != null;
  }

  public Character getChar() {
    return this.character;
  }

  public int getFrequency() {
    return this.frequency;
  }

  public Node getLeftNode() {
    return this.left_child;
  }

  public Node getRightNode() {
    return this.right_child;
  }

  public int compareTo(Node other) {
    return Integer.compare(frequency, other.getFrequency());
  }

  public String toString() {
    String output = (this.hasChar()) ? String.valueOf(this.character) : "freq";
    return output + " : " + this.frequency;
  }
}
