package com.auth0.android.authentication.storage;

import com.auth0.android.authentication.AuthenticationAPIClient;
import com.auth0.android.result.Credentials;
import com.auth0.android.util.Clock;
import java.util.Arrays;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0004¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\f\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0011\u001a\u00020\u00138\u0005X\u0084\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\b\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0016R\u0014\u0010\u000e\u001a\u00020\u00178\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u001a\u0010\b\u001a\u00020\u00198\u0005X\u0085\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u000e\u0010\u001b"}, d2 = {"Lcom/auth0/android/authentication/storage/BaseCredentialsManager;", "", "Lcom/auth0/android/result/Credentials;", "p0", "", "ColorUtils", "(Lcom/auth0/android/result/Credentials;)J", "", "IsEnabledMessageCompanion", "(J)Z", "", "p1", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;)Z", "IsEnabledMessage", "(JJ)Z", "Lcom/auth0/android/util/Clock;", "FlutterError", "Lcom/auth0/android/util/Clock;", "Lcom/auth0/android/authentication/AuthenticationAPIClient;", "Lcom/auth0/android/authentication/AuthenticationAPIClient;", "()Lcom/auth0/android/authentication/AuthenticationAPIClient;", "()J", "Lcom/auth0/android/authentication/storage/JWTDecoder;", "Lcom/auth0/android/authentication/storage/JWTDecoder;", "Lcom/auth0/android/authentication/storage/Storage;", "Lcom/auth0/android/authentication/storage/Storage;", "()Lcom/auth0/android/authentication/storage/Storage;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class BaseCredentialsManager {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Storage IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Clock ColorUtilsCompanion;
    private final JWTDecoder IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final AuthenticationAPIClient FlutterError;

    public final long ColorUtils() {
        return this.ColorUtilsCompanion.FlutterError();
    }

    protected static boolean ColorUtilsCompanion(String p0, String p1) {
        if (p1 == null) {
            return false;
        }
        if (p0 == null) {
            p0 = "";
        }
        Object[] array = StringsKt.split$default((CharSequence) p0, new String[]{" "}, false, 0, 6, (Object) null).toArray(new String[0]);
        if (array != null) {
            Arrays.sort((String[]) array);
            Object[] array2 = StringsKt.split$default((CharSequence) p1, new String[]{" "}, false, 0, 6, (Object) null).toArray(new String[0]);
            if (array2 != null) {
                Arrays.sort((String[]) array2);
                return !Arrays.equals(r1, r9);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    protected final boolean IsEnabledMessage(long p0, long p1) {
        return p0 > 0 && p0 <= this.ColorUtilsCompanion.FlutterError() + (p1 * 1000);
    }

    protected final boolean IsEnabledMessageCompanion(long p0) {
        return p0 <= this.ColorUtilsCompanion.FlutterError();
    }

    protected final long ColorUtils(Credentials p0) {
        Date date;
        Intrinsics.checkNotNullParameter(p0, "");
        long time = p0.getIsEnabledMessageCompanion().getTime();
        return (p0.getColorUtils().length() <= 0 || (date = JWTDecoder.ColorUtilsCompanion(p0.getColorUtils()).Messages_gKt) == null) ? time : Math.min(date.getTime(), time);
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    protected final Storage getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    protected final AuthenticationAPIClient getFlutterError() {
        return this.FlutterError;
    }
}
