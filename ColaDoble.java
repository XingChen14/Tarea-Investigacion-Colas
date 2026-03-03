class ColaDoble {
    private Nodo frente;
    private Nodo fin;
    private int tamaño;

    public static void main(String[] args) {
        ColaDoble cd = new ColaDoble();
        
        // Insertar elementos
        cd.insertarInicio(30);
        cd.insertarfin(40);
        cd.insertarInicio(20);
        cd.insertarfin(50);
        cd.insertarInicio(10);
        
        System.out.println("Cola doble después de inserciones:");
        cd.mostrar(); // Frente -> 10 20 30 40 50 <- fin
        
        // Eliminar elementos
        System.out.println("Eliminado del inicio: " + cd.eliminarInicio());
        System.out.println("Eliminado del fin: " + cd.eliminarfin());
        
        System.out.println("Cola doble después de eliminaciones:");
        cd.mostrar(); // Frente -> 20 30 40 <- fin
        
        // Mostrar en reverso
        System.out.println("En orden reverso:");
        cd.mostrarReverso(); // fin -> 40 30 20 <- Frente
        
        // Información de la cola
        System.out.println("Tamaño: " + cd.getTamaño());
        System.out.println("Frente actual: " + cd.getFrente());
        System.out.println("fin actual: " + cd.getfin());
        System.out.println("¿Está vacía? " + cd.estaVacia());
    }
    
    public ColaDoble() {
        this.frente = null;
        this.fin = null;
        this.tamaño = 0;
    }
    
    // Insertar al inicio
    public void insertarInicio(int dato) {
        Nodo nuevoNodo = new Nodo(dato);
        
        if (estaVacia()) {
            frente = nuevoNodo;
            fin = nuevoNodo;
        } else {
            nuevoNodo.siguiente = frente;
            frente.anterior = nuevoNodo;
            frente = nuevoNodo;
        }
        tamaño++;
    }
    
    // Insertar al final
    public void insertarfin(int dato) {
        Nodo nuevoNodo = new Nodo(dato);
        
        if (estaVacia()) {
            frente = nuevoNodo;
            fin = nuevoNodo;
        } else {
            fin.siguiente = nuevoNodo;
            nuevoNodo.anterior = fin;
            fin = nuevoNodo;
        }
        tamaño++;
    }
    
    // Eliminar del inicio
    public int eliminarInicio() {
        if (estaVacia()) {
            throw new RuntimeException("La cola doble está vacía");
        }
        
        int dato = frente.dato;
        
        if (frente == fin) { // Solo un elemento
            frente = null;
            fin = null;
        } else {
            frente = frente.siguiente;
            frente.anterior = null;
        }
        tamaño--;
        return dato;
    }
    
    // Eliminar del final
    public int eliminarfin() {
        if (estaVacia()) {
            throw new RuntimeException("La cola doble está vacía");
        }
        
        int dato = fin.dato;
        
        if (frente == fin) { // Solo un elemento
            frente = null;
            fin = null;
        } else {
            fin = fin.anterior;
            fin.siguiente = null;
        }
        tamaño--;
        return dato;
    }
    
    // Obtener frente sin eliminar
    public int getFrente() {
        if (estaVacia()) {
            throw new RuntimeException("La cola doble está vacía");
        }
        return frente.dato;
    }
    
    // Obtener final sin eliminar
    public int getfin() {
        if (estaVacia()) {
            throw new RuntimeException("La cola doble está vacía");
        }
        return fin.dato;
    }
    
    public boolean estaVacia() {
        return frente == null;
    }
    
    public int getTamaño() {
        return tamaño;
    }
    
    // Mostrar elementos de frente a final
    public void mostrar() {
        Nodo actual = frente;
        System.out.print("Frente -> ");
        while (actual != null) {
            System.out.print(actual.dato + " ");
            actual = actual.siguiente;
        }
        System.out.println("<- Final");
    }
    
    // Mostrar elementos de final a frente
    public void mostrarReverso() {
        Nodo actual = fin;
        System.out.print("Final -> ");
        while (actual != null) {
            System.out.print(actual.dato + " ");
            actual = actual.anterior;
        }
        System.out.println("<- Frente");
    }
}