package br.com.xpinc.finance.transference.receipt.di;

import br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class TransferenceReceiptModuleBuilder_BindCollapsedBankTransferWithNewAccountReceiptActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface CollapsedTransferReceiptActivitySubcomponent extends AndroidInjector<CollapsedTransferReceiptActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<CollapsedTransferReceiptActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(CollapsedTransferReceiptActivitySubcomponent.Factory factory);

    private TransferenceReceiptModuleBuilder_BindCollapsedBankTransferWithNewAccountReceiptActivity() {
    }
}
