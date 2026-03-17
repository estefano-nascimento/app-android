package com.google.firebase.auth.internal;

import android.content.Intent;
import android.text.TextUtils;
import com.dynatrace.android.agent.Global;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public final class zzcc {
    static final Map zza;
    public static final /* synthetic */ int zzb = 0;

    static {
        HashMap map = new HashMap();
        zza = map;
        map.put("auth/invalid-provider-id", "INVALID_PROVIDER_ID");
        map.put("auth/invalid-cert-hash", "INVALID_CERT_HASH");
        map.put("auth/network-request-failed", "WEB_NETWORK_REQUEST_FAILED");
        map.put("auth/web-storage-unsupported", "WEB_STORAGE_UNSUPPORTED");
        map.put("auth/operation-not-allowed", "OPERATION_NOT_ALLOWED");
    }

    public static Status zza(Intent intent) {
        Preconditions.checkNotNull(intent);
        Preconditions.checkArgument(zzc(intent));
        return (Status) SafeParcelableSerializer.deserializeFromIntentExtra(intent, "com.google.firebase.auth.internal.STATUS", Status.CREATOR);
    }

    public static Status zzb(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("code");
            String string2 = jSONObject.getString("message");
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                Map map = zza;
                if (map.containsKey(string)) {
                    String str2 = (String) map.get(string);
                    StringBuilder sb = new StringBuilder();
                    sb.append(str2);
                    sb.append(Global.COLON);
                    sb.append(string2);
                    return zzak.zza(sb.toString());
                }
            }
            StringBuilder sb2 = new StringBuilder("WEB_INTERNAL_ERROR:");
            sb2.append(str);
            return zzak.zza(sb2.toString());
        } catch (JSONException e) {
            String localizedMessage = e.getLocalizedMessage();
            StringBuilder sb3 = new StringBuilder("WEB_INTERNAL_ERROR:");
            sb3.append(str);
            sb3.append("[ ");
            sb3.append(localizedMessage);
            sb3.append(" ]");
            return zzak.zza(sb3.toString());
        }
    }

    public static boolean zzc(Intent intent) {
        Preconditions.checkNotNull(intent);
        return intent.hasExtra("com.google.firebase.auth.internal.STATUS");
    }
}
