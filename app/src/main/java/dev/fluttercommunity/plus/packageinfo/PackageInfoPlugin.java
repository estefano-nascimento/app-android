package dev.fluttercommunity.plus.packageinfo;

import android.content.Context;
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
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u00012\u00020\u0002:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b"}, d2 = {"Ldev/fluttercommunity/plus/packageinfo/PackageInfoPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "<init>", "()V", "", "p0", "", "ColorUtils", "([B)Ljava/lang/String;", "Landroid/content/pm/PackageManager;", "ColorUtilsCompanion", "(Landroid/content/pm/PackageManager;)Ljava/lang/String;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromEngine", "Lio/flutter/plugin/common/MethodCall;", "Lio/flutter/plugin/common/MethodChannel$Result;", "p1", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "Landroid/content/Context;", "Landroid/content/Context;", "Lio/flutter/plugin/common/MethodChannel;", "FlutterError", "Lio/flutter/plugin/common/MethodChannel;", "Companion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PackageInfoPlugin implements MethodChannel.MethodCallHandler, FlutterPlugin {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Context ColorUtils;
    private MethodChannel FlutterError;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils = p0.getApplicationContext();
        MethodChannel methodChannel = new MethodChannel(p0.getBinaryMessenger(), "dev.fluttercommunity.plus/package_info");
        this.FlutterError = methodChannel;
        Intrinsics.checkNotNull(methodChannel);
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils = null;
        MethodChannel methodChannel = this.FlutterError;
        Intrinsics.checkNotNull(methodChannel);
        methodChannel.setMethodCallHandler(null);
        this.FlutterError = null;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall p0, MethodChannel.Result p1) {
        String installerPackageName;
        long longVersionCode;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        try {
            if (Intrinsics.areEqual(p0.method, "getAll")) {
                Context context = this.ColorUtils;
                Intrinsics.checkNotNull(context);
                PackageManager packageManager = context.getPackageManager();
                Context context2 = this.ColorUtils;
                Intrinsics.checkNotNull(context2);
                PackageInfo packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 0);
                Intrinsics.checkNotNullExpressionValue(packageManager, "");
                String strColorUtilsCompanion = ColorUtilsCompanion(packageManager);
                Context context3 = this.ColorUtils;
                Intrinsics.checkNotNull(context3);
                PackageManager packageManager2 = context3.getPackageManager();
                Context context4 = this.ColorUtils;
                Intrinsics.checkNotNull(context4);
                String packageName = context4.getPackageName();
                if (Build.VERSION.SDK_INT < 30) {
                    installerPackageName = packageManager2.getInstallerPackageName(packageName);
                } else {
                    installerPackageName = packageManager2.getInstallSourceInfo(packageName).getInitiatingPackageName();
                }
                HashMap map = new HashMap();
                map.put("appName", packageInfo.applicationInfo.loadLabel(packageManager).toString());
                Context context5 = this.ColorUtils;
                Intrinsics.checkNotNull(context5);
                map.put("packageName", context5.getPackageName());
                map.put(EventHubConstants.EventDataKeys.VERSION, packageInfo.versionName);
                Intrinsics.checkNotNullExpressionValue(packageInfo, "");
                if (Build.VERSION.SDK_INT >= 28) {
                    longVersionCode = packageInfo.getLongVersionCode();
                } else {
                    longVersionCode = packageInfo.versionCode;
                }
                map.put("buildNumber", String.valueOf(longVersionCode));
                if (strColorUtilsCompanion != null) {
                    map.put("buildSignature", strColorUtilsCompanion);
                }
                if (installerPackageName != null) {
                    map.put("installerStore", installerPackageName);
                }
                p1.success(map);
                return;
            }
            p1.notImplemented();
        } catch (PackageManager.NameNotFoundException e) {
            p1.error("Name not found", e.getMessage(), null);
        }
    }

    private final String ColorUtilsCompanion(PackageManager p0) {
        String strColorUtils = null;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                Context context = this.ColorUtils;
                Intrinsics.checkNotNull(context);
                SigningInfo signingInfo = p0.getPackageInfo(context.getPackageName(), C.BUFFER_FLAG_FIRST_SAMPLE).signingInfo;
                if (signingInfo == null) {
                    return null;
                }
                if (signingInfo.hasMultipleSigners()) {
                    Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
                    Intrinsics.checkNotNullExpressionValue(apkContentsSigners, "");
                    byte[] byteArray = ((Signature) ArraysKt.first(apkContentsSigners)).toByteArray();
                    Intrinsics.checkNotNullExpressionValue(byteArray, "");
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                    messageDigest.update(byteArray);
                    byte[] bArrDigest = messageDigest.digest();
                    Intrinsics.checkNotNullExpressionValue(bArrDigest, "");
                    strColorUtils = ColorUtils(bArrDigest);
                } else {
                    Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                    Intrinsics.checkNotNullExpressionValue(signingCertificateHistory, "");
                    byte[] byteArray2 = ((Signature) ArraysKt.first(signingCertificateHistory)).toByteArray();
                    Intrinsics.checkNotNullExpressionValue(byteArray2, "");
                    MessageDigest messageDigest2 = MessageDigest.getInstance("SHA1");
                    messageDigest2.update(byteArray2);
                    byte[] bArrDigest2 = messageDigest2.digest();
                    Intrinsics.checkNotNullExpressionValue(bArrDigest2, "");
                    strColorUtils = ColorUtils(bArrDigest2);
                }
            } else {
                Context context2 = this.ColorUtils;
                Intrinsics.checkNotNull(context2);
                PackageInfo packageInfo = p0.getPackageInfo(context2.getPackageName(), 64);
                Signature[] signatureArr = packageInfo.signatures;
                if (signatureArr != null && signatureArr.length != 0) {
                    Signature[] signatureArr2 = packageInfo.signatures;
                    Intrinsics.checkNotNullExpressionValue(signatureArr2, "");
                    if (ArraysKt.first(signatureArr2) != null) {
                        Intrinsics.checkNotNullExpressionValue(signatureArr, "");
                        byte[] byteArray3 = ((Signature) ArraysKt.first(signatureArr)).toByteArray();
                        Intrinsics.checkNotNullExpressionValue(byteArray3, "");
                        MessageDigest messageDigest3 = MessageDigest.getInstance("SHA1");
                        messageDigest3.update(byteArray3);
                        byte[] bArrDigest3 = messageDigest3.digest();
                        Intrinsics.checkNotNullExpressionValue(bArrDigest3, "");
                        strColorUtils = ColorUtils(bArrDigest3);
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException unused) {
        }
        return strColorUtils;
    }

    private static String ColorUtils(byte[] p0) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[p0.length * 2];
        int length = p0.length;
        for (int i = 0; i < length; i++) {
            byte b = p0[i];
            int i2 = i * 2;
            cArr2[i2] = cArr[(b & 255) >>> 4];
            cArr2[i2 + 1] = cArr[b & Ascii.SI];
        }
        return new String(cArr2);
    }
}
