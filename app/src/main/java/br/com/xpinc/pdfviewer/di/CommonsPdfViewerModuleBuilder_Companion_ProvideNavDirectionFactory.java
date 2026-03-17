package br.com.xpinc.pdfviewer.di;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.pdfviewer.di.CommonsPdfViewerModuleBuilder;
import br.com.xpinc.pdfviewer.navigation.PdfViewerIntentResolver;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class CommonsPdfViewerModuleBuilder_Companion_ProvideNavDirectionFactory implements Factory<IntentResolver<?>> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<PdfViewerIntentResolver> ColorUtils;
    private final CommonsPdfViewerModuleBuilder.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private IntentResolver<?> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.ColorUtils.get());
        }
        IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.ColorUtils.get());
        throw null;
    }

    private static IntentResolver<?> IsEnabledMessageCompanion(CommonsPdfViewerModuleBuilder.Companion companion, PdfViewerIntentResolver pdfViewerIntentResolver) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IntentResolver<?> intentResolver = (IntentResolver) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(pdfViewerIntentResolver), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 37;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return intentResolver;
    }
}
