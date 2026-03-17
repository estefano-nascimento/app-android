package br.com.xpinc.acquisition.commons.test;

import androidx.view.Observer;
import com.adobe.marketing.mobile.services.ui.common.PresentationObserver;
import io.mockk.MockKVerificationScope;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BaseVMTestExtKt {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    private static final Unit Messages_gKt(Observer observer, Object obj, MockKVerificationScope mockKVerificationScope) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(observer, "");
        Intrinsics.checkNotNullParameter(mockKVerificationScope, "");
        observer.onChanged(obj);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 13;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit ColorUtils(List list, Observer observer, MockKVerificationScope mockKVerificationScope) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(observer, "");
        Intrinsics.checkNotNullParameter(mockKVerificationScope, "");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            observer.onChanged(it.next());
            int i2 = FlutterError + 89;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
        }
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Observer observer = (Observer) objArr[0];
        Object obj = objArr[1];
        MockKVerificationScope mockKVerificationScope = (MockKVerificationScope) objArr[2];
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(observer, "");
        Intrinsics.checkNotNullParameter(mockKVerificationScope, "");
        observer.onChanged(obj);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 11;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 15 / 0;
        }
        return unit;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(Observer observer, Object obj, MockKVerificationScope mockKVerificationScope) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(observer, "");
            Intrinsics.checkNotNullParameter(mockKVerificationScope, "");
            observer.onChanged(obj);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(observer, "");
        Intrinsics.checkNotNullParameter(mockKVerificationScope, "");
        observer.onChanged(obj);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final Unit WakelockPlusApiCodec(Observer observer, Object obj, MockKVerificationScope mockKVerificationScope) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(observer, "");
        Intrinsics.checkNotNullParameter(mockKVerificationScope, "");
        observer.onChanged(obj);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 89;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda1(Observer observer, Object obj, MockKVerificationScope mockKVerificationScope) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(observer, "");
            Intrinsics.checkNotNullParameter(mockKVerificationScope, "");
            observer.onChanged(obj);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(observer, "");
        Intrinsics.checkNotNullParameter(mockKVerificationScope, "");
        observer.onChanged(obj);
        int i3 = 15 / 0;
        return Unit.INSTANCE;
    }

    private static final Unit ToggleMessageCompanion(Observer observer, Object obj, MockKVerificationScope mockKVerificationScope) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(observer, "");
            Intrinsics.checkNotNullParameter(mockKVerificationScope, "");
            observer.onChanged(obj);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(observer, "");
        Intrinsics.checkNotNullParameter(mockKVerificationScope, "");
        observer.onChanged(obj);
        Unit unit = Unit.INSTANCE;
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApiCompanioncodec2(Observer observer, Object obj, MockKVerificationScope mockKVerificationScope) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(observer, "");
        Intrinsics.checkNotNullParameter(mockKVerificationScope, "");
        observer.onChanged(obj);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 33;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = (~(i7 | i)) | (~(i7 | i5));
        int i9 = (~i) | i2;
        int i10 = ~(i9 | i5);
        int i11 = (~(i | (~i5))) | (~i9);
        int i12 = i2 + i5 + i3 + (243328196 * i6) + (549715570 * i4);
        int i13 = i12 * i12;
        int i14 = ((-90835549) * i2) + 1264254976 + ((-1099560353) * i5) + (i8 * 1643121246) + (1643121246 * i10) + ((-1643121246) * i11) + (1552285696 * i3) + (781713408 * i6) + (665583616 * i4) + (1005256704 * i13);
        int i15 = (i2 * 1467389705) + 421362043 + (i5 * 1467387837) + (i8 * (-934)) + (i10 * (-934)) + (i11 * 934) + (i3 * 1467388771) + (i6 * (-1383267380)) + (i4 * 1030937622) + (i13 * 484507648);
        int i16 = i14 + (i15 * i15 * 1164771328);
        if (i16 == 1) {
            return ColorUtilsCompanion(objArr);
        }
        if (i16 == 2) {
            return ColorUtils(objArr);
        }
        Observer observer = (Observer) objArr[0];
        Object obj = objArr[1];
        MockKVerificationScope mockKVerificationScope = (MockKVerificationScope) objArr[2];
        int i17 = 2 % 2;
        int i18 = FlutterError + 105;
        IsEnabledMessage = i18 % 128;
        int i19 = i18 % 2;
        Unit unitWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(observer, obj, mockKVerificationScope);
        int i20 = IsEnabledMessage + 93;
        FlutterError = i20 % 128;
        int i21 = i20 % 2;
        return unitWakelockPlusApiCompanioncodec2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Observer observer = (Observer) objArr[0];
        Object obj = objArr[1];
        MockKVerificationScope mockKVerificationScope = (MockKVerificationScope) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(observer, obj, mockKVerificationScope);
        int i4 = IsEnabledMessage + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 35 / 0;
        }
        return unitWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    private static final Unit WakelockPlusApiCompanion(Observer observer, Object obj, MockKVerificationScope mockKVerificationScope) {
        return (Unit) ColorUtils(PresentationObserver.Companion.IsEnabledMessageCompanion(), -1557175730, PresentationObserver.Companion.IsEnabledMessageCompanion(), new Object[]{observer, obj, mockKVerificationScope}, PresentationObserver.Companion.IsEnabledMessageCompanion(), 1557175731, PresentationObserver.Companion.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit ToggleMessage(Observer observer, Object obj, MockKVerificationScope mockKVerificationScope) {
        return (Unit) ColorUtils(PresentationObserver.Companion.IsEnabledMessageCompanion(), -1984061217, PresentationObserver.Companion.IsEnabledMessageCompanion(), new Object[]{observer, obj, mockKVerificationScope}, PresentationObserver.Companion.IsEnabledMessageCompanion(), 1984061219, PresentationObserver.Companion.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit WakelockPlusApi(Observer observer, Object obj, MockKVerificationScope mockKVerificationScope) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(observer, obj, mockKVerificationScope);
        int i4 = FlutterError + 61;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitMessages_gKt;
    }

    public static /* synthetic */ Unit ColorUtils(Observer observer, Object obj, MockKVerificationScope mockKVerificationScope) {
        return (Unit) ColorUtils(PresentationObserver.Companion.IsEnabledMessageCompanion(), 1724488407, PresentationObserver.Companion.IsEnabledMessageCompanion(), new Object[]{observer, obj, mockKVerificationScope}, PresentationObserver.Companion.IsEnabledMessageCompanion(), -1724488407, PresentationObserver.Companion.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(List list, Observer observer, MockKVerificationScope mockKVerificationScope) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(list, observer, mockKVerificationScope);
        int i4 = FlutterError + 93;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 78 / 0;
        }
        return unitColorUtils;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(Observer observer, Object obj, MockKVerificationScope mockKVerificationScope) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(observer, obj, mockKVerificationScope);
        if (i3 != 0) {
            int i4 = 22 / 0;
        }
        return unitWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static /* synthetic */ Unit FlutterError(Observer observer, Object obj, MockKVerificationScope mockKVerificationScope) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        FlutterError = i2 % 128;
        Object obj2 = null;
        Object[] objArr = new Object[3];
        if (i2 % 2 == 0) {
            objArr[0] = observer;
            objArr[1] = obj;
            objArr[2] = mockKVerificationScope;
            throw null;
        }
        objArr[0] = observer;
        objArr[1] = obj;
        objArr[2] = mockKVerificationScope;
        Unit unit = (Unit) ColorUtils(PresentationObserver.Companion.IsEnabledMessageCompanion(), -1557175730, PresentationObserver.Companion.IsEnabledMessageCompanion(), objArr, PresentationObserver.Companion.IsEnabledMessageCompanion(), 1557175731, PresentationObserver.Companion.IsEnabledMessageCompanion());
        int i3 = FlutterError + 111;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return unit;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(Observer observer, Object obj, MockKVerificationScope mockKVerificationScope) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCodec = WakelockPlusApiCodec(observer, obj, mockKVerificationScope);
        if (i3 == 0) {
            int i4 = 35 / 0;
        }
        int i5 = IsEnabledMessage + 7;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return unitWakelockPlusApiCodec;
    }

    public static /* synthetic */ Unit IsEnabledMessage(Observer observer, Object obj, MockKVerificationScope mockKVerificationScope) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(observer, obj, mockKVerificationScope);
        int i4 = FlutterError + 95;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unitToggleMessageCompanion;
        }
        throw null;
    }
}
