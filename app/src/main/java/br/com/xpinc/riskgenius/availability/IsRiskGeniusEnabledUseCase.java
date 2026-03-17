package br.com.xpinc.riskgenius.availability;

import br.com.xpinc.riskgenius.remoteconfig.RiskGeniusRemoteConfigRepository;
import br.com.xpinc.riskgenius.remoteconfig.model.RiskGeniusRemoteConfigContentVO;
import io.reactivex.Maybe;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.List;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Use module :geniusenable")
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\b2\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0086\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/riskgenius/availability/IsRiskGeniusEnabledUseCase;", "", "Lbr/com/xpinc/riskgenius/remoteconfig/RiskGeniusRemoteConfigRepository;", "p0", "<init>", "(Lbr/com/xpinc/riskgenius/remoteconfig/RiskGeniusRemoteConfigRepository;)V", "", "", "Lio/reactivex/Single;", "ColorUtils", "(Ljava/util/List;)Lio/reactivex/Single;", "IsEnabledMessage", "Lbr/com/xpinc/riskgenius/remoteconfig/RiskGeniusRemoteConfigRepository;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class IsRiskGeniusEnabledUseCase {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RiskGeniusRemoteConfigRepository FlutterError;

    @Inject
    public IsRiskGeniusEnabledUseCase(RiskGeniusRemoteConfigRepository riskGeniusRemoteConfigRepository) {
        Intrinsics.checkNotNullParameter(riskGeniusRemoteConfigRepository, "");
        this.FlutterError = riskGeniusRemoteConfigRepository;
    }

    private static final Boolean FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Boolean) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i3 = 84 / 0;
        return bool;
    }

    private static final Boolean IsEnabledMessageCompanion(RiskGeniusRemoteConfigContentVO riskGeniusRemoteConfigContentVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(riskGeniusRemoteConfigContentVO, "");
        Boolean boolValueOf = Boolean.valueOf(riskGeniusRemoteConfigContentVO.isGeniusEnabled());
        int i4 = FlutterError + 99;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return boolValueOf;
    }

    private static final Boolean ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ColorUtils = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i3 = FlutterError + 125;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return bool;
        }
        obj2.hashCode();
        throw null;
    }

    public final Single<Boolean> ColorUtils(final List<Boolean> p0) {
        int i = 2 % 2;
        Maybe<RiskGeniusRemoteConfigContentVO> maybeColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.riskgenius.availability.IsRiskGeniusEnabledUseCase$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 39;
                ColorUtilsCompanion = i3 % 128;
                RiskGeniusRemoteConfigContentVO riskGeniusRemoteConfigContentVO = (RiskGeniusRemoteConfigContentVO) obj;
                if (i3 % 2 != 0) {
                    IsRiskGeniusEnabledUseCase.ColorUtils(riskGeniusRemoteConfigContentVO);
                    throw null;
                }
                Boolean boolColorUtils = IsRiskGeniusEnabledUseCase.ColorUtils(riskGeniusRemoteConfigContentVO);
                int i4 = ColorUtilsCompanion + 5;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 42 / 0;
                }
                return boolColorUtils;
            }
        };
        Maybe<R> map = maybeColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.riskgenius.availability.IsRiskGeniusEnabledUseCase$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 75;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolColorUtilsCompanion = IsRiskGeniusEnabledUseCase.ColorUtilsCompanion(function1, obj);
                int i5 = ColorUtilsCompanion + 35;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return boolColorUtilsCompanion;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.riskgenius.availability.IsRiskGeniusEnabledUseCase$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 123;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    IsRiskGeniusEnabledUseCase.FlutterError(p0, (Boolean) obj);
                    obj2.hashCode();
                    throw null;
                }
                Boolean boolFlutterError = IsRiskGeniusEnabledUseCase.FlutterError(p0, (Boolean) obj);
                int i4 = IsEnabledMessageCompanion + 11;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return boolFlutterError;
                }
                throw null;
            }
        };
        Single<Boolean> single = map.map(new Function() { // from class: br.com.xpinc.riskgenius.availability.IsRiskGeniusEnabledUseCase$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 79;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolIsEnabledMessage = IsRiskGeniusEnabledUseCase.IsEnabledMessage(function12, obj);
                int i5 = IsEnabledMessage + 39;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return boolIsEnabledMessage;
            }
        }).toSingle();
        Intrinsics.checkNotNullExpressionValue(single, "");
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return single;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final java.lang.Boolean IsEnabledMessage(java.util.List r5, java.lang.Boolean r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            if (r5 == 0) goto L8a
            r1 = r5
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r2 = 1
            if (r1 == r2) goto L15
            goto L16
        L15:
            r5 = 0
        L16:
            if (r5 == 0) goto L8a
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L82
            int r1 = br.com.xpinc.riskgenius.availability.IsRiskGeniusEnabledUseCase.ColorUtils
            int r1 = r1 + 55
            int r3 = r1 % 128
            br.com.xpinc.riskgenius.availability.IsRiskGeniusEnabledUseCase.FlutterError = r3
            int r1 = r1 % r0
            java.lang.Object r1 = r5.next()
            int r3 = br.com.xpinc.riskgenius.availability.IsRiskGeniusEnabledUseCase.ColorUtils
            int r3 = r3 + 113
            int r4 = r3 % 128
            br.com.xpinc.riskgenius.availability.IsRiskGeniusEnabledUseCase.FlutterError = r4
            int r3 = r3 % r0
        L3a:
            boolean r3 = r5.hasNext()
            r4 = 0
            if (r3 == 0) goto L65
            java.lang.Object r3 = r5.next()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r3 == 0) goto L56
            if (r1 == 0) goto L56
            r4 = r2
        L56:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)
            int r3 = br.com.xpinc.riskgenius.availability.IsRiskGeniusEnabledUseCase.FlutterError
            int r3 = r3 + 63
            int r4 = r3 % 128
            br.com.xpinc.riskgenius.availability.IsRiskGeniusEnabledUseCase.ColorUtils = r4
            int r3 = r3 % 2
            goto L3a
        L65:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r5 = r1.booleanValue()
            boolean r6 = r6.booleanValue()
            r6 = r6 ^ r2
            if (r6 == 0) goto L73
            goto L80
        L73:
            r5 = r5 ^ r2
            if (r5 == r2) goto L80
            int r5 = br.com.xpinc.riskgenius.availability.IsRiskGeniusEnabledUseCase.ColorUtils
            int r5 = r5 + 125
            int r6 = r5 % 128
            br.com.xpinc.riskgenius.availability.IsRiskGeniusEnabledUseCase.FlutterError = r6
            int r5 = r5 % r0
            goto L8e
        L80:
            r2 = r4
            goto L8e
        L82:
            java.lang.UnsupportedOperationException r5 = new java.lang.UnsupportedOperationException
            java.lang.String r6 = "Empty collection can't be reduced."
            r5.<init>(r6)
            throw r5
        L8a:
            boolean r2 = r6.booleanValue()
        L8e:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.riskgenius.availability.IsRiskGeniusEnabledUseCase.IsEnabledMessage(java.util.List, java.lang.Boolean):java.lang.Boolean");
    }

    public static /* synthetic */ Boolean ColorUtils(RiskGeniusRemoteConfigContentVO riskGeniusRemoteConfigContentVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(riskGeniusRemoteConfigContentVO);
        }
        IsEnabledMessageCompanion(riskGeniusRemoteConfigContentVO);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Boolean FlutterError(List list, Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessage = IsEnabledMessage(list, bool);
        int i4 = ColorUtils + 31;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return boolIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ Boolean IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(function1, obj);
        }
        ColorUtils(function1, obj);
        throw null;
    }

    public static /* synthetic */ Boolean ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(function1, obj);
            throw null;
        }
        Boolean boolFlutterError = FlutterError(function1, obj);
        int i3 = FlutterError + 81;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return boolFlutterError;
    }
}
