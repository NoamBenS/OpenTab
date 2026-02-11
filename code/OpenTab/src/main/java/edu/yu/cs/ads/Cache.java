package edu.yu.cs.ads;

import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * This class represents a cache that will be used to store frequently accessed data.
 * 
 * Usage: disconnected from anything user-controlled. This is propagated from requests
 * sent to and from the API service. This class is instantiated in the 
 * APIServce, which is the main user of this class and the one that will be monitoring it
 * for liveness.
 */
@SuppressWarnings("unused")
public class Cache {

    /**
     * the port number and address of the cache.
     */
    private final int portNumber;
    private final InetSocketAddress address;

    /**
     * the database gateway address and port number for connections that aren't cache-applicable.
     */
    private final InetSocketAddress dbGatewayAddress;

    /**
     * our actual cache. An in-memory key-value store of request -> response pairs.
     */
    private final Map<String, Result> cache = new HashMap<>();
    private final PriorityQueue<Result> cachePriority = new PriorityQueue<>(MAX_CACHE_SIZE, new CacheComparator());

    /**
     * The max time that we consider a cache entry to be valid. 
     * If this time is elapsed, we consider the data stale and will need to be reloaded from the database.
     */
    private static final int MAX_CACHE_TIME = 1000;

    /**
     * the max cache size. If it's exceeded, the stalest entry will be removed.
     */
    private static final int MAX_CACHE_SIZE = 10_000;

    /**
     * The blocking queue and thread pool executor that will be used to handle requests sent to the cache.
     */
    private final BlockingQueue<Runnable> bq = new LinkedBlockingQueue<>();
    private final ThreadPoolExecutor pool = new ThreadPoolExecutor(1, 20, 100, TimeUnit.MILLISECONDS, bq);
    
    /**
     * this is the cache that the API service will use to store information that is frequently accessed
     * the cache will be responsible for storing information that is frequently accessed, and for updating that information.
     * This is like a mini-database that is stored in memory, and is used to speed up the process of getting information from the database.
     * The cache will be created in the main method of the OpenTab class
     */
    public Cache(int portNumber, InetSocketAddress dbGatewayAddress) {
        // set the address and port number for the cache
        this.portNumber = portNumber;
        this.address = new InetSocketAddress(portNumber);
        
        // set the database gateway address and port number for connections that aren't cache-applicable.
        this.dbGatewayAddress = dbGatewayAddress;
    }

    /**
     * this method starts the cache's server.
     */
    public void start() { 
        // start the cache server
        // this will be a blocking call that will accept requests from the API service and handle them.
        // The actual loop keeps going, but the requests are handled in the thread pool.
        // if (received get request) {
        //     pool.execute(new CacheHandler(request));
        // }
    }

    /**
     * this method stops the cache's server.
     */
    public void stop() {

    }

    private class CacheHandler implements Runnable {
        private final String request;

        /**
         * Accept the request and store it in the cache or access it from the cache.
         * Pass result back to the API service.
         * @param request
         */
        public CacheHandler(String request) {
            this.request = request;
        }

        @Override
        public void run() {
            /**
             * Handle the request here via the GET method.
             * In an ideal case (cache hit), we will return the result from the cache.
             * Else, we will need to get the data from the database and store it in the cache.
             * If the cache is full, we will need to remove the oldest entry from the cache.
             * If the cache is empty, we will need to get the data from the database and store it in the cache.
             */
        }
    }

    /**
     * This method is called when the front end sends a GET request to the API service.
     * This can be used to get information about a tab, or to get information about a user.
     */
    public Result GET(String req) {
        // check if the request is in the cache
        /**
         * If the request is in the cache and it is not stale data, return the result from the cache.
         * Else, meaning it is not in the cache or it is stale data, we will need to get the data from the database.
         */
        return null;
    }

    private class CacheComparator implements java.util.Comparator<Result> {
        @Override
        public int compare(Result o1, Result o2) {
            /**
             * compare based on the timestamp that was added to the cache. Older timestamp means more likely to get booted.
             */
            return -1;
        }
    }


}
