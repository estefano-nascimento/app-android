package androidx.media3.common.util;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public final class AtomicFile {
    public final File FlutterError;
    public final File IsEnabledMessage;

    public final OutputStream ColorUtils() throws IOException {
        if (this.FlutterError.exists()) {
            if (!this.IsEnabledMessage.exists()) {
                if (!this.FlutterError.renameTo(this.IsEnabledMessage)) {
                    StringBuilder sb = new StringBuilder("Couldn't rename file ");
                    sb.append(this.FlutterError);
                    sb.append(" to backup file ");
                    sb.append(this.IsEnabledMessage);
                    Log.ColorUtils("AtomicFile", sb.toString());
                }
            } else {
                this.FlutterError.delete();
            }
        }
        try {
            return new AtomicFileOutputStream(this.FlutterError);
        } catch (FileNotFoundException e) {
            File parentFile = this.FlutterError.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                StringBuilder sb2 = new StringBuilder("Couldn't create ");
                sb2.append(this.FlutterError);
                throw new IOException(sb2.toString(), e);
            }
            try {
                return new AtomicFileOutputStream(this.FlutterError);
            } catch (FileNotFoundException e2) {
                StringBuilder sb3 = new StringBuilder("Couldn't create ");
                sb3.append(this.FlutterError);
                throw new IOException(sb3.toString(), e2);
            }
        }
    }

    static final class AtomicFileOutputStream extends OutputStream {
        private boolean ColorUtils = false;
        private final FileOutputStream FlutterError;

        public AtomicFileOutputStream(File file) throws FileNotFoundException {
            this.FlutterError = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            flush();
            try {
                this.FlutterError.getFD().sync();
            } catch (IOException e) {
                Log.IsEnabledMessage("AtomicFile", "Failed to sync file descriptor:", e);
            }
            this.FlutterError.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public final void flush() throws IOException {
            this.FlutterError.flush();
        }

        @Override // java.io.OutputStream
        public final void write(int i) throws IOException {
            this.FlutterError.write(i);
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr) throws IOException {
            this.FlutterError.write(bArr);
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr, int i, int i2) throws IOException {
            this.FlutterError.write(bArr, i, i2);
        }
    }
}
