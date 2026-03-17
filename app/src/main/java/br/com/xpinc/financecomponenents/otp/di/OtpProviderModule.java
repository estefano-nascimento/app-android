package br.com.xpinc.financecomponenents.otp.di;

import android.content.SharedPreferences;
import br.com.xpinc.financecomponenents.otp.CoroutineOtpStopwatchImpl;
import br.com.xpinc.financecomponenents.otp.ICoroutineOtpStopWatch;
import br.com.xpinc.financecomponenents.otp.IRxOtpStopWatch;
import br.com.xpinc.financecomponenents.otp.OtpProvider;
import br.com.xpinc.financecomponenents.otp.OtpProviderImpl;
import br.com.xpinc.financecomponenents.otp.OtpProviderMockImpl;
import br.com.xpinc.financecomponenents.otp.RxOtpStopwatchImpl;
import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import br.com.xpinc.mobile.commons.environment.EnvironmentType;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u000f\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0015"}, d2 = {"Lbr/com/xpinc/financecomponenents/otp/di/OtpProviderModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "p0", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;", "p1", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p2", "Landroid/content/SharedPreferences;", "p3", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p4", "Lbr/com/xpinc/financecomponenents/otp/OtpProvider;", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Landroid/content/SharedPreferences;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)Lbr/com/xpinc/financecomponenents/otp/OtpProvider;", "Lbr/com/xpinc/financecomponenents/otp/IRxOtpStopWatch;", "IsEnabledMessage", "(Lbr/com/xpinc/financecomponenents/otp/OtpProvider;)Lbr/com/xpinc/financecomponenents/otp/IRxOtpStopWatch;", "Lbr/com/xpinc/financecomponenents/otp/ICoroutineOtpStopWatch;", "(Lbr/com/xpinc/financecomponenents/otp/OtpProvider;)Lbr/com/xpinc/financecomponenents/otp/ICoroutineOtpStopWatch;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class OtpProviderModule {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    @Provides
    public final OtpProvider ColorUtilsCompanion(SelectedEnvironment p0, OtpGenerator p1, CustomerCache p2, SharedPreferences p3, IReporter p4) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        Intrinsics.checkNotNullParameter(p4, "");
        int i4 = WhenMappings.$EnumSwitchMapping$0[p0.IsEnabledMessageCompanion().ToggleMessage().ordinal()];
        if (i4 == 1 || i4 == 2 || i4 == 3) {
            return new OtpProviderImpl(p1, p2, p3, p4);
        }
        OtpProviderMockImpl otpProviderMockImpl = new OtpProviderMockImpl();
        int i5 = FlutterError + 93;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return otpProviderMockImpl;
    }

    @Provides
    public final IRxOtpStopWatch IsEnabledMessage(OtpProvider p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RxOtpStopwatchImpl rxOtpStopwatchImpl = new RxOtpStopwatchImpl(p0);
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return rxOtpStopwatchImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    public final ICoroutineOtpStopWatch ColorUtilsCompanion(OtpProvider p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        CoroutineOtpStopwatchImpl coroutineOtpStopwatchImpl = new CoroutineOtpStopwatchImpl(p0);
        int i2 = FlutterError + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return coroutineOtpStopwatchImpl;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[EnvironmentType.values().length];
            try {
                iArr[EnvironmentType.IsEnabledMessage.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnvironmentType.ColorUtilsCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnvironmentType.ColorUtils.ordinal()] = 3;
                int i = IsEnabledMessage + 95;
                FlutterError = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = IsEnabledMessage + 33;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 40 / 0;
            }
        }
    }
}
