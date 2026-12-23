package shop;

/** Shared state injected into step classes via cucumber-picocontainer. */
public class World {
    public Cart cart;
    public RuntimeException caughtException;
}
