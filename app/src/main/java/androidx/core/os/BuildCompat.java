package androidx.core.os;

import android.os.Build;
import android.os.ext.SdkExtensions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\r\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\u000e8\u0006¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u0011\u0010\r\u001a\u00020\u000e8\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0011\u0010\f\u001a\u00020\u000e8\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\u000e8\u0006¢\u0006\u0006\n\u0004\b\b\u0010\u000f"}, d2 = {"Landroidx/core/os/BuildCompat;", "", "<init>", "()V", "", "p0", "p1", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;)Z", "ColorUtils", "()Z", "FlutterError", "IsEnabledMessage", "", "I", "ColorUtilsCompanion", "Api30Impl", "PrereleaseSdkCheck"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BuildCompat {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public static final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public static final int FlutterError;
    public static final BuildCompat INSTANCE = new BuildCompat();
    public static final int IsEnabledMessage;
    public static final int IsEnabledMessageCompanion;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u001b\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000"}, d2 = {"Landroidx/core/os/BuildCompat$PrereleaseSdkCheck;", ""}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Retention(RetentionPolicy.CLASS)
    @kotlin.annotation.Retention(AnnotationRetention.BINARY)
    public @interface PrereleaseSdkCheck {
    }

    private BuildCompat() {
    }

    @JvmStatic
    public static final boolean IsEnabledMessageCompanion(String p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (Intrinsics.areEqual("REL", p1)) {
            return false;
        }
        String upperCase = p1.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "");
        String upperCase2 = p0.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "");
        return upperCase.compareTo(upperCase2) >= 0;
    }

    @Deprecated(message = "Android S is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead, use `Build.VERSION.SDK_INT >= 31`.", replaceWith = @ReplaceWith(expression = "android.os.Build.VERSION.SDK_INT >= 31", imports = {}))
    @JvmStatic
    public static final boolean ColorUtils() {
        if (Build.VERSION.SDK_INT < 31) {
            if (Build.VERSION.SDK_INT >= 30) {
                String str = Build.VERSION.CODENAME;
                Intrinsics.checkNotNullExpressionValue(str, "");
                if (!IsEnabledMessageCompanion("S", str)) {
                }
            }
            return false;
        }
        return true;
    }

    @Deprecated(message = "Android UpsideDownCase is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead, use `Build.VERSION.SDK_INT >= 34`.", replaceWith = @ReplaceWith(expression = "android.os.Build.VERSION.SDK_INT >= 34", imports = {}))
    @JvmStatic
    public static final boolean FlutterError() {
        if (Build.VERSION.SDK_INT < 34) {
            if (Build.VERSION.SDK_INT >= 33) {
                String str = Build.VERSION.CODENAME;
                Intrinsics.checkNotNullExpressionValue(str, "");
                if (!IsEnabledMessageCompanion("UpsideDownCake", str)) {
                }
            }
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean IsEnabledMessage() {
        if (Build.VERSION.SDK_INT >= 34) {
            String str = Build.VERSION.CODENAME;
            Intrinsics.checkNotNullExpressionValue(str, "");
            if (IsEnabledMessageCompanion("VanillaIceCream", str)) {
                return true;
            }
        }
        return false;
    }

    static {
        IsEnabledMessage = Build.VERSION.SDK_INT >= 30 ? Api30Impl.INSTANCE.ColorUtilsCompanion(30) : 0;
        FlutterError = Build.VERSION.SDK_INT >= 30 ? Api30Impl.INSTANCE.ColorUtilsCompanion(31) : 0;
        IsEnabledMessageCompanion = Build.VERSION.SDK_INT >= 30 ? Api30Impl.INSTANCE.ColorUtilsCompanion(33) : 0;
        ColorUtilsCompanion = Build.VERSION.SDK_INT >= 30 ? Api30Impl.INSTANCE.ColorUtilsCompanion(1000000) : 0;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/core/os/BuildCompat$Api30Impl;", "", "<init>", "()V", "", "p0", "ColorUtilsCompanion", "(I)I"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class Api30Impl {
        public static final Api30Impl INSTANCE = new Api30Impl();

        private Api30Impl() {
        }

        public final int ColorUtilsCompanion(int p0) {
            return SdkExtensions.getExtensionVersion(p0);
        }
    }
}
