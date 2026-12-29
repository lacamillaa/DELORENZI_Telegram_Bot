package org.example.http;

public class APILatestParams extends APIParams {
    @Override
    public String buildQString() {
        var queries = super.getQueries();
        return "?" + String.join("&", queries);
    }
}
