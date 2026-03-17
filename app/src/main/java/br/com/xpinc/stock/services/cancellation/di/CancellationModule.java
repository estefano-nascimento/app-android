package br.com.xpinc.stock.services.cancellation.di;

import android.content.Intent;
import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.services.cancellation.data.CancellationRepository;
import br.com.xpinc.stock.services.cancellation.data.CancellationRepositoryImpl;
import br.com.xpinc.stock.services.cancellation.data.CancellationService;
import br.com.xpinc.stock.services.cancellation.domain.CancellationAnalytics;
import br.com.xpinc.stock.services.cancellation.domain.CancellationAnalyticsImpl;
import br.com.xpinc.stock.services.cancellation.domain.CancellationInteractor;
import br.com.xpinc.stock.services.cancellation.domain.CancellationInteractorImpl;
import br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity;
import br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u000f\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/di/CancellationModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/services/cancellation/domain/CancellationAnalyticsImpl;", "p0", "Lbr/com/xpinc/stock/services/cancellation/domain/CancellationAnalytics;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/services/cancellation/domain/CancellationAnalyticsImpl;)Lbr/com/xpinc/stock/services/cancellation/domain/CancellationAnalytics;", "Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/CancellationViewModel;", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/CancellationViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/services/cancellation/domain/CancellationInteractorImpl;", "Lbr/com/xpinc/stock/services/cancellation/domain/CancellationInteractor;", "ColorUtils", "(Lbr/com/xpinc/stock/services/cancellation/domain/CancellationInteractorImpl;)Lbr/com/xpinc/stock/services/cancellation/domain/CancellationInteractor;", "Lbr/com/xpinc/stock/services/cancellation/data/CancellationRepositoryImpl;", "Lbr/com/xpinc/stock/services/cancellation/data/CancellationRepository;", "(Lbr/com/xpinc/stock/services/cancellation/data/CancellationRepositoryImpl;)Lbr/com/xpinc/stock/services/cancellation/data/CancellationRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class CancellationModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract CancellationRepository ColorUtils(CancellationRepositoryImpl p0);

    @Binds
    public abstract CancellationInteractor ColorUtils(CancellationInteractorImpl p0);

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel FlutterError(CancellationViewModel p0);

    @Binds
    public abstract CancellationAnalytics IsEnabledMessage(CancellationAnalyticsImpl p0);

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/di/CancellationModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/services/cancellation/data/CancellationService;", "FlutterError", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/services/cancellation/data/CancellationService;", "Lbr/com/xpinc/stock/services/cancellation/presentation/view/CancellationActivity;", "", "(Lbr/com/xpinc/stock/services/cancellation/presentation/view/CancellationActivity;)I", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/services/cancellation/presentation/view/CancellationActivity;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final CancellationService FlutterError(Retrofit p0) {
            CancellationService cancellationService;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 39;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(CancellationService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                cancellationService = (CancellationService) objIsEnabledMessage;
                int i3 = 68 / 0;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage2 = p0.IsEnabledMessage(CancellationService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
                cancellationService = (CancellationService) objIsEnabledMessage2;
            }
            int i4 = IsEnabledMessage + 63;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return cancellationService;
        }

        @Provides
        @JvmStatic
        public final int FlutterError(CancellationActivity p0) {
            Intent intent;
            int i;
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 79;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                intent = p0.getIntent();
                i = 1;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                intent = p0.getIntent();
                i = 0;
            }
            return intent.getIntExtra("service_id_tag", i);
        }

        @Provides
        @JvmStatic
        public final String IsEnabledMessageCompanion(CancellationActivity p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 41;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                p0.getIntent().getStringExtra("analytics_service_name");
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            String stringExtra = p0.getIntent().getStringExtra("analytics_service_name");
            if (stringExtra != null) {
                return stringExtra;
            }
            int i3 = ColorUtilsCompanion + 55;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return "";
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final String IsEnabledMessageCompanion(CancellationActivity cancellationActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(cancellationActivity);
        int i4 = IsEnabledMessageCompanion + 69;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return strIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    public static final int FlutterError(CancellationActivity cancellationActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.FlutterError(cancellationActivity);
        }
        companion.FlutterError(cancellationActivity);
        throw null;
    }

    @Provides
    @JvmStatic
    public static final CancellationService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CancellationService cancellationServiceFlutterError = INSTANCE.FlutterError(retrofit);
        int i4 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return cancellationServiceFlutterError;
        }
        throw null;
    }

    static {
        int i = FlutterError + 3;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
