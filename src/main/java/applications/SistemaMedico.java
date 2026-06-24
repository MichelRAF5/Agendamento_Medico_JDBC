package applications;

import java.sql.SQLException;

public class SistemaMedico {
    static void main(String[] args) throws SQLException {
        Menu menu= new Menu();

        System.out.println("Bem vindo ao sistema de clínica médica!");
        menu.menuInicial();
    }
}