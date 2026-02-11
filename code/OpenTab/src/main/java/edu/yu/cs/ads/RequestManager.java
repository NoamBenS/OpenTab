package edu.yu.cs.ads;

import java.net.InetSocketAddress;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * This class represents a request manager that will be used to handle requests.
 * The request manager specifically handles GET requests and forwards them to the API service.
 * 
 * Usage: This class is instantiated by the RequestPipeline class, which is the main entry point for the application.
 */
@SuppressWarnings("unused")
public class RequestManager {

    /**
     * The port number and address of the request manager.
     * a
     */
    private final int portNumber;
    private final InetSocketAddress address;
    
    /**
     * The API service that is passed in and will be used to pass requests to and receive responses from.
     */
    private final APIService apiService;

    /**
     * The blocking queue and thread pool executor that will be used to handle requests sent to the request manager.
     */
    private final BlockingQueue<Runnable> bq = new LinkedBlockingQueue<>();
    private final ThreadPoolExecutor pool = new ThreadPoolExecutor(1, 20, 100, TimeUnit.MILLISECONDS, bq);

    /**
     * the stop boolean.
     */
    private boolean stop = false;

    /**
     * instantiates the request manager - this class will be used to manage all requests to the API service that are
     * GET requests. It does not return them to the request pipeline.
     * Instead, it will handle them directly and return the result to the client.
     */
    public RequestManager(int portNumber, APIService apiService) {
        this.portNumber = 0; // Placeholder, should be set to the actual port number
        this.address = new InetSocketAddress(portNumber);
        this.apiService = apiService;
    }

    /**
     * this method will start the request manager.
     */
    public void start() {
        /**
         * Loop through and accept requests sent to the given address.
         * The actual loop keeps going, but the requests are handled in the thread pool.
            * if (received get request) {
            *     pool.execute(new RequestHandler(request));
            * }
         */
    }

    /**
     * this method will stop the request manager.
     */
    public void stop() {
        this.stop = true;
        // Close any resources or connections if necessary
    }

    private class RequestHandler implements Runnable {
        private final String request;

        public RequestHandler(String request) {
            this.request = request;
        }

        @Override
        public void run() {
            // Handle the request here
            handleGetRequest(request);
        }
    }

    private void handleGetRequest(String request) {
        /**
         * here we deal with handling the requests by submitting it to the API service and waiting synchronously for the result.
         * This is a blocking call, so we will wait for the result to come back from the API service.
         */
        this.apiService.GET(request);
    }
    
}
