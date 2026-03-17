package br.com.xpinc.stock.tabbar;

import android.os.Bundle;
import androidx.view.NavArgsLazy;
import androidx.view.fragment.FragmentKt;
import br.com.xpinc.stock.R;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.tabbar.model.StockTabBarPages;
import dagger.android.support.DaggerFragment;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003R\"\u0010\u000f\u001a\u00020\u000e8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001b\u0010\r\u001a\u00020\u00158CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xpinc/stock/tabbar/StockTabBarHostFragment;", "Ldagger/android/support/DaggerFragment;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "IsEnabledMessage", "ToggleMessageCompanion", "ColorUtils", "IsEnabledMessageCompanion", "FlutterError", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "remoteConfig", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "getRemoteConfig", "()Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "setRemoteConfig", "(Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;)V", "", "Lkotlin/Lazy;", "ColorUtilsCompanion", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTabBarHostFragment extends DaggerFragment {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.tabbar.StockTabBarHostFragment$$ExternalSyntheticLambda0
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 11;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            StockTabBarHostFragment stockTabBarHostFragment = this.ColorUtils;
            if (i3 == 0) {
                return StockTabBarHostFragment.IsEnabledMessageCompanion(stockTabBarHostFragment);
            }
            StockTabBarHostFragment.IsEnabledMessageCompanion(stockTabBarHostFragment);
            throw null;
        }
    });

    @Inject
    public RemoteConfigRepository remoteConfig;

    public final RemoteConfigRepository getRemoteConfig() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        RemoteConfigRepository remoteConfigRepository = this.remoteConfig;
        if (remoteConfigRepository == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 31;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return remoteConfigRepository;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        super.onCreate(p0);
        StockTabBarPages.Companion companion = StockTabBarPages.INSTANCE;
        int i2 = WhenMappings.$EnumSwitchMapping$0[StockTabBarPages.Companion.IsEnabledMessage(ColorUtilsCompanion()).ordinal()];
        if (i2 != 1) {
            int i3 = FlutterError;
            int i4 = i3 + 29;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (i2 == 2) {
                IsEnabledMessage();
                return;
            }
            int i6 = i3 + 43;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            if (i2 == 3) {
                IsEnabledMessageCompanion();
                return;
            }
            int i8 = i3 + 73;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 != 0 ? i2 == 4 : i2 == 4) {
                ColorUtils();
                return;
            } else {
                if (i2 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                FlutterError();
                return;
            }
        }
        ToggleMessageCompanion();
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            if (getRemoteConfig().IsEnabledMessage("stocks_show_home_flutter")) {
                FragmentKt.IsEnabledMessageCompanion(this).IsEnabledMessageCompanion(R.id.IsEnabledMessageCompanion, new Bundle(), null);
                int i3 = ColorUtilsCompanion + 29;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                return;
            }
            FragmentKt.IsEnabledMessageCompanion(this).IsEnabledMessageCompanion(R.id.ToggleMessageCompanion, getArguments(), null);
            return;
        }
        getRemoteConfig().IsEnabledMessage("stocks_show_home_flutter");
        obj.hashCode();
        throw null;
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            if (getRemoteConfig().IsEnabledMessage("stocks_show_flutter_watchlist")) {
                FragmentKt.IsEnabledMessageCompanion(this).IsEnabledMessageCompanion(R.id.WakelockPlusApiCompanion, new Bundle(), null);
                int i3 = FlutterError + 117;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                return;
            }
            FragmentKt.IsEnabledMessageCompanion(this).IsEnabledMessageCompanion(R.id.WakelockPlusApi, getArguments(), null);
            return;
        }
        getRemoteConfig().IsEnabledMessage("stocks_show_flutter_watchlist");
        throw null;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        FragmentKt.IsEnabledMessageCompanion(this).IsEnabledMessageCompanion(R.id.FlutterError, new Bundle(), null);
        int i2 = FlutterError + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Object obj = null;
        FragmentKt.IsEnabledMessageCompanion(this).IsEnabledMessageCompanion(R.id.ColorUtilsCompanion, new Bundle(), null);
        int i2 = ColorUtilsCompanion + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        FragmentKt.IsEnabledMessageCompanion(this).IsEnabledMessageCompanion(R.id.ToggleMessage, new Bundle(), null);
        int i2 = FlutterError + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 12 / 0;
        }
    }

    private final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) this.FlutterError.getValue();
        int i4 = FlutterError + 15;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    private static final String IsEnabledMessage(StockTabBarHostFragment stockTabBarHostFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTabBarHostFragment, "");
        final StockTabBarHostFragment stockTabBarHostFragment2 = stockTabBarHostFragment;
        String strFlutterError = ((StockTabBarHostFragmentArgs) new NavArgsLazy(Reflection.getOrCreateKotlinClass(StockTabBarHostFragmentArgs.class), new Function0<Bundle>() { // from class: br.com.xpinc.stock.tabbar.StockTabBarHostFragment$stockPage_delegate$lambda$0$$inlined$navArgs$1
            private static int $IsEnabledMessage = 1;
            private static int $IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Bundle invoke() {
                int i2 = 2 % 2;
                int i3 = $IsEnabledMessageCompanion + 83;
                $IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Bundle bundleIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i5 = $IsEnabledMessageCompanion + 123;
                $IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return bundleIsEnabledMessageCompanion;
            }

            public final Bundle IsEnabledMessageCompanion() {
                int i2 = 2 % 2;
                int i3 = $IsEnabledMessage + 111;
                $IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Bundle arguments = stockTabBarHostFragment2.getArguments();
                if (arguments == null) {
                    StringBuilder sb = new StringBuilder("Fragment ");
                    sb.append(stockTabBarHostFragment2);
                    sb.append(" has null arguments");
                    throw new IllegalStateException(sb.toString());
                }
                int i5 = $IsEnabledMessageCompanion + 55;
                $IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return arguments;
                }
                throw null;
            }

            {
                super(0);
            }
        }).getValue()).FlutterError();
        int i2 = ColorUtilsCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return strFlutterError;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[StockTabBarPages.values().length];
            try {
                iArr[StockTabBarPages.WATCHLIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StockTabBarPages.HOME.ordinal()] = 2;
                int i = FlutterError + 91;
                IsEnabledMessage = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StockTabBarPages.ORDER_HISTORY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StockTabBarPages.POSITIONS.ordinal()] = 4;
                int i3 = IsEnabledMessage + 53;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                int i5 = 2 % 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StockTabBarPages.MENU.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final void setRemoteConfig(RemoteConfigRepository remoteConfigRepository) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        this.remoteConfig = remoteConfigRepository;
        int i4 = ColorUtilsCompanion + 11;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 55 / 0;
        }
    }

    public static /* synthetic */ String IsEnabledMessageCompanion(StockTabBarHostFragment stockTabBarHostFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(stockTabBarHostFragment);
            throw null;
        }
        String strIsEnabledMessage = IsEnabledMessage(stockTabBarHostFragment);
        int i3 = ColorUtilsCompanion + 107;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return strIsEnabledMessage;
    }
}
