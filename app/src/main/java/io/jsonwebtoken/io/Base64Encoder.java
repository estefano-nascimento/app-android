package io.jsonwebtoken.io;

/* JADX INFO: loaded from: classes10.dex */
class Base64Encoder extends Base64Support implements Encoder<byte[], String> {
    Base64Encoder() {
        super(Base64.ColorUtilsCompanion);
    }

    Base64Encoder(Base64 base64) {
        super(base64);
    }
}
