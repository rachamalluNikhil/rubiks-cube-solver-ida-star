package com.nikhil.rubiksolver.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nikhil.rubiksolver.dto.SolveRequest;
import com.nikhil.rubiksolver.dto.SolveResponse;
import com.nikhil.rubiksolver.service.SolverService;

@RestController
@RequestMapping("/cube")
@CrossOrigin(
    origins = "http://localhost:5173"
)
public class CubeController {

    private final SolverService solverService;

    public CubeController(SolverService solverService) {
        this.solverService = solverService;
    }

    @PostMapping("/solve")
    public SolveResponse solve(
        @RequestBody SolveRequest request
    ) {

        return new SolveResponse(
            solverService.solve(
                request.getState()
            )
        );
    }
}