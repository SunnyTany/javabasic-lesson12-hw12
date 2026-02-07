package app;

public class Car {

    public void start() {
        startElectricity();
        startCommand();
        startFuelSystem();
        System.out.println("Автомобіль успішно заведено!");
    }

    private void startElectricity() {
        System.out.println("Запуск електроніки...");
    }

    private void startCommand() {
        System.out.println("Перевірка систем керування...");
    }

    private void startFuelSystem() {
        System.out.println("Подача палива...");
    }
}