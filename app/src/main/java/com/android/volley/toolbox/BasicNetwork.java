package com.android.volley.toolbox;

import android.os.SystemClock;
import com.android.volley.Header;
import com.android.volley.Network;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.VolleyError;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class BasicNetwork implements Network {
    protected final ByteArrayPool ColorUtils;
    private final BaseHttpStack IsEnabledMessage;

    @Deprecated
    protected final HttpStack IsEnabledMessageCompanion;

    public BasicNetwork(BaseHttpStack baseHttpStack) {
        this(baseHttpStack, new ByteArrayPool());
    }

    private BasicNetwork(BaseHttpStack baseHttpStack, ByteArrayPool byteArrayPool) {
        this.IsEnabledMessage = baseHttpStack;
        this.IsEnabledMessageCompanion = baseHttpStack;
        this.ColorUtils = byteArrayPool;
    }

    @Override // com.android.volley.Network
    public NetworkResponse performRequest(Request<?> request) throws VolleyError {
        IOException iOException;
        HttpResponse httpResponse;
        byte[] bArr;
        HttpResponse httpResponseIsEnabledMessageCompanion;
        int i;
        List listUnmodifiableList;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            Collections.emptyList();
            try {
                httpResponseIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(request, HttpHeaderParser.FlutterError(request.getCacheEntry()));
                try {
                    i = httpResponseIsEnabledMessageCompanion.ColorUtilsCompanion;
                    listUnmodifiableList = Collections.unmodifiableList(httpResponseIsEnabledMessageCompanion.IsEnabledMessageCompanion);
                    break;
                } catch (IOException e) {
                    bArr = null;
                    httpResponse = httpResponseIsEnabledMessageCompanion;
                    iOException = e;
                }
            } catch (IOException e2) {
                iOException = e2;
                httpResponse = null;
                bArr = null;
            }
            NetworkUtility.IsEnabledMessage(request, NetworkUtility.IsEnabledMessage(request, iOException, jElapsedRealtime, httpResponse, bArr));
        }
        if (i == 304) {
            return NetworkUtility.IsEnabledMessage(request, SystemClock.elapsedRealtime() - jElapsedRealtime, listUnmodifiableList);
        }
        InputStream byteArrayInputStream = httpResponseIsEnabledMessageCompanion.FlutterError;
        if (byteArrayInputStream == null) {
            byteArrayInputStream = httpResponseIsEnabledMessageCompanion.ColorUtils != null ? new ByteArrayInputStream(httpResponseIsEnabledMessageCompanion.ColorUtils) : null;
        }
        byte[] bArrFlutterError = byteArrayInputStream != null ? NetworkUtility.FlutterError(byteArrayInputStream, httpResponseIsEnabledMessageCompanion.IsEnabledMessage, this.ColorUtils) : new byte[0];
        NetworkUtility.IsEnabledMessageCompanion(SystemClock.elapsedRealtime() - jElapsedRealtime, request, bArrFlutterError, i);
        if (i < 200 || i > 299) {
            throw new IOException();
        }
        return new NetworkResponse(i, bArrFlutterError, false, SystemClock.elapsedRealtime() - jElapsedRealtime, (List<Header>) listUnmodifiableList);
    }
}
