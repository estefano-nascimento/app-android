package br.com.xpinc.stock.analysis.watchlist.add.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class AddSymbolModuleBuilder_BindPickSymbolActivity {

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    @ActivityScope
    public interface AddSymbolActivitySubcomponent extends AndroidInjector<AddSymbolActivity> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<AddSymbolActivity> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> FlutterError(AddSymbolActivitySubcomponent.Factory factory);

    private AddSymbolModuleBuilder_BindPickSymbolActivity() {
    }
}
