package uce.edu.ec.pa.grupo.u2.pedidos.infraestructure.interceptor;

import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Auditoria;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.repository.AuditoriaRepository;

@Interceptor 
@MedirTiempo 
public class MedirTiempoInterceptor {

    @Inject 
    AuditoriaRepository auditoriaRepository;

    @AroundInvoke 
    public Object medirTiempo (InvocationContext context) throws Exception {
        
        long inicio = System.currentTimeMillis();
        Object resultado = context.proceed();
        
        long fin = System.currentTimeMillis();
        System.out.println("Tiempo de ejecución del método " + context.getMethod().getName() + ": " + (fin - inicio) + " ms");
        String name = context.getMethod().getName();
        Auditoria auditoria = new Auditoria();
        auditoria.setNombre(name);
        auditoria.setTiempoEjecucion(fin);
        auditoriaRepository.create(auditoria);
        return resultado;
    }
}
