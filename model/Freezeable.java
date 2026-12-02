package club.model;

public interface Freezeable {
    int MAX_FREEZE_DAYS = 30;

    void freeze(int days) throws FreezeLimitException;

    int getFrozenDays();
}
