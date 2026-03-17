package br.com.xpinc.credit.rotativeloan.presentation.payment.partial;

import br.com.xp.productoperations.suitability.presentation.SuitabilityChangePresenter;
import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentPartialModel;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013J\u0006\u0010!\u001a\u00020\u0000J\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010*\u001a\u00020\tHÆ\u0003J\t\u0010+\u001a\u00020\u000bHÆ\u0003J\t\u0010,\u001a\u00020\tHÆ\u0003J\t\u0010-\u001a\u00020\u000bHÆ\u0003J\t\u0010.\u001a\u00020\tHÆ\u0003J\t\u0010/\u001a\u00020\tHÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\t\u00101\u001a\u00020\tHÆ\u0003J\u0083\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\tHÆ\u0001J\u0013\u00103\u001a\u00020\u00032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0011\u0010\u0010\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0011\u0010\u0011\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018¨\u00068"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/RotativeLoanPaymentPartialViewState;", "", "isSuccess", "", "isLoading", "isError", "errorType", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "navigationTitle", "", "debitBalanceValue", "", "debitBalanceErrorMessage", "customerBalanceValue", "customerBalanceErrorMessage", "detailLabel", "detailValue", "buttonTitle", "<init>", "(ZZZLbr/com/xpinc/credit/network/model/NetworkErrorType;Ljava/lang/String;DLjava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()Z", "getErrorType", "()Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "getNavigationTitle", "()Ljava/lang/String;", "getDebitBalanceValue", "()D", "getDebitBalanceErrorMessage", "getCustomerBalanceValue", "getCustomerBalanceErrorMessage", "getDetailLabel", "getDetailValue", "getButtonTitle", "setLoading", "setError", "setSuccess", "model", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "", "toString", "rotativeloan_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanPaymentPartialViewState {
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private final boolean ArtificialStackFrames;
    private final String ColorUtils;
    private final double ColorUtilsCompanion;
    private final String FlutterError;
    private final String IsEnabledMessage;
    private final double IsEnabledMessageCompanion;
    private final boolean Messages_gKt;
    private final String ToggleMessage;
    private final boolean ToggleMessageCompanion;
    private final NetworkErrorType WakelockPlusApi;
    private final String WakelockPlusApiCompanion;
    private final String WakelockPlusApiCompanionExternalSyntheticLambda1;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i2;
        int i8 = ~(i7 | i3);
        int i9 = ~i3;
        int i10 = ~(i9 | i2);
        int i11 = ~((~i5) | i3);
        int i12 = i10 | i11;
        int i13 = i11 | (~(i7 | i9));
        int i14 = i3 + i2 + i4 + ((-1232316077) * i) + ((-263306238) * i6);
        int i15 = i14 * i14;
        int i16 = (((-69115011) * i3) - 1785593856) + (933837065 * i2) + (763021048 * i8) + (1765973124 * i12) + ((-1765973124) * i13) + (1696858112 * i4) + (1319895040 * i) + (1514668032 * i6) + (1334968320 * i15);
        int i17 = ((i3 * (-2046307327)) - 1888090795) + (i2 * (-2046308995)) + (i8 * 1112) + (i12 * (-556)) + (i13 * 556) + (i4 * (-2046307883)) + (i * 1526207759) + (i6 * (-1095616598)) + (i15 * 1719271424);
        int i18 = i16 + (i17 * i17 * 2111700992);
        return i18 != 1 ? i18 != 2 ? IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
    }

    private RotativeLoanPaymentPartialViewState(boolean z, boolean z2, boolean z3, NetworkErrorType networkErrorType, String str, double d, String str2, double d2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        this.ArtificialStackFrames = z;
        this.ToggleMessageCompanion = z2;
        this.Messages_gKt = z3;
        this.WakelockPlusApi = networkErrorType;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = str;
        this.IsEnabledMessageCompanion = d;
        this.FlutterError = str2;
        this.ColorUtilsCompanion = d2;
        this.IsEnabledMessage = str3;
        this.ToggleMessage = str4;
        this.WakelockPlusApiCompanion = str5;
        this.ColorUtils = str6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ RotativeLoanPaymentPartialViewState(boolean z, boolean z2, boolean z3, NetworkErrorType networkErrorType, String str, double d, String str2, double d2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z4;
        NetworkErrorType networkErrorType2;
        double d3;
        String str7;
        String str8;
        String str9;
        String str10;
        if ((i & 1) != 0) {
            int i2 = WakelockPlusApiCompanioncodec2 + 71;
            WakelockPlusApiCodec = i2 % 128;
            z4 = i2 % 2 != 0;
            int i3 = 2 % 2;
        } else {
            z4 = z;
        }
        boolean z5 = (i & 2) != 0 ? false : z2;
        boolean z6 = (i & 4) != 0 ? false : z3;
        if ((i & 8) != 0) {
            int i4 = WakelockPlusApiCompanioncodec2 + 99;
            WakelockPlusApiCodec = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 2;
            }
            networkErrorType2 = null;
        } else {
            networkErrorType2 = networkErrorType;
        }
        String str11 = (i & 16) != 0 ? "" : str;
        double d4 = (i & 32) != 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d;
        String str12 = (i & 64) != 0 ? "" : str2;
        if ((i & 128) != 0) {
            int i6 = WakelockPlusApiCompanioncodec2 + 9;
            WakelockPlusApiCodec = i6 % 128;
            d3 = i6 % 2 != 0 ? 1.0d : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            int i7 = 2 % 2;
        } else {
            d3 = d2;
        }
        if ((i & 256) != 0) {
            int i8 = WakelockPlusApiCodec + 7;
            WakelockPlusApiCompanioncodec2 = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 93 / 0;
            }
            str7 = "";
        } else {
            str7 = str3;
        }
        String str13 = (i & 512) != 0 ? "" : str4;
        if ((i & 1024) != 0) {
            int i10 = WakelockPlusApiCodec + 81;
            str8 = "";
            WakelockPlusApiCompanioncodec2 = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
            str9 = str8;
        } else {
            str8 = "";
            str9 = str5;
        }
        if ((i & 2048) != 0) {
            int i11 = 2 % 2;
            str10 = str8;
        } else {
            str10 = str6;
        }
        this(z4, z5, z6, networkErrorType2, str11, d4, str12, d3, str7, str13, str9, str10);
    }

    public final RotativeLoanPaymentPartialViewState WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 71;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        RotativeLoanPaymentPartialViewState rotativeLoanPaymentPartialViewStateColorUtils = ColorUtils(this, true, false, null);
        int i4 = WakelockPlusApiCompanioncodec2 + 75;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return rotativeLoanPaymentPartialViewStateColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    public final RotativeLoanPaymentPartialViewState IsEnabledMessage(NetworkErrorType networkErrorType) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 13;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(networkErrorType, "");
        RotativeLoanPaymentPartialViewState rotativeLoanPaymentPartialViewStateColorUtils = ColorUtils(this, false, true, networkErrorType);
        int i4 = WakelockPlusApiCodec + 9;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return rotativeLoanPaymentPartialViewStateColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        RotativeLoanPaymentPartialModel rotativeLoanPaymentPartialModel = (RotativeLoanPaymentPartialModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 117;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentPartialModel, "");
        RotativeLoanPaymentPartialViewState rotativeLoanPaymentPartialViewStateColorUtilsCompanion = ColorUtilsCompanion(true, false, false, null, rotativeLoanPaymentPartialModel.getNavigationTitle(), rotativeLoanPaymentPartialModel.getDebitBalance().getValue(), rotativeLoanPaymentPartialModel.getDebitBalance().getErrorMessage(), rotativeLoanPaymentPartialModel.getCustomerBalance().getValue(), rotativeLoanPaymentPartialModel.getCustomerBalance().getErrorMessage(), rotativeLoanPaymentPartialModel.getDetail().getLabel(), rotativeLoanPaymentPartialModel.getDetail().getValue(), rotativeLoanPaymentPartialModel.getButtonTitle());
        int i4 = WakelockPlusApiCompanioncodec2 + 9;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanPaymentPartialViewStateColorUtilsCompanion;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        RotativeLoanPaymentPartialViewState rotativeLoanPaymentPartialViewState = (RotativeLoanPaymentPartialViewState) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 15;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        int i4 = i2 % 2;
        boolean z = rotativeLoanPaymentPartialViewState.ToggleMessageCompanion;
        int i5 = i3 + 109;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 == 0) {
            return Boolean.valueOf(z);
        }
        int i6 = 51 / 0;
        return Boolean.valueOf(z);
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        RotativeLoanPaymentPartialViewState rotativeLoanPaymentPartialViewState = (RotativeLoanPaymentPartialViewState) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 3;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        boolean z = rotativeLoanPaymentPartialViewState.ArtificialStackFrames;
        int i5 = i2 + 49;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 != 0) {
            return Boolean.valueOf(z);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.ArtificialStackFrames;
        boolean z2 = this.ToggleMessageCompanion;
        boolean z3 = this.Messages_gKt;
        NetworkErrorType networkErrorType = this.WakelockPlusApi;
        String str = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        double d = this.IsEnabledMessageCompanion;
        String str2 = this.FlutterError;
        double d2 = this.ColorUtilsCompanion;
        String str3 = this.IsEnabledMessage;
        String str4 = this.ToggleMessage;
        String str5 = this.WakelockPlusApiCompanion;
        String str6 = this.ColorUtils;
        StringBuilder sb = new StringBuilder("RotativeLoanPaymentPartialViewState(isSuccess=");
        sb.append(z);
        sb.append(", isLoading=");
        sb.append(z2);
        sb.append(", isError=");
        sb.append(z3);
        sb.append(", errorType=");
        sb.append(networkErrorType);
        sb.append(", navigationTitle=");
        sb.append(str);
        sb.append(", debitBalanceValue=");
        sb.append(d);
        sb.append(", debitBalanceErrorMessage=");
        sb.append(str2);
        sb.append(", customerBalanceValue=");
        sb.append(d2);
        sb.append(", customerBalanceErrorMessage=");
        sb.append(str3);
        sb.append(", detailLabel=");
        sb.append(str4);
        sb.append(", detailValue=");
        sb.append(str5);
        sb.append(", buttonTitle=");
        sb.append(str6);
        sb.append(")");
        String string = sb.toString();
        int i2 = WakelockPlusApiCompanioncodec2 + 73;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public static RotativeLoanPaymentPartialViewState FlutterError(RotativeLoanPaymentPartialModel rotativeLoanPaymentPartialModel) {
        Object[] objArr = {rotativeLoanPaymentPartialModel};
        return (RotativeLoanPaymentPartialViewState) IsEnabledMessageCompanion(SuitabilityChangePresenter.ColorUtilsCompanion(), 149120965, -149120964, SuitabilityChangePresenter.ColorUtilsCompanion(), SuitabilityChangePresenter.ColorUtilsCompanion(), objArr, SuitabilityChangePresenter.ColorUtilsCompanion());
    }

    public final boolean WakelockPlusApiCompanionExternalSyntheticLambda1() {
        Object[] objArr = {this};
        return ((Boolean) IsEnabledMessageCompanion(SuitabilityChangePresenter.ColorUtilsCompanion(), -1379501585, 1379501585, SuitabilityChangePresenter.ColorUtilsCompanion(), SuitabilityChangePresenter.ColorUtilsCompanion(), objArr, SuitabilityChangePresenter.ColorUtilsCompanion())).booleanValue();
    }

    public final boolean ToggleMessage() {
        Object[] objArr = {this};
        return ((Boolean) IsEnabledMessageCompanion(SuitabilityChangePresenter.ColorUtilsCompanion(), -886383522, 886383524, SuitabilityChangePresenter.ColorUtilsCompanion(), SuitabilityChangePresenter.ColorUtilsCompanion(), objArr, SuitabilityChangePresenter.ColorUtilsCompanion())).booleanValue();
    }

    public final boolean WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 79;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        boolean z = this.Messages_gKt;
        int i4 = i2 + 63;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanioncodec2 + 57;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.ArtificialStackFrames);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.ToggleMessageCompanion);
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.Messages_gKt);
        NetworkErrorType networkErrorType = this.WakelockPlusApi;
        if (networkErrorType == null) {
            i = 0;
        } else {
            int iHashCode = networkErrorType.hashCode();
            int i5 = WakelockPlusApiCodec + 27;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 4 % 4;
            }
            i = iHashCode;
        }
        return (((((((((((((((((((((iM * 31) + iM2) * 31) + iM3) * 31) + i) * 31) + this.WakelockPlusApiCompanionExternalSyntheticLambda1.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion)) * 31) + this.FlutterError.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion)) * 31) + this.IsEnabledMessage.hashCode()) * 31) + this.ToggleMessage.hashCode()) * 31) + this.WakelockPlusApiCompanion.hashCode()) * 31) + this.ColorUtils.hashCode();
    }

    public final String Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 25;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        throw null;
    }

    public final NetworkErrorType ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 47;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        NetworkErrorType networkErrorType = this.WakelockPlusApi;
        int i5 = i2 + 1;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 80 / 0;
        }
        return networkErrorType;
    }

    public final String WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 89;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        String str = this.WakelockPlusApiCompanion;
        int i5 = i2 + 65;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 23;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ToggleMessage;
        }
        throw null;
    }

    public final double ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 7;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        double d = this.IsEnabledMessageCompanion;
        int i5 = i2 + 27;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 29;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 35;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        double d = this.ColorUtilsCompanion;
        int i5 = i2 + 75;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 35;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        String str = this.IsEnabledMessage;
        int i5 = i2 + 51;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof RotativeLoanPaymentPartialViewState)) {
            int i2 = WakelockPlusApiCompanioncodec2 + 107;
            WakelockPlusApiCodec = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        RotativeLoanPaymentPartialViewState rotativeLoanPaymentPartialViewState = (RotativeLoanPaymentPartialViewState) other;
        if (this.ArtificialStackFrames != rotativeLoanPaymentPartialViewState.ArtificialStackFrames) {
            return false;
        }
        if (this.ToggleMessageCompanion != rotativeLoanPaymentPartialViewState.ToggleMessageCompanion) {
            int i4 = WakelockPlusApiCodec + 55;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.Messages_gKt != rotativeLoanPaymentPartialViewState.Messages_gKt || (!Intrinsics.areEqual(this.WakelockPlusApi, rotativeLoanPaymentPartialViewState.WakelockPlusApi)) || !Intrinsics.areEqual(this.WakelockPlusApiCompanionExternalSyntheticLambda1, rotativeLoanPaymentPartialViewState.WakelockPlusApiCompanionExternalSyntheticLambda1) || Double.compare(this.IsEnabledMessageCompanion, rotativeLoanPaymentPartialViewState.IsEnabledMessageCompanion) != 0 || !Intrinsics.areEqual(this.FlutterError, rotativeLoanPaymentPartialViewState.FlutterError) || Double.compare(this.ColorUtilsCompanion, rotativeLoanPaymentPartialViewState.ColorUtilsCompanion) != 0) {
            return false;
        }
        if (Intrinsics.areEqual(this.IsEnabledMessage, rotativeLoanPaymentPartialViewState.IsEnabledMessage)) {
            return Intrinsics.areEqual(this.ToggleMessage, rotativeLoanPaymentPartialViewState.ToggleMessage) && Intrinsics.areEqual(this.WakelockPlusApiCompanion, rotativeLoanPaymentPartialViewState.WakelockPlusApiCompanion) && Intrinsics.areEqual(this.ColorUtils, rotativeLoanPaymentPartialViewState.ColorUtils);
        }
        int i6 = WakelockPlusApiCodec + 67;
        WakelockPlusApiCompanioncodec2 = i6 % 128;
        return i6 % 2 == 0;
    }

    private static RotativeLoanPaymentPartialViewState ColorUtilsCompanion(boolean z, boolean z2, boolean z3, NetworkErrorType networkErrorType, String str, double d, String str2, double d2, String str3, String str4, String str5, String str6) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        RotativeLoanPaymentPartialViewState rotativeLoanPaymentPartialViewState = new RotativeLoanPaymentPartialViewState(z, z2, z3, networkErrorType, str, d, str2, d2, str3, str4, str5, str6);
        int i2 = WakelockPlusApiCompanioncodec2 + 35;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanPaymentPartialViewState;
    }

    private static /* synthetic */ RotativeLoanPaymentPartialViewState ColorUtils(RotativeLoanPaymentPartialViewState rotativeLoanPaymentPartialViewState, boolean z, boolean z2, NetworkErrorType networkErrorType) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 3;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanPaymentPartialViewState rotativeLoanPaymentPartialViewStateColorUtilsCompanion = ColorUtilsCompanion(false, z, z2, networkErrorType, rotativeLoanPaymentPartialViewState.WakelockPlusApiCompanionExternalSyntheticLambda1, rotativeLoanPaymentPartialViewState.IsEnabledMessageCompanion, rotativeLoanPaymentPartialViewState.FlutterError, rotativeLoanPaymentPartialViewState.ColorUtilsCompanion, rotativeLoanPaymentPartialViewState.IsEnabledMessage, rotativeLoanPaymentPartialViewState.ToggleMessage, rotativeLoanPaymentPartialViewState.WakelockPlusApiCompanion, rotativeLoanPaymentPartialViewState.ColorUtils);
        int i4 = WakelockPlusApiCompanioncodec2 + 83;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return rotativeLoanPaymentPartialViewStateColorUtilsCompanion;
        }
        throw null;
    }

    public RotativeLoanPaymentPartialViewState() {
        this(false, false, false, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, null, null, 4095, null);
    }
}
