package com.nikhil.rubiksolver.solver;
public class Node {
    Cube cube;

    Node parent;

    String move;

    int depth;
    int g;
    int h;
    int f;

    public Node(Cube cube, Node parent, String move, int depth) {

        this.cube = cube;
        this.parent = parent;
        this.move = move;
        this.depth = depth;
        this.g = depth;
        this.h = cube.heuristic();
        this.f = g + h;
    }
}
