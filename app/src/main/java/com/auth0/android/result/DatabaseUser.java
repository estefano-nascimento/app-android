package com.auth0.android.result;

import com.auth0.android.request.internal.JsonRequired;
import com.google.android.gms.common.Scopes;
import com.google.gson.annotations.SerializedName;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLCredentialContract;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0005\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\f\u0010\u0006"}, d2 = {"Lcom/auth0/android/result/DatabaseUser;", "", "", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtils", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "", "FlutterError", "Z", "()Z", "ColorUtilsCompanion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DatabaseUser {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    @SerializedName("email_verified")
    private final boolean ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    @SerializedName(Scopes.EMAIL)
    @JsonRequired
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    @SerializedName(URLCredentialContract.FeedEntry.COLUMN_NAME_USERNAME)
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final boolean getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final String getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final String getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
