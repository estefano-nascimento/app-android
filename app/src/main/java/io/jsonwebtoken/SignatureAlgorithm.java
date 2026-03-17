package io.jsonwebtoken;

import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public enum SignatureAlgorithm {
    NONE("none", "No digital signature or MAC performed", CoreConstants.Wrapper.Name.NONE, null, false, 0, 0),
    HS256("HS256", "HMAC using SHA-256", "HMAC", "HmacSHA256", true, 256, 256, "1.2.840.113549.2.9"),
    HS384("HS384", "HMAC using SHA-384", "HMAC", "HmacSHA384", true, 384, 384, "1.2.840.113549.2.10"),
    HS512("HS512", "HMAC using SHA-512", "HMAC", "HmacSHA512", true, 512, 512, "1.2.840.113549.2.11"),
    RS256("RS256", "RSASSA-PKCS-v1_5 using SHA-256", "RSA", "SHA256withRSA", true, 256, 2048),
    RS384("RS384", "RSASSA-PKCS-v1_5 using SHA-384", "RSA", "SHA384withRSA", true, 384, 2048),
    RS512("RS512", "RSASSA-PKCS-v1_5 using SHA-512", "RSA", "SHA512withRSA", true, 512, 2048),
    ES256("ES256", "ECDSA using P-256 and SHA-256", "ECDSA", "SHA256withECDSA", true, 256, 256),
    ES384("ES384", "ECDSA using P-384 and SHA-384", "ECDSA", "SHA384withECDSA", true, 384, 384),
    ES512("ES512", "ECDSA using P-521 and SHA-512", "ECDSA", "SHA512withECDSA", true, 512, 521),
    PS256("PS256", "RSASSA-PSS using SHA-256 and MGF1 with SHA-256", "RSA", "RSASSA-PSS", false, 256, 2048),
    PS384("PS384", "RSASSA-PSS using SHA-384 and MGF1 with SHA-384", "RSA", "RSASSA-PSS", false, 384, 2048),
    PS512("PS512", "RSASSA-PSS using SHA-512 and MGF1 with SHA-512", "RSA", "RSASSA-PSS", false, 512, 2048);

    private static final List<SignatureAlgorithm> ICustomTabsCallbackDefault;
    private static final List<SignatureAlgorithm> WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final String CoroutineDebuggingKt;
    private final String ICustomTabsCallback;
    private final String ICustomTabsCallbackStub;

    @Deprecated
    private final String ICustomTabsCallback_Parcel;
    private final int ICustomTabsService;
    private final boolean ICustomTabsServiceDefault;
    private final int _BOUNDARY;
    private final String _CREATION;

    static {
        SignatureAlgorithm signatureAlgorithm = HS256;
        SignatureAlgorithm signatureAlgorithm2 = HS384;
        SignatureAlgorithm signatureAlgorithm3 = HS512;
        SignatureAlgorithm signatureAlgorithm4 = ES256;
        SignatureAlgorithm signatureAlgorithm5 = ES384;
        SignatureAlgorithm signatureAlgorithm6 = ES512;
        ICustomTabsCallbackDefault = Collections.unmodifiableList(Arrays.asList(signatureAlgorithm3, signatureAlgorithm2, signatureAlgorithm));
        WakelockPlusApiCompanionExternalSyntheticLambda1 = Collections.unmodifiableList(Arrays.asList(signatureAlgorithm6, signatureAlgorithm5, signatureAlgorithm4));
    }

    SignatureAlgorithm(String str, String str2, String str3, String str4, boolean z, int i, int i2) {
        this(str, str2, str3, str4, z, i, i2, str4);
    }

    SignatureAlgorithm(String str, String str2, String str3, String str4, boolean z, int i, int i2, String str5) {
        this.ICustomTabsCallbackStub = str;
        this._CREATION = str2;
        this.CoroutineDebuggingKt = str3;
        this.ICustomTabsCallback = str4;
        this.ICustomTabsServiceDefault = z;
        this._BOUNDARY = i;
        this.ICustomTabsService = i2;
        this.ICustomTabsCallback_Parcel = str5;
    }
}
