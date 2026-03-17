package br.com.xpinc.riskgenius.authorize.data.mock;

import br.com.xpinc.riskgenius.authorize.data.AuthorizeRepository;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u000b\u001a\u00020\n2\u001d\u0010\t\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u000b\u0012\t\u0018\u00010\u0006¢\u0006\u0002\b\u00070\u0004j\u0002`\bH\u0016¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/riskgenius/authorize/data/mock/AuthorizeDecoration;", "Lbr/com/xpinc/riskgenius/authorize/data/AuthorizeRepository;", "<init>", "()V", "", "", "", "Lkotlin/jvm/JvmSuppressWildcards;", "Lbr/com/xpinc/riskgenius/authorize/domain/model/exceptions/AuthorizeRequestBody;", "p0", "Lio/reactivex/Completable;", "IsEnabledMessage", "(Ljava/util/Map;)Lio/reactivex/Completable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AuthorizeDecoration implements AuthorizeRepository {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    @Override // br.com.xpinc.riskgenius.authorize.data.AuthorizeRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.reactivex.Completable IsEnabledMessage(java.util.Map<java.lang.String, java.lang.Object> r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.riskgenius.authorize.data.mock.AuthorizeDecoration.ColorUtils
            int r1 = r1 + 123
            int r2 = r1 % 128
            br.com.xpinc.riskgenius.authorize.data.mock.AuthorizeDecoration.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            boolean r4 = r4.isEmpty()
            r4 = r4 ^ 1
            if (r4 == 0) goto L2f
            goto L27
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            boolean r4 = r4.isEmpty()
            r4 = r4 ^ 1
            if (r4 == 0) goto L2f
        L27:
            io.reactivex.Completable r4 = io.reactivex.Completable.complete()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            goto L3f
        L2f:
            br.com.xpinc.riskgenius.authorize.domain.model.exceptions.RiskGeniusOfflineException r4 = new br.com.xpinc.riskgenius.authorize.domain.model.exceptions.RiskGeniusOfflineException
            r1 = 500(0x1f4, float:7.0E-43)
            r4.<init>(r1)
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            io.reactivex.Completable r4 = io.reactivex.Completable.error(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
        L3f:
            int r1 = br.com.xpinc.riskgenius.authorize.data.mock.AuthorizeDecoration.ColorUtils
            int r1 = r1 + 119
            int r2 = r1 % 128
            br.com.xpinc.riskgenius.authorize.data.mock.AuthorizeDecoration.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L4e
            r0 = 53
            int r0 = r0 / 0
        L4e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.riskgenius.authorize.data.mock.AuthorizeDecoration.IsEnabledMessage(java.util.Map):io.reactivex.Completable");
    }
}
