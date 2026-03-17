package com.auth0.android.provider;

import android.content.Intent;
import android.text.TextUtils;
import com.auth0.android.Auth0Exception;
import com.auth0.android.authentication.AuthenticationAPIClient;
import com.auth0.android.authentication.AuthenticationException;
import com.auth0.android.authentication.ParameterBuilder;
import com.auth0.android.callback.Callback;
import com.auth0.android.request.HttpMethod;
import com.auth0.android.request.Request;
import com.auth0.android.request.internal.GsonAdapter;
import com.auth0.android.request.internal.Jwt;
import com.auth0.android.request.internal.RequestFactory;
import com.auth0.android.result.Credentials;
import com.google.firebase.messaging.Constants;
import java.util.Arrays;
import java.util.Date;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 !2\u00020\u0001:\u0001!J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0019\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 "}, d2 = {"Lcom/auth0/android/provider/OAuthManager;", "Lcom/auth0/android/provider/ResumableManager;", "Lcom/auth0/android/provider/AuthorizeResult;", "p0", "", "ColorUtils", "(Lcom/auth0/android/provider/AuthorizeResult;)Z", "", "Ljava/lang/Long;", "FlutterError", "Lcom/auth0/android/authentication/AuthenticationAPIClient;", "IsEnabledMessage", "Lcom/auth0/android/authentication/AuthenticationAPIClient;", "IsEnabledMessageCompanion", "Lcom/auth0/android/callback/Callback;", "Lcom/auth0/android/result/Credentials;", "Lcom/auth0/android/authentication/AuthenticationException;", "Lcom/auth0/android/callback/Callback;", "", "ColorUtilsCompanion", "Ljava/lang/String;", "", "WakelockPlusApi", "Ljava/lang/Integer;", "", "ToggleMessageCompanion", "Ljava/util/Map;", "WakelockPlusApiCompanion", "Lcom/auth0/android/provider/PKCE;", "ToggleMessage", "Lcom/auth0/android/provider/PKCE;", "Messages_gKt", "I", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OAuthManager extends ResumableManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String IsEnabledMessageCompanion = "OAuthManager";

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    Long FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private String ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Callback<Credentials, AuthenticationException> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AuthenticationAPIClient IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private PKCE WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Map<String, String> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private Integer ColorUtilsCompanion;

    @Override // com.auth0.android.provider.ResumableManager
    public final boolean ColorUtils(AuthorizeResult p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        int i = this.ToggleMessageCompanion;
        int i2 = p0.IsEnabledMessage;
        boolean z = i2 == -100 || i2 == i;
        boolean z2 = p0.IsEnabledMessageCompanion() || p0.FlutterError == -1;
        if (!z || !z2) {
            return false;
        }
        if (p0.IsEnabledMessageCompanion()) {
            this.IsEnabledMessage.FlutterError(new AuthenticationException("a0.authentication_canceled", "The user closed the browser app and the authentication was canceled."));
            return true;
        }
        Intent intent = p0.ColorUtilsCompanion;
        Map<String, String> mapIsEnabledMessage = CallbackHelper.IsEnabledMessage(intent == null ? null : intent.getData());
        Intrinsics.checkNotNullExpressionValue(mapIsEnabledMessage, "");
        if (mapIsEnabledMessage.isEmpty()) {
            return false;
        }
        Intrinsics.stringPlus("The parsed CallbackURI contains the following parameters: ", mapIsEnabledMessage.keySet());
        try {
            String str = mapIsEnabledMessage.get(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
            String str2 = mapIsEnabledMessage.get("error_description");
            if (str == null) {
                String str3 = this.WakelockPlusApiCompanion.get("state");
                Intrinsics.checkNotNull(str3);
                Companion.ColorUtils(str3, mapIsEnabledMessage.get("state"));
                PKCE pkce = this.WakelockPlusApi;
                Intrinsics.checkNotNull(pkce);
                String str4 = mapIsEnabledMessage.get("code");
                Callback<Credentials, AuthenticationException> callback = new Callback<Credentials, AuthenticationException>() { // from class: com.auth0.android.provider.OAuthManager$resume$1
                    @Override // com.auth0.android.callback.Callback
                    public final /* synthetic */ void FlutterError(Auth0Exception auth0Exception) {
                        AuthenticationException authenticationException = (AuthenticationException) auth0Exception;
                        Intrinsics.checkNotNullParameter(authenticationException, "");
                        if (Intrinsics.areEqual("Unauthorized", authenticationException.ColorUtils())) {
                            String str5 = PKCE.IsEnabledMessageCompanion;
                            String str6 = this.IsEnabledMessage.IsEnabledMessageCompanion.ColorUtilsCompanion.ColorUtils;
                        }
                        this.IsEnabledMessage.IsEnabledMessage.FlutterError(authenticationException);
                    }

                    @Override // com.auth0.android.callback.Callback
                    public final /* synthetic */ void IsEnabledMessageCompanion(Credentials credentials) {
                        Credentials credentials2 = credentials;
                        Intrinsics.checkNotNullParameter(credentials2, "");
                        OAuthManager.IsEnabledMessageCompanion(this.IsEnabledMessage, credentials2.getColorUtils(), new OAuthManager$resume$1$onSuccess$1(this.IsEnabledMessage, credentials2));
                    }
                };
                AuthenticationAPIClient authenticationAPIClient = pkce.ColorUtils;
                String str5 = pkce.IsEnabledMessage;
                String str6 = pkce.ColorUtilsCompanion;
                Intrinsics.checkNotNullParameter(str4, "");
                Intrinsics.checkNotNullParameter(str5, "");
                Intrinsics.checkNotNullParameter(str6, "");
                ParameterBuilder.Companion companion = ParameterBuilder.INSTANCE;
                ParameterBuilder parameterBuilderIsEnabledMessage = ParameterBuilder.Companion.IsEnabledMessage();
                String str7 = authenticationAPIClient.ColorUtilsCompanion.ColorUtils;
                Intrinsics.checkNotNullParameter(str7, "");
                ParameterBuilder parameterBuilderFlutterError = parameterBuilderIsEnabledMessage.FlutterError("client_id", str7);
                Intrinsics.checkNotNullParameter("authorization_code", "");
                Map<String, String> map = MapsKt.toMap(parameterBuilderFlutterError.FlutterError("grant_type", "authorization_code").FlutterError("code", str4).FlutterError("redirect_uri", str6).FlutterError("code_verifier", str5).ColorUtilsCompanion);
                HttpUrl httpUrlBuild = HttpUrl.Companion.get(String.valueOf(authenticationAPIClient.ColorUtilsCompanion.IsEnabledMessageCompanion)).newBuilder().addPathSegment("oauth").addPathSegment("token").build();
                GsonAdapter gsonAdapter = new GsonAdapter(Credentials.class, authenticationAPIClient.IsEnabledMessageCompanion);
                RequestFactory<AuthenticationException> requestFactory = authenticationAPIClient.ColorUtils;
                String string = httpUrlBuild.toString();
                Intrinsics.checkNotNullParameter(string, "");
                Intrinsics.checkNotNullParameter(gsonAdapter, "");
                Request<T, U> requestIsEnabledMessage = requestFactory.IsEnabledMessage(HttpMethod.POST.INSTANCE, string, gsonAdapter, requestFactory.ColorUtils);
                requestIsEnabledMessage.IsEnabledMessage(map);
                for (Map.Entry<String, String> entry : pkce.FlutterError.entrySet()) {
                    requestIsEnabledMessage.FlutterError(entry.getKey(), entry.getValue());
                }
                requestIsEnabledMessage.ColorUtils(callback);
                return true;
            }
            if (StringsKt.equals("access_denied", str, true)) {
                if (str2 == null) {
                    str2 = "Permissions were not granted. Try again.";
                }
                throw new AuthenticationException("access_denied", str2);
            }
            if (StringsKt.equals("unauthorized", str, true)) {
                Intrinsics.checkNotNull(str2);
                throw new AuthenticationException("unauthorized", str2);
            }
            if (Intrinsics.areEqual("login_required", str)) {
                Intrinsics.checkNotNull(str2);
                throw new AuthenticationException(str, str2);
            }
            throw new AuthenticationException("a0.invalid_configuration", "The application isn't configured properly for the social connection. Please check your Auth0's application configuration");
        } catch (AuthenticationException e) {
            this.IsEnabledMessage.FlutterError(e);
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\f\u001a\u0006*\u00020\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lcom/auth0/android/provider/OAuthManager$Companion;", "", "<init>", "()V", "", "p0", "p1", "", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)V", "IsEnabledMessageCompanion", "Ljava/lang/String;", "FlutterError"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public static void ColorUtils(String p0, String p1) throws AuthenticationException {
            Intrinsics.checkNotNullParameter(p0, "");
            if (Intrinsics.areEqual(p0, p1)) {
                return;
            }
            String unused = OAuthManager.IsEnabledMessageCompanion;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(String.format("Received state doesn't match. Received %s but expected %s", Arrays.copyOf(new Object[]{p1, p0}, 2)), "");
            throw new AuthenticationException("access_denied", "The received state is invalid. Try again.");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(final OAuthManager oAuthManager, String str, final Callback callback) {
        if (TextUtils.isEmpty(str)) {
            callback.FlutterError(new TokenValidationException("ID token is required but missing", null, 2, null));
            return;
        }
        try {
            Intrinsics.checkNotNull(str);
            final Jwt jwt = new Jwt(str);
            SignatureVerifier.ColorUtils(jwt.ToggleMessage, oAuthManager.IsEnabledMessageCompanion, new Callback<SignatureVerifier, TokenValidationException>() { // from class: com.auth0.android.provider.OAuthManager$assertValidIdToken$signatureVerifierCallback$1
                @Override // com.auth0.android.callback.Callback
                public final /* synthetic */ void FlutterError(Auth0Exception auth0Exception) {
                    TokenValidationException tokenValidationException = (TokenValidationException) auth0Exception;
                    Intrinsics.checkNotNullParameter(tokenValidationException, "");
                    callback.FlutterError(tokenValidationException);
                }

                @Override // com.auth0.android.callback.Callback
                public final /* synthetic */ void IsEnabledMessageCompanion(SignatureVerifier signatureVerifier) {
                    long jCurrentTimeMillis;
                    SignatureVerifier signatureVerifier2 = signatureVerifier;
                    Intrinsics.checkNotNullParameter(signatureVerifier2, "");
                    String str2 = oAuthManager.ColorUtils;
                    Intrinsics.checkNotNull(str2);
                    IdTokenVerificationOptions idTokenVerificationOptions = new IdTokenVerificationOptions(str2, oAuthManager.IsEnabledMessageCompanion.ColorUtilsCompanion.ColorUtils, signatureVerifier2);
                    String str3 = (String) oAuthManager.WakelockPlusApiCompanion.get("max_age");
                    if (!TextUtils.isEmpty(str3)) {
                        Intrinsics.checkNotNull(str3);
                        idTokenVerificationOptions.FlutterError = Integer.valueOf(str3);
                    }
                    idTokenVerificationOptions.IsEnabledMessageCompanion = oAuthManager.ColorUtilsCompanion;
                    idTokenVerificationOptions.Messages_gKt = (String) oAuthManager.WakelockPlusApiCompanion.get("nonce");
                    Long l = oAuthManager.FlutterError;
                    if (l != null) {
                        Intrinsics.checkNotNull(l);
                        jCurrentTimeMillis = l.longValue();
                    } else {
                        jCurrentTimeMillis = System.currentTimeMillis();
                    }
                    idTokenVerificationOptions.ColorUtilsCompanion = new Date(jCurrentTimeMillis);
                    idTokenVerificationOptions.WakelockPlusApiCompanion = (String) oAuthManager.WakelockPlusApiCompanion.get("organization");
                    try {
                        new IdTokenVerifier();
                        IdTokenVerifier.ColorUtilsCompanion(jwt, idTokenVerificationOptions);
                        callback.IsEnabledMessageCompanion(null);
                    } catch (TokenValidationException e) {
                        callback.FlutterError(e);
                    }
                }
            });
        } catch (Exception e) {
            callback.FlutterError(new TokenValidationException("ID token could not be decoded", e));
        }
    }
}
