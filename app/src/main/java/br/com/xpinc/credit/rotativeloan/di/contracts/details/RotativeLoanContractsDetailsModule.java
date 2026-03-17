package br.com.xpinc.credit.rotativeloan.di.contracts.details;

import android.content.Intent;
import android.net.Uri;
import androidx.view.ViewModel;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanContractsDetailsMapper;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanContractsDetailsMapperImpl;
import br.com.xpinc.credit.rotativeloan.data.repository.RotativeLoanContractsDetailsRepositoryImpl;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanContractsDetailsRepository;
import br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsActivity;
import br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsViewModel;
import br.com.xpinc.credit.rotativeloan.presentation.contracts.details.analytics.RotativeLoanContractsDetailsAnalytics;
import br.com.xpinc.credit.rotativeloan.presentation.contracts.details.analytics.RotativeLoanContractsDetailsAnalyticsImpl;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b!\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u000f\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/di/contracts/details/RotativeLoanContractsDetailsModule;", "", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/RotativeLoanContractsDetailsViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/RotativeLoanContractsDetailsViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanContractsDetailsRepositoryImpl;", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanContractsDetailsRepository;", "ColorUtils", "(Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanContractsDetailsRepositoryImpl;)Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanContractsDetailsRepository;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanContractsDetailsMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanContractsDetailsMapper;", "ColorUtilsCompanion", "(Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanContractsDetailsMapperImpl;)Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanContractsDetailsMapper;", "Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/analytics/RotativeLoanContractsDetailsAnalyticsImpl;", "Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/analytics/RotativeLoanContractsDetailsAnalytics;", "(Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/analytics/RotativeLoanContractsDetailsAnalyticsImpl;)Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/analytics/RotativeLoanContractsDetailsAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class RotativeLoanContractsDetailsModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    @ActivityScope
    public abstract RotativeLoanContractsDetailsRepository ColorUtils(RotativeLoanContractsDetailsRepositoryImpl p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanContractsDetailsMapper ColorUtilsCompanion(RotativeLoanContractsDetailsMapperImpl p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanContractsDetailsAnalytics ColorUtilsCompanion(RotativeLoanContractsDetailsAnalyticsImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessageCompanion(RotativeLoanContractsDetailsViewModel p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/di/contracts/details/RotativeLoanContractsDetailsModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/RotativeLoanContractsDetailsActivity;", "p0", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/RotativeLoanContractsDetailsActivity;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @RotativeLoanContractsDetailsQualifier
        public final String ColorUtilsCompanion(RotativeLoanContractsDetailsActivity p0) {
            String queryParameter;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = p0.getIntent();
            if (intent != null) {
                int i2 = IsEnabledMessageCompanion + 107;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    intent.getData();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Uri data = intent.getData();
                if (data != null && (queryParameter = data.getQueryParameter("proposalCode")) != null) {
                    return queryParameter;
                }
            }
            int i3 = IsEnabledMessageCompanion + 75;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return "";
            }
            int i4 = 5 / 3;
            return "";
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @RotativeLoanContractsDetailsQualifier
    public static final String FlutterError(RotativeLoanContractsDetailsActivity rotativeLoanContractsDetailsActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.ColorUtilsCompanion(rotativeLoanContractsDetailsActivity);
        }
        companion.ColorUtilsCompanion(rotativeLoanContractsDetailsActivity);
        throw null;
    }

    static {
        int i = IsEnabledMessage + 119;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
