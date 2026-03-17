package androidx.compose.ui.platform;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0017\u0010\f\u001a\u00020\u00078\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00018\u0006@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Landroidx/compose/ui/platform/InspectorInfo;", "", "<init>", "()V", "", "ColorUtilsCompanion", "Ljava/lang/String;", "Landroidx/compose/ui/platform/ValueElementSequence;", "IsEnabledMessage", "Landroidx/compose/ui/platform/ValueElementSequence;", "FlutterError", "()Landroidx/compose/ui/platform/ValueElementSequence;", "ColorUtils", "Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InspectorInfo {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public Object IsEnabledMessage;
    public String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ValueElementSequence ColorUtils = new ValueElementSequence();

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final ValueElementSequence getColorUtils() {
        return this.ColorUtils;
    }
}
