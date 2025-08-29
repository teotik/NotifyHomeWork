package Notify;

public class DuplicateExeption extends RuntimeException {
    public DuplicateExeption(int id) {
        super("[LOG]Exeption Уведомление с id = " + id + " уже существует");
    }
}
