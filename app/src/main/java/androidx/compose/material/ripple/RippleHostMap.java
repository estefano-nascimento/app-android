package androidx.compose.material.ripple;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\f"}, d2 = {"Landroidx/compose/material/ripple/RippleHostMap;", "", "<init>", "()V", "Landroidx/compose/material/ripple/AndroidRippleIndicationInstance;", "p0", "", "IsEnabledMessageCompanion", "(Landroidx/compose/material/ripple/AndroidRippleIndicationInstance;)V", "", "Landroidx/compose/material/ripple/RippleHostView;", "ColorUtils", "Ljava/util/Map;", "ColorUtilsCompanion", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class RippleHostMap {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final Map<AndroidRippleIndicationInstance, RippleHostView> ColorUtils = new LinkedHashMap();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final Map<RippleHostView, AndroidRippleIndicationInstance> ColorUtilsCompanion = new LinkedHashMap();

    public final void IsEnabledMessageCompanion(AndroidRippleIndicationInstance p0) {
        RippleHostView rippleHostView = this.ColorUtils.get(p0);
        if (rippleHostView != null) {
            this.ColorUtilsCompanion.remove(rippleHostView);
        }
        this.ColorUtils.remove(p0);
    }
}
