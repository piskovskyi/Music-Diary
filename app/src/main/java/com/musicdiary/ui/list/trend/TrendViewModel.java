package com.musicdiary.ui.list.trend;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.musicdiary.model.trend.Trend;
import com.musicdiary.model.Result;
import com.musicdiary.repository.trend.TrendRepository;

public class TrendViewModel extends ViewModel {

    private final TrendRepository trendRepository;
    private final MutableLiveData<Result> trendAllMutableLiveData;
    private final MutableLiveData<Result> trendOperationsMutableLiveData;
    private final String userId;

    public TrendViewModel(TrendRepository trendRepository, String userId) {
        this.trendRepository = trendRepository;
        this.trendAllMutableLiveData = new MutableLiveData<>();
        this.trendOperationsMutableLiveData = new MutableLiveData<>();
        this.userId = userId;
    }



    public MutableLiveData<Result> getTrendAllMutableLiveData() {
        return trendAllMutableLiveData;
    }

    public MutableLiveData<Result> getTrendOperationsMutableLiveData() {
        return trendOperationsMutableLiveData;
    }


    public void getAllTrends(boolean isConnected) {
        trendRepository.getTrend(isConnected, userId, trendAllMutableLiveData::postValue);
    }


    public void updateTrend(Trend trend) {
        trendRepository.updateTrend(trend, trendOperationsMutableLiveData::postValue);
    }


    public void insertTrend(Trend trend) {
        trendRepository.insertTrend(trend, trendOperationsMutableLiveData::postValue);
    }


    public void deleteTrend(Trend trend) {
        trendRepository.deleteTrend(trend, trendOperationsMutableLiveData::postValue);
    }


}
