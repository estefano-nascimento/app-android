package br.com.xpinc.mobile.facialbiometrics.signup.domain.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/domain/models/V2RecognitionDetailException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "throwable", "<init>", "(Ljava/lang/Throwable;)V", "component1", "()Ljava/lang/Throwable;", "copy", "(Ljava/lang/Throwable;)Lbr/com/xpinc/mobile/facialbiometrics/signup/domain/models/V2RecognitionDetailException;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Throwable;", "getThrowable"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class V2RecognitionDetailException extends Exception {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Throwable throwable;

    public V2RecognitionDetailException(Throwable th) {
        this.throwable = th;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ V2RecognitionDetailException(Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 125;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 == 0) {
                int i4 = 33 / 0;
            }
            int i5 = i3 + 53;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            th = null;
        }
        this(th);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        int i = 2 % 2;
        Throwable th = this.throwable;
        StringBuilder sb = new StringBuilder("V2RecognitionDetailException(throwable=");
        sb.append(th);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if ((r1 % 2) == 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
    
        return r2.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r2 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r2 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r1 = r1 + 49;
        br.com.xpinc.mobile.facialbiometrics.signup.domain.models.V2RecognitionDetailException.IsEnabledMessage = r1 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.facialbiometrics.signup.domain.models.V2RecognitionDetailException.IsEnabledMessageCompanion
            int r2 = r1 + 61
            int r3 = r2 % 128
            br.com.xpinc.mobile.facialbiometrics.signup.domain.models.V2RecognitionDetailException.IsEnabledMessage = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 == 0) goto L17
            java.lang.Throwable r2 = r5.throwable
            r4 = 69
            int r4 = r4 / r3
            if (r2 != 0) goto L26
            goto L1b
        L17:
            java.lang.Throwable r2 = r5.throwable
            if (r2 != 0) goto L26
        L1b:
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xpinc.mobile.facialbiometrics.signup.domain.models.V2RecognitionDetailException.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L2a
            r3 = 1
            goto L2a
        L26:
            int r3 = r2.hashCode()
        L2a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.facialbiometrics.signup.domain.models.V2RecognitionDetailException.hashCode():int");
    }

    public final Throwable getThrowable() {
        Throwable th;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            th = this.throwable;
            int i4 = 14 / 0;
        } else {
            th = this.throwable;
        }
        int i5 = i3 + 91;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 16 / 0;
        }
        return th;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r6 instanceof br.com.xpinc.mobile.facialbiometrics.signup.domain.models.V2RecognitionDetailException) != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        r1 = r1 + 33;
        br.com.xpinc.mobile.facialbiometrics.signup.domain.models.V2RecognitionDetailException.IsEnabledMessageCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.throwable, ((br.com.xpinc.mobile.facialbiometrics.signup.domain.models.V2RecognitionDetailException) r6).throwable) != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
    
        r6 = br.com.xpinc.mobile.facialbiometrics.signup.domain.models.V2RecognitionDetailException.IsEnabledMessage + 35;
        r1 = r6 % 128;
        br.com.xpinc.mobile.facialbiometrics.signup.domain.models.V2RecognitionDetailException.IsEnabledMessageCompanion = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
    
        if ((r6 % 2) != 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        r1 = r1 + 75;
        br.com.xpinc.mobile.facialbiometrics.signup.domain.models.V2RecognitionDetailException.IsEnabledMessage = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004c, code lost:
    
        if ((r1 % 2) == 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004e, code lost:
    
        r6 = 46 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r1 = r1 + 39;
        br.com.xpinc.mobile.facialbiometrics.signup.domain.models.V2RecognitionDetailException.IsEnabledMessageCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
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
            int r1 = br.com.xpinc.mobile.facialbiometrics.signup.domain.models.V2RecognitionDetailException.IsEnabledMessage
            int r2 = r1 + 83
            int r3 = r2 % 128
            br.com.xpinc.mobile.facialbiometrics.signup.domain.models.V2RecognitionDetailException.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L16
            r2 = 35
            int r2 = r2 / r4
            if (r5 != r6) goto L20
            goto L18
        L16:
            if (r5 != r6) goto L20
        L18:
            int r1 = r1 + 39
            int r6 = r1 % 128
            br.com.xpinc.mobile.facialbiometrics.signup.domain.models.V2RecognitionDetailException.IsEnabledMessageCompanion = r6
            int r1 = r1 % r0
            return r3
        L20:
            boolean r2 = r6 instanceof br.com.xpinc.mobile.facialbiometrics.signup.domain.models.V2RecognitionDetailException
            if (r2 != 0) goto L2c
            int r1 = r1 + 33
            int r6 = r1 % 128
            br.com.xpinc.mobile.facialbiometrics.signup.domain.models.V2RecognitionDetailException.IsEnabledMessageCompanion = r6
            int r1 = r1 % r0
            return r4
        L2c:
            br.com.xpinc.mobile.facialbiometrics.signup.domain.models.V2RecognitionDetailException r6 = (br.com.xpinc.mobile.facialbiometrics.signup.domain.models.V2RecognitionDetailException) r6
            java.lang.Throwable r1 = r5.throwable
            java.lang.Throwable r6 = r6.throwable
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L51
            int r6 = br.com.xpinc.mobile.facialbiometrics.signup.domain.models.V2RecognitionDetailException.IsEnabledMessage
            int r6 = r6 + 35
            int r1 = r6 % 128
            br.com.xpinc.mobile.facialbiometrics.signup.domain.models.V2RecognitionDetailException.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L44
            goto L45
        L44:
            r3 = r4
        L45:
            int r1 = r1 + 75
            int r6 = r1 % 128
            br.com.xpinc.mobile.facialbiometrics.signup.domain.models.V2RecognitionDetailException.IsEnabledMessage = r6
            int r1 = r1 % r0
            if (r1 == 0) goto L51
            r6 = 46
            int r6 = r6 / r4
        L51:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.facialbiometrics.signup.domain.models.V2RecognitionDetailException.equals(java.lang.Object):boolean");
    }

    public final V2RecognitionDetailException copy(Throwable throwable) {
        int i = 2 % 2;
        V2RecognitionDetailException v2RecognitionDetailException = new V2RecognitionDetailException(throwable);
        int i2 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return v2RecognitionDetailException;
    }

    public final Throwable component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Throwable th = this.throwable;
        int i4 = i3 + 13;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return th;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ V2RecognitionDetailException copy$default(V2RecognitionDetailException v2RecognitionDetailException, Throwable th, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i3 % 128;
        int i4 = i & 1;
        if (i3 % 2 == 0 ? i4 != 0 : i4 != 0) {
            th = v2RecognitionDetailException.throwable;
        }
        V2RecognitionDetailException v2RecognitionDetailExceptionCopy = v2RecognitionDetailException.copy(th);
        int i5 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return v2RecognitionDetailExceptionCopy;
        }
        throw null;
    }

    public V2RecognitionDetailException() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
