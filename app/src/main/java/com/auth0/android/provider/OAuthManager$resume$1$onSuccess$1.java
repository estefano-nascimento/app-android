package com.auth0.android.provider;

import android.content.Context;
import android.media.AudioManager;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.auth0.android.Auth0Exception;
import com.auth0.android.authentication.AuthenticationException;
import com.auth0.android.callback.Callback;
import com.auth0.android.result.Credentials;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/auth0/android/provider/OAuthManager$resume$1$onSuccess$1;", "Lcom/auth0/android/callback/Callback;", "Ljava/lang/Void;", "Lcom/auth0/android/Auth0Exception;", "p0", "", "FlutterError", "(Lcom/auth0/android/Auth0Exception;)V"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OAuthManager$resume$1$onSuccess$1 implements Callback<Void, Auth0Exception> {
    public static int ColorUtils;
    public static int IsEnabledMessage;
    final /* synthetic */ OAuthManager ColorUtilsCompanion;
    final /* synthetic */ Credentials IsEnabledMessageCompanion;

    OAuthManager$resume$1$onSuccess$1(OAuthManager oAuthManager, Credentials credentials) {
        this.ColorUtilsCompanion = oAuthManager;
        this.IsEnabledMessageCompanion = credentials;
    }

    @Override // com.auth0.android.callback.Callback
    public final /* synthetic */ void IsEnabledMessageCompanion(Void r2) {
        this.ColorUtilsCompanion.IsEnabledMessage.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
    }

    @Override // com.auth0.android.callback.Callback
    public final void FlutterError(Auth0Exception p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.IsEnabledMessage.FlutterError(new AuthenticationException("Could not verify the ID token", p0));
    }

    public static int ColorUtilsCompanion() {
        int i = ColorUtils;
        int i2 = i % 5785177;
        ColorUtils = i + 1;
        if (i2 != 0) {
            return IsEnabledMessage;
        }
        int streamMaxVolume = ((AudioManager) ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getSystemService(MimeTypes.BASE_TYPE_AUDIO)).getStreamMaxVolume(3);
        IsEnabledMessage = streamMaxVolume;
        return streamMaxVolume;
    }
}
