package com.ldpst.beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ShootHandlerBean implements Serializable {
    private List<ShootResult> results = new ArrayList<>();

    public ShootHandlerBean() {
    }

    public void add(ShootResult shootResult) {
        results.add(shootResult);
    }

    public void clear() {
        results = new ArrayList<>();
    }

    public List<ShootResult> getResults() {
        return results;
    }

    public void setResults(List<ShootResult> results) {
        this.results = results;
    }
}
