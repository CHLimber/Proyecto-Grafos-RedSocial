package grafos.utils;
/**
 *
 * @author Limber
 */

public class Bitwise {
    private int x;

    public Bitwise() {
        this.x = 0;
    }

    public void SetBit1(int pos) {
        if (pos >= 1 && pos <= 32) {
            int mask = 1 << (pos - 1);
            x |= mask;
        }
    }

    public void SetBit0(int pos) {
        if (pos >= 1 && pos <= 32) {
            int mask = ~(1 << (pos - 1));
            x &= mask;
        }
    }

    public int GetBit(int pos) {
        if (pos >= 1 && pos <= 32) {
            int mask = 1 << (pos - 1);
            return (x & mask) >>> (pos - 1);
        }
        return 0;
    }

    @Override
    public String toString() {
        StringBuilder S = new StringBuilder();
        for (int i = 32; i >= 1; i--) {
            S.append(GetBit(i));
        }
        return S.toString();
    }

    public String toStringNum() {
        StringBuilder S = new StringBuilder();
        for (int i = 32; i >= 1; i--) {
            if (GetBit(i) != 0) {
                S.append("|").append(i);
            }
        }
        S.append("|");
        return S.toString();
    }

    public int getBit() {
        return x;
    }
}