package com.auth0.android.result;

import com.auth0.android.request.internal.JsonRequired;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\u0007\u0010\u0006R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\t\u0010\u0006"}, d2 = {"Lcom/auth0/android/result/Challenge;", "", "", "ColorUtilsCompanion", "Ljava/lang/String;", "IsEnabledMessage", "()Ljava/lang/String;", "FlutterError", "IsEnabledMessageCompanion", "ColorUtils"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Challenge {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    @SerializedName("binding_method")
    private final String FlutterError;

    @SerializedName("oob_code")
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    @SerializedName("challenge_type")
    @JsonRequired
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final String getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final String getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final String getFlutterError() {
        return this.FlutterError;
    }
}
