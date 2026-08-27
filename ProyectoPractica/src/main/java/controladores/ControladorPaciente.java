package controladores;

import java.util.ArrayList;
import modelo.Paciente;

public class ControladorPaciente {

    /**
     * El ArrayList es una clase de Java, nos permite almacenar únicamente
     * objetos, es decir, que los tipos de datos primitivos directamente como
     * int, double, etc no se pueden poner entre los elementos < >, lugar donde
     * Se indica el tipo de elementos que el ArrayList va a almacenar. A
     * diferencia del Array, el ArrayList es un objeto que tiene un tamaño
     * dinámico, es decir, su tamaño crece o decrece en función de los elementos
     * que almacena, iniciando con un tamaño de cero (0) Forma de declarar un
     * ArrayList ArrayList<ObjetoAAlmacenar> nombreLista.
    *
     */
    private ArrayList<Paciente> pacientes;
    
    public ControladorPaciente() {
        /**
         * La forma de inicializar un ArrayList, a diferencia de un array es que
         * no se indica un tamaño inicial, pues este cambia en función de los
         * elementos que tenga almacenados.
         */
        pacientes = new ArrayList<>();
    }
    
    public boolean agregarPaciente(Paciente paciente) {
        /**
         * Validamos que tenga una eps activa, basados en el atributo epsActiva
         * del paciente y que su edad esté dentro del rango permitido para el
         * registro
         */
        if (paciente.isEpsActiva() && paciente.getEdad() >= 16
                && paciente.getEdad() <= 70) {
            /**
             * Nos encontramos con la primera diferencia entre el Array y el
             * ArrayList, para agregar un nuevo elemento, usamos el método .add
             * del objeto, de tal manera que podamos enviar el elemento que
             * queremos almacenar
            *
             */
            pacientes.add(paciente);
            return true;
        }
        return false;
    }
    
    public Paciente buscarPaciente(int id) {
        /**
         * Segunda diferencia con respecto al Array, utilizamos el método
         * .size() del ArrayList para obtener un número entero equivalente a la
         * cantidad de elementos que tiene almacenados, un número entero que
         * varía entre 0 y n (cantidad de elementos contenidos)
         */
        for (int i = 0; i < pacientes.size(); i++) {
            /**
             * Tercera diferencia, en lugar de acceder como en el array con
             * corchetes [], aquí usaremos el método .get(index) del ArrayList,
             * lo que nos retornará un objeto del tipo declarado que se
             * encuentre en el index que solicitemos, al igual que en el Array,
             * podemos recorrer a través de un contador, en este caso nuestro
             * contador i.
             */
            if (pacientes.get(i).getId() == id) {
                return pacientes.get(i);
            }
        }
        return null;
    }
    
    public boolean editarPaciente(Paciente pacienteEditado) {
        //Buscamos el paciente a través del método buscarPaciente, 
        //haciendo uso del id que viene en el pacienteEditado
        Paciente pacienteAuxiliar = buscarPaciente(pacienteEditado.getId());
        /**
         * Validamos si se ha encontrado una respuesta (no null)
         */
        if (pacienteAuxiliar != null) {
            /**
             * Si se encuentra el paciente en coincidencia con el id que 
             * buscamos, verificamos si la nueva edad rompe el rango permitido
             * si fuera así, llamamos el método eliminarPaciente indicando
             * el id que viene en pacienteEditado, de lo contrario 
             * actualizaremos todos los valores del Paciente encontrado
             * (pacienteAuxiliar) con los valores nuevos
             */
            if (pacienteEditado.getEdad()<16 
                    || pacienteEditado.getEdad() > 70) {
                eliminarPaciente(pacienteEditado.getId());
            } else {
                pacienteAuxiliar.setNombre(pacienteEditado.getNombre());
                pacienteAuxiliar.setEdad(pacienteEditado.getEdad());
                pacienteAuxiliar.setEpsActiva(pacienteEditado.isEpsActiva());
                pacienteAuxiliar.setComunidadVulnerable(pacienteEditado.isComunidadVulnerable());
            }
            /**
             * Si se elimina el paciente por incumplir la edad o si se
             * edita satisfactoriamente su información, se retorna true
             */
            return true;
        }
        //Retornamos false si no se pudo realizar ninguna acción, debido
        //a que no se encuentra ninguna coincidencia por el id.
        return false;
    }
    
    public boolean eliminarPaciente(int id) {
        for (int i = 0; i < pacientes.size(); i++) {
            /**
             * Recorremos nuestra lista nuevamente buscando el id del Paciente
             * que deseamos eliminar, pero antes de eliminarlo validamos que NO
             * sea de una comunidad vulnerable, con el fin de respetar uno de
             * nuestros requerimientos.
             */
            if (pacientes.get(i).getId() == id
                    && !pacientes.get(i).isComunidadVulnerable()) {
                /**
                 * Para remover un elemento de la lista, podemos indicar la
                 * posición del elemento con el método .remove(index) del
                 * ArrayList, este método se encuentra sobrecargado, lo que nos
                 * permite enviar también una referencia del objeto que deseamos
                 * eliminar con .remove(object) para este caso, usaremos el
                 * índice
                 */
                pacientes.remove(i);
                return true;
            }
        }
        return false;
    }
    
}
