package br.com.xpinc.credit.rotativeloan.presentation.contracts.home;

import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.R;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanContractsHomeModel;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanContractsTabVO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\nJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ \u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\f\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u000e\u0010\u001a"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/RotativeLoanContractsHomeViewState;", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsTabVO;", "p0", "p1", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsTabVO;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsTabVO;)V", "ColorUtilsCompanion", "()Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/RotativeLoanContractsHomeViewState;", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "(Lbr/com/xpinc/credit/network/model/NetworkErrorType;)Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/RotativeLoanContractsHomeViewState;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel;", "FlutterError", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel;)Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/RotativeLoanContractsHomeViewState;", "IsEnabledMessage", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsTabVO;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsTabVO;)Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/RotativeLoanContractsHomeViewState;", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsTabVO;", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsTabVO;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanContractsHomeViewState {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RotativeLoanContractsTabVO IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RotativeLoanContractsTabVO ColorUtilsCompanion;

    private RotativeLoanContractsHomeViewState(RotativeLoanContractsTabVO rotativeLoanContractsTabVO, RotativeLoanContractsTabVO rotativeLoanContractsTabVO2) {
        Intrinsics.checkNotNullParameter(rotativeLoanContractsTabVO, "");
        Intrinsics.checkNotNullParameter(rotativeLoanContractsTabVO2, "");
        this.IsEnabledMessageCompanion = rotativeLoanContractsTabVO;
        this.ColorUtilsCompanion = rotativeLoanContractsTabVO2;
    }

    public /* synthetic */ RotativeLoanContractsHomeViewState(RotativeLoanContractsTabVO rotativeLoanContractsTabVO, RotativeLoanContractsTabVO rotativeLoanContractsTabVO2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            rotativeLoanContractsTabVO = new RotativeLoanContractsTabVO(null, 0, 0, null, null, 31, null);
            int i2 = IsEnabledMessageCompanion + 73;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
        }
        this(rotativeLoanContractsTabVO, (i & 2) != 0 ? new RotativeLoanContractsTabVO(null, 0, 0, null, null, 31, null) : rotativeLoanContractsTabVO2);
    }

    public static RotativeLoanContractsHomeViewState ColorUtilsCompanion() {
        int i = 2 % 2;
        RotativeLoanContractsHomeViewState rotativeLoanContractsHomeViewStateIsEnabledMessage = IsEnabledMessage(new RotativeLoanContractsTabVO(RotativeLoanContractsTabVO.State.LOADING, 0, 0, null, null, 30, null), new RotativeLoanContractsTabVO(RotativeLoanContractsTabVO.State.LOADING, 0, 0, null, null, 30, null));
        int i2 = FlutterError + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanContractsHomeViewStateIsEnabledMessage;
    }

    public static RotativeLoanContractsHomeViewState ColorUtilsCompanion(NetworkErrorType p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RotativeLoanContractsHomeViewState rotativeLoanContractsHomeViewStateIsEnabledMessage = IsEnabledMessage(new RotativeLoanContractsTabVO(RotativeLoanContractsTabVO.State.ERROR, 0, 0, null, p0, 14, null), new RotativeLoanContractsTabVO(RotativeLoanContractsTabVO.State.ERROR, 0, 0, null, p0, 14, null));
        int i2 = FlutterError + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return rotativeLoanContractsHomeViewStateIsEnabledMessage;
        }
        throw null;
    }

    public static RotativeLoanContractsHomeViewState FlutterError(RotativeLoanContractsHomeModel p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RotativeLoanContractsHomeViewState rotativeLoanContractsHomeViewStateIsEnabledMessage = IsEnabledMessage(new RotativeLoanContractsTabVO(RotativeLoanContractsTabVO.State.SUCCESS, R.string.ArtificialStackFrames, R.string.WakelockPlusApiCompanionExternalSyntheticLambda0, p0.getOpenContracts(), null, 16, null), new RotativeLoanContractsTabVO(RotativeLoanContractsTabVO.State.SUCCESS, R.string.WakelockPlusApiCodec, R.string.ToggleMessage, p0.getClosedContracts(), null, 16, null));
        int i2 = FlutterError + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanContractsHomeViewStateIsEnabledMessage;
    }

    public final String toString() {
        int i = 2 % 2;
        RotativeLoanContractsTabVO rotativeLoanContractsTabVO = this.IsEnabledMessageCompanion;
        RotativeLoanContractsTabVO rotativeLoanContractsTabVO2 = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("RotativeLoanContractsHomeViewState(IsEnabledMessageCompanion=");
        sb.append(rotativeLoanContractsTabVO);
        sb.append(", ColorUtilsCompanion=");
        sb.append(rotativeLoanContractsTabVO2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.IsEnabledMessageCompanion.hashCode() * 31) + this.ColorUtilsCompanion.hashCode();
        int i4 = FlutterError + 1;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final RotativeLoanContractsTabVO FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        RotativeLoanContractsTabVO rotativeLoanContractsTabVO = this.IsEnabledMessageCompanion;
        int i4 = i3 + 15;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return rotativeLoanContractsTabVO;
        }
        throw null;
    }

    public final RotativeLoanContractsTabVO IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        RotativeLoanContractsTabVO rotativeLoanContractsTabVO = this.ColorUtilsCompanion;
        int i5 = i3 + 101;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return rotativeLoanContractsTabVO;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof RotativeLoanContractsHomeViewState)) {
            return false;
        }
        RotativeLoanContractsHomeViewState rotativeLoanContractsHomeViewState = (RotativeLoanContractsHomeViewState) p0;
        if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, rotativeLoanContractsHomeViewState.IsEnabledMessageCompanion)) {
            return false;
        }
        if (Intrinsics.areEqual(this.ColorUtilsCompanion, rotativeLoanContractsHomeViewState.ColorUtilsCompanion)) {
            return true;
        }
        int i4 = IsEnabledMessageCompanion + 39;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    private static RotativeLoanContractsHomeViewState IsEnabledMessage(RotativeLoanContractsTabVO p0, RotativeLoanContractsTabVO p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        RotativeLoanContractsHomeViewState rotativeLoanContractsHomeViewState = new RotativeLoanContractsHomeViewState(p0, p1);
        int i2 = IsEnabledMessageCompanion + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanContractsHomeViewState;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public RotativeLoanContractsHomeViewState() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
