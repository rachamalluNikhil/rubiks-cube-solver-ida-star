package com.nikhil.rubiksolver.dto;

import java.util.List;

public class SolveResponse {

    private List<String> solution;

    public SolveResponse(List<String> solution) {
        this.solution = solution;
    }

    public List<String> getSolution() {
        return solution;
    }

    public void setSolution(List<String> solution) {
        this.solution = solution;
    }
}
