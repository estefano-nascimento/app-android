package br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.model;

import br.com.xpinc.finance.transference.ui.components.vo.InfoSheetVO;
import br.com.xpinc.financecomponenents.cell.HeaderSummaryInfoVO;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JN\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b$\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b%\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b&\u0010\u0010R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010\u0015"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/model/TransferenceSummaryVO;", "", "Lbr/com/xpinc/financecomponenents/cell/HeaderSummaryInfoVO;", "headerSummaryInfoVO", "Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;", "transferenceValueInfoSheetVO", "transferenceCostInfoSheetVO", "transferenceDateInfoSheetVO", "overdraftInfoSheetVO", "", Constants.MessagePayloadKeys.FROM, "<init>", "(Lbr/com/xpinc/financecomponenents/cell/HeaderSummaryInfoVO;Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;Ljava/lang/String;)V", "component1", "()Lbr/com/xpinc/financecomponenents/cell/HeaderSummaryInfoVO;", "component2", "()Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;", "component3", "component4", "component5", "component6", "()Ljava/lang/String;", "copy", "(Lbr/com/xpinc/financecomponenents/cell/HeaderSummaryInfoVO;Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;Ljava/lang/String;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/model/TransferenceSummaryVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/financecomponenents/cell/HeaderSummaryInfoVO;", "getHeaderSummaryInfoVO", "Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;", "getTransferenceValueInfoSheetVO", "getTransferenceCostInfoSheetVO", "getTransferenceDateInfoSheetVO", "getOverdraftInfoSheetVO", "Ljava/lang/String;", "getFrom"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransferenceSummaryVO {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final String from;
    private final HeaderSummaryInfoVO headerSummaryInfoVO;
    private final InfoSheetVO overdraftInfoSheetVO;
    private final InfoSheetVO transferenceCostInfoSheetVO;
    private final InfoSheetVO transferenceDateInfoSheetVO;
    private final InfoSheetVO transferenceValueInfoSheetVO;

    public TransferenceSummaryVO(HeaderSummaryInfoVO headerSummaryInfoVO, InfoSheetVO infoSheetVO, InfoSheetVO infoSheetVO2, InfoSheetVO infoSheetVO3, InfoSheetVO infoSheetVO4, String str) {
        Intrinsics.checkNotNullParameter(headerSummaryInfoVO, "");
        Intrinsics.checkNotNullParameter(infoSheetVO, "");
        Intrinsics.checkNotNullParameter(infoSheetVO2, "");
        Intrinsics.checkNotNullParameter(infoSheetVO3, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.headerSummaryInfoVO = headerSummaryInfoVO;
        this.transferenceValueInfoSheetVO = infoSheetVO;
        this.transferenceCostInfoSheetVO = infoSheetVO2;
        this.transferenceDateInfoSheetVO = infoSheetVO3;
        this.overdraftInfoSheetVO = infoSheetVO4;
        this.from = str;
    }

    public final String toString() {
        int i = 2 % 2;
        HeaderSummaryInfoVO headerSummaryInfoVO = this.headerSummaryInfoVO;
        InfoSheetVO infoSheetVO = this.transferenceValueInfoSheetVO;
        InfoSheetVO infoSheetVO2 = this.transferenceCostInfoSheetVO;
        InfoSheetVO infoSheetVO3 = this.transferenceDateInfoSheetVO;
        InfoSheetVO infoSheetVO4 = this.overdraftInfoSheetVO;
        String str = this.from;
        StringBuilder sb = new StringBuilder("TransferenceSummaryVO(headerSummaryInfoVO=");
        sb.append(headerSummaryInfoVO);
        sb.append(", transferenceValueInfoSheetVO=");
        sb.append(infoSheetVO);
        sb.append(", transferenceCostInfoSheetVO=");
        sb.append(infoSheetVO2);
        sb.append(", transferenceDateInfoSheetVO=");
        sb.append(infoSheetVO3);
        sb.append(", overdraftInfoSheetVO=");
        sb.append(infoSheetVO4);
        sb.append(", from=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 15;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int iHashCode = this.headerSummaryInfoVO.hashCode();
        int iHashCode2 = this.transferenceValueInfoSheetVO.hashCode();
        int iHashCode3 = this.transferenceCostInfoSheetVO.hashCode();
        int iHashCode4 = this.transferenceDateInfoSheetVO.hashCode();
        InfoSheetVO infoSheetVO = this.overdraftInfoSheetVO;
        if (infoSheetVO == null) {
            int i5 = IsEnabledMessage + 47;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            i = 0;
        } else {
            int iHashCode5 = infoSheetVO.hashCode();
            int i7 = ColorUtils + 39;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            i = iHashCode5;
        }
        return (((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + i) * 31) + this.from.hashCode();
    }

    public final InfoSheetVO getTransferenceValueInfoSheetVO() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.transferenceValueInfoSheetVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final InfoSheetVO getTransferenceDateInfoSheetVO() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 47;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        InfoSheetVO infoSheetVO = this.transferenceDateInfoSheetVO;
        int i5 = i2 + 83;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return infoSheetVO;
    }

    public final InfoSheetVO getTransferenceCostInfoSheetVO() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.transferenceCostInfoSheetVO;
        }
        throw null;
    }

    public final InfoSheetVO getOverdraftInfoSheetVO() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.overdraftInfoSheetVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final HeaderSummaryInfoVO getHeaderSummaryInfoVO() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        HeaderSummaryInfoVO headerSummaryInfoVO = this.headerSummaryInfoVO;
        int i5 = i3 + 91;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return headerSummaryInfoVO;
        }
        throw null;
    }

    public final String getFrom() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.from;
        int i5 = i3 + 19;
        ColorUtils = i5 % 128;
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
            int i2 = IsEnabledMessage + 121;
            ColorUtils = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof TransferenceSummaryVO)) {
            int i3 = IsEnabledMessage + 99;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        TransferenceSummaryVO transferenceSummaryVO = (TransferenceSummaryVO) other;
        if (!Intrinsics.areEqual(this.headerSummaryInfoVO, transferenceSummaryVO.headerSummaryInfoVO)) {
            int i5 = ColorUtils + 77;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.transferenceValueInfoSheetVO, transferenceSummaryVO.transferenceValueInfoSheetVO)) {
            int i7 = IsEnabledMessage + 89;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.transferenceCostInfoSheetVO, transferenceSummaryVO.transferenceCostInfoSheetVO)) {
            int i9 = ColorUtils + 29;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if ((!Intrinsics.areEqual(this.transferenceDateInfoSheetVO, transferenceSummaryVO.transferenceDateInfoSheetVO)) || !Intrinsics.areEqual(this.overdraftInfoSheetVO, transferenceSummaryVO.overdraftInfoSheetVO)) {
            return false;
        }
        if (Intrinsics.areEqual(this.from, transferenceSummaryVO.from)) {
            return true;
        }
        int i11 = ColorUtils + 41;
        IsEnabledMessage = i11 % 128;
        return i11 % 2 == 0;
    }

    public final TransferenceSummaryVO copy(HeaderSummaryInfoVO headerSummaryInfoVO, InfoSheetVO transferenceValueInfoSheetVO, InfoSheetVO transferenceCostInfoSheetVO, InfoSheetVO transferenceDateInfoSheetVO, InfoSheetVO overdraftInfoSheetVO, String from) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(headerSummaryInfoVO, "");
        Intrinsics.checkNotNullParameter(transferenceValueInfoSheetVO, "");
        Intrinsics.checkNotNullParameter(transferenceCostInfoSheetVO, "");
        Intrinsics.checkNotNullParameter(transferenceDateInfoSheetVO, "");
        Intrinsics.checkNotNullParameter(from, "");
        TransferenceSummaryVO transferenceSummaryVO = new TransferenceSummaryVO(headerSummaryInfoVO, transferenceValueInfoSheetVO, transferenceCostInfoSheetVO, transferenceDateInfoSheetVO, overdraftInfoSheetVO, from);
        int i2 = IsEnabledMessage + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return transferenceSummaryVO;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 55;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.from;
        int i4 = i2 + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final InfoSheetVO component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        InfoSheetVO infoSheetVO = this.overdraftInfoSheetVO;
        int i5 = i2 + 57;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return infoSheetVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final InfoSheetVO component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 15;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        InfoSheetVO infoSheetVO = this.transferenceDateInfoSheetVO;
        int i5 = i2 + 41;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return infoSheetVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final InfoSheetVO component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.transferenceCostInfoSheetVO;
        }
        throw null;
    }

    public final InfoSheetVO component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        InfoSheetVO infoSheetVO = this.transferenceValueInfoSheetVO;
        int i5 = i3 + 37;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return infoSheetVO;
    }

    public final HeaderSummaryInfoVO component1() {
        HeaderSummaryInfoVO headerSummaryInfoVO;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            headerSummaryInfoVO = this.headerSummaryInfoVO;
            int i4 = 27 / 0;
        } else {
            headerSummaryInfoVO = this.headerSummaryInfoVO;
        }
        int i5 = i3 + 65;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return headerSummaryInfoVO;
        }
        throw null;
    }

    public static /* synthetic */ TransferenceSummaryVO copy$default(TransferenceSummaryVO transferenceSummaryVO, HeaderSummaryInfoVO headerSummaryInfoVO, InfoSheetVO infoSheetVO, InfoSheetVO infoSheetVO2, InfoSheetVO infoSheetVO3, InfoSheetVO infoSheetVO4, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 83;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            headerSummaryInfoVO = transferenceSummaryVO.headerSummaryInfoVO;
        }
        HeaderSummaryInfoVO headerSummaryInfoVO2 = headerSummaryInfoVO;
        if ((i & 2) != 0) {
            infoSheetVO = transferenceSummaryVO.transferenceValueInfoSheetVO;
        }
        InfoSheetVO infoSheetVO5 = infoSheetVO;
        if ((i & 4) != 0) {
            infoSheetVO2 = transferenceSummaryVO.transferenceCostInfoSheetVO;
        }
        InfoSheetVO infoSheetVO6 = infoSheetVO2;
        if ((i & 8) != 0) {
            int i5 = ColorUtils + 93;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            infoSheetVO3 = transferenceSummaryVO.transferenceDateInfoSheetVO;
            if (i6 == 0) {
                int i7 = 70 / 0;
            }
        }
        InfoSheetVO infoSheetVO7 = infoSheetVO3;
        if ((i & 16) != 0) {
            infoSheetVO4 = transferenceSummaryVO.overdraftInfoSheetVO;
        }
        InfoSheetVO infoSheetVO8 = infoSheetVO4;
        if ((i & 32) != 0) {
            int i8 = ColorUtils + 5;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            str = transferenceSummaryVO.from;
        }
        return transferenceSummaryVO.copy(headerSummaryInfoVO2, infoSheetVO5, infoSheetVO6, infoSheetVO7, infoSheetVO8, str);
    }
}
