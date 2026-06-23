package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.repository.CuentaBancariaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class CuentaBancariaService {

    @Inject
    private CuentaBancariaRepository cuentaBancariaRepository;

    @Transactional
    public void guardar(CuentaBancaria cuenta) {
        this.cuentaBancariaRepository.guardar(cuenta);
    }

    @Transactional
    public CuentaBancaria buscarPorId(Integer id) {
        return this.cuentaBancariaRepository.buscarPorId(id);
    }

    @Transactional
    public void actualizar(CuentaBancaria cuenta) {
        if (cuenta == null || cuenta.getId() == null) {
            throw new IllegalArgumentException("La cuenta bancaria o su ID no pueden ser nulos para actualizar.");
        }
        this.cuentaBancariaRepository.actualizar(cuenta);

    }
}