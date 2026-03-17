package br.com.xp.productoperations.pdfTerms.domain;

import br.com.xp.productoperations.pdfTerms.domain.PdfTermsContract;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PdfTermsInteractor_Factory implements Factory<PdfTermsInteractor> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<PdfTermsContract.IRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PdfTermsInteractor pdfTermsInteractorFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 51;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return pdfTermsInteractorFlutterError;
        }
        throw null;
    }

    private PdfTermsInteractor FlutterError() {
        int i = 2 % 2;
        PdfTermsInteractor pdfTermsInteractor = new PdfTermsInteractor(this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return pdfTermsInteractor;
        }
        throw null;
    }
}
