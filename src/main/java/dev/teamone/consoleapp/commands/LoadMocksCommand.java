package dev.teamone.consoleapp.commands;

import dev.teamone.core.AppComand;
import dev.teamone.core.AppModel;
import dev.teamone.core.Car;
import dev.teamone.consoleapp.CustomCarList;

public class LoadMocksCommand implements AppComand {
    private final AppModel appModel;

    public LoadMocksCommand(AppModel appModel) {
        this.appModel = appModel;
    }
    @Override
    public String getDescription() {
        return "Вставляет моки в коллекцию";
    }

    @Override
    public void execute() {
        var list = new CustomCarList();

        list.add(new Car("Toyota", "Corolla AE86 Trueno", 100_000));
        list.add(new Car("Mazda", "RX-7", 650_000));
        list.add(new Car("Mazda", "RX-7", 700_000));
        list.add(new Car("Nissan", "R32 GTR", 900_000));
        list.add(new Car("Honda", "Civic", 500_000));
        list.add(new Car("Nissan", "Sil-80", 1100_000));

        appModel.setCars(list);
    }
}
