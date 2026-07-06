package com.nikhil.rubiksolver.solver;
import java.util.ArrayList; 
import java.util.HashSet;
import java.util.List;
public class IDAStarSolver {

    private List<String> solution =
    new ArrayList<>();

    public void solve(Cube start) {
        solution.clear();
        int threshold = start.heuristic();

        while(true) {

        HashSet<String> path =
            new HashSet<>();

        path.add(start.getState());

        int result =
            search(
                start,
                0,
                threshold,
                path
            );

        if(result == -1) {

            System.out.println("Solved!");

            for(String move : solution) {

                System.out.print(move + " ");
            }

            System.out.println();

            return;
        }

        threshold = result;

        System.out.println(
            "New Threshold: " + threshold
        );
        }
    }
    private int search(
        Cube cube,
        int g,
        int threshold,
        HashSet<String> path
        ) {

        int f = g + cube.heuristic();

        if(f > threshold)
        return f;

        if(cube.isSolved())
        return -1;

        int min = Integer.MAX_VALUE;

        for(String move : Cube.MOVES) {

    if(
        solution.size() > 0 &&
        sameFace(
            solution.get(solution.size() - 1),
            move
        )
    ) {
        continue;
    }

    Cube next = cube.copy();

    next.applyMove(move);

    String state = next.getState();

    if(path.contains(state))
        continue;

    path.add(state);

    solution.add(move);

    int temp =
        search(
            next,
            g + 1,
            threshold,
            path
        );

    if(temp == -1)
        return -1;

    if(temp < min)
        min = temp;

    solution.remove(solution.size() - 1);

    path.remove(state);
} 

        return min;
    }
    public boolean isReverse(String m1, String m2) {

    if(m1.charAt(0) != m2.charAt(0))
        return false;

    // R <-> R'
    if((m1 + "'").equals(m2))
        return true;

    if((m2 + "'").equals(m1))
        return true;

    // R2 is its own inverse
    if(m1.endsWith("2") && m1.equals(m2))
        return true;

    return false;
}
public boolean sameFace(String m1, String m2) {

    return m1.charAt(0) == m2.charAt(0);
}
public List<String> getSolution() {
    return solution;
}
}
