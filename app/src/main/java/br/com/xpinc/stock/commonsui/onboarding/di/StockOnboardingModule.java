package br.com.xpinc.stock.commonsui.onboarding.di;

import android.content.Intent;
import android.os.Parcelable;
import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.commonsui.onboarding.presentation.model.StockOnboardingItems;
import br.com.xpinc.stock.commonsui.onboarding.presentation.view.StockOnboardingActivity;
import br.com.xpinc.stock.commonsui.onboarding.presentation.viewmodel.StockOnboardingViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/commonsui/onboarding/di/StockOnboardingModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/commonsui/onboarding/presentation/viewmodel/StockOnboardingViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/commonsui/onboarding/presentation/viewmodel/StockOnboardingViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockOnboardingModule {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel ColorUtilsCompanion(StockOnboardingViewModel p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/commonsui/onboarding/di/StockOnboardingModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/commonsui/onboarding/presentation/view/StockOnboardingActivity;", "p0", "Lbr/com/xpinc/stock/commonsui/onboarding/presentation/model/StockOnboardingItems;", "FlutterError", "(Lbr/com/xpinc/stock/commonsui/onboarding/presentation/view/StockOnboardingActivity;)Lbr/com/xpinc/stock/commonsui/onboarding/presentation/model/StockOnboardingItems;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final StockOnboardingItems FlutterError(StockOnboardingActivity p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 49;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = p0.getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "");
            Parcelable parcelableExtra = intent.getParcelableExtra("onboarding_model");
            Intrinsics.checkNotNull(parcelableExtra);
            StockOnboardingItems stockOnboardingItems = (StockOnboardingItems) parcelableExtra;
            int i4 = FlutterError + 35;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return stockOnboardingItems;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final StockOnboardingItems IsEnabledMessageCompanion(StockOnboardingActivity stockOnboardingActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockOnboardingItems stockOnboardingItemsFlutterError = INSTANCE.FlutterError(stockOnboardingActivity);
        int i4 = ColorUtils + 117;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return stockOnboardingItemsFlutterError;
        }
        throw null;
    }

    static {
        int i = FlutterError + 93;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
