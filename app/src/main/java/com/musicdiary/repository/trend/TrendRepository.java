package com.musicdiary.repository.trend;

import com.musicdiary.model.trend.Trend;
import com.musicdiary.model.trend.TrendResponse;
import com.musicdiary.model.Result;
import com.musicdiary.repository.OperationCallback;
import com.musicdiary.repository.RepositoryCallback;
import com.musicdiary.source.trend.BaseTrendLocalDataSource;
import com.musicdiary.source.trend.BaseTrendRemoteDataSource;

import java.util.List;

public class TrendRepository {
    private final BaseTrendRemoteDataSource trendRemoteDataSource;
    private final BaseTrendLocalDataSource trendLocalDataSource;

    public TrendRepository(BaseTrendRemoteDataSource trendRemoteDataSource,
                           BaseTrendLocalDataSource trendLocalDataSource) {

        this.trendRemoteDataSource = trendRemoteDataSource;
        this.trendLocalDataSource = trendLocalDataSource;
    }


    public void getTrend(boolean isConnected, String userId, RepositoryCallback repositoryCallback) {
        if (isConnected) {
            trendRemoteDataSource.getTrends(userId, new TrendRemoteCallback() {
                @Override
                public void onSuccess(TrendResponse trendResponse) {
                    insertTrends(trendResponse.trends, result -> trendLocalDataSource.getTrends(userId, new TrendLocalCallbackAdapter(repositoryCallback, true)));
                }

                @Override
                public void onFailure(Exception exception) {
                    trendLocalDataSource.getTrends(userId, new TrendLocalCallbackAdapter(repositoryCallback));
                }
            });
        }
        else {
            trendLocalDataSource.getTrends(userId, new TrendLocalCallbackAdapter(repositoryCallback));
        }
    }


    public void insertTrend(Trend trend, RepositoryCallback repositoryCallback) {
        trendLocalDataSource.insertTrend(trend, new OperationCallback(repositoryCallback));
    }

    public void insertTrends(List<Trend> trends, RepositoryCallback repositoryCallback) {
        trendLocalDataSource.insertTrends(trends, new OperationCallback(repositoryCallback));
    }

    public void updateTrend(Trend trend, RepositoryCallback repositoryCallback) {
        trendLocalDataSource.updateTrend(trend, new OperationCallback(repositoryCallback));
    }

    public void deleteTrend(Trend trend, RepositoryCallback repositoryCallback) {
        trendLocalDataSource.deleteTrend(trend, new OperationCallback(repositoryCallback));
    }



    private static class TrendLocalCallbackAdapter implements TrendLocalCallback {
        private final RepositoryCallback repositoryCallback;
        private final boolean isFromRemote;

        public TrendLocalCallbackAdapter(RepositoryCallback repositoryCallback) {
            this.repositoryCallback = repositoryCallback;
            this.isFromRemote = false;
        }

        public TrendLocalCallbackAdapter(RepositoryCallback repositoryCallback, boolean isFromRemote) {
            this.repositoryCallback = repositoryCallback;
            this.isFromRemote = isFromRemote;
        }

        @Override
        public void onSuccess(List<Trend> trends) {
            Result.TrendSuccess result = new Result.TrendSuccess(new TrendResponse(trends), isFromRemote);
            repositoryCallback.onComplete(result);
        }

        @Override
        public void onFailure(Exception exception) {
            Result.Error resultError = new Result.Error(exception.getMessage());
            repositoryCallback.onComplete(resultError);
        }
    }
}