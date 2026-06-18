package model;

public enum Size {
    SIGN_IN_MENU_WIDTH(853.5),
    SIGN_IN_MENU_HEIGHT(480),
    SIGN_UP_MENU_WIDTH(600),
    SIGN_UP_MENU_HEIGHT(600),
    PROFILE_MENU_WIDTH(750),
    PROFILE_MENU_HEIGHT(650),
    AVATAR_MENU_WIDTH(750),
    AVATAR_MENU_HEIGHT(650),
    MAIN_MENU_WIDTH(750),
    MAIN_MENU_HEIGHT(650),
    SETTING_MENU_WIDTH(800),
    SETTING_MENU_HEIGHT(800),
    GAME_WIDTH(1138),
    GAME_HEIGHT(640),
    SCORE_BOARD_WIDTH(550),
    SCORE_BOARD_HEIGHT(700),
    PAUSE_MENU_WIDTH(600),
    PAUSE_MENU_HEIGHT(400),
    KEY_MENU_HEIGHT(600),
    KEY_MENU_WIDTH(600);
    private final double size;

    Size(double size) {
        this.size = size;
    }
    public double getSize() {
        return this.size;
    }
}
