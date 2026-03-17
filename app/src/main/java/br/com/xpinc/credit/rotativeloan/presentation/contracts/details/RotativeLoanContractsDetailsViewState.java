package br.com.xpinc.credit.rotativeloan.presentation.contracts.details;

import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanContractsDetailsModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u0018\u001a\u00020\u0000J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001cJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003JW\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0013\u0010%\u001a\u00020\u00032\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006*"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/RotativeLoanContractsDetailsViewState;", "", "isSuccess", "", "isLoading", "isError", "errorType", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "title", "", "subtitle", "sections", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsDetailsModel$SectionModel;", "<init>", "(ZZZLbr/com/xpinc/credit/network/model/NetworkErrorType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "()Z", "getErrorType", "()Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getSections", "()Ljava/util/List;", "setLoading", "setError", "setSuccess", "model", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsDetailsModel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "rotativeloan_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanContractsDetailsViewState {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;
    private final boolean ColorUtils;
    private final NetworkErrorType ColorUtilsCompanion;
    private final List<RotativeLoanContractsDetailsModel.SectionModel> FlutterError;
    private final boolean IsEnabledMessage;
    private final boolean IsEnabledMessageCompanion;
    private final String ToggleMessage;
    private final String WakelockPlusApi;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~(i4 | i5 | i2);
        int i8 = ~i5;
        int i9 = (~(i8 | i2)) | (~((~i2) | i4));
        int i10 = (~(i2 | (~i4))) | i8;
        int i11 = i4 + i5 + i3 + ((-2044576983) * i6) + (1743660113 * i);
        int i12 = i11 * i11;
        int i13 = ((1047202342 * i4) - 713031680) + (164951516 * i5) + (i7 * 441125413) + (441125413 * i9) + ((-441125413) * i10) + (606076928 * i3) + (689963008 * i6) + ((-299892736) * i) + ((-1081737216) * i12);
        int i14 = ((i4 * 2048727874) - 782056376) + (i5 * 2048728756) + (i7 * (-441)) + (i9 * (-441)) + (i10 * 441) + (i3 * 2048728315) + (i6 * 2142076211) + (i * (-1448904853)) + (i12 * 1885470720);
        int i15 = i13 + (i14 * i14 * (-1618345984));
        return i15 != 1 ? i15 != 2 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
    }

    private RotativeLoanContractsDetailsViewState(boolean z, boolean z2, boolean z3, NetworkErrorType networkErrorType, String str, String str2, List<RotativeLoanContractsDetailsModel.SectionModel> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.ColorUtils = z;
        this.IsEnabledMessage = z2;
        this.IsEnabledMessageCompanion = z3;
        this.ColorUtilsCompanion = networkErrorType;
        this.WakelockPlusApi = str;
        this.ToggleMessage = str2;
        this.FlutterError = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ RotativeLoanContractsDetailsViewState(boolean z, boolean z2, boolean z3, NetworkErrorType networkErrorType, String str, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z4;
        boolean z5;
        NetworkErrorType networkErrorType2;
        String str3;
        boolean z6 = (i & 1) != 0 ? false : z;
        if ((i & 2) != 0) {
            int i2 = Messages_gKt + 117;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            z4 = false;
        } else {
            z4 = z2;
        }
        if ((i & 4) != 0) {
            int i4 = WakelockPlusApiCompanion + 85;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            z5 = false;
        } else {
            z5 = z3;
        }
        Object obj = null;
        if ((i & 8) != 0) {
            int i6 = Messages_gKt + 29;
            WakelockPlusApiCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                throw null;
            }
            int i7 = 2 % 2;
            networkErrorType2 = null;
        } else {
            networkErrorType2 = networkErrorType;
        }
        if ((i & 16) != 0) {
            int i8 = Messages_gKt + 33;
            WakelockPlusApiCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 19 / 0;
            }
            int i10 = 2 % 2;
            str3 = "";
        } else {
            str3 = str;
        }
        String str4 = (i & 32) != 0 ? "" : str2;
        if ((i & 64) != 0) {
            int i11 = Messages_gKt + 27;
            WakelockPlusApiCompanion = i11 % 128;
            if (i11 % 2 != 0) {
                CollectionsKt.emptyList();
                obj.hashCode();
                throw null;
            }
            list = CollectionsKt.emptyList();
        }
        this(z6, z4, z5, networkErrorType2, str3, str4, list);
    }

    public final RotativeLoanContractsDetailsViewState ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 113;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanContractsDetailsViewState rotativeLoanContractsDetailsViewStateColorUtilsCompanion = ColorUtilsCompanion(this, true, false, null);
        int i4 = Messages_gKt + 97;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 80 / 0;
        }
        return rotativeLoanContractsDetailsViewStateColorUtilsCompanion;
    }

    public final RotativeLoanContractsDetailsViewState FlutterError(NetworkErrorType networkErrorType) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(networkErrorType, "");
        RotativeLoanContractsDetailsViewState rotativeLoanContractsDetailsViewStateColorUtilsCompanion = ColorUtilsCompanion(this, false, true, networkErrorType);
        int i4 = WakelockPlusApiCompanion + 125;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanContractsDetailsViewStateColorUtilsCompanion;
    }

    public static RotativeLoanContractsDetailsViewState IsEnabledMessageCompanion(RotativeLoanContractsDetailsModel rotativeLoanContractsDetailsModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanContractsDetailsModel, "");
        RotativeLoanContractsDetailsViewState rotativeLoanContractsDetailsViewStateIsEnabledMessageCompanion = IsEnabledMessageCompanion(true, false, false, (NetworkErrorType) null, rotativeLoanContractsDetailsModel.getTitle(), rotativeLoanContractsDetailsModel.getSubtitle(), rotativeLoanContractsDetailsModel.getSections());
        int i4 = WakelockPlusApiCompanion + 29;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanContractsDetailsViewStateIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        RotativeLoanContractsDetailsViewState rotativeLoanContractsDetailsViewState = (RotativeLoanContractsDetailsViewState) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 115;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        NetworkErrorType networkErrorType = rotativeLoanContractsDetailsViewState.ColorUtilsCompanion;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 95;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return networkErrorType;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        RotativeLoanContractsDetailsViewState rotativeLoanContractsDetailsViewState = (RotativeLoanContractsDetailsViewState) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 51;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        boolean z = rotativeLoanContractsDetailsViewState.IsEnabledMessageCompanion;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 69;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return Boolean.valueOf(z);
        }
        int i6 = 56 / 0;
        return Boolean.valueOf(z);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        RotativeLoanContractsDetailsViewState rotativeLoanContractsDetailsViewState = (RotativeLoanContractsDetailsViewState) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        if (rotativeLoanContractsDetailsViewState == obj) {
            return true;
        }
        if (!(obj instanceof RotativeLoanContractsDetailsViewState)) {
            int i2 = Messages_gKt + 105;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        RotativeLoanContractsDetailsViewState rotativeLoanContractsDetailsViewState2 = (RotativeLoanContractsDetailsViewState) obj;
        if (rotativeLoanContractsDetailsViewState.ColorUtils != rotativeLoanContractsDetailsViewState2.ColorUtils) {
            return false;
        }
        if (rotativeLoanContractsDetailsViewState.IsEnabledMessage != rotativeLoanContractsDetailsViewState2.IsEnabledMessage) {
            int i4 = WakelockPlusApiCompanion + 25;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (rotativeLoanContractsDetailsViewState.IsEnabledMessageCompanion != rotativeLoanContractsDetailsViewState2.IsEnabledMessageCompanion || !Intrinsics.areEqual(rotativeLoanContractsDetailsViewState.ColorUtilsCompanion, rotativeLoanContractsDetailsViewState2.ColorUtilsCompanion) || !Intrinsics.areEqual(rotativeLoanContractsDetailsViewState.WakelockPlusApi, rotativeLoanContractsDetailsViewState2.WakelockPlusApi) || !Intrinsics.areEqual(rotativeLoanContractsDetailsViewState.ToggleMessage, rotativeLoanContractsDetailsViewState2.ToggleMessage)) {
            return false;
        }
        if (Intrinsics.areEqual(rotativeLoanContractsDetailsViewState.FlutterError, rotativeLoanContractsDetailsViewState2.FlutterError)) {
            return true;
        }
        int i6 = Messages_gKt + 97;
        WakelockPlusApiCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.ColorUtils;
        boolean z2 = this.IsEnabledMessage;
        boolean z3 = this.IsEnabledMessageCompanion;
        NetworkErrorType networkErrorType = this.ColorUtilsCompanion;
        String str = this.WakelockPlusApi;
        String str2 = this.ToggleMessage;
        List<RotativeLoanContractsDetailsModel.SectionModel> list = this.FlutterError;
        StringBuilder sb = new StringBuilder("RotativeLoanContractsDetailsViewState(isSuccess=");
        sb.append(z);
        sb.append(", isLoading=");
        sb.append(z2);
        sb.append(", isError=");
        sb.append(z3);
        sb.append(", errorType=");
        sb.append(networkErrorType);
        sb.append(", title=");
        sb.append(str);
        sb.append(", subtitle=");
        sb.append(str2);
        sb.append(", sections=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = Messages_gKt + 17;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean Messages_gKt() {
        boolean z;
        int i = 2 % 2;
        int i2 = Messages_gKt + 123;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        if (i2 % 2 != 0) {
            z = this.ColorUtils;
            int i4 = 55 / 0;
        } else {
            z = this.ColorUtils;
        }
        int i5 = i3 + 19;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 77 / 0;
        }
        return z;
    }

    public final boolean WakelockPlusApiCompanion() {
        boolean z;
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 109;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            z = this.IsEnabledMessage;
            int i4 = 73 / 0;
        } else {
            z = this.IsEnabledMessage;
        }
        int i5 = i2 + 11;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final boolean ColorUtils() {
        return ((Boolean) IsEnabledMessageCompanion(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{this}, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 767465965, -767465964, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils())).booleanValue();
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 17;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
            UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
            UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion);
            throw null;
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion);
        NetworkErrorType networkErrorType = this.ColorUtilsCompanion;
        if (networkErrorType == null) {
            int i3 = Messages_gKt + 97;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = networkErrorType.hashCode();
        }
        return (((((((((((iM * 31) + iM2) * 31) + iM3) * 31) + iHashCode) * 31) + this.WakelockPlusApi.hashCode()) * 31) + this.ToggleMessage.hashCode()) * 31) + this.FlutterError.hashCode();
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.WakelockPlusApi;
        int i4 = i3 + 39;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        String str = this.ToggleMessage;
        int i5 = i3 + 17;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<RotativeLoanContractsDetailsModel.SectionModel> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 19;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        List<RotativeLoanContractsDetailsModel.SectionModel> list = this.FlutterError;
        int i5 = i2 + 73;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final NetworkErrorType IsEnabledMessage() {
        return (NetworkErrorType) IsEnabledMessageCompanion(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{this}, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 495455731, -495455729, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    public final boolean equals(Object other) {
        return ((Boolean) IsEnabledMessageCompanion(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), new Object[]{this, other}, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 61941892, -61941892, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils())).booleanValue();
    }

    private static RotativeLoanContractsDetailsViewState IsEnabledMessageCompanion(boolean z, boolean z2, boolean z3, NetworkErrorType networkErrorType, String str, String str2, List<RotativeLoanContractsDetailsModel.SectionModel> list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(list, "");
        RotativeLoanContractsDetailsViewState rotativeLoanContractsDetailsViewState = new RotativeLoanContractsDetailsViewState(z, z2, z3, networkErrorType, str, str2, list);
        int i2 = Messages_gKt + 71;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return rotativeLoanContractsDetailsViewState;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ RotativeLoanContractsDetailsViewState ColorUtilsCompanion(RotativeLoanContractsDetailsViewState rotativeLoanContractsDetailsViewState, boolean z, boolean z2, NetworkErrorType networkErrorType) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 31;
        Messages_gKt = i2 % 128;
        RotativeLoanContractsDetailsViewState rotativeLoanContractsDetailsViewStateIsEnabledMessageCompanion = i2 % 2 == 0 ? IsEnabledMessageCompanion(true, z, z2, networkErrorType, rotativeLoanContractsDetailsViewState.WakelockPlusApi, rotativeLoanContractsDetailsViewState.ToggleMessage, rotativeLoanContractsDetailsViewState.FlutterError) : IsEnabledMessageCompanion(false, z, z2, networkErrorType, rotativeLoanContractsDetailsViewState.WakelockPlusApi, rotativeLoanContractsDetailsViewState.ToggleMessage, rotativeLoanContractsDetailsViewState.FlutterError);
        int i3 = Messages_gKt + 49;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return rotativeLoanContractsDetailsViewStateIsEnabledMessageCompanion;
    }

    public RotativeLoanContractsDetailsViewState() {
        this(false, false, false, null, null, null, null, 127, null);
    }
}
