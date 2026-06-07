package Applications.Main;

import Applications.Menu.MenusUsuario;

import java.text.ParseException;

public class Main {
    //Tendo que declarar o Parse aqui também para compilar
    static void main() throws ParseException {
        MenusUsuario menu = new MenusUsuario();
        //Criando um menu para deixar a Main vazia e mais otimizada
        menu.menuUser();
    }
}