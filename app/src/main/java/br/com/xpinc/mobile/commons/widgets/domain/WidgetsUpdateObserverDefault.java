package br.com.xpinc.mobile.commons.widgets.domain;

import br.com.xpinc.mobile.commons.widgets.domain.model.ItemToRemove;
import br.com.xpinc.mobile.commons.widgets.domain.model.WidgetNotifyState;
import io.reactivex.subjects.PublishSubject;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$1;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\b\u001a\f\u0012\b\u0012\u0006*\u00020\u00050\u00050\u00048\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/commons/widgets/domain/WidgetsUpdateObserverDefault;", "Lbr/com/xpinc/mobile/commons/widgets/domain/WidgetsUpdateObserver;", "<init>", "()V", "Lio/reactivex/subjects/PublishSubject;", "Lbr/com/xpinc/mobile/commons/widgets/domain/model/WidgetNotifyState;", "ColorUtilsCompanion", "Lio/reactivex/subjects/PublishSubject;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WidgetsUpdateObserverDefault implements WidgetsUpdateObserver {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final PublishSubject<WidgetNotifyState> IsEnabledMessage;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~((~i2) | i5 | i4);
        int i8 = ~((~i5) | i2);
        int i9 = ~i4;
        int i10 = i8 | (~(i9 | i2));
        int i11 = ~(i9 | i5);
        int i12 = i2 + i5 + i6 + ((-1568348280) * i) + (1617068012 * i3);
        int i13 = i12 * i12;
        int i14 = (((-430874860) * i2) - 739508224) + (1544986862 * i5) + (i7 * 987930861) + ((-987930861) * i10) + (987930861 * i11) + (557056000 * i6) + ((-1885339648) * i) + (1743781888 * i3) + (858456064 * i13);
        int i15 = (i2 * (-973781596)) + 539565670 + (i5 * (-973779706)) + (i7 * 945) + (i10 * (-945)) + (i11 * 945) + (i6 * (-973780651)) + (i * 424585256) + (i3 * 537576796) + (i13 * 1078394880);
        return i14 + ((i15 * i15) * 192741376) != 1 ? ColorUtils(objArr) : FlutterError(objArr);
    }

    @Inject
    public WidgetsUpdateObserverDefault() {
        PublishSubject<WidgetNotifyState> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
        this.IsEnabledMessage = publishSubjectIsEnabledMessage;
    }

    private static final boolean FlutterError(String str, WidgetNotifyState widgetNotifyState) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(widgetNotifyState, "");
        boolean zAreEqual = Intrinsics.areEqual(widgetNotifyState.getId(), str);
        int i4 = FlutterError + 7;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return zAreEqual;
    }

    private static final boolean IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = FlutterError + 105;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 42 / 0;
        }
        return zBooleanValue;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            ((Boolean) function1.invoke(obj)).booleanValue();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i3 = ColorUtils + 71;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return Boolean.valueOf(zBooleanValue);
    }

    private static final boolean IsEnabledMessage(WidgetNotifyState widgetNotifyState) {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(widgetNotifyState, "");
        boolean z = widgetNotifyState instanceof WidgetNotifyState.RemoveMe;
        int i4 = FlutterError + 13;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    private static final ItemToRemove WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (ItemToRemove) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final ItemToRemove ColorUtilsCompanion(WidgetNotifyState widgetNotifyState) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(widgetNotifyState, "");
            return ((WidgetNotifyState.RemoveMe) widgetNotifyState).getItem();
        }
        Intrinsics.checkNotNullParameter(widgetNotifyState, "");
        int i3 = 53 / 0;
        return ((WidgetNotifyState.RemoveMe) widgetNotifyState).getItem();
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        String str = (String) objArr[0];
        WidgetNotifyState widgetNotifyState = (WidgetNotifyState) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            FlutterError(str, widgetNotifyState);
            obj.hashCode();
            throw null;
        }
        boolean zFlutterError = FlutterError(str, widgetNotifyState);
        int i3 = ColorUtils + 51;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return Boolean.valueOf(zFlutterError);
        }
        throw null;
    }

    private static final boolean IsEnabledMessage(Function1 function1, Object obj) {
        return ((Boolean) IsEnabledMessage(FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), -105608190, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), 105608190, new Object[]{function1, obj}, FlowKt__ErrorsKt$catchImpl$1.ColorUtils())).booleanValue();
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return ((Boolean) IsEnabledMessage(FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), -105608190, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), 105608190, new Object[]{function1, obj}, FlowKt__ErrorsKt$catchImpl$1.ColorUtils())).booleanValue();
        }
        Object[] objArr = {function1, obj};
        int i3 = 93 / 0;
        return ((Boolean) IsEnabledMessage(FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), -105608190, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), 105608190, objArr, FlowKt__ErrorsKt$catchImpl$1.ColorUtils())).booleanValue();
    }

    public static /* synthetic */ ItemToRemove ColorUtils(WidgetNotifyState widgetNotifyState) {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ItemToRemove itemToRemoveColorUtilsCompanion = ColorUtilsCompanion(widgetNotifyState);
        int i4 = FlutterError + 3;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return itemToRemoveColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ boolean IsEnabledMessageCompanion(WidgetNotifyState widgetNotifyState) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(widgetNotifyState);
            throw null;
        }
        boolean zIsEnabledMessage = IsEnabledMessage(widgetNotifyState);
        int i3 = ColorUtils + 41;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return zIsEnabledMessage;
    }

    public static /* synthetic */ boolean ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = FlutterError + 73;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return zIsEnabledMessageCompanion;
    }

    public static /* synthetic */ ItemToRemove FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ItemToRemove itemToRemoveWakelockPlusApi = WakelockPlusApi(function1, obj);
        int i4 = FlutterError + 5;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return itemToRemoveWakelockPlusApi;
    }
}
