package edu.yu.cs.ads;

import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * This class represents the request pipeline that will be used to handle requests
 * and submit them to the appropriate request manager.
 * 
 * Usage: This class is instantiated by the WebApp class, which is the main entry point for the application.
 */
@SuppressWarnings("unused")
public class RequestPipeline {

    /**
     * The classes started and managed by this class instance.
     */
    private final RequestManager requestManager;
    private final UpdateManager updateManager;
    private final APIService apiService;
    
    /**
     * address information for this class instance as well as the site itself.
     */
    private final int portNumber;
    private final InetSocketAddress address;

    /**
     * The blocking queue and thread pool executor that will be used to handle requests sent to the update manager.
     */
    private final BlockingQueue<Runnable> bq = new LinkedBlockingQueue<>();
    private final ThreadPoolExecutor pool = new ThreadPoolExecutor(1, 20, 100, TimeUnit.MILLISECONDS, bq);

    /**
     * the return addresses for requests that come in and out
     */
    private Map<Long, ServerSocket> returnAddresses = new HashMap<>();

    /**
     * This class will be used to manage requests coming into the API, sorting them and forwarding to the appropriate request manager -
     * RequestManager for GET requests, UpdateManager for POST and UPDATE requests.
     */
    public RequestPipeline(int portNumber, int dbGatewayPort) {
        // set own adderss and accesses.
        this.portNumber = portNumber;
        this.address = new InetSocketAddress(portNumber);
        
        // instantiate the API service and start it.
        this.apiService = new APIService(portNumber + 4, new InetSocketAddress(dbGatewayPort), portNumber + 2);
        this.apiService.start();

        // set and start the message-end of the tools
        this.requestManager = new RequestManager(portNumber + 8, this.apiService);
        this.requestManager.start();
        this.updateManager = new UpdateManager(portNumber + 12, this.apiService);
        this.updateManager.start();

        /**
         * This will be used to manage all requests coming into our system to access the database.
         * It will sort the requests and forward them to the appropriate request manager.
         * This will also handle the connection to the database and the request manager.
         */

    }

    /**
     * This method will start the request pipeline running.
     */
    public void start() {
        /**
         * This method will start the request pipeline running.
         * Set a new thread in the thread pool to handle requests coming in from the web app.
         * If (we receive a connection) {
         *   - Check if the request is a request from the web app or a request from the API service.
         *      - If it is a request from the web app, check the request type and forward it to the appropriate request manager:
         *  In the case that it's from the web app, it will be in the form of a WebApp.Request object.
         * if (GET) {
         *    requestManager.handleGetRequest(request);
         * }
         * else if (POST || UPDATE || DELETE) {
         *   updateManager.handlePostRequest(request);
         * }
         * else {
         *   updateManager.handleUpdateRequest(request);
         * }
         */
    }

    /**
     * This method will stop the request pipeline.
     */
    public void stop() {
        this.pool.shutdown();
        /**
         * This method will stop the request pipeline.
         * It will also stop the request manager and update manager, which will handle requests and updates to the API service.
         */
        /**
         * close all the connections to the database and the request manager. 
         */
    }

    /**
     * This method will handle a request on behald of the web app to continue down the piepline towards the actual request handlers.
     */
    private class RequestHandler extends Thread {
        private final InetSocketAddress address;
        private final InetSocketAddress requestPort;
        private final WebApp.Request request;
        private WebApp.RequestType requestType;

        /**
         * The constructore for the request handler. This will be used across the board for all update types, as the request itself will contain the differentiating information.
         * @param address
         * @param requestPort
         * @param request
         */
        public RequestHandler(InetSocketAddress address, InetSocketAddress requestPort, WebApp.Request request) {
            this.address = address;
            this.requestPort = requestPort;
            this.request = request;
            this.requestType = request.getRequestType();

            /**
             * format the data in the way that is suitable based on the request type.
             */
        }

        @Override
        public void run() {
            /**
             * Handle the request here by creating a synchronous connection via TCP/IP to the given address (either the update or request manager),
             * then sending the request to the appropriate request manager.
             * Keep this connection open until the request is complete, where you then pass it back to siteAddress when done.
             * In cases of failure or invalid requests, return an error message to the web app.
             * In cases of success, return the result to the web app.
             */
        }
    }
    
}
