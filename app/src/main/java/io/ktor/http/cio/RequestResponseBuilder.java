package io.ktor.http.cio;

import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.google.common.base.Ascii;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.http.HttpMethod;
import io.ktor.utils.io.core.BytePacketBuilder;
import io.ktor.utils.io.core.ByteReadPacket;
import io.ktor.utils.io.core.Output;
import io.ktor.utils.io.core.OutputArraysJVMKt;
import io.ktor.utils.io.core.OutputKt;
import io.ktor.utils.io.core.PacketJVMKt;
import io.ktor.utils.io.core.StringsKt;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\n\u0010\u0010J\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0003J\u001d\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u0003J%\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0012¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010\"\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\u0012¢\u0006\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&"}, d2 = {"Lio/ktor/http/cio/RequestResponseBuilder;", "", "<init>", "()V", "Lio/ktor/utils/io/core/ByteReadPacket;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lio/ktor/utils/io/core/ByteReadPacket;", "Ljava/nio/ByteBuffer;", "content", "", "bytes", "(Ljava/nio/ByteBuffer;)V", "", "", "offset", "length", "([BII)V", "emptyLine", "", "name", "value", "headerLine", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", Constants.LINE, "(Ljava/lang/CharSequence;)V", "release", "Lio/ktor/http/HttpMethod;", "method", "uri", EventHubConstants.EventDataKeys.VERSION, "requestLine", "(Lio/ktor/http/HttpMethod;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "status", "statusText", "responseLine", "(Ljava/lang/CharSequence;ILjava/lang/CharSequence;)V", "Lio/ktor/utils/io/core/BytePacketBuilder;", "packet", "Lio/ktor/utils/io/core/BytePacketBuilder;"}, k = 1, mv = {1, 4, 1})
public final class RequestResponseBuilder {
    private final BytePacketBuilder packet = PacketJVMKt.BytePacketBuilder$default(0, 1, null);

    public final void responseLine(CharSequence version, int status, CharSequence statusText) {
        Intrinsics.checkNotNullParameter(version, "");
        Intrinsics.checkNotNullParameter(statusText, "");
        StringsKt.writeText$default(this.packet, version, 0, 0, (Charset) null, 14, (Object) null);
        this.packet.writeByte((byte) 32);
        StringsKt.writeText$default(this.packet, String.valueOf(status), 0, 0, (Charset) null, 14, (Object) null);
        this.packet.writeByte((byte) 32);
        StringsKt.writeText$default(this.packet, statusText, 0, 0, (Charset) null, 14, (Object) null);
        this.packet.writeByte(Ascii.CR);
        this.packet.writeByte((byte) 10);
    }

    public final void requestLine(HttpMethod method, CharSequence uri, CharSequence version) {
        Intrinsics.checkNotNullParameter(method, "");
        Intrinsics.checkNotNullParameter(uri, "");
        Intrinsics.checkNotNullParameter(version, "");
        StringsKt.writeText$default(this.packet, method.getValue(), 0, 0, (Charset) null, 14, (Object) null);
        this.packet.writeByte((byte) 32);
        StringsKt.writeText$default(this.packet, uri, 0, 0, (Charset) null, 14, (Object) null);
        this.packet.writeByte((byte) 32);
        StringsKt.writeText$default(this.packet, version, 0, 0, (Charset) null, 14, (Object) null);
        this.packet.writeByte(Ascii.CR);
        this.packet.writeByte((byte) 10);
    }

    public final void line(CharSequence line) {
        Intrinsics.checkNotNullParameter(line, "");
        this.packet.append(line);
        this.packet.writeByte(Ascii.CR);
        this.packet.writeByte((byte) 10);
    }

    public final void bytes(byte[] content, int offset, int length) {
        Intrinsics.checkNotNullParameter(content, "");
        OutputKt.writeFully((Output) this.packet, content, offset, length);
    }

    public final void bytes(ByteBuffer content) {
        Intrinsics.checkNotNullParameter(content, "");
        OutputArraysJVMKt.writeFully(this.packet, content);
    }

    public final void headerLine(CharSequence name, CharSequence value) {
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(value, "");
        this.packet.append(name);
        this.packet.append((CharSequence) ": ");
        this.packet.append(value);
        this.packet.writeByte(Ascii.CR);
        this.packet.writeByte((byte) 10);
    }

    public final void emptyLine() {
        this.packet.writeByte(Ascii.CR);
        this.packet.writeByte((byte) 10);
    }

    public final ByteReadPacket build() {
        return this.packet.build();
    }

    public final void release() {
        this.packet.release();
    }

    public static /* synthetic */ void bytes$default(RequestResponseBuilder requestResponseBuilder, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        requestResponseBuilder.bytes(bArr, i, i2);
    }
}
