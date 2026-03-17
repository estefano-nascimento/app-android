package br.com.xpinc.credit.rotativeloan.presentation.payment.resume;

import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentResumeModel;
import com.google.firebase.crashlytics.internal.metadata.QueueFile;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0006\u0010\u001c\u001a\u00020\u0000J\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 J\u0006\u0010!\u001a\u00020\u0000J\u0006\u0010\"\u001a\u00020\u0000J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003Jk\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0001J\u0013\u0010-\u001a\u00020\u00032\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u00062"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/RotativeLoanPaymentResumeViewState;", "", "isSuccess", "", "isLoading", "isError", "errorType", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "navigationTitle", "", "title", "buttonTitle", "buttonLoading", "listDetails", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentResumeModel$Detail;", "<init>", "(ZZZLbr/com/xpinc/credit/network/model/NetworkErrorType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;)V", "()Z", "getErrorType", "()Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "getNavigationTitle", "()Ljava/lang/String;", "getTitle", "getButtonTitle", "getButtonLoading", "getListDetails", "()Ljava/util/List;", "setLoading", "setError", "setSuccess", "model", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentResumeModel;", "startButtonLoading", "stopButtonLoading", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "rotativeloan_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanPaymentResumeViewState {
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private final NetworkErrorType ColorUtils;
    private final boolean ColorUtilsCompanion;
    private final boolean FlutterError;
    private final boolean IsEnabledMessage;
    private final String IsEnabledMessageCompanion;
    private final boolean Messages_gKt;
    private final String ToggleMessage;
    private final String ToggleMessageCompanion;
    private final List<RotativeLoanPaymentResumeModel.Detail> WakelockPlusApi;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        String str2;
        String str3;
        boolean z4;
        List list;
        int i7;
        int i8 = ~i;
        int i9 = ~i3;
        int i10 = ~(i8 | i9);
        int i11 = i8 | i5;
        int i12 = (~i11) | i10;
        int i13 = ~i5;
        int i14 = (~(i3 | i11)) | (~(i9 | i13)) | (~(i13 | i));
        int i15 = i + i5 + i4 + ((-1017789379) * i6) + (461141949 * i2);
        int i16 = i15 * i15;
        int i17 = ((i * (-1063000396)) - 360994079) + (i5 * (-1063001374)) + (i12 * (-978)) + (i14 * 489) + (i10 * 489) + ((-1063000885) * i4) + ((-90181537) * i6) + ((-1548859681) * i2) + (i16 * 816250880);
        int i18 = ((-551480932) * i) + 431816704 + ((-1613042074) * i5) + ((-1061561142) * i12) + (i14 * (-1616703077)) + ((-1616703077) * i10) + (1065222144 * i4) + ((-1727660032) * i6) + (1912995840 * i2) + ((-1005256704) * i16) + (i17 * i17 * 1493368832);
        if (i18 != 1) {
            return i18 != 2 ? FlutterError(objArr) : ColorUtilsCompanion(objArr);
        }
        RotativeLoanPaymentResumeViewState rotativeLoanPaymentResumeViewState = (RotativeLoanPaymentResumeViewState) objArr[0];
        NetworkErrorType networkErrorType = (NetworkErrorType) objArr[1];
        int i19 = 2 % 2;
        int i20 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 81;
        WakelockPlusApiCompanion = i20 % 128;
        if (i20 % 2 != 0) {
            Intrinsics.checkNotNullParameter(networkErrorType, "");
            z = false;
            z2 = true;
            z3 = false;
            str = null;
            str2 = null;
            str3 = null;
            z4 = false;
            list = null;
            i7 = 1152;
        } else {
            Intrinsics.checkNotNullParameter(networkErrorType, "");
            z = false;
            z2 = false;
            z3 = true;
            str = null;
            str2 = null;
            str3 = null;
            z4 = false;
            list = null;
            i7 = 496;
        }
        return IsEnabledMessage(rotativeLoanPaymentResumeViewState, z, z2, z3, networkErrorType, str, str2, str3, z4, list, i7);
    }

    private RotativeLoanPaymentResumeViewState(boolean z, boolean z2, boolean z3, NetworkErrorType networkErrorType, String str, String str2, String str3, boolean z4, List<RotativeLoanPaymentResumeModel.Detail> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.Messages_gKt = z;
        this.IsEnabledMessage = z2;
        this.FlutterError = z3;
        this.ColorUtils = networkErrorType;
        this.ToggleMessageCompanion = str;
        this.ToggleMessage = str2;
        this.IsEnabledMessageCompanion = str3;
        this.ColorUtilsCompanion = z4;
        this.WakelockPlusApi = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ RotativeLoanPaymentResumeViewState(boolean z, boolean z2, boolean z3, NetworkErrorType networkErrorType, String str, String str2, String str3, boolean z4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z5;
        boolean z6;
        boolean z7;
        NetworkErrorType networkErrorType2;
        String str4;
        String str5;
        boolean z8 = false;
        if ((i & 1) != 0) {
            int i2 = 2 % 2;
            z5 = false;
        } else {
            z5 = z;
        }
        if ((i & 2) != 0) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 109;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            z6 = false;
        } else {
            z6 = z2;
        }
        if ((i & 4) != 0) {
            int i5 = WakelockPlusApiCompanion + 85;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            z7 = false;
        } else {
            z7 = z3;
        }
        Object obj = null;
        if ((i & 8) != 0) {
            int i8 = WakelockPlusApiCompanion + 123;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 2 % 2;
            }
            networkErrorType2 = null;
        } else {
            networkErrorType2 = networkErrorType;
        }
        if ((i & 16) != 0) {
            int i10 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 63;
            WakelockPlusApiCompanion = i10 % 128;
            if (i10 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            str4 = "";
        } else {
            str4 = str;
        }
        if ((i & 32) != 0) {
            int i11 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
            WakelockPlusApiCompanion = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = 13 / 0;
            }
            str5 = "";
        } else {
            str5 = str2;
        }
        String str6 = (i & 64) == 0 ? str3 : "";
        if ((i & 128) != 0) {
            int i13 = WakelockPlusApiCompanion + 95;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i13 % 128;
            if (i13 % 2 == 0) {
                z8 = true;
            }
        } else {
            z8 = z4;
        }
        this(z5, z6, z7, networkErrorType2, str4, str5, str6, z8, (i & 256) != 0 ? CollectionsKt.emptyList() : list);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        RotativeLoanPaymentResumeViewState rotativeLoanPaymentResumeViewState = (RotativeLoanPaymentResumeViewState) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanPaymentResumeViewState rotativeLoanPaymentResumeViewStateIsEnabledMessage = IsEnabledMessage(rotativeLoanPaymentResumeViewState, false, true, false, null, null, null, null, false, null, 496);
        int i4 = WakelockPlusApiCompanion + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanPaymentResumeViewStateIsEnabledMessage;
    }

    public final RotativeLoanPaymentResumeViewState ColorUtilsCompanion(RotativeLoanPaymentResumeModel rotativeLoanPaymentResumeModel) {
        RotativeLoanPaymentResumeViewState rotativeLoanPaymentResumeViewStateIsEnabledMessage;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanPaymentResumeModel, "");
            rotativeLoanPaymentResumeViewStateIsEnabledMessage = IsEnabledMessage(this, true, false, true, null, rotativeLoanPaymentResumeModel.getNavigationTitle(), rotativeLoanPaymentResumeModel.getTitle(), rotativeLoanPaymentResumeModel.getButtonTitle(), true, rotativeLoanPaymentResumeModel.getDetails(), 30765);
        } else {
            Intrinsics.checkNotNullParameter(rotativeLoanPaymentResumeModel, "");
            rotativeLoanPaymentResumeViewStateIsEnabledMessage = IsEnabledMessage(this, true, false, false, null, rotativeLoanPaymentResumeModel.getNavigationTitle(), rotativeLoanPaymentResumeModel.getTitle(), rotativeLoanPaymentResumeModel.getButtonTitle(), false, rotativeLoanPaymentResumeModel.getDetails(), 128);
        }
        int i3 = WakelockPlusApiCompanion + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return rotativeLoanPaymentResumeViewStateIsEnabledMessage;
    }

    public final RotativeLoanPaymentResumeViewState WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanPaymentResumeViewState rotativeLoanPaymentResumeViewStateIsEnabledMessage = IsEnabledMessage(this, false, false, false, null, null, null, null, true, null, 383);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 97;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanPaymentResumeViewStateIsEnabledMessage;
    }

    public final RotativeLoanPaymentResumeViewState WakelockPlusApiCompanioncodec2() {
        boolean z;
        boolean z2;
        boolean z3;
        NetworkErrorType networkErrorType;
        String str;
        String str2;
        String str3;
        boolean z4;
        List list;
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            z = true;
            z2 = false;
            z3 = true;
            networkErrorType = null;
            str = null;
            str2 = null;
            str3 = null;
            z4 = true;
            list = null;
            i = 15399;
        } else {
            z = false;
            z2 = false;
            z3 = false;
            networkErrorType = null;
            str = null;
            str2 = null;
            str3 = null;
            z4 = false;
            list = null;
            i = 383;
        }
        RotativeLoanPaymentResumeViewState rotativeLoanPaymentResumeViewStateIsEnabledMessage = IsEnabledMessage(this, z, z2, z3, networkErrorType, str, str2, str3, z4, list, i);
        int i4 = WakelockPlusApiCompanion + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return rotativeLoanPaymentResumeViewStateIsEnabledMessage;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
        boolean zBooleanValue2 = ((Boolean) objArr[1]).booleanValue();
        boolean zBooleanValue3 = ((Boolean) objArr[2]).booleanValue();
        NetworkErrorType networkErrorType = (NetworkErrorType) objArr[3];
        String str = (String) objArr[4];
        String str2 = (String) objArr[5];
        String str3 = (String) objArr[6];
        boolean zBooleanValue4 = ((Boolean) objArr[7]).booleanValue();
        List list = (List) objArr[8];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(list, "");
        RotativeLoanPaymentResumeViewState rotativeLoanPaymentResumeViewState = new RotativeLoanPaymentResumeViewState(zBooleanValue, zBooleanValue2, zBooleanValue3, networkErrorType, str, str2, str3, zBooleanValue4, list);
        int i2 = WakelockPlusApiCompanion + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanPaymentResumeViewState;
        }
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.Messages_gKt;
        boolean z2 = this.IsEnabledMessage;
        boolean z3 = this.FlutterError;
        NetworkErrorType networkErrorType = this.ColorUtils;
        String str = this.ToggleMessageCompanion;
        String str2 = this.ToggleMessage;
        String str3 = this.IsEnabledMessageCompanion;
        boolean z4 = this.ColorUtilsCompanion;
        List<RotativeLoanPaymentResumeModel.Detail> list = this.WakelockPlusApi;
        StringBuilder sb = new StringBuilder("RotativeLoanPaymentResumeViewState(isSuccess=");
        sb.append(z);
        sb.append(", isLoading=");
        sb.append(z2);
        sb.append(", isError=");
        sb.append(z3);
        sb.append(", errorType=");
        sb.append(networkErrorType);
        sb.append(", navigationTitle=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", buttonTitle=");
        sb.append(str3);
        sb.append(", buttonLoading=");
        sb.append(z4);
        sb.append(", listDetails=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 41;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final RotativeLoanPaymentResumeViewState WakelockPlusApiCompanion() {
        return (RotativeLoanPaymentResumeViewState) FlutterError(804315318, QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), -804315318, QueueFile.ElementInputStream.ColorUtilsCompanion(), new Object[]{this});
    }

    public final RotativeLoanPaymentResumeViewState IsEnabledMessageCompanion(NetworkErrorType networkErrorType) {
        return (RotativeLoanPaymentResumeViewState) FlutterError(-1552328892, QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1552328893, QueueFile.ElementInputStream.ColorUtilsCompanion(), new Object[]{this, networkErrorType});
    }

    public final boolean Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 45;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.Messages_gKt;
        int i5 = i2 + 55;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final boolean ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.IsEnabledMessage;
        int i5 = i2 + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 42 / 0;
        }
        return z;
    }

    public final boolean ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.FlutterError;
        int i5 = i2 + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 6 / 0;
        }
        return z;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.Messages_gKt);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.FlutterError);
        NetworkErrorType networkErrorType = this.ColorUtils;
        if (networkErrorType == null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i5 = i4 + 27;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 113;
            WakelockPlusApiCompanion = i7 % 128;
            int i8 = i7 % 2;
            iHashCode = 0;
        } else {
            iHashCode = networkErrorType.hashCode();
        }
        return (((((((((((((((iM * 31) + iM2) * 31) + iM3) * 31) + iHashCode) * 31) + this.ToggleMessageCompanion.hashCode()) * 31) + this.ToggleMessage.hashCode()) * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion)) * 31) + this.WakelockPlusApi.hashCode();
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 73;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        String str = this.ToggleMessage;
        int i5 = i3 + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 53;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.ToggleMessageCompanion;
        int i4 = i3 + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 91 / 0;
        }
        return str;
    }

    public final List<RotativeLoanPaymentResumeModel.Detail> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 93;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<RotativeLoanPaymentResumeModel.Detail> list = this.WakelockPlusApi;
        int i5 = i2 + 81;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final NetworkErrorType IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 123;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        NetworkErrorType networkErrorType = this.ColorUtils;
        int i5 = i3 + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 != 0) {
            return networkErrorType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        boolean z = this.ColorUtilsCompanion;
        int i5 = i3 + 35;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof RotativeLoanPaymentResumeViewState)) {
            return false;
        }
        RotativeLoanPaymentResumeViewState rotativeLoanPaymentResumeViewState = (RotativeLoanPaymentResumeViewState) other;
        if (this.Messages_gKt != rotativeLoanPaymentResumeViewState.Messages_gKt) {
            return false;
        }
        if (this.IsEnabledMessage != rotativeLoanPaymentResumeViewState.IsEnabledMessage) {
            int i2 = WakelockPlusApiCompanion + 95;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (this.FlutterError != rotativeLoanPaymentResumeViewState.FlutterError || !Intrinsics.areEqual(this.ColorUtils, rotativeLoanPaymentResumeViewState.ColorUtils) || !Intrinsics.areEqual(this.ToggleMessageCompanion, rotativeLoanPaymentResumeViewState.ToggleMessageCompanion)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.ToggleMessage, rotativeLoanPaymentResumeViewState.ToggleMessage)) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 89;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, rotativeLoanPaymentResumeViewState.IsEnabledMessageCompanion)) {
            int i6 = WakelockPlusApiCompanion + 125;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (this.ColorUtilsCompanion != rotativeLoanPaymentResumeViewState.ColorUtilsCompanion) {
            return false;
        }
        if (Intrinsics.areEqual(this.WakelockPlusApi, rotativeLoanPaymentResumeViewState.WakelockPlusApi)) {
            return true;
        }
        int i8 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 31;
        WakelockPlusApiCompanion = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    private static RotativeLoanPaymentResumeViewState FlutterError(boolean z, boolean z2, boolean z3, NetworkErrorType networkErrorType, String str, String str2, String str3, boolean z4, List<RotativeLoanPaymentResumeModel.Detail> list) {
        return (RotativeLoanPaymentResumeViewState) FlutterError(-228043886, QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 228043888, QueueFile.ElementInputStream.ColorUtilsCompanion(), new Object[]{Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3), networkErrorType, str, str2, str3, Boolean.valueOf(z4), list});
    }

    private static /* synthetic */ RotativeLoanPaymentResumeViewState IsEnabledMessage(RotativeLoanPaymentResumeViewState rotativeLoanPaymentResumeViewState, boolean z, boolean z2, boolean z3, NetworkErrorType networkErrorType, String str, String str2, String str3, boolean z4, List list, int i) {
        boolean z5;
        NetworkErrorType networkErrorType2;
        String str4;
        boolean z6;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = WakelockPlusApiCompanion + 99;
            int i4 = i3 % 128;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4;
            int i5 = i3 % 2;
            z5 = rotativeLoanPaymentResumeViewState.Messages_gKt;
            int i6 = i4 + 69;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
        } else {
            z5 = z;
        }
        boolean z7 = (i & 2) != 0 ? rotativeLoanPaymentResumeViewState.IsEnabledMessage : z2;
        boolean z8 = (i & 4) != 0 ? rotativeLoanPaymentResumeViewState.FlutterError : z3;
        if ((i & 8) != 0) {
            int i8 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 103;
            WakelockPlusApiCompanion = i8 % 128;
            int i9 = i8 % 2;
            networkErrorType2 = rotativeLoanPaymentResumeViewState.ColorUtils;
        } else {
            networkErrorType2 = networkErrorType;
        }
        if ((i & 16) != 0) {
            int i10 = WakelockPlusApiCompanion + 31;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i10 % 128;
            int i11 = i10 % 2;
            str4 = rotativeLoanPaymentResumeViewState.ToggleMessageCompanion;
        } else {
            str4 = str;
        }
        String str5 = (i & 32) != 0 ? rotativeLoanPaymentResumeViewState.ToggleMessage : str2;
        String str6 = (i & 64) != 0 ? rotativeLoanPaymentResumeViewState.IsEnabledMessageCompanion : str3;
        if ((i & 128) != 0) {
            int i12 = WakelockPlusApiCompanion + 43;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i12 % 128;
            int i13 = i12 % 2;
            z6 = rotativeLoanPaymentResumeViewState.ColorUtilsCompanion;
        } else {
            z6 = z4;
        }
        return (RotativeLoanPaymentResumeViewState) FlutterError(-228043886, QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 228043888, QueueFile.ElementInputStream.ColorUtilsCompanion(), new Object[]{Boolean.valueOf(z5), Boolean.valueOf(z7), Boolean.valueOf(z8), networkErrorType2, str4, str5, str6, Boolean.valueOf(z6), (i & 256) != 0 ? rotativeLoanPaymentResumeViewState.WakelockPlusApi : list});
    }

    public RotativeLoanPaymentResumeViewState() {
        this(false, false, false, null, null, null, null, false, null, 511, null);
    }
}
