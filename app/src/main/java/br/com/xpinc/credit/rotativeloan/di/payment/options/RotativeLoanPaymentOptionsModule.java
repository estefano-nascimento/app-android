package br.com.xpinc.credit.rotativeloan.di.payment.options;

import android.content.Intent;
import android.net.Uri;
import androidx.view.ViewModel;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanPaymentOptionsMapper;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanPaymentOptionsMapperImpl;
import br.com.xpinc.credit.rotativeloan.data.repository.RotativeLoanPaymentOptionsRepositoryImpl;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanPaymentOptionsRepository;
import br.com.xpinc.credit.rotativeloan.presentation.payment.options.RotativeLoanPaymentOptionsActivity;
import br.com.xpinc.credit.rotativeloan.presentation.payment.options.RotativeLoanPaymentOptionsViewModel;
import br.com.xpinc.credit.rotativeloan.presentation.payment.options.analytics.RotativeLoanPaymentOptionsAnalytics;
import br.com.xpinc.credit.rotativeloan.presentation.payment.options.analytics.RotativeLoanPaymentOptionsAnalyticsImpl;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b!\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u000f\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/di/payment/options/RotativeLoanPaymentOptionsModule;", "", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/RotativeLoanPaymentOptionsViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/RotativeLoanPaymentOptionsViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanPaymentOptionsRepositoryImpl;", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanPaymentOptionsRepository;", "FlutterError", "(Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanPaymentOptionsRepositoryImpl;)Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanPaymentOptionsRepository;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentOptionsMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentOptionsMapper;", "IsEnabledMessage", "(Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentOptionsMapperImpl;)Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentOptionsMapper;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/analytics/RotativeLoanPaymentOptionsAnalyticsImpl;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/analytics/RotativeLoanPaymentOptionsAnalytics;", "(Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/analytics/RotativeLoanPaymentOptionsAnalyticsImpl;)Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/analytics/RotativeLoanPaymentOptionsAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class RotativeLoanPaymentOptionsModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    @ActivityScope
    public abstract RotativeLoanPaymentOptionsRepository FlutterError(RotativeLoanPaymentOptionsRepositoryImpl p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanPaymentOptionsMapper IsEnabledMessage(RotativeLoanPaymentOptionsMapperImpl p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanPaymentOptionsAnalytics IsEnabledMessage(RotativeLoanPaymentOptionsAnalyticsImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessageCompanion(RotativeLoanPaymentOptionsViewModel p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/di/payment/options/RotativeLoanPaymentOptionsModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/RotativeLoanPaymentOptionsActivity;", "p0", "", "IsEnabledMessage", "(Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/RotativeLoanPaymentOptionsActivity;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @RotativeLoanPaymentOptionsQualifier
        public final String IsEnabledMessage(RotativeLoanPaymentOptionsActivity p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = p0.getIntent();
            if (intent != null) {
                int i2 = ColorUtilsCompanion + 107;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Uri data = intent.getData();
                if (data != null) {
                    int i4 = IsEnabledMessage + 105;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    String queryParameter = data.getQueryParameter("id");
                    if (queryParameter != null) {
                        return queryParameter;
                    }
                }
            }
            int i6 = IsEnabledMessage + 113;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return "";
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @RotativeLoanPaymentOptionsQualifier
    public static final String IsEnabledMessageCompanion(RotativeLoanPaymentOptionsActivity rotativeLoanPaymentOptionsActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = INSTANCE.IsEnabledMessage(rotativeLoanPaymentOptionsActivity);
        int i4 = IsEnabledMessageCompanion + 41;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessage;
    }

    static {
        int i = ColorUtils + 55;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            int i2 = 70 / 0;
        }
    }
}
