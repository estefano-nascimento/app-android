package com.auth0.android.management;

import com.auth0.android.Auth0Exception;
import com.google.firebase.messaging.Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u000b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001b\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u001d\b\u0016\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0006\u0010\nB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u000bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u001e\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R$\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013"}, d2 = {"Lcom/auth0/android/management/ManagementException;", "Lcom/auth0/android/Auth0Exception;", "", "p0", "", "p1", "<init>", "(Ljava/lang/String;I)V", "", "", "(Ljava/util/Map;)V", "(Ljava/lang/String;Lcom/auth0/android/Auth0Exception;)V", "FlutterError", "Ljava/lang/String;", "ColorUtilsCompanion", "IsEnabledMessage", "IsEnabledMessageCompanion", "ColorUtils", "I", "Ljava/util/Map;", "Companion_"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ManagementException extends Auth0Exception {
    private static final Companion_ Companion_ = new Companion_(null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Map<String, ? extends Object> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private String IsEnabledMessageCompanion;

    public /* synthetic */ ManagementException(String str, Auth0Exception auth0Exception, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : auth0Exception);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManagementException(String str, Auth0Exception auth0Exception) {
        super(str, auth0Exception);
        Intrinsics.checkNotNullParameter(str, "");
    }

    public ManagementException(String str, int i) {
        this("An error occurred when trying to authenticate with the server.", null, 2, 0 == true ? 1 : 0);
        this.ColorUtilsCompanion = str != null ? "a0.sdk.internal_error.plain" : "a0.sdk.internal_error.empty";
        this.IsEnabledMessageCompanion = str == null ? "Empty response body" : str;
        this.FlutterError = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ManagementException(Map<String, ? extends Object> map) {
        this("An error occurred when trying to authenticate with the server.", null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(map, "");
        this.IsEnabledMessage = map;
        String str = (String) map.get(map.containsKey(Constants.IPC_BUNDLE_KEY_SEND_ERROR) ? Constants.IPC_BUNDLE_KEY_SEND_ERROR : "code");
        this.ColorUtilsCompanion = str == null ? "a0.sdk.internal_error.unknown" : str;
        this.IsEnabledMessageCompanion = (String) map.get(map.containsKey("description") ? "description" : "error_description");
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/auth0/android/management/ManagementException$Companion_;", "", "<init>", "()V"}, k = 1, mv = {1, 5, 1}, xi = 48)
    static final class Companion_ {
        private Companion_() {
        }

        public /* synthetic */ Companion_(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
