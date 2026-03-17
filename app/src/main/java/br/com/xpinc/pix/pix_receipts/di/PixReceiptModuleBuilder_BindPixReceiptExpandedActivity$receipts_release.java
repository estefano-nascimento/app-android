package br.com.xpinc.pix.pix_receipts.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.pix.pix_receipts.expanded.presentation.PixReceiptExpandedActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class PixReceiptModuleBuilder_BindPixReceiptExpandedActivity$receipts_release {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface PixReceiptExpandedActivitySubcomponent extends AndroidInjector<PixReceiptExpandedActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<PixReceiptExpandedActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(PixReceiptExpandedActivitySubcomponent.Factory factory);

    private PixReceiptModuleBuilder_BindPixReceiptExpandedActivity$receipts_release() {
    }
}
