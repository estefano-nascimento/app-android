package androidx.media3.exoplayer.drm;

import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.fasterxml.jackson.core.JsonPointer;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
final class ClearKeyUtil {
    private ClearKeyUtil() {
    }

    public static byte[] ColorUtils(byte[] bArr) {
        return Util.ToggleMessage >= 27 ? bArr : Util.IsEnabledMessage(Util.IsEnabledMessage(bArr).replace('+', '-').replace(JsonPointer.SEPARATOR, '_'));
    }

    public static byte[] FlutterError(byte[] bArr) {
        if (Util.ToggleMessage >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(Util.IsEnabledMessage(bArr));
            StringBuilder sb = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray(UserMetadata.KEYDATA_FILENAME);
            for (int i = 0; i < jSONArray.length(); i++) {
                if (i != 0) {
                    sb.append(",");
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                sb.append("{\"k\":\"");
                sb.append(jSONObject2.getString("k").replace('-', '+').replace('_', JsonPointer.SEPARATOR));
                sb.append("\",\"kid\":\"");
                sb.append(jSONObject2.getString("kid").replace('-', '+').replace('_', JsonPointer.SEPARATOR));
                sb.append("\",\"kty\":\"");
                sb.append(jSONObject2.getString("kty"));
                sb.append("\"}");
            }
            sb.append("]}");
            return Util.IsEnabledMessage(sb.toString());
        } catch (JSONException e) {
            StringBuilder sb2 = new StringBuilder("Failed to adjust response data: ");
            sb2.append(Util.IsEnabledMessage(bArr));
            Log.ColorUtilsCompanion("ClearKeyUtil", sb2.toString(), e);
            return bArr;
        }
    }
}
