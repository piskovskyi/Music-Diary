package com.musicdiary.utils;

import android.content.Context;

import com.google.gson.Gson;
import com.musicdiary.model.article.ArticleResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class JSONParseUtil {
    final Context context;

    public JSONParseUtil(Context context) {
        this.context = context;
    }


    public ArticleResponse parseJSONFile(String filename) throws IOException {
        InputStream is = context.getAssets().open(filename);
        BufferedReader br = new BufferedReader(new InputStreamReader(is));

        return new Gson().fromJson(br, ArticleResponse.class);
    }
}
