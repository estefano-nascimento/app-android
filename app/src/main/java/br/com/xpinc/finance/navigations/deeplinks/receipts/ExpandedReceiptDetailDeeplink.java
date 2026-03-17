package br.com.xpinc.finance.navigations.deeplinks.receipts;

import br.com.xpinc.finance.navigations.deeplinks.receipts.model.ReceiptInformationVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/receipts/ExpandedReceiptDetailDeeplink;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/finance/navigations/deeplinks/receipts/model/ReceiptInformationVO;", "Lbr/com/xpinc/finance/navigations/deeplinks/receipts/model/ReceiptInformationVO;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ExpandedReceiptDetailDeeplink {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ReceiptInformationVO IsEnabledMessageCompanion;

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessage;
        ReceiptInformationVO receiptInformationVO = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("ExpandedReceiptDetailDeeplink(IsEnabledMessage=");
        sb.append(str);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(receiptInformationVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.IsEnabledMessage.hashCode() * 31) + this.IsEnabledMessageCompanion.hashCode();
        int i4 = ColorUtils + 67;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof ExpandedReceiptDetailDeeplink)) {
            int i2 = ColorUtilsCompanion + 11;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return false;
            }
            throw null;
        }
        ExpandedReceiptDetailDeeplink expandedReceiptDetailDeeplink = (ExpandedReceiptDetailDeeplink) p0;
        if (!Intrinsics.areEqual(this.IsEnabledMessage, expandedReceiptDetailDeeplink.IsEnabledMessage)) {
            return false;
        }
        if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, expandedReceiptDetailDeeplink.IsEnabledMessageCompanion)) {
            return true;
        }
        int i3 = ColorUtilsCompanion + 3;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }
}
