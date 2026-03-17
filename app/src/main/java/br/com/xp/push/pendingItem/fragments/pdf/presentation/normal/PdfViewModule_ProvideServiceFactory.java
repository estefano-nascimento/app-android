package br.com.xp.push.pendingItem.fragments.pdf.presentation.normal;

import br.com.xp.push.pendingItem.fragments.pdf.data.service.PdfViewService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class PdfViewModule_ProvideServiceFactory implements Factory<PdfViewService> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PdfViewService pdfViewServiceColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 69;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return pdfViewServiceColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PdfViewService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(this.ColorUtilsCompanion.get());
            throw null;
        }
        PdfViewService pdfViewServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtilsCompanion.get());
        int i3 = FlutterError + 5;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return pdfViewServiceIsEnabledMessageCompanion;
    }

    public static PdfViewService IsEnabledMessageCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PdfViewService pdfViewService = (PdfViewService) Preconditions.IsEnabledMessage(PdfViewModule.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 123;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return pdfViewService;
    }
}
