package br.com.xpinc.finance.transference.receipt.di;

import br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class TransferenceReceiptModuleBuilder_BindExpandedBankTransferWithNewAccountReceiptActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface ExpandedTransferReceiptActivitySubcomponent extends AndroidInjector<ExpandedTransferReceiptActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<ExpandedTransferReceiptActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(ExpandedTransferReceiptActivitySubcomponent.Factory factory);

    private TransferenceReceiptModuleBuilder_BindExpandedBankTransferWithNewAccountReceiptActivity() {
    }
}
