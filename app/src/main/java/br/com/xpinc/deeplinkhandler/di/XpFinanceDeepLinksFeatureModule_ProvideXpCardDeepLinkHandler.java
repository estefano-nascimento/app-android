package br.com.xpinc.deeplinkhandler.di;

import br.com.xpinc.deeplinkhandler.presentation.XpFinanceDeepLinkHandlerActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class XpFinanceDeepLinksFeatureModule_ProvideXpCardDeepLinkHandler {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface XpFinanceDeepLinkHandlerActivitySubcomponent extends AndroidInjector<XpFinanceDeepLinkHandlerActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<XpFinanceDeepLinkHandlerActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(XpFinanceDeepLinkHandlerActivitySubcomponent.Factory factory);

    private XpFinanceDeepLinksFeatureModule_ProvideXpCardDeepLinkHandler() {
    }
}
