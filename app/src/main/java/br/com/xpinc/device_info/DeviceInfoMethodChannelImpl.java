package br.com.xpinc.device_info;

import android.content.ContentResolver;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import com.google.firebase.messaging.Constants;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u0006*\u00020\b0\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u000f\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00108CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/device_info/DeviceInfoMethodChannelImpl;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Landroid/content/pm/PackageManager;", "p0", "Landroid/content/ContentResolver;", "p1", "<init>", "(Landroid/content/pm/PackageManager;Landroid/content/ContentResolver;)V", "", "FlutterError", "()Ljava/lang/String;", "Lio/flutter/plugin/common/MethodChannel$Result;", "", "IsEnabledMessage", "(Lio/flutter/plugin/common/MethodChannel$Result;)V", "ColorUtilsCompanion", "", "()Z", "Lio/flutter/plugin/common/MethodCall;", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "Landroid/content/ContentResolver;", "ColorUtils", "Landroid/content/pm/PackageManager;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DeviceInfoMethodChannelImpl implements MethodChannel.MethodCallHandler {
    private static int ColorUtilsCompanion = 0;
    private static final Companion Companion = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final PackageManager IsEnabledMessageCompanion;
    private final ContentResolver FlutterError;

    public DeviceInfoMethodChannelImpl(PackageManager packageManager, ContentResolver contentResolver) {
        Intrinsics.checkNotNullParameter(packageManager, "");
        Intrinsics.checkNotNullParameter(contentResolver, "");
        this.IsEnabledMessageCompanion = packageManager;
        this.FlutterError = contentResolver;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/device_info/DeviceInfoMethodChannelImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall p0, MethodChannel.Result p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        String str = p0.method;
        if (Intrinsics.areEqual(str, "getDeviceInfo")) {
            ColorUtilsCompanion(p1);
            int i4 = ToggleMessageCompanion + 29;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
            return;
        }
        if (Intrinsics.areEqual(str, "getDeviceId")) {
            IsEnabledMessage(p1);
            return;
        }
        p1.notImplemented();
        int i5 = IsEnabledMessage + 13;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    private final void ColorUtilsCompanion(MethodChannel.Result p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        p0.success(MapsKt.mapOf(TuplesKt.to("board", Build.BOARD), TuplesKt.to("bootloader", Build.BOOTLOADER), TuplesKt.to("brand", Build.BRAND), TuplesKt.to("device", Build.DEVICE), TuplesKt.to(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, Build.DISPLAY), TuplesKt.to("fingerprint", Build.FINGERPRINT), TuplesKt.to("hardware", Build.HARDWARE), TuplesKt.to(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, Build.HOST), TuplesKt.to("id", Build.ID), TuplesKt.to("manufacturer", Build.MANUFACTURER), TuplesKt.to("model", Build.MODEL), TuplesKt.to("product", Build.PRODUCT), TuplesKt.to("tags", Build.TAGS), TuplesKt.to("type", Build.TYPE), TuplesKt.to("isPhysicalDevice", Boolean.valueOf(true ^ ColorUtils())), TuplesKt.to("hasHardwareFingerPrint", Boolean.valueOf(ColorUtilsCompanion())), TuplesKt.to("sdk", String.valueOf(Build.VERSION.SDK_INT)), TuplesKt.to("release", Build.VERSION.RELEASE), TuplesKt.to("elapsedTimeSinceBoot", Long.valueOf(SystemClock.uptimeMillis())), TuplesKt.to("screenBrightness", Integer.valueOf(Settings.System.getInt(this.FlutterError, "screen_brightness")))));
        int i4 = ToggleMessageCompanion + 93;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(MethodChannel.Result p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            p0.success(FlutterError());
            throw null;
        }
        p0.success(FlutterError());
        int i3 = IsEnabledMessage + 103;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private final boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion.hasSystemFeature("android.hardware.fingerprint");
        }
        this.IsEnabledMessageCompanion.hasSystemFeature("android.hardware.fingerprint");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final String FlutterError() {
        Object objM1872constructorimpl;
        int i = 2 % 2;
        try {
            Result.Companion companion = Result.INSTANCE;
            DeviceInfoMethodChannelImpl deviceInfoMethodChannelImpl = this;
            objM1872constructorimpl = Result.m1872constructorimpl(Settings.Secure.getString(this.FlutterError, "android_id"));
            int i2 = ToggleMessageCompanion + 5;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 4 / 4;
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            int i4 = IsEnabledMessage + 113;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            objM1872constructorimpl = "";
        }
        return (String) objM1872constructorimpl;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean ColorUtils() {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.device_info.DeviceInfoMethodChannelImpl.ColorUtils():boolean");
    }

    static {
        int i = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 35 / 0;
        }
    }
}
