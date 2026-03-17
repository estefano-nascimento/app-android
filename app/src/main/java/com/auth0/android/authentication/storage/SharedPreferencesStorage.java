package com.auth0.android.authentication.storage;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\n\u0010\u000eJ!\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\b\u0010\u000fJ!\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013"}, d2 = {"Lcom/auth0/android/authentication/storage/SharedPreferencesStorage;", "Lcom/auth0/android/authentication/storage/Storage;", "", "p0", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Ljava/lang/Long;", "FlutterError", "(Ljava/lang/String;)Ljava/lang/String;", "", "p1", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "(Ljava/lang/String;Ljava/lang/Long;)V", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SharedPreferencesStorage implements Storage {
    private static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SharedPreferences IsEnabledMessage;

    @Override // com.auth0.android.authentication.storage.Storage
    public final void IsEnabledMessageCompanion(String p0, Long p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 == null) {
            this.IsEnabledMessage.edit().remove(p0).apply();
        } else {
            this.IsEnabledMessage.edit().putLong(p0, p1.longValue()).apply();
        }
    }

    @Override // com.auth0.android.authentication.storage.Storage
    public final void ColorUtilsCompanion(String p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 == null) {
            this.IsEnabledMessage.edit().remove(p0).apply();
        } else {
            this.IsEnabledMessage.edit().putString(p0, p1).apply();
        }
    }

    @Override // com.auth0.android.authentication.storage.Storage
    public final void FlutterError(String p0, Boolean p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 == null) {
            this.IsEnabledMessage.edit().remove(p0).apply();
        } else {
            this.IsEnabledMessage.edit().putBoolean(p0, p1.booleanValue()).apply();
        }
    }

    @Override // com.auth0.android.authentication.storage.Storage
    public final Long IsEnabledMessageCompanion(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.IsEnabledMessage.contains(p0)) {
            return Long.valueOf(this.IsEnabledMessage.getLong(p0, 0L));
        }
        return null;
    }

    @Override // com.auth0.android.authentication.storage.Storage
    public final String FlutterError(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.IsEnabledMessage.contains(p0)) {
            return this.IsEnabledMessage.getString(p0, null);
        }
        return null;
    }

    @Override // com.auth0.android.authentication.storage.Storage
    public final void IsEnabledMessage(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.edit().remove(p0).apply();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/auth0/android/authentication/storage/SharedPreferencesStorage$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 5, 1}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
