package br.com.xpinc.mobile.commons.navigation.digitalaccount.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÂ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0011\u0010\u0017\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\t"}, d2 = {"Lbr/com/xpinc/mobile/commons/navigation/digitalaccount/model/FinanceBottomBarDeeplink;", "", "", "schema", "", "navigationId", "<init>", "(Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "()I", "copy", "(Ljava/lang/String;I)Lbr/com/xpinc/mobile/commons/navigation/digitalaccount/model/FinanceBottomBarDeeplink;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "I", "getDeeplink", "deeplink"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FinanceBottomBarDeeplink {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final int navigationId;
    private final String schema;

    public FinanceBottomBarDeeplink(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        this.schema = str;
        this.navigationId = i;
    }

    public final String getDeeplink() {
        int i = 2 % 2;
        String str = this.schema;
        int i2 = this.navigationId;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("://bottom-bar?sectionId=");
        sb.append(i2);
        String string = sb.toString();
        int i3 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.schema;
        int i2 = this.navigationId;
        StringBuilder sb = new StringBuilder("FinanceBottomBarDeeplink(schema=");
        sb.append(str);
        sb.append(", navigationId=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.schema.hashCode() * 31) + this.navigationId;
        int i4 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 121;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof FinanceBottomBarDeeplink)) {
            int i4 = IsEnabledMessage + 11;
            ColorUtilsCompanion = i4 % 128;
            return i4 % 2 == 0;
        }
        FinanceBottomBarDeeplink financeBottomBarDeeplink = (FinanceBottomBarDeeplink) other;
        if (!Intrinsics.areEqual(this.schema, financeBottomBarDeeplink.schema)) {
            int i5 = IsEnabledMessage + 55;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (this.navigationId == financeBottomBarDeeplink.navigationId) {
            return true;
        }
        int i7 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i7 % 128;
        return i7 % 2 != 0;
    }

    public final FinanceBottomBarDeeplink copy(String schema, int navigationId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(schema, "");
        FinanceBottomBarDeeplink financeBottomBarDeeplink = new FinanceBottomBarDeeplink(schema, navigationId);
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return financeBottomBarDeeplink;
    }

    public static /* synthetic */ FinanceBottomBarDeeplink copy$default(FinanceBottomBarDeeplink financeBottomBarDeeplink, String str, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i4 = IsEnabledMessage + 111;
            int i5 = i4 % 128;
            ColorUtilsCompanion = i5;
            int i6 = i4 % 2;
            str = financeBottomBarDeeplink.schema;
            int i7 = i5 + 99;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
        if ((i2 & 2) != 0) {
            i = financeBottomBarDeeplink.navigationId;
        }
        return financeBottomBarDeeplink.copy(str, i);
    }

    private final int component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.navigationId;
        int i6 = i3 + 13;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    private final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.schema;
        int i5 = i3 + 35;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
