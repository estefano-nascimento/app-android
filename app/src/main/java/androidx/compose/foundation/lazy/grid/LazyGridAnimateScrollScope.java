package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000fJ9\u0010\u0016\u001a\u00020\u00132'\u0010\u0003\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0010¢\u0006\u0002\b\u0015H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\r\u001a\u00020\u0013*\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0018R\u0014\u0010\t\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0014\u0010\r\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0019R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0019"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridAnimateScrollScope;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "p0", "<init>", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;)V", "", "p1", "", "ColorUtilsCompanion", "(II)F", "Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;", "", "IsEnabledMessage", "(Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;Z)I", "(I)I", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/ScrollScope;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "FlutterError", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Landroidx/compose/foundation/gestures/ScrollScope;II)V", "()I", "ColorUtils", "IsEnabledMessageCompanion", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "WakelockPlusApi"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyGridAnimateScrollScope implements LazyLayoutAnimateScrollScope {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final LazyGridState FlutterError;

    public LazyGridAnimateScrollScope(LazyGridState lazyGridState) {
        this.FlutterError = lazyGridState;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final int FlutterError() {
        return this.FlutterError.WakelockPlusApi.ColorUtils();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final int ColorUtilsCompanion() {
        return this.FlutterError.WakelockPlusApi.FlutterError();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final int ColorUtils() {
        LazyGridItemInfo lazyGridItemInfo = (LazyGridItemInfo) CollectionsKt.lastOrNull((List) this.FlutterError.IsEnabledMessage.getIsEnabledMessage().WakelockPlusApi());
        if (lazyGridItemInfo != null) {
            return lazyGridItemInfo.getICustomTabsCallback();
        }
        return 0;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final int IsEnabledMessageCompanion() {
        return this.FlutterError.IsEnabledMessage.getIsEnabledMessage().getArtificialStackFrames();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final int IsEnabledMessage() {
        return IsEnabledMessage(this.FlutterError.IsEnabledMessage.getIsEnabledMessage(), this.FlutterError.FlutterError);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final int IsEnabledMessage(int p0) {
        LazyGridItemInfo lazyGridItemInfo;
        List<LazyGridItemInfo> listWakelockPlusApi = this.FlutterError.IsEnabledMessage.getIsEnabledMessage().WakelockPlusApi();
        int size = listWakelockPlusApi.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                lazyGridItemInfo = null;
                break;
            }
            lazyGridItemInfo = listWakelockPlusApi.get(i);
            if (lazyGridItemInfo.getICustomTabsCallback() == p0) {
                break;
            }
            i++;
        }
        LazyGridItemInfo lazyGridItemInfo2 = lazyGridItemInfo;
        if (lazyGridItemInfo2 == null) {
            return 0;
        }
        if (this.FlutterError.FlutterError) {
            return IntOffset.ToggleMessageCompanion(lazyGridItemInfo2.getMessages_gKt());
        }
        return IntOffset.ColorUtilsCompanion(lazyGridItemInfo2.getMessages_gKt());
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final void IsEnabledMessage(ScrollScope scrollScope, int i, int i2) {
        this.FlutterError.FlutterError(i, i2);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final float ColorUtilsCompanion(int p0, int p1) {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0();
        int iIsEnabledMessage = IsEnabledMessage(this.FlutterError.IsEnabledMessage.getIsEnabledMessage(), this.FlutterError.FlutterError);
        int iColorUtils = ((p0 - this.FlutterError.WakelockPlusApi.ColorUtils()) + ((iWakelockPlusApiCompanionExternalSyntheticLambda0 - 1) * (p0 < this.FlutterError.WakelockPlusApi.ColorUtils() ? -1 : 1))) / iWakelockPlusApiCompanionExternalSyntheticLambda0;
        int iMin = Math.min(Math.abs(p1), iIsEnabledMessage);
        if (p1 < 0) {
            iMin *= -1;
        }
        return ((iIsEnabledMessage * iColorUtils) + iMin) - this.FlutterError.WakelockPlusApi.FlutterError();
    }

    private static int IsEnabledMessage(LazyGridLayoutInfo p0, final boolean p1) {
        int iColorUtilsCompanion;
        final List<LazyGridItemInfo> listWakelockPlusApi = p0.WakelockPlusApi();
        Function1<Integer, Integer> function1 = new Function1<Integer, Integer>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridAnimateScrollScope$calculateLineAverageMainAxisSize$lineOf$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Integer invoke(Integer num) {
                return ColorUtilsCompanion(num.intValue());
            }

            public final Integer ColorUtilsCompanion(int i) {
                return Integer.valueOf(p1 ? listWakelockPlusApi.get(i).getWakelockPlusApiCompanioncodec2() : listWakelockPlusApi.get(i).getIsEnabledMessageCompanion());
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        };
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < listWakelockPlusApi.size()) {
            int iIntValue = function1.invoke(Integer.valueOf(i)).intValue();
            if (iIntValue == -1) {
                i++;
            } else {
                int iMax = 0;
                while (i < listWakelockPlusApi.size() && function1.invoke(Integer.valueOf(i)).intValue() == iIntValue) {
                    if (p1) {
                        iColorUtilsCompanion = IntSize.IsEnabledMessageCompanion(listWakelockPlusApi.get(i).getICustomTabsCallbackStub());
                    } else {
                        iColorUtilsCompanion = IntSize.ColorUtilsCompanion(listWakelockPlusApi.get(i).getICustomTabsCallbackStub());
                    }
                    iMax = Math.max(iMax, iColorUtilsCompanion);
                    i++;
                }
                i2 += iMax;
                i3++;
            }
        }
        return (i2 / i3) + p0.getMessages_gKt();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public final Object FlutterError(Function2<? super ScrollScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(MutatePriority.Default, function2, continuation);
        return objColorUtilsCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objColorUtilsCompanion : Unit.INSTANCE;
    }
}
