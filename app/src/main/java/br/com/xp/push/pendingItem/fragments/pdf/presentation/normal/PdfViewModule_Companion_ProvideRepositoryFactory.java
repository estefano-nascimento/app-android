package br.com.xp.push.pendingItem.fragments.pdf.presentation.normal;

import android.content.Context;
import br.com.xp.push.pendingItem.fragments.pdf.data.service.PdfViewService;
import br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract;
import br.com.xp.push.pendingItem.fragments.pdf.presentation.normal.PdfViewModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PdfViewModule_Companion_ProvideRepositoryFactory implements Factory<PdfViewContract.IRepository> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<PdfViewService> ColorUtils;
    private final Provider<Context> ColorUtilsCompanion;
    private final PdfViewModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        PdfViewContract.IRepository iRepositoryColorUtils = ColorUtils();
        int i3 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return iRepositoryColorUtils;
    }

    private PdfViewContract.IRepository ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PdfViewContract.IRepository iRepositoryFlutterError = FlutterError(this.FlutterError, this.ColorUtils.get(), this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iRepositoryFlutterError;
    }

    private static PdfViewContract.IRepository FlutterError(PdfViewModule.Companion companion, PdfViewService pdfViewService, Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PdfViewContract.IRepository iRepository = (PdfViewContract.IRepository) Preconditions.IsEnabledMessage(companion.FlutterError(pdfViewService, context), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iRepository;
    }
}
