package androidx.compose.ui.semantics;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\u000b\u0010\n"}, d2 = {"Landroidx/compose/ui/semantics/CollectionInfo;", "", "", "p0", "p1", "<init>", "(II)V", "IsEnabledMessage", "I", "FlutterError", "()I", "ColorUtils", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CollectionInfo {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int ColorUtils;
    private final int IsEnabledMessageCompanion;

    public CollectionInfo(int i, int i2) {
        this.IsEnabledMessageCompanion = i;
        this.ColorUtils = i2;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }
}
