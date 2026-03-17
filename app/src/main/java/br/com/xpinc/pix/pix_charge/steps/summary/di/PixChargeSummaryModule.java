package br.com.xpinc.pix.pix_charge.steps.summary.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.pix.pix_charge.steps.summary.presentation.IPixChargeSummaryUIModel;
import br.com.xpinc.pix.pix_charge.steps.summary.presentation.PixChargeSummaryUIModel;
import br.com.xpinc.pix.pix_charge.steps.summary.presentation.PixChargeSummaryViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/steps/summary/di/PixChargeSummaryModule;", "", "<init>", "()V", "Lbr/com/xpinc/pix/pix_charge/steps/summary/presentation/PixChargeSummaryUIModel;", "p0", "Lbr/com/xpinc/pix/pix_charge/steps/summary/presentation/IPixChargeSummaryUIModel;", "ColorUtils", "(Lbr/com/xpinc/pix/pix_charge/steps/summary/presentation/PixChargeSummaryUIModel;)Lbr/com/xpinc/pix/pix_charge/steps/summary/presentation/IPixChargeSummaryUIModel;", "Lbr/com/xpinc/pix/pix_charge/steps/summary/presentation/PixChargeSummaryViewModel;", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xpinc/pix/pix_charge/steps/summary/presentation/PixChargeSummaryViewModel;)Landroidx/lifecycle/ViewModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PixChargeSummaryModule {
    @Binds
    public abstract IPixChargeSummaryUIModel ColorUtils(PixChargeSummaryUIModel p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel FlutterError(PixChargeSummaryViewModel p0);
}
