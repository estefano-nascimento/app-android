package com.auth0.android.authentication;

import android.text.TextUtils;
import com.auth0.android.Auth0Exception;
import com.google.firebase.messaging.Constants;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u000b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u001d\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0007B\u001b\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\tB'\b\u0016\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\u0004\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\fJ\r\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u001e\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R$\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lcom/auth0/android/authentication/AuthenticationException;", "Lcom/auth0/android/Auth0Exception;", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;Lcom/auth0/android/Auth0Exception;)V", "", "(Ljava/lang/String;I)V", "", "", "(Ljava/util/Map;I)V", "ColorUtils", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ColorUtilsCompanion", "FlutterError", "I", "IsEnabledMessage", "Ljava/util/Map;", "Companion_"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AuthenticationException extends Auth0Exception {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private String ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Map<String, ? extends Object> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private String ColorUtilsCompanion;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AuthenticationException(String str, String str2) {
        this("An error occurred when trying to authenticate with the server.", null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.ColorUtilsCompanion = str;
        this.ColorUtils = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticationException(String str, Auth0Exception auth0Exception) {
        super(str, auth0Exception);
        Intrinsics.checkNotNullParameter(str, "");
    }

    public /* synthetic */ AuthenticationException(String str, Auth0Exception auth0Exception, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : auth0Exception);
    }

    public AuthenticationException(String str, int i) {
        this("An error occurred when trying to authenticate with the server.", null, 2, 0 == true ? 1 : 0);
        this.ColorUtilsCompanion = str != null ? "a0.sdk.internal_error.plain" : "a0.sdk.internal_error.empty";
        this.ColorUtils = str == null ? "Empty response body" : str;
        this.IsEnabledMessage = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AuthenticationException(Map<String, ? extends Object> map, int i) {
        this("An error occurred when trying to authenticate with the server.", null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(map, "");
        this.IsEnabledMessage = i;
        this.FlutterError = map;
        String str = (String) map.get(map.containsKey(Constants.IPC_BUNDLE_KEY_SEND_ERROR) ? Constants.IPC_BUNDLE_KEY_SEND_ERROR : "code");
        String str2 = "a0.sdk.internal_error.unknown";
        this.ColorUtilsCompanion = str == null ? "a0.sdk.internal_error.unknown" : str;
        if (!map.containsKey("description")) {
            this.ColorUtils = (String) map.get("error_description");
            String str3 = this.ColorUtilsCompanion;
            if (str3 != null) {
                Intrinsics.checkNotNull(str3);
                str2 = str3;
            }
            if (!Intrinsics.areEqual("invalid_request", str2) || Intrinsics.areEqual("OIDC conformant clients cannot use /oauth/access_token", ColorUtils())) {
                return;
            }
            Intrinsics.areEqual("OIDC conformant clients cannot use /oauth/ro", ColorUtils());
            return;
        }
        Object obj = map.get("description");
        if (obj instanceof String) {
            this.ColorUtils = (String) obj;
            return;
        }
        if ((obj instanceof Map) && Intrinsics.areEqual("invalid_password", this.ColorUtilsCompanion)) {
            Map<String, ? extends Object> map2 = this.FlutterError;
            Intrinsics.checkNotNull(map2);
            if (Intrinsics.areEqual("PasswordStrengthError", map2.get("name"))) {
                this.ColorUtils = new PasswordStrengthErrorParser((Map) obj).IsEnabledMessageCompanion;
            }
        }
    }

    public final String ColorUtils() {
        if (!TextUtils.isEmpty(this.ColorUtils)) {
            String str = this.ColorUtils;
            Intrinsics.checkNotNull(str);
            return str;
        }
        String str2 = this.ColorUtilsCompanion;
        String str3 = "a0.sdk.internal_error.unknown";
        if (str2 != null) {
            Intrinsics.checkNotNull(str2);
        } else {
            str2 = "a0.sdk.internal_error.unknown";
        }
        if (!Intrinsics.areEqual("a0.sdk.internal_error.unknown", str2)) {
            return "Failed with unknown error";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Object[] objArr = new Object[1];
        String str4 = this.ColorUtilsCompanion;
        if (str4 != null) {
            Intrinsics.checkNotNull(str4);
            str3 = str4;
        }
        objArr[0] = str3;
        String str5 = String.format("Received error with code %s", Arrays.copyOf(objArr, 1));
        Intrinsics.checkNotNullExpressionValue(str5, "");
        return str5;
    }
}
