package androidx.compose.material3;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR+\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@GX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\n\u001a\u0004\b\f\u0010\r\"\u0004\b\u000b\u0010\u000eR+\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@GX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010\n\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u0010\u0010\u000eR\u0011\u0010\f\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\r"}, d2 = {"Landroidx/compose/material3/TopAppBarState;", "", "", "p0", "p1", "p2", "<init>", "(FFF)V", "Landroidx/compose/runtime/MutableFloatState;", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/MutableFloatState;", "ColorUtils", "IsEnabledMessage", "()F", "(F)V", "ColorUtilsCompanion", "FlutterError", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TopAppBarState {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableFloatState ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableFloatState ColorUtils;
    MutableFloatState IsEnabledMessageCompanion;
    private static final Saver<TopAppBarState, ?> ColorUtilsCompanion = ListSaverKt.FlutterError(new Function2<SaverScope, TopAppBarState, List<? extends Float>>() { // from class: androidx.compose.material3.TopAppBarState$Companion$Saver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final List<Float> invoke(SaverScope saverScope, TopAppBarState topAppBarState) {
            return CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(topAppBarState.ColorUtils()), Float.valueOf(topAppBarState.IsEnabledMessageCompanion.IsEnabledMessageCompanion()), Float.valueOf(topAppBarState.IsEnabledMessage())});
        }
    }, new Function1<List<? extends Float>, TopAppBarState>() { // from class: androidx.compose.material3.TopAppBarState$Companion$Saver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final TopAppBarState invoke(List<Float> list) {
            return new TopAppBarState(list.get(0).floatValue(), list.get(1).floatValue(), list.get(2).floatValue());
        }
    });

    public TopAppBarState(float f, float f2, float f3) {
        this.ColorUtils = PrimitiveSnapshotStateKt.ColorUtils(f);
        this.ColorUtilsCompanion = PrimitiveSnapshotStateKt.ColorUtils(f3);
        this.IsEnabledMessageCompanion = PrimitiveSnapshotStateKt.ColorUtils(f2);
    }

    public final float ColorUtils() {
        return this.ColorUtils.IsEnabledMessageCompanion();
    }

    public final float IsEnabledMessage() {
        return this.ColorUtilsCompanion.IsEnabledMessageCompanion();
    }

    public final float FlutterError() {
        if (ColorUtils() == 0.0f) {
            return 0.0f;
        }
        return 1.0f - (RangesKt.coerceIn(ColorUtils() - IsEnabledMessage(), ColorUtils(), 0.0f) / ColorUtils());
    }

    public final void FlutterError(float f) {
        this.ColorUtils.IsEnabledMessage(f);
    }

    public final void ColorUtils(float f) {
        this.ColorUtilsCompanion.IsEnabledMessage(f);
    }
}
