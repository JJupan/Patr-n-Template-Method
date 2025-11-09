package service;


@lombok.ToString
public class WarriorAttackAction<T> extends AttackAction<T> {

    public WarriorAttackAction(T attacker, int baseDamage) {
        super(attacker, baseDamage);
    }

    @Override
    protected void prepare() {
        if (attacker == null) {
            throw new RuntimeException("Attacker es nulo");
        }

        log("el guerrero se prepara para atacar");
    }


    @Override
    protected int calculateDamage() {
        return baseDamage + 5;
    }

    @Override
    protected void execute() {
        log("WarriorAttackAction: golpe físico.");
    }

    @Override
    public String toString() {
        return "WarriorAttackAction{attacker=" + attacker + ", baseDamage=" + baseDamage + "}";
    }
}
