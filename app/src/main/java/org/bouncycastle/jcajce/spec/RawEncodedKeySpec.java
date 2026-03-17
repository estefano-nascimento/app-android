package org.bouncycastle.jcajce.spec;

import java.security.spec.EncodedKeySpec;

/* JADX INFO: loaded from: classes11.dex */
public class RawEncodedKeySpec extends EncodedKeySpec {
    @Override // java.security.spec.EncodedKeySpec
    public String getFormat() {
        return "RAW";
    }

    public RawEncodedKeySpec(byte[] bArr) {
        super(bArr);
    }
}
