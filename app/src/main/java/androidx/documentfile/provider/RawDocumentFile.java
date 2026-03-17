package androidx.documentfile.provider;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
class RawDocumentFile extends DocumentFile {
    private File FlutterError;

    private RawDocumentFile(DocumentFile documentFile, File file) {
        super(documentFile);
        this.FlutterError = file;
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public final DocumentFile IsEnabledMessage(String str, String str2) {
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
        if (extensionFromMimeType != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append(".");
            sb.append(extensionFromMimeType);
            str2 = sb.toString();
        }
        File file = new File(this.FlutterError, str2);
        try {
            file.createNewFile();
            return new RawDocumentFile(this, file);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public final Uri FlutterError() {
        return Uri.fromFile(this.FlutterError);
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public final boolean ColorUtilsCompanion() {
        return this.FlutterError.canWrite();
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public final boolean IsEnabledMessage() {
        return this.FlutterError.exists();
    }
}
