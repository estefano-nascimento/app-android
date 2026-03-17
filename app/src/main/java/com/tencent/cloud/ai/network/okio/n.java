package com.tencent.cloud.ai.network.okio;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes10.dex */
public final class n {
    public static final Logger FlutterError = Logger.getLogger(n.class.getName());

    public static w ColorUtilsCompanion(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        if (socket.getInputStream() == null) {
            throw new IOException("socket's input stream == null");
        }
        o oVar = new o(socket);
        InputStream inputStream = socket.getInputStream();
        if (inputStream != null) {
            return new b(oVar, new a(oVar, inputStream));
        }
        throw new IllegalArgumentException("in == null");
    }

    public static g IsEnabledMessage(w wVar) {
        return new r(wVar);
    }

    public static f ColorUtils(v vVar) {
        return new q(vVar);
    }

    public static v IsEnabledMessage(Socket socket) throws IOException {
        if (socket != null) {
            if (socket.getOutputStream() != null) {
                o oVar = new o(socket);
                OutputStream outputStream = socket.getOutputStream();
                if (outputStream != null) {
                    return new com.tencent.cloud.ai.network.okio.a(oVar, new m(oVar, outputStream));
                }
                throw new IllegalArgumentException("out == null");
            }
            throw new IOException("socket's output stream == null");
        }
        throw new IllegalArgumentException("socket == null");
    }

    public static w FlutterError(InputStream inputStream, x xVar) {
        if (inputStream != null) {
            return new a(xVar, inputStream);
        }
        throw new IllegalArgumentException("in == null");
    }

    public static w FlutterError(File file) {
        if (file != null) {
            return new a(new x(), new FileInputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static boolean ColorUtils(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public class a implements w {
        public final /* synthetic */ x ColorUtils;
        public final /* synthetic */ InputStream IsEnabledMessage;

        public a(x xVar, InputStream inputStream) {
            this.ColorUtils = xVar;
            this.IsEnabledMessage = inputStream;
        }

        @Override // com.tencent.cloud.ai.network.okio.w
        public final long ColorUtilsCompanion(e eVar, long j) throws IOException {
            if (j < 0) {
                StringBuilder sb = new StringBuilder("byteCount < 0: ");
                sb.append(j);
                throw new IllegalArgumentException(sb.toString());
            }
            if (j == 0) {
                return 0L;
            }
            try {
                this.ColorUtils.O_();
                s sVarColorUtils = eVar.ColorUtils(1);
                int i = this.IsEnabledMessage.read(sVarColorUtils.IsEnabledMessageCompanion, sVarColorUtils.ColorUtils, (int) Math.min(j, 8192 - sVarColorUtils.ColorUtils));
                if (i == -1) {
                    return -1L;
                }
                sVarColorUtils.ColorUtils += i;
                long j2 = i;
                eVar.IsEnabledMessage += j2;
                return j2;
            } catch (AssertionError e) {
                if (n.ColorUtils(e)) {
                    throw new IOException(e);
                }
                throw e;
            }
        }

        @Override // com.tencent.cloud.ai.network.okio.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.IsEnabledMessage.close();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("source(");
            sb.append(this.IsEnabledMessage);
            sb.append(")");
            return sb.toString();
        }

        @Override // com.tencent.cloud.ai.network.okio.w
        public final x IsEnabledMessage() {
            return this.ColorUtils;
        }
    }
}
