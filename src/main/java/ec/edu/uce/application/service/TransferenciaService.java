package ec.edu.uce.application.service;

import java.math.BigDecimal;

import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.model.Transferencia;
import ec.edu.uce.domain.repository.CuentaBancariaRepository;
import ec.edu.uce.domain.repository.TransferenciaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class TransferenciaService {

    @Inject
    private TransferenciaRepository transferenciaRepository;

    @Inject
    private CuentaBancariaRepository cuentaRepository;

    @Transactional
    public void transferir(Integer idOrigen, Integer idDestino, BigDecimal monto) {
        CuentaBancaria origen = cuentaRepository.buscarPorId(idOrigen);
        CuentaBancaria destino = cuentaRepository.buscarPorId(idDestino);

        if (origen == null || destino == null) throw new RuntimeException("Cuenta no encontrada");
        if (origen.getSaldo().compareTo(monto) < 0) throw new RuntimeException("Saldo insuficiente");

      
        double saldoOrigenRestado = origen.getSaldo().doubleValue() - monto.doubleValue();
        double saldoDestinoSumado = destino.getSaldo().doubleValue() + monto.doubleValue();

        origen.setSaldo(BigDecimal.valueOf(saldoOrigenRestado));
        destino.setSaldo(BigDecimal.valueOf(saldoDestinoSumado));

        Transferencia transferencia = new Transferencia();
        transferencia.setCuentaOrigen(origen);
        transferencia.setCuentaDestino(destino);
        transferencia.setMonto(monto);

        transferenciaRepository.guardar(transferencia);
    }
}