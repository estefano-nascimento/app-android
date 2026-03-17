package com.appsflyer.internal;

import android.util.Base64;
import com.appsamurai.storyly.util.ui.blur.c;
import com.dynatrace.android.agent.Global;
import com.google.firebase.dynamiclinks.DynamicLink;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00068\u0006X\u0086\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0019\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R\u0011\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018"}, d2 = {"Lcom/appsflyer/internal/AFd1lSDK;", "", "", "p0", "p1", "p2", "", "p3", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Lorg/json/JSONObject;", "AFInAppEventParameterName", "()Lorg/json/JSONObject;", "toString", "()Ljava/lang/String;", "valueOf", "I", "values", "AFInAppEventType", "Ljava/lang/String;", "AFKeystoreWrapper", "AFa1vSDK"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class AFd1lSDK {

    /* JADX INFO: renamed from: AFa1vSDK, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public final String AFInAppEventParameterName;

    /* JADX INFO: renamed from: AFInAppEventType, reason: from kotlin metadata */
    final String AFKeystoreWrapper;

    /* JADX INFO: renamed from: valueOf, reason: from kotlin metadata */
    int values;

    /* JADX INFO: renamed from: values, reason: from kotlin metadata */
    public final String valueOf;

    public AFd1lSDK(String str, String str2, String str3, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.AFInAppEventParameterName = str;
        this.AFKeystoreWrapper = str2;
        this.valueOf = str3;
        this.values = i;
    }

    public /* synthetic */ AFd1lSDK(String str, String str2, String str3, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i2 & 8) != 0 ? 1 : i);
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFd1lSDK$AFa1vSDK, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lcom/appsflyer/internal/AFd1lSDK$AFa1vSDK;", "", "<init>", "()V", "", "p0", "", "", "p1", "", "values", "(Ljava/lang/Integer;[Ljava/lang/String;)Z", "Lcom/appsflyer/internal/AFd1lSDK;", "AFKeystoreWrapper", "(Ljava/lang/String;)Lcom/appsflyer/internal/AFd1lSDK;", "AFInAppEventParameterName", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static AFd1lSDK AFKeystoreWrapper(String p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            List<String> listSplit$default = StringsKt.split$default((CharSequence) p0, new String[]{Global.NEWLINE}, false, 0, 6, (Object) null);
            if (listSplit$default.size() != 4) {
                return null;
            }
            String strAFInAppEventParameterName = null;
            String strAFInAppEventParameterName2 = null;
            Integer numValueOf = null;
            String strAFInAppEventParameterName3 = null;
            for (String str : listSplit$default) {
                if (StringsKt.startsWith$default(str, "label=", false, 2, (Object) null)) {
                    strAFInAppEventParameterName3 = AFInAppEventParameterName(str, "label=");
                } else if (StringsKt.startsWith$default(str, "hashName=", false, 2, (Object) null)) {
                    strAFInAppEventParameterName = AFInAppEventParameterName(str, "hashName=");
                } else if (StringsKt.startsWith$default(str, "stackTrace=", false, 2, (Object) null)) {
                    strAFInAppEventParameterName2 = AFInAppEventParameterName(str, "stackTrace=");
                } else {
                    if (!StringsKt.startsWith$default(str, "c=", false, 2, (Object) null)) {
                        break;
                    }
                    String strSubstring = str.substring(2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "");
                    numValueOf = Integer.valueOf(Integer.parseInt(StringsKt.trim((CharSequence) strSubstring).toString()));
                }
            }
            if (values(numValueOf, strAFInAppEventParameterName3, strAFInAppEventParameterName, strAFInAppEventParameterName2)) {
                return null;
            }
            Intrinsics.checkNotNull(strAFInAppEventParameterName3);
            Intrinsics.checkNotNull(strAFInAppEventParameterName);
            Intrinsics.checkNotNull(strAFInAppEventParameterName2);
            Intrinsics.checkNotNull(numValueOf);
            return new AFd1lSDK(strAFInAppEventParameterName3, strAFInAppEventParameterName, strAFInAppEventParameterName2, numValueOf.intValue());
        }

        private static boolean values(Integer p0, String... p1) {
            String str;
            boolean z = p0 == null;
            int length = p1.length;
            for (int i = 0; i < 3; i++) {
                z = z || (str = p1[i]) == null || str.length() == 0;
            }
            return z;
        }

        private static String AFInAppEventParameterName(String str, String str2) {
            String strSubstring = str.substring(str2.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "");
            String string = StringsKt.trim((CharSequence) strSubstring).toString();
            Intrinsics.checkNotNullParameter(string, "");
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "");
            Intrinsics.checkNotNullParameter(bytes, "");
            byte[] bArrDecode = Base64.decode(bytes, 2);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "");
            return new String(bArrDecode, Charsets.UTF_8);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final JSONObject AFInAppEventParameterName() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("label", this.AFInAppEventParameterName);
        jSONObject.put("hash_name", this.AFKeystoreWrapper);
        jSONObject.put(DynamicLink.SocialMetaTagParameters.KEY_SOCIAL_TITLE, this.valueOf);
        jSONObject.put(c.c, String.valueOf(this.values));
        return jSONObject;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AFd1lSDK(AFInAppEventParameterName=");
        sb.append(this.AFInAppEventParameterName);
        sb.append(", AFKeystoreWrapper=");
        sb.append(this.AFKeystoreWrapper);
        sb.append(", valueOf=");
        sb.append(this.valueOf);
        sb.append(", values=");
        sb.append(this.values);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((((this.AFInAppEventParameterName.hashCode() * 31) + this.AFKeystoreWrapper.hashCode()) * 31) + this.valueOf.hashCode()) * 31) + this.values;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof AFd1lSDK)) {
            return false;
        }
        AFd1lSDK aFd1lSDK = (AFd1lSDK) p0;
        return Intrinsics.areEqual(this.AFInAppEventParameterName, aFd1lSDK.AFInAppEventParameterName) && Intrinsics.areEqual(this.AFKeystoreWrapper, aFd1lSDK.AFKeystoreWrapper) && Intrinsics.areEqual(this.valueOf, aFd1lSDK.valueOf) && this.values == aFd1lSDK.values;
    }
}
