package br.com.xpinc.stock.analysis.insight.data.model;

import com.google.firebase.dynamiclinks.DynamicLink;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoXPAnalyzeResponse;", "", "", DynamicLink.Builder.KEY_LINK, "img", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoXPAnalyzeResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLink", "getImg"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InsightInfoXPAnalyzeResponse {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String img;
    private final String link;

    public InsightInfoXPAnalyzeResponse(@Json(name = DynamicLink.Builder.KEY_LINK) String str, @Json(name = "img") String str2) {
        this.link = str;
        this.img = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InsightInfoXPAnalyzeResponse(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = FlutterError + 59;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i4 = FlutterError + 75;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 % 2;
            }
            str2 = null;
        }
        this(str, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.link;
        String str2 = this.img;
        StringBuilder sb = new StringBuilder("InsightInfoXPAnalyzeResponse(link=");
        sb.append(str);
        sb.append(", img=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 32 / 0;
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c A[PHI: r1 r3
      0x001c: PHI (r1v9 java.lang.String) = (r1v4 java.lang.String), (r1v11 java.lang.String) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]
      0x001c: PHI (r3v10 int) = (r3v0 int), (r3v11 int) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a A[PHI: r3
      0x001a: PHI (r3v1 int) = (r3v0 int), (r3v11 int) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.insight.data.model.InsightInfoXPAnalyzeResponse.ColorUtilsCompanion
            int r1 = r1 + 9
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.insight.data.model.InsightInfoXPAnalyzeResponse.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L15
            java.lang.String r1 = r6.link
            r3 = 1
            if (r1 != 0) goto L1c
            goto L1a
        L15:
            java.lang.String r1 = r6.link
            r3 = r2
            if (r1 != 0) goto L1c
        L1a:
            r1 = r2
            goto L20
        L1c:
            int r1 = r1.hashCode()
        L20:
            java.lang.String r4 = r6.img
            if (r4 == 0) goto L3b
            int r3 = br.com.xpinc.stock.analysis.insight.data.model.InsightInfoXPAnalyzeResponse.FlutterError
            int r3 = r3 + 31
            int r5 = r3 % 128
            br.com.xpinc.stock.analysis.insight.data.model.InsightInfoXPAnalyzeResponse.ColorUtilsCompanion = r5
            int r3 = r3 % r0
            if (r3 != 0) goto L37
            int r3 = r4.hashCode()
            r4 = 33
            int r4 = r4 / r2
            goto L3b
        L37:
            int r3 = r4.hashCode()
        L3b:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r2 = br.com.xpinc.stock.analysis.insight.data.model.InsightInfoXPAnalyzeResponse.ColorUtilsCompanion
            int r2 = r2 + 95
            int r3 = r2 % 128
            br.com.xpinc.stock.analysis.insight.data.model.InsightInfoXPAnalyzeResponse.FlutterError = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L4a
            return r1
        L4a:
            r0 = 0
            r0.hashCode()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.insight.data.model.InsightInfoXPAnalyzeResponse.hashCode():int");
    }

    public final String getLink() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 21;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.link;
        int i5 = i2 + 3;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getImg() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 59;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.img;
        int i5 = i2 + 1;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 105;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof InsightInfoXPAnalyzeResponse)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.link, ((InsightInfoXPAnalyzeResponse) other).link)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.img, r6.img))) {
            return true;
        }
        int i4 = FlutterError + 87;
        ColorUtilsCompanion = i4 % 128;
        return i4 % 2 == 0;
    }

    public final InsightInfoXPAnalyzeResponse copy(@Json(name = DynamicLink.Builder.KEY_LINK) String link, @Json(name = "img") String img) {
        int i = 2 % 2;
        InsightInfoXPAnalyzeResponse insightInfoXPAnalyzeResponse = new InsightInfoXPAnalyzeResponse(link, img);
        int i2 = FlutterError + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return insightInfoXPAnalyzeResponse;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.img;
            int i4 = 86 / 0;
        } else {
            str = this.img;
        }
        int i5 = i3 + 95;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.link;
            int i4 = 57 / 0;
        } else {
            str = this.link;
        }
        int i5 = i3 + 87;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ InsightInfoXPAnalyzeResponse copy$default(InsightInfoXPAnalyzeResponse insightInfoXPAnalyzeResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 97;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = insightInfoXPAnalyzeResponse.link;
            int i5 = i3 + 51;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            int i7 = FlutterError + 101;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            str2 = insightInfoXPAnalyzeResponse.img;
        }
        return insightInfoXPAnalyzeResponse.copy(str, str2);
    }

    public InsightInfoXPAnalyzeResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
