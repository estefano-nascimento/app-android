package androidx.core.util;

import java.io.Writer;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class LogWriter extends Writer {
    private final String ColorUtils;
    private StringBuilder FlutterError;

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        IsEnabledMessage();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        IsEnabledMessage();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                IsEnabledMessage();
            } else {
                this.FlutterError.append(c);
            }
        }
    }

    private void IsEnabledMessage() {
        if (this.FlutterError.length() > 0) {
            StringBuilder sb = this.FlutterError;
            sb.delete(0, sb.length());
        }
    }
}
