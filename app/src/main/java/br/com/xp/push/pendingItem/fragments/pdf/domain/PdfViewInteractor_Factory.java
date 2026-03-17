package br.com.xp.push.pendingItem.fragments.pdf.domain;

import br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PdfViewInteractor_Factory implements Factory<PdfViewInteractor> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<PdfViewContract.IRepository> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PdfViewInteractor pdfViewInteractorIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 49;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 36 / 0;
        }
        return pdfViewInteractorIsEnabledMessage;
    }

    private PdfViewInteractor IsEnabledMessage() {
        int i = 2 % 2;
        PdfViewInteractor pdfViewInteractor = new PdfViewInteractor(this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return pdfViewInteractor;
    }
}
