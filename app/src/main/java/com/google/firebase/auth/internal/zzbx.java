package com.google.firebase.auth.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.logging.Logger;
import com.google.android.gms.internal.p003firebaseauthapi.zzadg;
import com.google.android.gms.internal.p003firebaseauthapi.zzvz;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.MultiFactorInfo;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public final class zzbx {
    private final Context zza;
    private final String zzb;
    private final SharedPreferences zzc;
    private final Logger zzd;

    public zzbx(Context context, String str) {
        Preconditions.checkNotNull(context);
        String strCheckNotEmpty = Preconditions.checkNotEmpty(str);
        this.zzb = strCheckNotEmpty;
        Context applicationContext = context.getApplicationContext();
        this.zza = applicationContext;
        this.zzc = applicationContext.getSharedPreferences(String.format("com.google.firebase.auth.api.Store.%s", strCheckNotEmpty), 0);
        this.zzd = new Logger("StorageHelpers", new String[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c7 A[Catch: zzvz -> 0x0175, IllegalArgumentException -> 0x0177, ArrayIndexOutOfBoundsException -> 0x0179, JSONException -> 0x017b, TRY_ENTER, TryCatch #2 {JSONException -> 0x017b, blocks: (B:3:0x0007, B:7:0x0024, B:11:0x003a, B:13:0x0078, B:15:0x007f, B:16:0x0084, B:17:0x0085, B:19:0x0094, B:21:0x009d, B:22:0x00a0, B:24:0x00a9, B:31:0x00c7, B:32:0x00ca, B:34:0x00d0, B:36:0x00d6, B:37:0x00dc, B:39:0x00e2, B:42:0x00fd, B:44:0x0105, B:59:0x015a, B:45:0x011c, B:46:0x0123, B:50:0x012a, B:54:0x0133, B:56:0x013b, B:58:0x0147, B:60:0x0161, B:61:0x0168, B:62:0x0169, B:63:0x0170, B:64:0x0171), top: B:78:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final com.google.firebase.auth.internal.zzz zzf(org.json.JSONObject r27) {
        /*
            Method dump skipped, instruction units count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.auth.internal.zzbx.zzf(org.json.JSONObject):com.google.firebase.auth.internal.zzz");
    }

    public final FirebaseUser zza() {
        String string = this.zzc.getString("com.google.firebase.auth.FIREBASE_USER", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            if (jSONObject.has("type") && "com.google.firebase.auth.internal.DefaultFirebaseUser".equalsIgnoreCase(jSONObject.optString("type"))) {
                return zzf(jSONObject);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final zzadg zzb(FirebaseUser firebaseUser) {
        Preconditions.checkNotNull(firebaseUser);
        String string = this.zzc.getString(String.format("com.google.firebase.auth.GET_TOKEN_RESPONSE.%s", firebaseUser.getUid()), null);
        if (string != null) {
            return zzadg.zzd(string);
        }
        return null;
    }

    public final void zzc(String str) {
        this.zzc.edit().remove(str).apply();
    }

    public final void zzd(FirebaseUser firebaseUser) {
        String string;
        Preconditions.checkNotNull(firebaseUser);
        JSONObject jSONObject = new JSONObject();
        if (zzz.class.isAssignableFrom(firebaseUser.getClass())) {
            zzz zzzVar = (zzz) firebaseUser;
            try {
                jSONObject.put("cachedTokenState", zzzVar.zzf());
                jSONObject.put("applicationName", zzzVar.zza().getName());
                jSONObject.put("type", "com.google.firebase.auth.internal.DefaultFirebaseUser");
                if (zzzVar.zzo() != null) {
                    JSONArray jSONArray = new JSONArray();
                    List listZzo = zzzVar.zzo();
                    int size = listZzo.size();
                    if (listZzo.size() > 30) {
                        this.zzd.w("Provider user info list size larger than max size, truncating list to %d. Actual list size: %d", 30, Integer.valueOf(listZzo.size()));
                        size = 30;
                    }
                    for (int i = 0; i < size; i++) {
                        jSONArray.put(((zzv) listZzo.get(i)).zzb());
                    }
                    jSONObject.put("userInfos", jSONArray);
                }
                jSONObject.put("anonymous", zzzVar.isAnonymous());
                jSONObject.put(EventHubConstants.EventDataKeys.VERSION, "2");
                if (zzzVar.getMetadata() != null) {
                    jSONObject.put("userMetadata", ((zzab) zzzVar.getMetadata()).zza());
                }
                List<MultiFactorInfo> enrolledFactors = new zzae(zzzVar).getEnrolledFactors();
                if (!enrolledFactors.isEmpty()) {
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i2 = 0; i2 < enrolledFactors.size(); i2++) {
                        jSONArray2.put(enrolledFactors.get(i2).toJson());
                    }
                    jSONObject.put("userMultiFactorInfo", jSONArray2);
                }
                string = jSONObject.toString();
            } catch (Exception e) {
                this.zzd.wtf("Failed to turn object into JSON", e, new Object[0]);
                throw new zzvz(e);
            }
        } else {
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.zzc.edit().putString("com.google.firebase.auth.FIREBASE_USER", string).apply();
    }

    public final void zze(FirebaseUser firebaseUser, zzadg zzadgVar) {
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(zzadgVar);
        this.zzc.edit().putString(String.format("com.google.firebase.auth.GET_TOKEN_RESPONSE.%s", firebaseUser.getUid()), zzadgVar.zzh()).apply();
    }
}
