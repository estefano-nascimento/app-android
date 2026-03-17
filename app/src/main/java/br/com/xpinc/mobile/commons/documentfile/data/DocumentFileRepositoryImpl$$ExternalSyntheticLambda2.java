package br.com.xpinc.mobile.commons.documentfile.data;

import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class DocumentFileRepositoryImpl$$ExternalSyntheticLambda2 implements Callable {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    public final /* synthetic */ DocumentFileRepositoryImpl ColorUtilsCompanion;
    public final /* synthetic */ InputStream IsEnabledMessage;
    public final /* synthetic */ String IsEnabledMessageCompanion;

    @Override // java.util.concurrent.Callable
    public final Object call() throws IOException {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DocumentFileRepositoryImpl documentFileRepositoryImpl = this.ColorUtilsCompanion;
        if (i3 == 0) {
            return DocumentFileRepositoryImpl.ColorUtilsCompanion(documentFileRepositoryImpl, this.IsEnabledMessageCompanion, this.IsEnabledMessage);
        }
        DocumentFileRepositoryImpl.ColorUtilsCompanion(documentFileRepositoryImpl, this.IsEnabledMessageCompanion, this.IsEnabledMessage);
        throw null;
    }
}
