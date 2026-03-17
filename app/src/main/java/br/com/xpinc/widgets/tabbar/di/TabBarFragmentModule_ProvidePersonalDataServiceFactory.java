package br.com.xpinc.widgets.tabbar.di;

import br.com.xpinc.widgets.tabbar.data.personaldata.PersonalDataService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class TabBarFragmentModule_ProvidePersonalDataServiceFactory implements Factory<PersonalDataService> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            throw null;
        }
        PersonalDataService personalDataServiceFlutterError = FlutterError();
        int i3 = ColorUtilsCompanion + 13;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return personalDataServiceFlutterError;
    }

    private TabBarFragmentModule_ProvidePersonalDataServiceFactory(Provider<Retrofit> provider) {
        this.IsEnabledMessage = provider;
    }

    private PersonalDataService FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PersonalDataService personalDataServiceColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessage.get());
        int i4 = ColorUtils + 107;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return personalDataServiceColorUtilsCompanion;
        }
        throw null;
    }

    public static TabBarFragmentModule_ProvidePersonalDataServiceFactory IsEnabledMessageCompanion(Provider<Retrofit> provider) {
        int i = 2 % 2;
        TabBarFragmentModule_ProvidePersonalDataServiceFactory tabBarFragmentModule_ProvidePersonalDataServiceFactory = new TabBarFragmentModule_ProvidePersonalDataServiceFactory(provider);
        int i2 = ColorUtilsCompanion + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return tabBarFragmentModule_ProvidePersonalDataServiceFactory;
    }

    private static PersonalDataService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PersonalDataService personalDataService = (PersonalDataService) Preconditions.IsEnabledMessage(TabBarFragmentModule.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 107;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return personalDataService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
