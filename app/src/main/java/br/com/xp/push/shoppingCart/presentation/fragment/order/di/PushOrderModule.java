package br.com.xp.push.shoppingCart.presentation.fragment.order.di;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.view.ViewModel;
import br.com.xp.di.FragmentScope;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushOrder;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushRolloutOrder;
import br.com.xp.push.shoppingCart.presentation.fragment.order.domain.PushOrderInteractor;
import br.com.xp.push.shoppingCart.presentation.fragment.order.domain.PushOrderInteractorImpl;
import br.com.xp.push.shoppingCart.presentation.fragment.order.presentation.PushOrderFragment;
import br.com.xp.push.shoppingCart.presentation.fragment.order.presentation.PushOrderViewModel;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/order/di/PushOrderModule;", "", "<init>", "()V", "Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/PushOrderViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/PushOrderViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/order/domain/PushOrderInteractorImpl;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/order/domain/PushOrderInteractor;", "ColorUtilsCompanion", "(Lbr/com/xp/push/shoppingCart/presentation/fragment/order/domain/PushOrderInteractorImpl;)Lbr/com/xp/push/shoppingCart/presentation/fragment/order/domain/PushOrderInteractor;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PushOrderModule {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    @FragmentScope
    public abstract PushOrderInteractor ColorUtilsCompanion(PushOrderInteractorImpl p0);

    @Binds
    @FragmentScope
    @ViewModelKey
    @IntoMap
    public abstract ViewModel FlutterError(PushOrderViewModel p0);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/order/di/PushOrderModule$Companion;", "", "<init>", "()V", "Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/PushOrderFragment;", "p0", "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushOrder;", "IsEnabledMessageCompanion", "(Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/PushOrderFragment;)Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushOrder;", "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushRolloutOrder;", "IsEnabledMessage", "(Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/PushOrderFragment;)Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushRolloutOrder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @FragmentScope
        public final XPDynamicPushOrder IsEnabledMessageCompanion(PushOrderFragment p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 113;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                return (XPDynamicPushOrder) p0.requireArguments().getParcelable("BUNDLE_ORDER_URL");
            }
            Intrinsics.checkNotNullParameter(p0, "");
            int i3 = 69 / 0;
            return (XPDynamicPushOrder) p0.requireArguments().getParcelable("BUNDLE_ORDER_URL");
        }

        @Provides
        @JvmStatic
        @FragmentScope
        public final XPDynamicPushRolloutOrder IsEnabledMessage(PushOrderFragment p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 45;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            try {
                Bundle bundleRequireArguments = p0.requireArguments();
                Intrinsics.checkNotNullExpressionValue(bundleRequireArguments, "");
                Parcelable parcelable = bundleRequireArguments.getParcelable("BUNDLE_ROLLOUT_ORDER_URL");
                Intrinsics.checkNotNull(parcelable);
                XPDynamicPushRolloutOrder xPDynamicPushRolloutOrder = (XPDynamicPushRolloutOrder) parcelable;
                int i4 = ColorUtilsCompanion + 31;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return xPDynamicPushRolloutOrder;
            } catch (Throwable unused) {
                return null;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @FragmentScope
    public static final XPDynamicPushRolloutOrder FlutterError(PushOrderFragment pushOrderFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            INSTANCE.IsEnabledMessage(pushOrderFragment);
            obj.hashCode();
            throw null;
        }
        XPDynamicPushRolloutOrder xPDynamicPushRolloutOrderIsEnabledMessage = INSTANCE.IsEnabledMessage(pushOrderFragment);
        int i3 = IsEnabledMessage + 35;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return xPDynamicPushRolloutOrderIsEnabledMessage;
        }
        throw null;
    }

    @Provides
    @JvmStatic
    @FragmentScope
    public static final XPDynamicPushOrder ColorUtilsCompanion(PushOrderFragment pushOrderFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            INSTANCE.IsEnabledMessageCompanion(pushOrderFragment);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        XPDynamicPushOrder xPDynamicPushOrderIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(pushOrderFragment);
        int i3 = IsEnabledMessage + 13;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return xPDynamicPushOrderIsEnabledMessageCompanion;
    }

    static {
        int i = FlutterError + 75;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
