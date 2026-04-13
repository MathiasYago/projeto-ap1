//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Bateria bateria = new Bateria(3000, 60);
    Celular celular = new Celular ("iphone", "max", bateria);
    celular.usar(70);
    celular.carregar();
}
