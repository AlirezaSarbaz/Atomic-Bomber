package controller;

import javafx.scene.input.MouseEvent;
import model.App;
import view.ProfileMenu;

public class AvatarMenuController {
    public void backToProfileMenu(MouseEvent mouseEvent) throws Exception {
        new ProfileMenu().start(App.getStage());
    }
}
