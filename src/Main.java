public class Main {
    public static void main(String[] args) {
        // Создаем авторов
        Author author1 = new Author("Лев", "Толстой");
        Author author2 = new Author("Федор", "Достоевский");

        // Создаем книги
        Book book1 = new Book("Война и мир", author1, 1867);
        Book book2 = new Book("Преступление и наказание", author2, 1866);

        // Выводим информацию о книгах
        System.out.println("Книга 1: " + book1.getTitle() +
                ", Автор: " + book1.getAuthor().getFirstName() + " " + book1.getAuthor().getLastName() +
                ", Год: " + book1.getPublicationYear());

        System.out.println("Книга 2: " + book2.getTitle() +
                ", Автор: " + book2.getAuthor().getFirstName() + " " + book2.getAuthor().getLastName() +
                ", Год: " + book2.getPublicationYear());

        // Изменяем год публикации первой книги с помощью сеттера
        book1.setPublicationYear(1869);

        System.out.println("\nПосле изменения года публикации:");
        System.out.println("Книга 1: " + book1.getTitle() +
                ", Автор: " + book1.getAuthor().getFirstName() + " " + book1.getAuthor().getLastName() +
                ", Год: " + book1.getPublicationYear());
    }
}