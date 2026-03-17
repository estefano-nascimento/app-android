package br.com.xpinc.financecomponenents.otp;

import br.com.xpinc.login.tokenlegacy.visualization.domain.model.CustomerOtp;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\f\u0012\b\u0012\u0006*\u00020\b0\b0\u0004H\u0016¢\u0006\u0004\b\t\u0010\u0007"}, d2 = {"Lbr/com/xpinc/financecomponenents/otp/OtpProviderMockImpl;", "Lbr/com/xpinc/financecomponenents/otp/OtpProvider;", "<init>", "()V", "Lio/reactivex/Single;", "", "ColorUtils", "()Lio/reactivex/Single;", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/model/CustomerOtp;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OtpProviderMockImpl implements OtpProvider {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/otp/OtpProviderMockImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Inject
    public OtpProviderMockImpl() {
    }

    @Override // br.com.xpinc.financecomponenents.otp.OtpProvider
    public final Single<String> ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Single<String> singleJust = Single.just("123456");
            Intrinsics.checkNotNullExpressionValue(singleJust, "");
            return singleJust;
        }
        Single<String> singleJust2 = Single.just("123456");
        Intrinsics.checkNotNullExpressionValue(singleJust2, "");
        int i3 = 19 / 0;
        return singleJust2;
    }

    @Override // br.com.xpinc.financecomponenents.otp.OtpProvider
    public final Single<CustomerOtp> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Single<CustomerOtp> singleJust = Single.just(new CustomerOtp("123456", Random.INSTANCE.nextLong(29L)));
        Intrinsics.checkNotNullExpressionValue(singleJust, "");
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return singleJust;
        }
        throw null;
    }

    static {
        int i = ColorUtils + 107;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
