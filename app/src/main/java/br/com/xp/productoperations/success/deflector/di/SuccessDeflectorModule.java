package br.com.xp.productoperations.success.deflector.di;

import androidx.view.ViewModel;
import br.com.xp.productoperations.success.deflector.data.SuccessDeflectorRepository;
import br.com.xp.productoperations.success.deflector.data.SuccessDeflectorRepositoryImpl;
import br.com.xp.productoperations.success.deflector.domain.SuccessDeflectorInteractor;
import br.com.xp.productoperations.success.deflector.domain.SuccessDeflectorInteractorImpl;
import br.com.xp.productoperations.success.deflector.domain.SuccessDeflectorMapper;
import br.com.xp.productoperations.success.deflector.domain.model.SuccessDeflectorVO;
import br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorActivity;
import br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorAnalytics;
import br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorAnalyticsImpl;
import br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorViewModel;
import br.com.xp.productoperations.success.domain.model.SuccessViewInfo;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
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
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u000f\u0010\u0015J\u0017\u0010\u000f\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0016H'¢\u0006\u0004\b\u000f\u0010\u0018"}, d2 = {"Lbr/com/xp/productoperations/success/deflector/di/SuccessDeflectorModule;", "", "<init>", "()V", "Lbr/com/xp/productoperations/success/deflector/presentation/SuccessDeflectorViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xp/productoperations/success/deflector/presentation/SuccessDeflectorViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xp/productoperations/success/deflector/domain/SuccessDeflectorInteractorImpl;", "Lbr/com/xp/productoperations/success/deflector/domain/SuccessDeflectorInteractor;", "IsEnabledMessage", "(Lbr/com/xp/productoperations/success/deflector/domain/SuccessDeflectorInteractorImpl;)Lbr/com/xp/productoperations/success/deflector/domain/SuccessDeflectorInteractor;", "Lbr/com/xp/productoperations/success/deflector/data/SuccessDeflectorRepositoryImpl;", "Lbr/com/xp/productoperations/success/deflector/data/SuccessDeflectorRepository;", "IsEnabledMessageCompanion", "(Lbr/com/xp/productoperations/success/deflector/data/SuccessDeflectorRepositoryImpl;)Lbr/com/xp/productoperations/success/deflector/data/SuccessDeflectorRepository;", "Lbr/com/xp/productoperations/success/deflector/domain/SuccessDeflectorMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xp/productoperations/success/domain/model/SuccessViewInfo;", "Lbr/com/xp/productoperations/success/deflector/domain/model/SuccessDeflectorVO;", "(Lbr/com/xp/productoperations/success/deflector/domain/SuccessDeflectorMapper;)Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xp/productoperations/success/deflector/presentation/SuccessDeflectorAnalyticsImpl;", "Lbr/com/xp/productoperations/success/deflector/presentation/SuccessDeflectorAnalytics;", "(Lbr/com/xp/productoperations/success/deflector/presentation/SuccessDeflectorAnalyticsImpl;)Lbr/com/xp/productoperations/success/deflector/presentation/SuccessDeflectorAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class SuccessDeflectorModule {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel FlutterError(SuccessDeflectorViewModel p0);

    @Binds
    @ActivityScope
    public abstract SuccessDeflectorInteractor IsEnabledMessage(SuccessDeflectorInteractorImpl p0);

    @Binds
    @ActivityScope
    public abstract SuccessDeflectorRepository IsEnabledMessageCompanion(SuccessDeflectorRepositoryImpl p0);

    @Binds
    @ActivityScope
    public abstract SuccessDeflectorAnalytics IsEnabledMessageCompanion(SuccessDeflectorAnalyticsImpl p0);

    @Binds
    @ActivityScope
    public abstract IMapper<SuccessViewInfo, SuccessDeflectorVO> IsEnabledMessageCompanion(SuccessDeflectorMapper p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/productoperations/success/deflector/di/SuccessDeflectorModule$Companion;", "", "<init>", "()V", "Lbr/com/xp/productoperations/success/deflector/presentation/SuccessDeflectorActivity;", "p0", "Lbr/com/xp/productoperations/success/domain/model/SuccessViewInfo;", "IsEnabledMessage", "(Lbr/com/xp/productoperations/success/deflector/presentation/SuccessDeflectorActivity;)Lbr/com/xp/productoperations/success/domain/model/SuccessViewInfo;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final SuccessViewInfo IsEnabledMessage(SuccessDeflectorActivity p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 61;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            SuccessViewInfo successViewInfo = (SuccessViewInfo) p0.getIntent().getParcelableExtra("success_acquisition_view");
            if (successViewInfo == null) {
                successViewInfo = new SuccessViewInfo(null, null, null, null, null, 31, null);
            }
            int i3 = FlutterError + 11;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return successViewInfo;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final SuccessViewInfo ColorUtilsCompanion(SuccessDeflectorActivity successDeflectorActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.IsEnabledMessage(successDeflectorActivity);
        }
        companion.IsEnabledMessage(successDeflectorActivity);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 107;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
