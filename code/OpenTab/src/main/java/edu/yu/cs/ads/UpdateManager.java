package edu.yu.cs.ads;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.net.InetSocketAddress;
import java.net.ServerSocket;

/**
 * this class will be used to manage all requests for UPDATE and POST requests to the API service.
 * POST and UPDATE requests. This class will forward the return to the API service, continues with work,
 * then forwards the response when received.
 * 
 * Usage: This class is instantiated by the RequestPipeline class.
 */
@SuppressWarnings("unused")
public class UpdateManager {

    /**
     * The apiService that is passed in and will be used to pass requests to and receive responses from.
     */
    private final APIService apiService;

    /**
     * The port number that the update manager will be running on, as well as the address of the InetSocketAddress
     * associated with this class instance.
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
     * the active tabs being edited by users - this will be used to keep track of the tabs that are being edited by users as a pseudo-cache,
     * as well as the timeout for requesting a cache reload.
     */
    private Map<String, TabEditingConnection> activeTabs = new HashMap<>();
    private static final int MAX_TABS_RELOAD_TIME = 1_000;

    /**
     * shutdown boolean.
     */
    private boolean stop = false;

    /**
     * instantiates the update manager - this class will be used to manage all
     * requests to the API service that are
     * POST and UPDATE requests. This class will not return the result to the
     * pipeline, but will instead handle the request
     * directly and return the result to the client.
     */
    public UpdateManager(int portNumber, APIService apiService) {
        this.portNumber = portNumber;
        this.address = new InetSocketAddress(portNumber);
        this.apiService = apiService;
    }

    /**
     * this method will start the update manager.
     */
    public void start() {
        while (!stop) {
            /**
             * loop through and accept requests sent to the given address.
             * The actual loop keeps going, but the requests are handled in the thread pool.
             * if (received connection) {
             *  Reviews the request and determines if it is a request from the web app (Request Pipeline) or a request from the API service.
             *  Passes the connection to the handleRequest method in the former case and the handleAPIResponse method in the latter case.
             *  If passing to the handleMessageReception method, it will also first format the request to be a Result object.
             * }
             */
        }
        /**
         * close anything currently open and exit safely.
         */
    }

    /**
     * this method will stop the update manager.
     */
    public void stop() {
        stop = true;
        /**
         * close anything else currently open and exit safely.
         */
    }

    private Result formatRequest(String request) {
        /**
         * format the request to be a Result object.
         * This will be used to send the request to the API service.
         * This will also be used to send the request to the web app.
         * 
         * This is done by parsing the request and creating a new Result object.
         * Results will be got by breaking down the request into its componenets (the result type and the result data)
         * This doesn't do a ton on its own, but it is a good way to keep the code clean and organized, as well as add a layer of abstraction
         * to our system so that we aren't just dealing with byte arrays and strings. 
         */
        return null;
    }


    /**
     * this method will handle the request sent to the update manager.
     * @param request
     * @return
     */
    public void handleRequest(WebApp.Request request) {
        /**
         * This method will handle the request sent to the update manager.
         * We are only handling requests for POST, UPDATE, and DELETE requests.
         * This will be used to send the request to the API service.
         * 
         * This will also be used to send the request back to the pipeline.
         * Creates a connection to the API service and sends the request to it.
         * Responses will be sent back to the update manager, and handled separately with the handleMessageReception method.
         */
    }

    private void handleAPIResponse(Result request) {
        /**
         * when the request responds here or we get a message from the request pipeline,
         * we handle it accordingly.
         * for (request sent by the request pipeline) {
         *  
         * A  returns us a string return from our database, which is the update log and the current state of the tab, as well
         * as what tab is being edited.
         * If this is not sent, then an error will be sent as well, which the server will have to deal with on their end.
         * 
         * if (the response is not a failure):
         * for (each user in the active users list of the tab) {
         *  get all the users in the active users list of the tab
         *  send the updates to the users
         * }
         */
    }

}
