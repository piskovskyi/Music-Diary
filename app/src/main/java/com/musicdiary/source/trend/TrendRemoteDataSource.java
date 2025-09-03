package com.musicdiary.source.trend;

import androidx.annotation.NonNull;
import com.musicdiary.model.trend.Trend;
import com.musicdiary.model.trend.TrendResponse;
import com.musicdiary.repository.trend.TrendRemoteCallback;
import com.musicdiary.service.MusicAPIService;
import com.musicdiary.service.ServiceLocator;
import com.musicdiary.utils.Constants;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TrendRemoteDataSource extends BaseTrendRemoteDataSource {
    private final MusicAPIService musicAPIService;

    public TrendRemoteDataSource() {
        this.musicAPIService = ServiceLocator.getInstance().getMusicAPIService();
    }

    public void getTrends(String userId, TrendRemoteCallback trendRemoteCallback) {
        Call<TrendResponse> trendResponseCall = musicAPIService.getTrends("us",
                "itunes", "albums");

        trendResponseCall.enqueue(new Callback<TrendResponse>() {
            @Override
            public void onResponse(@NonNull Call<TrendResponse> call,
                                   @NonNull Response<TrendResponse> response) {

                if (response.body() != null && response.isSuccessful()) {
                    List<Trend> trends = response.body().getTrends();
                    trends.forEach(a -> a.setUserId(userId));
                    trendRemoteCallback.onSuccess(new TrendResponse(trends));
                } else {
                    trendRemoteCallback.onFailure(new Exception(Constants.API_KEY_ERROR));
                }
            }

            @Override
            public void onFailure(@NonNull Call<TrendResponse> call, @NonNull Throwable t) {
                trendRemoteCallback.onFailure(new Exception(Constants.RETROFIT_ERROR));
            }
        });
    }
}
