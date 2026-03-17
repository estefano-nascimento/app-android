package com.android.volley.toolbox;

import android.os.Handler;
import android.os.Looper;
import com.android.volley.Cache;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.Response;

/* JADX INFO: loaded from: classes9.dex */
public class ClearCacheRequest extends Request<Object> {
    private final Cache FlutterError;
    private final Runnable IsEnabledMessageCompanion;

    @Override // com.android.volley.Request
    public void deliverResponse(Object obj) {
    }

    @Override // com.android.volley.Request
    public Response<Object> parseNetworkResponse(NetworkResponse networkResponse) {
        return null;
    }

    @Override // com.android.volley.Request
    public boolean isCanceled() {
        this.FlutterError.clear();
        if (this.IsEnabledMessageCompanion == null) {
            return true;
        }
        new Handler(Looper.getMainLooper()).postAtFrontOfQueue(this.IsEnabledMessageCompanion);
        return true;
    }

    @Override // com.android.volley.Request
    public Request.Priority getPriority() {
        return Request.Priority.IMMEDIATE;
    }
}
