package br.com.xpinc.acquisition.checkout.fixedincome.checkout.di;

import br.com.xpinc.acquisition.checkout.fixedincome.checkout.presentation.FixedIncomeCheckoutFragment;
import br.com.xpinc.mobile.commons.di.FragmentScope;
import dagger.Module;
import dagger.android.ContributesAndroidInjector;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "Use WLFixedIncomeCheckoutModule to reduce dagger tree size")
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/di/FixedIncomeCheckoutModule;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/presentation/FixedIncomeCheckoutFragment;", "ColorUtils", "()Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/presentation/FixedIncomeCheckoutFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class FixedIncomeCheckoutModule {
    @FragmentScope
    @ContributesAndroidInjector
    public abstract FixedIncomeCheckoutFragment ColorUtils();
}
