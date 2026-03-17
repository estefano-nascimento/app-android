package br.com.xp.push.pendingItem.fragments.pdf.presentation.normal;

import android.content.Context;
import br.com.xp.push.pendingItem.fragments.pdf.data.service.PdfViewService;
import br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PdfViewModule_ProvideRepositoryFactory implements Factory<PdfViewContract.IRepository> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<PdfViewService> ColorUtilsCompanion;
    private final Provider<Context> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PdfViewContract.IRepository iRepositoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 19;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iRepositoryIsEnabledMessageCompanion;
    }

    private PdfViewContract.IRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PdfViewContract.IRepository iRepositoryColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i3 = IsEnabledMessage + 55;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return iRepositoryColorUtilsCompanion;
    }

    public static PdfViewContract.IRepository ColorUtilsCompanion(PdfViewService pdfViewService, Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PdfViewContract.IRepository iRepository = (PdfViewContract.IRepository) Preconditions.IsEnabledMessage(PdfViewModule.ColorUtilsCompanion(pdfViewService, context), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 13;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return iRepository;
        }
        throw null;
    }
}
