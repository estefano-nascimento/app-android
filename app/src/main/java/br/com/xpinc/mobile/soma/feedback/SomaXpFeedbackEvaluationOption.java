package br.com.xpinc.mobile.soma.feedback;

import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0010\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0015R\u001a\u0010\u001b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0013R\u001a\u0010\u0018\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0013R\u001a\u0010\u0019\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u0019\u0010\u001fR\u001a\u0010!\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b \u0010\u001fR\u001c\u0010\"\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b!\u0010\u0015R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0017\u001a\u0004\b\"\u0010\u0015R\u001c\u0010#\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010$\u001a\u0004\b\u0016\u0010%R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b\u001c\u0010%"}, d2 = {"Lbr/com/xpinc/mobile/soma/feedback/SomaXpFeedbackEvaluationOption;", "", "", "p0", "", "p1", "p2", "", "p3", "p4", "p5", "p6", "p7", "p8", "<init>", "(Ljava/lang/String;IIZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ColorUtilsCompanion", "IsEnabledMessage", "I", "FlutterError", "ToggleMessage", "ToggleMessageCompanion", "Z", "()Z", "Messages_gKt", "ColorUtils", "WakelockPlusApi", "WakelockPlusApiCompanion", "Ljava/lang/Integer;", "()Ljava/lang/Integer;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaXpFeedbackEvaluationOption {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCodec = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Integer WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int FlutterError;
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final boolean ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Integer ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final String ToggleMessage;

    private SomaXpFeedbackEvaluationOption(String str, int i, int i2, boolean z, boolean z2, String str2, String str3, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessageCompanion = str;
        this.FlutterError = i;
        this.ColorUtilsCompanion = i2;
        this.IsEnabledMessage = z;
        this.ColorUtils = z2;
        this.WakelockPlusApi = str2;
        this.ToggleMessage = str3;
        this.WakelockPlusApiCompanion = num;
        this.ToggleMessageCompanion = num2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpFeedbackEvaluationOption(String str, int i, int i2, boolean z, boolean z2, String str2, String str3, Integer num, Integer num2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z3;
        String str4;
        Integer num3;
        Integer num4;
        if ((i3 & 8) != 0) {
            int i4 = ToggleMessageCompanion + 67;
            WakelockPlusApiCodec = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 % 2;
            }
            z3 = false;
        } else {
            z3 = z;
        }
        boolean z4 = (i3 & 16) != 0 ? false : z2;
        if ((i3 & 32) != 0) {
            int i6 = 2 % 2;
            str4 = null;
        } else {
            str4 = str2;
        }
        String str5 = (i3 & 64) != 0 ? null : str3;
        if ((i3 & 128) != 0) {
            int i7 = WakelockPlusApiCodec + 63;
            ToggleMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                throw null;
            }
            int i8 = 2 % 2;
            num3 = null;
        } else {
            num3 = num;
        }
        if ((i3 & 256) != 0) {
            int i9 = WakelockPlusApiCodec + 53;
            ToggleMessageCompanion = i9 % 128;
            if (i9 % 2 == 0) {
                int i10 = 2 % 2;
            }
            num4 = null;
        } else {
            num4 = num2;
        }
        this(str, i, i2, z3, z4, str4, str5, num3, num4);
    }

    public static /* synthetic */ Object ColorUtils(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = i7 | i3;
        int i9 = (~i8) | (~(i7 | i2));
        int i10 = (~((~i2) | i7 | (~i3))) | (~(i6 | i3));
        int i11 = i6 + i3 + i + ((-540997959) * i5) + (162607451 * i4);
        int i12 = i11 * i11;
        int i13 = ((-612843245) * i6) + 1723858944 + (1667710703 * i3) + (i9 * (-1007206674)) + (1007206674 * i8) + ((-1007206674) * i10) + ((-1620049920) * i) + ((-672137216) * i5) + (483393536 * i4) + (377683968 * i12);
        int i14 = (i6 * 228155117) + 240245784 + (i3 * 228155665) + (i9 * 274) + (i8 * (-274)) + (i10 * 274) + (i * 228155391) + (i5 * (-329950905)) + (i4 * (-2026639707)) + (i12 * 159186944);
        if (i13 + (i14 * i14 * (-1451425792)) == 1) {
            return IsEnabledMessage(objArr);
        }
        SomaXpFeedbackEvaluationOption somaXpFeedbackEvaluationOption = (SomaXpFeedbackEvaluationOption) objArr[0];
        int i15 = 2 % 2;
        int i16 = ToggleMessageCompanion + 85;
        int i17 = i16 % 128;
        WakelockPlusApiCodec = i17;
        int i18 = i16 % 2;
        int i19 = somaXpFeedbackEvaluationOption.ColorUtilsCompanion;
        int i20 = i17 + 37;
        ToggleMessageCompanion = i20 % 128;
        int i21 = i20 % 2;
        return Integer.valueOf(i19);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SomaXpFeedbackEvaluationOption somaXpFeedbackEvaluationOption = (SomaXpFeedbackEvaluationOption) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 53;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = somaXpFeedbackEvaluationOption.ToggleMessage;
        int i5 = i2 + 67;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 24 / 0;
        }
        return str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessageCompanion;
        int i2 = this.FlutterError;
        int i3 = this.ColorUtilsCompanion;
        boolean z = this.IsEnabledMessage;
        boolean z2 = this.ColorUtils;
        String str2 = this.WakelockPlusApi;
        String str3 = this.ToggleMessage;
        Integer num = this.WakelockPlusApiCompanion;
        Integer num2 = this.ToggleMessageCompanion;
        StringBuilder sb = new StringBuilder("SomaXpFeedbackEvaluationOption(IsEnabledMessageCompanion=");
        sb.append(str);
        sb.append(", FlutterError=");
        sb.append(i2);
        sb.append(", ColorUtilsCompanion=");
        sb.append(i3);
        sb.append(", IsEnabledMessage=");
        sb.append(z);
        sb.append(", ColorUtils=");
        sb.append(z2);
        sb.append(", WakelockPlusApi=");
        sb.append(str2);
        sb.append(", ToggleMessage=");
        sb.append(str3);
        sb.append(", WakelockPlusApiCompanion=");
        sb.append(num);
        sb.append(", ToggleMessageCompanion=");
        sb.append(num2);
        sb.append(")");
        String string = sb.toString();
        int i4 = WakelockPlusApiCodec + 99;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 89;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.IsEnabledMessageCompanion.hashCode();
        int i4 = this.FlutterError;
        int i5 = this.ColorUtilsCompanion;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
        String str = this.WakelockPlusApi;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        String str2 = this.ToggleMessage;
        if (str2 == null) {
            int i6 = WakelockPlusApiCodec + 79;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
        }
        Integer num = this.WakelockPlusApiCompanion;
        int iHashCode4 = num == null ? 0 : num.hashCode();
        Integer num2 = this.ToggleMessageCompanion;
        return (((((((((((((((iHashCode2 * 31) + i4) * 31) + i5) * 31) + iM) * 31) + iM2) * 31) + iHashCode3) * 31) + iHashCode) * 31) + iHashCode4) * 31) + (num2 != null ? num2.hashCode() : 0);
    }

    public final int ToggleMessageCompanion() {
        Object[] objArr = {this};
        return ((Integer) ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), objArr, 477856217, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -477856217)).intValue();
    }

    public final boolean Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 93;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.ColorUtils;
        int i5 = i2 + 71;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer ToggleMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 77;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Integer num = this.ToggleMessageCompanion;
        int i4 = i2 + 19;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final String WakelockPlusApi() {
        Object[] objArr = {this};
        return (String) ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), objArr, 2105571058, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -2105571057);
    }

    public final Integer IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 95;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        int i4 = i2 % 2;
        Integer num = this.WakelockPlusApiCompanion;
        int i5 = i3 + 29;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 83;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.WakelockPlusApi;
        int i4 = i2 + 75;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 25;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        int i4 = i2 % 2;
        String str = this.IsEnabledMessageCompanion;
        int i5 = i3 + 77;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 53 / 0;
        }
        return str;
    }

    public final int FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 39;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError;
        }
        throw null;
    }

    public final boolean IsEnabledMessage() {
        boolean z;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 11;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        if (i2 % 2 == 0) {
            z = this.IsEnabledMessage;
            int i4 = 96 / 0;
        } else {
            z = this.IsEnabledMessage;
        }
        int i5 = i3 + 3;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 71 / 0;
        }
        return z;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        Object obj = null;
        if (this == p0) {
            int i2 = ToggleMessageCompanion + 113;
            WakelockPlusApiCodec = i2 % 128;
            if (i2 % 2 != 0) {
                return true;
            }
            throw null;
        }
        if (!(p0 instanceof SomaXpFeedbackEvaluationOption)) {
            return false;
        }
        SomaXpFeedbackEvaluationOption somaXpFeedbackEvaluationOption = (SomaXpFeedbackEvaluationOption) p0;
        if ((!Intrinsics.areEqual(this.IsEnabledMessageCompanion, somaXpFeedbackEvaluationOption.IsEnabledMessageCompanion)) || this.FlutterError != somaXpFeedbackEvaluationOption.FlutterError) {
            return false;
        }
        if (this.ColorUtilsCompanion != somaXpFeedbackEvaluationOption.ColorUtilsCompanion) {
            int i3 = ToggleMessageCompanion + 45;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (this.IsEnabledMessage != somaXpFeedbackEvaluationOption.IsEnabledMessage) {
            return false;
        }
        if (this.ColorUtils != somaXpFeedbackEvaluationOption.ColorUtils) {
            int i5 = WakelockPlusApiCodec + 49;
            ToggleMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
        if (!Intrinsics.areEqual(this.WakelockPlusApi, somaXpFeedbackEvaluationOption.WakelockPlusApi)) {
            return false;
        }
        if (Intrinsics.areEqual(this.ToggleMessage, somaXpFeedbackEvaluationOption.ToggleMessage)) {
            return Intrinsics.areEqual(this.WakelockPlusApiCompanion, somaXpFeedbackEvaluationOption.WakelockPlusApiCompanion) && Intrinsics.areEqual(this.ToggleMessageCompanion, somaXpFeedbackEvaluationOption.ToggleMessageCompanion);
        }
        int i6 = ToggleMessageCompanion + 41;
        WakelockPlusApiCodec = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }
}
