package it.uniroma3.diadia;

import java.util.Scanner;

public class IOConsole {

    public void mostraMessaggio(String msg) {
        System.out.println(msg);
    }

    public String leggiRiga() {
        Scanner scanner = new Scanner(System.in);
        return scanner.nextLine();
    }
}