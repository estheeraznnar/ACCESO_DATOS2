package org.iesch.ad.ExamenJpaApplication;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

/*
* GESTION DE EMPRESA CON SPRING
* Se entrega un proyecto base de Spring Boot (examen-jpa) que ya contiene la clase principal con el menu de consola implementado, un fichero application.properties
* y un script insert.sql. Tu objetivo es completar el modelo de datos, los repositorios y la capa de servicio para que todas las opciones del menu funcionen
* correctamente contra MySql
*
* Apartado 1: Configutacion y carga inicial de datos(0.5)
*   - Configura tu proyecto para que, al arrancar la aplicacion, Hibernate cree las tablas desde cero en la base de datos xamen_empresa y cargue
*       automaticamente los datos iniciales contenidos en el fichero insert.sql que se proporcionan en la raiz del proyecto
*
* Apartado 2: Modelado de Entidades y Relacion Bidireccional(1.5)
* analiza las columnas e inserts del fichero insert.sql y crea en el paquete model las entidades Departamento y Empleado con sus anotaciones JPA correspondientes
* Configura una relacion bidireccional entre dep y empl cumpliendo los siguientes requisitos:
*   - No debe crearse ninguna tabla intermedia en MySQL entidades dep/emp bien mapeadas segun insert.sql (0.5)
*   - Cascadas seguras: si se elimina un Departamento, no deben borrarse en cascada sus empleados.(0.5)
*   - Implementa metodos auxiliares en Dep (o en el servicio) para mantener sincronizados ambos lados de la relacion (0.25)
*   - Sobrescribe toString() en ambas entidades evitando la recursion infinita. Cualquiera de la opciones vistas en clase sera valida(desde la mas simple)(0.25)
*
* Apartado 3: Logica de Negocio y Transaccionalidad en el Servicio (2)
* Implementa la clase EmpresaService utilizando inyeccion de dependencias y gestionando adecuadamente las transacciones:
*   - altaEmpleado(String nombre, String puesto, Double salario, Long idDepartamnto): Busca el departamento por su ID (si no existe, lanza IllegalArgumentException).
*       Crea el nuevo empleato, lo asocia manteniendo la bidireccionalidad y lo guarda en base de datos (0.65)
*   - cambiarDepartamento(Long idEmpleado, Long idNuevoDepartamento): Busca ambos por ID (lana IllegalArgumentException si alguno no exixte) y traslada al empleado de su departamento actual al nuevo, manteniendo consistentes las listas de ambos departamentos(0.65)
*   - borrarDep(Long idDepartamento): Busca el departamento por Id. Regla de negocio: No se permite borrar un departamento que todabia tenga empleados asignados; en ese caso debe de lanzar IllegalstateExceptio con un mensaje descriptivo (0.7)
*
* Apartado 4: Consultas en Repositorios
*Crea los repositorios necesarios e implementa los metodos para resolver las opciones 4,5,6 del menu:
*   - A: Obtener todos los empleados cuyo salario sea estrictamente mayor a una cntidad intoducida por teclado(query Mthod) (0.75)
*   - B: Obtener todos los empleados que pertenezcan a un departamento bscando por su nombre, ignorando mayusculas y miniusculas(0.75)
*   - C: Rendimiento: la opcion 6 del menu lista los empleados junto con el nombre y ubicaion de su departamento.
*       - C: Resolucion funcional 0.5
*       - C: Resolucion optima 1
* */
@SpringBootApplication
public class ExamenJpaApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ExamenJpaApplication.class, args);
	}
	
	@Override
    public void run(String... args) {
        Scanner in = new Scanner(System.in);
        while (true) {
            System.out.println("""
                    
                    --- GESTIÓN DE EMPRESA ---
                    1. Alta de empleado en departamento
                    2. Cambiar empleado de departamento
                    3. Borrar departamento
                    4. Listar empleados con salario superior a X
                    5. Listar empleados por nombre de departamento
                    6. Listar todos los empleados con su departamento 
                    0. Salir
                    """);
            System.out.print("Opción: ");
            String op = in.nextLine().trim();
            if (op.equals("0")) return;

            /*try {
                switch (op) {
                    case "1" -> {
                        System.out.print("Nombre empleado: "); String nombre = in.nextLine();
                        System.out.print("Puesto: "); String puesto = in.nextLine();
                        System.out.print("Salario: "); Double salario = Double.parseDouble(in.nextLine());
                        System.out.print("ID Departamento: "); Long idDepto = Long.parseLong(in.nextLine());
                        service.altaEmpleado(nombre, puesto, salario, idDepto);
                        System.out.println("Empleado registrado.");
                    }
                    case "2" -> {
                        System.out.print("ID Empleado: "); Long idEmp = Long.parseLong(in.nextLine());
                        System.out.print("Nuevo ID Departamento: "); Long idDepto = Long.parseLong(in.nextLine());
                        service.cambiarDepartamento(idEmp, idDepto);
                        System.out.println("Departamento actualizado.");
                    }
                    case "3" -> {
                        System.out.print("ID Departamento a borrar: "); Long idDepto = Long.parseLong(in.nextLine());
                        service.borrarDepartamento(idDepto);
                        System.out.println("Departamento eliminado.");
                    }
                    case "4" -> {
                        System.out.print("Salario mínimo: "); Double sal = Double.parseDouble(in.nextLine());
                        service.empleadosSalarioMayor(sal).forEach(e ->
                                System.out.printf("%s (%s) - %.2f€%n", e.getNombre(), e.getPuesto(), e.getSalario()));
                    }
                    case "5" -> {
                        System.out.print("Nombre departamento: "); String depto = in.nextLine();
                        service.empleadosPorDepartamento(depto).forEach(e ->
                                System.out.printf("%s - %s%n", e.getNombre(), e.getPuesto()));
                    }
                    case "6" -> service.listarEmpleadosConDepartamento().forEach(e ->
                            System.out.printf("%s -> Depto: %s (%s)%n",
                                    e.getNombre(), e.getDepartamento().getNombre(), e.getDepartamento().getUbicacion()));
                    default -> System.out.println("Opción no válida.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Aviso: " + e.getMessage());
            }*/
        }
    }

}
