package br.com.xpinc.stock.services.cancellation.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationCheckbox;", "", "", "text", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationCheckbox;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getText"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CancellationCheckbox {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String text;

    public CancellationCheckbox(String str) {
        this.text = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CancellationCheckbox(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 29;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 37;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            str = null;
        }
        this(str);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.text;
        StringBuilder sb = new StringBuilder("CancellationCheckbox(text=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 46 / 0;
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023 A[PHI: r1
      0x0023: PHI (r1v9 java.lang.String) = (r1v4 java.lang.String), (r1v13 java.lang.String) binds: [B:8:0x0019, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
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
            int r1 = br.com.xpinc.stock.services.cancellation.domain.model.CancellationCheckbox.IsEnabledMessage
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xpinc.stock.services.cancellation.domain.model.CancellationCheckbox.ColorUtils = r2
            int r1 = r1 % r0
            r3 = 0
            if (r1 != 0) goto L17
            java.lang.String r1 = r5.text
            r4 = 31
            int r4 = r4 / r3
            if (r1 != 0) goto L23
            goto L1b
        L17:
            java.lang.String r1 = r5.text
            if (r1 != 0) goto L23
        L1b:
            int r2 = r2 + 5
            int r1 = r2 % 128
            br.com.xpinc.stock.services.cancellation.domain.model.CancellationCheckbox.IsEnabledMessage = r1
            int r2 = r2 % r0
            goto L30
        L23:
            int r3 = r1.hashCode()
            int r1 = br.com.xpinc.stock.services.cancellation.domain.model.CancellationCheckbox.ColorUtils
            int r1 = r1 + 69
            int r2 = r1 % 128
            br.com.xpinc.stock.services.cancellation.domain.model.CancellationCheckbox.IsEnabledMessage = r2
            int r1 = r1 % r0
        L30:
            int r1 = br.com.xpinc.stock.services.cancellation.domain.model.CancellationCheckbox.IsEnabledMessage
            int r1 = r1 + 97
            int r2 = r1 % 128
            br.com.xpinc.stock.services.cancellation.domain.model.CancellationCheckbox.ColorUtils = r2
            int r1 = r1 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.cancellation.domain.model.CancellationCheckbox.hashCode():int");
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.text;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r5 instanceof br.com.xpinc.stock.services.cancellation.domain.model.CancellationCheckbox) == true) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r4.text, ((br.com.xpinc.stock.services.cancellation.domain.model.CancellationCheckbox) r5).text) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        r5 = br.com.xpinc.stock.services.cancellation.domain.model.CancellationCheckbox.IsEnabledMessage + 63;
        br.com.xpinc.stock.services.cancellation.domain.model.CancellationCheckbox.ColorUtils = r5 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        if ((r5 % 2) == 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        r5 = null;
        r5.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003b, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r4 == r5) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r4 == r5) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.cancellation.domain.model.CancellationCheckbox.ColorUtils
            int r1 = r1 + 67
            int r2 = r1 % 128
            br.com.xpinc.stock.services.cancellation.domain.model.CancellationCheckbox.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L16
            r1 = 59
            int r1 = r1 / r3
            if (r4 != r5) goto L19
            goto L18
        L16:
            if (r4 != r5) goto L19
        L18:
            return r2
        L19:
            boolean r1 = r5 instanceof br.com.xpinc.stock.services.cancellation.domain.model.CancellationCheckbox
            if (r1 == r2) goto L1e
            return r3
        L1e:
            br.com.xpinc.stock.services.cancellation.domain.model.CancellationCheckbox r5 = (br.com.xpinc.stock.services.cancellation.domain.model.CancellationCheckbox) r5
            java.lang.String r1 = r4.text
            java.lang.String r5 = r5.text
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L3b
            int r5 = br.com.xpinc.stock.services.cancellation.domain.model.CancellationCheckbox.IsEnabledMessage
            int r5 = r5 + 63
            int r1 = r5 % 128
            br.com.xpinc.stock.services.cancellation.domain.model.CancellationCheckbox.ColorUtils = r1
            int r5 = r5 % r0
            if (r5 == 0) goto L36
            return r3
        L36:
            r5 = 0
            r5.hashCode()
            throw r5
        L3b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.cancellation.domain.model.CancellationCheckbox.equals(java.lang.Object):boolean");
    }

    public final CancellationCheckbox copy(String text) {
        int i = 2 % 2;
        CancellationCheckbox cancellationCheckbox = new CancellationCheckbox(text);
        int i2 = IsEnabledMessage + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return cancellationCheckbox;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.text;
        if (i3 == 0) {
            int i4 = 85 / 0;
        }
        return str;
    }

    public static /* synthetic */ CancellationCheckbox copy$default(CancellationCheckbox cancellationCheckbox, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 61;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = cancellationCheckbox.text;
            int i6 = i3 + 33;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 4 % 3;
            }
        }
        return cancellationCheckbox.copy(str);
    }

    public CancellationCheckbox() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
