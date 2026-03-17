package br.com.xpinc.stock.trading.externalorder.domain;

import android.os.Bundle;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/trading/externalorder/domain/StockTradingExternalOrderAnalyticsImpl;", "Lbr/com/xpinc/stock/trading/externalorder/domain/StockTradingExternalOrderAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "", "", "ColorUtils", "(Z)V", "IsEnabledMessage", "()V", "FlutterError", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingExternalOrderAnalyticsImpl implements StockTradingExternalOrderAnalytics {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IAnalytics IsEnabledMessageCompanion;

    @Inject
    public StockTradingExternalOrderAnalyticsImpl(IAnalytics iAnalytics) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.IsEnabledMessageCompanion = iAnalytics;
    }

    @Override // br.com.xpinc.stock.trading.externalorder.domain.StockTradingExternalOrderAnalytics
    public final void ColorUtils(final boolean p0) {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.externalorder.domain.StockTradingExternalOrderAnalyticsImpl$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 77;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    StockTradingExternalOrderAnalyticsImpl.ColorUtils(p0, (Bundle) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtils = StockTradingExternalOrderAnalyticsImpl.ColorUtils(p0, (Bundle) obj);
                int i4 = IsEnabledMessageCompanion + 123;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtils;
            }
        });
        int i2 = FlutterError + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessage(boolean z, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        if (z) {
            int i4 = FlutterError + 21;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                bundle.putString("Bolsa_Ordens", "Webview PNT - Sucesso aceitar ordem");
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            bundle.putString("Bolsa_Ordens", "Webview PNT - Sucesso aceitar ordem");
        } else {
            bundle.putString("Bolsa_Ordens", "Webview PNT - Sucesso recusar ordem");
        }
        Unit unit = Unit.INSTANCE;
        int i5 = ColorUtils + 85;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockTradingExternalOrderAnalyticsImpl stockTradingExternalOrderAnalyticsImpl = (StockTradingExternalOrderAnalyticsImpl) objArr[0];
        final boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        stockTradingExternalOrderAnalyticsImpl.IsEnabledMessageCompanion.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.externalorder.domain.StockTradingExternalOrderAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 81;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr2 = {Boolean.valueOf(zBooleanValue), (Bundle) obj};
                    unit = (Unit) StockTradingExternalOrderAnalyticsImpl.IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1073759110, RxAppBarLayout.ColorUtilsCompanion(), objArr2, -1073759108);
                    int i4 = 37 / 0;
                } else {
                    Object[] objArr3 = {Boolean.valueOf(zBooleanValue), (Bundle) obj};
                    unit = (Unit) StockTradingExternalOrderAnalyticsImpl.IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1073759110, RxAppBarLayout.ColorUtilsCompanion(), objArr3, -1073759108);
                }
                int i5 = IsEnabledMessageCompanion + 101;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 81 / 0;
                }
                return unit;
            }
        });
        int i2 = ColorUtils + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    private static final Unit ColorUtilsCompanion(boolean z, Bundle bundle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        if (!z) {
            bundle.putString("Bolsa_Ordens", "Webview PNT - Erro no sistema ao processar ordem");
            int i2 = ColorUtils + 11;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
        } else {
            int i4 = ColorUtils + 47;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                bundle.putString("Bolsa_Ordens", "Webview PNT - Erro de conexao ao processar ordem");
                int i5 = 44 / 0;
            } else {
                bundle.putString("Bolsa_Ordens", "Webview PNT - Erro de conexao ao processar ordem");
            }
        }
        return Unit.INSTANCE;
    }

    @Override // br.com.xpinc.stock.trading.externalorder.domain.StockTradingExternalOrderAnalytics
    public final void ColorUtils() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.externalorder.domain.StockTradingExternalOrderAnalyticsImpl$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 41;
                ColorUtilsCompanion = i3 % 128;
                Object obj2 = null;
                Bundle bundle = (Bundle) obj;
                if (i3 % 2 == 0) {
                    StockTradingExternalOrderAnalyticsImpl.IsEnabledMessage(bundle);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessage = StockTradingExternalOrderAnalyticsImpl.IsEnabledMessage(bundle);
                int i4 = ColorUtilsCompanion + 101;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitIsEnabledMessage;
                }
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtils + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 77 / 0;
        }
    }

    private static final Unit IsEnabledMessageCompanion(Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("Bolsa_Ordens", "Webview PNT - Sair");
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 71;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.externalorder.domain.StockTradingExternalOrderAnalytics
    public final void FlutterError() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.externalorder.domain.StockTradingExternalOrderAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 9;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = StockTradingExternalOrderAnalyticsImpl.FlutterError((Bundle) obj);
                if (i4 == 0) {
                    int i5 = 88 / 0;
                }
                int i6 = FlutterError + 85;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        });
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 34 / 0;
        }
    }

    private static final Unit ToggleMessageCompanion(Bundle bundle) {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("Bolsa_Ordens", "Webview PNT - Visualizar ordens");
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 93;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xpinc.stock.trading.externalorder.domain.StockTradingExternalOrderAnalytics
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.stock.trading.externalorder.domain.StockTradingExternalOrderAnalyticsImpl$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 27;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StockTradingExternalOrderAnalyticsImpl.ColorUtilsCompanion((Bundle) obj);
                int i5 = ColorUtilsCompanion + 39;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        });
        int i2 = FlutterError + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit WakelockPlusApi(Bundle bundle) {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("modal_pnt", "Visualizar ordens");
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("modal_pnt", "Visualizar ordens");
        Unit unit2 = Unit.INSTANCE;
        int i3 = ColorUtils + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    @Override // br.com.xpinc.stock.trading.externalorder.domain.StockTradingExternalOrderAnalytics
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.FlutterError("user_interaction", new Function1() { // from class: br.com.xpinc.stock.trading.externalorder.domain.StockTradingExternalOrderAnalyticsImpl$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 103;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
                Unit unit = (Unit) StockTradingExternalOrderAnalyticsImpl.IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion, -1190422588, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{(Bundle) obj}, 1190422588);
                int i5 = IsEnabledMessageCompanion + 75;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        });
        int i2 = ColorUtils + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit Messages_gKt(Bundle bundle) {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bundle, "");
            bundle.putString("modal_pnt", "Visualizar ordens");
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("modal_pnt", "Visualizar ordens");
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/externalorder/domain/StockTradingExternalOrderAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i4;
        int i8 = ~i6;
        int i9 = (~(i7 | i8 | i3)) | (~(i4 | i6 | i3));
        int i10 = ~i3;
        int i11 = (~(i8 | i4)) | (~(i8 | i10));
        int i12 = (~(i3 | i6)) | (~(i7 | i10));
        int i13 = i4 + i6 + i + ((-564018846) * i5) + (483938512 * i2);
        int i14 = i13 * i13;
        int i15 = (1473915126 * i4) + 752877568 + ((-1516524009) * i6) + (996813045 * i9) + (1993626090 * i11) + ((-996813045) * i12) + (477102080 * i) + (1390411776 * i5) + (452984832 * i2) + ((-1135738880) * i14);
        int i16 = ((i4 * 1456092922) - 824780772) + (i6 * 1456095553) + (i9 * (-877)) + (i11 * (-1754)) + (i12 * 877) + (i * 1456093799) + (i5 * 578355822) + (i2 * 1098359728) + (i14 * 1868693504);
        int i17 = i15 + (i16 * i16 * 2110914560);
        if (i17 == 1) {
            return ColorUtilsCompanion(objArr);
        }
        if (i17 == 2) {
            return FlutterError(objArr);
        }
        Bundle bundle = (Bundle) objArr[0];
        int i18 = 2 % 2;
        int i19 = ColorUtils + 15;
        FlutterError = i19 % 128;
        int i20 = i19 % 2;
        Unit unitMessages_gKt = Messages_gKt(bundle);
        int i21 = ColorUtils + 91;
        FlutterError = i21 % 128;
        int i22 = i21 % 2;
        return unitMessages_gKt;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
        Bundle bundle = (Bundle) objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(zBooleanValue, bundle);
        }
        ColorUtilsCompanion(zBooleanValue, bundle);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.externalorder.domain.StockTradingExternalOrderAnalytics
    public final void IsEnabledMessage(boolean p0) {
        Object[] objArr = {this, Boolean.valueOf(p0)};
        IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -223361488, RxAppBarLayout.ColorUtilsCompanion(), objArr, 223361489);
    }

    static {
        int i = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(Bundle bundle) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(bundle);
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(bundle);
        int i3 = FlutterError + 99;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 55 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(boolean z, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(z, bundle);
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(z, bundle);
        int i3 = FlutterError + 21;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit FlutterError(Bundle bundle) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(bundle);
        int i4 = ColorUtils + 15;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unitToggleMessageCompanion;
    }

    public static /* synthetic */ Unit FlutterError(boolean z, Bundle bundle) {
        Object[] objArr = {Boolean.valueOf(z), bundle};
        return (Unit) IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 1073759110, RxAppBarLayout.ColorUtilsCompanion(), objArr, -1073759108);
    }

    public static /* synthetic */ Unit ColorUtils(Bundle bundle) {
        Object[] objArr = {bundle};
        return (Unit) IsEnabledMessage(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -1190422588, RxAppBarLayout.ColorUtilsCompanion(), objArr, 1190422588);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(bundle);
        int i4 = FlutterError + 53;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApi;
    }
}
