public enum Words {
    WARDROBE("шкаф"),
    SOCK("носок"),
    APPLE("яблоко"),
    LAMP("лампа"),
    NEWSPAPER("газета");

    private final String description;

    Words(String description) {
        this.description = description;
    }

    public String getDescription(){
        return this.description;
    }
}
