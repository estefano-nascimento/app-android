package br.com.xpinc.financecomponenents.success.model;

import android.content.Context;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ListViewHelper_Factory implements Factory<ListViewHelper> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Context> contextProvider;
    private final Provider<SchedulerFacade> schedulerFacadeProvider;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ListViewHelper listViewHelper = get();
        int i4 = IsEnabledMessageCompanion + 43;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return listViewHelper;
    }

    public ListViewHelper_Factory(Provider<SchedulerFacade> provider, Provider<Context> provider2) {
        this.schedulerFacadeProvider = provider;
        this.contextProvider = provider2;
    }

    @Override // javax.inject.Provider
    public final ListViewHelper get() {
        int i = 2 % 2;
        ListViewHelper listViewHelper = new ListViewHelper(this.schedulerFacadeProvider.get(), this.contextProvider.get());
        int i2 = ColorUtils + 65;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return listViewHelper;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static ListViewHelper_Factory create(Provider<SchedulerFacade> provider, Provider<Context> provider2) {
        int i = 2 % 2;
        ListViewHelper_Factory listViewHelper_Factory = new ListViewHelper_Factory(provider, provider2);
        int i2 = ColorUtils + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 26 / 0;
        }
        return listViewHelper_Factory;
    }

    public static ListViewHelper newInstance(SchedulerFacade schedulerFacade, Context context) {
        int i = 2 % 2;
        ListViewHelper listViewHelper = new ListViewHelper(schedulerFacade, context);
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return listViewHelper;
        }
        throw null;
    }
}
