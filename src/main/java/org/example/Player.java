package org.example;

public class Player {
    private final char symbol;
    private final String name;

    public Player(char symbol) {
        this(symbol, "Player " + symbol);
    }

    public Player(char symbol, String name) {
        this.symbol = symbol;
        this.name = name;
    }

    public char getSymbol() {
        return symbol;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Player{name='" + name + "', symbol=" + symbol + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Player)) return false;
        Player other = (Player) obj;
        return symbol == other.symbol && name.equals(other.name); // << itt AND legyen: &&
    }

    @Override
    public int hashCode() {
        return 31 * Character.hashCode(symbol) + name.hashCode();
    }
}