package act2;

import java.util.*;

public class main {
    public static Scanner sc = new Scanner(System.in);
    public static String input;
    public static String output;

    // Instancia de la clase Jerarquia para manejar las prioridades de operadores
    public static Jerarquia jerarquia = new Jerarquia();

    public static void main(String[] args) {
        // Mostrar las jerarquías configuradas
        jerarquia.mostrarJerarquias();

        System.out.println("\nIngrese una expresion infija a convertir:");
        input = sc.nextLine();
        
        // Llamar al método de conversión
        String postfija = convertirInfijaAPostfija(input);
        System.out.println("\nExpresión infija: " + input);
        System.out.println("Expresión postfija: " + postfija);
    }
    
    // Método principal para convertir infija a postfija
    public static String convertirInfijaAPostfija(String expresion) {
        System.out.println("\n=== PROCESO DE CONVERSION ===");
        
        // 1. Crear una pila vacía de operadores
        Stack pilaOperadores = new Stack();
        
        // 2. crear un string vacío, llamado npostfija
        StringBuilder npostfija = new StringBuilder();
        
        // 3. Crear objeto infija para recorrer la expresión
        infija expr = new infija(expresion);
        
        // 4. Recorrer el string de entrada
        while (expr.expressionLength() > expr.index) {
            char character = expr.extractChar();
            System.out.println("\n--- Procesando: '" + character + "' ---");
            
            // Si el elemento es un operando (dígito), colocarlo en npostfija
            if (Character.isDigit(character)) {
                npostfija.append(character).append(" ");
                System.out.println("Es operando → se agrega a postfija: " + npostfija.toString());
            }
            // Si el elemento es un operador
            else if (jerarquia.esOperador(character)) {
                procesarOperador(character, pilaOperadores, npostfija);
            }
            
            // Mostrar estado actual
            System.out.println("Postfija actual: " + npostfija.toString());
            pilaOperadores.show();
        }
        
        // 5. Al final, vaciar todos los operadores de la pila
        System.out.println("\n--- Vaciando pila final ---");
        while (!pilaOperadores.isEmpty()) {
            char op = pilaOperadores.pop();
            npostfija.append(op).append(" ");
            System.out.println("Se extrae '" + op + "' de la pila → postfija: " + npostfija.toString());
        }
        
        return npostfija.toString().trim();
    }
    
    // Método auxiliar para procesar operadores
    private static void procesarOperador(char operador, Stack pila, StringBuilder postfija) {
        System.out.println("Es operador: " + operador);
        
        // Si es paréntesis de apertura
        if (jerarquia.esParentesisApertura(operador)) {
            pila.push(operador);
            System.out.println("prueba");
            System.out.println("Es '(' → se push a la pila");
            return;
        }
        
        // Si es paréntesis de cierre
        if (jerarquia.esParentesisCierre(operador)) {
            System.out.println("Es ')' → extraer hasta encontrar '('");
            while (!pila.isEmpty() && pila.peek() != '(') {
                char op = pila.pop();
                postfija.append(op).append(" ");
                System.out.println("Se extrae '" + op + "' → postfija: " + postfija.toString());
            }
            // Sacar el '(' sin agregarlo a postfija
            if (!pila.isEmpty()) {
                pila.pop();
                System.out.println("Se remueve '(' de la pila");
            }
            return;
        }
        
        // Para otros operadores (+, -, *, /, ^)
        // Si la pila está vacía, ingresar el operador
        if (pila.isEmpty()) {
            pila.push(operador);
            System.out.println("Pila vacía → se push '" + operador + "'");
            return;
        }
        
        // Comparar jerarquías según la tabla
        while (!pila.isEmpty() && pila.peek() != '(' && 
               jerarquia.getJerarquiaExpresion(operador) <= jerarquia.getJerarquiaPila(pila.peek())) {
            char op = pila.pop();
            postfija.append(op).append(" ");
            System.out.println("Prioridad " + jerarquia.getJerarquiaExpresion(operador) + 
                             " <= " + jerarquia.getJerarquiaPila(op) + 
                             " → se extrae '" + op + "' → postfija: " + postfija.toString());
        }
        
        // Finalmente, agregar el operador actual a la pila
        pila.push(operador);
        System.out.println("Se push '" + operador + "' a la pila");
    }
}
