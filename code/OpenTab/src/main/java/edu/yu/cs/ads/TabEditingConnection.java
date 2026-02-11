package edu.yu.cs.ads;

import java.util.HashSet;
import java.util.Set;

/**
 * This class represents a connection to a tab that is being edited.
 * It is used to keep track of the users who are currently editing the tab,
 * as well as the tab session id and the tab owner.
 * 
 * Usage: This class is instantiated by the UpdateManager, which handles update requests as a whole.
 * 
 * This is saved as data in our system, and is used to keep track of the users who are currently editing the tab.
 * 
 */
public class TabEditingConnection {

    public final boolean live;
    public final String tabSessionId;
    public final String tabOwner;
    private final Set<LoginVerifier.VerificationLog> activeUsers = new HashSet<>();
    
    /**
     * This is what is created when a user is beginning to edit a tab
     */
    public TabEditingConnection(LoginVerifier.VerificationLog userSession, String tabSessionId, boolean live) {
        this.live = live;
        this.tabSessionId = tabSessionId;
        this.tabOwner = userSession.getUser();
        if (live) {
            /**
             * This is to create a new live tab which people can add onto. It must start with a single user. After this, people can decide to join this Connection.
             * this is a live tab, so we need to set up the connection to the live tab
             * this will be done by creating a new TabEditingConnection object and passing it to the API service.
             * This is done in two parts, the first being to update the database to include this tab, 
             * and the second is to have the API service handle the request to open the tab.
             * Set the address to available in the database and open document
             */
            /**
             * We first verify that the user is trying to access a real tab that they have access to.
             * So, make a request to the APIService to verify access and get current data.
             */
            /**
             * if all of that passed...
             * * we can add the user to the active users list, which will be used to keep track of all the users who are currently editing this tab.
             */
            activeUsers.add(userSession);
        }
        else {
            /**
             * we still need to establish this tab as a connection, but we don't need to do anything special for it,
             * as the connection is solely to the user. This is not so important on this end, but since we are passing this into our API
             * service and request manager, we want to make sure that this is clear so that we don't waste computing power on it.
             * Furthermore, having it stored like this allows us to more easily manage the connections and close them when they are no longer needed
             * or permitted, based on user verification.
             */
        }
    }

    /**
     * this method will be used to add a user to the active users list.
     * If the tab in question is live, then we will add the user to the active users list.
     * @param userSession - the session of the user wanting to be accessed
     * @return - true if the user was added, false if the tab is not live or the user is not permitted to access it.
     */
    public boolean addUser(LoginVerifier.VerificationLog userSession) {
        if (this.live) {
            /**
             * We first verify that the user is trying to access a real tab that they have access to.
             * So, make a request to the APIService to verify access and get current data.
             * if all of that passed...
             * we can add the user to the active users list, which will be used to keep track of all the users who are currently editing this tab.
             * otherwise, we return false here and do not add the user to the active users list.
             */
            activeUsers.add(userSession);
            return true;
        }
        else {
            /**
             * if the tab isn't live, then we can't add users at all.
             */
            return false;
        }
    }

    /**
     * this method will be used to get the active users list for the tab.
     * @return - the active users list for the tab.
     */
    public Set<LoginVerifier.VerificationLog> getActiveUsers() {
        return activeUsers;
    }

    /**
     * this method will be used to remove a user from the active users list.
     * @param userSession - the specific session of the user to be removed.
     */
    public void removeUser(LoginVerifier.VerificationLog userSession) {
        if (this.live) {
            activeUsers.remove(userSession);
        }
        if (activeUsers.isEmpty()) {
            /**
             * if the active users list is empty, then we can close the tab and remove it from the database.
             * This will be done by sending a request to the API service to close the tab and remove it from the database.
             * This will also be done by sending a request to the request manager to close the tab and remove it from the database.
             */
        }
    }

}