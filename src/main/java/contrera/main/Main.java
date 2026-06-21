package contrera.main;

import contrera.framework.FrameworkMenu;

public class Main {

    public static void main(String[] args) {
        String pathConfiguracion = "acciones.config";

        FrameworkMenu framework = new FrameworkMenu(pathConfiguracion);
        framework.iniciar();
    }
}