package br.com.xp.productoperations.pdfTerms.presentation;

import android.content.Context;
import br.com.xp.productoperations.pdfTerms.data.service.PdfTermsService;
import br.com.xp.productoperations.pdfTerms.domain.PdfTermsContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PdfTermsModule_ProvideRepositoryFactory implements Factory<PdfTermsContract.IRepository> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<PdfTermsService> ColorUtilsCompanion;
    private final Provider<Context> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PdfTermsContract.IRepository iRepositoryColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 89;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iRepositoryColorUtils;
    }

    private PdfTermsContract.IRepository ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
            throw null;
        }
        PdfTermsContract.IRepository iRepositoryColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i3 = ColorUtils + 53;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 25 / 0;
        }
        return iRepositoryColorUtilsCompanion;
    }

    public static PdfTermsContract.IRepository ColorUtilsCompanion(PdfTermsService pdfTermsService, Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(PdfTermsModule.ColorUtils(pdfTermsService, context), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (PdfTermsContract.IRepository) objIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
