package br.com.xp.productoperations.flow.digitalaccount.di;

import androidx.view.ViewModel;
import br.com.xp.productoperations.flow.digitalaccount.domain.DigitalAccountInteractor;
import br.com.xp.productoperations.flow.digitalaccount.domain.DigitalAccountInteractorImpl;
import br.com.xp.productoperations.flow.digitalaccount.presentation.DigitalAccountViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000b"}, d2 = {"Lbr/com/xp/productoperations/flow/digitalaccount/di/DigitalAccountViewModelModule;", "", "<init>", "()V", "Lbr/com/xp/productoperations/flow/digitalaccount/presentation/DigitalAccountViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtils", "(Lbr/com/xp/productoperations/flow/digitalaccount/presentation/DigitalAccountViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xp/productoperations/flow/digitalaccount/domain/DigitalAccountInteractorImpl;", "Lbr/com/xp/productoperations/flow/digitalaccount/domain/DigitalAccountInteractor;", "(Lbr/com/xp/productoperations/flow/digitalaccount/domain/DigitalAccountInteractorImpl;)Lbr/com/xp/productoperations/flow/digitalaccount/domain/DigitalAccountInteractor;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class DigitalAccountViewModelModule {
    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtils(DigitalAccountViewModel p0);

    @Binds
    public abstract DigitalAccountInteractor ColorUtils(DigitalAccountInteractorImpl p0);
}
