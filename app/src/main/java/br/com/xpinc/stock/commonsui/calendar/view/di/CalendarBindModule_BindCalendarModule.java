package br.com.xpinc.stock.commonsui.calendar.view.di;

import br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog;
import dagger.Binds;
import dagger.Module;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class CalendarBindModule_BindCalendarModule {

    @Subcomponent
    public interface XPCalendarDialogSubcomponent extends AndroidInjector<XPCalendarDialog> {

        @Subcomponent.Factory
        public interface Factory extends AndroidInjector.Factory<XPCalendarDialog> {
        }
    }

    @ClassKey
    @Binds
    @IntoMap
    abstract AndroidInjector.Factory<?> IsEnabledMessage(XPCalendarDialogSubcomponent.Factory factory);

    private CalendarBindModule_BindCalendarModule() {
    }
}
