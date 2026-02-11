package edu.yu.cs.ads;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.util.Map;
import java.util.concurrent.Executors;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

/**
 * This class will be used to verify logins and sessions.
 * 
 * Usage: Instantiated by the WebApp class, separate from other core classes of the system.
 * This is done because login verification and validation is a first-line operation and needs to 
 * be monitored and handled separately.
 */
@SuppressWarnings("unused")
public class LoginVerifier {

    /**
     * the HTTPServer and port number for this server.
     */
    private HttpServer server;
    private int portNumber;

    /**
     * the verification map - this holds the verification logs and their
     * statuses.
     * 
     * also, the active tabs map - to speed up the process of verifying logins and user sessions.
     */
    private Map<VerificationLog, VerificationStatus> verificationMap;
    private long VERIFICATION_TIMEOUT_IN_MILLIS = 10_000;
    private long VERIFICATION_CLEANUP_TIMEOUT_IN_MILLIS = 10_000;
    
    private Map<String, TabEditingConnection> activeTabs;

    /**
     * the stop boolean.
     */
    private boolean stop = false;

    /**
     * this class will be used to verify logins and sessions
     */
    public LoginVerifier(int port) throws IOException {
        /**
         * open a server socket on the given port, and set up a connection to the
         * database.
         */
        this.portNumber = port;
        HttpServer server = HttpServer.create(new InetSocketAddress(this.portNumber), 0);
        // example of a handler and the thread pool accompanying it - this will be used
        // to handle requests coming in from the web app.
        this.server.createContext("/verify", new VerificationHandler());
        this.server.setExecutor(Executors.newFixedThreadPool(10));
    }

    /**
     * this method will start the server and begin listening for requests.
     */
    public void start() {
        this.server.start();
        /**
         * this will start the server and begin listening for requests.
         * This will also monitor and incrementally clean up the verification map,
         * which will be used to keep track of all the users who are currently logged
         * in.
         * 
         */
    }

    /**
     * this method will stop the server and close the connection to the database.
     */
    public void stop() {
        this.server.stop(0);
        /**
         * this will stop the server and close the connection to the database.
         * This will also stop the request manager and update manager, which will handle requests and updates to the API service.
         */
    }

    /**
     * The handler for if you ask for election status
     */
    private class VerificationHandler implements HttpHandler {
        /**
        * The handler for if you ask for election status
        */
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            // handle the request here.
        }
    }

    /**
     * this method will verify a login - does so by requesting data confirmation
     * from the database
     * puts in the request upon login attempt. If the login is successful, it will
     * return true, otherwise false.
     * 
     * @param username
     * @param password
     * @return
     */
    public boolean verifyLogin(String username, String password) {
        // check if the username and password are valid based on the database - done by
        // sending a request to the database via the API handler and checking the
        // response.
        return false;
    }

    /**
     * this method will verify a session
     * 
     * @param sessionID
     * @return
     */
    public boolean verifySession(String sessionID) {
        /**
         * this will be done by checking the session ID against the database and seeing
         * if it is valid.
         * If it is valid, we will return true, otherwise false.
         * If not, recheck the validity of the user associated and see if we can use it
         * to renew the session.
         * If the user is not valid, we will return false and reject the request.
         */
        /**
         * By default, sessions will be kept in the system until cleaned up, so we will
         * not worry about cycling responses and trying to deal with
         * clients sending repeat requests thinking the server didn't get the first one.
         */
        return false;
    }

    /**
     * This method includes "save data" of verifications in the form of a log of the
     * data,
     * which will be used to keep track of the verification status of the user.
     */
    protected class VerificationLog {

        private String sessionId;
        private String user;
        private long timeStamp;
        private VerificationStatus status;

        protected VerificationLog(String sessionId, String user, long TimeStamp) {
            this.sessionId = sessionId;
            this.user = user;
            this.timeStamp = TimeStamp;
            /**
             * set the session status as active by default, and set the time stamp to the
             * current time.
             * This will be used to check if the session is still valid or not.
             */
        }

        public String getSessionId() {
            return sessionId;
        }

        public String getUser() {
            return user;
        }

        public long getTimeStamp() {
            return timeStamp;
        }

    }

    protected enum VerificationStatus {
        REJECTED, ACTIVE
    }
}
