package br.com.xpinc.pix.pix_charge.steps.amount.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.pix.pix_charge.steps.amount.data.IPixChargeAmountRepository;
import br.com.xpinc.pix.pix_charge.steps.amount.data.PixChargeAmountRepository;
import br.com.xpinc.pix.pix_charge.steps.amount.domain.IPixChargeAmountInteractor;
import br.com.xpinc.pix.pix_charge.steps.amount.domain.PixChargeAmountInteractor;
import br.com.xpinc.pix.pix_charge.steps.amount.presentation.PixChargeAmountViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/steps/amount/di/PixChargeAmountModule;", "", "<init>", "()V", "Lbr/com/xpinc/pix/pix_charge/steps/amount/domain/PixChargeAmountInteractor;", "p0", "Lbr/com/xpinc/pix/pix_charge/steps/amount/domain/IPixChargeAmountInteractor;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/pix/pix_charge/steps/amount/domain/PixChargeAmountInteractor;)Lbr/com/xpinc/pix/pix_charge/steps/amount/domain/IPixChargeAmountInteractor;", "Lbr/com/xpinc/pix/pix_charge/steps/amount/data/PixChargeAmountRepository;", "Lbr/com/xpinc/pix/pix_charge/steps/amount/data/IPixChargeAmountRepository;", "(Lbr/com/xpinc/pix/pix_charge/steps/amount/data/PixChargeAmountRepository;)Lbr/com/xpinc/pix/pix_charge/steps/amount/data/IPixChargeAmountRepository;", "Lbr/com/xpinc/pix/pix_charge/steps/amount/presentation/PixChargeAmountViewModel;", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xpinc/pix/pix_charge/steps/amount/presentation/PixChargeAmountViewModel;)Landroidx/lifecycle/ViewModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PixChargeAmountModule {
    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel FlutterError(PixChargeAmountViewModel p0);

    @Binds
    public abstract IPixChargeAmountRepository IsEnabledMessageCompanion(PixChargeAmountRepository p0);

    @Binds
    public abstract IPixChargeAmountInteractor IsEnabledMessageCompanion(PixChargeAmountInteractor p0);
}
