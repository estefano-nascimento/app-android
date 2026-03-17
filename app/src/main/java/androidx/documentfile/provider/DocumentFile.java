package androidx.documentfile.provider;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DocumentFile {
    private final DocumentFile IsEnabledMessageCompanion;

    public abstract boolean ColorUtilsCompanion();

    public abstract Uri FlutterError();

    public abstract DocumentFile IsEnabledMessage(String str, String str2);

    public abstract boolean IsEnabledMessage();

    DocumentFile(DocumentFile documentFile) {
        this.IsEnabledMessageCompanion = documentFile;
    }

    public static DocumentFile IsEnabledMessageCompanion(Context context, Uri uri) {
        return new TreeDocumentFile(null, context, DocumentsContract.buildDocumentUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri)));
    }
}
