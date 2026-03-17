package com.facetec.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.firebase.analytics.FirebaseAnalytics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
final class bu {
    boolean a;
    int b;
    JSONObject c;
    JSONObject d;
    boolean e;
    boolean f;
    boolean g;
    boolean h;
    boolean i;
    boolean j;
    boolean k;
    boolean l;
    boolean m;
    boolean n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f144o;
    private final String q = "enforceNFC";
    final boolean r;
    boolean s;

    bu(Context context, String str, int i) throws Exception {
        this.a = false;
        this.c = null;
        this.d = null;
        this.b = 0;
        this.e = false;
        this.g = false;
        this.f = false;
        this.j = false;
        this.i = false;
        this.h = false;
        this.l = false;
        this.n = false;
        this.m = false;
        this.k = false;
        this.f144o = false;
        this.s = false;
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        this.c = jSONObjectOptJSONObject;
        if (jSONObjectOptJSONObject == null) {
            throw new Exception();
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("flags");
        this.d = jSONObjectOptJSONObject2;
        if (jSONObjectOptJSONObject2 == null) {
            throw new Exception();
        }
        this.b = jSONObjectOptJSONObject2.optInt("nextStep");
        this.e = this.d.optBoolean("isPassport", false);
        this.r = this.d.optBoolean("useNFCCompatMode", false);
        this.g = jSONObject.optBoolean(FirebaseAnalytics.Param.SUCCESS);
        JSONObject jSONObjectOptJSONObject3 = this.c.optJSONObject("resultsFlags");
        if (jSONObjectOptJSONObject3 != null) {
            this.f = jSONObjectOptJSONObject3.optBoolean("matchedHighlyEnough");
            this.j = jSONObjectOptJSONObject3.optBoolean("wasFullID");
            this.i = jSONObjectOptJSONObject3.optBoolean("idTypeNotSupported");
            this.h = jSONObjectOptJSONObject3.optBoolean("overzoomedDocument");
            this.n = jSONObjectOptJSONObject3.optBoolean("retryDueToBarcode");
            this.k = jSONObjectOptJSONObject3.optBoolean("wasLikelyRealID");
            this.f144o = jSONObjectOptJSONObject3.optBoolean("userScannedFront");
            SharedPreferences.Editor editorEdit = bj.g(context).edit();
            if (!FaceTecSDK.a.i.disableAdditionalReviewScreen) {
                this.l = jSONObjectOptJSONObject3.optBoolean("additionalReviewRequired");
            }
            this.a = jSONObjectOptJSONObject3.optBoolean("enforceNFC");
            this.m = jSONObjectOptJSONObject3.optBoolean("unexpectedMediaEncounteredAtLeastOnce");
            editorEdit.putBoolean(as.ab, this.m);
            editorEdit.apply();
        }
        this.s = i == 1 || i == 2;
    }
}
