package com.appsflyer.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class AFh1qSDK {
    public final AFh1rSDK AFInAppEventParameterName;
    public final AFh1pSDK AFKeystoreWrapper;
    public AFh1sSDK values;

    public AFh1qSDK(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "");
        this.values = AFInAppEventParameterName(jSONObject);
        this.AFKeystoreWrapper = values(jSONObject);
        this.AFInAppEventParameterName = valueOf(jSONObject);
    }

    private static AFh1rSDK valueOf(JSONObject jSONObject) {
        Object objM1872constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObjectAFKeystoreWrapper = AFKeystoreWrapper(jSONObject, "meta_data");
            objM1872constructorimpl = Result.m1872constructorimpl(jSONObjectAFKeystoreWrapper != null ? new AFh1rSDK(jSONObjectAFKeystoreWrapper.optDouble("send_rate", 1.0d)) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        return (AFh1rSDK) (Result.m1878isFailureimpl(objM1872constructorimpl) ? null : objM1872constructorimpl);
    }

    private static AFh1pSDK values(JSONObject jSONObject) {
        Object objM1872constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObjectAFKeystoreWrapper = AFKeystoreWrapper(jSONObject, "exc_mngr");
            objM1872constructorimpl = Result.m1872constructorimpl(jSONObjectAFKeystoreWrapper != null ? new AFh1pSDK(jSONObjectAFKeystoreWrapper.getString("sdk_ver"), jSONObjectAFKeystoreWrapper.optInt("min", -1), jSONObjectAFKeystoreWrapper.optInt("expire", -1), jSONObjectAFKeystoreWrapper.optLong("ttl", -1L)) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        return (AFh1pSDK) (Result.m1878isFailureimpl(objM1872constructorimpl) ? null : objM1872constructorimpl);
    }

    private static AFh1sSDK AFInAppEventParameterName(JSONObject jSONObject) {
        Object objM1872constructorimpl;
        AFh1sSDK aFh1sSDK;
        List listEmptyList;
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObjectAFKeystoreWrapper = AFKeystoreWrapper(jSONObject, "r_debugger");
            if (jSONObjectAFKeystoreWrapper != null) {
                long j = jSONObjectAFKeystoreWrapper.getLong("ttl");
                int i = jSONObjectAFKeystoreWrapper.getInt("counter");
                String strOptString = jSONObjectAFKeystoreWrapper.optString("app_ver", "");
                String strOptString2 = jSONObjectAFKeystoreWrapper.optString("sdk_ver", "");
                float fOptDouble = (float) jSONObjectAFKeystoreWrapper.optDouble("ratio", 1.0d);
                JSONArray jSONArrayOptJSONArray = jSONObjectAFKeystoreWrapper.optJSONArray("tags");
                if (jSONArrayOptJSONArray != null) {
                    Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "");
                    ArrayList arrayList = new ArrayList();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        String string = jSONArrayOptJSONArray.getString(i2);
                        Intrinsics.checkNotNullExpressionValue(string, "");
                        arrayList.add(string);
                    }
                    listEmptyList = arrayList;
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                Intrinsics.checkNotNullExpressionValue(strOptString, "");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "");
                aFh1sSDK = new AFh1sSDK(j, fOptDouble, listEmptyList, i, strOptString, strOptString2);
            } else {
                aFh1sSDK = null;
            }
            objM1872constructorimpl = Result.m1872constructorimpl(aFh1sSDK);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        return (AFh1sSDK) (Result.m1878isFailureimpl(objM1872constructorimpl) ? null : objM1872constructorimpl);
    }

    private static JSONObject AFKeystoreWrapper(JSONObject jSONObject, String str) throws JSONException, NullPointerException {
        JSONObject jSONObjectOptJSONObject;
        if (!jSONObject.has(str) || (jSONObjectOptJSONObject = jSONObject.getJSONArray(str).optJSONObject(0).optJSONObject("data")) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optJSONObject("v1");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj != null) {
            AFh1qSDK aFh1qSDK = (AFh1qSDK) obj;
            return Intrinsics.areEqual(this.AFKeystoreWrapper, aFh1qSDK.AFKeystoreWrapper) && Intrinsics.areEqual(this.AFInAppEventParameterName, aFh1qSDK.AFInAppEventParameterName) && Intrinsics.areEqual(this.values, aFh1qSDK.values);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.appsflyer.internal.model.rc.Features");
    }

    public final int hashCode() {
        AFh1pSDK aFh1pSDK = this.AFKeystoreWrapper;
        int iHashCode = aFh1pSDK != null ? aFh1pSDK.hashCode() : 0;
        AFh1rSDK aFh1rSDK = this.AFInAppEventParameterName;
        int iHashCode2 = aFh1rSDK != null ? aFh1rSDK.hashCode() : 0;
        AFh1sSDK aFh1sSDK = this.values;
        return (((iHashCode * 31) + iHashCode2) * 31) + (aFh1sSDK != null ? aFh1sSDK.hashCode() : 0);
    }
}
