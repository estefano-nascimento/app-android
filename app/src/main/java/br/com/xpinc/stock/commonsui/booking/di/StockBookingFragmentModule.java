package br.com.xpinc.stock.commonsui.booking.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.FragmentScope;
import br.com.xpinc.stock.commons.extensions.FragmentExtensionsKt;
import br.com.xpinc.stock.commonsui.booking.domain.StockBookingInteractor;
import br.com.xpinc.stock.commonsui.booking.domain.StockBookingInteractorImpl;
import br.com.xpinc.stock.commonsui.booking.presentation.view.StockBookingFragment;
import br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/commonsui/booking/di/StockBookingFragmentModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/commonsui/booking/presentation/viewmodel/StockBookingViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/commonsui/booking/presentation/viewmodel/StockBookingViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/commonsui/booking/domain/StockBookingInteractorImpl;", "Lbr/com/xpinc/stock/commonsui/booking/domain/StockBookingInteractor;", "FlutterError", "(Lbr/com/xpinc/stock/commonsui/booking/domain/StockBookingInteractorImpl;)Lbr/com/xpinc/stock/commonsui/booking/domain/StockBookingInteractor;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockBookingFragmentModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @FragmentScope
    @Binds
    public abstract StockBookingInteractor FlutterError(StockBookingInteractorImpl p0);

    @FragmentScope
    @Binds
    @ViewModelKey
    @IntoMap
    public abstract ViewModel IsEnabledMessage(StockBookingViewModel p0);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/commonsui/booking/di/StockBookingFragmentModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/commonsui/booking/presentation/view/StockBookingFragment;", "p0", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/commonsui/booking/presentation/view/StockBookingFragment;)Ljava/lang/String;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/commonsui/booking/presentation/view/StockBookingFragment;)I"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @FragmentScope
        public final String ColorUtilsCompanion(StockBookingFragment p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 1;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            String strFlutterError = FragmentExtensionsKt.FlutterError(p0, "stock_quote");
            int i4 = IsEnabledMessageCompanion + 9;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return strFlutterError;
            }
            throw null;
        }

        @Provides
        @JvmStatic
        @FragmentScope
        public final int IsEnabledMessageCompanion(StockBookingFragment p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 101;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                return FragmentExtensionsKt.ColorUtils(p0, "stock_booking_theme");
            }
            Intrinsics.checkNotNullParameter(p0, "");
            int i3 = 70 / 0;
            return FragmentExtensionsKt.ColorUtils(p0, "stock_booking_theme");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @FragmentScope
    public static final int IsEnabledMessage(StockBookingFragment stockBookingFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.IsEnabledMessageCompanion(stockBookingFragment);
            throw null;
        }
        int iIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(stockBookingFragment);
        int i3 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iIsEnabledMessageCompanion;
    }

    @Provides
    @JvmStatic
    @FragmentScope
    public static final String FlutterError(StockBookingFragment stockBookingFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(stockBookingFragment);
        int i4 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 29 / 0;
        }
        return strColorUtilsCompanion;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtils + 47;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
