package androidx.paging;

import androidx.paging.ViewportHint;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a#\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/paging/GenerationalViewportHint;", "p0", "Landroidx/paging/LoadType;", "p1", "", "ColorUtilsCompanion", "(Landroidx/paging/GenerationalViewportHint;Landroidx/paging/GenerationalViewportHint;Landroidx/paging/LoadType;)Z"}, k = 2, mv = {1, 4, 2})
public final class PageFetcherSnapshotKt {
    public static final boolean ColorUtilsCompanion(GenerationalViewportHint generationalViewportHint, GenerationalViewportHint generationalViewportHint2, LoadType loadType) {
        Intrinsics.checkNotNullParameter(generationalViewportHint, "");
        Intrinsics.checkNotNullParameter(generationalViewportHint2, "");
        Intrinsics.checkNotNullParameter(loadType, "");
        if (generationalViewportHint.getIsEnabledMessageCompanion() > generationalViewportHint2.getIsEnabledMessageCompanion()) {
            return true;
        }
        if ((generationalViewportHint2.getIsEnabledMessage() instanceof ViewportHint.Initial) && (generationalViewportHint.getIsEnabledMessage() instanceof ViewportHint.Access)) {
            return true;
        }
        if (!(generationalViewportHint.getIsEnabledMessage() instanceof ViewportHint.Initial) || !(generationalViewportHint2.getIsEnabledMessage() instanceof ViewportHint.Access)) {
            if (generationalViewportHint.getIsEnabledMessage().getIsEnabledMessageCompanion() != generationalViewportHint2.getIsEnabledMessage().getIsEnabledMessageCompanion() || generationalViewportHint.getIsEnabledMessage().getColorUtilsCompanion() != generationalViewportHint2.getIsEnabledMessage().getColorUtilsCompanion()) {
                return true;
            }
            if ((loadType != LoadType.PREPEND || generationalViewportHint2.getIsEnabledMessage().getFlutterError() >= generationalViewportHint.getIsEnabledMessage().getFlutterError()) && (loadType != LoadType.APPEND || generationalViewportHint2.getIsEnabledMessage().getIsEnabledMessage() >= generationalViewportHint.getIsEnabledMessage().getIsEnabledMessage())) {
                return true;
            }
        }
        return false;
    }
}
