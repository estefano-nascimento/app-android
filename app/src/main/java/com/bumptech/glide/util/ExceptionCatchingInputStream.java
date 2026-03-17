package com.bumptech.glide.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public class ExceptionCatchingInputStream extends InputStream {
    public static final Queue<ExceptionCatchingInputStream> IsEnabledMessage = Util.IsEnabledMessageCompanion(0);
    public IOException FlutterError;
    public InputStream IsEnabledMessageCompanion;

    public static ExceptionCatchingInputStream IsEnabledMessageCompanion(InputStream inputStream) {
        ExceptionCatchingInputStream exceptionCatchingInputStreamPoll;
        Queue<ExceptionCatchingInputStream> queue = IsEnabledMessage;
        synchronized (queue) {
            exceptionCatchingInputStreamPoll = queue.poll();
        }
        if (exceptionCatchingInputStreamPoll == null) {
            exceptionCatchingInputStreamPoll = new ExceptionCatchingInputStream();
        }
        exceptionCatchingInputStreamPoll.IsEnabledMessageCompanion = inputStream;
        return exceptionCatchingInputStreamPoll;
    }

    ExceptionCatchingInputStream() {
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.IsEnabledMessageCompanion.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.IsEnabledMessageCompanion.close();
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.IsEnabledMessageCompanion.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.IsEnabledMessageCompanion.markSupported();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.IsEnabledMessageCompanion.read(bArr);
        } catch (IOException e) {
            this.FlutterError = e;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        try {
            return this.IsEnabledMessageCompanion.read(bArr, i, i2);
        } catch (IOException e) {
            this.FlutterError = e;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        synchronized (this) {
            this.IsEnabledMessageCompanion.reset();
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        try {
            return this.IsEnabledMessageCompanion.skip(j);
        } catch (IOException e) {
            this.FlutterError = e;
            return 0L;
        }
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.IsEnabledMessageCompanion.read();
        } catch (IOException e) {
            this.FlutterError = e;
            return -1;
        }
    }
}
