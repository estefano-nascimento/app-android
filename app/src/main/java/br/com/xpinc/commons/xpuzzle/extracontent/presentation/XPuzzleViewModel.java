package br.com.xpinc.commons.xpuzzle.extracontent.presentation;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import br.com.xpinc.commons.xpuzzle.extracontent.domain.XPuzzleUseCase;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import com.xpinc.soma.progress.R;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SubscribersKt;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\tH\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\tH\u0004¢\u0006\u0004\b\u0006\u0010\fJ\u001f\u0010\n\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0006\u0010\u000eJ'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0006\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R\u0014\u0010\u000f\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0015R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00180\u00178G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0019R \u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00180\u001a8\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001b"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/extracontent/presentation/XPuzzleViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "", "p0", "p1", "", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)V", "", "", "IsEnabledMessage", "(Ljava/lang/Throwable;I)V", "(I)V", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;I)V", "FlutterError", "p2", "(Ljava/lang/Throwable;Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;I)V", "Lbr/com/xpinc/commons/xpuzzle/extracontent/domain/XPuzzleUseCase;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/domain/XPuzzleUseCase;", "Lio/reactivex/Scheduler;", "Lio/reactivex/Scheduler;", "ColorUtilsCompanion", "Landroidx/lifecycle/LiveData;", "", "()Landroidx/lifecycle/LiveData;", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/MutableLiveData;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class XPuzzleViewModel extends BaseViewModel {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableLiveData<List<XPuzzleVO>> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final XPuzzleUseCase ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~(i7 | i6);
        int i9 = ~(i6 | i);
        int i10 = i7 | (~i6);
        int i11 = i9 | (~(i10 | i4));
        int i12 = (~i4) | i10;
        int i13 = i6 + i + i2 + (1134938392 * i3) + ((-1730424158) * i5);
        int i14 = i13 * i13;
        int i15 = (1345404558 * i6) + 1061748736 + ((-382549644) * i) + (1727954202 * i8) + ((-1283506547) * i11) + (1283506547 * i12) + ((-1666056192) * i2) + (1924136960 * i3) + (748945408 * i5) + (912850944 * i14);
        int i16 = (i6 * 1914917686) + 639827133 + (i * 1914918628) + (i8 * (-942)) + (i11 * (-471)) + (i12 * 471) + (i2 * 1914918157) + (i3 * (-1451741640)) + (i5 * (-1338016710)) + (i14 * (-1605042176));
        return i15 + ((i16 * i16) * (-230752256)) != 1 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        XPuzzleViewModel xPuzzleViewModel = (XPuzzleViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        MutableLiveData<List<XPuzzleVO>> mutableLiveData = xPuzzleViewModel.IsEnabledMessageCompanion;
        int i5 = i3 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    private static final Unit IsEnabledMessage(XPuzzleViewModel xPuzzleViewModel, int i, XPuzzleVO xPuzzleVO) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 19;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xPuzzleViewModel, "");
            Intrinsics.checkNotNull(xPuzzleVO);
            xPuzzleViewModel.FlutterError(xPuzzleVO, i);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(xPuzzleViewModel, "");
        Intrinsics.checkNotNull(xPuzzleVO);
        xPuzzleViewModel.FlutterError(xPuzzleVO, i);
        int i4 = 75 / 0;
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        XPuzzleViewModel xPuzzleViewModel = (XPuzzleViewModel) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        Throwable th = (Throwable) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPuzzleViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        xPuzzleViewModel.IsEnabledMessage(th, iIntValue);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 59;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void ColorUtils(String p0, String p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        XPuzzleUseCase xPuzzleUseCase = this.ColorUtils;
        List<XPuzzleVO> value = this.IsEnabledMessageCompanion.getValue();
        if (value == null) {
            int i4 = ToggleMessageCompanion + 111;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                CollectionsKt.emptyList();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            value = CollectionsKt.emptyList();
        }
        Integer numIsEnabledMessageCompanion = xPuzzleUseCase.IsEnabledMessageCompanion(p0, p1, value);
        if (numIsEnabledMessageCompanion != null) {
            final int iIntValue = numIsEnabledMessageCompanion.intValue();
            ColorUtils(iIntValue);
            Single<XPuzzleVO> singleObserveOn = xPuzzleUseCase.ColorUtilsCompanion(p1).subscribeOn(this.FlutterError).observeOn(this.ColorUtilsCompanion);
            Intrinsics.checkNotNullExpressionValue(singleObserveOn, "");
            DisposableKt.addTo(SubscribersKt.subscribeBy(singleObserveOn, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.commons.xpuzzle.extracontent.presentation.XPuzzleViewModel$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i5 = 2 % 2;
                    int i6 = ColorUtils + 57;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    Unit unitColorUtils = XPuzzleViewModel.ColorUtils(this.IsEnabledMessage, iIntValue, (Throwable) obj2);
                    int i8 = IsEnabledMessageCompanion + 27;
                    ColorUtils = i8 % 128;
                    if (i8 % 2 != 0) {
                        int i9 = 50 / 0;
                    }
                    return unitColorUtils;
                }
            }, new Function1() { // from class: br.com.xpinc.commons.xpuzzle.extracontent.presentation.XPuzzleViewModel$$ExternalSyntheticLambda1
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessageCompanion + 41;
                    ColorUtilsCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    Unit unitColorUtils = XPuzzleViewModel.ColorUtils(this.IsEnabledMessage, iIntValue, (XPuzzleVO) obj2);
                    int i8 = ColorUtilsCompanion + 107;
                    IsEnabledMessageCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    return unitColorUtils;
                }
            }), getCompositeDisposable());
        }
    }

    private void IsEnabledMessage(Throwable p0, int p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        XPuzzleUseCase xPuzzleUseCase = this.ColorUtils;
        List<XPuzzleVO> value = this.IsEnabledMessageCompanion.getValue();
        if (value == null) {
            int i4 = ToggleMessageCompanion + 81;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                CollectionsKt.emptyList();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            value = CollectionsKt.emptyList();
        }
        ColorUtils(p0, xPuzzleUseCase.ColorUtils(value, p1), p1);
    }

    private void ColorUtils(int p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        XPuzzleUseCase xPuzzleUseCase = this.ColorUtils;
        List<XPuzzleVO> value = this.IsEnabledMessageCompanion.getValue();
        if (value == null) {
            value = CollectionsKt.emptyList();
            int i4 = ToggleMessageCompanion + 61;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        ColorUtils(xPuzzleUseCase.IsEnabledMessageCompanion(value, p0), p0);
    }

    private final void IsEnabledMessage(XPuzzleVO p0, int p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion.getValue();
            throw null;
        }
        List<XPuzzleVO> value = this.IsEnabledMessageCompanion.getValue();
        if (value != null) {
            int i3 = IsEnabledMessageCompanion + 1;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            MutableLiveData<List<XPuzzleVO>> mutableLiveData = this.IsEnabledMessageCompanion;
            List<XPuzzleVO> mutableList = CollectionsKt.toMutableList((Collection) value);
            mutableList.set(p1, p0);
            mutableLiveData.setValue(mutableList);
        }
        int i5 = IsEnabledMessageCompanion + 117;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    private void FlutterError(XPuzzleVO p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessage(p0, p1);
        int i4 = IsEnabledMessageCompanion + 95;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void ColorUtils(XPuzzleVO p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessage(p0, p1);
        int i4 = IsEnabledMessageCompanion + 107;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private void ColorUtils(Throwable p0, XPuzzleVO p1, int p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        IsEnabledMessage(p1, p2);
        int i4 = ToggleMessageCompanion + 23;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final LiveData<List<XPuzzleVO>> ColorUtilsCompanion() {
        return (LiveData) IsEnabledMessage(2086669194, R.ColorUtilsCompanion(), new Object[]{this}, R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), -2086669194);
    }

    private static final Unit FlutterError(XPuzzleViewModel xPuzzleViewModel, int i, Throwable th) {
        return (Unit) IsEnabledMessage(2083885487, R.ColorUtilsCompanion(), new Object[]{xPuzzleViewModel, Integer.valueOf(i), th}, R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), -2083885486);
    }

    public static /* synthetic */ Unit ColorUtils(XPuzzleViewModel xPuzzleViewModel, int i, Throwable th) {
        Unit unit;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 79;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            unit = (Unit) IsEnabledMessage(2083885487, R.ColorUtilsCompanion(), new Object[]{xPuzzleViewModel, Integer.valueOf(i), th}, R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), -2083885486);
            int i4 = 82 / 0;
        } else {
            unit = (Unit) IsEnabledMessage(2083885487, R.ColorUtilsCompanion(), new Object[]{xPuzzleViewModel, Integer.valueOf(i), th}, R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), -2083885486);
        }
        int i5 = ToggleMessageCompanion + 1;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unit;
    }

    public static /* synthetic */ Unit ColorUtils(XPuzzleViewModel xPuzzleViewModel, int i, XPuzzleVO xPuzzleVO) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 67;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(xPuzzleViewModel, i, xPuzzleVO);
        if (i4 == 0) {
            int i5 = 85 / 0;
        }
        return unitIsEnabledMessage;
    }
}
