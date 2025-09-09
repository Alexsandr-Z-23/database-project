Задание
1. Обеспечить себе возможность работы с СУБД через выбранный СУБД клиент.
Варианты СУБД:
	MySQL (рекомендуется) – Workbench (рекомендуется) / Table Plus / phpMyAdmin
	Postgres – Table Plus / pgAdmin
Варианты разворачивания сервера СУБД:
	установка на хостовую систему (локально на компьютер)
	через докер – по сути заготовить конфиги для разворачивания контейнеров
	облачная СУБД
Проверить подключение к серверу СУБД через выбранный клиент.
2. Создать проект Spring-приложения с зависимостями Spring Web, Spring Data JPA и db-driver для соответствующей СУБД. В проекте добавить StatusController:
@RestController
public class StatusController {
    @GetMapping
    public String status() {
        return "server is running";
    }

    @GetMapping("ping")
    public String ping() {
        return "pong";
    }
}
А так же добавить конфиги подключения к БД в application.properties (заменить на свои):
# database connection properties
spring.datasource.url=jdbc:mysql://localhost:3306/users_db_pv324?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=root
spring.jpa.properties.hibernate.show_sql=true

Запустить приложение и проверить:
1) приложение работает, обработчики StatusController работают
2) БД с именем, указанным в application.properties появилась (проверить через SQL-клиент)


<img width="406" height="141" alt="image" src="https://github.com/user-attachments/assets/2ea72eaf-9933-45ef-9975-f5f491b2748d" />
<img width="448" height="272" alt="image" src="https://github.com/user-attachments/assets/3c187f55-7c60-4f12-ab46-92b43111decb" />
