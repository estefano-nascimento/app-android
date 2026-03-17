package br.com.xpinc.finance.navigations.model.pix;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/pix/ToPixReceiptExpandedNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "", "paymentID", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/navigations/model/pix/ToPixReceiptExpandedNavDirection;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getPaymentID"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToPixReceiptExpandedNavDirection implements NavDirection {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String paymentID;

    public ToPixReceiptExpandedNavDirection(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.paymentID = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.paymentID;
        StringBuilder sb = new StringBuilder("ToPixReceiptExpandedNavDirection(paymentID=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.paymentID.hashCode();
        int i4 = FlutterError + 33;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getPaymentID() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.paymentID;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 79;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof ToPixReceiptExpandedNavDirection)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.paymentID, ((ToPixReceiptExpandedNavDirection) other).paymentID)) {
            int i4 = FlutterError + 59;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        int i6 = FlutterError + 85;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ToPixReceiptExpandedNavDirection copy(String paymentID) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(paymentID, "");
        ToPixReceiptExpandedNavDirection toPixReceiptExpandedNavDirection = new ToPixReceiptExpandedNavDirection(paymentID);
        int i2 = FlutterError + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return toPixReceiptExpandedNavDirection;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.paymentID;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ToPixReceiptExpandedNavDirection copy$default(ToPixReceiptExpandedNavDirection toPixReceiptExpandedNavDirection, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 79;
        ColorUtils = i3 % 128;
        int i4 = i & 1;
        if (i3 % 2 != 0 ? i4 != 0 : i4 != 0) {
            str = toPixReceiptExpandedNavDirection.paymentID;
        }
        ToPixReceiptExpandedNavDirection toPixReceiptExpandedNavDirectionCopy = toPixReceiptExpandedNavDirection.copy(str);
        int i5 = FlutterError + 43;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 31 / 0;
        }
        return toPixReceiptExpandedNavDirectionCopy;
    }
}
