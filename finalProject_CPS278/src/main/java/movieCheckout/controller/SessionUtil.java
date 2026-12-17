package movieCheckout.controller;

import javax.servlet.http.HttpSession;

// Keeps track of which customer is currently "logged in" for this browser session
public final class SessionUtil {

    private static final String ACTIVE_CUSTOMER_KEY = "activeCustomerId";
    private static final int DEFAULT_CUSTOMER_ID = 1;

    private SessionUtil() {
    }

    public static int getActiveCustomerId(HttpSession session) {
        Integer id = (Integer) session.getAttribute(ACTIVE_CUSTOMER_KEY);
        return (id != null) ? id : DEFAULT_CUSTOMER_ID;
    }

    public static void setActiveCustomerId(HttpSession session, int idcustomer) {
        session.setAttribute(ACTIVE_CUSTOMER_KEY, idcustomer);
    }
}