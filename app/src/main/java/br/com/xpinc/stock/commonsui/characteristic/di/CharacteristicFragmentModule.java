package br.com.xpinc.stock.commonsui.characteristic.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.FragmentScope;
import br.com.xpinc.stock.commons.extensions.FragmentExtensionsKt;
import br.com.xpinc.stock.commonsui.characteristic.domain.StockCharacteristicInteractor;
import br.com.xpinc.stock.commonsui.characteristic.domain.StockCharacteristicInteractorImpl;
import br.com.xpinc.stock.commonsui.characteristic.presentation.view.StockCharacteristicFragment;
import br.com.xpinc.stock.commonsui.characteristic.presentation.viewmodel.StockCharacteristicViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/commonsui/characteristic/di/CharacteristicFragmentModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/commonsui/characteristic/presentation/viewmodel/StockCharacteristicViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtils", "(Lbr/com/xpinc/stock/commonsui/characteristic/presentation/viewmodel/StockCharacteristicViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/commonsui/characteristic/domain/StockCharacteristicInteractorImpl;", "Lbr/com/xpinc/stock/commonsui/characteristic/domain/StockCharacteristicInteractor;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/commonsui/characteristic/domain/StockCharacteristicInteractorImpl;)Lbr/com/xpinc/stock/commonsui/characteristic/domain/StockCharacteristicInteractor;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class CharacteristicFragmentModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    @FragmentScope
    @Binds
    @ViewModelKey
    @IntoMap
    public abstract ViewModel ColorUtils(StockCharacteristicViewModel p0);

    @FragmentScope
    @Binds
    public abstract StockCharacteristicInteractor IsEnabledMessageCompanion(StockCharacteristicInteractorImpl p0);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/commonsui/characteristic/di/CharacteristicFragmentModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/commonsui/characteristic/presentation/view/StockCharacteristicFragment;", "p0", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/commonsui/characteristic/presentation/view/StockCharacteristicFragment;)Ljava/lang/String;", "", "IsEnabledMessage", "(Lbr/com/xpinc/stock/commonsui/characteristic/presentation/view/StockCharacteristicFragment;)I"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @FragmentScope
        public final String ColorUtilsCompanion(StockCharacteristicFragment p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 65;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            String strFlutterError = FragmentExtensionsKt.FlutterError(p0, "stock_quote");
            int i4 = IsEnabledMessageCompanion + 101;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return strFlutterError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        @FragmentScope
        public final int IsEnabledMessage(StockCharacteristicFragment p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 15;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                FragmentExtensionsKt.ColorUtils(p0, "stock_characteristic_theme");
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            int iColorUtils = FragmentExtensionsKt.ColorUtils(p0, "stock_characteristic_theme");
            int i3 = IsEnabledMessageCompanion + 95;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return iColorUtils;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @FragmentScope
    public static final String ColorUtilsCompanion(StockCharacteristicFragment stockCharacteristicFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(stockCharacteristicFragment);
        int i4 = ColorUtilsCompanion + 9;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return strColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    @FragmentScope
    public static final int IsEnabledMessage(StockCharacteristicFragment stockCharacteristicFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = INSTANCE.IsEnabledMessage(stockCharacteristicFragment);
        int i4 = ColorUtils + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iIsEnabledMessage;
    }

    static {
        int i = FlutterError + 15;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
