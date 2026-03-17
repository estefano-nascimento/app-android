package br.com.xpinc.stock.services.cancellation.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationCheckboxResponse;", "", "", "text", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationCheckboxResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getText"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CancellationCheckboxResponse {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final String text;

    public CancellationCheckboxResponse(String str) {
        this.text = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CancellationCheckboxResponse(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 41;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            Object obj = null;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = i3 + 91;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str = null;
        }
        this(str);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.text;
        StringBuilder sb = new StringBuilder("CancellationCheckboxResponse(text=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023 A[PHI: r2
      0x0023: PHI (r2v4 java.lang.String) = (r2v2 java.lang.String), (r2v6 java.lang.String) binds: [B:8:0x0019, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.cancellation.data.model.CancellationCheckboxResponse.IsEnabledMessageCompanion
            int r2 = r1 + 75
            int r3 = r2 % 128
            br.com.xpinc.stock.services.cancellation.data.model.CancellationCheckboxResponse.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 != 0) goto L17
            java.lang.String r2 = r5.text
            r4 = 56
            int r4 = r4 / r3
            if (r2 != 0) goto L23
            goto L1b
        L17:
            java.lang.String r2 = r5.text
            if (r2 != 0) goto L23
        L1b:
            int r1 = r1 + 61
            int r2 = r1 % 128
            br.com.xpinc.stock.services.cancellation.data.model.CancellationCheckboxResponse.ColorUtilsCompanion = r2
        L21:
            int r1 = r1 % r0
            goto L30
        L23:
            int r3 = r2.hashCode()
            int r1 = br.com.xpinc.stock.services.cancellation.data.model.CancellationCheckboxResponse.ColorUtilsCompanion
            int r1 = r1 + 11
            int r2 = r1 % 128
            br.com.xpinc.stock.services.cancellation.data.model.CancellationCheckboxResponse.IsEnabledMessageCompanion = r2
            goto L21
        L30:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.cancellation.data.model.CancellationCheckboxResponse.hashCode():int");
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 105;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.text;
        int i4 = i2 + 5;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 25;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof CancellationCheckboxResponse)) {
            int i4 = ColorUtilsCompanion + 119;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.text, ((CancellationCheckboxResponse) other).text)) {
            return false;
        }
        int i6 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final CancellationCheckboxResponse copy(String text) {
        int i = 2 % 2;
        CancellationCheckboxResponse cancellationCheckboxResponse = new CancellationCheckboxResponse(text);
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return cancellationCheckboxResponse;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.text;
        }
        throw null;
    }

    public static /* synthetic */ CancellationCheckboxResponse copy$default(CancellationCheckboxResponse cancellationCheckboxResponse, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 105;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 93;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = cancellationCheckboxResponse.text;
        }
        return cancellationCheckboxResponse.copy(str);
    }

    public CancellationCheckboxResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
