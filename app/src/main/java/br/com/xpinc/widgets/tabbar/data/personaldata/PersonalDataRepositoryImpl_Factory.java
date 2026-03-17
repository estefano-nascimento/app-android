package br.com.xpinc.widgets.tabbar.data.personaldata;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class PersonalDataRepositoryImpl_Factory implements Factory<PersonalDataRepositoryImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<PersonalDataService> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PersonalDataRepositoryImpl personalDataRepositoryImplColorUtils = ColorUtils();
        int i4 = FlutterError + 11;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return personalDataRepositoryImplColorUtils;
        }
        throw null;
    }

    private PersonalDataRepositoryImpl_Factory(Provider<PersonalDataService> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private PersonalDataRepositoryImpl ColorUtils() {
        int i = 2 % 2;
        PersonalDataRepositoryImpl personalDataRepositoryImpl = new PersonalDataRepositoryImpl(this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 69;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 45 / 0;
        }
        return personalDataRepositoryImpl;
    }

    public static PersonalDataRepositoryImpl_Factory ColorUtils(Provider<PersonalDataService> provider) {
        int i = 2 % 2;
        PersonalDataRepositoryImpl_Factory personalDataRepositoryImpl_Factory = new PersonalDataRepositoryImpl_Factory(provider);
        int i2 = FlutterError + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 26 / 0;
        }
        return personalDataRepositoryImpl_Factory;
    }
}
