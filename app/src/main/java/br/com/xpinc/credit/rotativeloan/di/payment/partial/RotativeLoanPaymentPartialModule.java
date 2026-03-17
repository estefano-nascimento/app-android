package br.com.xpinc.credit.rotativeloan.di.payment.partial;

import androidx.view.ViewModel;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanPaymentPartialMapper;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanPaymentPartialMapperImpl;
import br.com.xpinc.credit.rotativeloan.data.repository.RotativeLoanPaymentPartialRepositoryImpl;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanPaymentPartialRepository;
import br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialActivity;
import br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialViewModel;
import br.com.xpinc.credit.rotativeloan.presentation.payment.partial.analytics.RotativeLoanPaymentPartialAnalytics;
import br.com.xpinc.credit.rotativeloan.presentation.payment.partial.analytics.RotativeLoanPaymentPartialAnalyticsImpl;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/di/payment/partial/RotativeLoanPaymentPartialModule;", "", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/RotativeLoanPaymentPartialViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessage", "(Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/RotativeLoanPaymentPartialViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanPaymentPartialRepositoryImpl;", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanPaymentPartialRepository;", "(Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanPaymentPartialRepositoryImpl;)Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanPaymentPartialRepository;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentPartialMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentPartialMapper;", "FlutterError", "(Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentPartialMapperImpl;)Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentPartialMapper;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/analytics/RotativeLoanPaymentPartialAnalyticsImpl;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/analytics/RotativeLoanPaymentPartialAnalytics;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/analytics/RotativeLoanPaymentPartialAnalyticsImpl;)Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/analytics/RotativeLoanPaymentPartialAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class RotativeLoanPaymentPartialModule {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    @ActivityScope
    public abstract RotativeLoanPaymentPartialMapper FlutterError(RotativeLoanPaymentPartialMapperImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessage(RotativeLoanPaymentPartialViewModel p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanPaymentPartialRepository IsEnabledMessage(RotativeLoanPaymentPartialRepositoryImpl p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanPaymentPartialAnalytics IsEnabledMessageCompanion(RotativeLoanPaymentPartialAnalyticsImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/di/payment/partial/RotativeLoanPaymentPartialModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/RotativeLoanPaymentPartialActivity;", "p0", "", "ColorUtils", "(Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/RotativeLoanPaymentPartialActivity;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r5
          0x0027: PHI (r5v2 android.content.Intent) = (r5v1 android.content.Intent), (r5v9 android.content.Intent) binds: [B:8:0x0025, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
        @dagger.Provides
        @kotlin.jvm.JvmStatic
        @br.com.xpinc.credit.rotativeloan.di.payment.partial.RotativeLoanPaymentPartialQualifier
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.String ColorUtils(br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialActivity r5) {
            /*
                r4 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.credit.rotativeloan.di.payment.partial.RotativeLoanPaymentPartialModule.Companion.IsEnabledMessageCompanion
                int r1 = r1 + 89
                int r2 = r1 % 128
                br.com.xpinc.credit.rotativeloan.di.payment.partial.RotativeLoanPaymentPartialModule.Companion.ColorUtilsCompanion = r2
                int r1 = r1 % r0
                java.lang.String r2 = ""
                if (r1 != 0) goto L1e
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
                android.content.Intent r5 = r5.getIntent()
                r1 = 50
                int r1 = r1 / 0
                if (r5 == 0) goto L48
                goto L27
            L1e:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
                android.content.Intent r5 = r5.getIntent()
                if (r5 == 0) goto L48
            L27:
                android.net.Uri r5 = r5.getData()
                if (r5 == 0) goto L48
                int r1 = br.com.xpinc.credit.rotativeloan.di.payment.partial.RotativeLoanPaymentPartialModule.Companion.ColorUtilsCompanion
                int r1 = r1 + 97
                int r3 = r1 % 128
                br.com.xpinc.credit.rotativeloan.di.payment.partial.RotativeLoanPaymentPartialModule.Companion.IsEnabledMessageCompanion = r3
                int r1 = r1 % r0
                java.lang.String r3 = "id"
                if (r1 != 0) goto L43
                java.lang.String r5 = r5.getQueryParameter(r3)
                if (r5 != 0) goto L41
                goto L48
            L41:
                r2 = r5
                goto L51
            L43:
                r5.getQueryParameter(r3)
                r5 = 0
                throw r5
            L48:
                int r5 = br.com.xpinc.credit.rotativeloan.di.payment.partial.RotativeLoanPaymentPartialModule.Companion.IsEnabledMessageCompanion
                int r5 = r5 + 111
                int r1 = r5 % 128
                br.com.xpinc.credit.rotativeloan.di.payment.partial.RotativeLoanPaymentPartialModule.Companion.ColorUtilsCompanion = r1
                int r5 = r5 % r0
            L51:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.di.payment.partial.RotativeLoanPaymentPartialModule.Companion.ColorUtils(br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialActivity):java.lang.String");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @RotativeLoanPaymentPartialQualifier
    public static final String IsEnabledMessage(RotativeLoanPaymentPartialActivity rotativeLoanPaymentPartialActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            INSTANCE.ColorUtils(rotativeLoanPaymentPartialActivity);
            throw null;
        }
        String strColorUtils = INSTANCE.ColorUtils(rotativeLoanPaymentPartialActivity);
        int i3 = IsEnabledMessage + 5;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return strColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = FlutterError + 35;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
