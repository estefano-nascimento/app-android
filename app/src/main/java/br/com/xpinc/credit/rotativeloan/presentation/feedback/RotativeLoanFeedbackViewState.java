package br.com.xpinc.credit.rotativeloan.presentation.feedback;

import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackVO;
import io.ktor.http.ParametersKt;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0017J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003JG\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006$"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/feedback/RotativeLoanFeedbackViewState;", "", "isSuccess", "", "isError", "errorType", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "title", "", "description", "illustration", "<init>", "(ZZLbr/com/xpinc/credit/network/model/NetworkErrorType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()Z", "getErrorType", "()Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "getTitle", "()Ljava/lang/String;", "getDescription", "getIllustration", "setError", "setSuccess", "model", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackVO;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "rotativeloan_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanFeedbackViewState {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;
    private final NetworkErrorType ColorUtils;
    private final String ColorUtilsCompanion;
    private final String FlutterError;
    private final boolean IsEnabledMessage;
    private final boolean IsEnabledMessageCompanion;
    private final String ToggleMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~((~i5) | i4);
        int i8 = (~((~i4) | (~i6))) | i7;
        int i9 = i4 | i6;
        int i10 = i4 + i6 + i2 + ((-39394691) * i3) + ((-2104995841) * i);
        int i11 = i10 * i10;
        int i12 = (i4 * (-1880913482)) + 198443008 + ((-1880913482) * i6) + ((-1126725195) * i7) + (i8 * 1126725195) + (1126725195 * i9) + ((-754188288) * i2) + ((-1529085952) * i3) + ((-319553536) * i) + ((-289079296) * i11);
        int i13 = ((i4 * 1773844906) - 1404835566) + (i6 * 1773844906) + (i7 * (-613)) + (i8 * 613) + (i9 * 613) + (i2 * 1773845519) + (i3 * 1055723859) + (i * 1996616689) + (i11 * (-1450508288));
        if (i12 + (i13 * i13 * (-778371072)) != 1) {
            return ColorUtilsCompanion(objArr);
        }
        RotativeLoanFeedbackViewState rotativeLoanFeedbackViewState = (RotativeLoanFeedbackViewState) objArr[0];
        int i14 = 2 % 2;
        boolean z = rotativeLoanFeedbackViewState.IsEnabledMessageCompanion;
        boolean z2 = rotativeLoanFeedbackViewState.IsEnabledMessage;
        NetworkErrorType networkErrorType = rotativeLoanFeedbackViewState.ColorUtils;
        String str = rotativeLoanFeedbackViewState.ToggleMessageCompanion;
        String str2 = rotativeLoanFeedbackViewState.FlutterError;
        String str3 = rotativeLoanFeedbackViewState.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("RotativeLoanFeedbackViewState(isSuccess=");
        sb.append(z);
        sb.append(", isError=");
        sb.append(z2);
        sb.append(", errorType=");
        sb.append(networkErrorType);
        sb.append(", title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", illustration=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i15 = WakelockPlusApi + 99;
        Messages_gKt = i15 % 128;
        int i16 = i15 % 2;
        return string;
    }

    private RotativeLoanFeedbackViewState(boolean z, boolean z2, NetworkErrorType networkErrorType, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.IsEnabledMessageCompanion = z;
        this.IsEnabledMessage = z2;
        this.ColorUtils = networkErrorType;
        this.ToggleMessageCompanion = str;
        this.FlutterError = str2;
        this.ColorUtilsCompanion = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ RotativeLoanFeedbackViewState(boolean z, boolean z2, NetworkErrorType networkErrorType, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z3;
        String str4;
        if ((i & 1) != 0) {
            int i2 = WakelockPlusApi + 55;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            z = false;
        }
        if ((i & 2) != 0) {
            int i4 = Messages_gKt + 71;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            z3 = false;
        } else {
            z3 = z2;
        }
        if ((i & 4) != 0) {
            int i6 = WakelockPlusApi + 97;
            Messages_gKt = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 4 / 0;
            }
            int i8 = 2 % 2;
            networkErrorType = null;
        }
        NetworkErrorType networkErrorType2 = networkErrorType;
        String str5 = (i & 8) != 0 ? "" : str;
        String str6 = (i & 16) != 0 ? "" : str2;
        if ((i & 32) != 0) {
            int i9 = 2 % 2;
            str4 = "";
        } else {
            str4 = str3;
        }
        this(z, z3, networkErrorType2, str5, str6, str4);
    }

    public final RotativeLoanFeedbackViewState FlutterError(NetworkErrorType networkErrorType) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 5;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(networkErrorType, "");
        RotativeLoanFeedbackViewState rotativeLoanFeedbackViewStateIsEnabledMessageCompanion = IsEnabledMessageCompanion(this, networkErrorType);
        int i4 = WakelockPlusApi + 21;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 92 / 0;
        }
        return rotativeLoanFeedbackViewStateIsEnabledMessageCompanion;
    }

    public static RotativeLoanFeedbackViewState ColorUtils(RotativeLoanFeedbackVO rotativeLoanFeedbackVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanFeedbackVO, "");
        RotativeLoanFeedbackViewState rotativeLoanFeedbackViewStateIsEnabledMessageCompanion = IsEnabledMessageCompanion(true, false, null, rotativeLoanFeedbackVO.getTitle(), rotativeLoanFeedbackVO.getDescription(), rotativeLoanFeedbackVO.getIllustration());
        int i4 = WakelockPlusApi + 111;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 13 / 0;
        }
        return rotativeLoanFeedbackViewStateIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        RotativeLoanFeedbackViewState rotativeLoanFeedbackViewState = (RotativeLoanFeedbackViewState) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 3;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        NetworkErrorType networkErrorType = rotativeLoanFeedbackViewState.ColorUtils;
        int i5 = i3 + 99;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return networkErrorType;
        }
        throw null;
    }

    public final String toString() {
        Object[] objArr = {this};
        return (String) IsEnabledMessageCompanion(ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), -764578036, ParametersKt.IsEnabledMessage(), objArr, 764578037);
    }

    public final boolean Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 59;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.IsEnabledMessageCompanion;
        int i5 = i2 + 119;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 25;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.IsEnabledMessage;
        int i5 = i2 + 93;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
        NetworkErrorType networkErrorType = this.ColorUtils;
        if (networkErrorType == null) {
            int i3 = WakelockPlusApi + 43;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            i = 0;
        } else {
            int iHashCode = networkErrorType.hashCode();
            int i5 = WakelockPlusApi + 45;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            i = iHashCode;
        }
        return (((((((((iM * 31) + iM2) * 31) + i) * 31) + this.ToggleMessageCompanion.hashCode()) * 31) + this.FlutterError.hashCode()) * 31) + this.ColorUtilsCompanion.hashCode();
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 121;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ToggleMessageCompanion;
        }
        throw null;
    }

    public final String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.ColorUtilsCompanion;
        int i4 = i3 + 113;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final NetworkErrorType FlutterError() {
        Object[] objArr = {this};
        return (NetworkErrorType) IsEnabledMessageCompanion(ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), 2131520334, ParametersKt.IsEnabledMessage(), objArr, -2131520334);
    }

    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        String str = this.FlutterError;
        int i5 = i3 + 19;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 37;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof RotativeLoanFeedbackViewState)) {
            int i5 = i2 + 105;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        RotativeLoanFeedbackViewState rotativeLoanFeedbackViewState = (RotativeLoanFeedbackViewState) other;
        if (this.IsEnabledMessageCompanion != rotativeLoanFeedbackViewState.IsEnabledMessageCompanion) {
            return false;
        }
        if (this.IsEnabledMessage != rotativeLoanFeedbackViewState.IsEnabledMessage) {
            int i7 = i2 + 25;
            WakelockPlusApi = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.ColorUtils, rotativeLoanFeedbackViewState.ColorUtils) || !Intrinsics.areEqual(this.ToggleMessageCompanion, rotativeLoanFeedbackViewState.ToggleMessageCompanion) || !Intrinsics.areEqual(this.FlutterError, rotativeLoanFeedbackViewState.FlutterError)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.ColorUtilsCompanion, rotativeLoanFeedbackViewState.ColorUtilsCompanion))) {
            return true;
        }
        int i9 = WakelockPlusApi + 13;
        Messages_gKt = i9 % 128;
        if (i9 % 2 == 0) {
            return false;
        }
        throw null;
    }

    private static RotativeLoanFeedbackViewState IsEnabledMessageCompanion(boolean z, boolean z2, NetworkErrorType networkErrorType, String str, String str2, String str3) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        RotativeLoanFeedbackViewState rotativeLoanFeedbackViewState = new RotativeLoanFeedbackViewState(z, z2, networkErrorType, str, str2, str3);
        int i2 = Messages_gKt + 111;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanFeedbackViewState;
        }
        throw null;
    }

    private static /* synthetic */ RotativeLoanFeedbackViewState IsEnabledMessageCompanion(RotativeLoanFeedbackViewState rotativeLoanFeedbackViewState, NetworkErrorType networkErrorType) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        Messages_gKt = i2 % 128;
        RotativeLoanFeedbackViewState rotativeLoanFeedbackViewStateIsEnabledMessageCompanion = i2 % 2 != 0 ? IsEnabledMessageCompanion(false, false, networkErrorType, rotativeLoanFeedbackViewState.ToggleMessageCompanion, rotativeLoanFeedbackViewState.FlutterError, rotativeLoanFeedbackViewState.ColorUtilsCompanion) : IsEnabledMessageCompanion(false, true, networkErrorType, rotativeLoanFeedbackViewState.ToggleMessageCompanion, rotativeLoanFeedbackViewState.FlutterError, rotativeLoanFeedbackViewState.ColorUtilsCompanion);
        int i3 = Messages_gKt + 97;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 91 / 0;
        }
        return rotativeLoanFeedbackViewStateIsEnabledMessageCompanion;
    }

    public RotativeLoanFeedbackViewState() {
        this(false, false, null, null, null, null, 63, null);
    }
}
