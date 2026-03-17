package br.com.xp.push.pendingItem.fragments.pdf.data;

import br.com.xp.push.pendingItem.fragments.pdf.data.service.PdfViewService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PdfViewRepository_Factory implements Factory<PdfViewRepository> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<PdfViewService> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private PdfViewRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PdfViewRepository pdfViewRepository = new PdfViewRepository(this.IsEnabledMessage.get());
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return pdfViewRepository;
    }
}
