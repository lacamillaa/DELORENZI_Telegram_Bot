package org.example.http;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class APISearchParams extends APIParams {
    protected String keywords;

    protected LocalDateTime start;
    protected LocalDateTime end;

    protected String cursor;

    public String getKeywords() {
        return keywords;
    }

    public LocalDateTime getStart() {
        return start;
    }

    public LocalDateTime getEnd() {
        return end != null ? end : LocalDateTime.now();
    }

    public String getCursor() {
        return cursor;
    }

    public void setKeywords(String keywords) {
        this.keywords = keywords;
    }

    public void setStart(LocalDateTime start) {
        this.start = start;
    }

    public void setEnd(LocalDateTime end) {
        this.end = end;
    }

    public void setCursor(String cursor) {
        this.cursor = cursor;
    }

    @Override
    protected ArrayList<String> getQueries() {
        var queries = super.getQueries();
        if (getKeywords() != null) {
            queries.add("keywords=" + getKeywords());
        }
        if (getStart() != null) {
            queries.add("start_date=" + getStart().atOffset(ZoneOffset.UTC)
                    .format(DateTimeFormatter.ISO_OFFSET_DATE_TIME));
        }
        queries.add("end_date=" + getEnd().atOffset(ZoneOffset.UTC)
                .format(DateTimeFormatter.ISO_OFFSET_DATE_TIME));
        if (getCursor() != null) {
            queries.add("cursor=" + getCursor());
        }
        return queries;
    }

    @Override
    public String buildQString() {
        var queries = this.getQueries();
        return "?" + String.join("&", queries);
    }
}
