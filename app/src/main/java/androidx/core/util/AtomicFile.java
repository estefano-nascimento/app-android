package androidx.core.util;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class AtomicFile {
    public final File ColorUtilsCompanion;
    public final File FlutterError;
    private final File IsEnabledMessageCompanion;

    public AtomicFile(File file) {
        this.FlutterError = file;
        StringBuilder sb = new StringBuilder();
        sb.append(file.getPath());
        sb.append(".new");
        this.ColorUtilsCompanion = new File(sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(file.getPath());
        sb2.append(".bak");
        this.IsEnabledMessageCompanion = new File(sb2.toString());
    }

    public final FileOutputStream IsEnabledMessageCompanion() throws IOException {
        if (this.IsEnabledMessageCompanion.exists()) {
            File file = this.IsEnabledMessageCompanion;
            File file2 = this.FlutterError;
            if (file2.isDirectory()) {
                file2.delete();
            }
            file.renameTo(file2);
        }
        try {
            return new FileOutputStream(this.ColorUtilsCompanion);
        } catch (FileNotFoundException unused) {
            if (!this.ColorUtilsCompanion.getParentFile().mkdirs()) {
                StringBuilder sb = new StringBuilder("Failed to create directory for ");
                sb.append(this.ColorUtilsCompanion);
                throw new IOException(sb.toString());
            }
            try {
                return new FileOutputStream(this.ColorUtilsCompanion);
            } catch (FileNotFoundException e) {
                StringBuilder sb2 = new StringBuilder("Failed to create new file ");
                sb2.append(this.ColorUtilsCompanion);
                throw new IOException(sb2.toString(), e);
            }
        }
    }

    public static boolean FlutterError(FileOutputStream fileOutputStream) {
        try {
            fileOutputStream.getFD().sync();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public static void FlutterError(File file, File file2) {
        if (file2.isDirectory()) {
            file2.delete();
        }
        file.renameTo(file2);
    }
}
