package br.com.xpinc.stock.services.deeplinkhandler.di;

import android.net.Uri;
import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.services.deeplinkhandler.presentation.view.ServicesDeeplinkHandlerActivity;
import br.com.xpinc.stock.services.deeplinkhandler.presentation.viewmodel.DeeplinkHandlerViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/services/deeplinkhandler/di/DeeplinkHandlerModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/viewmodel/DeeplinkHandlerViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/viewmodel/DeeplinkHandlerViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class DeeplinkHandlerModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError;
    private static int IsEnabledMessageCompanion;

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel ColorUtilsCompanion(DeeplinkHandlerViewModel p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/services/deeplinkhandler/di/DeeplinkHandlerModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/view/ServicesDeeplinkHandlerActivity;", "p0", "Landroid/net/Uri;", "ColorUtils", "(Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/view/ServicesDeeplinkHandlerActivity;)Landroid/net/Uri;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final Uri ColorUtils(ServicesDeeplinkHandlerActivity p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 77;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                return p0.getIntent().getData();
            }
            Intrinsics.checkNotNullParameter(p0, "");
            p0.getIntent().getData();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final Uri ColorUtils(ServicesDeeplinkHandlerActivity servicesDeeplinkHandlerActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Uri uriColorUtils = INSTANCE.ColorUtils(servicesDeeplinkHandlerActivity);
        int i4 = IsEnabledMessageCompanion + 67;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return uriColorUtils;
    }

    static {
        int i = FlutterError + 89;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
