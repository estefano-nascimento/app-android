package br.com.xpinc.plugin.package_info;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Ascii;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010\tR\u0018\u0010\u0013\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010!R\u0016\u0010\u001f\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010#"}, d2 = {"Lbr/com/xpinc/plugin/package_info/PackageInfoPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "<init>", "()V", "", "p0", "", "IsEnabledMessageCompanion", "([B)Ljava/lang/String;", "Landroid/content/pm/PackageManager;", "FlutterError", "(Landroid/content/pm/PackageManager;)Ljava/lang/String;", "", "IsEnabledMessage", "()Ljava/util/Map;", "()Ljava/lang/String;", "Landroid/content/pm/PackageInfo;", "", "ColorUtilsCompanion", "(Landroid/content/pm/PackageInfo;)J", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromEngine", "Lio/flutter/plugin/common/MethodCall;", "Lio/flutter/plugin/common/MethodChannel$Result;", "p1", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "ColorUtils", "Landroid/content/Context;", "Landroid/content/Context;", "Lio/flutter/plugin/common/MethodChannel;", "Lio/flutter/plugin/common/MethodChannel;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PackageInfoPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private Context ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private MethodChannel ColorUtils;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion = p0.getApplicationContext();
        MethodChannel methodChannel = new MethodChannel(p0.getBinaryMessenger(), "package_info");
        this.ColorUtils = methodChannel;
        methodChannel.setMethodCallHandler(this);
        int i2 = IsEnabledMessage + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall p0, MethodChannel.Result p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (!Intrinsics.areEqual(p0.method, "getPackageInfo")) {
            p1.notImplemented();
            int i4 = IsEnabledMessage + 125;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        int i6 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        p1.success(IsEnabledMessage());
        int i8 = IsEnabledMessage + 19;
        IsEnabledMessageCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        MethodChannel methodChannel = this.ColorUtils;
        if (methodChannel == null) {
            int i4 = IsEnabledMessageCompanion + 63;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 != 0) {
                int i6 = 20 / 0;
            }
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
    }

    private final Map<String, String> IsEnabledMessage() {
        PackageManager packageManager;
        PackageInfo packageInfo;
        String strFlutterError;
        int i = 2 % 2;
        try {
            Context context = this.ColorUtilsCompanion;
            Object obj = null;
            if (context != null) {
                int i2 = IsEnabledMessage + 7;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                packageManager = context.getPackageManager();
            } else {
                packageManager = null;
            }
            if (packageManager != null) {
                Context context2 = this.ColorUtilsCompanion;
                String packageName = context2 != null ? context2.getPackageName() : null;
                if (packageName == null) {
                    packageName = "";
                }
                packageInfo = packageManager.getPackageInfo(packageName, 0);
            } else {
                packageInfo = null;
            }
            if (packageManager != null) {
                int i4 = IsEnabledMessage + 121;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    FlutterError(packageManager);
                    obj.hashCode();
                    throw null;
                }
                strFlutterError = FlutterError(packageManager);
            } else {
                strFlutterError = null;
            }
            String strFlutterError2 = FlutterError();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (packageInfo != null) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                linkedHashMap.put("appName", String.valueOf(applicationInfo != null ? applicationInfo.loadLabel(packageManager) : null));
                String str = packageInfo.versionName;
                if (str == null) {
                    int i5 = IsEnabledMessage + 71;
                    IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        int i6 = 9 / 0;
                    }
                    str = "";
                }
                Intrinsics.checkNotNullExpressionValue(str, "");
                linkedHashMap.put(EventHubConstants.EventDataKeys.VERSION, str);
            }
            Context context3 = this.ColorUtilsCompanion;
            if (context3 != null) {
                String packageName2 = context3.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName2, "");
            }
            if (strFlutterError != null) {
                int i7 = IsEnabledMessageCompanion + 57;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 != 0) {
                    obj.hashCode();
                    throw null;
                }
            }
            if (strFlutterError2 != null) {
                linkedHashMap.put("installerStore", strFlutterError2);
            }
            int i8 = IsEnabledMessage + 103;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                return linkedHashMap;
            }
            throw null;
        } catch (Exception unused) {
            return MapsKt.emptyMap();
        }
    }

    private final String FlutterError() {
        String installerPackageName;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Context context = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(context);
        PackageManager packageManager = context.getPackageManager();
        Context context2 = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(context2);
        String packageName = context2.getPackageName();
        if (Build.VERSION.SDK_INT >= 30) {
            int i4 = IsEnabledMessage + 123;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            installerPackageName = packageManager.getInstallSourceInfo(packageName).getInitiatingPackageName();
        } else {
            installerPackageName = packageManager.getInstallerPackageName(packageName);
        }
        int i6 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return installerPackageName;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static long ColorUtilsCompanion(PackageInfo p0) {
        int i = 2 % 2;
        if (Build.VERSION.SDK_INT < 28) {
            return p0.versionCode;
        }
        int i2 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        long longVersionCode = p0.getLongVersionCode();
        int i4 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return longVersionCode;
    }

    private final String FlutterError(PackageManager p0) {
        int i = 2 % 2;
        try {
            if (Build.VERSION.SDK_INT < 28) {
                Context context = this.ColorUtilsCompanion;
                Intrinsics.checkNotNull(context);
                PackageInfo packageInfo = p0.getPackageInfo(context.getPackageName(), 64);
                Signature[] signatureArr = packageInfo.signatures;
                if (signatureArr == null) {
                    return null;
                }
                int i2 = IsEnabledMessage + 55;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                if (signatureArr.length == 0) {
                    return null;
                }
                Signature[] signatureArr2 = packageInfo.signatures;
                if ((signatureArr2 != null ? (Signature) ArraysKt.first(signatureArr2) : null) == null) {
                    return null;
                }
                byte[] byteArray = ((Signature) ArraysKt.first(signatureArr)).toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "");
                return ColorUtils(byteArray);
            }
            Context context2 = this.ColorUtilsCompanion;
            Intrinsics.checkNotNull(context2);
            SigningInfo signingInfo = p0.getPackageInfo(context2.getPackageName(), C.BUFFER_FLAG_FIRST_SAMPLE).signingInfo;
            if (signingInfo == null) {
                return null;
            }
            if (!signingInfo.hasMultipleSigners()) {
                Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                Intrinsics.checkNotNullExpressionValue(signingCertificateHistory, "");
                byte[] byteArray2 = ((Signature) ArraysKt.first(signingCertificateHistory)).toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray2, "");
                return ColorUtils(byteArray2);
            }
            int i4 = IsEnabledMessage + 15;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
                Intrinsics.checkNotNullExpressionValue(apkContentsSigners, "");
                byte[] byteArray3 = ((Signature) ArraysKt.first(apkContentsSigners)).toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray3, "");
                return ColorUtils(byteArray3);
            }
            Signature[] apkContentsSigners2 = signingInfo.getApkContentsSigners();
            Intrinsics.checkNotNullExpressionValue(apkContentsSigners2, "");
            byte[] byteArray4 = ((Signature) ArraysKt.first(apkContentsSigners2)).toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray4, "");
            ColorUtils(byteArray4);
            throw null;
        } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException unused) {
            return null;
        }
    }

    private static String ColorUtils(byte[] p0) throws NoSuchAlgorithmException {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            messageDigest.update(p0);
            byte[] bArrDigest = messageDigest.digest();
            Intrinsics.checkNotNullExpressionValue(bArrDigest, "");
            String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(bArrDigest);
            int i3 = IsEnabledMessage + 53;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return strIsEnabledMessageCompanion;
        }
        MessageDigest messageDigest2 = MessageDigest.getInstance("SHA1");
        messageDigest2.update(p0);
        byte[] bArrDigest2 = messageDigest2.digest();
        Intrinsics.checkNotNullExpressionValue(bArrDigest2, "");
        IsEnabledMessageCompanion(bArrDigest2);
        throw null;
    }

    private static String IsEnabledMessageCompanion(byte[] p0) {
        char[] cArr;
        char[] cArr2;
        int length;
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            cArr = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
            cArr2 = new char[p0.length << 4];
            length = p0.length;
            i = 1;
        } else {
            cArr = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
            cArr2 = new char[p0.length * 2];
            length = p0.length;
            i = 0;
        }
        while (i < length) {
            int i4 = IsEnabledMessage + 81;
            int i5 = i4 % 128;
            IsEnabledMessageCompanion = i5;
            if (i4 % 2 == 0) {
                byte b = p0[i];
                int i6 = i >> 5;
                cArr2[i6] = cArr[(b & 3636) >> 2];
                cArr2[i6 - 1] = cArr[b & Ascii.FF];
                i += 51;
            } else {
                byte b2 = p0[i];
                int i7 = i * 2;
                cArr2[i7] = cArr[(b2 & 255) >>> 4];
                cArr2[i7 + 1] = cArr[b2 & Ascii.SI];
                i++;
            }
            int i8 = i5 + 53;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
        }
        return new String(cArr2);
    }
}
