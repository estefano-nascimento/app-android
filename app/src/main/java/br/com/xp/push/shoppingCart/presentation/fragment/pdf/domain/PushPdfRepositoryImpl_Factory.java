package br.com.xp.push.shoppingCart.presentation.fragment.pdf.domain;

import br.com.xp.push.shoppingCart.presentation.fragment.pdf.data.PushPdfService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PushPdfRepositoryImpl_Factory implements Factory<PushPdfRepositoryImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<PushPdfService> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PushPdfRepositoryImpl pushPdfRepositoryImplColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 != 0) {
            int i4 = 31 / 0;
        }
        return pushPdfRepositoryImplColorUtilsCompanion;
    }

    private PushPdfRepositoryImpl_Factory(Provider<PushPdfService> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private PushPdfRepositoryImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        PushPdfRepositoryImpl pushPdfRepositoryImpl = new PushPdfRepositoryImpl(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtilsCompanion + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return pushPdfRepositoryImpl;
    }

    public static PushPdfRepositoryImpl_Factory FlutterError(Provider<PushPdfService> provider) {
        int i = 2 % 2;
        PushPdfRepositoryImpl_Factory pushPdfRepositoryImpl_Factory = new PushPdfRepositoryImpl_Factory(provider);
        int i2 = ColorUtilsCompanion + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 43 / 0;
        }
        return pushPdfRepositoryImpl_Factory;
    }
}
