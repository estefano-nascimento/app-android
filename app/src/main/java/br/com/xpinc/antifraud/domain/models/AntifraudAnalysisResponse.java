package br.com.xpinc.antifraud.domain.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0012\u0010\u0016\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JT\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b&\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b)\u0010\u000fR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010\u0017"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudAnalysisResponse;", "", "", "antifraudId", "Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationStatus;", "status", "customerMessage", "Lbr/com/xpinc/antifraud/domain/models/AntifraudProductAction;", "productAction", "stamp", "Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction;", "action", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationStatus;Ljava/lang/String;Lbr/com/xpinc/antifraud/domain/models/AntifraudProductAction;Ljava/lang/String;Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationStatus;", "component3", "component4", "()Lbr/com/xpinc/antifraud/domain/models/AntifraudProductAction;", "component5", "component6", "()Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationStatus;Ljava/lang/String;Lbr/com/xpinc/antifraud/domain/models/AntifraudProductAction;Ljava/lang/String;Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction;)Lbr/com/xpinc/antifraud/domain/models/AntifraudAnalysisResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAntifraudId", "Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationStatus;", "getStatus", "getCustomerMessage", "Lbr/com/xpinc/antifraud/domain/models/AntifraudProductAction;", "getProductAction", "getStamp", "Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction;", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AntifraudAnalysisResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final AntifraudOperationAction action;
    private final String antifraudId;
    private final String customerMessage;
    private final AntifraudProductAction productAction;
    private final String stamp;
    private final AntifraudOperationStatus status;

    public AntifraudAnalysisResponse(String str, AntifraudOperationStatus antifraudOperationStatus, String str2, AntifraudProductAction antifraudProductAction, String str3, AntifraudOperationAction antifraudOperationAction) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(antifraudOperationStatus, "");
        this.antifraudId = str;
        this.status = antifraudOperationStatus;
        this.customerMessage = str2;
        this.productAction = antifraudProductAction;
        this.stamp = str3;
        this.action = antifraudOperationAction;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AntifraudAnalysisResponse(String str, AntifraudOperationStatus antifraudOperationStatus, String str2, AntifraudProductAction antifraudProductAction, String str3, AntifraudOperationAction antifraudOperationAction, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        AntifraudProductAction antifraudProductAction2;
        String str5;
        AntifraudOperationAction antifraudOperationAction2;
        Object obj = null;
        if ((i & 4) != 0) {
            int i2 = FlutterError + 109;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
            }
            str4 = null;
        } else {
            str4 = str2;
        }
        if ((i & 8) != 0) {
            int i4 = FlutterError + 53;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            antifraudProductAction2 = null;
        } else {
            antifraudProductAction2 = antifraudProductAction;
        }
        if ((i & 16) != 0) {
            int i7 = ColorUtils + 65;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            str5 = null;
        } else {
            str5 = str3;
        }
        if ((i & 32) != 0) {
            int i9 = FlutterError + 99;
            ColorUtils = i9 % 128;
            if (i9 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            antifraudOperationAction2 = null;
        } else {
            antifraudOperationAction2 = antifraudOperationAction;
        }
        this(str, antifraudOperationStatus, str4, antifraudProductAction2, str5, antifraudOperationAction2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.antifraudId;
        AntifraudOperationStatus antifraudOperationStatus = this.status;
        String str2 = this.customerMessage;
        AntifraudProductAction antifraudProductAction = this.productAction;
        String str3 = this.stamp;
        AntifraudOperationAction antifraudOperationAction = this.action;
        StringBuilder sb = new StringBuilder("AntifraudAnalysisResponse(antifraudId=");
        sb.append(str);
        sb.append(", status=");
        sb.append(antifraudOperationStatus);
        sb.append(", customerMessage=");
        sb.append(str2);
        sb.append(", productAction=");
        sb.append(antifraudProductAction);
        sb.append(", stamp=");
        sb.append(str3);
        sb.append(", action=");
        sb.append(antifraudOperationAction);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034 A[PHI: r1 r3 r4 r5
      0x0034: PHI (r1v18 int) = (r1v5 int), (r1v20 int) binds: [B:8:0x0030, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r3v5 int) = (r3v1 int), (r3v7 int) binds: [B:8:0x0030, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r4v3 java.lang.String) = (r4v0 java.lang.String), (r4v5 java.lang.String) binds: [B:8:0x0030, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r5v5 int) = (r5v0 int), (r5v6 int) binds: [B:8:0x0030, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032 A[PHI: r1 r3 r5
      0x0032: PHI (r1v6 int) = (r1v5 int), (r1v20 int) binds: [B:8:0x0030, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0032: PHI (r3v2 int) = (r3v1 int), (r3v7 int) binds: [B:8:0x0030, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0032: PHI (r5v1 int) = (r5v0 int), (r5v6 int) binds: [B:8:0x0030, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.antifraud.domain.models.AntifraudAnalysisResponse.ColorUtils
            int r1 = r1 + 61
            int r2 = r1 % 128
            br.com.xpinc.antifraud.domain.models.AntifraudAnalysisResponse.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L21
            java.lang.String r1 = r8.antifraudId
            int r1 = r1.hashCode()
            br.com.xpinc.antifraud.domain.models.AntifraudOperationStatus r3 = r8.status
            int r3 = r3.hashCode()
            java.lang.String r4 = r8.customerMessage
            r5 = 1
            if (r4 != 0) goto L34
            goto L32
        L21:
            java.lang.String r1 = r8.antifraudId
            int r1 = r1.hashCode()
            br.com.xpinc.antifraud.domain.models.AntifraudOperationStatus r3 = r8.status
            int r3 = r3.hashCode()
            java.lang.String r4 = r8.customerMessage
            r5 = r2
            if (r4 != 0) goto L34
        L32:
            r4 = r2
            goto L38
        L34:
            int r4 = r4.hashCode()
        L38:
            br.com.xpinc.antifraud.domain.models.AntifraudProductAction r6 = r8.productAction
            if (r6 != 0) goto L47
            int r6 = br.com.xpinc.antifraud.domain.models.AntifraudAnalysisResponse.FlutterError
            int r6 = r6 + 51
            int r7 = r6 % 128
            br.com.xpinc.antifraud.domain.models.AntifraudAnalysisResponse.ColorUtils = r7
            int r6 = r6 % r0
            r6 = r2
            goto L4b
        L47:
            int r6 = r6.hashCode()
        L4b:
            java.lang.String r7 = r8.stamp
            if (r7 != 0) goto L50
            goto L54
        L50:
            int r2 = r7.hashCode()
        L54:
            br.com.xpinc.antifraud.domain.models.AntifraudOperationAction r7 = r8.action
            if (r7 == 0) goto L5c
            int r5 = r7.hashCode()
        L5c:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r4
            int r1 = r1 * 31
            int r1 = r1 + r6
            int r1 = r1 * 31
            int r1 = r1 + r2
            int r1 = r1 * 31
            int r1 = r1 + r5
            int r2 = br.com.xpinc.antifraud.domain.models.AntifraudAnalysisResponse.FlutterError
            int r2 = r2 + 3
            int r3 = r2 % 128
            br.com.xpinc.antifraud.domain.models.AntifraudAnalysisResponse.ColorUtils = r3
            int r2 = r2 % r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.antifraud.domain.models.AntifraudAnalysisResponse.hashCode():int");
    }

    public final AntifraudOperationStatus getStatus() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 63;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        AntifraudOperationStatus antifraudOperationStatus = this.status;
        int i5 = i2 + 23;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return antifraudOperationStatus;
    }

    public final String getStamp() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.stamp;
        if (i3 == 0) {
            int i4 = 63 / 0;
        }
        return str;
    }

    public final AntifraudProductAction getProductAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        AntifraudProductAction antifraudProductAction = this.productAction;
        int i5 = i3 + 123;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return antifraudProductAction;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getCustomerMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.customerMessage;
        int i5 = i3 + 23;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAntifraudId() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.antifraudId;
        if (i3 != 0) {
            int i4 = 19 / 0;
        }
        return str;
    }

    public final AntifraudOperationAction getAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        AntifraudOperationAction antifraudOperationAction = this.action;
        int i5 = i3 + 3;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return antifraudOperationAction;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 75;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof AntifraudAnalysisResponse)) {
            int i4 = FlutterError + 9;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        AntifraudAnalysisResponse antifraudAnalysisResponse = (AntifraudAnalysisResponse) other;
        if (!Intrinsics.areEqual(this.antifraudId, antifraudAnalysisResponse.antifraudId) || this.status != antifraudAnalysisResponse.status || !Intrinsics.areEqual(this.customerMessage, antifraudAnalysisResponse.customerMessage) || this.productAction != antifraudAnalysisResponse.productAction) {
            return false;
        }
        if (!Intrinsics.areEqual(this.stamp, antifraudAnalysisResponse.stamp)) {
            int i6 = FlutterError + 85;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.action, antifraudAnalysisResponse.action)) {
            return true;
        }
        int i8 = FlutterError + 101;
        ColorUtils = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final AntifraudAnalysisResponse copy(String antifraudId, AntifraudOperationStatus status, String customerMessage, AntifraudProductAction productAction, String stamp, AntifraudOperationAction action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antifraudId, "");
        Intrinsics.checkNotNullParameter(status, "");
        AntifraudAnalysisResponse antifraudAnalysisResponse = new AntifraudAnalysisResponse(antifraudId, status, customerMessage, productAction, stamp, action);
        int i2 = ColorUtils + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return antifraudAnalysisResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AntifraudOperationAction component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AntifraudOperationAction antifraudOperationAction = this.action;
        int i5 = i3 + 51;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return antifraudOperationAction;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.stamp;
        }
        throw null;
    }

    public final AntifraudProductAction component4() {
        AntifraudProductAction antifraudProductAction;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 41;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            antifraudProductAction = this.productAction;
            int i4 = 3 / 0;
        } else {
            antifraudProductAction = this.productAction;
        }
        int i5 = i2 + 25;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return antifraudProductAction;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.customerMessage;
        int i5 = i3 + 19;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AntifraudOperationStatus component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.status;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 23;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.antifraudId;
        int i5 = i2 + 45;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AntifraudAnalysisResponse copy$default(AntifraudAnalysisResponse antifraudAnalysisResponse, String str, AntifraudOperationStatus antifraudOperationStatus, String str2, AntifraudProductAction antifraudProductAction, String str3, AntifraudOperationAction antifraudOperationAction, int i, Object obj) {
        AntifraudOperationStatus antifraudOperationStatus2;
        String str4;
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 9;
        ColorUtils = i4 % 128;
        String str5 = (i4 % 2 == 0 ? (i & 1) == 0 : (i & 1) == 0) ? str : antifraudAnalysisResponse.antifraudId;
        if ((i & 2) != 0) {
            int i5 = i3 + 49;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            antifraudOperationStatus2 = antifraudAnalysisResponse.status;
        } else {
            antifraudOperationStatus2 = antifraudOperationStatus;
        }
        if ((i & 4) != 0) {
            int i7 = ColorUtils + 53;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            str4 = antifraudAnalysisResponse.customerMessage;
        } else {
            str4 = str2;
        }
        return antifraudAnalysisResponse.copy(str5, antifraudOperationStatus2, str4, (i & 8) != 0 ? antifraudAnalysisResponse.productAction : antifraudProductAction, (i & 16) != 0 ? antifraudAnalysisResponse.stamp : str3, (i & 32) != 0 ? antifraudAnalysisResponse.action : antifraudOperationAction);
    }
}
