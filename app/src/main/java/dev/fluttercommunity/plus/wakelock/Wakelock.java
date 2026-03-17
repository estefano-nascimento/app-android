package dev.fluttercommunity.plus.wakelock;

import android.app.Activity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0005\u001a\u00020\b8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n"}, d2 = {"Ldev/fluttercommunity/plus/wakelock/Wakelock;", "", "<init>", "()V", "Landroid/app/Activity;", "FlutterError", "Landroid/app/Activity;", "ColorUtils", "", "IsEnabledMessageCompanion", "()Z"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class Wakelock {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    Activity ColorUtils;

    final boolean IsEnabledMessageCompanion() {
        Activity activity = this.ColorUtils;
        Intrinsics.checkNotNull(activity);
        return (activity.getWindow().getAttributes().flags & 128) != 0;
    }
}
