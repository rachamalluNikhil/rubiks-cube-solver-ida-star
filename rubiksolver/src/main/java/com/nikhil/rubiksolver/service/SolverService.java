package com.nikhil.rubiksolver.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nikhil.rubiksolver.solver.Cube;
import com.nikhil.rubiksolver.solver.IDAStarSolver;

@Service
public class SolverService {

    public List<String> solve(String state) {
        if(state == null || state.length() != 54) {
        throw new IllegalArgumentException(
        "Cube state must contain 54 characters"
        );
        }
        Cube cube =
            new Cube(
                state.toCharArray()
            );

        IDAStarSolver solver =
            new IDAStarSolver();

        solver.solve(cube);

        return solver.getSolution();
    }
    
}