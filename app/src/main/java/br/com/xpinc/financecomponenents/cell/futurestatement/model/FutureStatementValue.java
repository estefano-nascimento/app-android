package br.com.xpinc.financecomponenents.cell.futurestatement.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;", "", "", "date", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/financecomponenents/cell/futurestatement/model/FutureStatementValue;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDate", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FutureStatementValue {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final String date;
    private final String value;

    public FutureStatementValue(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.date = str;
        this.value = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.date;
        String str2 = this.value;
        StringBuilder sb = new StringBuilder("FutureStatementValue(date=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        FlutterError = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (this.date.hashCode() % 114) >>> this.value.hashCode() : (this.date.hashCode() * 31) + this.value.hashCode();
        int i3 = ColorUtilsCompanion + 31;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 115;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 121;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.date;
        int i4 = i3 + 83;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.financecomponenents.cell.futurestatement.model.FutureStatementValue) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r1 = r1 + 61;
        br.com.xpinc.financecomponenents.cell.futurestatement.model.FutureStatementValue.FlutterError = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xpinc.financecomponenents.cell.futurestatement.model.FutureStatementValue) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.date, r6.date) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.value, r6.value) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        r6 = br.com.xpinc.financecomponenents.cell.futurestatement.model.FutureStatementValue.FlutterError + 21;
        br.com.xpinc.financecomponenents.cell.futurestatement.model.FutureStatementValue.ColorUtilsCompanion = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if ((r6 % 2) == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financecomponenents.cell.futurestatement.model.FutureStatementValue.ColorUtilsCompanion
            int r2 = r1 + 23
            int r3 = r2 % 128
            br.com.xpinc.financecomponenents.cell.futurestatement.model.FutureStatementValue.FlutterError = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L16
            r2 = 94
            int r2 = r2 / r4
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r2 = r6 instanceof br.com.xpinc.financecomponenents.cell.futurestatement.model.FutureStatementValue
            if (r2 != 0) goto L25
            int r1 = r1 + 61
            int r6 = r1 % 128
            br.com.xpinc.financecomponenents.cell.futurestatement.model.FutureStatementValue.FlutterError = r6
            int r1 = r1 % r0
            return r4
        L25:
            br.com.xpinc.financecomponenents.cell.futurestatement.model.FutureStatementValue r6 = (br.com.xpinc.financecomponenents.cell.futurestatement.model.FutureStatementValue) r6
            java.lang.String r1 = r5.date
            java.lang.String r2 = r6.date
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L32
            return r4
        L32:
            java.lang.String r1 = r5.value
            java.lang.String r6 = r6.value
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L49
            int r6 = br.com.xpinc.financecomponenents.cell.futurestatement.model.FutureStatementValue.FlutterError
            int r6 = r6 + 21
            int r1 = r6 % 128
            br.com.xpinc.financecomponenents.cell.futurestatement.model.FutureStatementValue.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L48
            return r3
        L48:
            return r4
        L49:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.cell.futurestatement.model.FutureStatementValue.equals(java.lang.Object):boolean");
    }

    public final FutureStatementValue copy(String date, String value) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(date, "");
        Intrinsics.checkNotNullParameter(value, "");
        FutureStatementValue futureStatementValue = new FutureStatementValue(date, value);
        int i2 = FlutterError + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return futureStatementValue;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.value;
        if (i3 == 0) {
            int i4 = 75 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 105;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.date;
        int i5 = i2 + 47;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ FutureStatementValue copy$default(FutureStatementValue futureStatementValue, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 1;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str = futureStatementValue.date;
            int i6 = i4 + 89;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 2) != 0) {
            int i8 = i4 + 55;
            FlutterError = i8 % 128;
            if (i8 % 2 == 0) {
                String str3 = futureStatementValue.value;
                throw null;
            }
            str2 = futureStatementValue.value;
        }
        return futureStatementValue.copy(str, str2);
    }
}
