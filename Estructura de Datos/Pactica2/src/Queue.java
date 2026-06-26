import java.util.Queue;

import static sun.util.locale.LocaleUtils.isEmpty;

public class Cola {
    private class Nodo {
        int dato;
        Nodo siguiente;

        public Nodo(int dato) {
            this.dato = dato;
            this.siguiente = null;
        }

        private Nodo inicial;
        private Nodo cola;
        private int count = 0;

        public void queue() {
            this.inicial = null;
            this.cola = null;
            this.count = 0;
        }

        public boolean isEmpty() {
            return inicial == null;
        }

        public void enqueue(int dato) {
            Nodo nuevoNodo = new Nodo(dato);

            if (isEmpty()) {
                inicial = nuevoNodo;
                cola = nuevoNodo;
            } else {
                cola.siguiente = nuevoNodo;
                cola = nuevoNodo;
            }
            count++;
        }

        public int dequeue() {
            if (isEmpty()) {
                throw new RuntimeException(" la Cola está vacía");

            }
            int dato = inicial.dato;
            inicial = inicial.siguiente;
            if (inicial == null) {
                cola = null;

                count--;
                return dato;


            }
            return cola.dato;
        }

        public int size() {
            return count;

        }

        public int peek() {
            if (isEmpty()) {
                throw new RuntimeException("No hay elementos para esta funcion");
            }
            return inicial.dato;
        }
    }
}