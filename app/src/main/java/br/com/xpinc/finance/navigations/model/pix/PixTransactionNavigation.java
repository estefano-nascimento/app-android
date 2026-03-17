package br.com.xpinc.finance.navigations.model.pix;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/pix/PixTransactionNavigation;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Lbr/com/xpinc/finance/navigations/model/pix/InitType;", "initType", "<init>", "(Lbr/com/xpinc/finance/navigations/model/pix/InitType;)V", "component1", "()Lbr/com/xpinc/finance/navigations/model/pix/InitType;", "copy", "(Lbr/com/xpinc/finance/navigations/model/pix/InitType;)Lbr/com/xpinc/finance/navigations/model/pix/PixTransactionNavigation;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/navigations/model/pix/InitType;", "getInitType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixTransactionNavigation implements NavDirection {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final InitType initType;

    public PixTransactionNavigation(InitType initType) {
        Intrinsics.checkNotNullParameter(initType, "");
        this.initType = initType;
    }

    public final String toString() {
        int i = 2 % 2;
        InitType initType = this.initType;
        StringBuilder sb = new StringBuilder("PixTransactionNavigation(initType=");
        sb.append(initType);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 42 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        InitType initType = this.initType;
        if (i3 == 0) {
            return initType.hashCode();
        }
        initType.hashCode();
        throw null;
    }

    public final InitType getInitType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        InitType initType = this.initType;
        int i4 = i3 + 51;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return initType;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 91;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            int i4 = i2 + 65;
            IsEnabledMessageCompanion = i4 % 128;
            return i4 % 2 == 0;
        }
        if (!(other instanceof PixTransactionNavigation)) {
            return false;
        }
        if (Intrinsics.areEqual(this.initType, ((PixTransactionNavigation) other).initType)) {
            return true;
        }
        int i5 = IsEnabledMessageCompanion + 61;
        int i6 = i5 % 128;
        IsEnabledMessage = i6;
        int i7 = i5 % 2;
        int i8 = i6 + 37;
        IsEnabledMessageCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            int i9 = 32 / 0;
        }
        return false;
    }

    public final PixTransactionNavigation copy(InitType initType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(initType, "");
        PixTransactionNavigation pixTransactionNavigation = new PixTransactionNavigation(initType);
        int i2 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return pixTransactionNavigation;
    }

    public final InitType component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        InitType initType = this.initType;
        int i5 = i3 + 99;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return initType;
    }

    public static /* synthetic */ PixTransactionNavigation copy$default(PixTransactionNavigation pixTransactionNavigation, InitType initType, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 1;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            initType = pixTransactionNavigation.initType;
            int i6 = i4 + 13;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        return pixTransactionNavigation.copy(initType);
    }
}
