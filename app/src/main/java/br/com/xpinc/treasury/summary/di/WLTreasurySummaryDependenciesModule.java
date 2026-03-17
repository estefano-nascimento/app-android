package br.com.xpinc.treasury.summary.di;

import androidx.view.ViewModel;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.treasury.summary.data.ITreasurySummaryRepository;
import br.com.xpinc.treasury.summary.data.ITreasurySummaryService;
import br.com.xpinc.treasury.summary.data.TreasurySummaryRepository;
import br.com.xpinc.treasury.summary.domain.ITreasurySummaryInteractor;
import br.com.xpinc.treasury.summary.domain.TreasurySummaryInteractor;
import br.com.xpinc.treasury.summary.presentation.TreasurySummaryViewModel;
import br.com.xpinc.treasury.summary.presentation.mapper.TreasurySummaryFooterButtonMapper;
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

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0015\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/treasury/summary/di/WLTreasurySummaryDependenciesModule;", "", "<init>", "()V", "Lbr/com/xpinc/treasury/summary/presentation/TreasurySummaryViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/treasury/summary/presentation/TreasurySummaryViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/treasury/summary/data/TreasurySummaryRepository;", "Lbr/com/xpinc/treasury/summary/data/ITreasurySummaryRepository;", "ColorUtils", "(Lbr/com/xpinc/treasury/summary/data/TreasurySummaryRepository;)Lbr/com/xpinc/treasury/summary/data/ITreasurySummaryRepository;", "Lbr/com/xpinc/treasury/summary/domain/TreasurySummaryInteractor;", "Lbr/com/xpinc/treasury/summary/domain/ITreasurySummaryInteractor;", "IsEnabledMessage", "(Lbr/com/xpinc/treasury/summary/domain/TreasurySummaryInteractor;)Lbr/com/xpinc/treasury/summary/domain/ITreasurySummaryInteractor;", "Lbr/com/xpinc/treasury/summary/presentation/mapper/TreasurySummaryFooterButtonMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "FlutterError", "(Lbr/com/xpinc/treasury/summary/presentation/mapper/TreasurySummaryFooterButtonMapper;)Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class WLTreasurySummaryDependenciesModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract ITreasurySummaryRepository ColorUtils(TreasurySummaryRepository p0);

    @Binds
    public abstract IMapper<List<AcquisitionComponentVO>, List<AcquisitionComponentVO>> FlutterError(TreasurySummaryFooterButtonMapper p0);

    @Binds
    public abstract ITreasurySummaryInteractor IsEnabledMessage(TreasurySummaryInteractor p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessageCompanion(TreasurySummaryViewModel p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0006*\u00020\u00060\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/treasury/summary/di/WLTreasurySummaryDependenciesModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/treasury/summary/data/ITreasurySummaryService;", "FlutterError", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/treasury/summary/data/ITreasurySummaryService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final ITreasurySummaryService FlutterError(Retrofit p0) {
            ITreasurySummaryService iTreasurySummaryService;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 25;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                iTreasurySummaryService = (ITreasurySummaryService) p0.IsEnabledMessage(ITreasurySummaryService.class);
                int i3 = 25 / 0;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                iTreasurySummaryService = (ITreasurySummaryService) p0.IsEnabledMessage(ITreasurySummaryService.class);
            }
            int i4 = IsEnabledMessage + 51;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iTreasurySummaryService;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final ITreasurySummaryService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ITreasurySummaryService iTreasurySummaryServiceFlutterError = INSTANCE.FlutterError(retrofit);
        int i4 = ColorUtils + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iTreasurySummaryServiceFlutterError;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 113;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
