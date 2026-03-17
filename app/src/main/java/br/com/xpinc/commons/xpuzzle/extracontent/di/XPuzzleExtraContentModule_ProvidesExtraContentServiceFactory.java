package br.com.xpinc.commons.xpuzzle.extracontent.di;

import br.com.xpinc.commons.xpuzzle.extracontent.data.ExtraContentService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class XPuzzleExtraContentModule_ProvidesExtraContentServiceFactory implements Factory<ExtraContentService> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private ExtraContentService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ExtraContentService extraContentServiceFlutterError = FlutterError(this.FlutterError.get());
        int i4 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return extraContentServiceFlutterError;
        }
        throw null;
    }

    private static ExtraContentService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ExtraContentService extraContentService = (ExtraContentService) Preconditions.IsEnabledMessage(XPuzzleExtraContentModule.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return extraContentService;
        }
        throw null;
    }
}
