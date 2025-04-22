package br.com.lcoutinho;

public class Main {

	public static void main(String[] args) {
		Class<Email> clazz = Email.class;
		
		
		if (clazz.isAnnotationPresent(Tarefa.class)) {
            Tarefa tarefa = clazz.getAnnotation(Tarefa.class);
            System.out.println("Tarefa: " + tarefa.value());
            System.out.println("CPF: " + tarefa.CPF());
        } else {
            System.out.println("A anotação @Tarefa não foi encontrada na classe.");
        }
		
	}

}
