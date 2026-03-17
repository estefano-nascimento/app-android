package androidx.compose.foundation.lazy.grid;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.http.ContentDisposition;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0002\u0010\u0017J\u000e\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010B\u001a\u00020?2\u0006\u0010C\u001a\u00020DJ:\u0010E\u001a\u00020?2\u0006\u0010F\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010G\u001a\u00020\u00032\u0006\u0010H\u001a\u00020\u00032\b\b\u0002\u00105\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u0003J+\u0010I\u001a\u00020\u0013*\u00020\u00132\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030KH\u0082\bø\u0001\u0000¢\u0006\u0004\bL\u0010MR\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\"R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010%\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0011\u0010'\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u000e\u0010)\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010+\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\"\"\u0004\b-\u0010.R&\u0010/\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0013@RX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b0\u00101R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u00103\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b4\u0010\u001bR\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u00105\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u001bR\u001c\u00107\u001a\u000208X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b9\u00101R\u0016\u0010\u0012\u001a\u00020\u0013X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u00102R\u0018\u0010:\u001a\u00020\u0003*\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0018\u0010%\u001a\u00020\u0003*\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010=\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006N"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "Landroidx/compose/foundation/lazy/grid/LazyGridItemInfo;", FirebaseAnalytics.Param.INDEX, "", Constants.KEY, "", "isVertical", "", "crossAxisSize", "mainAxisSpacing", "reverseLayout", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "beforeContentPadding", "afterContentPadding", "placeables", "", "Landroidx/compose/ui/layout/Placeable;", "visualOffset", "Landroidx/compose/ui/unit/IntOffset;", "contentType", "animator", "Landroidx/compose/foundation/lazy/grid/LazyGridItemPlacementAnimator;", "(ILjava/lang/Object;ZIIZLandroidx/compose/ui/unit/LayoutDirection;IILjava/util/List;JLjava/lang/Object;Landroidx/compose/foundation/lazy/grid/LazyGridItemPlacementAnimator;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "<set-?>", "column", "getColumn", "()I", "getContentType", "()Ljava/lang/Object;", "crossAxisOffset", "getCrossAxisOffset", "getCrossAxisSize", "getIndex", "()Z", "getKey", "mainAxisLayoutSize", "mainAxisSize", "getMainAxisSize", "mainAxisSizeWithSpacings", "getMainAxisSizeWithSpacings", "maxMainAxisOffset", "minMainAxisOffset", "nonScrollableItem", "getNonScrollableItem", "setNonScrollableItem", "(Z)V", "offset", "getOffset-nOcc-ac", "()J", "J", "placeablesCount", "getPlaceablesCount", "row", "getRow", ContentDisposition.Parameters.Size, "Landroidx/compose/ui/unit/IntSize;", "getSize-YbymL2g", "mainAxis", "getMainAxis--gyyYBs", "(J)I", "(Landroidx/compose/ui/layout/Placeable;)I", "applyScrollDelta", "", "delta", "getParentData", "place", "scope", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "position", "mainAxisOffset", "layoutWidth", "layoutHeight", "copy", "mainAxisMap", "Lkotlin/Function1;", "copy-4Tuh3kE", "(JLkotlin/jvm/functions/Function1;)J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyGridMeasuredItem implements LazyGridItemInfo {
    private final Object ArtificialStackFrames;
    final LazyGridItemPlacementAnimator ColorUtils;
    int ColorUtilsCompanion;
    private final Object CoroutineDebuggingKt;
    int FlutterError;
    private final int ICustomTabsCallback;
    private final int ICustomTabsCallbackDefault;
    private final long ICustomTabsCallbackStub;
    private final int ICustomTabsCallbackStubProxy;
    final boolean IsEnabledMessage;
    int IsEnabledMessageCompanion;
    long Messages_gKt;
    boolean ToggleMessage;
    final boolean ToggleMessageCompanion;
    final List<Placeable> WakelockPlusApi;
    final long WakelockPlusApiCodec;
    int WakelockPlusApiCompanion;
    private final int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final int WakelockPlusApiCompanionExternalSyntheticLambda1;
    int WakelockPlusApiCompanioncodec2;
    private final int _BOUNDARY;
    private final LayoutDirection _CREATION;

    /* JADX WARN: Multi-variable type inference failed */
    private LazyGridMeasuredItem(int i, Object obj, boolean z, int i2, int i3, boolean z2, LayoutDirection layoutDirection, int i4, int i5, List<? extends Placeable> list, long j, Object obj2, LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator) {
        long jFlutterError;
        int i6;
        this.ICustomTabsCallback = i;
        this.CoroutineDebuggingKt = obj;
        this.IsEnabledMessage = z;
        this._BOUNDARY = i2;
        this.ToggleMessageCompanion = z2;
        this._CREATION = layoutDirection;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i4;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i5;
        this.WakelockPlusApi = list;
        this.WakelockPlusApiCodec = j;
        this.ArtificialStackFrames = obj2;
        this.ColorUtils = lazyGridItemPlacementAnimator;
        this.ColorUtilsCompanion = Integer.MIN_VALUE;
        int size = list.size();
        int iMax = 0;
        for (int i7 = 0; i7 < size; i7++) {
            Placeable placeable = (Placeable) list.get(i7);
            if (this.IsEnabledMessage) {
                i6 = placeable.IsEnabledMessage;
            } else {
                i6 = placeable.Messages_gKt;
            }
            iMax = Math.max(iMax, i6);
        }
        this.ICustomTabsCallbackDefault = iMax;
        this.ICustomTabsCallbackStubProxy = RangesKt.coerceAtLeast(i3 + iMax, 0);
        if (this.IsEnabledMessage) {
            jFlutterError = IntSizeKt.FlutterError(this._BOUNDARY, iMax);
        } else {
            jFlutterError = IntSizeKt.FlutterError(iMax, this._BOUNDARY);
        }
        this.ICustomTabsCallbackStub = jFlutterError;
        IntOffset.Companion companion = IntOffset.INSTANCE;
        this.Messages_gKt = IntOffset.Companion.FlutterError();
        this.WakelockPlusApiCompanioncodec2 = -1;
        this.IsEnabledMessageCompanion = -1;
    }

    public final void IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6) {
        long jColorUtilsCompanion;
        boolean z = this.IsEnabledMessage;
        this.ColorUtilsCompanion = z ? i4 : i3;
        if (!z) {
            i3 = i4;
        }
        if (z && this._CREATION == LayoutDirection.Rtl) {
            i2 = (i3 - i2) - this._BOUNDARY;
        }
        if (this.IsEnabledMessage) {
            jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(i2, i);
        } else {
            jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(i, i2);
        }
        this.Messages_gKt = jColorUtilsCompanion;
        this.WakelockPlusApiCompanioncodec2 = i5;
        this.IsEnabledMessageCompanion = i6;
        this.WakelockPlusApiCompanion = -this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        this.FlutterError = this.ColorUtilsCompanion + this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final boolean getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final long getICustomTabsCallbackStub() {
        return this.ICustomTabsCallbackStub;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getWakelockPlusApiCompanioncodec2() {
        return this.WakelockPlusApiCompanioncodec2;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final long getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final int getICustomTabsCallbackStubProxy() {
        return this.ICustomTabsCallbackStubProxy;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final int getICustomTabsCallbackDefault() {
        return this.ICustomTabsCallbackDefault;
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final Object getCoroutineDebuggingKt() {
        return this.CoroutineDebuggingKt;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final int getICustomTabsCallback() {
        return this.ICustomTabsCallback;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final int get_BOUNDARY() {
        return this._BOUNDARY;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public /* synthetic */ LazyGridMeasuredItem(int i, Object obj, boolean z, int i2, int i3, boolean z2, LayoutDirection layoutDirection, int i4, int i5, List list, long j, Object obj2, LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, obj, z, i2, i3, z2, layoutDirection, i4, i5, list, j, obj2, lazyGridItemPlacementAnimator);
    }
}
