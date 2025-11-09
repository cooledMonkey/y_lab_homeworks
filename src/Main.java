import controller.AuditController;
import controller.AuthController;
import controller.ProductController;
import service.AuditService;
import service.AuthService;
import service.ProductService;
import service.impl.AuditServiceImpl;
import service.impl.AuthServiceImpl;
import service.impl.ProductServiceImpl;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    private static AuditService auditService = new AuditServiceImpl();
    private static AuthService authService = new AuthServiceImpl(auditService);
    private static ProductService productService = new ProductServiceImpl(auditService, authService);
    private static AuthController authController = new AuthController(authService);
    private static ProductController productController = new ProductController(productService);
    private static AuditController auditController = new AuditController(auditService);

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String currentString = "";
        while(!currentString.equals("#")){
            if(authController.getCurrentUser().isEmpty()){
                System.out.println("Выберите действие: \nВойти - 1 \nЗарегистрироваться - 2 \nЗакончить сессию - #");
                currentString = sc.nextLine();
                switch (currentString){
                    case "1": {
                        System.out.println("Введите username");
                        String username = sc.nextLine();
                        System.out.println("Введите пароль");
                        String password = sc.nextLine();
                        authController.signIn(username, password);
                        break;
                    }
                    case "2": {
                        System.out.println("Введите username");
                        String username = sc.nextLine();
                        System.out.println("Введите пароль");
                        String password = sc.nextLine();
                        authController.register(username, password);
                        break;
                    }
                }
            }
            else{
                System.out.println("Выберите действие: \nВывести все товары - 1 \nНайти товар по id - 2" +
                        "\nДобавить товар - 3\nУдалить товар - 4\nИзменить товар - 6\nФильровать товары - 6\nАудит - 7" +
                        "\nВыйти из аккаунта - 8\nЗакончить сессию - #");
                currentString = sc.nextLine();
                switch (currentString){
                    case "1": {
                        productController.findAll();
                        break;
                    }
                    case "2": {
                        System.out.println("Введите id товара");
                        String id = sc.nextLine();
                        productController.findById(id);
                        break;
                    }
                    case "3": {
                        System.out.println("Введите название товара");
                        String name = sc.nextLine();
                        System.out.println("Введите категорию товара");
                        String category = sc.nextLine();
                        System.out.println("Введите цену товара");
                        Double price = Double.parseDouble(sc.nextLine());
                        productController.createProduct(name, category, price);
                        break;
                    }
                    case "4": {
                        System.out.println("Введите id товара");
                        String id = sc.nextLine();
                        productController.deleteProduct(id);
                        break;
                    }
                    case "5": {
                        System.out.println("Введите id товара");
                        String id = sc.nextLine();
                        System.out.println("Введите название товара");
                        String name = sc.nextLine();
                        System.out.println("Введите категорию товара");
                        String category = sc.nextLine();
                        System.out.println("Введите цену товара");
                        Double price = Double.parseDouble(sc.nextLine());
                        productController.updateProduct(id, name, category, price);
                        break;
                    }
                    case "6": {
                        System.out.println("если фильтр по определенному критерию не нужен введите \"-\"");
                        System.out.println("Введите название товара");
                        String name = sc.nextLine();
                        System.out.println("Введите категорию");
                        String category = sc.nextLine();
                        System.out.println("Введите минимальную цену товара");
                        String priceMin = sc.nextLine();
                        System.out.println("Введите максимальную цену товара");
                        String priceMax = sc.nextLine();
                        productController.filterProducts(name.equals("-") ? null : name,
                                category.equals("-") ? null : category, priceMin.equals("-") ? null : priceMin,
                                priceMax.equals("-") ? null : priceMax);
                        break;
                    }
                    case "7": {
                        auditController.findAll();
                        break;
                    }
                    case "8": authController.signOut();
                }
            }
        }
        System.out.println("Досвидания!");
    }
}