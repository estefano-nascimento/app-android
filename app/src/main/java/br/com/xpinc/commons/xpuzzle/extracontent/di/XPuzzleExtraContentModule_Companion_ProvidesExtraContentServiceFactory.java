package br.com.xpinc.commons.xpuzzle.extracontent.di;

import br.com.xpinc.commons.xpuzzle.extracontent.data.ExtraContentService;
import br.com.xpinc.commons.xpuzzle.extracontent.di.XPuzzleExtraContentModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class XPuzzleExtraContentModule_Companion_ProvidesExtraContentServiceFactory implements Factory<ExtraContentService> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<Retrofit> ColorUtilsCompanion;
    private final XPuzzleExtraContentModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ExtraContentService extraContentServiceFlutterError = FlutterError();
        if (i3 == 0) {
            int i4 = 99 / 0;
        }
        return extraContentServiceFlutterError;
    }

    private ExtraContentService FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ExtraContentService extraContentServiceColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
        int i4 = ColorUtils + 109;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return extraContentServiceColorUtilsCompanion;
        }
        throw null;
    }

    private static ExtraContentService ColorUtilsCompanion(XPuzzleExtraContentModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ExtraContentService extraContentService = (ExtraContentService) Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 99;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 69 / 0;
        }
        return extraContentService;
    }
}
