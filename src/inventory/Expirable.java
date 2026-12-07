package inventory;

/**
 * Expirable - an INTERFACE. Anything that can expire must say
 * how many days are left and whether it is expiring soon.
 * Author: Abdul
 */
public interface Expirable {
    long daysLeft();
    boolean isExpiringSoon();
}
