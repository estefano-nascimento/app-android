package androidx.core.app;

import android.content.res.Configuration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bR\u001a\u0010\r\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000e"}, d2 = {"Landroidx/core/app/MultiWindowModeChangedInfo;", "", "", "p0", "Landroid/content/res/Configuration;", "p1", "<init>", "(ZLandroid/content/res/Configuration;)V", "(Z)V", "ColorUtilsCompanion", "Z", "FlutterError", "()Z", "ColorUtils", "Landroid/content/res/Configuration;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MultiWindowModeChangedInfo {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Configuration IsEnabledMessage;

    public MultiWindowModeChangedInfo(boolean z) {
        this.ColorUtils = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiWindowModeChangedInfo(boolean z, Configuration configuration) {
        this(z);
        Intrinsics.checkNotNullParameter(configuration, "");
        this.IsEnabledMessage = configuration;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final boolean getColorUtils() {
        return this.ColorUtils;
    }
}
