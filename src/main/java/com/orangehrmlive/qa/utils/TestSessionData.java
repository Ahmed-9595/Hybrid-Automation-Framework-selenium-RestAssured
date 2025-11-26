package com.orangehrmlive.qa.utils;

public class TestSessionData {
        private static String employeeId;
        private static String empNumber;
        private static String sessionCookie;


        public static void setEmployeeId(String id) { employeeId = id; }
        public static String getEmployeeId() { return employeeId; }


        public static void setEmpNumber(String num) { empNumber = num; }
        public static String getEmpNumber() { return empNumber; }


        public static void setSessionCookie(String cookie) { sessionCookie = cookie; }
        public static String getSessionCookie() { return sessionCookie; }

}
