package br.com.xp.push.shoppingCart.presentation.fragment.html.di;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.view.ViewModel;
import br.com.xp.di.FragmentScope;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushPdf;
import br.com.xp.push.shoppingCart.presentation.fragment.html.domain.PushHtmlInteractor;
import br.com.xp.push.shoppingCart.presentation.fragment.html.domain.PushHtmlInteractorImpl;
import br.com.xp.push.shoppingCart.presentation.fragment.html.presentation.PushHtmlFragment;
import br.com.xp.push.shoppingCart.presentation.fragment.html.presentation.PushHtmlViewModel;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000b"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/html/di/PushHtmlModule;", "", "<init>", "()V", "Lbr/com/xp/push/shoppingCart/presentation/fragment/html/presentation/PushHtmlViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtils", "(Lbr/com/xp/push/shoppingCart/presentation/fragment/html/presentation/PushHtmlViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/html/domain/PushHtmlInteractorImpl;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/html/domain/PushHtmlInteractor;", "(Lbr/com/xp/push/shoppingCart/presentation/fragment/html/domain/PushHtmlInteractorImpl;)Lbr/com/xp/push/shoppingCart/presentation/fragment/html/domain/PushHtmlInteractor;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PushHtmlModule {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    @FragmentScope
    @ViewModelKey
    @IntoMap
    public abstract ViewModel ColorUtils(PushHtmlViewModel p0);

    @Binds
    @FragmentScope
    public abstract PushHtmlInteractor ColorUtils(PushHtmlInteractorImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/html/di/PushHtmlModule$Companion;", "", "<init>", "()V", "Lbr/com/xp/push/shoppingCart/presentation/fragment/html/presentation/PushHtmlFragment;", "p0", "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushPdf;", "FlutterError", "(Lbr/com/xp/push/shoppingCart/presentation/fragment/html/presentation/PushHtmlFragment;)Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushPdf;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @FragmentScope
        public final XPDynamicPushPdf FlutterError(PushHtmlFragment p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 45;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Bundle bundleRequireArguments = p0.requireArguments();
            Intrinsics.checkNotNullExpressionValue(bundleRequireArguments, "");
            Parcelable parcelable = bundleRequireArguments.getParcelable("BUNDLE_HTML_URL");
            Intrinsics.checkNotNull(parcelable);
            XPDynamicPushPdf xPDynamicPushPdf = (XPDynamicPushPdf) parcelable;
            int i4 = ColorUtils + 81;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return xPDynamicPushPdf;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @FragmentScope
    public static final XPDynamicPushPdf ColorUtils(PushHtmlFragment pushHtmlFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 == 0) {
            return companion.FlutterError(pushHtmlFragment);
        }
        companion.FlutterError(pushHtmlFragment);
        throw null;
    }

    static {
        int i = IsEnabledMessage + 117;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
