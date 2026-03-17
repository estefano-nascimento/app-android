package br.com.xp.productoperations.suitability.presentation;

import br.com.xp.productoperations.suitability.data.SuitabilityChangeRepository;
import br.com.xp.productoperations.suitability.data.service.SuitabilityService;
import br.com.xp.productoperations.suitability.domain.ISuitabilityInfoAnalytics;
import br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract;
import br.com.xp.productoperations.suitability.domain.SuitabilityChangeIteractor;
import br.com.xp.productoperations.suitability.domain.SuitabilityInfoAnalytics;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0007\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0015H'¢\u0006\u0004\b\u0007\u0010\u0017"}, d2 = {"Lbr/com/xp/productoperations/suitability/presentation/SuitabilityChangeDependencyModule;", "", "<init>", "()V", "Lbr/com/xp/productoperations/suitability/presentation/SuitabilityChangePresenter;", "p0", "Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IPresenter;", "ColorUtils", "(Lbr/com/xp/productoperations/suitability/presentation/SuitabilityChangePresenter;)Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IPresenter;", "Lbr/com/xp/productoperations/suitability/presentation/SuitabilityFragment;", "Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IView;", "IsEnabledMessage", "(Lbr/com/xp/productoperations/suitability/presentation/SuitabilityFragment;)Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IView;", "Lbr/com/xp/productoperations/suitability/data/SuitabilityChangeRepository;", "Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IRepository;", "FlutterError", "(Lbr/com/xp/productoperations/suitability/data/SuitabilityChangeRepository;)Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IRepository;", "Lbr/com/xp/productoperations/suitability/domain/SuitabilityInfoAnalytics;", "Lbr/com/xp/productoperations/suitability/domain/ISuitabilityInfoAnalytics;", "ColorUtilsCompanion", "(Lbr/com/xp/productoperations/suitability/domain/SuitabilityInfoAnalytics;)Lbr/com/xp/productoperations/suitability/domain/ISuitabilityInfoAnalytics;", "Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeIteractor;", "Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IInteractor;", "(Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeIteractor;)Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IInteractor;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class SuitabilityChangeDependencyModule {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract SuitabilityChangeContract.IInteractor ColorUtils(SuitabilityChangeIteractor p0);

    @Binds
    public abstract SuitabilityChangeContract.IPresenter ColorUtils(SuitabilityChangePresenter p0);

    @Binds
    public abstract ISuitabilityInfoAnalytics ColorUtilsCompanion(SuitabilityInfoAnalytics p0);

    @Binds
    public abstract SuitabilityChangeContract.IRepository FlutterError(SuitabilityChangeRepository p0);

    @Binds
    public abstract SuitabilityChangeContract.IView IsEnabledMessage(SuitabilityFragment p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/productoperations/suitability/presentation/SuitabilityChangeDependencyModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xp/productoperations/suitability/data/service/SuitabilityService;", "IsEnabledMessage", "(Lretrofit2/Retrofit;)Lbr/com/xp/productoperations/suitability/data/service/SuitabilityService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final SuitabilityService IsEnabledMessage(Retrofit p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 57;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(SuitabilityService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            SuitabilityService suitabilityService = (SuitabilityService) objIsEnabledMessage;
            int i4 = IsEnabledMessage + 45;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return suitabilityService;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final SuitabilityService IsEnabledMessageCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityService suitabilityServiceIsEnabledMessage = INSTANCE.IsEnabledMessage(retrofit);
        int i4 = FlutterError + 13;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return suitabilityServiceIsEnabledMessage;
    }

    static {
        int i = ColorUtils + 41;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
