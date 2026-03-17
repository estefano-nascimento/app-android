package br.com.xpinc.finance.digitalaccount.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/service/model/FinanceNavigationResponse;", "", "Lbr/com/xpinc/finance/digitalaccount/service/model/DigitalAccountNavigation;", "digitalAccountNavigation", "<init>", "(Lbr/com/xpinc/finance/digitalaccount/service/model/DigitalAccountNavigation;)V", "component1", "()Lbr/com/xpinc/finance/digitalaccount/service/model/DigitalAccountNavigation;", "copy", "(Lbr/com/xpinc/finance/digitalaccount/service/model/DigitalAccountNavigation;)Lbr/com/xpinc/finance/digitalaccount/service/model/FinanceNavigationResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/digitalaccount/service/model/DigitalAccountNavigation;", "getDigitalAccountNavigation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FinanceNavigationResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final DigitalAccountNavigation digitalAccountNavigation;

    public FinanceNavigationResponse(DigitalAccountNavigation digitalAccountNavigation) {
        Intrinsics.checkNotNullParameter(digitalAccountNavigation, "");
        this.digitalAccountNavigation = digitalAccountNavigation;
    }

    public final String toString() {
        int i = 2 % 2;
        DigitalAccountNavigation digitalAccountNavigation = this.digitalAccountNavigation;
        StringBuilder sb = new StringBuilder("FinanceNavigationResponse(digitalAccountNavigation=");
        sb.append(digitalAccountNavigation);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 43 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountNavigation digitalAccountNavigation = this.digitalAccountNavigation;
        if (i3 != 0) {
            return digitalAccountNavigation.hashCode();
        }
        digitalAccountNavigation.hashCode();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final DigitalAccountNavigation getDigitalAccountNavigation() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        DigitalAccountNavigation digitalAccountNavigation = this.digitalAccountNavigation;
        int i5 = i3 + 41;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return digitalAccountNavigation;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 111;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (other instanceof FinanceNavigationResponse) {
            return this.digitalAccountNavigation == ((FinanceNavigationResponse) other).digitalAccountNavigation;
        }
        int i4 = FlutterError + 61;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final FinanceNavigationResponse copy(DigitalAccountNavigation digitalAccountNavigation) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountNavigation, "");
        FinanceNavigationResponse financeNavigationResponse = new FinanceNavigationResponse(digitalAccountNavigation);
        int i2 = FlutterError + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 75 / 0;
        }
        return financeNavigationResponse;
    }

    public final DigitalAccountNavigation component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountNavigation digitalAccountNavigation = this.digitalAccountNavigation;
        if (i3 != 0) {
            int i4 = 82 / 0;
        }
        return digitalAccountNavigation;
    }

    public static /* synthetic */ FinanceNavigationResponse copy$default(FinanceNavigationResponse financeNavigationResponse, DigitalAccountNavigation digitalAccountNavigation, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 15;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            digitalAccountNavigation = financeNavigationResponse.digitalAccountNavigation;
            int i5 = i3 + 13;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 3 / 5;
            }
        }
        return financeNavigationResponse.copy(digitalAccountNavigation);
    }
}
