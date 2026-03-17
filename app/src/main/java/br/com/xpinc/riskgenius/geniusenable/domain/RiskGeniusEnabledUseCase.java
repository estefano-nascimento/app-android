package br.com.xpinc.riskgenius.geniusenable.domain;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.riskgenius.geniusenable.data.RiskGeniusEnabledRepository;
import com.qualtrics.digital.SamplingUtil;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/riskgenius/geniusenable/domain/RiskGeniusEnabledUseCase;", "", "Lbr/com/xpinc/riskgenius/geniusenable/data/RiskGeniusEnabledRepository;", "p0", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p1", "<init>", "(Lbr/com/xpinc/riskgenius/geniusenable/data/RiskGeniusEnabledRepository;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "FlutterError", "Lbr/com/xpinc/riskgenius/geniusenable/data/RiskGeniusEnabledRepository;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RiskGeniusEnabledUseCase {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IReporter ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final RiskGeniusEnabledRepository ColorUtils;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~((~i6) | i7);
        int i9 = (~i) | (~(i7 | i6));
        int i10 = i6 | i | i7;
        int i11 = i + i4 + i2 + (1635157569 * i5) + ((-1141649966) * i3);
        int i12 = i11 * i11;
        int i13 = (((-1186836012) * i) - 711983104) + (488484398 * i4) + (i8 * 1309823443) + (1309823443 * i9) + ((-1309823443) * i10) + (1798307840 * i2) + (1462763520 * i5) + (1566572544 * i3) + (1631846400 * i12);
        int i14 = (i * 1521345644) + 2088555610 + (i4 * 1521346098) + (i8 * (-227)) + (i9 * (-227)) + (i10 * 227) + (i2 * 1521345871) + (i5 * (-1382509809)) + (i3 * 37969358) + (i12 * (-671350784));
        return i13 + ((i14 * i14) * (-1069809664)) != 1 ? IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr);
    }

    @Inject
    public RiskGeniusEnabledUseCase(RiskGeniusEnabledRepository riskGeniusEnabledRepository, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(riskGeniusEnabledRepository, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.ColorUtils = riskGeniusEnabledRepository;
        this.ColorUtilsCompanion = iReporter;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return singleSource;
    }

    private static final Pair ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Pair) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    private static final SingleSource IsEnabledMessageCompanion(RiskGeniusEnabledUseCase riskGeniusEnabledUseCase, final Boolean bool) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(riskGeniusEnabledUseCase, "");
        Intrinsics.checkNotNullParameter(bool, "");
        Single<Boolean> singleColorUtilsCompanion = riskGeniusEnabledUseCase.ColorUtils.ColorUtilsCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.riskgenius.geniusenable.domain.RiskGeniusEnabledUseCase$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 75;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Boolean bool2 = bool;
                Boolean bool3 = (Boolean) obj;
                if (i4 != 0) {
                    return RiskGeniusEnabledUseCase.IsEnabledMessageCompanion(bool2, bool3);
                }
                RiskGeniusEnabledUseCase.IsEnabledMessageCompanion(bool2, bool3);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        SingleSource map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.riskgenius.geniusenable.domain.RiskGeniusEnabledUseCase$$ExternalSyntheticLambda6
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 31;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Pair pair = (Pair) RiskGeniusEnabledUseCase.IsEnabledMessageCompanion(-129663631, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{function1, obj}, 129663632, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
                int i5 = FlutterError + 93;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return pair;
                }
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 57 / 0;
        }
        return map;
    }

    private static final Pair FlutterError(Boolean bool, Boolean bool2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bool, "");
        Intrinsics.checkNotNullParameter(bool2, "");
        Pair pair = new Pair(bool, bool2);
        int i2 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 46 / 0;
        }
        return pair;
    }

    private static final Boolean WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Boolean) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i3 = 58 / 0;
        return bool;
    }

    private static final Boolean ColorUtils(RiskGeniusEnabledUseCase riskGeniusEnabledUseCase, Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(riskGeniusEnabledUseCase, "");
        Intrinsics.checkNotNullParameter(th, "");
        riskGeniusEnabledUseCase.ColorUtilsCompanion.FlutterError(th);
        Boolean bool = Boolean.FALSE;
        int i4 = IsEnabledMessageCompanion + 41;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Boolean FlutterError(boolean[] zArr, Pair pair) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(zArr, "");
        Intrinsics.checkNotNullParameter(pair, "");
        boolean z = false;
        List<Boolean> listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new Boolean[]{pair.getFirst(), pair.getSecond()}), (Iterable) ArraysKt.asList(zArr));
        if ((listPlus instanceof Collection) && listPlus.isEmpty()) {
            z = true;
        } else {
            for (Boolean bool : listPlus) {
                int i2 = IsEnabledMessageCompanion + 19;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNull(bool);
                if (!bool.booleanValue()) {
                    break;
                }
            }
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        int i4 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return boolValueOf;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Pair pairColorUtils = ColorUtils(function1, obj);
        int i3 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return pairColorUtils;
    }

    private static final SingleSource FlutterError(Function1 function1, Object obj) {
        return (SingleSource) IsEnabledMessageCompanion(1944034114, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{function1, obj}, -1944034114, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
    }

    public static /* synthetic */ Boolean IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolWakelockPlusApi = WakelockPlusApi(function1, obj);
        int i4 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return boolWakelockPlusApi;
    }

    public static /* synthetic */ SingleSource FlutterError(RiskGeniusEnabledUseCase riskGeniusEnabledUseCase, Boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(riskGeniusEnabledUseCase, bool);
        }
        IsEnabledMessageCompanion(riskGeniusEnabledUseCase, bool);
        throw null;
    }

    public static /* synthetic */ Boolean IsEnabledMessageCompanion(RiskGeniusEnabledUseCase riskGeniusEnabledUseCase, Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(riskGeniusEnabledUseCase, th);
            throw null;
        }
        Boolean boolColorUtils = ColorUtils(riskGeniusEnabledUseCase, th);
        int i3 = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return boolColorUtils;
    }

    public static /* synthetic */ Pair IsEnabledMessage(Function1 function1, Object obj) {
        return (Pair) IsEnabledMessageCompanion(-129663631, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{function1, obj}, 129663632, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = SamplingUtil.IsEnabledMessage();
        SingleSource singleSource = (SingleSource) IsEnabledMessageCompanion(1944034114, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{function1, obj}, -1944034114, SamplingUtil.IsEnabledMessage(), iIsEnabledMessage);
        int i4 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    public static /* synthetic */ Pair IsEnabledMessageCompanion(Boolean bool, Boolean bool2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Pair pairFlutterError = FlutterError(bool, bool2);
        if (i3 == 0) {
            int i4 = 34 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return pairFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ Boolean IsEnabledMessageCompanion(boolean[] zArr, Pair pair) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolFlutterError = FlutterError(zArr, pair);
        int i4 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return boolFlutterError;
    }
}
