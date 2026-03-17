package br.com.xp.productoperations.pdfTerms.presentation;

import android.content.Context;
import br.com.xp.productoperations.pdfTerms.data.service.PdfTermsService;
import br.com.xp.productoperations.pdfTerms.domain.PdfTermsContract;
import br.com.xp.productoperations.pdfTerms.presentation.PdfTermsModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PdfTermsModule_Companion_ProvideRepositoryFactory implements Factory<PdfTermsContract.IRepository> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Context> ColorUtilsCompanion;
    private final PdfTermsModule.Companion FlutterError;
    private final Provider<PdfTermsService> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        PdfTermsContract.IRepository iRepositoryFlutterError;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            iRepositoryFlutterError = FlutterError();
            int i3 = 33 / 0;
        } else {
            iRepositoryFlutterError = FlutterError();
        }
        int i4 = ColorUtils + 63;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iRepositoryFlutterError;
    }

    private PdfTermsContract.IRepository FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PdfTermsContract.IRepository iRepositoryIsEnabledMessage = IsEnabledMessage(this.FlutterError, this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessageCompanion + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 5 / 0;
        }
        return iRepositoryIsEnabledMessage;
    }

    private static PdfTermsContract.IRepository IsEnabledMessage(PdfTermsModule.Companion companion, PdfTermsService pdfTermsService, Context context) {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PdfTermsContract.IRepository iRepository = (PdfTermsContract.IRepository) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(pdfTermsService, context), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 65;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iRepository;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
