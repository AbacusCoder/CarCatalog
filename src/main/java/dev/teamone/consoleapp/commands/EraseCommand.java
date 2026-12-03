package dev.teamone.consoleapp.commands;

import dev.teamone.consoleapp.CustomCarList;
import dev.teamone.core.AppComand;
import dev.teamone.core.AppModel;

public class EraseCommand implements AppComand {
    private AppModel appModel;
    public  EraseCommand(AppModel appModel) {

        this.appModel = appModel;
    }
    @Override
    public String getDescription() {
        return "Очищает коллекцию автомобилей.";
    }

    @Override
    public void execute() {
        appModel.setCars(new CustomCarList());
    }
}
