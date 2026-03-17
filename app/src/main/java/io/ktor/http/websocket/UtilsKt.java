package io.ktor.http.websocket;

import io.ktor.util.Base64Kt;
import io.ktor.util.CryptoKt;
import io.ktor.utils.io.charsets.CharsetJVMKt;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u0015\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005"}, d2 = {"", "nonce", "websocketServerAccept", "(Ljava/lang/String;)Ljava/lang/String;", "WEBSOCKET_SERVER_ACCEPT_TAIL", "Ljava/lang/String;"}, k = 2, mv = {1, 4, 1})
public final class UtilsKt {
    private static final String WEBSOCKET_SERVER_ACCEPT_TAIL = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";

    public static final String websocketServerAccept(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        StringBuilder sb = new StringBuilder();
        sb.append(StringsKt.trim((CharSequence) str).toString());
        sb.append(WEBSOCKET_SERVER_ACCEPT_TAIL);
        String string = sb.toString();
        Charset charsetForName = Charset.forName("ISO_8859_1");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "");
        CharsetEncoder charsetEncoderNewEncoder = charsetForName.newEncoder();
        Intrinsics.checkNotNullExpressionValue(charsetEncoderNewEncoder, "");
        return Base64Kt.encodeBase64(CryptoKt.sha1(CharsetJVMKt.encodeToByteArray(charsetEncoderNewEncoder, string, 0, string.length())));
    }
}
