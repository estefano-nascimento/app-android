package br.com.xp.push.shoppingCart.presentation.fragment.pdf.di;

import br.com.xp.push.shoppingCart.presentation.fragment.pdf.data.PushPdfService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class PushPdfModule_ProvideServiceFactory implements Factory<PushPdfService> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PushPdfService pushPdfServiceIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 121;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return pushPdfServiceIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PushPdfModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private PushPdfService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(this.IsEnabledMessageCompanion.get());
        }
        FlutterError(this.IsEnabledMessageCompanion.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PushPdfModule_ProvideServiceFactory FlutterError(Provider<Retrofit> provider) {
        int i = 2 % 2;
        PushPdfModule_ProvideServiceFactory pushPdfModule_ProvideServiceFactory = new PushPdfModule_ProvideServiceFactory(provider);
        int i2 = ColorUtils + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return pushPdfModule_ProvideServiceFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static PushPdfService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PushPdfService pushPdfService = (PushPdfService) Preconditions.IsEnabledMessage(PushPdfModule.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtils + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return pushPdfService;
    }
}
