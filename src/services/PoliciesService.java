package services;

import exceptions.DomainException;
import models.Policy;
import models.Professional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class PoliciesService {
    private final List<Policy> policies = new ArrayList<>();
    private final UsersService usersService;

    public PoliciesService(UsersService usersService) {
        this.usersService = usersService;
    }

    public void add(Policy policy) throws DomainException {
        Optional<Policy> existingPolicy = policies.stream().filter(p -> p.getName().equals(policy.getName())).findFirst();

        if (existingPolicy.isPresent())
            throw new DomainException("JA EXISTE UMA POLITICA COM ESSE NOME!");

        policies.add(policy);
    }

    public List<Policy> getPolicies() {
        return policies;
    }

    public void remove(int idx) throws IndexOutOfBoundsException, DomainException {
        Policy policyToRemove = policies.get(idx);

        Stream<Professional> professionals = usersService.getProfessionals().stream();

        if (professionals.anyMatch(p -> p.getPolicy() == policyToRemove))
            throw new DomainException("FALHA AO REMOVER: UM PROFISSIONAL UTILIZA ESSA POLITICA!");

        policies.remove(idx);
    }
}
