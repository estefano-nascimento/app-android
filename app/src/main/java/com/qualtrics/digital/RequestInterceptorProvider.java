package com.qualtrics.digital;

/* JADX INFO: loaded from: classes10.dex */
public class RequestInterceptorProvider {
    private static RequestInterceptorProvider b;
    private IQualtricsRequestInterceptor a;

    public static RequestInterceptorProvider getInstance() {
        if (b == null) {
            b = new RequestInterceptorProvider();
        }
        return b;
    }

    public void setRequestHandler(IQualtricsRequestInterceptor iQualtricsRequestInterceptor) {
        this.a = iQualtricsRequestInterceptor;
    }

    public IQualtricsRequestInterceptor getRequestHandler() {
        return this.a;
    }
}
