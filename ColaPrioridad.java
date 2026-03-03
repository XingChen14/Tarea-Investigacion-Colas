

public class ColaPrioridad {
    private int[] heap;
    private int size;
    private int capacidad;
    
    public ColaPrioridad(int capacidad) {
        this.capacidad = capacidad;
        this.heap = new int[capacidad];
        this.size = 0;
    }

    public static void main(String[] args) {
        ColaPrioridad cola = new ColaPrioridad(10);
        
        int[] numeros = {30,20,90,2,66,60};

        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Agregando: " + numeros[i]);
            cola.add(numeros[i]);
        }
        
        while(cola.size > 0){
            System.out.println("Sacando: " + cola.poll());
        }
        
    }

    public void add(int valor) {
        if (size == capacidad) {
            System.out.println("Cola llena!");
            return;
        }
        
        // 1. Insertar al final
        heap[size] = valor;
        int actual = size;
        size++;
        
        // 2. Subir el elemento hasta su posición correcta
        while (actual > 0 && heap[actual] < heap[(actual-1)/2]) {
            intercambiar(actual, (actual-1)/2);
            actual = (actual-1)/2;
        }
    }

    public int poll() {
        if (size == 0) {
            System.out.println("Cola vacía!");
            return -1;
        }
        
        // 1. Guardar el valor a devolver (siempre es el primero)
        int resultado = heap[0];
        
        // 2. Poner el último elemento en la raíz
        heap[0] = heap[size-1];
        size--;
        
        // 3. Reordenar bajando el elemento
        int actual = 0;
        while (true) {
            int izquierdo = 2*actual + 1;
            int derecho = 2*actual + 2;
            int menor = actual;
            
            if (izquierdo < size && heap[izquierdo] < heap[menor]) {
                menor = izquierdo;
            }
            
            if (derecho < size && heap[derecho] < heap[menor]) {
                menor = derecho;
            }
            
            if (menor == actual) break;
            
            intercambiar(actual, menor);
            actual = menor;
        }
        
        return resultado;
    }

    private void intercambiar(int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }
}