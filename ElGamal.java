import java.math.BigInteger;
import java.util.Scanner;
public class ElGamal{ 
	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		System.out.println("-----It's an ElGamal generator. It ElGamals-----\n");
		System.out.println("Please input message (m1)");
		BigInteger m = scnr.nextBigInteger();
		System.out.println("Please input p");
		BigInteger p = scnr.nextBigInteger();
		System.out.println("Please input g");
		BigInteger g = scnr.nextBigInteger();
		System.out.println("Please input x");
		BigInteger x = scnr.nextBigInteger();
		System.out.println("Please input r");
		BigInteger r = scnr.nextBigInteger();
		
		//---------------------------- encryption ----------------------------
		// y = g^x mod p
		BigInteger y = g.modPow(x,p);
		
		// k = y^r mod p
		BigInteger k = y.modPow(r,p);
		
		//c1 = g^r mod p
		BigInteger c1 = g.modPow(r,p);
		
		//c2 = m*k mod p
		BigInteger c2 = m.multiply(k).mod(p);
		
		//---------------------------- decryption ----------------------------
		//k2 should equal k1
		//k = c1^x mod p
		BigInteger k2 = c1.modPow(x,p);
		//m2 should equal the initial message
		//m2 = m2 = k^-1 * c2 mod p
		BigInteger m2 = k2.modInverse(p).multiply(c2).mod(p);
		
		//Printing formulas
		System.out.println("\nFormulas:");
		System.out.println("Encryption");
		System.out.println("y = g^x mod p");
		System.out.println(y + " = " + g + "^" + x + " mod " + p);
		
		System.out.println("\nk = y^r mod p");
		System.out.println(k + " = " + y + "^" + r + " mod " + p);
		
		System.out.println("\nc1 = g^r mod p");
		System.out.println(c1 + " = " + g + "^" + r + " mod " + p);
		
		System.out.println("\nc2 = m*k mod p");
		System.out.println(c2 + " = " + m + "*" + k + " mod " + p);

		System.out.println("\n\nPublic key (y, g, p):");
		System.out.println("y = " + y);
		System.out.println("g = " + g);
		System.out.println("p = " + p);

		System.out.println("\nPrivate/secret key (x):");
		System.out.println("x = " + x);
		
		System.out.println("\n\nDecryption");
		
		System.out.println("\nk2 = c1^x mod p");
		System.out.println(k2 + " = " + c1 + "^" + x + " mod " + p);

		System.out.println("\nm2 = k^-1 * c2 mod p");
		System.out.println(m2 + " = " + k + "-1 * " + c2 + " mod " + p);

		
		System.out.println("\nAll values:");
		System.out.println("m1:\t" + m);
		System.out.println("p:\t" + p);
		System.out.println("g:\t" + g);
		System.out.println("x:\t" + x);
		System.out.println("r:\t" + r);
		System.out.println("y:\t" + y);
		System.out.println("k1:\t" + k);
		System.out.println("c1:\t" + c1);
		System.out.println("c2:\t"+ c2);
		System.out.println("k2:\t" + k2);
		System.out.println("m2:\t" + m2);
		
		if(m.compareTo(m2) == 0) {
			System.out.println("m1 (initial message) and m2 (decrypted message) match\n");
		} else {
			System.out.println("Invalid inputs. Please try again\n");//hopefully not my fault
		}
		scnr.close();
		
	}
}