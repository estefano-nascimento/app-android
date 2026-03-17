package io.grpc.protobuf.lite;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import io.grpc.Drainable;
import io.grpc.KnownLength;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class ProtoInputStream extends InputStream implements Drainable, KnownLength {
    final Parser<?> ColorUtils;

    @Nullable
    private ByteArrayInputStream ColorUtilsCompanion;

    @Nullable
    MessageLite IsEnabledMessageCompanion;

    ProtoInputStream(MessageLite messageLite, Parser<?> parser) {
        this.IsEnabledMessageCompanion = messageLite;
        this.ColorUtils = parser;
    }

    @Override // io.grpc.Drainable
    public final int FlutterError(OutputStream outputStream) throws IOException {
        MessageLite messageLite = this.IsEnabledMessageCompanion;
        if (messageLite != null) {
            int serializedSize = messageLite.getSerializedSize();
            this.IsEnabledMessageCompanion.writeTo(outputStream);
            this.IsEnabledMessageCompanion = null;
            return serializedSize;
        }
        ByteArrayInputStream byteArrayInputStream = this.ColorUtilsCompanion;
        if (byteArrayInputStream == null) {
            return 0;
        }
        int iColorUtils = (int) ProtoLiteUtils.ColorUtils(byteArrayInputStream, outputStream);
        this.ColorUtilsCompanion = null;
        return iColorUtils;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.IsEnabledMessageCompanion != null) {
            this.ColorUtilsCompanion = new ByteArrayInputStream(this.IsEnabledMessageCompanion.toByteArray());
            this.IsEnabledMessageCompanion = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.ColorUtilsCompanion;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read();
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        MessageLite messageLite = this.IsEnabledMessageCompanion;
        if (messageLite != null) {
            int serializedSize = messageLite.getSerializedSize();
            if (serializedSize == 0) {
                this.IsEnabledMessageCompanion = null;
                this.ColorUtilsCompanion = null;
                return -1;
            }
            if (i2 >= serializedSize) {
                CodedOutputStream codedOutputStreamNewInstance = CodedOutputStream.newInstance(bArr, i, serializedSize);
                this.IsEnabledMessageCompanion.writeTo(codedOutputStreamNewInstance);
                codedOutputStreamNewInstance.flush();
                codedOutputStreamNewInstance.checkNoSpaceLeft();
                this.IsEnabledMessageCompanion = null;
                this.ColorUtilsCompanion = null;
                return serializedSize;
            }
            this.ColorUtilsCompanion = new ByteArrayInputStream(this.IsEnabledMessageCompanion.toByteArray());
            this.IsEnabledMessageCompanion = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.ColorUtilsCompanion;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read(bArr, i, i2);
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final int available() {
        MessageLite messageLite = this.IsEnabledMessageCompanion;
        if (messageLite != null) {
            return messageLite.getSerializedSize();
        }
        ByteArrayInputStream byteArrayInputStream = this.ColorUtilsCompanion;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.available();
        }
        return 0;
    }
}
