package edu.yu.cs.ads;

import java.util.HashMap;
import java.util.Map;
import java.net.InetSocketAddress;
import java.net.ServerSocket;

/**
 * This class will be used to start the OpenTab site.
 * 
 * General start-up is based on a config file that details how to start the site.
 */
@SuppressWarnings("unused")
public class OpenTab {

    /**
     * the web app instance that connects all our tier 2 systems together for one "instance" of the site.
     */
    private static WebApp webApp;

    /**
     * create the instance of the site, which gets the ball rolling for everything else.
     * The database should be run separately on its own - and exists without need for the site directly.
     * 
     * While this won't be considered the front end as well, we will use this class to interact with the website as if it were the front end,
     * and will use the API service to interact with the back end. We will also use this class to create and run the web app classes, including
     * user verification and message pipelines.
     */ 
    public static void main(String[] args) {
        // check the config file to see the information needed to start the site.
        webApp = new WebApp(new HashMap<String, InetSocketAddress>());
    }

    /**
     * this method starts the opentab site
     */
    public void run() {
        webApp.start();
    }

    /**
     * this method stops the opentab site
     */
    public void stop() {
        webApp.stop();
    }
    
}