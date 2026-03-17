package br.com.xpinc.mobile.commons.webview.di;

import br.com.xpinc.mobile.commons.webview.presentation.WebViewActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes8.dex */
@Module
public abstract class WebViewModuleBuilder_BuildXpWebViewActivity {

    @Subcomponent
    public interface WebViewActivitySubcomponent extends AndroidInjector<WebViewActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<WebViewActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessageCompanion(WebViewActivitySubcomponent.Factory factory);

    private WebViewModuleBuilder_BuildXpWebViewActivity() {
    }
}
