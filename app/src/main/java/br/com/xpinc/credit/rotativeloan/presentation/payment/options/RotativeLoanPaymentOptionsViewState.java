package br.com.xpinc.credit.rotativeloan.presentation.payment.options;

import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.R;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel;
import com.qualtrics.digital.AbstractC0374c;
import com.xpinc.soma.view.StateComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0080\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0003\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0006\u0010(\u001a\u00020\u0000J\u000e\u0010)\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,J\u0006\u0010-\u001a\u00020\u0000J\u0006\u0010.\u001a\u00020\u0000J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00103\u001a\u00020\tHÆ\u0003J\t\u00104\u001a\u00020\tHÆ\u0003J\t\u00105\u001a\u00020\tHÆ\u0003J\t\u00106\u001a\u00020\tHÆ\u0003J\t\u00107\u001a\u00020\tHÆ\u0003J\t\u00108\u001a\u00020\u000fHÆ\u0003J\t\u00109\u001a\u00020\u0011HÆ\u0003J\t\u0010:\u001a\u00020\tHÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014HÆ\u0003J\u0093\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0003\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\t2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014HÆ\u0001J\u0013\u0010=\u001a\u00020\u00032\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020\u0011HÖ\u0001J\t\u0010@\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0012\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006A"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/RotativeLoanPaymentOptionsViewState;", "", "isSuccess", "", "isLoading", "isError", "errorType", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "navigationTitle", "", "resumeTitle", "resumeTitleValue", "resumeSubtitle", "resumeSubtitleValue", "resumeState", "Lcom/xpinc/soma/view/StateComponent$State;", "eyeContentDescription", "", "paymentOptionsTitle", "listPaymentOptions", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$PaymentOptionItem;", "<init>", "(ZZZLbr/com/xpinc/credit/network/model/NetworkErrorType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/xpinc/soma/view/StateComponent$State;ILjava/lang/String;Ljava/util/List;)V", "()Z", "getErrorType", "()Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "getNavigationTitle", "()Ljava/lang/String;", "getResumeTitle", "getResumeTitleValue", "getResumeSubtitle", "getResumeSubtitleValue", "getResumeState", "()Lcom/xpinc/soma/view/StateComponent$State;", "getEyeContentDescription", "()I", "getPaymentOptionsTitle", "getListPaymentOptions", "()Ljava/util/List;", "setLoading", "setError", "setSuccess", "model", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel;", "showBalance", "hideBalance", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "rotativeloan_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanPaymentOptionsViewState {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final String ArtificialStackFrames;
    private final boolean ColorUtils;
    private final boolean ColorUtilsCompanion;
    private final boolean FlutterError;
    private final NetworkErrorType IsEnabledMessage;
    private final int IsEnabledMessageCompanion;
    private final String Messages_gKt;
    private final List<RotativeLoanPaymentOptionsModel.PaymentOptionItem> ToggleMessage;
    private final StateComponent.State ToggleMessageCompanion;
    private final String WakelockPlusApi;
    private final String WakelockPlusApiCodec;
    private final String WakelockPlusApiCompanion;
    private final String WakelockPlusApiCompanioncodec2;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = (~((~i6) | i8)) | i9;
        int i11 = i | i5;
        int i12 = (~(i6 | i8)) | i9;
        int i13 = i + i5 + i4 + (1258674323 * i3) + ((-126594725) * i2);
        int i14 = i13 * i13;
        int i15 = ((-1449289074) * i) + 1954676736 + ((-212912869) * i5) + (i10 * (-1236376205)) + (i11 * (-1236376205)) + ((-1236376205) * i12) + (1609302016 * i4) + (881065984 * i3) + ((-991690752) * i2) + ((-541982720) * i14);
        int i16 = ((i * (-1656160718)) - 817430035) + (i5 * (-1656161339)) + (i10 * 621) + (i11 * 621) + (i12 * 621) + (i4 * (-1656160097)) + (i3 * (-2121497779)) + (i2 * 1378977669) + (i14 * (-275906560));
        int i17 = i15 + (i16 * i16 * (-372375552));
        return i17 != 1 ? i17 != 2 ? i17 != 3 ? ColorUtils(objArr) : FlutterError(objArr) : IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr);
    }

    private RotativeLoanPaymentOptionsViewState(boolean z, boolean z2, boolean z3, NetworkErrorType networkErrorType, String str, String str2, String str3, String str4, String str5, StateComponent.State state, int i, String str6, List<RotativeLoanPaymentOptionsModel.PaymentOptionItem> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(state, "");
        Intrinsics.checkNotNullParameter(str6, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.FlutterError = z;
        this.ColorUtils = z2;
        this.ColorUtilsCompanion = z3;
        this.IsEnabledMessage = networkErrorType;
        this.WakelockPlusApi = str;
        this.ArtificialStackFrames = str2;
        this.WakelockPlusApiCodec = str3;
        this.WakelockPlusApiCompanion = str4;
        this.WakelockPlusApiCompanioncodec2 = str5;
        this.ToggleMessageCompanion = state;
        this.IsEnabledMessageCompanion = i;
        this.Messages_gKt = str6;
        this.ToggleMessage = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ RotativeLoanPaymentOptionsViewState(boolean z, boolean z2, boolean z3, NetworkErrorType networkErrorType, String str, String str2, String str3, String str4, String str5, StateComponent.State state, int i, String str6, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z4;
        boolean z5;
        NetworkErrorType networkErrorType2;
        String str7;
        String str8;
        StateComponent.State state2;
        List listEmptyList;
        boolean z6 = (i2 & 1) != 0 ? false : z;
        if ((i2 & 2) != 0) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            z4 = false;
        } else {
            z4 = z2;
        }
        if ((i2 & 4) != 0) {
            int i6 = 2 % 2;
            z5 = false;
        } else {
            z5 = z3;
        }
        if ((i2 & 8) != 0) {
            int i7 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 95;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
            int i8 = i7 % 2;
            networkErrorType2 = null;
        } else {
            networkErrorType2 = networkErrorType;
        }
        String str9 = (i2 & 16) != 0 ? "" : str;
        String str10 = (i2 & 32) != 0 ? "" : str2;
        if ((i2 & 64) != 0) {
            int i9 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 75;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i9 % 128;
            int i10 = i9 % 2;
            int i11 = 2 % 2;
            str7 = "";
        } else {
            str7 = str3;
        }
        String str11 = (i2 & 128) != 0 ? "" : str4;
        if ((i2 & 256) != 0) {
            int i12 = 2 % 2;
            str8 = "";
        } else {
            str8 = str5;
        }
        if ((i2 & 512) != 0) {
            int i13 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 59;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i13 % 128;
            int i14 = i13 % 2;
            state2 = StateComponent.State.IsEnabledMessageCompanion;
        } else {
            state2 = state;
        }
        int i15 = (i2 & 1024) != 0 ? R.string.IsEnabledMessageCompanion : i;
        String str12 = (i2 & 2048) == 0 ? str6 : "";
        if ((i2 & 4096) != 0) {
            int i16 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i16 % 128;
            if (i16 % 2 != 0) {
                listEmptyList = CollectionsKt.emptyList();
                int i17 = 63 / 0;
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
        } else {
            listEmptyList = list;
        }
        this(z6, z4, z5, networkErrorType2, str9, str10, str7, str11, str8, state2, i15, str12, listEmptyList);
    }

    public final RotativeLoanPaymentOptionsViewState WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        return i2 % 2 == 0 ? IsEnabledMessage(this, false, false, false, null, null, null, null, null, null, null, 1, null, null, 24235) : IsEnabledMessage(this, false, true, false, null, null, null, null, null, null, null, 0, null, null, 8176);
    }

    public final RotativeLoanPaymentOptionsViewState ColorUtils(NetworkErrorType networkErrorType) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(networkErrorType, "");
        RotativeLoanPaymentOptionsViewState rotativeLoanPaymentOptionsViewStateIsEnabledMessage = IsEnabledMessage(this, false, false, true, networkErrorType, null, null, null, null, null, null, 0, null, null, 8176);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanPaymentOptionsViewStateIsEnabledMessage;
    }

    public final RotativeLoanPaymentOptionsViewState FlutterError(RotativeLoanPaymentOptionsModel rotativeLoanPaymentOptionsModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentOptionsModel, "");
        RotativeLoanPaymentOptionsViewState rotativeLoanPaymentOptionsViewStateIsEnabledMessage = IsEnabledMessage(this, true, false, false, null, rotativeLoanPaymentOptionsModel.getNavigationTitle(), rotativeLoanPaymentOptionsModel.getResume().getTitle(), rotativeLoanPaymentOptionsModel.getResume().getValue(), rotativeLoanPaymentOptionsModel.getResume().getDetail().getLabel(), rotativeLoanPaymentOptionsModel.getResume().getDetail().getValue(), null, 0, rotativeLoanPaymentOptionsModel.getPaymentOption().getTitle(), rotativeLoanPaymentOptionsModel.getPaymentOption().getItems(), 1536);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return rotativeLoanPaymentOptionsViewStateIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final RotativeLoanPaymentOptionsViewState _CREATION() {
        StateComponent.State state;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        NetworkErrorType networkErrorType;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        List list;
        int i2;
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            state = StateComponent.State.ColorUtilsCompanion;
            i = R.string.ColorUtils;
            z = true;
            z2 = false;
            z3 = false;
            networkErrorType = null;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            list = null;
            i2 = 15242;
        } else {
            state = StateComponent.State.ColorUtilsCompanion;
            i = R.string.ColorUtils;
            z = false;
            z2 = false;
            z3 = false;
            networkErrorType = null;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            list = null;
            i2 = 6655;
        }
        RotativeLoanPaymentOptionsViewState rotativeLoanPaymentOptionsViewStateIsEnabledMessage = IsEnabledMessage(this, z, z2, z3, networkErrorType, str, str2, str3, str4, str5, state, i, str6, list, i2);
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 == 0) {
            return rotativeLoanPaymentOptionsViewStateIsEnabledMessage;
        }
        throw null;
    }

    public final RotativeLoanPaymentOptionsViewState WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanPaymentOptionsViewState rotativeLoanPaymentOptionsViewStateIsEnabledMessage = IsEnabledMessage(this, false, false, false, null, null, null, null, null, null, StateComponent.State.IsEnabledMessageCompanion, R.string.IsEnabledMessageCompanion, null, null, 6655);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanPaymentOptionsViewStateIsEnabledMessage;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        RotativeLoanPaymentOptionsViewState rotativeLoanPaymentOptionsViewState = (RotativeLoanPaymentOptionsViewState) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        if (rotativeLoanPaymentOptionsViewState == obj) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            return Boolean.valueOf(i2 % 2 == 0);
        }
        if (!(obj instanceof RotativeLoanPaymentOptionsViewState)) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 117;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            return i3 % 2 == 0;
        }
        RotativeLoanPaymentOptionsViewState rotativeLoanPaymentOptionsViewState2 = (RotativeLoanPaymentOptionsViewState) obj;
        if (rotativeLoanPaymentOptionsViewState.FlutterError != rotativeLoanPaymentOptionsViewState2.FlutterError) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 73;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (rotativeLoanPaymentOptionsViewState.ColorUtils != rotativeLoanPaymentOptionsViewState2.ColorUtils) {
            int i6 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 37;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
            return i6 % 2 == 0;
        }
        if (rotativeLoanPaymentOptionsViewState.ColorUtilsCompanion != rotativeLoanPaymentOptionsViewState2.ColorUtilsCompanion) {
            int i7 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 79;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(rotativeLoanPaymentOptionsViewState.IsEnabledMessage, rotativeLoanPaymentOptionsViewState2.IsEnabledMessage) || (!Intrinsics.areEqual(rotativeLoanPaymentOptionsViewState.WakelockPlusApi, rotativeLoanPaymentOptionsViewState2.WakelockPlusApi))) {
            return false;
        }
        if (!Intrinsics.areEqual(rotativeLoanPaymentOptionsViewState.ArtificialStackFrames, rotativeLoanPaymentOptionsViewState2.ArtificialStackFrames)) {
            int i9 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(rotativeLoanPaymentOptionsViewState.WakelockPlusApiCodec, rotativeLoanPaymentOptionsViewState2.WakelockPlusApiCodec)) {
            int i11 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(rotativeLoanPaymentOptionsViewState.WakelockPlusApiCompanion, rotativeLoanPaymentOptionsViewState2.WakelockPlusApiCompanion) || !Intrinsics.areEqual(rotativeLoanPaymentOptionsViewState.WakelockPlusApiCompanioncodec2, rotativeLoanPaymentOptionsViewState2.WakelockPlusApiCompanioncodec2) || rotativeLoanPaymentOptionsViewState.ToggleMessageCompanion != rotativeLoanPaymentOptionsViewState2.ToggleMessageCompanion) {
            return false;
        }
        if (rotativeLoanPaymentOptionsViewState.IsEnabledMessageCompanion == rotativeLoanPaymentOptionsViewState2.IsEnabledMessageCompanion) {
            return Intrinsics.areEqual(rotativeLoanPaymentOptionsViewState.Messages_gKt, rotativeLoanPaymentOptionsViewState2.Messages_gKt) && Intrinsics.areEqual(rotativeLoanPaymentOptionsViewState.ToggleMessage, rotativeLoanPaymentOptionsViewState2.ToggleMessage);
        }
        int i13 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i13 % 128;
        int i14 = i13 % 2;
        return false;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        RotativeLoanPaymentOptionsViewState rotativeLoanPaymentOptionsViewState = (RotativeLoanPaymentOptionsViewState) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        NetworkErrorType networkErrorType = rotativeLoanPaymentOptionsViewState.IsEnabledMessage;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return networkErrorType;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        RotativeLoanPaymentOptionsViewState rotativeLoanPaymentOptionsViewState = (RotativeLoanPaymentOptionsViewState) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        List<RotativeLoanPaymentOptionsModel.PaymentOptionItem> list = rotativeLoanPaymentOptionsViewState.ToggleMessage;
        if (i4 == 0) {
            int i5 = 84 / 0;
        }
        int i6 = i2 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        if (i6 % 2 != 0) {
            return list;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        RotativeLoanPaymentOptionsViewState rotativeLoanPaymentOptionsViewState = (RotativeLoanPaymentOptionsViewState) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        boolean z = rotativeLoanPaymentOptionsViewState.FlutterError;
        if (i3 != 0) {
            return Boolean.valueOf(z);
        }
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.FlutterError;
        boolean z2 = this.ColorUtils;
        boolean z3 = this.ColorUtilsCompanion;
        NetworkErrorType networkErrorType = this.IsEnabledMessage;
        String str = this.WakelockPlusApi;
        String str2 = this.ArtificialStackFrames;
        String str3 = this.WakelockPlusApiCodec;
        String str4 = this.WakelockPlusApiCompanion;
        String str5 = this.WakelockPlusApiCompanioncodec2;
        StateComponent.State state = this.ToggleMessageCompanion;
        int i2 = this.IsEnabledMessageCompanion;
        String str6 = this.Messages_gKt;
        List<RotativeLoanPaymentOptionsModel.PaymentOptionItem> list = this.ToggleMessage;
        StringBuilder sb = new StringBuilder("RotativeLoanPaymentOptionsViewState(isSuccess=");
        sb.append(z);
        sb.append(", isLoading=");
        sb.append(z2);
        sb.append(", isError=");
        sb.append(z3);
        sb.append(", errorType=");
        sb.append(networkErrorType);
        sb.append(", navigationTitle=");
        sb.append(str);
        sb.append(", resumeTitle=");
        sb.append(str2);
        sb.append(", resumeTitleValue=");
        sb.append(str3);
        sb.append(", resumeSubtitle=");
        sb.append(str4);
        sb.append(", resumeSubtitleValue=");
        sb.append(str5);
        sb.append(", resumeState=");
        sb.append(state);
        sb.append(", eyeContentDescription=");
        sb.append(i2);
        sb.append(", paymentOptionsTitle=");
        sb.append(str6);
        sb.append(", listPaymentOptions=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean WakelockPlusApiCompanionExternalSyntheticLambda1() {
        Object[] objArr = {this};
        int iIsEnabledMessage = AbstractC0374c.IsEnabledMessage();
        return ((Boolean) IsEnabledMessage(-301689806, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 301689806, objArr, iIsEnabledMessage)).booleanValue();
    }

    public final boolean WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        throw null;
    }

    public final boolean ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.ColorUtilsCompanion;
        int i4 = i2 + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            UByte$$ExternalSyntheticBackport0.m(this.FlutterError);
            UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
            UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.FlutterError);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion);
        NetworkErrorType networkErrorType = this.IsEnabledMessage;
        if (networkErrorType == null) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 3 / 5;
            }
            iHashCode = 0;
        } else {
            iHashCode = networkErrorType.hashCode();
        }
        return (((((((((((((((((((((((iM * 31) + iM2) * 31) + iM3) * 31) + iHashCode) * 31) + this.WakelockPlusApi.hashCode()) * 31) + this.ArtificialStackFrames.hashCode()) * 31) + this.WakelockPlusApiCodec.hashCode()) * 31) + this.WakelockPlusApiCompanion.hashCode()) * 31) + this.WakelockPlusApiCompanioncodec2.hashCode()) * 31) + this.ToggleMessageCompanion.hashCode()) * 31) + this.IsEnabledMessageCompanion) * 31) + this.Messages_gKt.hashCode()) * 31) + this.ToggleMessage.hashCode();
    }

    public final String ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.WakelockPlusApiCodec;
        int i4 = i2 + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 19 / 0;
        }
        return str;
    }

    public final String WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.ArtificialStackFrames;
        int i4 = i2 + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            return this.WakelockPlusApiCompanioncodec2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        String str = this.WakelockPlusApiCompanion;
        int i5 = i2 + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final StateComponent.State WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        StateComponent.State state = this.ToggleMessageCompanion;
        int i5 = i2 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return state;
    }

    public final String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            return this.Messages_gKt;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 27;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        String str = this.WakelockPlusApi;
        int i5 = i3 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<RotativeLoanPaymentOptionsModel.PaymentOptionItem> FlutterError() {
        Object[] objArr = {this};
        int iIsEnabledMessage = AbstractC0374c.IsEnabledMessage();
        return (List) IsEnabledMessage(-1505682013, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1505682014, objArr, iIsEnabledMessage);
    }

    public final int ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.IsEnabledMessageCompanion;
        if (i3 != 0) {
            int i5 = 85 / 0;
        }
        return i4;
    }

    public final NetworkErrorType IsEnabledMessage() {
        Object[] objArr = {this};
        int iIsEnabledMessage = AbstractC0374c.IsEnabledMessage();
        return (NetworkErrorType) IsEnabledMessage(515252621, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), -515252619, objArr, iIsEnabledMessage);
    }

    public final boolean equals(Object other) {
        Object[] objArr = {this, other};
        int iIsEnabledMessage = AbstractC0374c.IsEnabledMessage();
        return ((Boolean) IsEnabledMessage(1471841906, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), -1471841903, objArr, iIsEnabledMessage)).booleanValue();
    }

    private static RotativeLoanPaymentOptionsViewState IsEnabledMessageCompanion(boolean z, boolean z2, boolean z3, NetworkErrorType networkErrorType, String str, String str2, String str3, String str4, String str5, StateComponent.State state, int i, String str6, List<RotativeLoanPaymentOptionsModel.PaymentOptionItem> list) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(state, "");
        Intrinsics.checkNotNullParameter(str6, "");
        Intrinsics.checkNotNullParameter(list, "");
        RotativeLoanPaymentOptionsViewState rotativeLoanPaymentOptionsViewState = new RotativeLoanPaymentOptionsViewState(z, z2, z3, networkErrorType, str, str2, str3, str4, str5, state, i, str6, list);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return rotativeLoanPaymentOptionsViewState;
    }

    private static /* synthetic */ RotativeLoanPaymentOptionsViewState IsEnabledMessage(RotativeLoanPaymentOptionsViewState rotativeLoanPaymentOptionsViewState, boolean z, boolean z2, boolean z3, NetworkErrorType networkErrorType, String str, String str2, String str3, String str4, String str5, StateComponent.State state, int i, String str6, List list, int i2) {
        NetworkErrorType networkErrorType2;
        String str7;
        String str8;
        String str9;
        StateComponent.State state2;
        String str10;
        int i3 = 2 % 2;
        boolean z4 = (i2 & 1) != 0 ? rotativeLoanPaymentOptionsViewState.FlutterError : z;
        boolean z5 = (i2 & 2) != 0 ? rotativeLoanPaymentOptionsViewState.ColorUtils : z2;
        boolean z6 = (i2 & 4) != 0 ? rotativeLoanPaymentOptionsViewState.ColorUtilsCompanion : z3;
        if ((i2 & 8) != 0) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            if (i4 % 2 != 0) {
                NetworkErrorType networkErrorType3 = rotativeLoanPaymentOptionsViewState.IsEnabledMessage;
                throw null;
            }
            networkErrorType2 = rotativeLoanPaymentOptionsViewState.IsEnabledMessage;
        } else {
            networkErrorType2 = networkErrorType;
        }
        if ((i2 & 16) != 0) {
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            int i6 = i5 % 2;
            str7 = rotativeLoanPaymentOptionsViewState.WakelockPlusApi;
        } else {
            str7 = str;
        }
        String str11 = (i2 & 32) != 0 ? rotativeLoanPaymentOptionsViewState.ArtificialStackFrames : str2;
        String str12 = (i2 & 64) != 0 ? rotativeLoanPaymentOptionsViewState.WakelockPlusApiCodec : str3;
        if ((i2 & 128) != 0) {
            int i7 = WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i8 = i7 + 101;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i8 % 128;
            int i9 = i8 % 2;
            str8 = rotativeLoanPaymentOptionsViewState.WakelockPlusApiCompanion;
            int i10 = i7 + 63;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i10 % 128;
            int i11 = i10 % 2;
        } else {
            str8 = str4;
        }
        if ((i2 & 256) != 0) {
            int i12 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 45;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i12 % 128;
            int i13 = i12 % 2;
            str9 = rotativeLoanPaymentOptionsViewState.WakelockPlusApiCompanioncodec2;
        } else {
            str9 = str5;
        }
        if ((i2 & 512) != 0) {
            int i14 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 97;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i14 % 128;
            int i15 = i14 % 2;
            state2 = rotativeLoanPaymentOptionsViewState.ToggleMessageCompanion;
        } else {
            state2 = state;
        }
        int i16 = (i2 & 1024) != 0 ? rotativeLoanPaymentOptionsViewState.IsEnabledMessageCompanion : i;
        if ((i2 & 2048) != 0) {
            int i17 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i17 % 128;
            if (i17 % 2 != 0) {
                str10 = rotativeLoanPaymentOptionsViewState.Messages_gKt;
                int i18 = 77 / 0;
            } else {
                str10 = rotativeLoanPaymentOptionsViewState.Messages_gKt;
            }
        } else {
            str10 = str6;
        }
        RotativeLoanPaymentOptionsViewState rotativeLoanPaymentOptionsViewStateIsEnabledMessageCompanion = IsEnabledMessageCompanion(z4, z5, z6, networkErrorType2, str7, str11, str12, str8, str9, state2, i16, str10, (i2 & 4096) != 0 ? rotativeLoanPaymentOptionsViewState.ToggleMessage : list);
        int i19 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i19 % 128;
        if (i19 % 2 == 0) {
            int i20 = 72 / 0;
        }
        return rotativeLoanPaymentOptionsViewStateIsEnabledMessageCompanion;
    }

    public RotativeLoanPaymentOptionsViewState() {
        this(false, false, false, null, null, null, null, null, null, null, 0, null, null, 8191, null);
    }
}
