package com.musicdiary.source.trend;

import com.musicdiary.database.TrendDao;
import com.musicdiary.database.MusicRoomDatabase;
import com.musicdiary.model.trend.Trend;
import com.musicdiary.repository.BaseOperationCallback;
import com.musicdiary.repository.trend.TrendLocalCallback;
import com.musicdiary.utils.Constants;

import java.util.List;
import java.util.stream.Collectors;

public class TrendLocalDataSource extends BaseTrendLocalDataSource {
    private final TrendDao trendDao;

    public TrendLocalDataSource(MusicRoomDatabase musicRoomDatabase) {
        this.trendDao = musicRoomDatabase.trendDao();
    }

    @Override
    public void getTrends(String userId, TrendLocalCallback trendLocalCallback) {
        MusicRoomDatabase.databaseWriteExecutor.execute(() ->
                trendLocalCallback.onSuccess(trendDao.getAll(userId)));
    }

    @Override
    public void updateTrend(Trend trend, BaseOperationCallback operationCallback) {
        int rowUpdatedCounter = trendDao.updateTrend(trend);

        // It means that the update succeeded because only one row had to be updated
        if (rowUpdatedCounter == 1) {
            operationCallback.onSuccess();

        } else {
            operationCallback.onFailure(new Exception(Constants.UNEXPECTED_ERROR));
        }
    }

    @Override
    public void insertTrend(Trend trend, BaseOperationCallback operationCallback) {
        MusicRoomDatabase.databaseWriteExecutor.execute(() -> {
            // Reads the news from the database
            List<Trend> allTrends = trendDao.getAll(trend.getUserId());

            if (allTrends.contains(trend)) {
                operationCallback.onFailure(new Exception("Trend already in the list."));
            } else {
                Long id = trendDao.insert(trend);
                trend.setUid(id);
                allTrends.add(trend);
                operationCallback.onSuccess();
            }
        });
    }

    @Override
    public void insertTrends(List<Trend> trends, BaseOperationCallback operationCallback) {
        if (!trends.isEmpty()) { // Authorizes to get the userId from the first element
            MusicRoomDatabase.databaseWriteExecutor.execute(() -> {
                List<Trend> allTrends = trendDao.getTrends(trends.get(0).getUserId());
                List<Trend> trendsToInsert = trends.stream().filter(a -> !allTrends.contains(a)).collect(Collectors.toList());
                List<Long> ids = trendDao.insertAllList(trendsToInsert);
                if (ids.size() == trendsToInsert.size()) {
                    operationCallback.onSuccess();
                }
                else {
                    operationCallback.onFailure(new Exception("Not all trends were inserted"));
                }
            });
        }
    }

    @Override
    public void deleteTrend(Trend trend, BaseOperationCallback operationLocalCallback) {
        MusicRoomDatabase.databaseWriteExecutor.execute(() -> {
            int rowDeletedCounter = trendDao.delete(trend);

            // It means that the update succeeded because only one row had to be updated
            if (rowDeletedCounter == 1) {
                operationLocalCallback.onSuccess();

            } else {
                operationLocalCallback.onFailure(new Exception(Constants.UNEXPECTED_ERROR));
            }
        });
    }

}
