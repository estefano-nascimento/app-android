package com.tencent.cloud.ai.network.okhttp3;

import com.google.common.net.HttpHeaders;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class k {
    public final String ColorUtilsCompanion;
    public final boolean Messages_gKt;
    public final String ToggleMessage;
    public final String ToggleMessageCompanion;
    public final String WakelockPlusApi;
    public final boolean WakelockPlusApiCodec;
    public final long WakelockPlusApiCompanion;
    public final boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    public static final Pattern FlutterError = Pattern.compile("(\\d{2,4})[^\\d]*");
    public static final Pattern IsEnabledMessageCompanion = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    public static final Pattern ColorUtils = Pattern.compile("(\\d{1,2})[^\\d]*");
    public static final Pattern IsEnabledMessage = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    private k(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.ColorUtilsCompanion = str;
        this.WakelockPlusApi = str2;
        this.WakelockPlusApiCompanion = j;
        this.ToggleMessage = str3;
        this.ToggleMessageCompanion = str4;
        this.Messages_gKt = z;
        this.WakelockPlusApiCodec = z2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = z3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = z4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:440:0x019e, code lost:
    
        throw new java.lang.IllegalArgumentException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:442:0x01a4, code lost:
    
        throw new java.lang.IllegalArgumentException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:444:0x01ac, code lost:
    
        throw new java.lang.IllegalArgumentException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:446:0x01b4, code lost:
    
        throw new java.lang.IllegalArgumentException();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:401:0x00df A[Catch: IllegalArgumentException -> 0x012a, TryCatch #13 {IllegalArgumentException -> 0x012a, blocks: (B:388:0x0089, B:390:0x0093, B:392:0x009f, B:410:0x011b, B:396:0x00c5, B:398:0x00d1, B:401:0x00df, B:403:0x00eb, B:407:0x0106, B:409:0x0112), top: B:682:0x0089 }] */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x0382 A[DONT_GENERATE, PHI: r3
      0x0382: PHI (r3v27 com.tencent.cloud.ai.network.okhttp3.internal.publicsuffix.a) = 
      (r3v25 com.tencent.cloud.ai.network.okhttp3.internal.publicsuffix.a)
      (r3v28 com.tencent.cloud.ai.network.okhttp3.internal.publicsuffix.a)
     binds: [B:572:0x0380, B:566:0x0372] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:607:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:616:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:630:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:633:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:636:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:637:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:641:0x0471 A[LOOP:7: B:639:0x046e->B:641:0x0471, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:644:0x048d A[RETURN] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r8v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v31 */
    @javax.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.tencent.cloud.ai.network.okhttp3.k IsEnabledMessage(long r31, com.tencent.cloud.ai.network.okhttp3.p r33, java.lang.String r34) {
        /*
            Method dump skipped, instruction units count: 1223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.cloud.ai.network.okhttp3.k.IsEnabledMessage(long, com.tencent.cloud.ai.network.okhttp3.p, java.lang.String):com.tencent.cloud.ai.network.okhttp3.k");
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kVar.ColorUtilsCompanion.equals(this.ColorUtilsCompanion) && kVar.WakelockPlusApi.equals(this.WakelockPlusApi) && kVar.ToggleMessage.equals(this.ToggleMessage) && kVar.ToggleMessageCompanion.equals(this.ToggleMessageCompanion) && kVar.WakelockPlusApiCompanion == this.WakelockPlusApiCompanion && kVar.Messages_gKt == this.Messages_gKt && kVar.WakelockPlusApiCodec == this.WakelockPlusApiCodec && kVar.WakelockPlusApiCompanionExternalSyntheticLambda0 == this.WakelockPlusApiCompanionExternalSyntheticLambda0 && kVar.WakelockPlusApiCompanionExternalSyntheticLambda1 == this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtilsCompanion.hashCode();
        int iHashCode2 = this.WakelockPlusApi.hashCode();
        int iHashCode3 = this.ToggleMessage.hashCode();
        int iHashCode4 = this.ToggleMessageCompanion.hashCode();
        long j = this.WakelockPlusApiCompanion;
        return ((((((((((((((((iHashCode + 527) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + ((int) ((j >>> 32) ^ j))) * 31) + (!this.Messages_gKt ? 1 : 0)) * 31) + (!this.WakelockPlusApiCodec ? 1 : 0)) * 31) + (!this.WakelockPlusApiCompanionExternalSyntheticLambda0 ? 1 : 0)) * 31) + (!this.WakelockPlusApiCompanionExternalSyntheticLambda1 ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.ColorUtilsCompanion);
        sb.append('=');
        sb.append(this.WakelockPlusApi);
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            if (this.WakelockPlusApiCompanion == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(com.tencent.cloud.ai.network.okhttp3.internal.http.b.ColorUtilsCompanion.get().format(new Date(this.WakelockPlusApiCompanion)));
            }
        }
        if (!this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            sb.append("; domain=");
            sb.append(this.ToggleMessage);
        }
        sb.append("; path=");
        sb.append(this.ToggleMessageCompanion);
        if (this.Messages_gKt) {
            sb.append("; secure");
        }
        if (this.WakelockPlusApiCodec) {
            sb.append("; httponly");
        }
        return sb.toString();
    }

    private static int FlutterError(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || (cCharAt >= '0' && cCharAt <= '9') || ((cCharAt >= 'a' && cCharAt <= 'z') || ((cCharAt >= 'A' && cCharAt <= 'Z') || cCharAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static List<k> ColorUtils(p pVar, o oVar) {
        List listEmptyList;
        int length = oVar.IsEnabledMessage.length / 2;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            if (HttpHeaders.SET_COOKIE.equalsIgnoreCase(oVar.IsEnabledMessage[i2])) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList(2);
                }
                arrayList2.add(oVar.IsEnabledMessage[i2 + 1]);
            }
        }
        if (arrayList2 != null) {
            listEmptyList = Collections.unmodifiableList(arrayList2);
        } else {
            listEmptyList = Collections.emptyList();
        }
        int size = listEmptyList.size();
        for (int i3 = 0; i3 < size; i3++) {
            k kVarIsEnabledMessage = IsEnabledMessage(System.currentTimeMillis(), pVar, (String) listEmptyList.get(i3));
            if (kVarIsEnabledMessage != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(kVarIsEnabledMessage);
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }
}
