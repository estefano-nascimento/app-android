package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/exceptions/UnknownBiometryException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "message", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/exceptions/UnknownBiometryException;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UnknownBiometryException extends Exception {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String message;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ UnknownBiometryException(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 23;
            ColorUtilsCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            str = null;
        }
        this(str);
    }

    public UnknownBiometryException(String str) {
        this.message = str;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        int i = 2 % 2;
        String str = this.message;
        StringBuilder sb = new StringBuilder("UnknownBiometryException(message=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.message;
        if (str == null) {
            int i5 = i3 + 101;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }
        int iHashCode = str.hashCode();
        int i7 = ColorUtilsCompanion + 67;
        ColorUtils = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 3 / 2;
        }
        return iHashCode;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.message;
        int i4 = i3 + 7;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.exceptions.UnknownBiometryException) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r2 = r2 + 107;
        br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.exceptions.UnknownBiometryException.ColorUtils = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.message, ((br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.exceptions.UnknownBiometryException) r6).message) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        r6 = br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.exceptions.UnknownBiometryException.ColorUtilsCompanion + 63;
        br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.exceptions.UnknownBiometryException.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        r6 = br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.exceptions.UnknownBiometryException.ColorUtils + 105;
        br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.exceptions.UnknownBiometryException.ColorUtilsCompanion = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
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
            int r1 = br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.exceptions.UnknownBiometryException.ColorUtils
            int r1 = r1 + 79
            int r2 = r1 % 128
            br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.exceptions.UnknownBiometryException.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L16
            r1 = 8
            int r1 = r1 / r4
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.exceptions.UnknownBiometryException
            if (r1 != 0) goto L25
            int r2 = r2 + 107
            int r6 = r2 % 128
            br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.exceptions.UnknownBiometryException.ColorUtils = r6
            int r2 = r2 % r0
            return r4
        L25:
            br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.exceptions.UnknownBiometryException r6 = (br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.exceptions.UnknownBiometryException) r6
            java.lang.String r1 = r5.message
            java.lang.String r6 = r6.message
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L3b
            int r6 = br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.exceptions.UnknownBiometryException.ColorUtilsCompanion
            int r6 = r6 + 63
            int r1 = r6 % 128
            br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.exceptions.UnknownBiometryException.ColorUtils = r1
            int r6 = r6 % r0
            return r4
        L3b:
            int r6 = br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.exceptions.UnknownBiometryException.ColorUtils
            int r6 = r6 + 105
            int r1 = r6 % 128
            br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.exceptions.UnknownBiometryException.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.exceptions.UnknownBiometryException.equals(java.lang.Object):boolean");
    }

    public final UnknownBiometryException copy(String message) {
        int i = 2 % 2;
        UnknownBiometryException unknownBiometryException = new UnknownBiometryException(message);
        int i2 = ColorUtilsCompanion + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 20 / 0;
        }
        return unknownBiometryException;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.message;
        int i5 = i3 + 11;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ UnknownBiometryException copy$default(UnknownBiometryException unknownBiometryException, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils;
            int i4 = i3 + 85;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            String str2 = unknownBiometryException.message;
            int i6 = i3 + 51;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 4 % 4;
            }
            str = str2;
        }
        return unknownBiometryException.copy(str);
    }

    public UnknownBiometryException() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
