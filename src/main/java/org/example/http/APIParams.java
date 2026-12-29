package org.example.http;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;

public abstract class APIParams {
    protected String language;
    protected String country;
    protected String[] categories;
    protected short type;

    protected String domain;
    protected String author;

    protected short pageNumber;
    protected short pageSize;

    public String getLanguage() {
        return language == null ? "en" : language;
    }

    public String getCountry() {
        return country;
    }

    public String[] getCategories() {
        return categories;
    }

    public String getType() {
        return switch (type) {
            case 1 -> "news";
            case 2 -> "articles";
            case 3 -> "discussion";
            default -> "";
        };
    }

    public String getDomain() {
        return domain;
    }

    public String getAuthor() {
        return author;
    }

    public short getPageNumber() {
        return (short)Math.clamp(pageNumber, 1, 180);
    }

    public short getPageSize() {
        return (short)Math.clamp(pageSize, 1, 300);
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setCategories(String[] categories) {
        this.categories = categories;
    }

    public void setType(short type) {
        this.type = type;
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPageNumber(short pageNumber) {
        this.pageNumber = pageNumber;
    }

    public void setPageSize(short pageSize) {
        this.pageSize = pageSize;
    }

    protected ArrayList<String> getQueries() {
        ArrayList<String> queries = new ArrayList<>();
        queries.add("language=" + getLanguage());
        if (getCountry() != null) {
            queries.add("country=" + getCountry());
        }
        if (getCategories().length != 0) {
            queries.add("category=" + String.join(",", categories));
        }
        if (getType() != null) {
            queries.add("type=" + getType());
        }
        if (getDomain() != null) {
            try {
                queries.add("domain=" + new URI(getDomain()));
            } catch (URISyntaxException e) {
                throw new IllegalArgumentException("Dominio non valido");
            }
        }
        if (getAuthor() != null) {
            queries.add("author=" + getAuthor());
        }
        queries.add("page_number=" + getPageNumber());
        queries.add("page_size=" + getPageSize());
        return queries;
    }

    public abstract String buildQString();
}
