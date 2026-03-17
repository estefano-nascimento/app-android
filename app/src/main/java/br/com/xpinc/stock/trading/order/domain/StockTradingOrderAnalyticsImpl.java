package br.com.xpinc.stock.trading.order.domain;

import android.os.Bundle;
import br.com.topaz.heartbeat.sensors.a;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import com.google.firebase.analytics.FirebaseAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\t\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\bJ\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\bJ\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u000f\u0010\u0016J?\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\r\u0010\u001bJ7\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u000f\u0010\u001bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\t\u0010\u0016J?\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u000f\u0010\u001dJ7\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0011\u0010\u001bJ\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0013\u0010\u0016J?\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\r\u0010\u001dR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001e"}, d2 = {"Lbr/com/xpinc/stock/trading/order/domain/StockTradingOrderAnalyticsImpl;", "Lbr/com/xpinc/stock/trading/order/domain/StockTradingOrderAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "", "ToggleMessageCompanion", "()V", "IsEnabledMessage", "", "p1", "(II)V", "FlutterError", "WakelockPlusApi", "ColorUtilsCompanion", "(I)V", "ColorUtils", "WakelockPlusApiCompanion", "IsEnabledMessageCompanion", "Messages_gKt", "", "(Ljava/lang/String;)V", "p2", "p3", "p4", "p5", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderAnalyticsImpl implements StockTradingOrderAnalytics {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IAnalytics ColorUtils;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i6;
        int i9 = ~i;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = ~(i8 | i3 | i);
        int i12 = (~(i | i3)) | (~(i7 | i9)) | i8;
        int i13 = i3 + i6 + i4 + ((-1422066268) * i5) + ((-2108786386) * i2);
        int i14 = i13 * i13;
        int i15 = ((-1583913924) * i3) + 967573504 + (322476998 * i6) + (i10 * 1194288187) + (1194288187 * i11) + ((-1194288187) * i12) + (1516765184 * i4) + ((-1298137088) * i5) + (1722810368 * i2) + (518782976 * i14);
        int i16 = (i3 * 793895740) + 1353643607 + (i6 * 793896262) + (i10 * (-261)) + (i11 * (-261)) + (i12 * 261) + (i4 * 793896001) + (i5 * 692483748) + (i2 * (-1016611666)) + (i14 * 166461440);
        switch (i15 + (i16 * i16 * 1997799424)) {
            case 1:
                return ColorUtilsCompanion(objArr);
            case 2:
                return IsEnabledMessageCompanion(objArr);
            case 3:
                return FlutterError(objArr);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return WakelockPlusApiCompanion(objArr);
            case 6:
                return ToggleMessageCompanion(objArr);
            case 7:
                return WakelockPlusApi(objArr);
            case 8:
                return Messages_gKt(objArr);
            case 9:
                return ToggleMessage(objArr);
            case 10:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            default:
                return ColorUtils(objArr);
        }
    }

    @Inject
    public StockTradingOrderAnalyticsImpl(IAnalytics iAnalytics) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.ColorUtils = iAnalytics;
    }

    @Override // br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalytics
    public final void ToggleMessageCompanion() {
        int i = 2 % 2;
        this.ColorUtils.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalyticsImpl$$ExternalSyntheticLambda8
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 97;
                ColorUtils = i3 % 128;
                Bundle bundle = (Bundle) obj;
                if (i3 % 2 == 0) {
                    return StockTradingOrderAnalyticsImpl.WakelockPlusApi(bundle);
                }
                StockTradingOrderAnalyticsImpl.WakelockPlusApi(bundle);
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ICustomTabsCallbackDefault(Bundle bundle) {
        Unit unit;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("screen", "bolsa_ordens");
            bundle.putString("lista_ordens_sem_ordens_negociadas", "acessar_minhas_listas");
            unit = Unit.INSTANCE;
            int i3 = 86 / 0;
        } else {
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("screen", "bolsa_ordens");
            bundle.putString("lista_ordens_sem_ordens_negociadas", "acessar_minhas_listas");
            unit = Unit.INSTANCE;
        }
        int i4 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalytics
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        this.ColorUtils.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalyticsImpl$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 57;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StockTradingOrderAnalyticsImpl.ColorUtilsCompanion((Bundle) obj);
                if (i4 != 0) {
                    int i5 = 27 / 0;
                }
                return unitColorUtilsCompanion;
            }
        });
        int i2 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 13 / 0;
        }
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda1(Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("bolsa_ordens", "lista_ordens_carregando");
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        StockTradingOrderAnalyticsImpl stockTradingOrderAnalyticsImpl = (StockTradingOrderAnalyticsImpl) objArr[0];
        final int iIntValue = ((Number) objArr[1]).intValue();
        final int iIntValue2 = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        stockTradingOrderAnalyticsImpl.ColorUtils.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalyticsImpl$$ExternalSyntheticLambda11
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 99;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StockTradingOrderAnalyticsImpl.ColorUtils(iIntValue, iIntValue2, (Bundle) obj);
                int i5 = IsEnabledMessage + 45;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(int i, int i2, Bundle bundle) {
        int i3 = 2 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        if ((i & i2) > 0) {
            bundle.putString("bolsa_ordens", "lista_ordens_aprovar_acompanhar_ordens");
            bundle.putInt("qtd_ordens", i);
            bundle.putInt("qtd_ordens_push", i2);
        } else if (i > 0) {
            int i4 = IsEnabledMessageCompanion + 57;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            bundle.putString("bolsa_ordens", "lista_ordens_acompanhar_ordens");
            bundle.putInt("qtd_ordens", i);
        } else if (i2 > 0) {
            int i6 = IsEnabledMessage + 19;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            bundle.putString("bolsa_ordens", "lista_ordens_aprovar_ordens");
            bundle.putInt("qtd_ordens_push", i2);
        } else {
            bundle.putString("bolsa_ordens", "lista_ordens_sem_ordens_negociadas");
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        int i = 2 % 2;
        ((StockTradingOrderAnalyticsImpl) objArr[0]).ColorUtils.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalyticsImpl$$ExternalSyntheticLambda9
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 123;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj2 = null;
                Bundle bundle = (Bundle) obj;
                if (i3 % 2 == 0) {
                    StockTradingOrderAnalyticsImpl.Messages_gKt(bundle);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitMessages_gKt = StockTradingOrderAnalyticsImpl.Messages_gKt(bundle);
                int i4 = FlutterError + 85;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitMessages_gKt;
                }
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    private static final Unit WakelockPlusApiCodec(Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("bolsa_ordens", "lista_ordens_falha_recuperar_ordens");
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalytics
    public final void WakelockPlusApi() {
        int i = 2 % 2;
        this.ColorUtils.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalyticsImpl$$ExternalSyntheticLambda12
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 69;
                IsEnabledMessageCompanion = i3 % 128;
                Bundle bundle = (Bundle) obj;
                if (i3 % 2 != 0) {
                    StockTradingOrderAnalyticsImpl.WakelockPlusApiCompanion(bundle);
                    throw null;
                }
                Unit unitWakelockPlusApiCompanion = StockTradingOrderAnalyticsImpl.WakelockPlusApiCompanion(bundle);
                int i4 = IsEnabledMessageCompanion + 53;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unitWakelockPlusApiCompanion;
            }
        });
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit _CREATION(Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("bolsa_ordens", "lista_ordens_falha_conexao_sse");
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("bolsa_ordens", "lista_ordens_falha_conexao_sse");
        Unit unit2 = Unit.INSTANCE;
        int i3 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        Bundle bundle = (Bundle) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("bolsa_ordens", "update_aprovar_ordens");
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("bolsa_ordens", "update_aprovar_ordens");
        Unit unit2 = Unit.INSTANCE;
        int i3 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Bundle bundle = (Bundle) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("bolsa_ordens", "update_acompanhar_ordens");
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalytics
    public final void ColorUtilsCompanion(final int p0) {
        int i = 2 % 2;
        this.ColorUtils.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 63;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    StockTradingOrderAnalyticsImpl.IsEnabledMessage(p0, (Bundle) obj);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessage = StockTradingOrderAnalyticsImpl.IsEnabledMessage(p0, (Bundle) obj);
                int i4 = ColorUtils + 121;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitIsEnabledMessage;
                }
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(int i, Bundle bundle) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("bolsa_ordens", "lista_ordens_acompanhar_ordens_termo");
            bundle.putInt("qtd_ordens", i);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("bolsa_ordens", "lista_ordens_acompanhar_ordens_termo");
        bundle.putInt("qtd_ordens", i);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalytics
    public final void ColorUtils() {
        int i = 2 % 2;
        this.ColorUtils.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalyticsImpl$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 9;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = StockTradingOrderAnalyticsImpl.FlutterError((Bundle) obj);
                int i5 = IsEnabledMessage + 115;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 31 / 0;
                }
                return unitFlutterError;
            }
        });
        int i2 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("bolsa_ordens", "lista_ordens_falha_recuperar_ordens_termo");
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalytics
    public final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        this.ColorUtils.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalyticsImpl$$ExternalSyntheticLambda17
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 95;
                ColorUtils = i3 % 128;
                Bundle bundle = (Bundle) obj;
                if (i3 % 2 != 0) {
                    return StockTradingOrderAnalyticsImpl.IsEnabledMessageCompanion(bundle);
                }
                StockTradingOrderAnalyticsImpl.IsEnabledMessageCompanion(bundle);
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ICustomTabsCallback(Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("screen", "bolsa_ordens");
            bundle.putString("ordens_termo", "visualizar_ordens");
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("screen", "bolsa_ordens");
        bundle.putString("ordens_termo", "visualizar_ordens");
        Unit unit2 = Unit.INSTANCE;
        int i3 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockTradingOrderAnalyticsImpl stockTradingOrderAnalyticsImpl = (StockTradingOrderAnalyticsImpl) objArr[0];
        final int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        stockTradingOrderAnalyticsImpl.ColorUtils.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalyticsImpl$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 59;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StockTradingOrderAnalyticsImpl.ColorUtilsCompanion(iIntValue, (Bundle) obj);
                int i5 = ColorUtils + 53;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 21 / 0;
        }
        return null;
    }

    private static final Unit ColorUtils(int i, Bundle bundle) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("bolsa_ordens", "lista_ordens_aprovar_ordens_pnt");
        bundle.putInt("qtd_ordens", i);
        Unit unit = Unit.INSTANCE;
        int i5 = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalytics
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        this.ColorUtils.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalyticsImpl$$ExternalSyntheticLambda13
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 63;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StockTradingOrderAnalyticsImpl.ColorUtilsCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 1340570557, new Object[]{(Bundle) obj}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -1340570557);
                int i5 = ColorUtilsCompanion + 79;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 60 / 0;
                }
                return unit;
            }
        });
        int i2 = IsEnabledMessageCompanion + 3;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 50 / 0;
        }
    }

    private static final Unit WakelockPlusApiCompanioncodec2(Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("bolsa_ordens", "lista_ordens_falha_recuperar_ordens_pnt");
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalytics
    public final void Messages_gKt() {
        int i = 2 % 2;
        this.ColorUtils.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 43;
                ColorUtils = i3 % 128;
                Bundle bundle = (Bundle) obj;
                if (i3 % 2 == 0) {
                    StockTradingOrderAnalyticsImpl.ColorUtils(bundle);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtils = StockTradingOrderAnalyticsImpl.ColorUtils(bundle);
                int i4 = ColorUtils + 71;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtils;
            }
        });
        int i2 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 60 / 0;
        }
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        Bundle bundle = (Bundle) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("screen", "bolsa_ordens");
        bundle.putString("modal_pnt", "visualizar_ordens");
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 71;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalytics
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        this.ColorUtils.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalyticsImpl$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 51;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockTradingOrderAnalyticsImpl.IsEnabledMessage((Bundle) obj);
                int i5 = FlutterError + 35;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        });
        int i2 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit _BOUNDARY(Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("screen", "bolsa_ordens");
        bundle.putString("detalhes_ordem", "visualizar_detalhes_ordem");
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalytics
    public final void ColorUtilsCompanion(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalyticsImpl$$ExternalSyntheticLambda14
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 101;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unit = (Unit) StockTradingOrderAnalyticsImpl.ColorUtilsCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 2050045945, new Object[]{p0, (Bundle) obj}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -2050045941);
                int i4 = IsEnabledMessage + 101;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        });
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtilsCompanion(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("screen", "bolsa_ordens");
            bundle.putString("ordem_push", str);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("screen", "bolsa_ordens");
        bundle.putString("ordem_push", str);
        Unit unit2 = Unit.INSTANCE;
        int i3 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final void FlutterError(final String str, final String str2, String str3, String str4, final String str5) {
        int i = 2 % 2;
        StringBuilder sb = new StringBuilder();
        sb.append(str3);
        sb.append(" ");
        sb.append(str4);
        final String string = sb.toString();
        this.ColorUtils.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalyticsImpl$$ExternalSyntheticLambda15
            private static int IsEnabledMessage = 0;
            private static int Messages_gKt = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 53;
                Messages_gKt = i3 % 128;
                int i4 = i3 % 2;
                String str6 = str;
                if (i4 != 0) {
                    return StockTradingOrderAnalyticsImpl.IsEnabledMessageCompanion(str6, str2, string, str5, (Bundle) obj);
                }
                StockTradingOrderAnalyticsImpl.IsEnabledMessageCompanion(str6, str2, string, str5, (Bundle) obj);
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit FlutterError(String str, String str2, String str3, String str4, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("bolsa_ordens", str);
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str2);
        bundle.putString(FirebaseAnalytics.Param.ITEM_VARIANT, str3);
        bundle.putString("status", str4);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalytics
    public final void ColorUtilsCompanion(String p0, String p1, String p2, String p3, String p4) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        Intrinsics.checkNotNullParameter(p4, "");
        FlutterError("aceitar_ordem_push", p1, p2, p3, p4);
        int i4 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalytics
    public final void IsEnabledMessage(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalyticsImpl$$ExternalSyntheticLambda10
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 15;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StockTradingOrderAnalyticsImpl.ColorUtils(p0, (Bundle) obj);
                int i5 = IsEnabledMessage + 15;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit FlutterError(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("screen", "bolsa_ordens");
        bundle.putString("aceitar_ordem_push", str);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 105;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 94 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        String str;
        StockTradingOrderAnalyticsImpl stockTradingOrderAnalyticsImpl = (StockTradingOrderAnalyticsImpl) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        String str2 = (String) objArr[2];
        String str3 = (String) objArr[3];
        String str4 = (String) objArr[4];
        String str5 = (String) objArr[5];
        String str6 = (String) objArr[6];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        if (zBooleanValue) {
            int i2 = IsEnabledMessage + 91;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 38 / 0;
            }
            str = "sucesso_aceitar_ordem_push";
        } else {
            int i4 = IsEnabledMessageCompanion + 89;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            str = "erro_aceitar_ordem_push";
        }
        stockTradingOrderAnalyticsImpl.FlutterError(str, str3, str4, str5, str6);
        int i6 = IsEnabledMessage + 71;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return null;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalytics
    public final void ColorUtils(String p0, String p1, String p2, String p3, String p4) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            Intrinsics.checkNotNullParameter(p3, "");
            Intrinsics.checkNotNullParameter(p4, "");
            FlutterError("recusar_ordem_push", p1, p2, p3, p4);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        Intrinsics.checkNotNullParameter(p4, "");
        FlutterError("recusar_ordem_push", p1, p2, p3, p4);
        int i3 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalytics
    public final void IsEnabledMessageCompanion(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalyticsImpl$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 91;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                String str = p0;
                Bundle bundle = (Bundle) obj;
                if (i4 != 0) {
                    return StockTradingOrderAnalyticsImpl.IsEnabledMessageCompanion(str, bundle);
                }
                StockTradingOrderAnalyticsImpl.IsEnabledMessageCompanion(str, bundle);
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        String str = (String) objArr[0];
        Bundle bundle = (Bundle) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("screen", "bolsa_ordens");
        bundle.putString("recusar_ordem_push", str);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalytics
    public final void FlutterError(boolean p0, String p1, String p2, String p3, String p4, String p5) {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        Intrinsics.checkNotNullParameter(p4, "");
        Intrinsics.checkNotNullParameter(p5, "");
        if (!(!p0)) {
            int i4 = IsEnabledMessageCompanion + 103;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            str = "sucesso_recusar_ordem_push";
        } else {
            str = "erro_recusar_ordem_push";
        }
        FlutterError(str, p2, p3, p4, p5);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/domain/StockTradingOrderAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        String str = (String) objArr[0];
        Bundle bundle = (Bundle) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(str, bundle);
        }
        ColorUtilsCompanion(str, bundle);
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Bundle bundle = (Bundle) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        Unit unit = (Unit) ColorUtilsCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 1780496688, new Object[]{bundle}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -1780496686);
        int i3 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Bundle bundle = (Bundle) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApiCompanioncodec2(bundle);
            throw null;
        }
        Unit unitWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(bundle);
        int i3 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 49 / 0;
        }
        return unitWakelockPlusApiCompanioncodec2;
    }

    @Override // br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalytics
    public final void IsEnabledMessageCompanion(int p0) {
        ColorUtilsCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -1168167646, new Object[]{this, Integer.valueOf(p0)}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 1168167647);
    }

    @Override // br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalytics
    public final void IsEnabledMessage(int p0, int p1) {
        ColorUtilsCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -93387385, new Object[]{this, Integer.valueOf(p0), Integer.valueOf(p1)}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 93387390);
    }

    @Override // br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalytics
    public final void FlutterError() {
        ColorUtilsCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 1381958352, new Object[]{this}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -1381958345);
    }

    @Override // br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalytics
    public final void ColorUtilsCompanion(boolean p0, String p1, String p2, String p3, String p4, String p5) {
        ColorUtilsCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -261600665, new Object[]{this, Boolean.valueOf(p0), p1, p2, p3, p4, p5}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 261600673);
    }

    private static final Unit ICustomTabsCallbackStubProxy(Bundle bundle) {
        return (Unit) ColorUtilsCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 1780496688, new Object[]{bundle}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -1780496686);
    }

    private static final Unit ICustomTabsService(Bundle bundle) {
        return (Unit) ColorUtilsCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 213645753, new Object[]{bundle}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -213645743);
    }

    private static final Unit ToggleMessageCompanion(String str, Bundle bundle) {
        return (Unit) ColorUtilsCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -1177799066, new Object[]{str, bundle}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 1177799075);
    }

    private static final Unit CoroutineDebuggingKt(Bundle bundle) {
        return (Unit) ColorUtilsCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 118531575, new Object[]{bundle}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -118531569);
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtilsCompanion + 41;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ArtificialStackFrames(Bundle bundle) {
        return (Unit) ColorUtilsCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 1340570557, new Object[]{bundle}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -1340570557);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtilsCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -1177799066, new Object[]{str, bundle}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 1177799075);
        int i4 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit WakelockPlusApi(Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallbackDefault = ICustomTabsCallbackDefault(bundle);
        int i4 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 23 / 0;
        }
        return unitICustomTabsCallbackDefault;
    }

    public static /* synthetic */ Unit IsEnabledMessage(int i, Bundle bundle) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            IsEnabledMessageCompanion(i, bundle);
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(i, bundle);
        int i4 = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(int i, int i2, Bundle bundle) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(i, i2, bundle);
        int i6 = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 71 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit Messages_gKt(Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApiCodec(bundle);
            throw null;
        }
        Unit unitWakelockPlusApiCodec = WakelockPlusApiCodec(bundle);
        int i3 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitWakelockPlusApiCodec;
    }

    public static /* synthetic */ Unit ToggleMessage(Bundle bundle) {
        return (Unit) ColorUtilsCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 275699513, new Object[]{bundle}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -275699510);
    }

    public static /* synthetic */ Unit ToggleMessageCompanion(Bundle bundle) {
        Unit unit;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            unit = (Unit) ColorUtilsCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 213645753, new Object[]{bundle}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -213645743);
            int i3 = 69 / 0;
        } else {
            unit = (Unit) ColorUtilsCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 213645753, new Object[]{bundle}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -213645743);
        }
        int i4 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessage(String str, Bundle bundle) {
        return (Unit) ColorUtilsCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 2050045945, new Object[]{str, bundle}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -2050045941);
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unit_CREATION = _CREATION(bundle);
        if (i3 == 0) {
            int i4 = 91 / 0;
        }
        return unit_CREATION;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ICustomTabsCallback(bundle);
            throw null;
        }
        Unit unitICustomTabsCallback = ICustomTabsCallback(bundle);
        int i3 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitICustomTabsCallback;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(bundle);
        if (i3 != 0) {
            int i4 = 1 / 0;
        }
        return unitWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static /* synthetic */ Unit ColorUtils(String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(str, bundle);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitFlutterError = FlutterError(str, bundle);
        int i3 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(int i, Bundle bundle) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return ColorUtils(i, bundle);
        }
        ColorUtils(i, bundle);
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCompanionExternalSyntheticLambda0(bundle);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(bundle);
        int i3 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 95 / 0;
        }
        return unitWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static /* synthetic */ Unit ColorUtils(Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (Unit) ColorUtilsCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 118531575, new Object[]{bundle}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -118531569);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(String str, String str2, String str3, String str4, Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(str, str2, str3, str4, bundle);
        }
        FlutterError(str, str2, str3, str4, bundle);
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(Bundle bundle) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit_BOUNDARY = _BOUNDARY(bundle);
        int i4 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit_BOUNDARY;
        }
        throw null;
    }
}
