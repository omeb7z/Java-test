package exo1;
import java.util.Scanner;

public class TestEtudiant {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("entrer le premier nombre");
		int A = sc.nextInt();
		
		System.out.println("entrer la deuxime nombre");
		int B = sc.nextInt();
		
		int somme = A + B ;
		System.out.println("la somme egale = " + somme);
		sc.close();
	}

}


package exo1;
import java.util.Scanner;

public class TestEtudiant {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("entrer le premier nombre");
		int A = sc.nextInt();
		
		System.out.println("entrer la deuxime nombre");
		int B = sc.nextInt();
		
		int somme = A + B ;
		int soustraction = A - B;
		int multiplication = A * B ;
		double division = (double) A / B ;
		int modulo = A % B;
		System.out.println("la somme egale = " + somme);
		System.out.println("la sous egale = " + soustraction);
		System.out.println("la multip egale = " + multiplication);
		System.out.println("la Div egale = " + division);
		System.out.println("le reste Div egale = " + modulo);
		sc.close();
	}

}
package exo1;
import java.util.Scanner;

public class TestEtudiant {

	public static void main(String[] args) {
		System.out.println("you are in guess number game");
		Scanner sc = new Scanner(System.in);
		int A = 11;
		int B = 0;
		 int compteur = 0;
		while( B != A ) {
			System.out.println("enter a number  100>number>1");
			  B = sc.nextInt();
				if (B > A) {
					System.out.println("plus grand ");
					compteur++;
				}else if ( B < A ) {
					System.out.println("plus petit ");
					compteur++;
				}else {
					System.out.println("tres bien");
					System.out.println("tu a fais " +compteur++ + " de fois");	
			}
		}	
	}}