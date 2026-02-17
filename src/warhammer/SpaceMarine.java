package warhammer;

public class SpaceMarine extends UnitBase{

    private String chapter; // Ultramarines, Blood Angels...
    private int armor; // 0-100

    public SpaceMarine(String name, String faction, int hp) {
        super(name, "Imperium", hp);
        this.chapter = chapter;
        this.armor = clamp(armor, 0, 100);
    }

    public String getChapter() { return chapter; }
    public int getArmor() { return armor; }
    public void setArmor(int armor) {
        this.armor = clamp(armor, 0, 100);
    }
    // Método propio (no está en la interfaz)
    public void bolterBurst() {
        System.out.println(getName() + " dispara una ráfaga de bólter!");
    }
    @Override
    public int attack() {
// daño base + pequeño bonus por armadura alta (ejemplo simple)
        return 12 + (armor >= 70 ? 3 : 0);
    }
    @Override
    public void battleCry() {
        System.out.println(getName() + " (" + chapter + "): For the Emperor!");
    }

    @Override
    public void receiveDamage(int dmg) {

    }

    private int clamp(int v, int min, int max) {
        return Math.max(min, Math.min(max, v));
    }
    @Override
    public String toString() {
        return super.toString() + " SpaceMarine{chapter='" + chapter + "', armor=" + armor + "}";
    }
}

