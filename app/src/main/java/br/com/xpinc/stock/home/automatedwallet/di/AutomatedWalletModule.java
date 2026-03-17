package br.com.xpinc.stock.home.automatedwallet.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.home.automatedwallet.data.AutomatedWalletRepository;
import br.com.xpinc.stock.home.automatedwallet.data.AutomatedWalletRepositoryImpl;
import br.com.xpinc.stock.home.automatedwallet.data.AutomatedWalletService;
import br.com.xpinc.stock.home.automatedwallet.domain.AutomatedWalletAnalytics;
import br.com.xpinc.stock.home.automatedwallet.domain.AutomatedWalletAnalyticsImpl;
import br.com.xpinc.stock.home.automatedwallet.domain.AutomatedWalletInteractor;
import br.com.xpinc.stock.home.automatedwallet.domain.AutomatedWalletInteractorImpl;
import br.com.xpinc.stock.home.automatedwallet.presentation.view.AutomatedWalletFragment;
import br.com.xpinc.stock.home.automatedwallet.presentation.viewmodel.AutomatedWalletViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.android.ContributesAndroidInjector;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0005\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\fH'¢\u0006\u0004\b\u0005\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u000fH'¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0013H'¢\u0006\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/stock/home/automatedwallet/di/AutomatedWalletModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/home/automatedwallet/presentation/view/AutomatedWalletFragment;", "ColorUtils", "()Lbr/com/xpinc/stock/home/automatedwallet/presentation/view/AutomatedWalletFragment;", "Lbr/com/xpinc/stock/home/automatedwallet/domain/AutomatedWalletAnalyticsImpl;", "p0", "Lbr/com/xpinc/stock/home/automatedwallet/domain/AutomatedWalletAnalytics;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/home/automatedwallet/domain/AutomatedWalletAnalyticsImpl;)Lbr/com/xpinc/stock/home/automatedwallet/domain/AutomatedWalletAnalytics;", "Lbr/com/xpinc/stock/home/automatedwallet/domain/AutomatedWalletInteractorImpl;", "Lbr/com/xpinc/stock/home/automatedwallet/domain/AutomatedWalletInteractor;", "(Lbr/com/xpinc/stock/home/automatedwallet/domain/AutomatedWalletInteractorImpl;)Lbr/com/xpinc/stock/home/automatedwallet/domain/AutomatedWalletInteractor;", "Lbr/com/xpinc/stock/home/automatedwallet/data/AutomatedWalletRepositoryImpl;", "Lbr/com/xpinc/stock/home/automatedwallet/data/AutomatedWalletRepository;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/home/automatedwallet/data/AutomatedWalletRepositoryImpl;)Lbr/com/xpinc/stock/home/automatedwallet/data/AutomatedWalletRepository;", "Lbr/com/xpinc/stock/home/automatedwallet/presentation/viewmodel/AutomatedWalletViewModel;", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xpinc/stock/home/automatedwallet/presentation/viewmodel/AutomatedWalletViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class AutomatedWalletModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract AutomatedWalletInteractor ColorUtils(AutomatedWalletInteractorImpl p0);

    @ContributesAndroidInjector
    public abstract AutomatedWalletFragment ColorUtils();

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel FlutterError(AutomatedWalletViewModel p0);

    @Binds
    public abstract AutomatedWalletAnalytics IsEnabledMessage(AutomatedWalletAnalyticsImpl p0);

    @Binds
    public abstract AutomatedWalletRepository IsEnabledMessageCompanion(AutomatedWalletRepositoryImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/home/automatedwallet/di/AutomatedWalletModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/home/automatedwallet/data/AutomatedWalletService;", "ColorUtils", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/home/automatedwallet/data/AutomatedWalletService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final AutomatedWalletService ColorUtils(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 87;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(AutomatedWalletService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            AutomatedWalletService automatedWalletService = (AutomatedWalletService) objIsEnabledMessage;
            int i4 = IsEnabledMessage + 3;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return automatedWalletService;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final AutomatedWalletService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AutomatedWalletService automatedWalletServiceColorUtils = INSTANCE.ColorUtils(retrofit);
        int i4 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return automatedWalletServiceColorUtils;
    }

    static {
        int i = ColorUtils + 75;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
