package com.facetec.sdk;

import com.google.firebase.dynamiclinks.DynamicLink;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
final class aa {
    int a = -1;
    int d = -1;
    int b = -1;
    private long c = new Date().getTime();
    byte[] e = new byte[0];

    aa() {
    }

    final JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("i", this.a);
            jSONObject.put("sid", this.d);
            jSONObject.put(DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_CT, this.c);
            jSONObject.put("h", this.b);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
