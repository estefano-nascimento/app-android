package br.com.xpinc.plugin.xpscanner;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001aB\u0011\b\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B-\u0012\u0006\u0010\u0003\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\u000bJ\u001a\u0010\f\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0011\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/plugin/xpscanner/XPScannerResult;", "", "Lbr/com/xpinc/plugin/xpscanner/XPScannerResult$Builder;", "p0", "<init>", "(Lbr/com/xpinc/plugin/xpscanner/XPScannerResult$Builder;)V", "", "", "p1", "p2", "p3", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ColorUtilsCompanion", "()Ljava/lang/String;", "toString", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtils", "IsEnabledMessageCompanion", "FlutterError", "Z", "Builder"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class XPScannerResult {
    private static int ColorUtils = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String ColorUtils;
    private final boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    private XPScannerResult(boolean z, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        this.FlutterError = z;
        this.ColorUtilsCompanion = str;
        this.ColorUtils = str2;
        this.IsEnabledMessage = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private XPScannerResult(Builder builder) {
        boolean zColorUtils = builder.ColorUtils();
        String strColorUtilsCompanion = builder.ColorUtilsCompanion();
        if (strColorUtilsCompanion == null) {
            int i = ColorUtils + 57;
            ToggleMessageCompanion = i % 128;
            if (i % 2 != 0) {
                strColorUtilsCompanion = XPScannerActionFeedback.ColorUtilsCompanion.name();
                int i2 = ColorUtils + 13;
                ToggleMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 2 % 2;
                }
            } else {
                XPScannerActionFeedback.ColorUtilsCompanion.name();
                throw null;
            }
        }
        this(zColorUtils, strColorUtilsCompanion, builder.IsEnabledMessageCompanion(), builder.FlutterError());
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0010¢\u0006\u0004\b\u0006\u0010\u0011R(\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u000b8\u0007@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R(\u0010\t\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u000b8\u0007@BX\u0087\u000e¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0006\u0010\u0015R(\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u000b8\u0007@BX\u0087\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u000e\u0010\u0015R$\u0010\u0006\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00108\u0007@BX\u0087\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017"}, d2 = {"Lbr/com/xpinc/plugin/xpscanner/XPScannerResult$Builder;", "", "<init>", "()V", "Lbr/com/xpinc/plugin/xpscanner/XPScannerActionFeedback;", "p0", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/plugin/xpscanner/XPScannerActionFeedback;)Lbr/com/xpinc/plugin/xpscanner/XPScannerResult$Builder;", "Lbr/com/xpinc/plugin/xpscanner/XPScannerResult;", "IsEnabledMessage", "()Lbr/com/xpinc/plugin/xpscanner/XPScannerResult;", "", "(Ljava/lang/String;)Lbr/com/xpinc/plugin/xpscanner/XPScannerResult$Builder;", "Lbr/com/xpinc/plugin/xpscanner/XPScannerErrorType;", "FlutterError", "(Lbr/com/xpinc/plugin/xpscanner/XPScannerErrorType;)Lbr/com/xpinc/plugin/xpscanner/XPScannerResult$Builder;", "", "(Z)Lbr/com/xpinc/plugin/xpscanner/XPScannerResult$Builder;", "ColorUtils", "Ljava/lang/String;", "ColorUtilsCompanion", "()Ljava/lang/String;", "Z", "()Z"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Builder {
        private static int IsEnabledMessageCompanion = 0;
        private static int WakelockPlusApi = 1;
        private String ColorUtils;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private boolean IsEnabledMessageCompanion;
        private String FlutterError;
        private String IsEnabledMessage;

        public final Builder IsEnabledMessage(String p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 13;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessage = p0;
            int i4 = WakelockPlusApi + 103;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return this;
        }

        public final Builder FlutterError(XPScannerErrorType p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 17;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError = p0.name();
            int i4 = IsEnabledMessageCompanion + 63;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            return this;
        }

        public final Builder IsEnabledMessageCompanion(boolean p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 47;
            int i3 = i2 % 128;
            WakelockPlusApi = i3;
            if (i2 % 2 == 0) {
                this.IsEnabledMessageCompanion = p0;
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            this.IsEnabledMessageCompanion = p0;
            int i4 = i3 + 29;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return this;
        }

        public final Builder IsEnabledMessageCompanion(XPScannerActionFeedback p0) {
            String strName;
            int i = 2 % 2;
            if (p0 != null) {
                strName = p0.name();
                int i2 = IsEnabledMessageCompanion + 95;
                WakelockPlusApi = i2 % 128;
                int i3 = i2 % 2;
            } else {
                strName = null;
            }
            this.ColorUtils = strName;
            int i4 = WakelockPlusApi + 99;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return this;
        }

        public final XPScannerResult IsEnabledMessage() {
            int i = 2 % 2;
            XPScannerResult xPScannerResult = new XPScannerResult(this, null);
            int i2 = IsEnabledMessageCompanion + 115;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            return xPScannerResult;
        }

        public final boolean ColorUtils() {
            boolean z;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 117;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 == 0) {
                z = this.IsEnabledMessageCompanion;
                int i4 = 46 / 0;
            } else {
                z = this.IsEnabledMessageCompanion;
            }
            int i5 = i2 + 61;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final String FlutterError() {
            String str;
            int i = 2 % 2;
            int i2 = WakelockPlusApi;
            int i3 = i2 + 107;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                str = this.FlutterError;
                int i4 = 28 / 0;
            } else {
                str = this.FlutterError;
            }
            int i5 = i2 + 41;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = WakelockPlusApi + 101;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.IsEnabledMessage;
            int i4 = i3 + 123;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = WakelockPlusApi + 79;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.ColorUtils;
            int i5 = i3 + 69;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }
    }

    public final String ColorUtilsCompanion() throws JSONException {
        int i = 2 % 2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("content", this.ColorUtils);
        jSONObject.putOpt("errorType", this.IsEnabledMessage);
        jSONObject.putOpt(FirebaseAnalytics.Param.SUCCESS, Boolean.valueOf(this.FlutterError));
        jSONObject.putOpt("actionFeedback", this.ColorUtilsCompanion);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i2 = ColorUtils + 85;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.FlutterError;
        String str = this.ColorUtilsCompanion;
        String str2 = this.ColorUtils;
        String str3 = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("XPScannerResult(FlutterError=");
        sb.append(z);
        sb.append(", ColorUtilsCompanion=");
        sb.append(str);
        sb.append(", ColorUtils=");
        sb.append(str2);
        sb.append(", IsEnabledMessage=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ToggleMessageCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    public final int hashCode() {
        int i = 2 % 2;
        boolean z = this.FlutterError;
        ?? r1 = z;
        if (z) {
            int i2 = ColorUtils;
            int i3 = i2 + 103;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 93;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            r1 = 1;
        }
        int iHashCode = this.ColorUtilsCompanion.hashCode();
        String str = this.ColorUtils;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        String str2 = this.IsEnabledMessage;
        return (((((r1 * 31) + iHashCode) * 31) + iHashCode2) * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 59;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof XPScannerResult)) {
            int i5 = i2 + 9;
            ToggleMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        XPScannerResult xPScannerResult = (XPScannerResult) p0;
        if (this.FlutterError != xPScannerResult.FlutterError || !Intrinsics.areEqual(this.ColorUtilsCompanion, xPScannerResult.ColorUtilsCompanion)) {
            return false;
        }
        if (Intrinsics.areEqual(this.ColorUtils, xPScannerResult.ColorUtils)) {
            return Intrinsics.areEqual(this.IsEnabledMessage, xPScannerResult.IsEnabledMessage);
        }
        int i6 = ColorUtils + 59;
        ToggleMessageCompanion = i6 % 128;
        return i6 % 2 == 0;
    }

    public /* synthetic */ XPScannerResult(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }
}
