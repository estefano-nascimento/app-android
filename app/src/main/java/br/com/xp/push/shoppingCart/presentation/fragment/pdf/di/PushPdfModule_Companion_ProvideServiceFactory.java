package br.com.xp.push.shoppingCart.presentation.fragment.pdf.di;

import br.com.xp.push.shoppingCart.presentation.fragment.pdf.data.PushPdfService;
import br.com.xp.push.shoppingCart.presentation.fragment.pdf.di.PushPdfModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class PushPdfModule_Companion_ProvideServiceFactory implements Factory<PushPdfService> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final PushPdfModule.Companion ColorUtilsCompanion;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            throw null;
        }
        PushPdfService pushPdfServiceColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = ColorUtils + 49;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return pushPdfServiceColorUtilsCompanion;
    }

    private PushPdfService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.IsEnabledMessage.get());
        }
        int i3 = 38 / 0;
        return IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.IsEnabledMessage.get());
    }

    private static PushPdfService IsEnabledMessageCompanion(PushPdfModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PushPdfService pushPdfService = (PushPdfService) Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 73;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return pushPdfService;
    }
}
