package io.grpc;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public interface Codec extends Compressor, Decompressor {

    public static final class Gzip implements Codec {
        @Override // io.grpc.Compressor
        public final OutputStream ColorUtilsCompanion(OutputStream outputStream) throws IOException {
            return new GZIPOutputStream(outputStream);
        }

        @Override // io.grpc.Decompressor
        public final InputStream IsEnabledMessageCompanion(InputStream inputStream) throws IOException {
            return new GZIPInputStream(inputStream);
        }

        @Override // io.grpc.Compressor, io.grpc.Decompressor
        public final String IsEnabledMessageCompanion() {
            return "gzip";
        }
    }

    public static final class Identity implements Codec {
        public static final Codec IsEnabledMessage = new Identity();

        @Override // io.grpc.Compressor
        public final OutputStream ColorUtilsCompanion(OutputStream outputStream) {
            return outputStream;
        }

        @Override // io.grpc.Decompressor
        public final InputStream IsEnabledMessageCompanion(InputStream inputStream) {
            return inputStream;
        }

        private Identity() {
        }

        @Override // io.grpc.Compressor, io.grpc.Decompressor
        public final String IsEnabledMessageCompanion() {
            return "identity";
        }
    }
}
