package br.com.xpinc.finance.activation.advertisement.presentation.di;

import androidx.view.ViewModel;
import br.com.xpinc.finance.activation.advertisement.presentation.modal.DigitalAccountAdvertisementBottomSheetAnalytics;
import br.com.xpinc.finance.activation.advertisement.presentation.modal.DigitalAccountAdvertisementBottomSheetViewModel;
import br.com.xpinc.finance.activation.advertisement.presentation.modal.IDigitalAccountAdvertisementBottomSheetAnalytics;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/di/DigitalAccountAdvertisementBottomSheetModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/activation/advertisement/presentation/modal/DigitalAccountAdvertisementBottomSheetAnalytics;", "p0", "Lbr/com/xpinc/finance/activation/advertisement/presentation/modal/IDigitalAccountAdvertisementBottomSheetAnalytics;", "ColorUtils", "(Lbr/com/xpinc/finance/activation/advertisement/presentation/modal/DigitalAccountAdvertisementBottomSheetAnalytics;)Lbr/com/xpinc/finance/activation/advertisement/presentation/modal/IDigitalAccountAdvertisementBottomSheetAnalytics;", "Lbr/com/xpinc/finance/activation/advertisement/presentation/modal/DigitalAccountAdvertisementBottomSheetViewModel;", "Landroidx/lifecycle/ViewModel;", "(Lbr/com/xpinc/finance/activation/advertisement/presentation/modal/DigitalAccountAdvertisementBottomSheetViewModel;)Landroidx/lifecycle/ViewModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class DigitalAccountAdvertisementBottomSheetModule {
    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtils(DigitalAccountAdvertisementBottomSheetViewModel p0);

    @Binds
    public abstract IDigitalAccountAdvertisementBottomSheetAnalytics ColorUtils(DigitalAccountAdvertisementBottomSheetAnalytics p0);
}
