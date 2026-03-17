package androidx.documentfile.provider;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: loaded from: classes6.dex */
class SingleDocumentFile extends DocumentFile {
    private Context ColorUtilsCompanion;
    private Uri IsEnabledMessage;

    @Override // androidx.documentfile.provider.DocumentFile
    public final DocumentFile IsEnabledMessage(String str, String str2) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public final boolean ColorUtilsCompanion() {
        return DocumentsContractApi19.ColorUtils(this.ColorUtilsCompanion, this.IsEnabledMessage);
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public final boolean IsEnabledMessage() {
        return DocumentsContractApi19.IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.IsEnabledMessage);
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public final Uri FlutterError() {
        return this.IsEnabledMessage;
    }
}
