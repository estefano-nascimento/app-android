package br.com.xp.push.shoppingCart.presentation.fragment.sign.di;

import androidx.view.ViewModel;
import br.com.xp.di.FragmentScope;
import br.com.xp.push.shoppingCart.data.model.XPPushSignContent;
import br.com.xp.push.shoppingCart.presentation.fragment.sign.presentation.PushSignFragment;
import br.com.xp.push.shoppingCart.presentation.fragment.sign.presentation.PushSignViewModel;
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
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/sign/di/PushSignModule;", "", "<init>", "()V", "Lbr/com/xp/push/shoppingCart/presentation/fragment/sign/presentation/PushSignViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xp/push/shoppingCart/presentation/fragment/sign/presentation/PushSignViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PushSignModule {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    @FragmentScope
    @ViewModelKey
    @IntoMap
    public abstract ViewModel FlutterError(PushSignViewModel p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/sign/di/PushSignModule$Companion;", "", "<init>", "()V", "Lbr/com/xp/push/shoppingCart/presentation/fragment/sign/presentation/PushSignFragment;", "p0", "Lbr/com/xp/push/shoppingCart/data/model/XPPushSignContent;", "IsEnabledMessage", "(Lbr/com/xp/push/shoppingCart/presentation/fragment/sign/presentation/PushSignFragment;)Lbr/com/xp/push/shoppingCart/data/model/XPPushSignContent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @FragmentScope
        public final XPPushSignContent IsEnabledMessage(PushSignFragment p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 113;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            XPPushSignContent xPPushSignContent = (XPPushSignContent) p0.requireArguments().getParcelable("BUNDLE_SING");
            if (xPPushSignContent == null) {
                xPPushSignContent = new XPPushSignContent(null, 1, null);
            }
            int i4 = ColorUtilsCompanion + 115;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return xPPushSignContent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @FragmentScope
    public static final XPPushSignContent IsEnabledMessage(PushSignFragment pushSignFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.IsEnabledMessage(pushSignFragment);
        }
        companion.IsEnabledMessage(pushSignFragment);
        throw null;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
