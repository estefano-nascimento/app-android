package br.com.xpinc.antifraud;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.antifraud.domain.models.AntifraudOperationAction;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0012J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b(\u0010\u001aR\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b,\u0010\u001aR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010-\u001a\u0004\b.\u0010/"}, d2 = {"Lbr/com/xpinc/antifraud/AntifraudResult;", "Landroid/os/Parcelable;", "", "antifraudId", "Lbr/com/xpinc/antifraud/AntifraudStatusResult;", "status", "Lbr/com/xpinc/antifraud/AntifraudResultReason;", Constants.REASON, "customerMessage", "Lbr/com/xpinc/antifraud/AntifraudProductActionResult;", "productAction", "stamp", "Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction;", "action", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/antifraud/AntifraudStatusResult;Lbr/com/xpinc/antifraud/AntifraudResultReason;Ljava/lang/String;Lbr/com/xpinc/antifraud/AntifraudProductActionResult;Ljava/lang/String;Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction;)V", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getAntifraudId", "Lbr/com/xpinc/antifraud/AntifraudStatusResult;", "getStatus", "()Lbr/com/xpinc/antifraud/AntifraudStatusResult;", "Lbr/com/xpinc/antifraud/AntifraudResultReason;", "getReason", "()Lbr/com/xpinc/antifraud/AntifraudResultReason;", "getCustomerMessage", "Lbr/com/xpinc/antifraud/AntifraudProductActionResult;", "getProductAction", "()Lbr/com/xpinc/antifraud/AntifraudProductActionResult;", "getStamp", "Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction;", "getAction", "()Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationAction;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AntifraudResult implements Parcelable {
    public static final Parcelable.Creator<AntifraudResult> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final AntifraudOperationAction action;
    private final String antifraudId;
    private final String customerMessage;
    private final AntifraudProductActionResult productAction;
    private final AntifraudResultReason reason;
    private final String stamp;
    private final AntifraudStatusResult status;

    public AntifraudResult(String str, AntifraudStatusResult antifraudStatusResult, AntifraudResultReason antifraudResultReason, String str2, AntifraudProductActionResult antifraudProductActionResult, String str3, AntifraudOperationAction antifraudOperationAction) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(antifraudStatusResult, "");
        Intrinsics.checkNotNullParameter(antifraudProductActionResult, "");
        this.antifraudId = str;
        this.status = antifraudStatusResult;
        this.reason = antifraudResultReason;
        this.customerMessage = str2;
        this.productAction = antifraudProductActionResult;
        this.stamp = str3;
        this.action = antifraudOperationAction;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AntifraudResult(String str, AntifraudStatusResult antifraudStatusResult, AntifraudResultReason antifraudResultReason, String str2, AntifraudProductActionResult antifraudProductActionResult, String str3, AntifraudOperationAction antifraudOperationAction, int i, DefaultConstructorMarker defaultConstructorMarker) {
        AntifraudProductActionResult antifraudProductActionResult2;
        String str4;
        AntifraudResultReason antifraudResultReason2 = (i & 4) != 0 ? null : antifraudResultReason;
        String str5 = (i & 8) != 0 ? null : str2;
        if ((i & 16) != 0) {
            AntifraudProductActionResult antifraudProductActionResult3 = AntifraudProductActionResult.IsEnabledMessageCompanion;
            int i2 = ColorUtils + 43;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            antifraudProductActionResult2 = antifraudProductActionResult3;
        } else {
            antifraudProductActionResult2 = antifraudProductActionResult;
        }
        if ((i & 32) != 0) {
            int i5 = ColorUtils + 113;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str4 = null;
        } else {
            str4 = str3;
        }
        this(str, antifraudStatusResult, antifraudResultReason2, str5, antifraudProductActionResult2, str4, (i & 64) != 0 ? null : antifraudOperationAction);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.writeString(this.antifraudId);
        p0.writeString(this.status.name());
        AntifraudResultReason antifraudResultReason = this.reason;
        if (antifraudResultReason == null) {
            int i4 = ColorUtils + 7;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            p0.writeInt(0);
        } else {
            p0.writeInt(1);
            antifraudResultReason.writeToParcel(p0, p1);
            int i6 = ColorUtils + 29;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        p0.writeString(this.customerMessage);
        p0.writeString(this.productAction.name());
        p0.writeString(this.stamp);
        p0.writeParcelable(this.action, p1);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.antifraudId;
        AntifraudStatusResult antifraudStatusResult = this.status;
        AntifraudResultReason antifraudResultReason = this.reason;
        String str2 = this.customerMessage;
        AntifraudProductActionResult antifraudProductActionResult = this.productAction;
        String str3 = this.stamp;
        AntifraudOperationAction antifraudOperationAction = this.action;
        StringBuilder sb = new StringBuilder("AntifraudResult(antifraudId=");
        sb.append(str);
        sb.append(", status=");
        sb.append(antifraudStatusResult);
        sb.append(", reason=");
        sb.append(antifraudResultReason);
        sb.append(", customerMessage=");
        sb.append(str2);
        sb.append(", productAction=");
        sb.append(antifraudProductActionResult);
        sb.append(", stamp=");
        sb.append(str3);
        sb.append(", action=");
        sb.append(antifraudOperationAction);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 19;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 10 / 0;
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034 A[PHI: r1 r3 r4 r5
      0x0034: PHI (r1v20 int) = (r1v5 int), (r1v22 int) binds: [B:8:0x0030, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r3v4 int) = (r3v1 int), (r3v6 int) binds: [B:8:0x0030, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r4v3 br.com.xpinc.antifraud.AntifraudResultReason) = (r4v0 br.com.xpinc.antifraud.AntifraudResultReason), (r4v5 br.com.xpinc.antifraud.AntifraudResultReason) binds: [B:8:0x0030, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r5v8 int) = (r5v0 int), (r5v9 int) binds: [B:8:0x0030, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032 A[PHI: r1 r3 r5
      0x0032: PHI (r1v6 int) = (r1v5 int), (r1v22 int) binds: [B:8:0x0030, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0032: PHI (r3v2 int) = (r3v1 int), (r3v6 int) binds: [B:8:0x0030, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0032: PHI (r5v1 int) = (r5v0 int), (r5v9 int) binds: [B:8:0x0030, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r10 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.antifraud.AntifraudResult.ColorUtilsCompanion
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.antifraud.AntifraudResult.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L21
            java.lang.String r1 = r10.antifraudId
            int r1 = r1.hashCode()
            br.com.xpinc.antifraud.AntifraudStatusResult r3 = r10.status
            int r3 = r3.hashCode()
            br.com.xpinc.antifraud.AntifraudResultReason r4 = r10.reason
            r5 = 1
            if (r4 != 0) goto L34
            goto L32
        L21:
            java.lang.String r1 = r10.antifraudId
            int r1 = r1.hashCode()
            br.com.xpinc.antifraud.AntifraudStatusResult r3 = r10.status
            int r3 = r3.hashCode()
            br.com.xpinc.antifraud.AntifraudResultReason r4 = r10.reason
            r5 = r2
            if (r4 != 0) goto L34
        L32:
            r4 = r2
            goto L38
        L34:
            int r4 = r4.hashCode()
        L38:
            java.lang.String r6 = r10.customerMessage
            if (r6 != 0) goto L47
            int r6 = br.com.xpinc.antifraud.AntifraudResult.ColorUtils
            int r6 = r6 + 77
            int r7 = r6 % 128
            br.com.xpinc.antifraud.AntifraudResult.ColorUtilsCompanion = r7
            int r6 = r6 % r0
            r6 = r2
            goto L54
        L47:
            int r6 = r6.hashCode()
            int r7 = br.com.xpinc.antifraud.AntifraudResult.ColorUtils
            int r7 = r7 + 99
            int r8 = r7 % 128
            br.com.xpinc.antifraud.AntifraudResult.ColorUtilsCompanion = r8
            int r7 = r7 % r0
        L54:
            br.com.xpinc.antifraud.AntifraudProductActionResult r7 = r10.productAction
            int r7 = r7.hashCode()
            java.lang.String r8 = r10.stamp
            if (r8 != 0) goto L5f
            goto L63
        L5f:
            int r2 = r8.hashCode()
        L63:
            br.com.xpinc.antifraud.domain.models.AntifraudOperationAction r8 = r10.action
            if (r8 == 0) goto L74
            int r5 = br.com.xpinc.antifraud.AntifraudResult.ColorUtilsCompanion
            int r5 = r5 + 61
            int r9 = r5 % 128
            br.com.xpinc.antifraud.AntifraudResult.ColorUtils = r9
            int r5 = r5 % r0
            int r5 = r8.hashCode()
        L74:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r4
            int r1 = r1 * 31
            int r1 = r1 + r6
            int r1 = r1 * 31
            int r1 = r1 + r7
            int r1 = r1 * 31
            int r1 = r1 + r2
            int r1 = r1 * 31
            int r1 = r1 + r5
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.antifraud.AntifraudResult.hashCode():int");
    }

    public final AntifraudStatusResult getStatus() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.status;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getStamp() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 9;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.stamp;
        int i5 = i2 + 5;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AntifraudResultReason getReason() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 15;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        AntifraudResultReason antifraudResultReason = this.reason;
        int i5 = i2 + 121;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 53 / 0;
        }
        return antifraudResultReason;
    }

    public final AntifraudProductActionResult getProductAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.productAction;
        }
        throw null;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AntifraudResult> {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AntifraudResult[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 109;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            AntifraudResult[] antifraudResultArrColorUtils = ColorUtils(i);
            if (i4 != 0) {
                int i5 = 13 / 0;
            }
            int i6 = ColorUtilsCompanion + 33;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return antifraudResultArrColorUtils;
        }

        private static AntifraudResult[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 41;
            FlutterError = i3 % 128;
            AntifraudResult[] antifraudResultArr = new AntifraudResult[i];
            if (i3 % 2 == 0) {
                return antifraudResultArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AntifraudResult createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 115;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            AntifraudResult antifraudResultIsEnabledMessage = IsEnabledMessage(parcel);
            int i4 = ColorUtilsCompanion + 109;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return antifraudResultIsEnabledMessage;
        }

        private static AntifraudResult IsEnabledMessage(Parcel parcel) {
            AntifraudResultReason antifraudResultReason;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            AntifraudStatusResult antifraudStatusResultValueOf = AntifraudStatusResult.valueOf(parcel.readString());
            if (parcel.readInt() == 0) {
                int i2 = FlutterError + 123;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                antifraudResultReason = null;
            } else {
                AntifraudResultReason antifraudResultReasonCreateFromParcel = AntifraudResultReason.CREATOR.createFromParcel(parcel);
                int i4 = ColorUtilsCompanion + 93;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 2 / 5;
                }
                antifraudResultReason = antifraudResultReasonCreateFromParcel;
            }
            return new AntifraudResult(string, antifraudStatusResultValueOf, antifraudResultReason, parcel.readString(), AntifraudProductActionResult.valueOf(parcel.readString()), parcel.readString(), (AntifraudOperationAction) parcel.readParcelable(AntifraudResult.class.getClassLoader()));
        }
    }

    public final String getCustomerMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.customerMessage;
        int i5 = i3 + 107;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAntifraudId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 17;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.antifraudId;
        int i5 = i2 + 31;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AntifraudOperationAction getAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AntifraudOperationAction antifraudOperationAction = this.action;
        int i5 = i3 + 35;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return antifraudOperationAction;
        }
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = ColorUtils + 69;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(p0 instanceof AntifraudResult)) {
            return false;
        }
        AntifraudResult antifraudResult = (AntifraudResult) p0;
        if (!Intrinsics.areEqual(this.antifraudId, antifraudResult.antifraudId)) {
            return false;
        }
        if (this.status != antifraudResult.status) {
            int i3 = ColorUtils + 101;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!Intrinsics.areEqual(this.reason, antifraudResult.reason)) {
            int i4 = ColorUtilsCompanion + 63;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.customerMessage, antifraudResult.customerMessage))) {
            if (this.productAction != antifraudResult.productAction) {
                int i6 = ColorUtilsCompanion + 97;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.stamp, antifraudResult.stamp)) {
                return false;
            }
            if (!(!Intrinsics.areEqual(this.action, antifraudResult.action))) {
                return true;
            }
            int i8 = ColorUtils + 23;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 92 / 0;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 7;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 65;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 25;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
