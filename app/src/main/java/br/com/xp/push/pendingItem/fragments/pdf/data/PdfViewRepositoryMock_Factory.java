package br.com.xp.push.pendingItem.fragments.pdf.data;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PdfViewRepositoryMock_Factory implements Factory<PdfViewRepositoryMock> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Context> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PdfViewRepositoryMock pdfViewRepositoryMockIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 33;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return pdfViewRepositoryMockIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PdfViewRepositoryMock IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PdfViewRepositoryMock pdfViewRepositoryMock = new PdfViewRepositoryMock(this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 35 / 0;
        }
        return pdfViewRepositoryMock;
    }
}
