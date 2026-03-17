package com.auth0.android.authentication.storage;

import android.text.TextUtils;
import com.auth0.android.authentication.AuthenticationException;
import com.auth0.android.callback.Callback;
import com.auth0.android.request.Request;
import com.auth0.android.result.Credentials;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002"}, d2 = {"Lcom/auth0/android/authentication/storage/CredentialsManager;", "Lcom/auth0/android/authentication/storage/BaseCredentialsManager;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CredentialsManager extends BaseCredentialsManager {
    private static final Companion Companion = new Companion(null);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/auth0/android/authentication/storage/CredentialsManager$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 5, 1}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static /* synthetic */ void FlutterError(CredentialsManager credentialsManager, Callback callback, int i, String str, Map map) {
        Intrinsics.checkNotNullParameter(credentialsManager, "");
        Intrinsics.checkNotNullParameter(callback, "");
        Intrinsics.checkNotNullParameter(map, "");
        String strFlutterError = credentialsManager.getIsEnabledMessageCompanion().FlutterError("com.auth0.access_token");
        String strFlutterError2 = credentialsManager.getIsEnabledMessageCompanion().FlutterError("com.auth0.refresh_token");
        String strFlutterError3 = credentialsManager.getIsEnabledMessageCompanion().FlutterError("com.auth0.id_token");
        String strFlutterError4 = credentialsManager.getIsEnabledMessageCompanion().FlutterError("com.auth0.token_type");
        Long lIsEnabledMessageCompanion = credentialsManager.getIsEnabledMessageCompanion().IsEnabledMessageCompanion("com.auth0.expires_at");
        String strFlutterError5 = credentialsManager.getIsEnabledMessageCompanion().FlutterError("com.auth0.scope");
        Long lIsEnabledMessageCompanion2 = credentialsManager.getIsEnabledMessageCompanion().IsEnabledMessageCompanion("com.auth0.cache_expires_at");
        if (lIsEnabledMessageCompanion2 == null) {
            lIsEnabledMessageCompanion2 = lIsEnabledMessageCompanion;
        }
        if ((TextUtils.isEmpty(strFlutterError) && TextUtils.isEmpty(strFlutterError3)) || lIsEnabledMessageCompanion == null) {
            callback.FlutterError(new CredentialsManagerException("No Credentials were previously set.", null, 2, null));
            return;
        }
        Intrinsics.checkNotNull(lIsEnabledMessageCompanion2);
        boolean zIsEnabledMessageCompanion = credentialsManager.IsEnabledMessageCompanion(lIsEnabledMessageCompanion2.longValue());
        Intrinsics.checkNotNull(lIsEnabledMessageCompanion);
        long j = i;
        boolean zIsEnabledMessage = credentialsManager.IsEnabledMessage(lIsEnabledMessageCompanion.longValue(), j);
        boolean zColorUtilsCompanion = ColorUtilsCompanion(strFlutterError5, str);
        if (!zIsEnabledMessageCompanion && !zIsEnabledMessage && !zColorUtilsCompanion) {
            String str2 = strFlutterError3 != null ? strFlutterError3 : "";
            String str3 = strFlutterError != null ? strFlutterError : "";
            String str4 = strFlutterError4 != null ? strFlutterError4 : "";
            Date date = new Date(lIsEnabledMessageCompanion.longValue());
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            Intrinsics.checkNotNullParameter(str4, "");
            Intrinsics.checkNotNullParameter(date, "");
            callback.IsEnabledMessageCompanion(new Credentials(str2, str3, str4, strFlutterError2, date, strFlutterError5));
            return;
        }
        if (strFlutterError2 == null) {
            callback.FlutterError(new CredentialsManagerException("Credentials need to be renewed but no Refresh Token is available to renew them.", null, 2, null));
            return;
        }
        Request<Credentials, AuthenticationException> requestColorUtilsCompanion = credentialsManager.getFlutterError().ColorUtilsCompanion(strFlutterError2);
        requestColorUtilsCompanion.IsEnabledMessage(map);
        if (str != null) {
            requestColorUtilsCompanion.ColorUtils("scope", str);
        }
        try {
            Credentials credentialsColorUtils = requestColorUtilsCompanion.ColorUtils();
            long time = credentialsColorUtils.getIsEnabledMessageCompanion().getTime();
            if (credentialsManager.IsEnabledMessage(time, j)) {
                long jColorUtils = ((time - credentialsManager.ColorUtils()) - ((long) (i * 1000))) / (-1000);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str5 = String.format(Locale.getDefault(), "The lifetime of the renewed Access Token (%d) is less than the minTTL requested (%d). Increase the 'Token Expiration' setting of your Auth0 API in the dashboard, or request a lower minTTL.", Arrays.copyOf(new Object[]{Long.valueOf(jColorUtils), Integer.valueOf(i)}, 2));
                Intrinsics.checkNotNullExpressionValue(str5, "");
                callback.FlutterError(new CredentialsManagerException(str5, null, 2, null));
                return;
            }
            if (!TextUtils.isEmpty(credentialsColorUtils.getIsEnabledMessage())) {
                strFlutterError2 = credentialsColorUtils.getIsEnabledMessage();
            }
            Credentials credentials = new Credentials(credentialsColorUtils.getColorUtils(), credentialsColorUtils.getFlutterError(), credentialsColorUtils.getWakelockPlusApiCompanion(), strFlutterError2, credentialsColorUtils.getIsEnabledMessageCompanion(), credentialsColorUtils.getToggleMessage());
            Intrinsics.checkNotNullParameter(credentials, "");
            if (TextUtils.isEmpty(credentials.getFlutterError()) && TextUtils.isEmpty(credentials.getColorUtils())) {
                throw new CredentialsManagerException("Credentials must have a valid date of expiration and a valid access_token or id_token value.", null, 2, null);
            }
            long jColorUtils2 = credentialsManager.ColorUtils(credentials);
            credentialsManager.getIsEnabledMessageCompanion().ColorUtilsCompanion("com.auth0.access_token", credentials.getFlutterError());
            credentialsManager.getIsEnabledMessageCompanion().ColorUtilsCompanion("com.auth0.refresh_token", credentials.getIsEnabledMessage());
            credentialsManager.getIsEnabledMessageCompanion().ColorUtilsCompanion("com.auth0.id_token", credentials.getColorUtils());
            credentialsManager.getIsEnabledMessageCompanion().ColorUtilsCompanion("com.auth0.token_type", credentials.getWakelockPlusApiCompanion());
            credentialsManager.getIsEnabledMessageCompanion().IsEnabledMessageCompanion("com.auth0.expires_at", Long.valueOf(credentials.getIsEnabledMessageCompanion().getTime()));
            credentialsManager.getIsEnabledMessageCompanion().ColorUtilsCompanion("com.auth0.scope", credentials.getToggleMessage());
            credentialsManager.getIsEnabledMessageCompanion().IsEnabledMessageCompanion("com.auth0.cache_expires_at", Long.valueOf(jColorUtils2));
            callback.IsEnabledMessageCompanion(credentials);
        } catch (AuthenticationException e) {
            callback.FlutterError(new CredentialsManagerException("An error occurred while trying to use the Refresh Token to renew the Credentials.", e));
        }
    }
}
