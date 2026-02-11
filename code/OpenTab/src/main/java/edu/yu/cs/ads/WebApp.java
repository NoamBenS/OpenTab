package edu.yu.cs.ads;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * This class will be used to manage all requests for the web app. It gets a request, passes it along,
 * and then returns results sent back. It does so with a thread pool, which we give a lot of power to.
 * 
 * It is the "wrapped" class that is instantiated in the OpenTab class.
 */
@SuppressWarnings("unused")
public class WebApp {

    /**
     * the variables that hold the objects you instantiate and "own" in this class.
     */
    private RequestPipeline requestPipeline;
    private LoginVerifier userVerification;

    /**
     * the variables for your own address and access
     */
    private int httpPort;
    private HttpServer server;

    /**
     * the return addresses for the requests that come in - this will be used to return the results of the requests to the
     * appropriate user.
     */
    private Map<Long, ServerSocket> returnAddresses;

    /**
     * the verification map - this holds the verification logs and their statuses.
     */
    private Map<LoginVerifier.VerificationLog, LoginVerifier.VerificationStatus> verificationMap;
    private long VERIFICATION_TIMEOUT_IN_MILLIS = 10_000;
    private long VERIFICATION_CLEANUP_TIMEOUT_IN_MILLIS = 60_000;

    /**
     * Thread pool and blocking queue for handling requests.
     * The numbers provided are arbitrary.
     */
    private final BlockingQueue<Runnable> bq = new LinkedBlockingQueue<>();
    private final ThreadPoolExecutor pool = new ThreadPoolExecutor(1, 20, 100, TimeUnit.MILLISECONDS, bq);
    
    /**
     * the lead of the operation - this class will be starting and stopping the cache and api service, as well as the 
     * request and update managers. It will also be responsible for creating and running the web app classes, including
     * user verification and message pipelines.
     */
    public WebApp(Map<String, InetSocketAddress> addressArgs) {
        /**
         * instantiate all the classes (minus the distrtibuted data store which is always active and must be accessed
         * independently). Use the addressargs passed in from OpenTab to fill the arguments and pass data to related classes
         * for instantiation.
         * Some applications, such as the @LoginVerifier, if done by an external source, would just refer here to the connection
         * object for it.
         */

        /**
         * Since this is going to also be viewed as the turnstile for requests, must isntantiate an HTTPServer with the port
         * provided.
         */

        /**
         * Set a handler for the server, which will be used to handle requests coming in from the web app.
         *  - All requests will be handled here, all within the same threadpool.
         *  - Use the threadpool to handle requests coming in from the web app.
         */
    }

        /**
     * This method will start the web app, including the cache and api service, as well as the request and update managers.
     * While it does not interact with them all directly, it will be responsible for starting and stopping them.
     * It will start collecting requests and passing them along as it sees fit, using HTTPRequest objects.
     */
    public void start() {
        /**
         * Send the commands to open up all the various tier-2 services. From here on, it's all about
         * management and upkeep. This would be called once.
         */
    }

    /**
     * this method will stop the web app.
     * , and will call for the other services it started to stop as well.
     */
    public void stop() {
        /**
         * shut down the tier-2 services. This would really never be called unless you're planning on taking down
         * the entire site for some reason (maintenance, crashes, etc).
         */
    }

    /**
     * this class will be used to handle requests coming into the web app
     */
    private class RequestHandler implements HttpHandler {

        /**
         * this method will handle requests coming into the web app
         */
        @Override
        public void handle(HttpExchange exchange) {
            /**
             * Receive a request here from a user.
             * 
             * if (verifyUser(address of exchange)) {
             * For ACCEPTED status, submit the request to @RequestPipeline for processing.
             * submit a request to the request pipeline for processing.
             * }
             * else {
             * (for a REJECTED status)
             *  send an error message back to the user, and close the connection.
             * }
             * 
             */
        }
    }

    private boolean verifyUser(InetSocketAddress address) {
        /**
         * this method will verify a user by checking the verification map for the user.
         * If the user is not in the map, or the map has an outdated mapping,
         * it will send a request to the login verifier to check if the user is valid.
         * If the user has a valid mapping, return true.
         * If the user is not valid, it will return false.
         */
        return false;
    }

    /**
     * this class will be used to handle requests and format those coming into the web app
     */
    protected class Request {

        private RequestType requestType;
        private String requestData;
        private Long requestId;

        public Request(RequestType requestType, String requestData, Long requestId) {
            this.requestType = requestType;
            this.requestData = requestData;
            this.requestId = requestId;
        }

        public RequestType getRequestType() {
            return requestType;
        }

        public String getRequestData() {
            return requestData;
        }

        public Long getRequestId() {
            return requestId;
        }

        
    }
    
    protected enum RequestType {
        GET,
        POST,
        PUT,
        DELETE
    }

}
