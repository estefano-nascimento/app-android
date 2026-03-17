package com.auth0.android.provider;

import com.auth0.android.Auth0Exception;
import com.auth0.android.authentication.AuthenticationAPIClient;
import com.auth0.android.authentication.AuthenticationException;
import com.auth0.android.callback.AuthenticationCallback;
import com.auth0.android.callback.Callback;
import com.auth0.android.request.HttpMethod;
import com.auth0.android.request.internal.GsonAdapter;
import com.auth0.android.request.internal.Jwt;
import com.auth0.android.request.internal.RequestFactory;
import java.security.InvalidKeyException;
import java.security.PublicKey;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes9.dex */
abstract class SignatureVerifier {
    private final List<String> FlutterError;

    protected abstract void ColorUtils(String[] strArr) throws TokenValidationException;

    SignatureVerifier(List<String> list) {
        this.FlutterError = list;
    }

    static void ColorUtils(final String str, AuthenticationAPIClient authenticationAPIClient, final Callback<SignatureVerifier, TokenValidationException> callback) {
        HttpUrl httpUrlBuild = HttpUrl.Companion.get(String.valueOf(authenticationAPIClient.ColorUtilsCompanion.IsEnabledMessageCompanion)).newBuilder().addPathSegment(".well-known").addPathSegment("jwks.json").build();
        GsonAdapter.Companion companion = GsonAdapter.INSTANCE;
        GsonAdapter gsonAdapterColorUtilsCompanion = GsonAdapter.Companion.ColorUtilsCompanion(PublicKey.class, authenticationAPIClient.IsEnabledMessageCompanion);
        RequestFactory<AuthenticationException> requestFactory = authenticationAPIClient.ColorUtils;
        String string = httpUrlBuild.toString();
        Intrinsics.checkNotNullParameter(string, "");
        Intrinsics.checkNotNullParameter(gsonAdapterColorUtilsCompanion, "");
        requestFactory.IsEnabledMessage(HttpMethod.GET.INSTANCE, string, gsonAdapterColorUtilsCompanion, requestFactory.ColorUtils).ColorUtils(new AuthenticationCallback<Map<String, PublicKey>>() { // from class: com.auth0.android.provider.SignatureVerifier.1
            @Override // com.auth0.android.callback.Callback
            public final /* synthetic */ void FlutterError(Auth0Exception auth0Exception) {
                callback.FlutterError(new TokenValidationException(String.format("Could not find a public key for kid \"%s\"", str)));
            }

            @Override // com.auth0.android.callback.Callback
            public final /* synthetic */ void IsEnabledMessageCompanion(Object obj) {
                try {
                    callback.IsEnabledMessageCompanion(new AsymmetricSignatureVerifier((PublicKey) ((Map) obj).get(str)));
                } catch (InvalidKeyException unused) {
                    callback.FlutterError(new TokenValidationException(String.format("Could not find a public key for kid \"%s\"", str)));
                }
            }
        });
    }

    final void IsEnabledMessageCompanion(Jwt jwt) throws TokenValidationException {
        String str = jwt.IsEnabledMessageCompanion;
        if (this.FlutterError.contains(str) && !"none".equalsIgnoreCase(str)) {
            ColorUtils(jwt.WakelockPlusApiCompanionExternalSyntheticLambda0);
        } else {
            if (this.FlutterError.size() != 1) {
                throw new TokenValidationException(String.format("Signature algorithm of \"%s\" is not supported. Expected the ID token to be signed with any of %s.", str, this.FlutterError));
            }
            throw new TokenValidationException(String.format("Signature algorithm of \"%s\" is not supported. Expected the ID token to be signed with %s.", str, this.FlutterError.get(0)));
        }
    }
}
