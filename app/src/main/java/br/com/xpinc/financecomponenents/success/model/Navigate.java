package br.com.xpinc.financecomponenents.success.model;

import br.com.xpinc.mobile.soma.sheetaction.ActionViewData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/Navigate;", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData$Menu;", "", "deepLink", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/financecomponenents/success/model/Navigate;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Navigate extends ActionViewData.Menu<String> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String deepLink;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Navigate(String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "");
        this.deepLink = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.deepLink;
        StringBuilder sb = new StringBuilder("Navigate(deepLink=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.deepLink.hashCode();
            throw null;
        }
        int iHashCode = this.deepLink.hashCode();
        int i3 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Navigate)) {
            int i2 = IsEnabledMessageCompanion + 77;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.deepLink, ((Navigate) other).deepLink)) {
            int i4 = IsEnabledMessageCompanion + 69;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        int i6 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Navigate copy(String deepLink) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(deepLink, "");
        Navigate navigate = new Navigate(deepLink);
        int i2 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return navigate;
    }

    public static /* synthetic */ Navigate copy$default(Navigate navigate, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 25;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            str = navigate.deepLink;
            int i5 = i3 + 17;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 / 2;
            }
        }
        return navigate.copy(str);
    }

    private final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.deepLink;
        int i5 = i3 + 49;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
