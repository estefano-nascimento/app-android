package androidx.documentfile.provider;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;

/* JADX INFO: loaded from: classes2.dex */
class TreeDocumentFile extends DocumentFile {
    private Uri FlutterError;
    private Context IsEnabledMessageCompanion;

    TreeDocumentFile(DocumentFile documentFile, Context context, Uri uri) {
        super(documentFile);
        this.IsEnabledMessageCompanion = context;
        this.FlutterError = uri;
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public final DocumentFile IsEnabledMessage(String str, String str2) {
        Uri uriFlutterError = FlutterError(this.IsEnabledMessageCompanion, this.FlutterError, str, str2);
        if (uriFlutterError != null) {
            return new TreeDocumentFile(this, this.IsEnabledMessageCompanion, uriFlutterError);
        }
        return null;
    }

    private static Uri FlutterError(Context context, Uri uri, String str, String str2) {
        try {
            return DocumentsContract.createDocument(context.getContentResolver(), uri, str, str2);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public final boolean ColorUtilsCompanion() {
        return DocumentsContractApi19.ColorUtils(this.IsEnabledMessageCompanion, this.FlutterError);
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public final boolean IsEnabledMessage() {
        return DocumentsContractApi19.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.FlutterError);
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public final Uri FlutterError() {
        return this.FlutterError;
    }
}
