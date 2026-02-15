import java.util.Scanner;
import java.math.BigInteger;

/**
 * @author Michael
 * Util class providing recursive methods for Hanoi puzzle
 *
 *  conidtional operators > if else
 *
 * @version 1.0
 */
class HanoiUtil {
    public static void solveHanoi(int n, char from, char to, char aux) {
        if (n == 1) {

        } else {
            solveHanoi(n - 1, from, aux, to);

            solveHanoi(n - 1, aux, to, from);
        }
    }

    // uses newly learned bigint to account for the previous limitation
    public static BigInteger hanoiMovesBigInt(int n){
        return BigInteger.ONE.shiftLeft(n).subtract(BigInteger.ONE);
    }
    // old method, but still useful for smaller numbers??
    public static long hanoiMoves(int n){
        return (1L << n) - 1;
    }

}