package br.com.xpinc.pix.pix_receipts.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.pix.pix_receipts.pending.presentation.PixPendingReceiptActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class PixReceiptModuleBuilder_BindPixPendingReceiptActivity$receipts_release {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface PixPendingReceiptActivitySubcomponent extends AndroidInjector<PixPendingReceiptActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<PixPendingReceiptActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(PixPendingReceiptActivitySubcomponent.Factory factory);

    private PixReceiptModuleBuilder_BindPixPendingReceiptActivity$receipts_release() {
    }
}
