package br.com.xpinc.pdfviewer.di;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.pdfviewer.navigation.PdfViewerIntentResolver;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class CommonsPdfViewerModuleBuilder_ProvideNavDirectionFactory implements Factory<IntentResolver<?>> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<PdfViewerIntentResolver> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolverIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 113;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return intentResolverIsEnabledMessage;
    }

    private IntentResolver<?> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(this.ColorUtilsCompanion.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        IntentResolver<?> intentResolverIsEnabledMessage = IsEnabledMessage(this.ColorUtilsCompanion.get());
        int i3 = ColorUtils + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return intentResolverIsEnabledMessage;
    }

    private static IntentResolver<?> IsEnabledMessage(PdfViewerIntentResolver pdfViewerIntentResolver) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolver = (IntentResolver) Preconditions.IsEnabledMessage(CommonsPdfViewerModuleBuilder.FlutterError(pdfViewerIntentResolver), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 75;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 55 / 0;
        }
        return intentResolver;
    }
}
