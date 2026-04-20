package com.leadwinner.gpms_upsida.network;

import android.util.Log;

import com.google.gson.GsonBuilder;
import com.leadwinner.gpms_upsida.GPMSApplication;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

class RetrofitClient {

    private static Retrofit retrofit = null;

    private RetrofitClient() {
        getClient();
    }

    public static Retrofit getClient() {

        OkHttpClient client = new OkHttpClient.Builder()
                .connectTimeout(500, TimeUnit.SECONDS)
                .readTimeout(500, TimeUnit.SECONDS)
                .addInterceptor(chain -> {
                    Request request;
                    request = chain.request().newBuilder()
                            .build();

                    Response response = chain.proceed(request);
                    if (response.code() == 403) {
                        try {
                            if (NetworkConnectivityUtils.checkForNetworkConnectivity(GPMSApplication.getAct())) {
                                Utils.refreshAuthToken(GPMSApplication.getAct());
                            }
                        } catch (Exception e) {
                            Log.e(Utils.EXCEPTION, e.toString());
                        }
                    }
                    return response;
                }).build();

        if (retrofit == null) retrofit = new Retrofit.Builder()
                .baseUrl(HttpHelper.BASE_URL).client(client)
                .addConverterFactory(GsonConverterFactory.create(new GsonBuilder()
                        .setLenient()
                        .create()))
                .build();
        return retrofit;
    }
}