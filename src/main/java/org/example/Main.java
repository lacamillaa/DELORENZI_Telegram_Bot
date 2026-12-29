package org.example;

import org.example.http.APICaller;
import org.example.http.APILatestParams;

import static java.lang.IO.println;

public class Main {
    static void main() {
        var params = new APILatestParams();
        params.setCategories(new String[]{"environment"});
        println(APICaller.getInstance().searchLatest(params));
    }
}
