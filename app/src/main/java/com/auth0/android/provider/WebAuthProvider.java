package com.auth0.android.provider;

import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u000f\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\"\u0010\u000e\u001a\u0004\u0018\u00010\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\f8A@BX\u0080\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\r"}, d2 = {"Lcom/auth0/android/provider/WebAuthProvider;", "", "<init>", "()V", "Landroid/content/Intent;", "p0", "", "IsEnabledMessage", "(Landroid/content/Intent;)Z", "", "Ljava/lang/String;", "IsEnabledMessageCompanion", "Lcom/auth0/android/provider/ResumableManager;", "Lcom/auth0/android/provider/ResumableManager;", "ColorUtilsCompanion", "Builder", "LogoutBuilder"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class WebAuthProvider {
    public static final WebAuthProvider INSTANCE = new WebAuthProvider();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final String IsEnabledMessageCompanion = Reflection.getOrCreateKotlinClass(WebAuthProvider.class).getSimpleName();

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public static ResumableManager ColorUtilsCompanion;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/auth0/android/provider/WebAuthProvider$LogoutBuilder;", ""}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class LogoutBuilder {
    }

    private WebAuthProvider() {
    }

    @JvmStatic
    public static final boolean IsEnabledMessage(Intent p0) {
        if (ColorUtilsCompanion == null) {
            return false;
        }
        AuthorizeResult authorizeResult = new AuthorizeResult(p0);
        ResumableManager resumableManager = ColorUtilsCompanion;
        Intrinsics.checkNotNull(resumableManager);
        boolean zColorUtils = resumableManager.ColorUtils(authorizeResult);
        if (zColorUtils) {
            ColorUtilsCompanion = null;
        }
        return zColorUtils;
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002"}, d2 = {"Lcom/auth0/android/provider/WebAuthProvider$Builder;", "", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {
        private static final Companion Companion = new Companion(null);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/auth0/android/provider/WebAuthProvider$Builder$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 5, 1}, xi = 48)
        static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }
    }
}
