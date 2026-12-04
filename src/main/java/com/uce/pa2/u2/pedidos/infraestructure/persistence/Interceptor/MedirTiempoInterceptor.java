package com.uce.pa2.u2.pedidos.infraestructure.persistence.Interceptor;

import com.uce.pa2.u2.pedidos.domain.model.Auditoria;
import com.uce.pa2.u2.pedidos.infraestructure.persistence.repository.AuditoriaRepositoryImpl;

import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@MedirTiempo
@Interceptor
public class MedirTiempoInterceptor {
    @Inject
    private AuditoriaRepositoryImpl auditoriaRepositoryImpl;

    @AroundInvoke
    public Object interceptar(InvocationContext contex) throws Exception {
        long inicio = System.currentTimeMillis();
        Object obj = contex.proceed();
        long fin = System.currentTimeMillis() - inicio;
        System.out.println("[Medir tiempo] tiempo de ejecucion " + fin);
        Auditoria aud = new Auditoria();
        aud.setTiempoEjecucion(fin);
        aud.setNombreMetodo(contex.getMethod().getName());
        this.auditoriaRepositoryImpl.create(aud);

        return obj;
    }
}
