package androidx.compose.ui.layout;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.layout.Measured;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J=\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0019\u0010\r\u001a\u0015\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n¢\u0006\u0002\b\fH$ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR'\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068\u0005@BX\u0084\u000eø\u0001\u0001¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00148\u0007@BX\u0087\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u000e\u001a\u00020\u00148WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R-\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u001a8\u0005@EX\u0085\u000eø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001b\u0010\u0010\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0015\u001a\u00020\u00148WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0019R-\u0010\u0018\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020 8\u0005@EX\u0085\u000eø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010\u001eR\u001e\u0010\"\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00148\u0007@BX\u0087\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/layout/Placeable;", "Landroidx/compose/ui/layout/Measured;", "<init>", "()V", "", "WakelockPlusApiCodec", "Landroidx/compose/ui/unit/IntOffset;", "p0", "", "p1", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Lkotlin/ExtensionFunctionType;", "p2", "FlutterError", "(JFLkotlin/jvm/functions/Function1;)V", "J", "t_", "()J", "ColorUtils", "", "IsEnabledMessageCompanion", "I", "IsEnabledMessage", "ToggleMessage", "()I", "Landroidx/compose/ui/unit/IntSize;", "ColorUtilsCompanion", "ArtificialStackFrames", "WakelockPlusApiCompanion", "(J)V", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/unit/Constraints;", "r_", "Messages_gKt", "PlacementScope"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class Placeable implements Measured {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public int Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private long ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public int IsEnabledMessage;
    private long ColorUtilsCompanion = IntSizeKt.FlutterError(0, 0);

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private long ToggleMessage = PlaceableKt.IsEnabledMessage;

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void FlutterError(long p0, float p1, Function1<? super GraphicsLayerScope, Unit> p2);

    public Placeable() {
        IntOffset.Companion companion = IntOffset.INSTANCE;
        this.ColorUtils = IntOffset.Companion.FlutterError();
    }

    public int WakelockPlusApiCompanioncodec2() {
        return IntSize.ColorUtilsCompanion(this.ColorUtilsCompanion);
    }

    public int ToggleMessage() {
        return IntSize.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
    }

    public final void WakelockPlusApiCompanion(long j) {
        if (IntSize.IsEnabledMessageCompanion(this.ColorUtilsCompanion, j)) {
            return;
        }
        this.ColorUtilsCompanion = j;
        WakelockPlusApiCodec();
    }

    private final void WakelockPlusApiCodec() {
        this.Messages_gKt = RangesKt.coerceIn(IntSize.ColorUtilsCompanion(this.ColorUtilsCompanion), Constraints.WakelockPlusApi(this.ToggleMessage), Constraints.WakelockPlusApiCompanion(this.ToggleMessage));
        this.IsEnabledMessage = RangesKt.coerceIn(IntSize.IsEnabledMessageCompanion(this.ColorUtilsCompanion), Constraints.ToggleMessage(this.ToggleMessage), Constraints.Messages_gKt(this.ToggleMessage));
        this.ColorUtils = IntOffsetKt.ColorUtilsCompanion((this.Messages_gKt - IntSize.ColorUtilsCompanion(this.ColorUtilsCompanion)) / 2, (this.IsEnabledMessage - IntSize.IsEnabledMessageCompanion(this.ColorUtilsCompanion)) / 2);
    }

    public final void Messages_gKt(long j) {
        if (Constraints.IsEnabledMessage(this.ToggleMessage, j)) {
            return;
        }
        this.ToggleMessage = j;
        WakelockPlusApiCodec();
    }

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b'\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u000f\u001a\u00020\u0010*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J$\u0010\u000f\u001a\u00020\u0010*\u00020\u00112\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\u0015JD\u0010\u001a\u001a\u00020\u0010*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u001b\b\b\u0010\u001b\u001a\u0015\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001c¢\u0006\u0002\b\u001eH\u0080\bø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 JD\u0010!\u001a\u00020\u0010*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u001b\b\b\u0010\u001b\u001a\u0015\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001c¢\u0006\u0002\b\u001eH\u0080\bø\u0001\u0000¢\u0006\u0004\b\"\u0010 J&\u0010#\u001a\u00020\u0010*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015ø\u0001\u0000¢\u0006\u0004\b$\u0010\u0017J$\u0010#\u001a\u00020\u0010*\u00020\u00112\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\u0015JA\u0010%\u001a\u00020\u0010*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u0019\b\u0002\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00100\u001c¢\u0006\u0002\b\u001eø\u0001\u0000¢\u0006\u0004\b&\u0010 J?\u0010%\u001a\u00020\u0010*\u00020\u00112\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u0019\b\u0002\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00100\u001c¢\u0006\u0002\b\u001eJA\u0010'\u001a\u00020\u0010*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u0019\b\u0002\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00100\u001c¢\u0006\u0002\b\u001eø\u0001\u0000¢\u0006\u0004\b(\u0010 J?\u0010'\u001a\u00020\u0010*\u00020\u00112\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u0019\b\u0002\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00100\u001c¢\u0006\u0002\b\u001eR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX¤\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00020\fX¤\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006)"}, d2 = {"Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "()V", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "getCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "parentLayoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getParentLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "parentWidth", "", "getParentWidth", "()I", "place", "", "Landroidx/compose/ui/layout/Placeable;", "position", "Landroidx/compose/ui/unit/IntOffset;", "zIndex", "", "place-70tqf50", "(Landroidx/compose/ui/layout/Placeable;JF)V", "x", "y", "placeApparentToRealOffset", "layerBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Lkotlin/ExtensionFunctionType;", "placeApparentToRealOffset-aW-9-wM$ui_release", "(Landroidx/compose/ui/layout/Placeable;JFLkotlin/jvm/functions/Function1;)V", "placeAutoMirrored", "placeAutoMirrored-aW-9-wM$ui_release", "placeRelative", "placeRelative-70tqf50", "placeRelativeWithLayer", "placeRelativeWithLayer-aW-9-wM", "placeWithLayer", "placeWithLayer-aW-9-wM", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static abstract class PlacementScope {
        protected abstract LayoutDirection FlutterError();

        protected abstract int IsEnabledMessageCompanion();

        public static void IsEnabledMessage(Placeable placeable, int i, int i2, float f) {
            long jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(i, i2);
            long j = placeable.ColorUtils;
            placeable.FlutterError(IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(jColorUtilsCompanion) + IntOffset.ColorUtilsCompanion(j), IntOffset.ToggleMessageCompanion(jColorUtilsCompanion) + IntOffset.ToggleMessageCompanion(j)), f, null);
        }

        public static /* synthetic */ void FlutterError(PlacementScope placementScope, Placeable placeable, long j, Function1 function1, int i) {
            if ((i & 4) != 0) {
                function1 = PlaceableKt.IsEnabledMessageCompanion;
            }
            if (placementScope.FlutterError() != LayoutDirection.Ltr && placementScope.IsEnabledMessageCompanion() != 0) {
                j = IntOffsetKt.ColorUtilsCompanion((placementScope.IsEnabledMessageCompanion() - placeable.Messages_gKt) - IntOffset.ColorUtilsCompanion(j), IntOffset.ToggleMessageCompanion(j));
            }
            long j2 = placeable.ColorUtils;
            placeable.FlutterError(IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(j) + IntOffset.ColorUtilsCompanion(j2), IntOffset.ToggleMessageCompanion(j) + IntOffset.ToggleMessageCompanion(j2)), 0.0f, function1);
        }

        public static /* synthetic */ void IsEnabledMessageCompanion(PlacementScope placementScope, Placeable placeable, int i, int i2) {
            Function1 function1 = PlaceableKt.IsEnabledMessageCompanion;
            long jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(i, i2);
            if (placementScope.FlutterError() != LayoutDirection.Ltr && placementScope.IsEnabledMessageCompanion() != 0) {
                jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion((placementScope.IsEnabledMessageCompanion() - placeable.Messages_gKt) - IntOffset.ColorUtilsCompanion(jColorUtilsCompanion), IntOffset.ToggleMessageCompanion(jColorUtilsCompanion));
            }
            long j = placeable.ColorUtils;
            placeable.FlutterError(IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(jColorUtilsCompanion) + IntOffset.ColorUtilsCompanion(j), IntOffset.ToggleMessageCompanion(jColorUtilsCompanion) + IntOffset.ToggleMessageCompanion(j)), 0.0f, function1);
        }

        public static /* synthetic */ void IsEnabledMessage(Placeable placeable, int i, int i2, Function1 function1, int i3) {
            if ((i3 & 8) != 0) {
                function1 = PlaceableKt.IsEnabledMessageCompanion;
            }
            ColorUtils(placeable, i, i2, 0.0f, function1);
        }

        public static void ColorUtils(Placeable placeable, int i, int i2, float f, Function1<? super GraphicsLayerScope, Unit> function1) {
            long jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(i, i2);
            long j = placeable.ColorUtils;
            placeable.FlutterError(IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(jColorUtilsCompanion) + IntOffset.ColorUtilsCompanion(j), IntOffset.ToggleMessageCompanion(jColorUtilsCompanion) + IntOffset.ToggleMessageCompanion(j)), 0.0f, function1);
        }

        public static /* synthetic */ void ColorUtilsCompanion(Placeable placeable, long j, Function1 function1, int i) {
            if ((i & 4) != 0) {
                function1 = PlaceableKt.IsEnabledMessageCompanion;
            }
            FlutterError(placeable, j, 0.0f, function1);
        }

        public static void IsEnabledMessage(Placeable placeable, long j, float f) {
            long j2 = placeable.ColorUtils;
            placeable.FlutterError(IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(j) + IntOffset.ColorUtilsCompanion(j2), IntOffset.ToggleMessageCompanion(j) + IntOffset.ToggleMessageCompanion(j2)), f, null);
        }

        public static void FlutterError(Placeable placeable, long j, float f, Function1<? super GraphicsLayerScope, Unit> function1) {
            long j2 = placeable.ColorUtils;
            placeable.FlutterError(IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(j) + IntOffset.ColorUtilsCompanion(j2), IntOffset.ToggleMessageCompanion(j) + IntOffset.ToggleMessageCompanion(j2)), f, function1);
        }

        public static /* synthetic */ void IsEnabledMessage(PlacementScope placementScope, Placeable placeable, int i, int i2) {
            long jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(i, i2);
            if (placementScope.FlutterError() != LayoutDirection.Ltr && placementScope.IsEnabledMessageCompanion() != 0) {
                jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion((placementScope.IsEnabledMessageCompanion() - placeable.Messages_gKt) - IntOffset.ColorUtilsCompanion(jColorUtilsCompanion), IntOffset.ToggleMessageCompanion(jColorUtilsCompanion));
            }
            long j = placeable.ColorUtils;
            placeable.FlutterError(IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(jColorUtilsCompanion) + IntOffset.ColorUtilsCompanion(j), IntOffset.ToggleMessageCompanion(jColorUtilsCompanion) + IntOffset.ToggleMessageCompanion(j)), 0.0f, null);
        }

        public static /* synthetic */ void IsEnabledMessage(PlacementScope placementScope, Placeable placeable, long j) {
            if (placementScope.FlutterError() != LayoutDirection.Ltr && placementScope.IsEnabledMessageCompanion() != 0) {
                j = IntOffsetKt.ColorUtilsCompanion((placementScope.IsEnabledMessageCompanion() - placeable.Messages_gKt) - IntOffset.ColorUtilsCompanion(j), IntOffset.ToggleMessageCompanion(j));
            }
            long j2 = placeable.ColorUtils;
            placeable.FlutterError(IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(j) + IntOffset.ColorUtilsCompanion(j2), IntOffset.ToggleMessageCompanion(j) + IntOffset.ToggleMessageCompanion(j2)), 0.0f, null);
        }
    }

    /* JADX INFO: renamed from: FlutterError */
    public /* synthetic */ Object getICustomTabsServiceDefault() {
        return Measured.CC.FlutterError();
    }

    /* JADX INFO: renamed from: r_, reason: from getter */
    protected final long getToggleMessage() {
        return this.ToggleMessage;
    }

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from getter */
    protected final long getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: t_, reason: from getter */
    protected final long getColorUtils() {
        return this.ColorUtils;
    }
}
