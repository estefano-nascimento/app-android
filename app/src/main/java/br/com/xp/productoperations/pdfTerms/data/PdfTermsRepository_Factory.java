package br.com.xp.productoperations.pdfTerms.data;

import br.com.xp.productoperations.pdfTerms.data.service.PdfTermsService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PdfTermsRepository_Factory implements Factory<PdfTermsRepository> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<PdfTermsService> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        PdfTermsRepository pdfTermsRepositoryIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            pdfTermsRepositoryIsEnabledMessage = IsEnabledMessage();
            int i3 = 67 / 0;
        } else {
            pdfTermsRepositoryIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return pdfTermsRepositoryIsEnabledMessage;
        }
        throw null;
    }

    private PdfTermsRepository IsEnabledMessage() {
        int i = 2 % 2;
        PdfTermsRepository pdfTermsRepository = new PdfTermsRepository(this.ColorUtils.get());
        int i2 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return pdfTermsRepository;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
