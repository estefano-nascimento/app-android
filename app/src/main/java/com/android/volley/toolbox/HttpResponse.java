package com.android.volley.toolbox;

import com.android.volley.Header;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class HttpResponse {
    final byte[] ColorUtils;
    final int ColorUtilsCompanion;
    final InputStream FlutterError;
    final int IsEnabledMessage;
    final List<Header> IsEnabledMessageCompanion;

    public HttpResponse(int i, List<Header> list) {
        this(i, list, -1, null);
    }

    public HttpResponse(int i, List<Header> list, int i2, InputStream inputStream) {
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessageCompanion = list;
        this.IsEnabledMessage = i2;
        this.FlutterError = inputStream;
        this.ColorUtils = null;
    }
}
