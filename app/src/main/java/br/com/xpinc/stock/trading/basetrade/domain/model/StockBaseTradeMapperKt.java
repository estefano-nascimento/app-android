package br.com.xpinc.stock.trading.basetrade.domain.model;

import android.content.res.Resources;
import br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce;
import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.trading.R;
import br.com.xpinc.stock.trading.settings.domain.model.StockTypeEnum;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0007\u001a\u00020\u0003*\u0004\u0018\u00010\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001d\u0010\n\u001a\u00020\u0003*\u0004\u0018\u00010\t2\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\f\u001a\u00020\u0003*\u0004\u0018\u00010\t2\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\f\u0010\u000b\u001a\u001f\u0010\u0007\u001a\u0004\u0018\u00010\u0003*\u0004\u0018\u00010\r2\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\u000e\u001a\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "Landroid/content/res/Resources;", "p0", "", "IsEnabledMessage", "(Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;Landroid/content/res/Resources;)Ljava/lang/String;", "Lbr/com/xpinc/stock/trading/basetrade/domain/model/StockBaseTradeTypeEnum;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/trading/basetrade/domain/model/StockBaseTradeTypeEnum;Landroid/content/res/Resources;)Ljava/lang/String;", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "FlutterError", "(Lbr/com/xpinc/stock/exchange/domain/model/Side;Landroid/content/res/Resources;)Ljava/lang/String;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/trading/basetrade/domain/model/OverviewInfoViewType;", "(Lbr/com/xpinc/stock/trading/basetrade/domain/model/OverviewInfoViewType;Landroid/content/res/Resources;)Ljava/lang/String;", "Lbr/com/xpinc/stock/trading/settings/domain/model/StockTypeEnum;", "ColorUtils", "(Lbr/com/xpinc/stock/trading/settings/domain/model/StockTypeEnum;)Lbr/com/xpinc/stock/trading/basetrade/domain/model/StockBaseTradeTypeEnum;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StockBaseTradeMapperKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public static final String IsEnabledMessage(OrderTimeInForce orderTimeInForce, Resources resources) {
        String string;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(orderTimeInForce, "");
        Intrinsics.checkNotNullParameter(resources, "");
        int i2 = WhenMappings.$EnumSwitchMapping$0[orderTimeInForce.ordinal()];
        if (i2 == 1) {
            string = resources.getString(R.string.ICustomTabsCallback);
        } else if (i2 == 2) {
            string = resources.getString(R.string.CoroutineDebuggingKt);
        } else if (i2 != 3) {
            int i3 = ColorUtils + 81;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            if (i2 == 4) {
                string = resources.getString(R.string.ICustomTabsCallbackDefault);
            } else if (i2 != 5) {
                int i6 = i4 + 23;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                int i8 = i4 + 47;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                string = "not mapped";
            } else {
                string = resources.getString(R.string._CREATION);
            }
        } else {
            string = resources.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    public static final String ColorUtilsCompanion(StockBaseTradeTypeEnum stockBaseTradeTypeEnum, Resources resources) {
        int i;
        String string;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(resources, "");
        if (stockBaseTradeTypeEnum == null) {
            int i3 = ColorUtils + 41;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$1[stockBaseTradeTypeEnum.ordinal()];
        }
        if (i == 1) {
            string = resources.getString(R.string.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
        } else if (i != 2) {
            int i5 = IsEnabledMessage + 3;
            int i6 = i5 % 128;
            ColorUtils = i6;
            if (i5 % 2 != 0 ? i == 3 : i == 5) {
                string = resources.getString(R.string.MediaBrowserCompatApi21Impl);
            } else {
                int i7 = i6 + 73;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                string = "not mapped";
            }
        } else {
            string = resources.getString(R.string.IEngagementSignalsCallback_Parcel);
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    public static final String FlutterError(Side side, Resources resources) {
        int i;
        String string;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(resources, "");
        if (side == null) {
            int i3 = IsEnabledMessage + 41;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$2[side.ordinal()];
        }
        if (i != -1) {
            int i4 = ColorUtils + 43;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0 ? i == 1 : i == 0) {
                string = resources.getString(R.string._BOUNDARY);
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                string = resources.getString(R.string.WakelockPlusApiCompanioncodec2);
                int i5 = ColorUtils + 91;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        } else {
            string = resources.getString(R.string.WakelockPlusApiCompanioncodec2);
            int i52 = ColorUtils + 91;
            IsEnabledMessage = i52 % 128;
            int i62 = i52 % 2;
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    public static final String IsEnabledMessageCompanion(Side side, Resources resources) {
        int i;
        String string;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(resources, "");
        if (side == null) {
            int i3 = ColorUtils;
            int i4 = i3 + 9;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
            int i5 = i3 + 57;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$2[side.ordinal()];
        }
        if (i == -1) {
            string = resources.getString(R.string.FlutterError);
            int i7 = IsEnabledMessage + 101;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
        } else if (i != 1) {
            int i9 = IsEnabledMessage + 57;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            string = resources.getString(R.string.FlutterError);
            int i72 = IsEnabledMessage + 101;
            ColorUtils = i72 % 128;
            int i82 = i72 % 2;
        } else {
            string = resources.getString(R.string.WakelockPlusApiCompanion);
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    public static final String ColorUtilsCompanion(OverviewInfoViewType overviewInfoViewType, Resources resources) {
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(resources, "");
        Object obj = null;
        if (overviewInfoViewType == null) {
            int i3 = IsEnabledMessage + 87;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$3[overviewInfoViewType.ordinal()];
        }
        if (i == 1) {
            return resources.getString(R.string.INotificationSideChannel);
        }
        int i4 = ColorUtils + 59;
        int i5 = i4 % 128;
        IsEnabledMessage = i5;
        int i6 = i4 % 2;
        if (i == 2) {
            return resources.getString(R.string.ITrustedWebActivityServiceStub);
        }
        int i7 = i5 + 115;
        ColorUtils = i7 % 128;
        if (i7 % 2 != 0) {
            return null;
        }
        int i8 = 38 / 0;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum ColorUtils(br.com.xpinc.stock.trading.settings.domain.model.StockTypeEnum r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeMapperKt.IsEnabledMessage
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeMapperKt.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L15
            r1 = 68
            int r1 = r1 / 0
            if (r3 != 0) goto L19
            goto L17
        L15:
            if (r3 != 0) goto L19
        L17:
            r3 = -1
            goto L21
        L19:
            int[] r1 = br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeMapperKt.WhenMappings.$EnumSwitchMapping$4
            int r3 = r3.ordinal()
            r3 = r1[r3]
        L21:
            r1 = 1
            if (r3 == r1) goto L5e
            if (r3 == r0) goto L51
            r1 = 3
            if (r3 == r1) goto L4e
            r1 = 4
            if (r3 == r1) goto L43
            r1 = 5
            if (r3 == r1) goto L40
            int r3 = br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeMapperKt.ColorUtils
            int r3 = r3 + 47
            int r1 = r3 % 128
            br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeMapperKt.IsEnabledMessage = r1
            int r3 = r3 % r0
            r0 = 0
            if (r3 != 0) goto L3c
            goto L60
        L3c:
            r0.hashCode()
            throw r0
        L40:
            br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum r0 = br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum.STOP_LOSS_TRADING
            goto L60
        L43:
            br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum r3 = br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum.TERM_TRADING
            int r1 = br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeMapperKt.ColorUtils
            int r1 = r1 + 101
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeMapperKt.IsEnabledMessage = r2
            goto L5b
        L4e:
            br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum r0 = br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum.TURBO_TRADING
            goto L60
        L51:
            br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum r3 = br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum.MARKET_TRADING
            int r1 = br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeMapperKt.ColorUtils
            int r1 = r1 + 95
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeMapperKt.IsEnabledMessage = r2
        L5b:
            int r1 = r1 % r0
            r0 = r3
            goto L60
        L5e:
            br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum r0 = br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum.SIMPLE_TRADING
        L60:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeMapperKt.ColorUtils(br.com.xpinc.stock.trading.settings.domain.model.StockTypeEnum):br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        static {
            int[] iArr = new int[OrderTimeInForce.values().length];
            try {
                iArr[OrderTimeInForce.DAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrderTimeInForce.GOOD_TILL_DATE.ordinal()] = 2;
                int i = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrderTimeInForce.FILL_OR_KILL.ordinal()] = 3;
                int i2 = FlutterError + 17;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OrderTimeInForce.IMEDIATE_OR_CANCEL.ordinal()] = 4;
                int i4 = ColorUtils + 29;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 5 % 2;
                } else {
                    int i6 = 2 % 2;
                }
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[OrderTimeInForce.GOOD_TILL_CANCEL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[StockBaseTradeTypeEnum.values().length];
            try {
                iArr2[StockBaseTradeTypeEnum.TURBO_TRADING.ordinal()] = 1;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[StockBaseTradeTypeEnum.SIMPLE_TRADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[StockBaseTradeTypeEnum.TERM_TRADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[Side.values().length];
            try {
                iArr3[Side.SELL.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[Side.BUY.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[OverviewInfoViewType.values().length];
            try {
                iArr4[OverviewInfoViewType.MARGIN_LOAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[OverviewInfoViewType.SELL_OPERATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[StockTypeEnum.values().length];
            try {
                iArr5[StockTypeEnum.simpleTrading.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr5[StockTypeEnum.marketTrading.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr5[StockTypeEnum.turboTrading.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr5[StockTypeEnum.termTrading.ordinal()] = 4;
                int i7 = FlutterError + 1;
                ColorUtils = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = 2 % 2;
                }
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr5[StockTypeEnum.stopTrading.ordinal()] = 5;
                int i9 = 2 % 2;
            } catch (NoSuchFieldError unused17) {
            }
            $EnumSwitchMapping$4 = iArr5;
        }
    }
}
