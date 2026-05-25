package com.mycompany.yapp;

/**
 * Clean regression test suite validating assertion matches directly against criteria targets.
 */
public class YAppTestSuite {

    private static void assertEquals(String expected, String actual, String description) {
        if (expected.equals(actual)) {
            System.out.println("[PASS] " + description);
        } else {
            System.out.println("[FAIL] " + description + "\n  Expected: " + expected + "\n  Actual:   " + actual);
        }
    }

    private static void assertTrue(boolean logicCondition, String description) {
        if (logicCondition) {
            System.out.println("[PASS] " + description);
        } else {
            System.out.println("[FAIL] " + description + " (Expected Truth)");
        }
    }

    private static void assertFalse(boolean logicCondition, String description) {
        if (!logicCondition) {
            System.out.println("[PASS] " + description);
        } else {
            System.out.println("[FAIL] " + description + " (Expected Falsehood)");
        }
    }

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("       RUNNING SYSTEM AUTOMATED TESTING CORE      ");
        System.out.println("==================================================");

        Login userGateway = new Login();
        Message networkGateway = new Message();

        // 1. Pre-seed baseline state setup tracking checks
        userGateway.registerUser("kyl_1", "Ch&&sec@ke99!", "+27836785653");

        // --- IDENTITY FRAMEWORK BOUNDS TESTS ---
        System.out.println("\n--- Testing Module: Security Identity Authentication ---");
        
        assertTrue(userGateway.checkUsername("kyl_1"), "Username format match criteria check");
        assertFalse(userGateway.checkUsername("long_username"), "Username boundary size rule limits check");
        
        assertTrue(userGateway.checkPasswordComplexity("Ch&&sec@ke99!"), "Password requirements complexity validation checking");
        assertFalse(userGateway.checkPasswordComplexity("simple"), "Simple invalid password architecture correctly rejected");
        
        assertTrue(userGateway.checkCellphoneNumber("+27836785653"), "Regex cell checking South Africa standard positive matching rules");
        assertFalse(userGateway.checkCellphoneNumber("0836785653"), "Regex cell structural tracking handling missing codes tracking drops");

        String positiveLogonResult = userGateway.returnLoginStatus(userGateway.loginUser("kyl_1", "Ch&&sec@ke99!"));
        assertEquals("welcome kyle smith, it is great to see you.", positiveLogonResult, "Logon success narrative string format rendering check");

        // --- TELEMETRY SYSTEM TEXT AND HASH FORMAT ENGINE CHECKS ---
        System.out.println("\n--- Testing Module: Message Network Processing Rules ---");
        
        assertEquals("Success, Message ready to send.", networkGateway.validateMessageLength("Hello world text sample"), "Size evaluation boundary logic checks paths");
        
        String dummyTraceId = "0012345678";
        String functionalHashCheck = networkGateway.createMessageHash(dummyTraceId, 1, "hi senate, i miss you");
        assertEquals("00:1:HISENATE", functionalHashCheck, "Hash builder transformation mapping pattern checks rules template matches");

        assertTrue(networkGateway.checkMessageID(networkGateway.generateRandomID()), "Random tracking code sequence validation verification flags checks");
        
        assertEquals("message successfully sent.", networkGateway.sendMessage(1), "Immediate transfer route evaluation check codes");
        assertEquals("Message successfully stored.", networkGateway.sendMessage(2), "Persistence state machine option evaluation response match checking");

        System.out.println("\n==================================================");
        System.out.println("           REGRESSION TESTS SUITE COMPLETE        ");
        System.out.println("==================================================");
    }
}