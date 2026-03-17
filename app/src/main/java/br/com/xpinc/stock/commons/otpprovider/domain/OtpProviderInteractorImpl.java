package br.com.xpinc.stock.commons.otpprovider.domain;

import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import br.com.xpinc.login.tokenlegacy.visualization.domain.model.CustomerOtp;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import io.reactivex.SingleSource;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/commons/otpprovider/domain/OtpProviderInteractorImpl;", "Lbr/com/xpinc/stock/commons/otpprovider/domain/OtpProviderInteractor;", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;", "p0", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p1", "<init>", "(Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "", "Lio/reactivex/Single;", "", "FlutterError", "(J)Lio/reactivex/Single;", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OtpProviderInteractorImpl implements OtpProviderInteractor {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CustomerCache IsEnabledMessage;
    private final OtpGenerator FlutterError;

    @Inject
    public OtpProviderInteractorImpl(OtpGenerator otpGenerator, CustomerCache customerCache) {
        Intrinsics.checkNotNullParameter(otpGenerator, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.FlutterError = otpGenerator;
        this.IsEnabledMessage = customerCache;
    }

    private static final SingleSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x002b  */
    @Override // br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.reactivex.Single<java.lang.String> FlutterError(long r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator r1 = r6.FlutterError
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r2 = r6.IsEnabledMessage
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r2 = r2.ColorUtils()
            java.lang.String r3 = ""
            if (r2 == 0) goto L2b
            int r4 = br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractorImpl.ColorUtilsCompanion
            int r4 = r4 + 71
            int r5 = r4 % 128
            br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractorImpl.IsEnabledMessageCompanion = r5
            int r4 = r4 % r0
            if (r4 == 0) goto L25
            java.lang.String r2 = r2.getAccount()
            r4 = 99
            int r4 = r4 / 0
            if (r2 != 0) goto L35
            goto L2b
        L25:
            java.lang.String r2 = r2.getAccount()
            if (r2 != 0) goto L35
        L2b:
            int r2 = br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractorImpl.IsEnabledMessageCompanion
            int r2 = r2 + 59
            int r4 = r2 % 128
            br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractorImpl.ColorUtilsCompanion = r4
            int r2 = r2 % r0
            r2 = r3
        L35:
            io.reactivex.Single r0 = br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator.DefaultImpls.ColorUtils(r1, r2)
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.SECONDS
            io.reactivex.Single r7 = r0.delay(r7, r1)
            br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractorImpl$$ExternalSyntheticLambda1 r8 = new br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractorImpl$$ExternalSyntheticLambda1
            br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractorImpl$$ExternalSyntheticLambda0 r0 = new br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractorImpl$$ExternalSyntheticLambda0
            r0.<init>()
            r8.<init>()
            io.reactivex.Single r7 = r7.flatMap(r8)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r3)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractorImpl.FlutterError(long):io.reactivex.Single");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final io.reactivex.SingleSource FlutterError(br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractorImpl r6, br.com.xpinc.login.tokenlegacy.visualization.domain.model.CustomerOtp r7) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractorImpl.ColorUtilsCompanion
            int r1 = r1 + 13
            int r2 = r1 % 128
            br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractorImpl.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 30
            java.lang.String r4 = ""
            if (r1 == 0) goto L24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r4)
            long r4 = r7.getExpirationTime()
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            r2 = 6
            int r2 = r2 / 0
            if (r1 != 0) goto L3e
            goto L32
        L24:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r4)
            long r4 = r7.getExpirationTime()
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 != 0) goto L3e
        L32:
            java.lang.String r6 = r7.getOtp()
            io.reactivex.Single r6 = io.reactivex.Single.just(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            goto L46
        L3e:
            long r1 = r7.getExpirationTime()
            io.reactivex.Single r6 = r6.FlutterError(r1)
        L46:
            io.reactivex.SingleSource r6 = (io.reactivex.SingleSource) r6
            int r7 = br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractorImpl.ColorUtilsCompanion
            int r7 = r7 + 107
            int r1 = r7 % 128
            br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractorImpl.IsEnabledMessageCompanion = r1
            int r7 = r7 % r0
            if (r7 == 0) goto L57
            r7 = 78
            int r7 = r7 / 0
        L57:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractorImpl.FlutterError(br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractorImpl, br.com.xpinc.login.tokenlegacy.visualization.domain.model.CustomerOtp):io.reactivex.SingleSource");
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtils = ColorUtils(function1, obj);
        int i4 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceColorUtils;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(OtpProviderInteractorImpl otpProviderInteractorImpl, CustomerOtp customerOtp) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(otpProviderInteractorImpl, customerOtp);
        if (i3 == 0) {
            int i4 = 83 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return singleSourceFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
