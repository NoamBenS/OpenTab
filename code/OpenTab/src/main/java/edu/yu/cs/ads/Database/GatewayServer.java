package edu.yu.cs.ads.Database;

import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import edu.yu.cs.ads.Result;

/**
 * This class represents the gateway server in a distributed database system. It is intantiated first with the server and is the first point of contact for all requests.
 * 
 * Responsibilities include: Handling all requests from the client, forwarding them to the leader,
 * and returning the results to the client.
 * 
 * Usage: Instantiated by the web app manager, which is the first point of contact for all requests.
 * 
 * Instantiation: Pass in the id of the node, the map of nodes, the UDP port, and the gateway address.
 * This will create a new gateway server to handle all requests.
 * 
 * This class will also use an observer node to access the rest of the info and keep track of the cluster health and leader aliveness.
 */
@SuppressWarnings("unused")
public class GatewayServer {

    /**
     * the map of requests being handled
     */
    private final Map<String, InetSocketAddress> requests;

    /**
     * the ports being handled by the gateway server
     */
    private final int udpPort;
    private final int tcpPort;

    /**
     * the observer node to access the rest of the info of the nodes by.
     */
    private final Node observer;
    private final boolean stop = false;

    
    private final BlockingQueue<Runnable> bq = new LinkedBlockingQueue<>();
    private final ThreadPoolExecutor pool = new ThreadPoolExecutor(1, 20, 100, TimeUnit.MILLISECONDS, bq);
    
    /**
     * instantiates the gateway server - this is the head for all requests to the database. It will handle all requests
     * and will return the result to the requesting body.
     */
    public GatewayServer(int httpPort, Map<Integer, InetSocketAddress> nodes) {
        this.tcpPort = httpPort + 2;
        this.udpPort = httpPort + 4;
        this.requests = new HashMap<>();

        // set the node to observer and add it to the cluster
        this.observer = new Node(httpPort + 1, 0, nodes, new InetSocketAddress("localhost", httpPort + 3));

        /**
         * Also set here: the thread pool executor and handler that will be used to handle requests sent to the gateway server.
         * This, as well as the request handler itself, will be used to handle requests to the gateway.
         */
    }

    /**
     * this method will start the gateway server.
     */
    public void run() {
        while (!stop) {
            // Start the server and listen for requests on the specified ports
            // Example: start listening on tcpPort, and udpPort
            // Use a thread pool to handle incoming requests concurrently
            // Implement logic to handle different types of requests (GET, POST, etc.)
            // Forward requests to the master node or worker nodes as needed
        }
    }

    /**
     * this method will stop the gateway server.
     */
    public void stop() {
        // Stop the server and release any resources
        // Example: close sockets, stop threads, etc.
        // Clean up any remaining requests or connections
        // Notify the master node of shutdown if necessary
    }

    private class RequestHandler implements Runnable {
        private final String request;

        public RequestHandler(String request) {
            this.request = request;
        }

        @Override
        public void run() {
            /**
             * establish a UDP connection to the master node and send the request.
             * wait for the response synchronously, checking every now and then if the request was received and the master node is still alive.
             * Also, check if the master node is the leader, and if not, update the request to the new leader.
             * 
             * Upon reception of the result from the cluster, the master adds the request as a RESULT object and sends that forwaard.
             */
        }
    }

    /**
     * handles updating the leader in case of a failure, and will also reroute work to the new leader.
     */
    private void updateLeader() {
        /**
         * check the observer node set and see if the leader is still alive, if there is currently a leader election,
         * and if the leader is not alive, update the request to the new leader.
         */
    }

}