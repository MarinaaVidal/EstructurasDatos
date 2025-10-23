package linkedList;

public class Node {
	
	int value;
	Node next;
	Node prev; 
	
	public Node(int value) {
		this.value=value;
	}
	
	public int getValue() {
		return value;
	}
	
	public void setValue(int value) {
		this.value = value;
	}
	
	public Node getNext() {
		return next;
	}
	
	public void setNext(Node next) {
		this.next = next;
	}
	
	public Node getPrev() {
		return prev;
	}
	
	public void setPrev(Node prev) {
		this.prev=prev;
		
	}
	
	// DEBERES
	
	public void insertAfter (Node node) {
		
		node.next=this.next; // el nuevo nodo apunta a la dirección de después del nodo actual, porque está antes de este. 
		this.next=node; // el nuevo nodo está después del nodo actual. 
		
		

	}
	
	// LISTA DOBLEMENTE ENLAZADA
	
	public void insertBefore (Node node) {
		
		// aquí marcamos las flechas del nodo que insertamos
		
		node.prev=this.prev; // el anterior al nodo que insertamos pasa a ser el que era el anterior al nodo actual.
		node.next=this; // el posterior al que insertamos pasa a ser el nodo actual.
		
		// aquí marcamos las flechas del anterior y el posterior al nodo insertado para que sepa hacia donde apuntan. 
		
		if(this.prev !=  null) {
			this.prev.next=node; 
		}
		
		this.prev=node;
	}
	
	
	// intenta implementar ring buffer.
	
	public void ringBuffer (Node node,  Node [] array) {
		
		int head=0;
		int tail=0;
		

		for(int i=0; i<array.length; i++) {
			if(array[i]!=null) {
				head=i; // nos aseguramos de que head sea la posición del array en el que primero encontramos un valor. 
				break;
			}
		}
		
		for(int j=0; j<array.length; j++) {
			if(array[j]==null) { // nos aseguramos de que la cola es la primera posición vacía del array (donde podremos empezar a añadir nodos).
				tail=j;
			}
		}
		
		
		if(tail != head) { // si la cola y la cabeza no son la misma posición se puede llenar sin tener que eliminar. 
 		
		array[tail]=node;
		tail=(tail+1)%array.length; // así nos aseguramos que es circular. 
		
		}
		
		else if(tail == head) {
			array[head]=null; // eliminamos el valor almacenado en la cabeza para que se pueda sobreescribir 
			array[tail]=node; // almacenamos el valor en la cola
			tail=(tail+1)%array.length; // corremos el valor de la cola 
			head=(head+1)%array.length; // la posición de la cabeza pasa a ser el número siguiente. 
			
		}
		
	
	}
	

}
