package br.com.xpinc.financecomponenents.comingsoon.di;

import android.os.Bundle;
import androidx.view.ViewModel;
import br.com.xpinc.financecomponenents.comingsoon.ComingSoonActivity;
import br.com.xpinc.financecomponenents.comingsoon.ComingSoonViewModel;
import br.com.xpinc.financecomponenents.comingsoon.analytics.ComingSoonAnalytics;
import br.com.xpinc.financecomponenents.comingsoon.analytics.IComingSoonAnalytics;
import br.com.xpinc.financecomponenents.comingsoon.model.ComingSoon;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/financecomponenents/comingsoon/di/ComingSoonModule;", "", "<init>", "()V", "Lbr/com/xpinc/financecomponenents/comingsoon/ComingSoonViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtils", "(Lbr/com/xpinc/financecomponenents/comingsoon/ComingSoonViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/financecomponenents/comingsoon/analytics/ComingSoonAnalytics;", "Lbr/com/xpinc/financecomponenents/comingsoon/analytics/IComingSoonAnalytics;", "FlutterError", "(Lbr/com/xpinc/financecomponenents/comingsoon/analytics/ComingSoonAnalytics;)Lbr/com/xpinc/financecomponenents/comingsoon/analytics/IComingSoonAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class ComingSoonModule {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtils(ComingSoonViewModel p0);

    @Binds
    public abstract IComingSoonAnalytics FlutterError(ComingSoonAnalytics p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/financecomponenents/comingsoon/di/ComingSoonModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/financecomponenents/comingsoon/ComingSoonActivity;", "p0", "Lbr/com/xpinc/financecomponenents/comingsoon/model/ComingSoon;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/financecomponenents/comingsoon/ComingSoonActivity;)Lbr/com/xpinc/financecomponenents/comingsoon/model/ComingSoon;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final ComingSoon IsEnabledMessageCompanion(ComingSoonActivity p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Bundle extras = p0.getIntent().getExtras();
            if (extras != null) {
                int i2 = IsEnabledMessageCompanion + 13;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    throw null;
                }
                ComingSoon comingSoon = (ComingSoon) extras.getParcelable("coming_soon");
                if (comingSoon != null) {
                    return comingSoon;
                }
            }
            Bundle extras2 = p0.getIntent().getExtras();
            if (extras2 != null) {
                return new ComingSoon(0, 0, 0, 0, extras2.getInt("analytics_tag"), 15, null);
            }
            ComingSoon comingSoon2 = new ComingSoon(0, 0, 0, 0, 0, 31, null);
            int i3 = IsEnabledMessage + 27;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return comingSoon2;
            }
            int i4 = 4 / 2;
            return comingSoon2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final ComingSoon FlutterError(ComingSoonActivity comingSoonActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            INSTANCE.IsEnabledMessageCompanion(comingSoonActivity);
            throw null;
        }
        ComingSoon comingSoonIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(comingSoonActivity);
        int i3 = IsEnabledMessage + 45;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return comingSoonIsEnabledMessageCompanion;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 39;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
