package androidx.fragment.app;

import java.io.Writer;

/* JADX INFO: loaded from: classes2.dex */
final class LogWriter extends Writer {
    private StringBuilder ColorUtils = new StringBuilder(128);
    private final String IsEnabledMessageCompanion;

    LogWriter(String str) {
        this.IsEnabledMessageCompanion = str;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        IsEnabledMessageCompanion();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        IsEnabledMessageCompanion();
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                IsEnabledMessageCompanion();
            } else {
                this.ColorUtils.append(c);
            }
        }
    }

    private void IsEnabledMessageCompanion() {
        if (this.ColorUtils.length() > 0) {
            StringBuilder sb = this.ColorUtils;
            sb.delete(0, sb.length());
        }
    }
}
