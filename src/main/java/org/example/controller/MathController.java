package org.example.controller;


import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.RequiredArgsConstructor;
import org.example.dto.request.Request;
import org.example.dto.response.Response;
import org.example.service.MathService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/math")
@RequiredArgsConstructor
public class MathController {

    private  final MathService mathService;

    @PostMapping("/sum")
    public Response<Integer> sum(@RequestBody Request<List<Integer>> request) {
        List<Integer> numnbers = request == null ? null : request.data();
        return new Response<>(mathService.sum(numnbers));
    }

    @PostMapping("/primes")
    public Response<List<Integer>> getPrimes(@RequestBody Request<List<Integer>> request) {
        List<Integer> numnbers = request == null ? null : request.data();
        return new Response<>(mathService.getPrimeNumbers(numnbers));
    }

    @PostMapping("/return/primes")
    public Response<List<List<Integer>>> getPrimesLists(@RequestBody Request<List<List<Integer>>> request) {
        List<List<Integer>> list = request == null ? null : request.data();

        return new Response<>(mathService.getListsWithPrimeElements(list));
    }
}
