package com.example;

import java.io.IOException;

public class clearTerminal {
    public static void clear() {
        try {
            final String os = System.getProperty("os.name");

            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                // Linux, Mac, etc.
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (final IOException | InterruptedException e) {
            // Se der erro, imprime várias linhas para simular a limpeza
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }
}
