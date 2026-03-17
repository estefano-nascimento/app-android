package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lretrofit2/Response;", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/data/model/EnrollResponse;", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/EnrollResult;", "IsEnabledMessageCompanion", "(Lretrofit2/Response;)Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/EnrollResult;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class EnrollResultKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r1
      0x0027: PHI (r1v6 br.com.xpinc.login.tokenlegacy.registration.dinamo.data.model.EnrollResponse) = 
      (r1v5 br.com.xpinc.login.tokenlegacy.registration.dinamo.data.model.EnrollResponse)
      (r1v14 br.com.xpinc.login.tokenlegacy.registration.dinamo.data.model.EnrollResponse)
     binds: [B:8:0x0025, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.EnrollResult IsEnabledMessageCompanion(retrofit2.Response<br.com.xpinc.login.tokenlegacy.registration.dinamo.data.model.EnrollResponse> r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.EnrollResultKt.ColorUtils
            int r1 = r1 + 125
            int r2 = r1 % 128
            br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.EnrollResultKt.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            T r1 = r5.body
            br.com.xpinc.login.tokenlegacy.registration.dinamo.data.model.EnrollResponse r1 = (br.com.xpinc.login.tokenlegacy.registration.dinamo.data.model.EnrollResponse) r1
            r3 = 91
            int r3 = r3 / 0
            if (r1 == 0) goto L2d
            goto L27
        L1e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            T r1 = r5.body
            br.com.xpinc.login.tokenlegacy.registration.dinamo.data.model.EnrollResponse r1 = (br.com.xpinc.login.tokenlegacy.registration.dinamo.data.model.EnrollResponse) r1
            if (r1 == 0) goto L2d
        L27:
            java.lang.String r1 = r1.getOtpCode()
            if (r1 != 0) goto L37
        L2d:
            int r1 = br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.EnrollResultKt.IsEnabledMessageCompanion
            int r1 = r1 + 45
            int r3 = r1 % 128
            br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.EnrollResultKt.ColorUtils = r3
            int r1 = r1 % r0
            r1 = r2
        L37:
            T r5 = r5.body
            br.com.xpinc.login.tokenlegacy.registration.dinamo.data.model.EnrollResponse r5 = (br.com.xpinc.login.tokenlegacy.registration.dinamo.data.model.EnrollResponse) r5
            if (r5 == 0) goto L4e
            int r3 = br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.EnrollResultKt.IsEnabledMessageCompanion
            int r3 = r3 + 49
            int r4 = r3 % 128
            br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.EnrollResultKt.ColorUtils = r4
            int r3 = r3 % r0
            java.lang.String r5 = r5.getChannel()
            if (r5 != 0) goto L4d
            goto L4e
        L4d:
            r2 = r5
        L4e:
            br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.EnrollResult r5 = new br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.EnrollResult
            r5.<init>(r1, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.EnrollResultKt.IsEnabledMessageCompanion(retrofit2.Response):br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.EnrollResult");
    }
}
