package test;

import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;

public class TestRunner {
    public static void main(String[] args) {
        System.out.println("===== DÉMARRAGE DES TESTS =====");

        Class<?>[] testClasses = {
            FileAttenteTest.class,
            ListeProgrammesTest.class,
            MemoireTest.class,
            ProgrammeRedCodeTest.class,
            UniteControlleTest.class
        };

        for (Class<?> testClass : testClasses) {
            System.out.println("\n--- Tests de : " + testClass.getSimpleName() + " ---");
            Result result = JUnitCore.runClasses(testClass);

            for (Failure failure : result.getFailures()) {
                System.out.println("❌ Échec : " + failure.toString());
            }

            if (result.wasSuccessful()) {
                System.out.println("✅ Succès : Tous les tests ont réussi (" + result.getRunCount() + ")");
            } else {
                System.out.println("❗ " + result.getFailureCount() + " échec(s) sur " + result.getRunCount() + " test(s).");
            }
        }

        System.out.println("\n===== FIN DES TESTS =====");
    }
}
