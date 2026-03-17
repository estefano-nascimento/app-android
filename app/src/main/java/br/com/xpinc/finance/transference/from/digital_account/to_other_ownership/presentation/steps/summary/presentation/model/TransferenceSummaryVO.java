package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation.model;

import br.com.xpinc.finance.transference.ui.components.vo.InfoSheetVO;
import br.com.xpinc.financecomponenents.cell.HeaderSummaryInfoVO;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JB\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b\"\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b#\u0010\u000fR\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/presentation/model/TransferenceSummaryVO;", "", "Lbr/com/xpinc/financecomponenents/cell/HeaderSummaryInfoVO;", "headerSummaryInfoVO", "Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;", "transferenceValueInfoSheetVO", "transferenceCostInfoSheetVO", "transferenceDateInfoSheetVO", "", Constants.MessagePayloadKeys.FROM, "<init>", "(Lbr/com/xpinc/financecomponenents/cell/HeaderSummaryInfoVO;Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;Ljava/lang/String;)V", "component1", "()Lbr/com/xpinc/financecomponenents/cell/HeaderSummaryInfoVO;", "component2", "()Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;", "component3", "component4", "component5", "()Ljava/lang/String;", "copy", "(Lbr/com/xpinc/financecomponenents/cell/HeaderSummaryInfoVO;Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;Ljava/lang/String;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/presentation/model/TransferenceSummaryVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/financecomponenents/cell/HeaderSummaryInfoVO;", "getHeaderSummaryInfoVO", "Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;", "getTransferenceValueInfoSheetVO", "getTransferenceCostInfoSheetVO", "getTransferenceDateInfoSheetVO", "Ljava/lang/String;", "getFrom"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransferenceSummaryVO {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String from;
    private final HeaderSummaryInfoVO headerSummaryInfoVO;
    private final InfoSheetVO transferenceCostInfoSheetVO;
    private final InfoSheetVO transferenceDateInfoSheetVO;
    private final InfoSheetVO transferenceValueInfoSheetVO;

    public TransferenceSummaryVO(HeaderSummaryInfoVO headerSummaryInfoVO, InfoSheetVO infoSheetVO, InfoSheetVO infoSheetVO2, InfoSheetVO infoSheetVO3, String str) {
        Intrinsics.checkNotNullParameter(headerSummaryInfoVO, "");
        Intrinsics.checkNotNullParameter(infoSheetVO, "");
        Intrinsics.checkNotNullParameter(infoSheetVO2, "");
        Intrinsics.checkNotNullParameter(infoSheetVO3, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.headerSummaryInfoVO = headerSummaryInfoVO;
        this.transferenceValueInfoSheetVO = infoSheetVO;
        this.transferenceCostInfoSheetVO = infoSheetVO2;
        this.transferenceDateInfoSheetVO = infoSheetVO3;
        this.from = str;
    }

    public final String toString() {
        int i = 2 % 2;
        HeaderSummaryInfoVO headerSummaryInfoVO = this.headerSummaryInfoVO;
        InfoSheetVO infoSheetVO = this.transferenceValueInfoSheetVO;
        InfoSheetVO infoSheetVO2 = this.transferenceCostInfoSheetVO;
        InfoSheetVO infoSheetVO3 = this.transferenceDateInfoSheetVO;
        String str = this.from;
        StringBuilder sb = new StringBuilder("TransferenceSummaryVO(headerSummaryInfoVO=");
        sb.append(headerSummaryInfoVO);
        sb.append(", transferenceValueInfoSheetVO=");
        sb.append(infoSheetVO);
        sb.append(", transferenceCostInfoSheetVO=");
        sb.append(infoSheetVO2);
        sb.append(", transferenceDateInfoSheetVO=");
        sb.append(infoSheetVO3);
        sb.append(", from=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.headerSummaryInfoVO.hashCode() * 31) + this.transferenceValueInfoSheetVO.hashCode()) * 31) + this.transferenceCostInfoSheetVO.hashCode()) * 31) + this.transferenceDateInfoSheetVO.hashCode()) * 31) + this.from.hashCode();
        int i4 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 95 / 0;
        }
        return iHashCode;
    }

    public final InfoSheetVO getTransferenceValueInfoSheetVO() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        InfoSheetVO infoSheetVO = this.transferenceValueInfoSheetVO;
        int i5 = i2 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return infoSheetVO;
    }

    public final InfoSheetVO getTransferenceDateInfoSheetVO() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        InfoSheetVO infoSheetVO = this.transferenceDateInfoSheetVO;
        int i5 = i3 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return infoSheetVO;
    }

    public final InfoSheetVO getTransferenceCostInfoSheetVO() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 81;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        InfoSheetVO infoSheetVO = this.transferenceCostInfoSheetVO;
        int i4 = i2 + 39;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 47 / 0;
        }
        return infoSheetVO;
    }

    public final HeaderSummaryInfoVO getHeaderSummaryInfoVO() {
        HeaderSummaryInfoVO headerSummaryInfoVO;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            headerSummaryInfoVO = this.headerSummaryInfoVO;
            int i4 = 79 / 0;
        } else {
            headerSummaryInfoVO = this.headerSummaryInfoVO;
        }
        int i5 = i3 + 11;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return headerSummaryInfoVO;
    }

    public final String getFrom() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 75;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.from;
        int i5 = i2 + 53;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 41;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof TransferenceSummaryVO)) {
            return false;
        }
        TransferenceSummaryVO transferenceSummaryVO = (TransferenceSummaryVO) other;
        if (!Intrinsics.areEqual(this.headerSummaryInfoVO, transferenceSummaryVO.headerSummaryInfoVO)) {
            int i4 = IsEnabledMessageCompanion;
            int i5 = i4 + 99;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 29;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.transferenceValueInfoSheetVO, transferenceSummaryVO.transferenceValueInfoSheetVO) || !Intrinsics.areEqual(this.transferenceCostInfoSheetVO, transferenceSummaryVO.transferenceCostInfoSheetVO) || (!Intrinsics.areEqual(this.transferenceDateInfoSheetVO, transferenceSummaryVO.transferenceDateInfoSheetVO))) {
            return false;
        }
        if (Intrinsics.areEqual(this.from, transferenceSummaryVO.from)) {
            return true;
        }
        int i9 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i9 % 128;
        return i9 % 2 != 0;
    }

    public final TransferenceSummaryVO copy(HeaderSummaryInfoVO headerSummaryInfoVO, InfoSheetVO transferenceValueInfoSheetVO, InfoSheetVO transferenceCostInfoSheetVO, InfoSheetVO transferenceDateInfoSheetVO, String from) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(headerSummaryInfoVO, "");
        Intrinsics.checkNotNullParameter(transferenceValueInfoSheetVO, "");
        Intrinsics.checkNotNullParameter(transferenceCostInfoSheetVO, "");
        Intrinsics.checkNotNullParameter(transferenceDateInfoSheetVO, "");
        Intrinsics.checkNotNullParameter(from, "");
        TransferenceSummaryVO transferenceSummaryVO = new TransferenceSummaryVO(headerSummaryInfoVO, transferenceValueInfoSheetVO, transferenceCostInfoSheetVO, transferenceDateInfoSheetVO, from);
        int i2 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return transferenceSummaryVO;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 11;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.from;
        int i5 = i2 + 105;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final InfoSheetVO component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        InfoSheetVO infoSheetVO = this.transferenceDateInfoSheetVO;
        int i5 = i3 + 65;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return infoSheetVO;
    }

    public final InfoSheetVO component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 39;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        InfoSheetVO infoSheetVO = this.transferenceCostInfoSheetVO;
        int i5 = i2 + 61;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return infoSheetVO;
        }
        throw null;
    }

    public final InfoSheetVO component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        InfoSheetVO infoSheetVO = this.transferenceValueInfoSheetVO;
        if (i3 == 0) {
            int i4 = 41 / 0;
        }
        return infoSheetVO;
    }

    public final HeaderSummaryInfoVO component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        HeaderSummaryInfoVO headerSummaryInfoVO = this.headerSummaryInfoVO;
        int i5 = i3 + 49;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 92 / 0;
        }
        return headerSummaryInfoVO;
    }

    public static /* synthetic */ TransferenceSummaryVO copy$default(TransferenceSummaryVO transferenceSummaryVO, HeaderSummaryInfoVO headerSummaryInfoVO, InfoSheetVO infoSheetVO, InfoSheetVO infoSheetVO2, InfoSheetVO infoSheetVO3, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            headerSummaryInfoVO = transferenceSummaryVO.headerSummaryInfoVO;
        }
        HeaderSummaryInfoVO headerSummaryInfoVO2 = headerSummaryInfoVO;
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessage + 55;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            infoSheetVO = transferenceSummaryVO.transferenceValueInfoSheetVO;
        }
        InfoSheetVO infoSheetVO4 = infoSheetVO;
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessage + 9;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            infoSheetVO2 = transferenceSummaryVO.transferenceCostInfoSheetVO;
            if (i6 != 0) {
                int i7 = 4 / 0;
            }
        }
        InfoSheetVO infoSheetVO5 = infoSheetVO2;
        if ((i & 8) != 0) {
            int i8 = IsEnabledMessageCompanion + 33;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                InfoSheetVO infoSheetVO6 = transferenceSummaryVO.transferenceDateInfoSheetVO;
                throw null;
            }
            infoSheetVO3 = transferenceSummaryVO.transferenceDateInfoSheetVO;
        }
        InfoSheetVO infoSheetVO7 = infoSheetVO3;
        if ((i & 16) != 0) {
            int i9 = IsEnabledMessageCompanion + 13;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            str = transferenceSummaryVO.from;
        }
        return transferenceSummaryVO.copy(headerSummaryInfoVO2, infoSheetVO4, infoSheetVO5, infoSheetVO7, str);
    }
}
