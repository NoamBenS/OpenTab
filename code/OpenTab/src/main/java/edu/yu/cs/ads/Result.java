package edu.yu.cs.ads;

/**
 * This is a data-formatting class that will be used to regulate the data that we submit
 * to and from the API service.
 * 
 * Usage: Created at any point that a class needs to return a result. Usually created at the
 * database gateway, but can be created at any point in the request pipeline.
 */
public class Result {

    /**
     * the data variables that are associated with all Result objects.
     */
    private ResultType resultType;
    private String result;
    private long timeStamp;
    private int id;
    
    /**
     * this is the object formatting that we will use for all responses from the API service.
     * We will handle different terms with enums, and will use this object to return the result of a request.
     */
    public Result(String result, ResultType resultType, long timeStamp) {
        this.result = result;
        this.resultType = resultType;
        this.timeStamp = timeStamp;
    }

    /**
     * this method will return the result of the request.
     * @return the result of the request.
     */
    public String getResult() {
        return result;
    }

    /**
     * this method will return the result type of the request.
     * @return the result type of the request.
     */
    public ResultType getResultType() {
        return resultType;
    }

    /**
     * this method will return the id of the request.
     * @return the id of the request.
     */
    public int getId() {
        return id;
    }

    /**
     * this method will return the time stamp of the request.
     * @return the time stamp of the request.
     */
    public long getTimeStamp() {
        return timeStamp;
    }

    /**
     * enums for different results, including errors
     */
    public enum ResultType {
        USER, TAB, ERROR
    }

}