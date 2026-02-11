package edu.yu.cs.ads;

import java.net.InetSocketAddress;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * This class represents the API service that will be used to interact with the
 * database and the cache.
 * 
 * Responsibilities include: Handling all requests from the client, forwarding
 * them to the cache or database,
 * and returning the results to the client.
 * 
 * Usage: Instantiated by the Request Manager, which is the first "step" in the app 
 * construction process.
 */
@SuppressWarnings("unused")
public class APIService {

    /**
     * the variables associated with this class instance and its connection address.
     */
    private final int portNumber;
    private final InetSocketAddress address;

    /**
     * the cache access data.
     */
    private final int cachePort;
    private final InetSocketAddress cacheAddress;
    private final Cache cache;

    /**
     * The blocking queue and thread pool executor that will be used to handle
     * requests sent to the APIservice.
     */
    private final BlockingQueue<Runnable> bq = new LinkedBlockingQueue<>();
    private final ThreadPoolExecutor pool = new ThreadPoolExecutor(1, 20, 100, TimeUnit.MILLISECONDS, bq);

    /**
     * this is the interface that the front end will use to interact with the back
     * end
     * it will be a RESTful API, with methods for POST, UPDATE, and GET.
     * the API service will be responsible for interacting with the database and the
     * cache
     * The instance of the API service will be created in the main method of the
     * OpenTab class
     */
    public APIService(int portNumber, InetSocketAddress dbGatewayAddress, int cachePort) {
        this.portNumber = portNumber;
        this.address = new InetSocketAddress(portNumber);

        /**
         * Cache access data
         */
        this.cachePort = cachePort;
        this.cacheAddress = new InetSocketAddress(cachePort);
        this.cache = new Cache(cachePort, dbGatewayAddress);
        this.cache.start(); // Start the cache service

        // Initialize the API service with the given parameters

    }

    /**
     * this methods starts running the API service's server.
     */
    public void start() {
        /**
         * Loop through and accept requests sent to the given address.
         * The actual loop keeps going, but the requests are handled in the thread pool.
         * * if (received connection) {
         * * pool.execute(new APIServiceHandler(request), requestAddress);
         * }
         */
    }

    /**
     * this method stops the API service's server.
     */
    public void stop() {
        // Stop the API service and the cache
        this.cache.stop(); // Stop the cache service
        // Additional cleanup if necessary
    }

    private class APIServiceHandler implements Runnable {
        private final String request;
        private final InetSocketAddress requestAddress;

        /**
         * Accept the request and store it in the cache or access it from the cache.
         * Pass result back to the API service.
         * @param request
         * @param requestAddress
         */
        public APIServiceHandler(String request, InetSocketAddress requestAddress) {
            this.request = request;
            this.requestAddress = requestAddress;
        }

        @Override
        public void run() {
            // Handle the request here via the appropriate method (GET, POST, DELETE, UPDATE)
            // For example:
            // if (request is GET) {
            //     GET(request);
            // } else if (request is POST) {
            //     POST(request);
            // } else if (request is DELETE) {
            //     DELETE(request);
            // } else if (request is UPDATE) {
            //     UPDATE(request);
            // }
            /**
             * uses the connection passed in as the synchronous connection to the API service and holds it while it can.
             */
        }
    }

    /**
     * this method is called when the front end sends a GET request to the API
     * service.
     * This can be used to get information about a tab, or to get information about
     * a user.
     * The way this works internally is by called the caching object which directly
     * handles all GET requests
     * with the database.
     */
    public Result GET(String request) {
        // Call the cach
        return null; // Placeholder, should return the actual result from the cache
    }

    /**
     * this method is called when the front end sends a POST request to the API
     * service.
     * This can be used to add a new tab to the database, or to add a user to the
     * databse.
     */
    public Result POST(String request) {
        // Call the UpdateManager to submit the request
        return null; // Placeholder, should return the actual result from the cache
    }

    /**
     * This method is called when the front end sends a DELETE request to the API
     * service.
     * This can be used to delete a tab, comment, or user from the database.
     */
    public Result DELETE(String request) {
        // Call the UpdateManager to delete the request
        return null; // Placeholder, should return the actual result from the cache
    }

    /**
     * this method is called when the front end sends an UPDATE request to the API
     * service.
     * This can be used to update information about a tab (including updating
     * ratings or adding comments),
     * or to update information about a user.
     */
    public Result UPDATE(String request) {
        // Call the UpdateManager to update the request
        return null; // Placeholder, should return the actual result from the cache
    }

}
