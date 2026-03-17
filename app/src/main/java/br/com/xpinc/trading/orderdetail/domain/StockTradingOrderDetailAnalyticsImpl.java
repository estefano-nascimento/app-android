package br.com.xpinc.trading.orderdetail.domain;

import android.os.Bundle;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import com.dynatrace.android.agent.Global;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.grpc.internal.DelayedStream;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JG\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u000e\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0013J\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0013J\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0010\u0010\u0016J\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0019J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0019J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0012\u0010\u0016R\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001a"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailAnalyticsImpl;", "Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "", "p1", "p2", "p3", "p4", "p5", "p6", "", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "IsEnabledMessageCompanion", "(Ljava/lang/String;)V", "ColorUtilsCompanion", "()V", "ColorUtils", "", "(Z)V", "FlutterError", "", "(ILjava/lang/String;)V", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderDetailAnalyticsImpl implements StockTradingOrderDetailAnalytics {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IAnalytics IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i4;
        int i8 = ~((~i6) | i7);
        int i9 = i | i8 | (~(i4 | i6));
        int i10 = (~(i6 | i)) | (~(i7 | i6)) | (~(i7 | i));
        int i11 = i + i4 + i2 + (1351532378 * i5) + (1237199896 * i3);
        int i12 = i11 * i11;
        int i13 = ((-211156802) * i) + 1314914304 + ((-491389116) * i4) + (2007367491 * i9) + (i10 * (-2007367491)) + ((-2007367491) * i8) + (1796210688 * i2) + ((-1818230784) * i5) + ((-914358272) * i3) + ((-2051670016) * i12);
        int i14 = ((i * 406040238) - 634933780) + (i4 * 406038884) + (i9 * (-677)) + (i10 * 677) + (i8 * 677) + (i2 * 406039561) + (i5 * 1283666474) + (i3 * 1712827608) + (i12 * (-77201408));
        switch (i13 + (i14 * i14 * 1831469056)) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return IsEnabledMessage(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                return ColorUtils(objArr);
            case 5:
                StockTradingOrderDetailAnalyticsImpl stockTradingOrderDetailAnalyticsImpl = (StockTradingOrderDetailAnalyticsImpl) objArr[0];
                final String str = (String) objArr[1];
                int i15 = 2 % 2;
                Intrinsics.checkNotNullParameter(str, "");
                stockTradingOrderDetailAnalyticsImpl.IsEnabledMessageCompanion.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalyticsImpl$$ExternalSyntheticLambda1
                    private static int ColorUtilsCompanion = 0;
                    private static int FlutterError = 1;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i16 = 2 % 2;
                        int i17 = ColorUtilsCompanion + 83;
                        FlutterError = i17 % 128;
                        if (i17 % 2 != 0) {
                            return (Unit) StockTradingOrderDetailAnalyticsImpl.IsEnabledMessage(1787415243, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -1787415241, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), new Object[]{str, (Bundle) obj}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
                        }
                        int i18 = 75 / 0;
                        return (Unit) StockTradingOrderDetailAnalyticsImpl.IsEnabledMessage(1787415243, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -1787415241, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), new Object[]{str, (Bundle) obj}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
                    }
                });
                int i16 = IsEnabledMessage + 73;
                ColorUtilsCompanion = i16 % 128;
                int i17 = i16 % 2;
                return null;
            case 6:
                return WakelockPlusApi(objArr);
            default:
                return FlutterError(objArr);
        }
    }

    @Inject
    public StockTradingOrderDetailAnalyticsImpl(IAnalytics iAnalytics) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.IsEnabledMessageCompanion = iAnalytics;
    }

    @Override // br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalytics
    public final void IsEnabledMessage(String p0, String p1, final String p2, String p3, final String p4, String p5, final String p6) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        Intrinsics.checkNotNullParameter(p4, "");
        Intrinsics.checkNotNullParameter(p5, "");
        Intrinsics.checkNotNullParameter(p6, "");
        StringBuilder sb = new StringBuilder();
        sb.append(p3);
        sb.append(" ");
        sb.append(p5);
        final String lowerCase = sb.toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(p0);
        sb2.append(Global.UNDERSCORE);
        sb2.append(p1);
        final String string = sb2.toString();
        this.IsEnabledMessageCompanion.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalyticsImpl$$ExternalSyntheticLambda6
            private static int ToggleMessage = 1;
            private static int WakelockPlusApi;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = WakelockPlusApi + 21;
                ToggleMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StockTradingOrderDetailAnalyticsImpl.ColorUtils(string, p2, lowerCase, p4, p6, (Bundle) obj);
                int i5 = WakelockPlusApi + 23;
                ToggleMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(String str, String str2, String str3, String str4, String str5, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("bolsa_ordens", "detalhes_ordem");
        bundle.putString("order_id", str);
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str2);
        bundle.putString(FirebaseAnalytics.Param.ITEM_VARIANT, str3);
        bundle.putString("status", str4);
        bundle.putString("actions", str5);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 93;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit WakelockPlusApiCompanion(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("screen", "bolsa_ordens");
            bundle.putString("detalhes_ordem", str);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("screen", "bolsa_ordens");
        bundle.putString("detalhes_ordem", str);
        int i3 = 31 / 0;
        return Unit.INSTANCE;
    }

    @Override // br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalytics
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalyticsImpl$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 73;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StockTradingOrderDetailAnalyticsImpl.IsEnabledMessageCompanion((Bundle) obj);
                int i5 = IsEnabledMessageCompanion + 117;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 19 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Bundle bundle = (Bundle) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("screen", "bolsa_ordens");
            bundle.putString("detalhes_ordem", "voltar_lista_ordens");
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("screen", "bolsa_ordens");
        bundle.putString("detalhes_ordem", "voltar_lista_ordens");
        Unit unit2 = Unit.INSTANCE;
        int i3 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalytics
    public final void ColorUtilsCompanion(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalyticsImpl$$ExternalSyntheticLambda10
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 29;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StockTradingOrderDetailAnalyticsImpl.ColorUtils(p0, (Bundle) obj);
                int i5 = IsEnabledMessage + 91;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        });
        int i2 = IsEnabledMessage + 59;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApi(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("screen", "bolsa_ordens");
            bundle.putString("cancelar_ordem", str);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("screen", "bolsa_ordens");
        bundle.putString("cancelar_ordem", str);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    @Override // br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalytics
    public final void ColorUtils() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalyticsImpl$$ExternalSyntheticLambda8
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 103;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                int iIsEnabledMessageCompanion = DelayedStream.AnonymousClass6.IsEnabledMessageCompanion();
                Unit unit = (Unit) StockTradingOrderDetailAnalyticsImpl.IsEnabledMessage(1672617036, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -1672617033, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), new Object[]{(Bundle) obj}, iIsEnabledMessageCompanion);
                int i5 = FlutterError + 23;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        });
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApi(Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("bolsa_ordens", "cancelar_ordem");
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("bolsa_ordens", "cancelar_ordem");
        int i3 = 39 / 0;
        return Unit.INSTANCE;
    }

    @Override // br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalytics
    public final void IsEnabledMessage(boolean p0) {
        final String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 101;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (p0) {
            int i5 = i2 + 75;
            IsEnabledMessage = i5 % 128;
            str = "sucesso_cancelar_ordem";
            if (i5 % 2 == 0) {
                int i6 = 19 / 0;
            }
        } else {
            str = "erro_cancelar_ordem";
        }
        this.IsEnabledMessageCompanion.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalyticsImpl$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = ColorUtilsCompanion + 73;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                Unit unitFlutterError = StockTradingOrderDetailAnalyticsImpl.FlutterError(str, (Bundle) obj);
                int i10 = ColorUtilsCompanion + 115;
                IsEnabledMessage = i10 % 128;
                if (i10 % 2 == 0) {
                    int i11 = 95 / 0;
                }
                return unitFlutterError;
            }
        });
    }

    private static final Unit ToggleMessageCompanion(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("bolsa_ordens", str);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 87 / 0;
        }
        return unit;
    }

    private static final Unit ToggleMessage(Bundle bundle) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("screen", "bolsa_ordens");
            bundle.putString("genio_reenvio_ordem", "fechar");
            unit = Unit.INSTANCE;
            int i3 = 83 / 0;
        } else {
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("screen", "bolsa_ordens");
            bundle.putString("genio_reenvio_ordem", "fechar");
            unit = Unit.INSTANCE;
        }
        int i4 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalytics
    public final void FlutterError() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalyticsImpl$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 119;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = StockTradingOrderDetailAnalyticsImpl.FlutterError((Bundle) obj);
                int i5 = ColorUtilsCompanion + 9;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        });
        int i2 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ToggleMessageCompanion(Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("screen", "bolsa_ordens");
        bundle.putString("genio_reenvio_ordem", "aceite_reenviar");
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 45;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalytics
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalyticsImpl$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 29;
                IsEnabledMessage = i3 % 128;
                Bundle bundle = (Bundle) obj;
                if (i3 % 2 != 0) {
                    return StockTradingOrderDetailAnalyticsImpl.ColorUtils(bundle);
                }
                StockTradingOrderDetailAnalyticsImpl.ColorUtils(bundle);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 64 / 0;
        }
    }

    private static final Unit WakelockPlusApiCompanion(Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("bolsa_ordens", "genio_reenviar_ordem");
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 121;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 39 / 0;
        }
        return unit;
    }

    @Override // br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalytics
    public final void IsEnabledMessageCompanion(boolean p0) {
        final String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 81;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (p0) {
            str = "sucesso_reenviar_ordem";
        } else {
            int i5 = i2 + 51;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str = "erro_reenviar_ordem";
        }
        this.IsEnabledMessageCompanion.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalyticsImpl$$ExternalSyntheticLambda12
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessage + 7;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                Unit unitIsEnabledMessage = StockTradingOrderDetailAnalyticsImpl.IsEnabledMessage(str, (Bundle) obj);
                int i10 = IsEnabledMessage + 29;
                IsEnabledMessageCompanion = i10 % 128;
                if (i10 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                throw null;
            }
        });
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        String str = (String) objArr[0];
        Bundle bundle = (Bundle) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("bolsa_ordens", str);
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("bolsa_ordens", str);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalytics
    public final void ColorUtilsCompanion(final int p0, final String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        this.IsEnabledMessageCompanion.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalyticsImpl$$ExternalSyntheticLambda7
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 91;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockTradingOrderDetailAnalyticsImpl.IsEnabledMessage(p0, p1, (Bundle) obj);
                int i5 = IsEnabledMessage + 117;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        });
        int i2 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(int i, String str, Bundle bundle) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("screen", "bolsa_ordens");
            bundle.putString("alterar_ordem", "alterar");
            bundle.putInt("item_quantity", i);
            bundle.putString("item_price", str);
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("screen", "bolsa_ordens");
        bundle.putString("alterar_ordem", "alterar");
        bundle.putInt("item_quantity", i);
        bundle.putString("item_price", str);
        Unit unit2 = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockTradingOrderDetailAnalyticsImpl stockTradingOrderDetailAnalyticsImpl = (StockTradingOrderDetailAnalyticsImpl) objArr[0];
        final int iIntValue = ((Number) objArr[1]).intValue();
        final String str = (String) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        stockTradingOrderDetailAnalyticsImpl.IsEnabledMessageCompanion.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalyticsImpl$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 103;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StockTradingOrderDetailAnalyticsImpl.ColorUtilsCompanion(iIntValue, str, (Bundle) obj);
                int i5 = ColorUtils + 25;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 87 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        int iIntValue = ((Number) objArr[0]).intValue();
        String str = (String) objArr[1];
        Bundle bundle = (Bundle) objArr[2];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("bolsa_ordens", "alterar_ordem");
            bundle.putInt("item_quantity", iIntValue);
            bundle.putString("item_price", str);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("bolsa_ordens", "alterar_ordem");
        bundle.putInt("item_quantity", iIntValue);
        bundle.putString("item_price", str);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalytics
    public final void ColorUtilsCompanion(boolean p0) {
        final String str;
        int i = 2 % 2;
        if (!p0) {
            int i2 = IsEnabledMessage + 89;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            str = "erro_alterar_ordem";
        } else {
            int i4 = IsEnabledMessage + 29;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            str = "sucesso_alterar_ordem";
        }
        this.IsEnabledMessageCompanion.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalyticsImpl$$ExternalSyntheticLambda11
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 23;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                Unit unitIsEnabledMessageCompanion = StockTradingOrderDetailAnalyticsImpl.IsEnabledMessageCompanion(str, (Bundle) obj);
                int i9 = ColorUtils + 113;
                ColorUtilsCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        });
    }

    private static final Unit ToggleMessage(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("bolsa_ordens", str);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 105;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Bundle bundle = (Bundle) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(bundle);
        int i4 = ColorUtilsCompanion + 49;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApi;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        String str = (String) objArr[0];
        Bundle bundle = (Bundle) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(str, bundle);
        if (i3 != 0) {
            int i4 = 42 / 0;
        }
        return unitWakelockPlusApiCompanion;
    }

    @Override // br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalytics
    public final void IsEnabledMessageCompanion(String p0) {
        int iIsEnabledMessageCompanion = DelayedStream.AnonymousClass6.IsEnabledMessageCompanion();
        IsEnabledMessage(-1393124443, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 1393124448, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), new Object[]{this, p0}, iIsEnabledMessageCompanion);
    }

    @Override // br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailAnalytics
    public final void ColorUtils(int p0, String p1) {
        IsEnabledMessage(1923843414, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -1923843410, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), new Object[]{this, Integer.valueOf(p0), p1}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
    }

    private static final Unit Messages_gKt(String str, Bundle bundle) {
        return (Unit) IsEnabledMessage(1018178978, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -1018178972, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), new Object[]{str, bundle}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
    }

    private static final Unit FlutterError(int i, String str, Bundle bundle) {
        return (Unit) IsEnabledMessage(-2108581632, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 2108581632, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), new Object[]{Integer.valueOf(i), str, bundle}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
    }

    private static final Unit Messages_gKt(Bundle bundle) {
        return (Unit) IsEnabledMessage(-206327562, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 206327563, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), new Object[]{bundle}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessageCompanion + 85;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(String str, String str2, String str3, String str4, String str5, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, str2, str3, str4, str5, bundle);
        int i4 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(Bundle bundle) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int iIsEnabledMessageCompanion = DelayedStream.AnonymousClass6.IsEnabledMessageCompanion();
            unit = (Unit) IsEnabledMessage(-206327562, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 206327563, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), new Object[]{bundle}, iIsEnabledMessageCompanion);
            int i3 = 5 / 0;
        } else {
            int iIsEnabledMessageCompanion2 = DelayedStream.AnonymousClass6.IsEnabledMessageCompanion();
            unit = (Unit) IsEnabledMessage(-206327562, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 206327563, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), new Object[]{bundle}, iIsEnabledMessageCompanion2);
        }
        int i4 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessage(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int iIsEnabledMessageCompanion = DelayedStream.AnonymousClass6.IsEnabledMessageCompanion();
            throw null;
        }
        int iIsEnabledMessageCompanion2 = DelayedStream.AnonymousClass6.IsEnabledMessageCompanion();
        Unit unit = (Unit) IsEnabledMessage(1018178978, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -1018178972, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), new Object[]{str, bundle}, iIsEnabledMessageCompanion2);
        int i3 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    public static /* synthetic */ Unit FlutterError(Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(bundle);
        int i4 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unitToggleMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(bundle);
        if (i3 != 0) {
            int i4 = 45 / 0;
        }
        return unitToggleMessage;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(String str, Bundle bundle) {
        return (Unit) IsEnabledMessage(1787415243, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -1787415241, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), new Object[]{str, bundle}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessage(int i, String str, Bundle bundle) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(i, str, bundle);
        int i5 = ColorUtilsCompanion + 109;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(bundle);
        int i4 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 29 / 0;
        }
        return unitWakelockPlusApiCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(str, bundle);
        if (i3 != 0) {
            int i4 = 42 / 0;
        }
        return unitWakelockPlusApi;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ToggleMessage(str, bundle);
        }
        ToggleMessage(str, bundle);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(Bundle bundle) {
        return (Unit) IsEnabledMessage(1672617036, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -1672617033, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), new Object[]{bundle}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit FlutterError(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ToggleMessageCompanion(str, bundle);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(str, bundle);
        int i3 = ColorUtilsCompanion + 21;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 36 / 0;
        }
        return unitToggleMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(int i, String str, Bundle bundle) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Unit unit = (Unit) IsEnabledMessage(-2108581632, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 2108581632, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), new Object[]{Integer.valueOf(i), str, bundle}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
        int i5 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 80 / 0;
        }
        return unit;
    }
}
