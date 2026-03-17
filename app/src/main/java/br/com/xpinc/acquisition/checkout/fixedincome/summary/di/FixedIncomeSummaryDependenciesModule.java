package br.com.xpinc.acquisition.checkout.fixedincome.summary.di;

import androidx.view.ViewModel;
import br.com.xpinc.acquisition.checkout.fixedincome.summary.data.FixedIncomeSummaryRepository;
import br.com.xpinc.acquisition.checkout.fixedincome.summary.data.FixedIncomeSummaryService;
import br.com.xpinc.acquisition.checkout.fixedincome.summary.data.IFixedIncomeSummaryRepository;
import br.com.xpinc.acquisition.checkout.fixedincome.summary.domain.FixedIncomeSummaryInteractor;
import br.com.xpinc.acquisition.checkout.fixedincome.summary.domain.IFixedIncomeSummaryInteractor;
import br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.FixedIncomeSummaryViewModel;
import br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.mapper.FixedIncomeSummaryFooterButtonMapper;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u0007\u0010\u000fJ/\u0010\u0014\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/di/FixedIncomeSummaryDependenciesModule;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/presentation/FixedIncomeSummaryViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtils", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/presentation/FixedIncomeSummaryViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/data/FixedIncomeSummaryRepository;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/data/IFixedIncomeSummaryRepository;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/data/FixedIncomeSummaryRepository;)Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/data/IFixedIncomeSummaryRepository;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/domain/FixedIncomeSummaryInteractor;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/domain/IFixedIncomeSummaryInteractor;", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/domain/FixedIncomeSummaryInteractor;)Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/domain/IFixedIncomeSummaryInteractor;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/presentation/mapper/FixedIncomeSummaryFooterButtonMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "FlutterError", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/presentation/mapper/FixedIncomeSummaryFooterButtonMapper;)Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class FixedIncomeSummaryDependenciesModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtils(FixedIncomeSummaryViewModel p0);

    @Binds
    public abstract IFixedIncomeSummaryInteractor ColorUtils(FixedIncomeSummaryInteractor p0);

    @Binds
    public abstract IMapper<List<AcquisitionComponentVO>, List<AcquisitionComponentVO>> FlutterError(FixedIncomeSummaryFooterButtonMapper p0);

    @Binds
    public abstract IFixedIncomeSummaryRepository IsEnabledMessageCompanion(FixedIncomeSummaryRepository p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0006*\u00020\u00060\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/di/FixedIncomeSummaryDependenciesModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/data/FixedIncomeSummaryService;", "IsEnabledMessage", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/data/FixedIncomeSummaryService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final FixedIncomeSummaryService IsEnabledMessage(Retrofit p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 21;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            FixedIncomeSummaryService fixedIncomeSummaryService = (FixedIncomeSummaryService) p0.IsEnabledMessage(FixedIncomeSummaryService.class);
            int i4 = ColorUtilsCompanion + 43;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return fixedIncomeSummaryService;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final FixedIncomeSummaryService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeSummaryService fixedIncomeSummaryServiceIsEnabledMessage = INSTANCE.IsEnabledMessage(retrofit);
        if (i3 != 0) {
            int i4 = 32 / 0;
        }
        return fixedIncomeSummaryServiceIsEnabledMessage;
    }

    static {
        int i = IsEnabledMessageCompanion + 97;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
