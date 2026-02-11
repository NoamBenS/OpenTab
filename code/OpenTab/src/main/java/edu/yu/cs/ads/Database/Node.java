package edu.yu.cs.ads.Database;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.net.InetSocketAddress;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

import edu.yu.cs.ads.Result;

/**
 * This class represents a node in a distributed database system. Includes message handling, heartbeat protocol,
 * and leader election. If this happens to be the master node, it will handle these responsibilities (minus message handling) 
 * for the leader.
 * 
 * Usage: Used in a cluster group. Should be passed in and dynamically created by the user separate from the WebApp. Upon instantiation,
 * will begin leader election, and only afterwards begin heartbeat.
 * 
 * Instantiation: Created as a group. Can be created alone, but realistically created by apssing in set of data to a Node factory.
 * Should be done after the gateway is created. 
 */
@SuppressWarnings("unused")
public class Node {

    // private final Logger logger;
    private final Map<Integer, InetSocketAddress> nodes;
    private final int udpPort;
    private final int id;
    private final InetSocketAddress gatewayAddress;
    private final File dataFile;

    private Map<String, Result> data;
    private MasterNode masterNode;
    private boolean isMaster;
    private double lastHeartbeat;
    private Map<Integer, Double> heartbeats;
    private long epoch;
    private int masterID;

    private final BlockingQueue<Runnable> bq = new LinkedBlockingQueue<>();
    private final ThreadPoolExecutor pool = new ThreadPoolExecutor(1, 20, 100, TimeUnit.MILLISECONDS, bq);

    /**
     * instantiates the node.
     * nodes also store data, with some copies being made - this is to ensure that the data is not lost
     */
    public Node(int udpPort, int id, Map<Integer, InetSocketAddress> nodes, InetSocketAddress gatewayAddress) {
        this.udpPort = udpPort;
        this.id = id;
        this.nodes = nodes;
        this.gatewayAddress = gatewayAddress;
        this.masterNode = null; // Placeholder, should be set to the actual master node
        this.isMaster = false; // Placeholder, should be set based on the node's role
        this.dataFile = new File("data_" + id + ".txt"); // Example file name, adjust as needed, and check for existence if this is a recovery node.
    }

    protected enum TYPE {
        MASTER, WORKER, GOSSIP
    }

    /**
     * alternative constructor, used for recovery or for starting the cluster on a larger machine
     * this will be used to recover the node from a file, which will be stored uniformly by all nodes for easier access
     * @param dataFile
     public Node(File dataFile) {
         this.dataFile = dataFile;
         // get the data from the data file and use it to call the constuctor above.
     }
     */

    /**
     * this method will start the node.
     */
    public void run() {
        /**
         * node runs through leader election first (in the case of a new node joining the cluster, or a new cluster being created)
         * then it will start the heartbeat protocol, which will be used to check if the node is alive and well.
         * then it begins the loop of waiting for work via a UDP conenction to the master node.
         */
    }

    /**
     * this method will stop the node.
     */
    public void stop() {
        /**
         * Stop everyhing, close the UDP connections, close the data file, and try to save everything else safely.
         * 
         * Write to logs regarding shutdown. Persist any data in memory to a file if needed.
         */
    }

    /**
     * this method will handle an election - all nodes will start with an election
     */
    private void election() {
        /**
         * this method will handle the election protocol, which will be used to elect a leader node.
         * Runs in a separate thread that will be instantiated in this method.
         * 
         * If sufficient failures exist before the first leader election, then leader election will fail and the node will alert as such. 
         * If, however, failures before leader election are not sufficient to break the leader election, then the node will be able to detect
         * the failures after the election.
         */
    }

    /**
     * this method will handle the heartbeat protocol
     */
    private void heartbeat() {
        /**
         * called every second or so from the run method, this will check if the nodes in the cluster are alive and well.
         * follows a basic gossip heartbeat protocol, where the timeout is around 30 seconds and the clean is up is 60 seconds.
         * 
         */
    }

    private void failover() {
        /**
         * call within heartbeat. If a node is not alive, this method will be called to handle the failover protocol -> meaning calling the 
         * leader (if alive) and asking for it to register a new node.
         * 
         * If the leader died, then used to call election method again.
         */
    }

    /**
     * 
     * ALL THE METHODS BELOW WILL BE CALLED SEPARATELY FROM THE RUN METHOD IN A DEDICATED THREAD FOR THE REQUESTS.
     * 
     * 
     */

    /**
     * this method will handle a GET request
     * @param request
     */
    public void handleGetRequest(String request) {
        /**
         * this method will handle the GET request and return the result to the client.
         * This also handles requests made from other nodes that received get requests from the master node.
         * We use this to propagate all data and gain that "eventual consistencty" we are looking for.
         * 
         * We submit requests to other nodes with this data to confirm that the data is correct and updated. If we get no updates
         * or no response, we will assume that the data is correct and return it to the client.
         * Otherwise, we will try to resolve the data and return the result to the client.
         * 
         * In the case of conflicts, call #ConflictResolution.
         */
    }

    private String ConflictResolution(String data, String receivedData) {
        /**
         * Method for resolving conflicts. Done by comparing the data, and checking the timestamps.
         * If the data is the same, return the data.
         * If the data is different, check the timestamps and return the oldest one, with the changes of the newest one added to it.
         */
        return null;
    }

    /**
     * this method will handle an UPDATE request
     * @param request
     */
    public void handleUpdateRequest(String request) {
        /**
         * this method will handle the UPDATE request and return the result to the client.
         * All nodes receive the update request, but only the ones that are affected by it will
         * run this method and propogate the data, then return the result.
         * Other nodes will just return the acknowledgement.
         */
    }

    /**
     * this method will handle a DELETE request
     * @param request
     */
    public void handleDeleteRequest(String request) {
        /**
         * Pushes forwards deletes from the master node to this individual node.
         * Received via a gossip-like protocol.
         * this method will handle the DELETE request and return the result to the client.
         */
    }

}