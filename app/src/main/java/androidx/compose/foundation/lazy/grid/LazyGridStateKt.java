package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.MeasureResult;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a!\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"EmptyLazyGridLayoutInfo", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;", "rememberLazyGridState", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "initialFirstVisibleItemIndex", "", "initialFirstVisibleItemScrollOffset", "(IILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/lazy/grid/LazyGridState;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyGridStateKt {
    private static final LazyGridMeasureResult FlutterError = new LazyGridMeasureResult(null, 0, false, 0.0f, new MeasureResult() { // from class: androidx.compose.foundation.lazy.grid.LazyGridStateKt$EmptyLazyGridLayoutInfo$1

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final int IsEnabledMessage;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final Map<AlignmentLine, Integer> ColorUtils = MapsKt.emptyMap();

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final int ColorUtilsCompanion;

        @Override // androidx.compose.ui.layout.MeasureResult
        public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from getter */
        public final int getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        /* JADX INFO: renamed from: ArtificialStackFrames, reason: from getter */
        public final int getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        public final Map<AlignmentLine, Integer> Messages_gKt() {
            return this.ColorUtils;
        }
    }, false, CollectionsKt.emptyList(), 0, 0, 0, false, Orientation.Vertical, 0, 0);

    public static final LazyGridState ColorUtilsCompanion(final int i, Composer composer, int i2) {
        composer.IsEnabledMessage(29186956);
        final int i3 = 0;
        if ((i2 & 1) != 0) {
            i = 0;
        }
        Object[] objArr = new Object[0];
        LazyGridState.Companion companion = LazyGridState.ColorUtils;
        Saver<LazyGridState, ?> saverColorUtils = LazyGridState.Companion.ColorUtils();
        composer.IsEnabledMessage(-1353984953);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(i);
        boolean zIsEnabledMessageCompanion2 = composer.IsEnabledMessageCompanion(0);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2) || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = (Function0) new Function0<LazyGridState>(i, i3) { // from class: androidx.compose.foundation.lazy.grid.LazyGridStateKt$rememberLazyGridState$1$1
                final /* synthetic */ int $ColorUtilsCompanion;
                final /* synthetic */ int $IsEnabledMessageCompanion = 0;

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                public final LazyGridState invoke() {
                    return new LazyGridState(this.$ColorUtilsCompanion, this.$IsEnabledMessageCompanion);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            };
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        LazyGridState lazyGridState = (LazyGridState) RememberSaveableKt.ColorUtilsCompanion(objArr, saverColorUtils, null, (Function0) objICustomTabsCallback_Parcel, composer, 4);
        composer.Messages_gKt();
        return lazyGridState;
    }
}
