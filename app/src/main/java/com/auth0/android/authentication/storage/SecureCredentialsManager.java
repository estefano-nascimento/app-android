package com.auth0.android.authentication.storage;

import android.text.TextUtils;
import android.util.Base64;
import androidx.view.result.ActivityResult;
import com.auth0.android.authentication.AuthenticationException;
import com.auth0.android.callback.Callback;
import com.auth0.android.request.Request;
import com.auth0.android.result.Credentials;
import com.auth0.android.result.OptionalCredentials;
import com.google.gson.Gson;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR$\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0016\u0010\r\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\nR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0015\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001b"}, d2 = {"Lcom/auth0/android/authentication/storage/SecureCredentialsManager;", "Lcom/auth0/android/authentication/storage/BaseCredentialsManager;", "", "FlutterError", "()V", "Lcom/auth0/android/result/Credentials;", "p0", "ColorUtilsCompanion", "(Lcom/auth0/android/result/Credentials;)V", "", "I", "IsEnabledMessageCompanion", "Lcom/auth0/android/authentication/storage/CryptoUtil;", "IsEnabledMessage", "Lcom/auth0/android/authentication/storage/CryptoUtil;", "ColorUtils", "Lcom/auth0/android/callback/Callback;", "Lcom/auth0/android/authentication/storage/CredentialsManagerException;", "Lcom/auth0/android/callback/Callback;", "Lcom/google/gson/Gson;", "Lcom/google/gson/Gson;", "ToggleMessage", "", "WakelockPlusApi", "Ljava/lang/String;", "WakelockPlusApiCompanion", "Ljava/util/concurrent/Executor;", "Ljava/util/concurrent/Executor;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SecureCredentialsManager extends BaseCredentialsManager {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;
    private final Gson FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CryptoUtil ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Callback<Credentials, CredentialsManagerException> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private String WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Executor ToggleMessage;
    private static final String ColorUtils = "SecureCredentialsManager";

    private void ColorUtilsCompanion(Credentials p0) throws CredentialsManagerException {
        synchronized (this) {
            Intrinsics.checkNotNullParameter(p0, "");
            if (TextUtils.isEmpty(p0.getFlutterError()) && TextUtils.isEmpty(p0.getColorUtils())) {
                throw new CredentialsManagerException("Credentials must have a valid date of expiration and a valid access_token or id_token value.", null, 2, null);
            }
            long jColorUtils = ColorUtils(p0);
            String json = this.FlutterError.toJson(p0);
            boolean zIsEmpty = TextUtils.isEmpty(p0.getIsEnabledMessage());
            try {
                try {
                    CryptoUtil cryptoUtil = this.ColorUtils;
                    Intrinsics.checkNotNullExpressionValue(json, "");
                    byte[] bytes = json.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "");
                    getIsEnabledMessageCompanion().ColorUtilsCompanion("com.auth0.credentials", Base64.encodeToString(cryptoUtil.ColorUtils(bytes), 0));
                    getIsEnabledMessageCompanion().IsEnabledMessageCompanion("com.auth0.credentials_access_token_expires_at", Long.valueOf(p0.getIsEnabledMessageCompanion().getTime()));
                    getIsEnabledMessageCompanion().IsEnabledMessageCompanion("com.auth0.credentials_expires_at", Long.valueOf(jColorUtils));
                    getIsEnabledMessageCompanion().FlutterError("com.auth0.credentials_can_refresh", Boolean.valueOf(!zIsEmpty));
                } catch (CryptoException e) {
                    FlutterError();
                    throw new CredentialsManagerException("A change on the Lock Screen security settings have deemed the encryption keys invalid and have been recreated. Please try saving the credentials again.", e);
                }
            } catch (IncompatibleDeviceException e2) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("This device is not compatible with the %s class.", Arrays.copyOf(new Object[]{"SecureCredentialsManager"}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "");
                throw new CredentialsManagerException(str, e2);
            }
        }
    }

    private void FlutterError() {
        getIsEnabledMessageCompanion().IsEnabledMessage("com.auth0.credentials");
        getIsEnabledMessageCompanion().IsEnabledMessage("com.auth0.credentials_access_token_expires_at");
        getIsEnabledMessageCompanion().IsEnabledMessage("com.auth0.credentials_expires_at");
        getIsEnabledMessageCompanion().IsEnabledMessage("com.auth0.credentials_can_refresh");
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SecureCredentialsManager secureCredentialsManager, Callback callback, int i, String str, Map map) {
        Intrinsics.checkNotNullParameter(secureCredentialsManager, "");
        Intrinsics.checkNotNullParameter(callback, "");
        Intrinsics.checkNotNullParameter(map, "");
        try {
            byte[] bArrIsEnabledMessage = secureCredentialsManager.ColorUtils.IsEnabledMessage(Base64.decode(secureCredentialsManager.getIsEnabledMessageCompanion().FlutterError("com.auth0.credentials"), 0));
            Intrinsics.checkNotNullExpressionValue(bArrIsEnabledMessage, "");
            OptionalCredentials optionalCredentials = (OptionalCredentials) secureCredentialsManager.FlutterError.fromJson(new String(bArrIsEnabledMessage, Charsets.UTF_8), OptionalCredentials.class);
            String isEnabledMessage = optionalCredentials.getIsEnabledMessage();
            String str2 = isEnabledMessage == null ? "" : isEnabledMessage;
            String colorUtils = optionalCredentials.getColorUtils();
            String str3 = colorUtils == null ? "" : colorUtils;
            String wakelockPlusApi = optionalCredentials.getWakelockPlusApi();
            String str4 = wakelockPlusApi == null ? "" : wakelockPlusApi;
            String colorUtilsCompanion = optionalCredentials.getColorUtilsCompanion();
            Date flutterError = optionalCredentials.getFlutterError();
            if (flutterError == null) {
                flutterError = new Date();
            }
            Credentials credentials = new Credentials(str2, str3, str4, colorUtilsCompanion, flutterError, optionalCredentials.getIsEnabledMessageCompanion());
            Long lIsEnabledMessageCompanion = secureCredentialsManager.getIsEnabledMessageCompanion().IsEnabledMessageCompanion("com.auth0.credentials_expires_at");
            long time = credentials.getIsEnabledMessageCompanion().getTime();
            if ((TextUtils.isEmpty(credentials.getFlutterError()) && TextUtils.isEmpty(credentials.getColorUtils())) || lIsEnabledMessageCompanion == null) {
                callback.FlutterError(new CredentialsManagerException("No Credentials were previously set.", null, 2, null));
                secureCredentialsManager.ColorUtilsCompanion = null;
                return;
            }
            Intrinsics.checkNotNull(lIsEnabledMessageCompanion);
            boolean zIsEnabledMessageCompanion = secureCredentialsManager.IsEnabledMessageCompanion(lIsEnabledMessageCompanion.longValue());
            long j = i;
            boolean zIsEnabledMessage = secureCredentialsManager.IsEnabledMessage(time, j);
            boolean zColorUtilsCompanion = ColorUtilsCompanion(credentials.getToggleMessage(), str);
            if (!zIsEnabledMessageCompanion && !zIsEnabledMessage && !zColorUtilsCompanion) {
                callback.IsEnabledMessageCompanion(credentials);
                secureCredentialsManager.ColorUtilsCompanion = null;
                return;
            }
            if (credentials.getIsEnabledMessage() == null) {
                callback.FlutterError(new CredentialsManagerException("No Credentials were previously set.", null, 2, null));
                secureCredentialsManager.ColorUtilsCompanion = null;
                return;
            }
            Request<Credentials, AuthenticationException> requestColorUtilsCompanion = secureCredentialsManager.getFlutterError().ColorUtilsCompanion(credentials.getIsEnabledMessage());
            requestColorUtilsCompanion.IsEnabledMessage(map);
            if (str != null) {
                requestColorUtilsCompanion.ColorUtils("scope", str);
            }
            try {
                Credentials credentialsColorUtils = requestColorUtilsCompanion.ColorUtils();
                long time2 = credentialsColorUtils.getIsEnabledMessageCompanion().getTime();
                if (!secureCredentialsManager.IsEnabledMessage(time2, j)) {
                    Credentials credentials2 = new Credentials(credentialsColorUtils.getColorUtils(), credentialsColorUtils.getFlutterError(), credentialsColorUtils.getWakelockPlusApiCompanion(), TextUtils.isEmpty(credentialsColorUtils.getIsEnabledMessage()) ? credentials.getIsEnabledMessage() : credentialsColorUtils.getIsEnabledMessage(), credentialsColorUtils.getIsEnabledMessageCompanion(), credentialsColorUtils.getToggleMessage());
                    secureCredentialsManager.ColorUtilsCompanion(credentials2);
                    callback.IsEnabledMessageCompanion(credentials2);
                    secureCredentialsManager.ColorUtilsCompanion = null;
                    return;
                }
                long jColorUtils = ((time2 - secureCredentialsManager.ColorUtils()) - ((long) (i * 1000))) / (-1000);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str5 = String.format(Locale.getDefault(), "The lifetime of the renewed Access Token (%d) is less than the minTTL requested (%d). Increase the 'Token Expiration' setting of your Auth0 API in the dashboard, or request a lower minTTL.", Arrays.copyOf(new Object[]{Long.valueOf(jColorUtils), Integer.valueOf(i)}, 2));
                Intrinsics.checkNotNullExpressionValue(str5, "");
                callback.FlutterError(new CredentialsManagerException(str5, null, 2, null));
                secureCredentialsManager.ColorUtilsCompanion = null;
            } catch (AuthenticationException e) {
                callback.FlutterError(new CredentialsManagerException("An error occurred while trying to use the Refresh Token to renew the Credentials.", e));
                secureCredentialsManager.ColorUtilsCompanion = null;
            }
        } catch (IncompatibleDeviceException e2) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str6 = String.format("This device is not compatible with the %s class.", Arrays.copyOf(new Object[]{"SecureCredentialsManager"}, 1));
            Intrinsics.checkNotNullExpressionValue(str6, "");
            callback.FlutterError(new CredentialsManagerException(str6, e2));
            secureCredentialsManager.ColorUtilsCompanion = null;
        } catch (CryptoException e3) {
            secureCredentialsManager.FlutterError();
            callback.FlutterError(new CredentialsManagerException("A change on the Lock Screen security settings have deemed the encryption keys invalid and have been recreated. Any previously stored content is now lost. Please try saving the credentials again.", e3));
            secureCredentialsManager.ColorUtilsCompanion = null;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(final SecureCredentialsManager secureCredentialsManager, ActivityResult activityResult) {
        Callback<Credentials, CredentialsManagerException> callback;
        Intrinsics.checkNotNullParameter(secureCredentialsManager, "");
        int i = secureCredentialsManager.IsEnabledMessageCompanion;
        int resultCode = activityResult.getResultCode();
        if (i != secureCredentialsManager.IsEnabledMessageCompanion || (callback = secureCredentialsManager.ColorUtilsCompanion) == null) {
            return;
        }
        if (resultCode != -1) {
            Intrinsics.checkNotNull(callback);
            callback.FlutterError(new CredentialsManagerException("The user didn't pass the authentication challenge.", null, 2, null));
            secureCredentialsManager.ColorUtilsCompanion = null;
        } else {
            final String str = secureCredentialsManager.WakelockPlusApiCompanion;
            final int i2 = secureCredentialsManager.IsEnabledMessage;
            final Map mapEmptyMap = MapsKt.emptyMap();
            final Callback<Credentials, CredentialsManagerException> callback2 = secureCredentialsManager.ColorUtilsCompanion;
            Intrinsics.checkNotNull(callback2);
            secureCredentialsManager.ToggleMessage.execute(new Runnable() { // from class: com.auth0.android.authentication.storage.SecureCredentialsManager$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    SecureCredentialsManager.IsEnabledMessageCompanion(this.FlutterError, callback2, i2, str, mapEmptyMap);
                }
            });
        }
    }
}
