package br.com.xpinc.stock.trading.warranty.domain.model;

import com.dynatrace.android.agent.Global;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/trading/warranty/domain/model/Warranty;", "", "", "valueLimit", "valueRequired", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/warranty/domain/model/Warranty;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getValueLimit", "setValueLimit", "(Ljava/lang/String;)V", "getValueRequired", "setValueRequired"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Warranty {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private String valueLimit;
    private String valueRequired;

    public Warranty(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.valueLimit = str;
        this.valueRequired = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Warranty(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError + 1;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            str = Global.HYPHEN;
        }
        if ((i & 2) != 0) {
            int i3 = FlutterError + 33;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            str2 = Global.HYPHEN;
        }
        this(str, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.valueLimit;
        String str2 = this.valueRequired;
        StringBuilder sb = new StringBuilder("Warranty(valueLimit=");
        sb.append(str);
        sb.append(", valueRequired=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setValueRequired(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(str, "");
        this.valueRequired = str;
        if (i3 != 0) {
            throw null;
        }
        int i4 = FlutterError + 13;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setValueLimit(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.valueLimit = str;
        int i4 = IsEnabledMessageCompanion + 117;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (this.valueLimit.hashCode() + PaymentManager.ERROR_SPAY_RESET) << this.valueRequired.hashCode() : (this.valueLimit.hashCode() * 31) + this.valueRequired.hashCode();
        int i3 = FlutterError + 67;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 43 / 0;
        }
        return iHashCode;
    }

    public final String getValueRequired() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 5;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.valueRequired;
        int i5 = i2 + 99;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getValueLimit() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.valueLimit;
        int i5 = i2 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 71;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof Warranty)) {
            int i3 = FlutterError + 11;
            IsEnabledMessageCompanion = i3 % 128;
            return i3 % 2 != 0;
        }
        Warranty warranty = (Warranty) other;
        if (!Intrinsics.areEqual(this.valueLimit, warranty.valueLimit) || !Intrinsics.areEqual(this.valueRequired, warranty.valueRequired)) {
            return false;
        }
        int i4 = IsEnabledMessageCompanion + 35;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return true;
        }
        throw null;
    }

    public final Warranty copy(String valueLimit, String valueRequired) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(valueLimit, "");
        Intrinsics.checkNotNullParameter(valueRequired, "");
        Warranty warranty = new Warranty(valueLimit, valueRequired);
        int i2 = FlutterError + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return warranty;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.valueRequired;
        int i4 = i3 + 5;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.valueLimit;
        int i5 = i3 + 43;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ Warranty copy$default(Warranty warranty, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 51;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = warranty.valueLimit;
        }
        if ((i & 2) != 0) {
            int i5 = i3 + 71;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            str2 = warranty.valueRequired;
        }
        return warranty.copy(str, str2);
    }

    public Warranty() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
