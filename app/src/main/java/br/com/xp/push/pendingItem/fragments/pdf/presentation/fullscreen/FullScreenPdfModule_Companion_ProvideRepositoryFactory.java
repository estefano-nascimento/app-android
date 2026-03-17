package br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen;

import android.content.Context;
import br.com.xp.push.pendingItem.fragments.pdf.data.service.PdfViewService;
import br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract;
import br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen.FullScreenPdfModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class FullScreenPdfModule_Companion_ProvideRepositoryFactory implements Factory<PdfViewContract.IRepository> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final FullScreenPdfModule.Companion FlutterError;
    private final Provider<Context> IsEnabledMessage;
    private final Provider<PdfViewService> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            obj.hashCode();
            throw null;
        }
        PdfViewContract.IRepository iRepositoryColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = ColorUtils + 33;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return iRepositoryColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private PdfViewContract.IRepository ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(this.FlutterError, this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        }
        FlutterError(this.FlutterError, this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static PdfViewContract.IRepository FlutterError(FullScreenPdfModule.Companion companion, PdfViewService pdfViewService, Context context) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PdfViewContract.IRepository iRepository = (PdfViewContract.IRepository) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(pdfViewService, context), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 27;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return iRepository;
        }
        throw null;
    }
}
