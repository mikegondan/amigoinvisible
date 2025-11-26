//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    // Mensaje de bienvenida y entrada de datos
    System.out.println("¡Bienvenido al juego del Amigo Invisible!");
    System.out.println("¿Cuántos amigos entran en el juego?");
    Scanner scanner = new Scanner(System.in);
    int numeroDeAmigos = scanner.nextInt();
    String[] amigos = new String[numeroDeAmigos];
    // Validar que haya al menos 3 amigos
    if (numeroDeAmigos < 3) {
        System.out.println("Se necesitan al menos 3 amigos para jugar.");
        return;
    }
    for (int i = 0; i < numeroDeAmigos; i++) {
        System.out.println("Introduce el nombre del amigo " + (i + 1) + ":");
        amigos[i] = scanner.next();
    }

    // Lógica para asignar amigos invisibles aleatorios
    boolean[] usado = new boolean[numeroDeAmigos];
    String[] resultado = new String[numeroDeAmigos];

    for (int i = 0; i < numeroDeAmigos; i++) {
        int posAleatoria;
        do {
            posAleatoria = (int) (Math.random() * numeroDeAmigos);
        } while (usado[posAleatoria] || posAleatoria == i);

        usado[posAleatoria] = true;
        resultado[i] = amigos[posAleatoria];
    }

    System.out.println("Las parejas obtenidas son:");
    for (int i = 0; i < numeroDeAmigos; i++) {
        System.out.println(amigos[i] + " -> " + resultado[i]);
    }
}
