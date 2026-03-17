package io.jsonwebtoken.io;

/* JADX INFO: loaded from: classes10.dex */
class Base64Decoder extends Base64Support implements Decoder<String, byte[]> {
    Base64Decoder() {
        super(Base64.ColorUtilsCompanion);
    }

    Base64Decoder(Base64 base64) {
        super(base64);
    }
}
