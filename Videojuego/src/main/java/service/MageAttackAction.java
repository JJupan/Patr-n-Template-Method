package service;

public class MageAttackAction<T> extends AttackAction<T> {

    public MageAttackAction(T attacker, int baseDamage) {
        super(attacker, baseDamage);
    }

    @Override
    protected void prepare() {
        if (attacker == null) {
            throw new RuntimeException("Attacker es nulo");
        }

        log("el mago canaliza energía mágica");
    }


    @Override
    protected int calculateDamage() {

        return baseDamage + 10;
    }

    @Override
    protected void execute() {
        log("MageAttackAction: hechizo lanzado");
    }

    @Override
    public String toString() {
        return "MageAttackAction{attacker=" + attacker + ", baseDamage=" + baseDamage + "}";
    }
}
