package br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen;

import android.content.Context;
import br.com.xp.push.pendingItem.fragments.pdf.data.service.PdfViewService;
import br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class FullScreenPdfModule_ProvideRepositoryFactory implements Factory<PdfViewContract.IRepository> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<PdfViewService> ColorUtils;
    private final Provider<Context> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PdfViewContract.IRepository iRepositoryColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 35;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return iRepositoryColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PdfViewContract.IRepository ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        }
        FlutterError(this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PdfViewContract.IRepository FlutterError(PdfViewService pdfViewService, Context context) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(FullScreenPdfModule.ColorUtils(pdfViewService, context), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PdfViewContract.IRepository iRepository = (PdfViewContract.IRepository) objIsEnabledMessage;
        int i4 = FlutterError + 55;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 5 / 0;
        }
        return iRepository;
    }
}
