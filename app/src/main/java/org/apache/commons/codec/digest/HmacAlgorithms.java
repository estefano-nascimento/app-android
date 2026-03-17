package org.apache.commons.codec.digest;

/* JADX INFO: loaded from: classes11.dex */
public enum HmacAlgorithms {
    HMAC_MD5("HmacMD5"),
    HMAC_SHA_1("HmacSHA1"),
    HMAC_SHA_256("HmacSHA256"),
    HMAC_SHA_384("HmacSHA384"),
    HMAC_SHA_512("HmacSHA512");

    private final String ToggleMessage;

    HmacAlgorithms(String str) {
        this.ToggleMessage = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.ToggleMessage;
    }
}
