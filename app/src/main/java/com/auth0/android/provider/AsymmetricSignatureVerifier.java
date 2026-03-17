package com.auth0.android.provider;

import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.util.Collections;

/* JADX INFO: loaded from: classes9.dex */
class AsymmetricSignatureVerifier extends SignatureVerifier {
    private Signature ColorUtils;

    AsymmetricSignatureVerifier(PublicKey publicKey) throws InvalidKeyException {
        super(Collections.singletonList("RS256"));
        try {
            Signature signature = Signature.getInstance("SHA256withRSA");
            this.ColorUtils = signature;
            signature.initVerify(publicKey);
        } catch (NoSuchAlgorithmException unused) {
        }
    }

    @Override // com.auth0.android.provider.SignatureVerifier
    protected final void ColorUtils(String[] strArr) throws TokenValidationException {
        StringBuilder sb = new StringBuilder();
        sb.append(strArr[0]);
        sb.append(".");
        sb.append(strArr[1]);
        byte[] bytes = sb.toString().getBytes(StandardCharsets.UTF_8);
        try {
            byte[] bArrDecode = Base64.decode(strArr[2], 10);
            this.ColorUtils.update(bytes);
            if (this.ColorUtils.verify(bArrDecode)) {
                return;
            }
        } catch (Exception unused) {
        }
        throw new TokenValidationException("Invalid ID token signature.");
    }
}
