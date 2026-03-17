package com.qualtrics.digital;

import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Locale;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes10.dex */
public class ServiceInterceptor implements Interceptor {
    private String a;

    public ServiceInterceptor(String str) {
        this.a = str;
    }

    private String a(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        try {
            Request requestBuild = chain.request().newBuilder().addHeader(HttpHeaders.REFERER, this.a).build();
            Response responseProceed = chain.proceed(requestBuild);
            int i = 0;
            while (i < 2 && !responseProceed.isSuccessful()) {
                i++;
                responseProceed.close();
                responseProceed = chain.proceed(requestBuild);
            }
            if (responseProceed.isSuccessful()) {
                return responseProceed;
            }
            throw new IOException(String.format(Locale.US, "Invalid response received from requested url: %s. ResponseBody: %s, ResponseCode:%d", requestBuild.url(), responseProceed.body(), Integer.valueOf(responseProceed.code())));
        } catch (Throwable th) {
            logCrash(th);
            throw th;
        }
    }

    public void logCrash(Throwable th) {
        try {
            StringBuilder sb = new StringBuilder(th.getMessage());
            sb.append("\\n");
            sb.append(a(th));
            B.a(sb.toString());
        } catch (Exception unused) {
        }
    }
}
