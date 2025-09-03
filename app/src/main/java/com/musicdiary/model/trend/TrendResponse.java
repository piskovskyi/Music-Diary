package com.musicdiary.model.trend;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class TrendResponse {

    @SerializedName("trending")
    public List<Trend> trends;

    public TrendResponse(){}

    public TrendResponse(List<Trend> trends) {
        this.trends = trends;
    }

    public List<Trend> getTrends() {
        return trends;
    }

    public void setTrends(List<Trend> trends) {
        this.trends = trends;
    }
}
