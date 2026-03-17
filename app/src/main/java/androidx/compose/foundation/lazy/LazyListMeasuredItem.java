package androidx.compose.foundation.lazy;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001c\n\u0002\u0010\u0015\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010 \u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010\u001e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010 \u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010#R\u0016\u0010$\u001a\u0004\u0018\u00010\u00158\u0016X\u0096\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0017\u0010+\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b*\u0010#\u001a\u0004\b+\u0010,R\u0016\u0010*\u001a\u0004\u0018\u00010\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u0010\"\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b/\u0010#\u001a\u0004\b \u0010,R\u001a\u00102\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u00100\u001a\u0004\b*\u00101R\u001a\u0010'\u001a\u00020\u00158\u0017X\u0097\u0004¢\u0006\f\n\u0004\b3\u0010)\u001a\u0004\b&\u00104R\u0014\u0010(\u001a\u00020\r8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b7\u0010#R\u0016\u00103\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b8\u0010#R\u0016\u00105\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b9\u0010#R\u0016\u0010/\u001a\u00020\u00078\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b+\u00100R$\u0010-\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0017@RX\u0097\u000e¢\u0006\f\n\u0004\b \u0010#\u001a\u0004\b$\u0010,R\u0014\u0010<\u001a\u00020:8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b&\u0010;R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b2\u0010=R\u0014\u0010>\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b<\u00100R\u001a\u0010?\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b?\u0010#\u001a\u0004\b\u001e\u0010,R\u001a\u00108\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b>\u0010#\u001a\u0004\b(\u0010,R\u0014\u0010A\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b@\u0010#R\u0016\u0010D\u001a\u0004\u0018\u00010\u000b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0017\u0010@\u001a\u00020\u00138\u0002X\u0083\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\bE\u0010F\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "Landroidx/compose/foundation/lazy/LazyListItemInfo;", "", "p0", "", "Landroidx/compose/ui/layout/Placeable;", "p1", "", "p2", "Landroidx/compose/ui/Alignment$Horizontal;", "p3", "Landroidx/compose/ui/Alignment$Vertical;", "p4", "Landroidx/compose/ui/unit/LayoutDirection;", "p5", "p6", "p7", "p8", "p9", "Landroidx/compose/ui/unit/IntOffset;", "p10", "", "p11", "p12", "Landroidx/compose/foundation/lazy/LazyListItemAnimator;", "p13", "<init>", "(ILjava/util/List;ZLandroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/ui/unit/LayoutDirection;ZIIIJLjava/lang/Object;Ljava/lang/Object;Landroidx/compose/foundation/lazy/LazyListItemAnimator;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/layout/Placeable$PlacementScope;Z)V", "IsEnabledMessage", "(III)V", "WakelockPlusApi", "I", "FlutterError", "Landroidx/compose/foundation/lazy/LazyListItemAnimator;", "IsEnabledMessageCompanion", "Messages_gKt", "ToggleMessage", "Ljava/lang/Object;", "WakelockPlusApiCompanion", "ColorUtils", "()I", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/Alignment$Horizontal;", "WakelockPlusApiCodec", "Z", "()Z", "ToggleMessageCompanion", "ArtificialStackFrames", "()Ljava/lang/Object;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/ui/unit/LayoutDirection;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ICustomTabsCallbackDefault", "ICustomTabsCallback", "", "[I", "_CREATION", "Ljava/util/List;", "_BOUNDARY", "CoroutineDebuggingKt", "ICustomTabsCallbackStub", "ICustomTabsServiceDefault", "ICustomTabsService", "Landroidx/compose/ui/Alignment$Vertical;", "ICustomTabsCallbackStubProxy", "ICustomTabsCallback_Parcel", "J"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyListMeasuredItem implements LazyListItemInfo {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Object Messages_gKt;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    boolean WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final boolean ToggleMessageCompanion;
    private final int CoroutineDebuggingKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final LazyListItemAnimator IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private int ArtificialStackFrames;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private final int ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private final long ICustomTabsCallbackStub;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private final Alignment.Vertical ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final int[] _CREATION;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Object FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    final List<Placeable> ICustomTabsCallback;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final int WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int ColorUtils;
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final LayoutDirection ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Alignment.Horizontal WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final int ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final boolean _BOUNDARY;

    /* JADX WARN: Multi-variable type inference failed */
    private LazyListMeasuredItem(int i, List<? extends Placeable> list, boolean z, Alignment.Horizontal horizontal, Alignment.Vertical vertical, LayoutDirection layoutDirection, boolean z2, int i2, int i3, int i4, long j, Object obj, Object obj2, LazyListItemAnimator lazyListItemAnimator) {
        int i5;
        int i6;
        this.WakelockPlusApi = i;
        this.ICustomTabsCallback = list;
        this.ToggleMessageCompanion = z;
        this.WakelockPlusApiCompanion = horizontal;
        this.ICustomTabsCallbackStubProxy = vertical;
        this.ToggleMessage = layoutDirection;
        this._BOUNDARY = z2;
        this.IsEnabledMessage = i2;
        this.ColorUtilsCompanion = i3;
        this.ICustomTabsServiceDefault = i4;
        this.ICustomTabsCallbackStub = j;
        this.Messages_gKt = obj;
        this.FlutterError = obj2;
        this.IsEnabledMessageCompanion = lazyListItemAnimator;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = Integer.MIN_VALUE;
        int size = list.size();
        int i7 = 0;
        int iMax = 0;
        for (int i8 = 0; i8 < size; i8++) {
            Placeable placeable = (Placeable) list.get(i8);
            if (this.ToggleMessageCompanion) {
                i5 = placeable.IsEnabledMessage;
            } else {
                i5 = placeable.Messages_gKt;
            }
            i7 += i5;
            if (!this.ToggleMessageCompanion) {
                i6 = placeable.IsEnabledMessage;
            } else {
                i6 = placeable.Messages_gKt;
            }
            iMax = Math.max(iMax, i6);
        }
        this.CoroutineDebuggingKt = i7;
        this.ICustomTabsCallbackDefault = RangesKt.coerceAtLeast(getCoroutineDebuggingKt() + this.ICustomTabsServiceDefault, 0);
        this.ColorUtils = iMax;
        this._CREATION = new int[this.ICustomTabsCallback.size() * 2];
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(androidx.compose.ui.layout.Placeable.PlacementScope r18, boolean r19) {
        /*
            Method dump skipped, instruction units count: 327
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.LazyListMeasuredItem.ColorUtilsCompanion(androidx.compose.ui.layout.Placeable$PlacementScope, boolean):void");
    }

    public final void IsEnabledMessage(int p0, int p1, int p2) {
        int i;
        this.WakelockPlusApiCompanioncodec2 = p0;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = this.ToggleMessageCompanion ? p2 : p1;
        List<Placeable> list = this.ICustomTabsCallback;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Placeable placeable = list.get(i2);
            int i3 = i2 * 2;
            if (this.ToggleMessageCompanion) {
                int[] iArr = this._CREATION;
                Alignment.Horizontal horizontal = this.WakelockPlusApiCompanion;
                if (horizontal == null) {
                    throw new IllegalArgumentException("null horizontalAlignment when isVertical == true".toString());
                }
                iArr[i3] = horizontal.IsEnabledMessage(placeable.Messages_gKt, p1, this.ToggleMessage);
                this._CREATION[i3 + 1] = p0;
                i = placeable.IsEnabledMessage;
            } else {
                int[] iArr2 = this._CREATION;
                iArr2[i3] = p0;
                Alignment.Vertical vertical = this.ICustomTabsCallbackStubProxy;
                if (vertical == null) {
                    throw new IllegalArgumentException("null verticalAlignment when isVertical == false".toString());
                }
                iArr2[i3 + 1] = vertical.FlutterError(placeable.IsEnabledMessage, p2);
                i = placeable.Messages_gKt;
            }
            p0 += i;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -this.IsEnabledMessage;
        this.ArtificialStackFrames = this.WakelockPlusApiCompanionExternalSyntheticLambda0 + this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final boolean getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final int getICustomTabsCallbackDefault() {
        return this.ICustomTabsCallbackDefault;
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemInfo
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getCoroutineDebuggingKt() {
        return this.CoroutineDebuggingKt;
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemInfo
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getWakelockPlusApiCompanioncodec2() {
        return this.WakelockPlusApiCompanioncodec2;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final Object getMessages_gKt() {
        return this.Messages_gKt;
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemInfo
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }

    public /* synthetic */ LazyListMeasuredItem(int i, List list, boolean z, Alignment.Horizontal horizontal, Alignment.Vertical vertical, LayoutDirection layoutDirection, boolean z2, int i2, int i3, int i4, long j, Object obj, Object obj2, LazyListItemAnimator lazyListItemAnimator, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, list, z, horizontal, vertical, layoutDirection, z2, i2, i3, i4, j, obj, obj2, lazyListItemAnimator);
    }
}
