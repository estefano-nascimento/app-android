package br.com.xp.productoperations.pdfTerms.data;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PdfTermsRepositoryMock_Factory implements Factory<PdfTermsRepositoryMock> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<Context> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PdfTermsRepositoryMock pdfTermsRepositoryMockFlutterError = FlutterError();
        int i4 = ColorUtils + 71;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return pdfTermsRepositoryMockFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PdfTermsRepositoryMock FlutterError() {
        int i = 2 % 2;
        PdfTermsRepositoryMock pdfTermsRepositoryMock = new PdfTermsRepositoryMock(this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return pdfTermsRepositoryMock;
    }
}
