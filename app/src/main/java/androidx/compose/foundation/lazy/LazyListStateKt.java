package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u000b\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"DeltaThresholdForScrollAnimation", "Landroidx/compose/ui/unit/Dp;", CoreConstants.Wrapper.Type.FLUTTER, "EmptyLazyListMeasureResult", "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "NumberOfItemsToTeleport", "", "rememberLazyListState", "Landroidx/compose/foundation/lazy/LazyListState;", "initialFirstVisibleItemIndex", "initialFirstVisibleItemScrollOffset", "(IILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/lazy/LazyListState;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyListStateKt {
    private static final float IsEnabledMessage = Dp.FlutterError(1.0f);
    private static final LazyListMeasureResult FlutterError = new LazyListMeasureResult(null, 0, false, 0.0f, new MeasureResult() { // from class: androidx.compose.foundation.lazy.LazyListStateKt$EmptyLazyListMeasureResult$1

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final Map<AlignmentLine, Integer> ColorUtils = MapsKt.emptyMap();

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final int FlutterError;

        @Override // androidx.compose.ui.layout.MeasureResult
        public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from getter */
        public final int getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        /* JADX INFO: renamed from: ArtificialStackFrames, reason: from getter */
        public final int getFlutterError() {
            return this.FlutterError;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        public final Map<AlignmentLine, Integer> Messages_gKt() {
            return this.ColorUtils;
        }
    }, 0.0f, false, CollectionsKt.emptyList(), 0, 0, 0, false, Orientation.Vertical, 0, 0);

    public static final LazyListState ColorUtils(final int i, Composer composer, int i2) {
        composer.IsEnabledMessage(1470655220);
        final int i3 = 0;
        if ((i2 & 1) != 0) {
            i = 0;
        }
        Object[] objArr = new Object[0];
        LazyListState.Companion companion = LazyListState.IsEnabledMessageCompanion;
        Saver<LazyListState, ?> saverIsEnabledMessage = LazyListState.Companion.IsEnabledMessage();
        composer.IsEnabledMessage(2079514038);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(i);
        boolean zIsEnabledMessageCompanion2 = composer.IsEnabledMessageCompanion(0);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2) || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = (Function0) new Function0<LazyListState>(i, i3) { // from class: androidx.compose.foundation.lazy.LazyListStateKt$rememberLazyListState$1$1
                final /* synthetic */ int $IsEnabledMessage = 0;
                final /* synthetic */ int $IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
                public final LazyListState invoke() {
                    return new LazyListState(this.$IsEnabledMessageCompanion, this.$IsEnabledMessage);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            };
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        LazyListState lazyListState = (LazyListState) RememberSaveableKt.ColorUtilsCompanion(objArr, saverIsEnabledMessage, null, (Function0) objICustomTabsCallback_Parcel, composer, 4);
        composer.Messages_gKt();
        return lazyListState;
    }
}
