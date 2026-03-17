package br.com.xpinc.finance.navigations.model.pix;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/pix/ToPixWithdrawPlaces;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Lbr/com/xpinc/finance/navigations/model/pix/PixWithdrawSearchData;", "data", "<init>", "(Lbr/com/xpinc/finance/navigations/model/pix/PixWithdrawSearchData;)V", "component1", "()Lbr/com/xpinc/finance/navigations/model/pix/PixWithdrawSearchData;", "copy", "(Lbr/com/xpinc/finance/navigations/model/pix/PixWithdrawSearchData;)Lbr/com/xpinc/finance/navigations/model/pix/ToPixWithdrawPlaces;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/navigations/model/pix/PixWithdrawSearchData;", "getData"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToPixWithdrawPlaces implements NavDirection {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final PixWithdrawSearchData data;

    public ToPixWithdrawPlaces(PixWithdrawSearchData pixWithdrawSearchData) {
        Intrinsics.checkNotNullParameter(pixWithdrawSearchData, "");
        this.data = pixWithdrawSearchData;
    }

    public final String toString() {
        int i = 2 % 2;
        PixWithdrawSearchData pixWithdrawSearchData = this.data;
        StringBuilder sb = new StringBuilder("ToPixWithdrawPlaces(data=");
        sb.append(pixWithdrawSearchData);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 91 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.data.hashCode();
            throw null;
        }
        int iHashCode = this.data.hashCode();
        int i3 = IsEnabledMessageCompanion + 17;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final PixWithdrawSearchData getData() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.data;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if ((r7 instanceof br.com.xpinc.finance.navigations.model.pix.ToPixWithdrawPlaces) == true) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        r3 = r3 + 51;
        br.com.xpinc.finance.navigations.model.pix.ToPixWithdrawPlaces.IsEnabledMessageCompanion = r3 % 128;
        r3 = r3 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.data, ((br.com.xpinc.finance.navigations.model.pix.ToPixWithdrawPlaces) r7).data) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r1 = r1 + 57;
        br.com.xpinc.finance.navigations.model.pix.ToPixWithdrawPlaces.ColorUtils = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        if ((r1 % 2) == 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.navigations.model.pix.ToPixWithdrawPlaces.IsEnabledMessageCompanion
            int r2 = r1 + 9
            int r3 = r2 % 128
            br.com.xpinc.finance.navigations.model.pix.ToPixWithdrawPlaces.ColorUtils = r3
            int r2 = r2 % r0
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L16
            r2 = 94
            int r2 = r2 / r5
            if (r6 != r7) goto L23
            goto L18
        L16:
            if (r6 != r7) goto L23
        L18:
            int r1 = r1 + 57
            int r7 = r1 % 128
            br.com.xpinc.finance.navigations.model.pix.ToPixWithdrawPlaces.ColorUtils = r7
            int r1 = r1 % r0
            if (r1 == 0) goto L22
            return r5
        L22:
            return r4
        L23:
            boolean r1 = r7 instanceof br.com.xpinc.finance.navigations.model.pix.ToPixWithdrawPlaces
            if (r1 == r4) goto L2f
            int r3 = r3 + 51
            int r7 = r3 % 128
            br.com.xpinc.finance.navigations.model.pix.ToPixWithdrawPlaces.IsEnabledMessageCompanion = r7
            int r3 = r3 % r0
            return r5
        L2f:
            br.com.xpinc.finance.navigations.model.pix.ToPixWithdrawPlaces r7 = (br.com.xpinc.finance.navigations.model.pix.ToPixWithdrawPlaces) r7
            br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData r0 = r6.data
            br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData r7 = r7.data
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r7 != 0) goto L3c
            return r5
        L3c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.navigations.model.pix.ToPixWithdrawPlaces.equals(java.lang.Object):boolean");
    }

    public final ToPixWithdrawPlaces copy(PixWithdrawSearchData data) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(data, "");
        ToPixWithdrawPlaces toPixWithdrawPlaces = new ToPixWithdrawPlaces(data);
        int i2 = ColorUtils + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return toPixWithdrawPlaces;
    }

    public final PixWithdrawSearchData component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        PixWithdrawSearchData pixWithdrawSearchData = this.data;
        int i5 = i3 + 99;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return pixWithdrawSearchData;
    }

    public static /* synthetic */ ToPixWithdrawPlaces copy$default(ToPixWithdrawPlaces toPixWithdrawPlaces, PixWithdrawSearchData pixWithdrawSearchData, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 31;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            int i5 = i4 + 47;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                PixWithdrawSearchData pixWithdrawSearchData2 = toPixWithdrawPlaces.data;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            pixWithdrawSearchData = toPixWithdrawPlaces.data;
        }
        return toPixWithdrawPlaces.copy(pixWithdrawSearchData);
    }
}
