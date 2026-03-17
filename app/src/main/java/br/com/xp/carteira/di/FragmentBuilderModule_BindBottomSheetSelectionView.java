package br.com.xp.carteira.di;

import android.content.Context;
import br.com.xp.selectionfilter.SelectionView;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes2.dex */
@Module
public abstract class FragmentBuilderModule_BindBottomSheetSelectionView {
    public static int ColorUtilsCompanion;
    public static int FlutterError;

    /* JADX INFO: loaded from: classes.dex */
    @Subcomponent
    public interface SelectionViewSubcomponent extends AndroidInjector<SelectionView> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<SelectionView> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> ColorUtilsCompanion(SelectionViewSubcomponent.Factory factory);

    private FragmentBuilderModule_BindBottomSheetSelectionView() {
    }

    public static int FlutterError() {
        int i = ColorUtilsCompanion;
        int i2 = i % 5423794;
        ColorUtilsCompanion = i + 1;
        if (i2 != 0) {
            return FlutterError;
        }
        int i3 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().orientation;
        FlutterError = i3;
        return i3;
    }
}
