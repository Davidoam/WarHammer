package warhammer;

import java.util.Objects;

public abstract class UnitBase implements Combatant{
    // Atributos privados
    private String name;
    private String faction;
    private int hp;

    //Constructor --> irá al super de la clase hija
    public UnitBase(String name, String faction, int hp) {
        this.name = name;
        this.faction = faction;
        this.hp = Math.max(0,hp);
    }
    //Getters & Setters
    @Override
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFaction() {
        return faction;
    }

    public void setFaction(String faction) {
        this.faction = faction;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }
    //Métodos comunes para todos
    public void reciveDamage (int dmg){
        if (dmg<0){
            dmg=0;
        }else {
            setHp(this.hp-dmg);
        }
    }
    @Override
    public boolean isAlive() {
        return hp>0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, faction);
    }
    @Override
    public String toString() {
        return "Unit{" +
                "name='" + name + '\'' +
                ", faction='" + faction + '\'' +
                ", hp=" + hp +
                '}';
    }
    // OJO: attack() y battleCry() NO están implementados aquí:
// obligamos a las hijas a definirlos (por eso abstract + implements)
    @Override
    public abstract int attack();
    @Override
    public abstract void battleCry();

    public abstract void receiveDamage(int dmg);
}

