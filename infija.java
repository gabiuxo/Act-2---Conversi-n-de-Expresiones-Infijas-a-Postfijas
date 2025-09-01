package act2;

public class infija {
    // atributos
    String expression;
    int index;

    // constructor
    public infija(String expr) {
        this.expression = expr;
        this.index = 0;
    }

    // metodo para extraer caracteres
    public char extractChar() {
        // como extraer un caracter de un string
        char character = this.expression.charAt(index);
        // mover el index
        this.index++;
        // return
        return character;
    }

    // metodo para validar la longitud de la expresion
    public int expressionLength() {
        return this.expression.length();
    }
}

// Clase Stack simple para operadores
class Stack {
    private final int capacity = 20;
    private int size = 0;
    private char[] data;

    public Stack() {
        this.data = new char[this.capacity];
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public void push(char value) {
        if (this.size == this.capacity) {
            System.out.println("Pila llena");
            return;
        }
        this.data[this.size] = value;
        this.size++;
    }

    public char pop() {
        if (this.isEmpty()) {
            System.out.println("Pila vacia");
            return '\0';
        }
        this.size--;
        char result = this.data[this.size];
        return result;
    }

    public char peek() {
        if (this.isEmpty()) {
            return '\0';
        }
        return this.data[this.size - 1];
    }
    
    public void show() {
        if (this.isEmpty()) {
            System.out.println("Pila vacía");
        } else {
            System.out.print("Pila: [");
            for (int i = 0; i < this.size; i++) {
                System.out.print(this.data[i]);
                if (i < this.size - 1) System.out.print(", ");
            }
            System.out.println("]");
        }
    }
}
