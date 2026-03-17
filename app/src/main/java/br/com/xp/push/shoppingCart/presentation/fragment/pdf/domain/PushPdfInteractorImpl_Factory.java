package br.com.xp.push.shoppingCart.presentation.fragment.pdf.domain;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PushPdfInteractorImpl_Factory implements Factory<PushPdfInteractorImpl> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<PushPdfRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PushPdfInteractorImpl pushPdfInteractorImplColorUtils = ColorUtils();
        if (i3 != 0) {
            int i4 = 95 / 0;
        }
        return pushPdfInteractorImplColorUtils;
    }

    private PushPdfInteractorImpl_Factory(Provider<PushPdfRepository> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private PushPdfInteractorImpl ColorUtils() {
        int i = 2 % 2;
        PushPdfInteractorImpl pushPdfInteractorImpl = new PushPdfInteractorImpl(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return pushPdfInteractorImpl;
    }

    public static PushPdfInteractorImpl_Factory IsEnabledMessage(Provider<PushPdfRepository> provider) {
        int i = 2 % 2;
        PushPdfInteractorImpl_Factory pushPdfInteractorImpl_Factory = new PushPdfInteractorImpl_Factory(provider);
        int i2 = IsEnabledMessage + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return pushPdfInteractorImpl_Factory;
    }
}
