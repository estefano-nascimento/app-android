package dev.fluttercommunity.plus.share;

import android.content.Context;
import android.content.Intent;
import dev.fluttercommunity.plus.share.SharePlusPendingIntent;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018"}, d2 = {"Ldev/fluttercommunity/plus/share/ShareSuccessManager;", "Lio/flutter/plugin/common/PluginRegistry$ActivityResultListener;", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "", "p1", "Landroid/content/Intent;", "p2", "", "onActivityResult", "(IILandroid/content/Intent;)Z", "", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)V", "Lio/flutter/plugin/common/MethodChannel$Result;", "ColorUtilsCompanion", "Lio/flutter/plugin/common/MethodChannel$Result;", "IsEnabledMessage", "Landroid/content/Context;", "ColorUtils", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "FlutterError", "Companion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ShareSuccessManager implements PluginRegistry.ActivityResultListener {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    MethodChannel.Result IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Context ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    AtomicBoolean FlutterError;

    public ShareSuccessManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = context;
        this.FlutterError = new AtomicBoolean(true);
    }

    final void IsEnabledMessageCompanion(String p0) {
        MethodChannel.Result result;
        if (!this.FlutterError.compareAndSet(false, true) || (result = this.IsEnabledMessageCompanion) == null) {
            return;
        }
        Intrinsics.checkNotNull(result);
        result.success(p0);
        this.IsEnabledMessageCompanion = null;
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public final boolean onActivityResult(int p0, int p1, Intent p2) {
        if (p0 != 22643) {
            return false;
        }
        SharePlusPendingIntent.Companion companion = SharePlusPendingIntent.INSTANCE;
        IsEnabledMessageCompanion(SharePlusPendingIntent.Companion.ColorUtilsCompanion());
        return true;
    }
}
