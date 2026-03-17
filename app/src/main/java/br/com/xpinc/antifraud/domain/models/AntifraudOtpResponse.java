package br.com.xpinc.antifraud.domain.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudOtpResponse;", "", "", "otp", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/antifraud/domain/models/AntifraudOtpResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getOtp"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AntifraudOtpResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String otp;

    public AntifraudOtpResponse(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.otp = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.otp;
        StringBuilder sb = new StringBuilder("AntifraudOtpResponse(otp=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 8 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.otp.hashCode();
        int i4 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getOtp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 91;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.otp;
        int i5 = i2 + 31;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        r6 = null;
        r6.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        if ((r6 instanceof br.com.xpinc.antifraud.domain.models.AntifraudOtpResponse) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        r1 = r1 + 103;
        br.com.xpinc.antifraud.domain.models.AntifraudOtpResponse.ColorUtilsCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.otp, ((br.com.xpinc.antifraud.domain.models.AntifraudOtpResponse) r6).otp) != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        r6 = br.com.xpinc.antifraud.domain.models.AntifraudOtpResponse.IsEnabledMessageCompanion + 43;
        br.com.xpinc.antifraud.domain.models.AntifraudOtpResponse.ColorUtilsCompanion = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
    
        if ((r6 % 2) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004c, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r1 = r1 + 27;
        br.com.xpinc.antifraud.domain.models.AntifraudOtpResponse.ColorUtilsCompanion = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        if ((r1 % 2) != 0) goto L11;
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
            int r1 = br.com.xpinc.antifraud.domain.models.AntifraudOtpResponse.IsEnabledMessageCompanion
            int r2 = r1 + 29
            int r3 = r2 % 128
            br.com.xpinc.antifraud.domain.models.AntifraudOtpResponse.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L16
            r2 = 21
            int r2 = r2 / r4
            if (r5 != r6) goto L27
            goto L18
        L16:
            if (r5 != r6) goto L27
        L18:
            int r1 = r1 + 27
            int r6 = r1 % 128
            br.com.xpinc.antifraud.domain.models.AntifraudOtpResponse.ColorUtilsCompanion = r6
            int r1 = r1 % r0
            if (r1 != 0) goto L22
            return r3
        L22:
            r6 = 0
            r6.hashCode()
            throw r6
        L27:
            boolean r2 = r6 instanceof br.com.xpinc.antifraud.domain.models.AntifraudOtpResponse
            if (r2 != 0) goto L33
            int r1 = r1 + 103
            int r6 = r1 % 128
            br.com.xpinc.antifraud.domain.models.AntifraudOtpResponse.ColorUtilsCompanion = r6
            int r1 = r1 % r0
            return r4
        L33:
            br.com.xpinc.antifraud.domain.models.AntifraudOtpResponse r6 = (br.com.xpinc.antifraud.domain.models.AntifraudOtpResponse) r6
            java.lang.String r1 = r5.otp
            java.lang.String r6 = r6.otp
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L4c
            int r6 = br.com.xpinc.antifraud.domain.models.AntifraudOtpResponse.IsEnabledMessageCompanion
            int r6 = r6 + 43
            int r1 = r6 % 128
            br.com.xpinc.antifraud.domain.models.AntifraudOtpResponse.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L4b
            return r3
        L4b:
            return r4
        L4c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.antifraud.domain.models.AntifraudOtpResponse.equals(java.lang.Object):boolean");
    }

    public final AntifraudOtpResponse copy(String otp) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(otp, "");
        AntifraudOtpResponse antifraudOtpResponse = new AntifraudOtpResponse(otp);
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return antifraudOtpResponse;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 35;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.otp;
        int i4 = i2 + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ AntifraudOtpResponse copy$default(AntifraudOtpResponse antifraudOtpResponse, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 111;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i & 1;
        if (i3 % 2 == 0 ? i5 != 0 : i5 != 0) {
            str = antifraudOtpResponse.otp;
            int i6 = i4 + 19;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return antifraudOtpResponse.copy(str);
    }
}
