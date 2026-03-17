package br.com.xpinc.login.tokenlegacy.registration.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "", "FlutterError", "(I)Ljava/lang/Throwable;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class RegistrationExceptionsKt {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0034, code lost:
    
        if (br.com.xpinc.login.tokenlegacy.core.library.retrofit.StatusCodeHandlerKt.IsEnabledMessageCompanion(r3) == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
    
        return new br.com.xpinc.login.tokenlegacy.registration.model.InternalSeverException(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:?, code lost:
    
        return new br.com.xpinc.login.tokenlegacy.registration.model.NotFoundException(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0016, code lost:
    
        if (br.com.xpinc.login.tokenlegacy.core.library.retrofit.StatusCodeHandlerKt.FlutterError(r3) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
    
        if (br.com.xpinc.login.tokenlegacy.core.library.retrofit.StatusCodeHandlerKt.FlutterError(r3) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        r1 = new br.com.xpinc.login.tokenlegacy.registration.model.BadRequestException(r3);
        r3 = br.com.xpinc.login.tokenlegacy.registration.model.RegistrationExceptionsKt.IsEnabledMessageCompanion + 83;
        br.com.xpinc.login.tokenlegacy.registration.model.RegistrationExceptionsKt.IsEnabledMessage = r3 % 128;
        r3 = r3 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Throwable FlutterError(int r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.login.tokenlegacy.registration.model.RegistrationExceptionsKt.IsEnabledMessageCompanion
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.login.tokenlegacy.registration.model.RegistrationExceptionsKt.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L19
            boolean r1 = br.com.xpinc.login.tokenlegacy.core.library.retrofit.StatusCodeHandlerKt.FlutterError(r3)
            r2 = 8
            int r2 = r2 / 0
            if (r1 == 0) goto L30
            goto L1f
        L19:
            boolean r1 = br.com.xpinc.login.tokenlegacy.core.library.retrofit.StatusCodeHandlerKt.FlutterError(r3)
            if (r1 == 0) goto L30
        L1f:
            br.com.xpinc.login.tokenlegacy.registration.model.BadRequestException r1 = new br.com.xpinc.login.tokenlegacy.registration.model.BadRequestException
            r1.<init>(r3)
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            int r3 = br.com.xpinc.login.tokenlegacy.registration.model.RegistrationExceptionsKt.IsEnabledMessageCompanion
            int r3 = r3 + 83
            int r2 = r3 % 128
            br.com.xpinc.login.tokenlegacy.registration.model.RegistrationExceptionsKt.IsEnabledMessage = r2
            int r3 = r3 % r0
            goto L47
        L30:
            boolean r0 = br.com.xpinc.login.tokenlegacy.core.library.retrofit.StatusCodeHandlerKt.IsEnabledMessageCompanion(r3)
            if (r0 == 0) goto L3f
            br.com.xpinc.login.tokenlegacy.registration.model.NotFoundException r0 = new br.com.xpinc.login.tokenlegacy.registration.model.NotFoundException
            r0.<init>(r3)
            r1 = r0
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            goto L47
        L3f:
            br.com.xpinc.login.tokenlegacy.registration.model.InternalSeverException r0 = new br.com.xpinc.login.tokenlegacy.registration.model.InternalSeverException
            r0.<init>(r3)
            r1 = r0
            java.lang.Throwable r1 = (java.lang.Throwable) r1
        L47:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.login.tokenlegacy.registration.model.RegistrationExceptionsKt.FlutterError(int):java.lang.Throwable");
    }
}
