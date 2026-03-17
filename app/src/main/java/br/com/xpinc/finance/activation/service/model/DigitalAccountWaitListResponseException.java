package br.com.xpinc.finance.activation.service.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0010\u0010\bJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/activation/service/model/DigitalAccountWaitListResponseException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "code", "<init>", "(I)V", "component1", "()I", "copy", "(I)Lbr/com/xpinc/finance/activation/service/model/DigitalAccountWaitListResponseException;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getCode"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DigitalAccountWaitListResponseException extends Exception {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final int code;

    public DigitalAccountWaitListResponseException(int i) {
        StringBuilder sb = new StringBuilder("You shall not pass!! Unknown status code - ");
        sb.append(i);
        sb.append(" at DigitalAccountAdvertisementRepository");
        super(sb.toString());
        this.code = i;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        int i = 2 % 2;
        int i2 = this.code;
        StringBuilder sb = new StringBuilder("DigitalAccountWaitListResponseException(code=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 53;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 26 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 27;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            i = this.code;
            int i5 = 76 / 0;
        } else {
            i = this.code;
        }
        int i6 = i3 + 45;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final int getCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 61;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = this.code;
        int i5 = i2 + 55;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
    
        if ((r7 instanceof br.com.xpinc.finance.activation.service.model.DigitalAccountWaitListResponseException) != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
    
        r1 = r1 + 87;
        br.com.xpinc.finance.activation.service.model.DigitalAccountWaitListResponseException.ColorUtils = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        if (r6.code == ((br.com.xpinc.finance.activation.service.model.DigitalAccountWaitListResponseException) r7).code) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        r3 = r3 + 95;
        br.com.xpinc.finance.activation.service.model.DigitalAccountWaitListResponseException.ColorUtilsCompanion = r3 % 128;
        r3 = r3 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        return true;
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
            int r1 = br.com.xpinc.finance.activation.service.model.DigitalAccountWaitListResponseException.ColorUtilsCompanion
            int r2 = r1 + 125
            int r3 = r2 % 128
            br.com.xpinc.finance.activation.service.model.DigitalAccountWaitListResponseException.ColorUtils = r3
            int r2 = r2 % r0
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L15
            r2 = 4
            int r2 = r2 / r5
            if (r6 != r7) goto L1f
            goto L17
        L15:
            if (r6 != r7) goto L1f
        L17:
            int r3 = r3 + 95
            int r7 = r3 % 128
            br.com.xpinc.finance.activation.service.model.DigitalAccountWaitListResponseException.ColorUtilsCompanion = r7
            int r3 = r3 % r0
            return r4
        L1f:
            boolean r2 = r7 instanceof br.com.xpinc.finance.activation.service.model.DigitalAccountWaitListResponseException
            if (r2 != 0) goto L2b
            int r1 = r1 + 87
            int r7 = r1 % 128
            br.com.xpinc.finance.activation.service.model.DigitalAccountWaitListResponseException.ColorUtils = r7
            int r1 = r1 % r0
            return r5
        L2b:
            br.com.xpinc.finance.activation.service.model.DigitalAccountWaitListResponseException r7 = (br.com.xpinc.finance.activation.service.model.DigitalAccountWaitListResponseException) r7
            int r0 = r6.code
            int r7 = r7.code
            if (r0 == r7) goto L34
            return r5
        L34:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.activation.service.model.DigitalAccountWaitListResponseException.equals(java.lang.Object):boolean");
    }

    public final DigitalAccountWaitListResponseException copy(int code) {
        int i = 2 % 2;
        DigitalAccountWaitListResponseException digitalAccountWaitListResponseException = new DigitalAccountWaitListResponseException(code);
        int i2 = ColorUtilsCompanion + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return digitalAccountWaitListResponseException;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component1() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 39;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 != 0) {
            i = this.code;
            int i5 = 95 / 0;
        } else {
            i = this.code;
        }
        int i6 = i4 + 37;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public static /* synthetic */ DigitalAccountWaitListResponseException copy$default(DigitalAccountWaitListResponseException digitalAccountWaitListResponseException, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion;
        int i5 = i4 + 15;
        ColorUtils = i5 % 128;
        int i6 = i2 & 1;
        if (i5 % 2 == 0 ? i6 != 0 : i6 != 0) {
            i = digitalAccountWaitListResponseException.code;
            int i7 = i4 + 47;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
        }
        return digitalAccountWaitListResponseException.copy(i);
    }
}
