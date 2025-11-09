package service;

@lombok.ToString
public abstract class AttackAction<T> {

    protected T attacker;
    protected int baseDamage;

    public AttackAction(T attacker, int baseDamage) {
        this.attacker = attacker;
        this.baseDamage = baseDamage;
    }

    public final void performAttack() {
        try {
            prepare();
            int damage = calculateDamage();
            log("Daño calculado: " + damage);
            execute();
        } catch (Exception e) {
            log("Error durante el ataque: " + e.getMessage());
        }
    }

    public void log(String msg) {
        System.out.println(msg);
    }


    protected abstract void prepare();

    protected abstract int calculateDamage();

    protected abstract void execute();

    @Override
    public String toString() {
        return "AttackAction{attacker=" + attacker + ", baseDamage=" + baseDamage + "}";
    }
}
