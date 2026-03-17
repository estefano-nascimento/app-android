package androidx.compose.foundation.lazy;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ9\u0010\u0013\u001a\u00020\u00102'\u0010\u0003\u001a#\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00110\r¢\u0006\u0002\b\u0012H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u000b\u001a\u00020\u0010*\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0016R\u0014\u0010\u0013\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0016R\u0014\u0010\u000b\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0016R\u0014\u0010\t\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0016"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListAnimateScrollScope;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;", "Landroidx/compose/foundation/lazy/LazyListState;", "p0", "<init>", "(Landroidx/compose/foundation/lazy/LazyListState;)V", "", "p1", "", "ColorUtilsCompanion", "(II)F", "IsEnabledMessage", "(I)I", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/ScrollScope;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "FlutterError", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Landroidx/compose/foundation/gestures/ScrollScope;II)V", "()I", "IsEnabledMessageCompanion", "ColorUtils", "Landroidx/compose/foundation/lazy/LazyListState;", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyListAnimateScrollScope implements LazyLayoutAnimateScrollScope {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final LazyListState ColorUtils;

    public LazyListAnimateScrollScope(LazyListState lazyListState) {
        this.ColorUtils = lazyListState;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final int FlutterError() {
        return this.ColorUtils.WakelockPlusApiCodec.ColorUtilsCompanion();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final int ColorUtilsCompanion() {
        return this.ColorUtils.WakelockPlusApiCodec.IsEnabledMessage();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final int ColorUtils() {
        LazyListItemInfo lazyListItemInfo = (LazyListItemInfo) CollectionsKt.lastOrNull((List) this.ColorUtils.Messages_gKt.getIsEnabledMessage().ToggleMessage());
        if (lazyListItemInfo != null) {
            return lazyListItemInfo.getWakelockPlusApi();
        }
        return 0;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final int IsEnabledMessageCompanion() {
        return this.ColorUtils.Messages_gKt.getIsEnabledMessage().getWakelockPlusApiCodec();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final int IsEnabledMessage(int p0) {
        LazyListItemInfo lazyListItemInfo;
        List<LazyListItemInfo> listToggleMessage = this.ColorUtils.Messages_gKt.getIsEnabledMessage().ToggleMessage();
        int size = listToggleMessage.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                lazyListItemInfo = null;
                break;
            }
            lazyListItemInfo = listToggleMessage.get(i);
            if (lazyListItemInfo.getWakelockPlusApi() == p0) {
                break;
            }
            i++;
        }
        LazyListItemInfo lazyListItemInfo2 = lazyListItemInfo;
        if (lazyListItemInfo2 != null) {
            return lazyListItemInfo2.getWakelockPlusApiCompanioncodec2();
        }
        return 0;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final void IsEnabledMessage(ScrollScope scrollScope, int i, int i2) {
        this.ColorUtils.FlutterError(i, i2);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final float ColorUtilsCompanion(int p0, int p1) {
        int iIsEnabledMessage = IsEnabledMessage();
        int iColorUtilsCompanion = this.ColorUtils.WakelockPlusApiCodec.ColorUtilsCompanion();
        int iMin = Math.min(Math.abs(p1), iIsEnabledMessage);
        if (p1 < 0) {
            iMin *= -1;
        }
        return ((iIsEnabledMessage * (p0 - iColorUtilsCompanion)) + iMin) - this.ColorUtils.WakelockPlusApiCodec.IsEnabledMessage();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final Object FlutterError(Function2<? super ScrollScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion(MutatePriority.Default, function2, continuation);
        return objColorUtilsCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objColorUtilsCompanion : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final int IsEnabledMessage() {
        LazyListMeasureResult isEnabledMessage = this.ColorUtils.Messages_gKt.getIsEnabledMessage();
        List<LazyListItemInfo> listToggleMessage = isEnabledMessage.ToggleMessage();
        int size = listToggleMessage.size();
        int coroutineDebuggingKt = 0;
        for (int i = 0; i < size; i++) {
            coroutineDebuggingKt += listToggleMessage.get(i).getCoroutineDebuggingKt();
        }
        return (coroutineDebuggingKt / listToggleMessage.size()) + isEnabledMessage.getMessages_gKt();
    }
}
