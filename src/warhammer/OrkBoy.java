package warhammer;

public class OrkBoy extends UnitBase{
    private int rage;
    private int waaagh;

    public OrkBoy(String name, String faction, int hp) {
        super(name, "Orks", hp);
        this.rage = clamp(rage, 0, 100);
        this.waaagh = 0;
    }
    public int getRage() { return rage; }
    public int getWaaagh() { return waaagh; }
    public void getAngrier() {
        rage = clamp(rage + 15, 0, 100);
    }
    @Override
    public int attack() {
// cuanto más rage, más pega
        return 8 + (rage / 20); // 0..5 extra
    }
    @Override
    public void battleCry() {
        waaagh++;
        System.out.println(getName() + ": WAAAGH!!! (" + waaagh + ")");
        getAngrier();
    }

    @Override
    public void receiveDamage(int dmg) {

    }

    private int clamp(int v, int min, int max) {
        return Math.max(min, Math.min(max, v));
    }
    @Override
    public String toString() {
        return super.toString() + " OrkBoy{rage=" + rage + ", waaagh=" + waaagh + "}";
    }
}
