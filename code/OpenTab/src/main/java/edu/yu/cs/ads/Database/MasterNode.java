package edu.yu.cs.ads.Database;

import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;


/**
 * This class represents the master node in a distributed database system.
 * 
 * Responsibilities include: Answering all requests from the gateway, handling write requests,
 * managing read requests sent to other nodes, and maintaining the state of the cluster.
 * 
 * It also handles spawning new nodes in the case of high load, and managing the data stored in the cluster.
 * 
 * Usage: Instantiated by the server cluster in addition to a regular worker node. Not to be started by the user directly,
 * though technically possible.
 * 
 * Instantion: Pass in the id of the node, the map of nodes, the UDP port, and the gateway address. This will create a new master node to "pair"
 * with an existing worker node. Worker node becomes removed from workflow and these two threads begin to work together. Worker now becomes
 * the heartbeat monitor and meta data manager for the master.
 */
@SuppressWarnings("unused")
public class MasterNode {
    
    private Logger logger;
    private final Map<Integer, Node> nodes;
    private final int id;
    private final int gatewayPort;
    private final long epoch;
    private final int udpPort;
    private final InetSocketAddress gatewayAddress;
    private final Node owner;

    private final BlockingQueue<Runnable> bq = new LinkedBlockingQueue<>();
    private final ThreadPoolExecutor pool = new ThreadPoolExecutor(1, 20, 100, TimeUnit.MILLISECONDS, bq);

    /**
     * instantiates the master node - this is the head for all requests to the database.
     * It handles what nodes store what data and pass along updates and posts to it as well. New data is passed on to nodes that it chooses.
     * Also updates the gatewayserver of its existence.
     */
    public MasterNode(int id, Map<Integer, Node> nodes, long epoch, int udpPort, InetSocketAddress gatewayAddress, Node owner) {
        this.id = id;
        this.nodes = nodes; // Placeholder, should be set to the actual nodes map
        this.epoch = epoch; // Placeholder, should be set to the actual epoch time
        this.gatewayPort = gatewayAddress.getPort(); // Placeholder, should be set to the actual gateway port
        this.udpPort = udpPort; // Placeholder, should be set to the actual UDP port
        this.gatewayAddress = gatewayAddress; // Placeholder, should be set to the actual gateway address
        this.owner = owner; // Passed in with instantation, refers to the node that was voted leader and owns this instance.
        /**
         * begins a new master node which will be the head of the clsuter
         */
    }

    /**
     * this method will stop the master node.
     */
    public void stop() {
        /**
         * shut down own server. Log the shutdown, including any currently-working tasks, and exit gracefully.
         * this will also close the thread pool and all threads that are currently running.
         */
    }

    /**
     * this method will start the master node.
     */
    public void run() {
        /**
         * runs through a loop and accepts requests sent to the given address.
         * requests can be: TCP from gateway or UDP from nodes.
         * 
         * If it is from the gateway, use threadPool to answer in the case of a write / delete.
         * If request is of type read, pass onto the worker nodes and return the result.
         * 
         * the actual loop keeps going, but the requests are handled in the thread pool.
         * 
         * Occasionally checks the heartbeat of the owner. If no response, dies. We want to be sure that the master node is alive and well.
         * If this was just a case of network delay, then the owner will be able to start a new instance. However, if the master is dead,
         * then we risk the possibility of this master still being leader and not giving up control of the cluster.
         */
    }

    /**
     * method to be called from within the event loop if the calling node notices a failure in the cluster.
     */
    public void handleFailures() {
        /**
         * first must check that this was called only by the owner of this instance.
         * 
         * then, receive message and handle.
         * In the case of worker node failure, remove it from the cluster and update the cluster state.
         * Then, broadcast the new cluster state to all nodes, awaiting confirmation from them before proceeding.
         */
    }

    /**
     * this method handles all request types, as it just forwards to the worker nodes and serves as a further buffer.
     */
    public void handleRequest() {
        /**
         * use round-robin to access the nodes and passs along the request to the appropriate node. Cycles through them.
         * create a udp connection and send the request to the node. await for responses only at the loop, so this is done relatively asynchronous.
         */
    }

     /**
     * this method will handle a POST request
     * This can ONLY be done at the master node level.
     * Sends the request to be ahndled at the associated worked node for this master.
     * Handles the request as a majority 2-phase commit.
     * @param request
     */
    private void handlePostRequest(String request) {
        /**
         * this method will handle the POST request and return the result to the client.
         * 
         * After propogating to this node, it will send the POST to the worker nodes via UDP gossip.
         * It will then wait for responses from workers to confirm that the request was successful.
         * 
         * This allows for the "eventual consistency" we're looking for.
         */
    }

    private void handleDeleteRequest(String request) {
        /**
         * this method will handle the DELETE request and return the result to the client.
         * 
         * After propogating to this node, it will send the DELETE to the worker nodes via UDP gossip.
         * It will then wait for responses from workers to confirm that the request was successful.
         */
    }   
}
