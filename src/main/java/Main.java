/*
 * File: gula.java
 * Author: B.Nagy Krisztián Károly
 * Copyright: 2026, B.Nagy Krisztián Károly
 * Group: Szoft II
 * Date: 2026-12-02
 * Github: https://github.com/Rhogull
 * Licenc: MIT
 */

//((a*a)*h)/3

import java.util.Scanner;

void main() {
    Scanner scanner= new Scanner(System.in);
    System.out.println("Adja be a gula oldalat");
    int a= Integer.parseInt(scanner.nextLine());

    System.out.println("Adja be a gula magassagat");
    int h= Integer.parseInt(scanner.nextLine());

    System.out.println("A terfogat erteke : ");

    System.out.println(((a*a)*h)/3);
}
