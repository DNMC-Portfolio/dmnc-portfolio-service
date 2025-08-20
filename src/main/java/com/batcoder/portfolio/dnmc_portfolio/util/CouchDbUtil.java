package com.batcoder.portfolio.dnmc_portfolio.util;

public final class CouchDbUtil {

    // Private constructor to prevent instantiation
    private CouchDbUtil() {
        throw new UnsupportedOperationException("Utility class");
    }

    /**
     * Builds a Mango query JSON string for CouchDB.
     *
     * @param field the field to query
     * @param value the value to match
     * @param limit the maximum number of results
     * @return the Mango query as a JSON string
     */
    public static String buildMangoQuery(String field, String value, int limit) {
        return String.format("{ \"selector\": { \"%s\": \"%s\" }, \"limit\": %d }", field, value, limit);
    }
}
