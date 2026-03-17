package br.com.xpinc.widgets.tabbar.di;

import br.com.xpinc.widgets.tabbar.data.personaldata.PersonalDataService;
import br.com.xpinc.widgets.tabbar.di.TabBarFragmentModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class TabBarFragmentModule_Companion_ProvidePersonalDataServiceFactory implements Factory<PersonalDataService> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final TabBarFragmentModule.Companion ColorUtils;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        PersonalDataService personalDataServiceIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            personalDataServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 2 / 0;
        } else {
            personalDataServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return personalDataServiceIsEnabledMessageCompanion;
    }

    private PersonalDataService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PersonalDataService personalDataServiceColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtils, this.IsEnabledMessageCompanion.get());
        int i4 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 49 / 0;
        }
        return personalDataServiceColorUtilsCompanion;
    }

    private static PersonalDataService ColorUtilsCompanion(TabBarFragmentModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PersonalDataService personalDataService = (PersonalDataService) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return personalDataService;
    }
}
