package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.LazyLayoutAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimationSpecsNode;
import androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ[\u0010\b\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\b\u0010\u001aJ\u0017\u0010\b\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\nH\u0002¢\u0006\u0004\b\b\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R$\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u00010$j\b\u0012\u0004\u0012\u00020\u0001`%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010&R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010'R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\n0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010'R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010'R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010'R\u0018\u0010-\u001a\u00020\u0014*\u00020\n8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010,"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListItemAnimator;", "", "<init>", "()V", "p0", "", "p1", "Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimation;", "IsEnabledMessageCompanion", "(Ljava/lang/Object;I)Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimation;", "Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "Landroidx/compose/foundation/lazy/LazyListItemAnimator$ItemInfo;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/foundation/lazy/LazyListMeasuredItem;ILandroidx/compose/foundation/lazy/LazyListItemAnimator$ItemInfo;)V", "", "p3", "Landroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;", "p4", "", "p5", "p6", "p7", "Lkotlinx/coroutines/CoroutineScope;", "p8", "(IIILjava/util/List;Landroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;ZZZLkotlinx/coroutines/CoroutineScope;)V", "(Landroidx/compose/foundation/lazy/LazyListMeasuredItem;)V", "ColorUtilsCompanion", "I", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "ColorUtils", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "", "FlutterError", "Ljava/util/Map;", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/IsEnabledMessageCompanion;", "Ljava/util/LinkedHashSet;", "Ljava/util/List;", "ToggleMessage", "WakelockPlusApi", "WakelockPlusApiCompanion", "Messages_gKt", "(Landroidx/compose/foundation/lazy/LazyListMeasuredItem;)Z", "ToggleMessageCompanion", "ItemInfo"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyListItemAnimator {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    LazyLayoutKeyIndexMap IsEnabledMessage;
    int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final Map<Object, ItemInfo> IsEnabledMessageCompanion = new LinkedHashMap();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final LinkedHashSet<Object> ColorUtils = new LinkedHashSet<>();

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final List<LazyListMeasuredItem> ToggleMessage = new ArrayList();

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final List<LazyListMeasuredItem> Messages_gKt = new ArrayList();

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final List<LazyListMeasuredItem> WakelockPlusApi = new ArrayList();

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final List<LazyListMeasuredItem> FlutterError = new ArrayList();

    /* JADX WARN: Removed duplicated region for block: B:60:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(int r26, int r27, int r28, java.util.List<androidx.compose.foundation.lazy.LazyListMeasuredItem> r29, androidx.compose.foundation.lazy.LazyListMeasuredItemProvider r30, boolean r31, boolean r32, boolean r33, kotlinx.coroutines.CoroutineScope r34) {
        /*
            Method dump skipped, instruction units count: 858
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.LazyListItemAnimator.IsEnabledMessageCompanion(int, int, int, java.util.List, androidx.compose.foundation.lazy.LazyListMeasuredItemProvider, boolean, boolean, boolean, kotlinx.coroutines.CoroutineScope):void");
    }

    private static void IsEnabledMessage(LazyListMeasuredItem p0, int p1, ItemInfo p2) {
        long jIsEnabledMessage;
        int[] iArr = p0._CREATION;
        int i = 0;
        long jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(iArr[0], iArr[1]);
        if (p0.getToggleMessageCompanion()) {
            jIsEnabledMessage = IntOffset.IsEnabledMessage(jColorUtilsCompanion, 0, p1, 1);
        } else {
            jIsEnabledMessage = IntOffset.IsEnabledMessage(jColorUtilsCompanion, p1, 0, 2);
        }
        LazyLayoutAnimation[] lazyLayoutAnimationArr = p2.ColorUtilsCompanion;
        int length = lazyLayoutAnimationArr.length;
        int i2 = 0;
        while (i < length) {
            LazyLayoutAnimation lazyLayoutAnimation = lazyLayoutAnimationArr[i];
            if (lazyLayoutAnimation != null) {
                int[] iArr2 = p0._CREATION;
                int i3 = i2 * 2;
                long jColorUtilsCompanion2 = IntOffsetKt.ColorUtilsCompanion(iArr2[i3], iArr2[i3 + 1]);
                long jColorUtilsCompanion3 = IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(jColorUtilsCompanion2) - IntOffset.ColorUtilsCompanion(jColorUtilsCompanion), IntOffset.ToggleMessageCompanion(jColorUtilsCompanion2) - IntOffset.ToggleMessageCompanion(jColorUtilsCompanion));
                lazyLayoutAnimation.WakelockPlusApiCompanion = IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(jIsEnabledMessage) + IntOffset.ColorUtilsCompanion(jColorUtilsCompanion3), IntOffset.ToggleMessageCompanion(jIsEnabledMessage) + IntOffset.ToggleMessageCompanion(jColorUtilsCompanion3));
            }
            i++;
            i2++;
        }
    }

    private final void IsEnabledMessageCompanion(LazyListMeasuredItem p0) {
        LazyLayoutAnimation[] lazyLayoutAnimationArr = ((ItemInfo) MapsKt.getValue(this.IsEnabledMessageCompanion, p0.getMessages_gKt())).ColorUtilsCompanion;
        int length = lazyLayoutAnimationArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            LazyLayoutAnimation lazyLayoutAnimation = lazyLayoutAnimationArr[i];
            if (lazyLayoutAnimation != null) {
                int[] iArr = p0._CREATION;
                int i3 = i2 * 2;
                long jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(iArr[i3], iArr[i3 + 1]);
                long j = lazyLayoutAnimation.WakelockPlusApiCompanion;
                LazyLayoutAnimation.Companion companion = LazyLayoutAnimation.INSTANCE;
                if (!IntOffset.IsEnabledMessageCompanion(j, LazyLayoutAnimation.Companion.FlutterError()) && !IntOffset.IsEnabledMessageCompanion(j, jColorUtilsCompanion)) {
                    lazyLayoutAnimation.IsEnabledMessage(IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(jColorUtilsCompanion) - IntOffset.ColorUtilsCompanion(j), IntOffset.ToggleMessageCompanion(jColorUtilsCompanion) - IntOffset.ToggleMessageCompanion(j)));
                }
                lazyLayoutAnimation.WakelockPlusApiCompanion = jColorUtilsCompanion;
            }
            i++;
            i2++;
        }
    }

    public final LazyLayoutAnimation IsEnabledMessageCompanion(Object p0, int p1) {
        LazyLayoutAnimation[] lazyLayoutAnimationArr;
        ItemInfo itemInfo = this.IsEnabledMessageCompanion.get(p0);
        if (itemInfo == null || (lazyLayoutAnimationArr = itemInfo.ColorUtilsCompanion) == null) {
            return null;
        }
        return lazyLayoutAnimationArr[p1];
    }

    private static boolean ColorUtilsCompanion(LazyListMeasuredItem lazyListMeasuredItem) {
        int size = lazyListMeasuredItem.ICustomTabsCallback.size();
        for (int i = 0; i < size; i++) {
            if (LazyListItemAnimatorKt.FlutterError(lazyListMeasuredItem.ICustomTabsCallback.get(i).getICustomTabsServiceDefault()) != null) {
                return true;
            }
        }
        return false;
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR.\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b8\u0007@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListItemAnimator$ItemInfo;", "", "<init>", "()V", "Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "p0", "Lkotlinx/coroutines/CoroutineScope;", "p1", "", "IsEnabledMessage", "(Landroidx/compose/foundation/lazy/LazyListMeasuredItem;Lkotlinx/coroutines/CoroutineScope;)V", "", "Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimation;", "IsEnabledMessageCompanion", "[Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimation;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class ItemInfo {

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        LazyLayoutAnimation[] ColorUtilsCompanion = LazyListItemAnimatorKt.IsEnabledMessageCompanion;

        public final void IsEnabledMessage(LazyListMeasuredItem p0, CoroutineScope p1) {
            int length = this.ColorUtilsCompanion.length;
            for (int size = p0.ICustomTabsCallback.size(); size < length; size++) {
                LazyLayoutAnimation lazyLayoutAnimation = this.ColorUtilsCompanion[size];
                if (lazyLayoutAnimation != null) {
                    lazyLayoutAnimation.ToggleMessage();
                }
            }
            if (this.ColorUtilsCompanion.length != p0.ICustomTabsCallback.size()) {
                Object[] objArrCopyOf = Arrays.copyOf(this.ColorUtilsCompanion, p0.ICustomTabsCallback.size());
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
                this.ColorUtilsCompanion = (LazyLayoutAnimation[]) objArrCopyOf;
            }
            int size2 = p0.ICustomTabsCallback.size();
            for (int i = 0; i < size2; i++) {
                LazyLayoutAnimationSpecsNode lazyLayoutAnimationSpecsNodeFlutterError = LazyListItemAnimatorKt.FlutterError(p0.ICustomTabsCallback.get(i).getICustomTabsServiceDefault());
                if (lazyLayoutAnimationSpecsNodeFlutterError == null) {
                    LazyLayoutAnimation lazyLayoutAnimation2 = this.ColorUtilsCompanion[i];
                    if (lazyLayoutAnimation2 != null) {
                        lazyLayoutAnimation2.ToggleMessage();
                    }
                    this.ColorUtilsCompanion[i] = null;
                } else {
                    LazyLayoutAnimation lazyLayoutAnimation3 = this.ColorUtilsCompanion[i];
                    if (lazyLayoutAnimation3 == null) {
                        lazyLayoutAnimation3 = new LazyLayoutAnimation(p1);
                        this.ColorUtilsCompanion[i] = lazyLayoutAnimation3;
                    }
                    lazyLayoutAnimation3.ColorUtils = lazyLayoutAnimationSpecsNodeFlutterError.IsEnabledMessageCompanion;
                    lazyLayoutAnimation3.WakelockPlusApi = lazyLayoutAnimationSpecsNodeFlutterError.ColorUtilsCompanion;
                }
            }
        }
    }
}
