package com.google.android.gms.internal.gtm;

import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.google.android.gms.common.api.Status;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
final class zzpo implements zzpm {
    @Override // com.google.android.gms.internal.gtm.zzpm
    public final zzps zza(byte[] bArr) throws zzpf {
        zzqp zzqpVarZzc;
        if (bArr == null) {
            throw new zzpf("Cannot parse a null byte[]");
        }
        if (bArr.length == 0) {
            throw new zzpf("Cannot parse a 0 length byte[]");
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("runtime");
            if (jSONArrayOptJSONArray == null) {
                zzqpVarZzc = null;
            } else {
                zzqn zzqnVar = new zzqn();
                Object obj = jSONObject.get("resource");
                if (!(obj instanceof JSONObject)) {
                    throw new zzpf("Resource map not found");
                }
                zzqnVar.zzb(((JSONObject) obj).optString(EventHubConstants.EventDataKeys.VERSION));
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    Object obj2 = jSONArrayOptJSONArray.get(i);
                    if (!(obj2 instanceof JSONArray) || ((JSONArray) obj2).length() != 0) {
                        zzqnVar.zza(zzpg.zza(obj2));
                    }
                }
                zzqpVarZzc = zzqnVar.zzc();
            }
            if (zzqpVarZzc != null) {
                zzhl.zzd("The runtime configuration was successfully parsed from the resource");
            }
            return new zzps(Status.RESULT_SUCCESS, 0, null, zzqpVarZzc);
        } catch (zzpf unused) {
            throw new zzpf("The resource data is invalid. The runtime  configuration cannot be extracted from the JSON data");
        } catch (JSONException unused2) {
            throw new zzpf("The resource data is corrupted. The runtime configuration cannot be extracted from the JSON data");
        }
    }

    zzpo() {
    }
}
