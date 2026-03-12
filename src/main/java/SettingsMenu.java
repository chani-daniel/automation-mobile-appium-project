public enum SettingsMenu {
    NETWORK_INTERNET("Network & internet"),
    CONNECTED_DEVICES("Connected devices"),
    APPS_NOTIFICATIONS("Apps & notifications"),
    BATTERY("Battery"),
    DISPLAY("Display"),
    SOUND("Sound"),
    STORAGE("Storage"),
    SECURITY_LOCATION("Security & location"),
    USERS_ACCOUNTS("Users & accounts"),
    ACCESSIBILITY("Accessibility"),
    GOOGLE("Google"),
    SYSTEM("System");

    private final String menuText;

    SettingsMenu(String menuText) {
        this.menuText = menuText;
    }

    public String getMenuText() {
        return menuText;
    }
}