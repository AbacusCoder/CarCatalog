package dev.teamone.consoleapp.commands;

import dev.teamone.core.AppComand;
import dev.teamone.core.AppModel;

public class PrintCarsCommand implements AppComand {
    private final AppModel appModel;
    public PrintCarsCommand(AppModel appModel) {

        this.appModel = appModel;
    }
    @Override
    public String getDescription() {
        return "Выводит все автомобили в консоль";
    }

    @Override
    public void execute() {
        appModel.getCars().forEach(System.out::println);
    }
}
