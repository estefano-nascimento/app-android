package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Orientation;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0003\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\tR\u0014\u0010\n\u001a\u00020\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0004R\u0017\u0010\u000f\u001a\u00020\f8WX\u0096\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0012ø\u0001\u0001\u0082\u0002\n\n\u0002\b!\n\u0004\b!0\u0001À\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListLayoutInfo;", "", "", "IsEnabledMessageCompanion", "()I", "ColorUtilsCompanion", "IsEnabledMessage", "FlutterError", "Landroidx/compose/foundation/gestures/Orientation;", "()Landroidx/compose/foundation/gestures/Orientation;", "ColorUtils", "ToggleMessageCompanion", "Landroidx/compose/ui/unit/IntSize;", "WakelockPlusApiCompanion", "()J", "ToggleMessage", "", "Landroidx/compose/foundation/lazy/LazyListItemInfo;", "()Ljava/util/List;", "WakelockPlusApi"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface LazyListLayoutInfo {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    int ColorUtils();

    int ColorUtilsCompanion();

    Orientation FlutterError();

    int IsEnabledMessage();

    int IsEnabledMessageCompanion();

    List<LazyListItemInfo> ToggleMessage();

    int ToggleMessageCompanion();

    long WakelockPlusApiCompanion();
}
