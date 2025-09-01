package act2;

import java.util.*;

public class Jerarquia {
    // Mapa para las jerarquías de la expresión (prioridad de operadores)
    private Map<Character, Integer> jerarquiaExpresion;

    // Mapa para las jerarquías de la pila (prioridad en la pila)
    private Map<Character, Integer> jerarquiaPila;

    // Constructor que inicializa los mapas de jerarquías
    public Jerarquia() {
        this.jerarquiaExpresion = new HashMap<>();
        this.jerarquiaPila = new HashMap<>();

        inicializarJerarquias();
    }

    // Método privado para inicializar las jerarquías
    private void inicializarJerarquias() {
        // Inicializar mapa de jerarquías para la expresión (según tabla)
        jerarquiaExpresion.put('+', 1);
        jerarquiaExpresion.put('-', 1);
        jerarquiaExpresion.put('*', 2);
        jerarquiaExpresion.put('/', 2);
        jerarquiaExpresion.put('^', 4);
        //jerarquiaExpresion.put('(', 5);
        // ')' no tiene peso en expresión según la tabla (NA)

        // Inicializar mapa de jerarquías para la pila (según tabla)
        jerarquiaPila.put('+', 1);
        jerarquiaPila.put('-', 1);
        jerarquiaPila.put('*', 2);
        jerarquiaPila.put('/', 2);
        jerarquiaPila.put('^', 3);
        //jerarquiaPila.put('(', 0);
        // ')' no tiene peso en pila según la tabla (NA)
    }

    // Método para obtener la jerarquía de un operador en la expresión
    public int getJerarquiaExpresion(char operador) {
        return jerarquiaExpresion.getOrDefault(operador, 0);
    }

    // Método para obtener la jerarquía de un operador en la pila
    public int getJerarquiaPila(char operador) {
        return jerarquiaPila.getOrDefault(operador, 0);
    }

    // Método para verificar si un carácter es un operador
    public boolean esOperador(char c) {
        return jerarquiaExpresion.containsKey(c) || c == ')';
    }
    
    // Método para verificar si es paréntesis de apertura
    public boolean esParentesisApertura(char c) {
        return c == '(';
    }
    
    // Método para verificar si es paréntesis de cierre
    public boolean esParentesisCierre(char c) {
        return c == ')';
    }

    // Método para verificar si un operador tiene mayor prioridad que otro en la expresión
    public boolean tieneMayorPrioridadExpresion(char op1, char op2) {
        return getJerarquiaExpresion(op1) > getJerarquiaPila(op2);
    }

    // Método para verificar si un operador tiene mayor prioridad que otro en la pila
    public boolean tieneMayorPrioridadPila(char op1, char op2) {
        return getJerarquiaPila(op1) > getJerarquiaPila(op2);
    }

    // Método para mostrar todas las jerarquías (útil para debugging)
    public void mostrarJerarquias() {
        System.out.println("=== JERARQUÍAS DE OPERADORES ===");
        System.out.println("Expresión | Pila");
        for (char operador : jerarquiaExpresion.keySet()) {
            System.out.printf("    %c: %d   |  %d%n",
                    operador,
                    getJerarquiaExpresion(operador),
                    getJerarquiaPila(operador));
        }
        System.out.println("===============================");
    }
}
