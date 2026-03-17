package br.com.xpinc.finance.transference.lobby.presentation.di;

import android.content.Intent;
import android.net.Uri;
import androidx.view.ViewModel;
import br.com.xpinc.finance.remoteconfig.transfer.BetweenMyAccountsFeatureToggle;
import br.com.xpinc.finance.remoteconfig.transfer.IBetweenMyAccountsFeatureToggle;
import br.com.xpinc.finance.transference.lobby.domain.analytics.BankTransferLobbyAnalytics;
import br.com.xpinc.finance.transference.lobby.domain.analytics.IBankTransferLobbyAnalytics;
import br.com.xpinc.finance.transference.lobby.domain.interactor.BankTransferLobbyInteractor;
import br.com.xpinc.finance.transference.lobby.domain.interactor.IBankTransferLobbyInteractor;
import br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyActivity;
import br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyUIModel;
import br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyViewModel;
import br.com.xpinc.finance.transference.lobby.presentation.IBankTransferLobbyUIModel;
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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u0007\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0014H'¢\u0006\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/finance/transference/lobby/presentation/di/BankTransferLobbyModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/transference/lobby/presentation/BankTransferLobbyViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/lobby/presentation/BankTransferLobbyViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/finance/transference/lobby/domain/interactor/BankTransferLobbyInteractor;", "Lbr/com/xpinc/finance/transference/lobby/domain/interactor/IBankTransferLobbyInteractor;", "ColorUtils", "(Lbr/com/xpinc/finance/transference/lobby/domain/interactor/BankTransferLobbyInteractor;)Lbr/com/xpinc/finance/transference/lobby/domain/interactor/IBankTransferLobbyInteractor;", "Lbr/com/xpinc/finance/remoteconfig/transfer/BetweenMyAccountsFeatureToggle;", "Lbr/com/xpinc/finance/remoteconfig/transfer/IBetweenMyAccountsFeatureToggle;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/remoteconfig/transfer/BetweenMyAccountsFeatureToggle;)Lbr/com/xpinc/finance/remoteconfig/transfer/IBetweenMyAccountsFeatureToggle;", "Lbr/com/xpinc/finance/transference/lobby/domain/analytics/BankTransferLobbyAnalytics;", "Lbr/com/xpinc/finance/transference/lobby/domain/analytics/IBankTransferLobbyAnalytics;", "(Lbr/com/xpinc/finance/transference/lobby/domain/analytics/BankTransferLobbyAnalytics;)Lbr/com/xpinc/finance/transference/lobby/domain/analytics/IBankTransferLobbyAnalytics;", "Lbr/com/xpinc/finance/transference/lobby/presentation/BankTransferLobbyUIModel;", "Lbr/com/xpinc/finance/transference/lobby/presentation/IBankTransferLobbyUIModel;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/transference/lobby/presentation/BankTransferLobbyUIModel;)Lbr/com/xpinc/finance/transference/lobby/presentation/IBankTransferLobbyUIModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class BankTransferLobbyModule {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract IBankTransferLobbyInteractor ColorUtils(BankTransferLobbyInteractor p0);

    @Binds
    public abstract IBetweenMyAccountsFeatureToggle ColorUtilsCompanion(BetweenMyAccountsFeatureToggle p0);

    @Binds
    public abstract IBankTransferLobbyUIModel IsEnabledMessage(BankTransferLobbyUIModel p0);

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel IsEnabledMessageCompanion(BankTransferLobbyViewModel p0);

    @Binds
    public abstract IBankTransferLobbyAnalytics IsEnabledMessageCompanion(BankTransferLobbyAnalytics p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/transference/lobby/presentation/di/BankTransferLobbyModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/finance/transference/lobby/presentation/BankTransferLobbyActivity;", "p0", "", "ColorUtils", "(Lbr/com/xpinc/finance/transference/lobby/presentation/BankTransferLobbyActivity;)I"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final int ColorUtils(BankTransferLobbyActivity p0) {
            Uri data;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = p0.getIntent();
            if (intent == null) {
                return 0;
            }
            int i2 = FlutterError + 31;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                data = intent.getData();
                if (data == null) {
                    return 1;
                }
            } else {
                data = intent.getData();
                if (data == null) {
                    return 0;
                }
            }
            String queryParameter = data.getQueryParameter("transfer_lobby_type");
            if (queryParameter == null) {
                return 0;
            }
            int i3 = ColorUtilsCompanion + 87;
            FlutterError = i3 % 128;
            try {
                if (i3 % 2 != 0) {
                    return Integer.parseInt(queryParameter);
                }
                Integer.parseInt(queryParameter);
                Object obj = null;
                obj.hashCode();
                throw null;
            } catch (Exception unused) {
                return 0;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final int IsEnabledMessage(BankTransferLobbyActivity bankTransferLobbyActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 == 0) {
            return companion.ColorUtils(bankTransferLobbyActivity);
        }
        companion.ColorUtils(bankTransferLobbyActivity);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 29;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
