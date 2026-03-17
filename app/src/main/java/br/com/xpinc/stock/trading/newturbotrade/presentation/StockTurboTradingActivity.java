package br.com.xpinc.stock.trading.newturbotrade.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.RectF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.global.quickaccess.databinding.LayoutQuickAccessSkeletonBinding;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.commons.deeplink.DeeplinkKt;
import br.com.xpinc.stock.commons.extensions.ActivityExtensionsKt;
import br.com.xpinc.stock.commons.extensions.FragmentManagerExtensionsKt;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.commons.navigation.flutter.StocksFlutterRoutes;
import br.com.xpinc.stock.commonsui.booking.presentation.view.StockBookingFragment;
import br.com.xpinc.stock.commonsui.characteristic.presentation.view.StockCharacteristicFragment;
import br.com.xpinc.stock.commonsui.header.presentation.view.StockHeaderFragment;
import br.com.xpinc.stock.exchange.domain.model.BookingTopPriceBuySell;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.trading.R;
import br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity;
import br.com.xpinc.stock.trading.custody.presentation.view.StockTradingCustodyFragment;
import br.com.xpinc.stock.trading.databinding.ActivityStockTurboTradingBinding;
import br.com.xpinc.stock.trading.faq.presentation.StockTradingFaqActivity;
import br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingConnectionState;
import br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingSendOrderState;
import br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingState;
import br.com.xpinc.stock.trading.newturbotrade.presentation.model.StockTurboTradeDialogModel;
import br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermActivity;
import br.com.xpinc.stock.widget.bottomsheet.BottomSheetAlertDialog;
import br.com.xpinc.stock.widget.feedbackmessage.FeedbackMessage;
import br.com.xpinc.stock.widget.feedbacktoast.FeedbackToastGravity;
import br.com.xpinc.stock.widget.feedbacktoast.FeedbackToastView;
import br.com.xpinc.stock.widget.feedbacktoast.TypeFeedbackToast;
import br.com.xpinc.stock.widget.input.options.OptionsBottomSheetDialog;
import br.com.xpinc.stock.widget.input.options.model.BottomSheetOption;
import br.com.xpinc.stock.widget.xpviewcomponents.XPStepper;
import br.com.xpinc.stock.widget.xpviewcomponents.XPTwoTextButtonView;
import br.com.xpinc.stock.widget.xpviewcomponents.XPUnlock;
import br.com.xpinc.stock.widget.xpviewcomponents.XpUnlockAction;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.qualtrics.digital.u;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.tooltip.HorizontalArrowPosition;
import com.xpinc.soma.tooltip.SomaTooltip;
import com.xpinc.soma.tooltip.SomaTooltipKt;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanioncodec2;
import okhttp3.internal.ws.WebSocketReader;
import org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 Q2\u00020\u0001:\u0001QB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0012\u0010\u001f\u001a\u00020\u00152\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\b\u0010\"\u001a\u00020\u0015H\u0016J\b\u0010#\u001a\u00020\u0015H\u0016J\"\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\b\u0010(\u001a\u0004\u0018\u00010!H\u0014J\b\u0010)\u001a\u00020\u0015H\u0002J\b\u0010*\u001a\u00020\u0015H\u0002J\b\u0010+\u001a\u00020\u0015H\u0002J\b\u0010,\u001a\u00020\u0015H\u0002J\u0010\u0010-\u001a\u00020\u00152\u0006\u0010.\u001a\u00020/H\u0002J\b\u00100\u001a\u00020\u0015H\u0002J\b\u00101\u001a\u00020\u0015H\u0002J\b\u00102\u001a\u00020\u0015H\u0002J\b\u00103\u001a\u000204H\u0002J*\u00105\u001a\u00020\u00152\u0006\u00106\u001a\u00020/2\u0006\u00107\u001a\u00020/2\u0010\b\u0002\u00108\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u000109H\u0002J\b\u0010:\u001a\u00020\u0015H\u0002J\b\u0010;\u001a\u00020\u0015H\u0002J>\u0010<\u001a\u00020\u00152\u0006\u0010=\u001a\u00020>2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010@2\b\b\u0002\u0010A\u001a\u00020\u00192\b\b\u0002\u0010B\u001a\u00020\u00192\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001509H\u0002J\b\u0010D\u001a\u00020\u0015H\u0002J\b\u0010E\u001a\u00020\u0015H\u0002J\b\u0010F\u001a\u00020\u0015H\u0002J\b\u0010G\u001a\u00020\u0015H\u0002J\u0010\u0010H\u001a\u00020\u00152\u0006\u0010I\u001a\u00020/H\u0002J\u0010\u0010J\u001a\u00020\u00152\u0006\u0010K\u001a\u00020/H\u0002J\u0016\u0010L\u001a\u00020\u00152\u0006\u0010M\u001a\u00020/2\u0006\u00106\u001a\u00020/J\b\u0010N\u001a\u00020\u0015H\u0002J\b\u0010O\u001a\u00020\u0015H\u0002J(\u0010P\u001a\u00020/2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010@2\b\b\u0002\u0010A\u001a\u00020\u00192\b\b\u0002\u0010B\u001a\u00020\u0019H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000¨\u0006R"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "vm", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingViewModel;", "getVm", "()Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingViewModel;", "vm$delegate", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "flutterCrossingManager", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "getFlutterCrossingManager", "()Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "setFlutterCrossingManager", "(Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;)V", "binding", "Lbr/com/xpinc/stock/trading/databinding/ActivityStockTurboTradingBinding;", "dialog", "Lbr/com/xpinc/stock/widget/bottomsheet/BottomSheetAlertDialog;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateOptionsMenu", "", "menu", "Landroid/view/Menu;", "onOptionsItemSelected", "item", "Landroid/view/MenuItem;", "startActivity", "intent", "Landroid/content/Intent;", "finish", "onBackPressed", "onActivityResult", "requestCode", "", "resultCode", "data", "setupListeners", "setupObservers", "infoIconTooltip", "buttonTooltip", "showStatusConnection", "text", "", "hideStatusConnection", "showTermScreen", "setupView", "onUnLockActionListener", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XpUnlockAction;", "showWarningMessage", "title", "info", "onCloseListener", "Lkotlin/Function0;", "showBooking", "showCharacteristic", "showDialogConfirmation", "model", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/model/StockTurboTradeDialogModel;", "side", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "isClearOps", "isRevertOps", "action", "showSimpleTrading", "showTurboTrading", "showTermTrading", "showStopTrading", "showFlutterTrading", "tradingType", "startBaseTradeActivity", "tradeType", "openStockOrders", "linkText", "disableButtons", "enableButtons", "buildMoreInfoPath", "Companion", "trading_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTurboTradingActivity extends BaseMvvmActivity {
    static final /* synthetic */ KProperty<Object>[] FlutterError;
    public static final Companion IsEnabledMessageCompanion;
    private static int Messages_gKt;
    private static char[] ToggleMessage;
    private static boolean WakelockPlusApi;
    private static boolean WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanioncodec2;
    private BottomSheetAlertDialog ColorUtils;
    private ActivityStockTurboTradingBinding ColorUtilsCompanion;
    private final ViewModelDelegate IsEnabledMessage;

    @Inject
    public FlutterCrossingManager flutterCrossingManager;
    private static final byte[] $$c = {118, 16, -114, Ascii.SO};
    private static final int $$d = 15;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {Ascii.GS, 121, 75, Ascii.SUB, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 177;
    private static int ArtificialStackFrames = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;

    private static String $$e(byte b, byte b2, int i) {
        int i2 = 117 - (b * 3);
        byte[] bArr = $$c;
        int i3 = i * 2;
        int i4 = 4 - (b2 * 4);
        byte[] bArr2 = new byte[i3 + 1];
        int i5 = -1;
        if (bArr == null) {
            i2 = (-i2) + i3;
            i4++;
            i5 = -1;
        }
        while (true) {
            int i6 = i5 + 1;
            bArr2[i6] = (byte) i2;
            if (i6 == i3) {
                return new String(bArr2, 0);
            }
            i2 = (-bArr[i4]) + i2;
            i4++;
            i5 = i6;
        }
    }

    public static /* synthetic */ Object IsEnabledMessage(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~((~i2) | i7 | i3);
        int i9 = (~i3) | i7;
        int i10 = i8 | (~(i9 | i2)) | (~(i6 | i2 | i3));
        int i11 = ~i9;
        int i12 = (~(i3 | i6)) | i2 | i11;
        int i13 = (~(i7 | i2)) | i11;
        int i14 = i6 + i2 + i + (933655473 * i4) + ((-1037598838) * i5);
        int i15 = i14 * i14;
        int i16 = (((-1556109539) * i6) - 925892608) + (470833381 * i2) + (i10 * (-1134012188)) + (1134012188 * i12) + ((-1134012188) * i13) + (1604845568 * i) + ((-1691877376) * i4) + ((-393216000) * i5) + ((-1633878016) * i15);
        int i17 = ((i6 * (-727610197)) - 1081761860) + (i2 * (-727608285)) + (i10 * 956) + (i12 * (-956)) + (i13 * 956) + (i * (-727609241)) + (i4 * 1532828727) + (i5 * (-747900794)) + (i15 * 556466176);
        switch (i16 + (i17 * i17 * (-1911357440))) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return IsEnabledMessageCompanion(objArr);
            case 4:
                return ColorUtilsCompanion(objArr);
            case 5:
                StockTurboTradingActivity stockTurboTradingActivity = (StockTurboTradingActivity) objArr[0];
                Side side = (Side) objArr[1];
                int i18 = 2 % 2;
                int i19 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 5;
                ToggleMessageCompanion = i19 % 128;
                int i20 = i19 % 2;
                String strColorUtilsCompanion = stockTurboTradingActivity.ColorUtilsCompanion(side, false, false);
                int i21 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
                ToggleMessageCompanion = i21 % 128;
                int i22 = i21 % 2;
                return strColorUtilsCompanion;
            case 6:
                return WakelockPlusApiCompanion(objArr);
            case 7:
                return Messages_gKt(objArr);
            case 8:
                return WakelockPlusApi(objArr);
            case 9:
                return ToggleMessage(objArr);
            case 10:
                return ToggleMessageCompanion(objArr);
            case 11:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 12:
                return ArtificialStackFrames(objArr);
            case 13:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            case 14:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            case 15:
                return WakelockPlusApiCodec(objArr);
            case 16:
                return CoroutineDebuggingKt(objArr);
            case 17:
                return _BOUNDARY(objArr);
            case 18:
                return ICustomTabsCallbackDefault(objArr);
            case 19:
                return _CREATION(objArr);
            case 20:
                return ICustomTabsCallback(objArr);
            case 21:
                return ICustomTabsCallbackStub(objArr);
            case 22:
                return ICustomTabsServiceDefault(objArr);
            default:
                return ColorUtils(objArr);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, byte r7, int r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 + 10
            int r7 = r7 * 3
            int r7 = r7 + 67
            byte[] r0 = br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity.$$a
            int r8 = r8 * 3
            int r8 = r8 + 4
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r7
            r5 = r2
            r7 = r6
            goto L27
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r6) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L25:
            r3 = r0[r8]
        L27:
            int r7 = r7 + r3
            int r8 = r8 + 1
            r3 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity.a(byte, byte, int, java.lang.Object[]):void");
    }

    public StockTurboTradingActivity() {
        final StockTurboTradingActivity stockTurboTradingActivity = this;
        this.IsEnabledMessage = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(StockTurboTradingViewModel.class), stockTurboTradingActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory ColorUtils() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 87;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = stockTurboTradingActivity.getVmFactory();
                int i4 = ColorUtilsCompanion + 37;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 91;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtils = ColorUtils();
                if (i3 == 0) {
                    int i4 = 90 / 0;
                }
                return daggerViewModelFactoryColorUtils;
            }
        });
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockTurboTradingActivity stockTurboTradingActivity = (StockTurboTradingActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding = stockTurboTradingActivity.ColorUtilsCompanion;
        int i5 = i2 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 14 / 0;
        }
        return activityStockTurboTradingBinding;
    }

    public static final /* synthetic */ StockTurboTradingViewModel ICustomTabsCallbackDefault(StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            stockTurboTradingActivity.IsEnabledMessageCompanion();
            throw null;
        }
        StockTurboTradingViewModel stockTurboTradingViewModelIsEnabledMessageCompanion = stockTurboTradingActivity.IsEnabledMessageCompanion();
        int i3 = ToggleMessageCompanion + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return stockTurboTradingViewModelIsEnabledMessageCompanion;
    }

    static {
        WakelockPlusApiCompanioncodec2 = 1;
        ColorUtils();
        FlutterError = new KProperty[]{Reflection.property1(new PropertyReference1Impl(StockTurboTradingActivity.class, "vm", "getVm()Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingViewModel;", 0))};
        DefaultConstructorMarker defaultConstructorMarker = null;
        IsEnabledMessageCompanion = new Companion(defaultConstructorMarker);
        int i = ArtificialStackFrames + 15;
        WakelockPlusApiCompanioncodec2 = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    private final StockTurboTradingViewModel IsEnabledMessageCompanion() {
        ViewModelDelegate viewModelDelegate;
        StockTurboTradingActivity stockTurboTradingActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            viewModelDelegate = this.IsEnabledMessage;
            stockTurboTradingActivity = this;
            kProperty = FlutterError[0];
        } else {
            viewModelDelegate = this.IsEnabledMessage;
            stockTurboTradingActivity = this;
            kProperty = FlutterError[0];
        }
        StockTurboTradingViewModel stockTurboTradingViewModel = (StockTurboTradingViewModel) viewModelDelegate.FlutterError(stockTurboTradingActivity, kProperty);
        int i3 = ToggleMessageCompanion + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return stockTurboTradingViewModel;
    }

    public final FlutterCrossingManager getFlutterCrossingManager() {
        int i = 2 % 2;
        FlutterCrossingManager flutterCrossingManager = this.flutterCrossingManager;
        if (flutterCrossingManager != null) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return flutterCrossingManager;
            }
            throw null;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = ToggleMessageCompanion + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 65 / 0;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0034  */
    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onCreate(android.os.Bundle r7) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity.onCreate(android.os.Bundle):void");
    }

    private static /* synthetic */ Object _CREATION(Object[] objArr) {
        StockTurboTradingActivity stockTurboTradingActivity = (StockTurboTradingActivity) objArr[0];
        Menu menu = (Menu) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(menu, "");
        stockTurboTradingActivity.getMenuInflater().inflate(R.menu.IsEnabledMessage, menu);
        if (!stockTurboTradingActivity.IsEnabledMessageCompanion().ICustomTabsCallback()) {
            int i2 = ToggleMessageCompanion + 81;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            int i3 = i2 % 2;
            menu.findItem(R.id.IsEnabledMessageCompanion).setVisible(false);
        }
        int i4 = ToggleMessageCompanion + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 21;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        int itemId = item.getItemId();
        Object obj = null;
        if (itemId == R.id.ColorUtilsCompanion) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                StockTradingFaqActivity.Companion companion = StockTradingFaqActivity.INSTANCE;
                String string = getString(R.string.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
                Intrinsics.checkNotNullExpressionValue(string, "");
                startActivity(StockTradingFaqActivity.Companion.IsEnabledMessageCompanion(this, string));
                obj.hashCode();
                throw null;
            }
            StockTradingFaqActivity.Companion companion2 = StockTradingFaqActivity.INSTANCE;
            String string2 = getString(R.string.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
            Intrinsics.checkNotNullExpressionValue(string2, "");
            startActivity(StockTradingFaqActivity.Companion.IsEnabledMessageCompanion(this, string2));
        } else if (itemId == R.id.IsEnabledMessageCompanion) {
            int i5 = ToggleMessageCompanion + 107;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            int i6 = i5 % 2;
            FlutterCrossingManager.DefaultImpls.crossToFlutter$default(getFlutterCrossingManager(), this, StocksFlutterRoutes.StocksTradingSettings.INSTANCE.IsEnabledMessageCompanion(), false, 4, null);
        } else if (itemId == 16908332) {
            int i7 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
            ToggleMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                onBackPressed();
                throw null;
            }
            onBackPressed();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            super.startActivity(intent);
            overridePendingTransition(br.com.xpinc.stock.shared.R.anim.ColorUtilsCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion);
        } else {
            super.startActivity(intent);
            overridePendingTransition(br.com.xpinc.stock.shared.R.anim.ColorUtilsCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion);
            throw null;
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            super.finish();
            overridePendingTransition(br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessage);
        } else {
            super.finish();
            overridePendingTransition(br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessage);
            throw null;
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 7;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        finish();
        if (i3 != 0) {
            int i4 = 21 / 0;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onActivityResult(int requestCode, int resultCode, Intent data) {
        int i = 2 % 2;
        Object obj = null;
        if (resultCode == -1 && requestCode == 18) {
            int i2 = ToggleMessageCompanion + 5;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            int i3 = i2 % 2;
            IsEnabledMessageCompanion().ArtificialStackFrames().setValue(Boolean.FALSE);
            BottomSheetAlertDialog bottomSheetAlertDialog = this.ColorUtils;
            if (bottomSheetAlertDialog == null) {
                int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
                ToggleMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                bottomSheetAlertDialog = null;
            }
            bottomSheetAlertDialog.dismiss();
        }
        super.onActivityResult(requestCode, resultCode, data);
        int i6 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static void b(int[] iArr, int i, byte[] bArr, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        WakelockPlusApiCompanioncodec2 wakelockPlusApiCompanioncodec2 = new WakelockPlusApiCompanioncodec2();
        char[] cArr2 = ToggleMessage;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            for (int i3 = 0; i3 < length; i3++) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i3])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(1327456273);
                    if (objColorUtils == null) {
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (37381 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 2473, 43 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), -1263731243, false, TtmlNode.TAG_P, new Class[]{Integer.TYPE});
                    }
                    cArr3[i3] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr3;
        }
        Object[] objArr3 = {Integer.valueOf(Messages_gKt)};
        Object objColorUtils2 = ICustomTabsService.ColorUtils(-753343651);
        if (objColorUtils2 == null) {
            byte b = (byte) 0;
            byte b2 = b;
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getEdgeSlop() >> 16) + 1429), 574 - Color.red(0), 30 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 682327705, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
        }
        int iIntValue = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
        if (WakelockPlusApiCompanion) {
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = bArr.length;
            char[] cArr4 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                int i4 = $10 + 119;
                $11 = i4 % 128;
                int i5 = i4 % 2;
                cArr4[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[bArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] + i] - iIntValue);
                Object[] objArr4 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(278207165);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (View.resolveSize(0, 0) + 46848), 74 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 31 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), -349796487, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
            }
            objArr[0] = new String(cArr4);
            return;
        }
        if (!WakelockPlusApi) {
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = iArr.length;
            char[] cArr5 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                cArr5[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[iArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
                wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion++;
            }
            objArr[0] = new String(cArr5);
            return;
        }
        int i6 = $10 + 105;
        $11 = i6 % 128;
        int i7 = i6 % 2;
        wakelockPlusApiCompanioncodec2.IsEnabledMessage = cArr.length;
        char[] cArr6 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
        wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
        while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
            cArr6[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[cArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
            Object[] objArr5 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
            Object objColorUtils4 = ICustomTabsService.ColorUtils(278207165);
            if (objColorUtils4 == null) {
                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 46848), 74 - (ViewConfiguration.getJumpTapTimeout() >> 16), 30 - TextUtils.getOffsetAfter("", 0), -349796487, false, "y", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils4).invoke(null, objArr5);
        }
        objArr[0] = new String(cArr6);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit FlutterError(br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity r6, br.com.xpinc.stock.widget.input.options.model.BottomSheetOption r7) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity.FlutterError(br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity, br.com.xpinc.stock.widget.input.options.model.BottomSheetOption):kotlin.Unit");
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        StockTurboTradingActivity stockTurboTradingActivity = (StockTurboTradingActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        stockTurboTradingActivity.IsEnabledMessageCompanion().ColorUtilsCompanion(stockTurboTradingActivity.IsEnabledMessageCompanion().WakelockPlusApi());
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final void ICustomTabsService_Parcel(final StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        OptionsBottomSheetDialog.Builder builder = new OptionsBottomSheetDialog.Builder(stockTurboTradingActivity);
        String string = stockTurboTradingActivity.getString(R.string.MediaBrowserCompatMediaBrowserImplApi211);
        Intrinsics.checkNotNullExpressionValue(string, "");
        builder.ColorUtils(string).IsEnabledMessageCompanion(stockTurboTradingActivity.IsEnabledMessageCompanion().WakelockPlusApiCompanioncodec2()).ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda16
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 103;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    return (Unit) StockTurboTradingActivity.IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{this.ColorUtils, (BottomSheetOption) obj}, -776370087, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 776370101);
                }
                int i4 = 27 / 0;
                return (Unit) StockTurboTradingActivity.IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{this.ColorUtils, (BottomSheetOption) obj}, -776370087, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 776370101);
            }
        }).ColorUtils(new Function0() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda17
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 77;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return (Unit) StockTurboTradingActivity.IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{this.ColorUtils}, 682804831, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -682804814);
                }
                int i4 = 76 / 0;
                return (Unit) StockTurboTradingActivity.IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{this.ColorUtils}, 682804831, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -682804814);
            }
        }).IsEnabledMessageCompanion().ColorUtils();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtilsCompanion(StockTurboTradingActivity stockTurboTradingActivity, BottomSheetOption bottomSheetOption) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        Intrinsics.checkNotNullParameter(bottomSheetOption, "");
        if (Intrinsics.areEqual(bottomSheetOption.getPrimaryTag(), "BOOKING")) {
            stockTurboTradingActivity.WakelockPlusApiCompanionExternalSyntheticLambda0();
        } else if (!(!Intrinsics.areEqual(bottomSheetOption.getPrimaryTag(), "CHARACTERISTICS"))) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            stockTurboTradingActivity.WakelockPlusApiCodec();
        }
        return Unit.INSTANCE;
    }

    private static final Unit IEngagementSignalsCallback_Parcel(StockTurboTradingActivity stockTurboTradingActivity) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
            stockTurboTradingActivity.IsEnabledMessageCompanion().IsEnabledMessage(stockTurboTradingActivity.IsEnabledMessageCompanion().WakelockPlusApi());
            unit = Unit.INSTANCE;
            int i3 = 55 / 0;
        } else {
            Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
            stockTurboTradingActivity.IsEnabledMessageCompanion().IsEnabledMessage(stockTurboTradingActivity.IsEnabledMessageCompanion().WakelockPlusApi());
            unit = Unit.INSTANCE;
        }
        int i4 = ToggleMessageCompanion + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final void IEngagementSignalsCallback(final StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        StockTurboTradingActivity stockTurboTradingActivity2 = stockTurboTradingActivity;
        OptionsBottomSheetDialog.Builder builder = new OptionsBottomSheetDialog.Builder(stockTurboTradingActivity2);
        String string = stockTurboTradingActivity.getString(R.string.MediaBrowserCompatMediaBrowserImpl);
        Intrinsics.checkNotNullExpressionValue(string, "");
        builder.ColorUtils(string).IsEnabledMessageCompanion((List) StockTurboTradingViewModel.ColorUtils(new Object[]{stockTurboTradingActivity.IsEnabledMessageCompanion(), Integer.valueOf(ContextExtensionKt.IsEnabledMessageCompanion(stockTurboTradingActivity2, android.R.attr.textColorPrimary))}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -1695955706, 1695955720, u.b.ColorUtilsCompanion())).ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda26
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 125;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StockTurboTradingActivity.IsEnabledMessageCompanion(this.IsEnabledMessage, (BottomSheetOption) obj);
                int i5 = IsEnabledMessageCompanion + 121;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }).ColorUtils(new Function0() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda27
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 19;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return (Unit) StockTurboTradingActivity.IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{this.ColorUtilsCompanion}, -1246438251, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 1246438259);
                }
                throw null;
            }
        }).IsEnabledMessageCompanion().ColorUtils();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IPostMessageServiceDefault(StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        StockTurboTradingViewModel stockTurboTradingViewModelIsEnabledMessageCompanion = stockTurboTradingActivity.IsEnabledMessageCompanion();
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding == null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding = null;
        }
        stockTurboTradingViewModelIsEnabledMessageCompanion.FlutterError(activityStockTurboTradingBinding._CREATION.ColorUtils());
        return Unit.INSTANCE;
    }

    private static final Unit IPostMessageService(final StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 21;
        ToggleMessageCompanion = i2 % 128;
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
            stockTurboTradingActivity.IsEnabledMessageCompanion();
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding2 = stockTurboTradingActivity.ColorUtilsCompanion;
            activityStockTurboTradingBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        StockTurboTradingViewModel stockTurboTradingViewModelIsEnabledMessageCompanion = stockTurboTradingActivity.IsEnabledMessageCompanion();
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding3 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 35;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            activityStockTurboTradingBinding = activityStockTurboTradingBinding3;
        }
        ColorUtils(stockTurboTradingActivity, stockTurboTradingViewModelIsEnabledMessageCompanion.IsEnabledMessage(activityStockTurboTradingBinding._CREATION.ColorUtils()), Side.BUY, false, false, new Function0() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda14
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unitColorUtilsCompanion;
                int i5 = 2 % 2;
                int i6 = FlutterError + 51;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    unitColorUtilsCompanion = StockTurboTradingActivity.ColorUtilsCompanion(this.ColorUtils);
                    int i7 = 97 / 0;
                } else {
                    unitColorUtilsCompanion = StockTurboTradingActivity.ColorUtilsCompanion(this.ColorUtils);
                }
                int i8 = FlutterError + 3;
                IsEnabledMessage = i8 % 128;
                if (i8 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }, 12);
        return Unit.INSTANCE;
    }

    private static final void IEngagementSignalsCallbackStubProxy(final StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 59;
        ToggleMessageCompanion = i2 % 128;
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
            IsEnabledMessage(LayoutQuickAccessSkeletonBinding.FlutterError(), new Object[]{stockTurboTradingActivity}, -881921027, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 881921045);
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding2 = stockTurboTradingActivity.ColorUtilsCompanion;
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        IsEnabledMessage(LayoutQuickAccessSkeletonBinding.FlutterError(), new Object[]{stockTurboTradingActivity}, -881921027, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 881921045);
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding3 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding3 == null) {
            int i3 = ToggleMessageCompanion + 89;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding3 = null;
        }
        activityStockTurboTradingBinding3.ColorUtils.setButtonEnabled(false);
        if (stockTurboTradingActivity.IsEnabledMessageCompanion().WakelockPlusApiCompanionExternalSyntheticLambda0()) {
            StockTurboTradingViewModel stockTurboTradingViewModelIsEnabledMessageCompanion = stockTurboTradingActivity.IsEnabledMessageCompanion();
            String string = stockTurboTradingActivity.getString(R.string.ICustomTabsCallbackStubProxy);
            Intrinsics.checkNotNullExpressionValue(string, "");
            stockTurboTradingViewModelIsEnabledMessageCompanion.FlutterError(string);
            ActivityExtensionsKt.ColorUtilsCompanion(stockTurboTradingActivity, 810L, new Function0() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda25
                private static int FlutterError = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessage + 7;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                    Unit unitWakelockPlusApiCompanion = StockTurboTradingActivity.WakelockPlusApiCompanion(this.IsEnabledMessageCompanion);
                    int i8 = IsEnabledMessage + 57;
                    FlutterError = i8 % 128;
                    int i9 = i8 % 2;
                    return unitWakelockPlusApiCompanion;
                }
            });
            return;
        }
        StockTurboTradingViewModel stockTurboTradingViewModelIsEnabledMessageCompanion2 = stockTurboTradingActivity.IsEnabledMessageCompanion();
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding4 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding4 == null) {
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 39;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i6 != 0) {
                throw null;
            }
        } else {
            activityStockTurboTradingBinding = activityStockTurboTradingBinding4;
        }
        stockTurboTradingViewModelIsEnabledMessageCompanion2.FlutterError(activityStockTurboTradingBinding._CREATION.ColorUtils());
    }

    private static final Unit _CREATION(StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
            stockTurboTradingActivity.IsEnabledMessageCompanion();
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding2 = stockTurboTradingActivity.ColorUtilsCompanion;
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        StockTurboTradingViewModel stockTurboTradingViewModelIsEnabledMessageCompanion = stockTurboTradingActivity.IsEnabledMessageCompanion();
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding3 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding3 == null) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 41;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockTurboTradingBinding.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityStockTurboTradingBinding = activityStockTurboTradingBinding3;
        }
        stockTurboTradingViewModelIsEnabledMessageCompanion.ColorUtilsCompanion(activityStockTurboTradingBinding._CREATION.ColorUtils());
        return Unit.INSTANCE;
    }

    private static final Unit CoroutineDebuggingKt(final StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
        ToggleMessageCompanion = i2 % 128;
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
            stockTurboTradingActivity.IsEnabledMessageCompanion();
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding2 = stockTurboTradingActivity.ColorUtilsCompanion;
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        StockTurboTradingViewModel stockTurboTradingViewModelIsEnabledMessageCompanion = stockTurboTradingActivity.IsEnabledMessageCompanion();
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding3 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityStockTurboTradingBinding = activityStockTurboTradingBinding3;
        }
        ColorUtils(stockTurboTradingActivity, stockTurboTradingViewModelIsEnabledMessageCompanion.IsEnabledMessageCompanion(activityStockTurboTradingBinding._CREATION.ColorUtils()), Side.SELL, false, false, new Function0() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = FlutterError + 77;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
                Unit unit = (Unit) StockTurboTradingActivity.IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{this.IsEnabledMessage}, 1034414970, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -1034414963);
                int i5 = FlutterError + 103;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        }, 12);
        Unit unit = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessageCompanion(java.lang.Object[] r13) {
        /*
            r0 = 0
            r13 = r13[r0]
            br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity r13 = (br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity) r13
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r2 = r2 + 69
            int r3 = r2 % 128
            br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity.ToggleMessageCompanion = r3
            int r2 = r2 % r1
            r3 = 1
            r4 = 0
            java.lang.String r5 = ""
            if (r2 == 0) goto L3f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r5)
            java.lang.Object[] r7 = new java.lang.Object[r3]
            r7[r0] = r13
            int r9 = okhttp3.internal.ws.WebSocketReader.ColorUtils()
            int r6 = br.com.xpinc.global.quickaccess.databinding.LayoutQuickAccessSkeletonBinding.FlutterError()
            int r10 = okhttp3.internal.ws.WebSocketReader.ColorUtils()
            int r11 = okhttp3.internal.ws.WebSocketReader.ColorUtils()
            r12 = 881921045(0x34910c15, float:2.7017145E-7)
            r8 = -881921027(0xffffffffcb6ef3fd, float:-1.5660029E7)
            IsEnabledMessage(r6, r7, r8, r9, r10, r11, r12)
            br.com.xpinc.stock.trading.databinding.ActivityStockTurboTradingBinding r2 = r13.ColorUtilsCompanion
            r3 = 19
            int r3 = r3 / r0
            if (r2 != 0) goto L67
            goto L63
        L3f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r5)
            java.lang.Object[] r7 = new java.lang.Object[r3]
            r7[r0] = r13
            int r9 = okhttp3.internal.ws.WebSocketReader.ColorUtils()
            int r6 = br.com.xpinc.global.quickaccess.databinding.LayoutQuickAccessSkeletonBinding.FlutterError()
            int r10 = okhttp3.internal.ws.WebSocketReader.ColorUtils()
            int r11 = okhttp3.internal.ws.WebSocketReader.ColorUtils()
            r12 = 881921045(0x34910c15, float:2.7017145E-7)
            r8 = -881921027(0xffffffffcb6ef3fd, float:-1.5660029E7)
            IsEnabledMessage(r6, r7, r8, r9, r10, r11, r12)
            br.com.xpinc.stock.trading.databinding.ActivityStockTurboTradingBinding r2 = r13.ColorUtilsCompanion
            if (r2 != 0) goto L67
        L63:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r2 = r4
        L67:
            br.com.xpinc.stock.widget.xpviewcomponents.XPTwoTextButtonView r2 = r2.CoroutineDebuggingKt
            r2.setButtonEnabled(r0)
            br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel r0 = r13.IsEnabledMessageCompanion()
            boolean r0 = r0.WakelockPlusApiCompanionExternalSyntheticLambda0()
            if (r0 == 0) goto L94
            br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel r0 = r13.IsEnabledMessageCompanion()
            int r1 = br.com.xpinc.stock.trading.R.string.AudioAttributesImplApi21Parcelizer
            java.lang.String r1 = r13.getString(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            r0.FlutterError(r1)
            r0 = r13
            android.app.Activity r0 = (android.app.Activity) r0
            br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda13 r1 = new br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda13
            r1.<init>()
            r2 = 810(0x32a, double:4.0E-321)
            br.com.xpinc.stock.commons.extensions.ActivityExtensionsKt.ColorUtilsCompanion(r0, r2, r1)
            return r4
        L94:
            br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel r0 = r13.IsEnabledMessageCompanion()
            br.com.xpinc.stock.trading.databinding.ActivityStockTurboTradingBinding r13 = r13.ColorUtilsCompanion
            if (r13 != 0) goto Lb6
            int r13 = br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity.ToggleMessageCompanion
            int r13 = r13 + 43
            int r2 = r13 % 128
            br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r13 = r13 % r1
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            int r13 = br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity.ToggleMessageCompanion
            int r13 = r13 + 71
            int r2 = r13 % 128
            br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r13 = r13 % r1
            if (r13 != 0) goto Lb5
            int r1 = r1 % 4
        Lb5:
            r13 = r4
        Lb6:
            br.com.xpinc.stock.widget.xpviewcomponents.XPStepper r13 = r13._CREATION
            double r1 = r13.ColorUtils()
            r0.ColorUtilsCompanion(r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity.IsEnabledMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    private static final Unit ICustomTabsCallbackStub(StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        stockTurboTradingActivity.IsEnabledMessageCompanion()._BOUNDARY();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 30 / 0;
        }
        return unit;
    }

    private static final Unit ICustomTabsServiceDefault(final StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        ColorUtils(stockTurboTradingActivity, stockTurboTradingActivity.IsEnabledMessageCompanion().IsEnabledMessageCompanion(), Side.BUY, false, true, new Function0() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda19
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 63;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockTurboTradingActivity stockTurboTradingActivity2 = this.ColorUtils;
                if (i4 == 0) {
                    return StockTurboTradingActivity.ToggleMessage(stockTurboTradingActivity2);
                }
                StockTurboTradingActivity.ToggleMessage(stockTurboTradingActivity2);
                throw null;
            }
        }, 4);
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessageCompanion + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final void ICustomTabsCallback_Parcel(final StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
            IsEnabledMessage(LayoutQuickAccessSkeletonBinding.FlutterError(), new Object[]{stockTurboTradingActivity}, -881921027, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 881921045);
            stockTurboTradingActivity.IsEnabledMessageCompanion().WakelockPlusApiCompanionExternalSyntheticLambda0();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        IsEnabledMessage(LayoutQuickAccessSkeletonBinding.FlutterError(), new Object[]{stockTurboTradingActivity}, -881921027, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 881921045);
        if (!stockTurboTradingActivity.IsEnabledMessageCompanion().WakelockPlusApiCompanionExternalSyntheticLambda0()) {
            stockTurboTradingActivity.IsEnabledMessageCompanion()._BOUNDARY();
            int i3 = ToggleMessageCompanion + 115;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        StockTurboTradingViewModel stockTurboTradingViewModelIsEnabledMessageCompanion = stockTurboTradingActivity.IsEnabledMessageCompanion();
        String string = stockTurboTradingActivity.getString(R.string.MediaBrowserCompatMediaBrowserImplApi215);
        Intrinsics.checkNotNullExpressionValue(string, "");
        stockTurboTradingViewModelIsEnabledMessageCompanion.FlutterError(string);
        ActivityExtensionsKt.ColorUtilsCompanion(stockTurboTradingActivity, 810L, new Function0() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda33
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unitWakelockPlusApiCompanioncodec2;
                int i5 = 2 % 2;
                int i6 = FlutterError + 107;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    unitWakelockPlusApiCompanioncodec2 = StockTurboTradingActivity.WakelockPlusApiCompanioncodec2(this.ColorUtilsCompanion);
                    int i7 = 75 / 0;
                } else {
                    unitWakelockPlusApiCompanioncodec2 = StockTurboTradingActivity.WakelockPlusApiCompanioncodec2(this.ColorUtilsCompanion);
                }
                int i8 = IsEnabledMessageCompanion + 61;
                FlutterError = i8 % 128;
                if (i8 % 2 != 0) {
                    return unitWakelockPlusApiCompanioncodec2;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i5 = ToggleMessageCompanion + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit ICustomTabsServiceStub(StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
            stockTurboTradingActivity.IsEnabledMessageCompanion().ColorUtils();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        stockTurboTradingActivity.IsEnabledMessageCompanion().ColorUtils();
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ICustomTabsCallbackStubProxy(final StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        ColorUtils(stockTurboTradingActivity, stockTurboTradingActivity.IsEnabledMessageCompanion().IsEnabledMessage(), Side.BUY, true, false, new Function0() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda12
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 91;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    StockTurboTradingActivity.WakelockPlusApiCodec(this.IsEnabledMessageCompanion);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Unit unitWakelockPlusApiCodec = StockTurboTradingActivity.WakelockPlusApiCodec(this.IsEnabledMessageCompanion);
                int i4 = ColorUtils + 101;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unitWakelockPlusApiCodec;
            }
        }, 8);
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        final StockTurboTradingActivity stockTurboTradingActivity = (StockTurboTradingActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        IsEnabledMessage(LayoutQuickAccessSkeletonBinding.FlutterError(), new Object[]{stockTurboTradingActivity}, -881921027, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 881921045);
        if (!stockTurboTradingActivity.IsEnabledMessageCompanion().WakelockPlusApiCompanionExternalSyntheticLambda0()) {
            stockTurboTradingActivity.IsEnabledMessageCompanion().ColorUtils();
            return null;
        }
        StockTurboTradingViewModel stockTurboTradingViewModelIsEnabledMessageCompanion = stockTurboTradingActivity.IsEnabledMessageCompanion();
        String string = stockTurboTradingActivity.getString(R.string.MediaBrowserCompatItemReceiver);
        Intrinsics.checkNotNullExpressionValue(string, "");
        stockTurboTradingViewModelIsEnabledMessageCompanion.FlutterError(string);
        ActivityExtensionsKt.ColorUtilsCompanion(stockTurboTradingActivity, 810L, new Function0() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda5
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = 2 % 2;
                int i5 = FlutterError + 61;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                Unit unitColorUtils = StockTurboTradingActivity.ColorUtils(this.IsEnabledMessage);
                int i7 = FlutterError + 73;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    return unitColorUtils;
                }
                throw null;
            }
        });
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 17;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 21;
        ToggleMessageCompanion = i2 % 128;
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding2 = this.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding2 = null;
        }
        activityStockTurboTradingBinding2.ICustomTabsCallbackDefault.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda11
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 87;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                StockTurboTradingActivity.ToggleMessage(this.ColorUtils, view);
                if (i5 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding3 = this.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding3 = null;
        }
        activityStockTurboTradingBinding3.WakelockPlusApiCompanionExternalSyntheticLambda0.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda22
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 41;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                StockTurboTradingActivity.WakelockPlusApi(this.ColorUtilsCompanion, view);
                int i6 = ColorUtils + 63;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding4 = this.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding4 == null) {
            int i3 = ToggleMessageCompanion + 27;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding4 = null;
        }
        activityStockTurboTradingBinding4.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda28
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 111;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                StockTurboTradingActivity.ToggleMessageCompanion(this.FlutterError, view);
                int i8 = ColorUtils + 53;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
            }
        });
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding5 = this.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding5 = null;
        }
        activityStockTurboTradingBinding5.CoroutineDebuggingKt.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda29
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 119;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                StockTurboTradingActivity.FlutterError(this.FlutterError, view);
                if (i7 != 0) {
                    throw null;
                }
            }
        });
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding6 = this.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i5 = ToggleMessageCompanion + 53;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            int i6 = i5 % 2;
            activityStockTurboTradingBinding6 = null;
        }
        activityStockTurboTradingBinding6.ICustomTabsCallback.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda30
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = 2 % 2;
                int i8 = ColorUtils + 9;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                StockTurboTradingActivity.ColorUtilsCompanion(this.ColorUtilsCompanion, view);
                int i10 = FlutterError + 31;
                ColorUtils = i10 % 128;
                int i11 = i10 % 2;
            }
        });
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding7 = this.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding7 == null) {
            int i7 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
            ToggleMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding7 = null;
        }
        activityStockTurboTradingBinding7.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda31
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i9 = 2 % 2;
                int i10 = IsEnabledMessage + 125;
                FlutterError = i10 % 128;
                int i11 = i10 % 2;
                StockTurboTradingActivity.ColorUtils(this.ColorUtils, view);
                int i12 = IsEnabledMessage + 89;
                FlutterError = i12 % 128;
                if (i12 % 2 == 0) {
                    throw null;
                }
            }
        });
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding8 = this.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding8 = null;
        }
        activityStockTurboTradingBinding8.ICustomTabsService.setUnlockListener((XpUnlockAction) IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{this}, -1320242280, LayoutQuickAccessSkeletonBinding.FlutterError(), LayoutQuickAccessSkeletonBinding.FlutterError(), LayoutQuickAccessSkeletonBinding.FlutterError(), 1320242291));
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding9 = this.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding9 == null) {
            int i9 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
            ToggleMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i10 != 0) {
                activityStockTurboTradingBinding.hashCode();
                throw null;
            }
        } else {
            activityStockTurboTradingBinding = activityStockTurboTradingBinding9;
        }
        activityStockTurboTradingBinding.WakelockPlusApiCodec.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda32
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = 2 % 2;
                int i12 = FlutterError + 109;
                ColorUtils = i12 % 128;
                if (i12 % 2 != 0) {
                    StockTurboTradingActivity.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, view);
                    int i13 = 64 / 0;
                } else {
                    StockTurboTradingActivity.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, view);
                }
                int i14 = FlutterError + 33;
                ColorUtils = i14 % 128;
                int i15 = i14 % 2;
            }
        });
    }

    private static final void IEngagementSignalsCallbackDefault(StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        FlutterCrossingManager.DefaultImpls.crossToFlutter$default(stockTurboTradingActivity.getFlutterCrossingManager(), stockTurboTradingActivity, StocksFlutterRoutes.StocksXPuzzleBuilder.INSTANCE.ColorUtilsCompanion((String) IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity, Side.BUY}, -1543827738, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 1543827743)), false, 4, null);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 43;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 29 / 0;
        }
    }

    private static /* synthetic */ Object ICustomTabsCallback(Object[] objArr) {
        final StockTurboTradingActivity stockTurboTradingActivity = (StockTurboTradingActivity) objArr[0];
        StockTurboTradingState stockTurboTradingState = (StockTurboTradingState) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
            Intrinsics.areEqual(stockTurboTradingState, StockTurboTradingState.Loading.INSTANCE);
            activityStockTurboTradingBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        if (Intrinsics.areEqual(stockTurboTradingState, StockTurboTradingState.Loading.INSTANCE)) {
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding2 = stockTurboTradingActivity.ColorUtilsCompanion;
            if (activityStockTurboTradingBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockTurboTradingBinding2 = null;
            }
            LinearLayout linearLayout = activityStockTurboTradingBinding2.ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "");
            ExtentionsKt.FlutterError(linearLayout);
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding3 = stockTurboTradingActivity.ColorUtilsCompanion;
            if (activityStockTurboTradingBinding3 == null) {
                int i3 = ToggleMessageCompanion + 69;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockTurboTradingBinding3 = null;
            }
            ConstraintLayout constraintLayout = activityStockTurboTradingBinding3.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
            ExtentionsKt.FlutterError(constraintLayout);
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding4 = stockTurboTradingActivity.ColorUtilsCompanion;
            if (activityStockTurboTradingBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockTurboTradingBinding4 = null;
            }
            ConstraintLayout constraintLayout2 = activityStockTurboTradingBinding4.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNullExpressionValue(constraintLayout2, "");
            ExtentionsKt.FlutterError(constraintLayout2);
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding5 = stockTurboTradingActivity.ColorUtilsCompanion;
            if (activityStockTurboTradingBinding5 == null) {
                int i5 = ToggleMessageCompanion + 47;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
                if (i5 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    activityStockTurboTradingBinding.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockTurboTradingBinding5 = null;
            }
            FrameLayout frameLayout = activityStockTurboTradingBinding5.Messages_gKt;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            ExtentionsKt.FlutterError(frameLayout);
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding6 = stockTurboTradingActivity.ColorUtilsCompanion;
            if (activityStockTurboTradingBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i6 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
                ToggleMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                activityStockTurboTradingBinding6 = null;
            }
            ConstraintLayout constraintLayout3 = activityStockTurboTradingBinding6.ICustomTabsCallbackStubProxy;
            Intrinsics.checkNotNullExpressionValue(constraintLayout3, "");
            ExtentionsKt.FlutterError(constraintLayout3);
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding7 = stockTurboTradingActivity.ColorUtilsCompanion;
            if (activityStockTurboTradingBinding7 == null) {
                int i8 = ToggleMessageCompanion + 57;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i8 % 128;
                int i9 = i8 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityStockTurboTradingBinding = activityStockTurboTradingBinding7;
            }
            activityStockTurboTradingBinding.WakelockPlusApiCompanioncodec2.ColorUtils();
        } else if (stockTurboTradingState instanceof StockTurboTradingState.Success) {
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding8 = stockTurboTradingActivity.ColorUtilsCompanion;
            if (activityStockTurboTradingBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockTurboTradingBinding8 = null;
            }
            ConstraintLayout constraintLayout4 = activityStockTurboTradingBinding8.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(constraintLayout4, "");
            ExtentionsKt.FlutterError(constraintLayout4);
            IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity}, -584613322, LayoutQuickAccessSkeletonBinding.FlutterError(), LayoutQuickAccessSkeletonBinding.FlutterError(), LayoutQuickAccessSkeletonBinding.FlutterError(), 584613337);
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding9 = stockTurboTradingActivity.ColorUtilsCompanion;
            if (activityStockTurboTradingBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityStockTurboTradingBinding = activityStockTurboTradingBinding9;
            }
            activityStockTurboTradingBinding.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion();
            ActivityExtensionsKt.ColorUtilsCompanion(stockTurboTradingActivity, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, new Function0() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda20
                private static int ColorUtils = 0;
                private static int ColorUtilsCompanion = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i10 = 2 % 2;
                    int i11 = ColorUtilsCompanion + 25;
                    ColorUtils = i11 % 128;
                    int i12 = i11 % 2;
                    Unit unitWakelockPlusApiCompanionExternalSyntheticLambda1 = StockTurboTradingActivity.WakelockPlusApiCompanionExternalSyntheticLambda1(this.FlutterError);
                    int i13 = ColorUtilsCompanion + 111;
                    ColorUtils = i13 % 128;
                    if (i13 % 2 != 0) {
                        int i14 = 65 / 0;
                    }
                    return unitWakelockPlusApiCompanionExternalSyntheticLambda1;
                }
            });
        } else if (stockTurboTradingState instanceof StockTurboTradingState.Error) {
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding10 = stockTurboTradingActivity.ColorUtilsCompanion;
            if (activityStockTurboTradingBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockTurboTradingBinding10 = null;
            }
            LinearLayout linearLayout2 = activityStockTurboTradingBinding10.ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(linearLayout2, "");
            ExtentionsKt.FlutterError(linearLayout2);
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding11 = stockTurboTradingActivity.ColorUtilsCompanion;
            if (activityStockTurboTradingBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockTurboTradingBinding11 = null;
            }
            ConstraintLayout constraintLayout5 = activityStockTurboTradingBinding11.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNullExpressionValue(constraintLayout5, "");
            ExtentionsKt.FlutterError(constraintLayout5);
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding12 = stockTurboTradingActivity.ColorUtilsCompanion;
            if (activityStockTurboTradingBinding12 == null) {
                int i10 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
                ToggleMessageCompanion = i10 % 128;
                if (i10 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    activityStockTurboTradingBinding.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockTurboTradingBinding12 = null;
            }
            FrameLayout frameLayout2 = activityStockTurboTradingBinding12.Messages_gKt;
            Intrinsics.checkNotNullExpressionValue(frameLayout2, "");
            ExtentionsKt.FlutterError(frameLayout2);
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding13 = stockTurboTradingActivity.ColorUtilsCompanion;
            if (activityStockTurboTradingBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockTurboTradingBinding13 = null;
            }
            ConstraintLayout constraintLayout6 = activityStockTurboTradingBinding13.ICustomTabsCallbackStubProxy;
            Intrinsics.checkNotNullExpressionValue(constraintLayout6, "");
            ExtentionsKt.FlutterError(constraintLayout6);
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding14 = stockTurboTradingActivity.ColorUtilsCompanion;
            if (activityStockTurboTradingBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockTurboTradingBinding14 = null;
            }
            ConstraintLayout constraintLayout7 = activityStockTurboTradingBinding14.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(constraintLayout7, "");
            br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{constraintLayout7}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding15 = stockTurboTradingActivity.ColorUtilsCompanion;
            if (activityStockTurboTradingBinding15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockTurboTradingBinding15 = null;
            }
            activityStockTurboTradingBinding15.WakelockPlusApiCompanion.setFeedbackMessageIconAction(new Function0() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda21
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i11 = 2 % 2;
                    int i12 = FlutterError + 1;
                    ColorUtils = i12 % 128;
                    int i13 = i12 % 2;
                    Unit unitIsEnabledMessageCompanion = StockTurboTradingActivity.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
                    int i14 = ColorUtils + 21;
                    FlutterError = i14 % 128;
                    if (i14 % 2 == 0) {
                        int i15 = 97 / 0;
                    }
                    return unitIsEnabledMessageCompanion;
                }
            });
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding16 = stockTurboTradingActivity.ColorUtilsCompanion;
            if (activityStockTurboTradingBinding16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockTurboTradingBinding16 = null;
            }
            activityStockTurboTradingBinding16.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda23
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i11 = 2 % 2;
                    int i12 = IsEnabledMessageCompanion + 51;
                    IsEnabledMessage = i12 % 128;
                    if (i12 % 2 != 0) {
                        StockTurboTradingActivity.IsEnabledMessage(this.ColorUtilsCompanion, view);
                        int i13 = 76 / 0;
                    } else {
                        StockTurboTradingActivity.IsEnabledMessage(this.ColorUtilsCompanion, view);
                    }
                    int i14 = IsEnabledMessage + 95;
                    IsEnabledMessageCompanion = i14 % 128;
                    if (i14 % 2 == 0) {
                        int i15 = 90 / 0;
                    }
                }
            });
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding17 = stockTurboTradingActivity.ColorUtilsCompanion;
            if (activityStockTurboTradingBinding17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityStockTurboTradingBinding = activityStockTurboTradingBinding17;
            }
            activityStockTurboTradingBinding.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion();
        } else {
            if (!(stockTurboTradingState instanceof StockTurboTradingState.ShowWarningInfos)) {
                throw new NoWhenBranchMatchedException();
            }
            if (((StockTurboTradingState.ShowWarningInfos) stockTurboTradingState).ColorUtils()) {
                String string = stockTurboTradingActivity.getString(R.string.ArtificialStackFrames);
                Intrinsics.checkNotNullExpressionValue(string, "");
                String string2 = stockTurboTradingActivity.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda0);
                Intrinsics.checkNotNullExpressionValue(string2, "");
                stockTurboTradingActivity.IsEnabledMessage(string, string2, new Function0() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda24
                    private static int ColorUtilsCompanion = 1;
                    private static int IsEnabledMessageCompanion;

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i11 = 2 % 2;
                        int i12 = ColorUtilsCompanion + 19;
                        IsEnabledMessageCompanion = i12 % 128;
                        int i13 = i12 % 2;
                        Unit unit = (Unit) StockTurboTradingActivity.IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{this.IsEnabledMessage}, -396304797, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 396304799);
                        int i14 = ColorUtilsCompanion + 3;
                        IsEnabledMessageCompanion = i14 % 128;
                        int i15 = i14 % 2;
                        return unit;
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit IEngagementSignalsCallbackStub(StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding = stockTurboTradingActivity.ColorUtilsCompanion;
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding2 = null;
        if (activityStockTurboTradingBinding == null) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 19 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            activityStockTurboTradingBinding = null;
        }
        LinearLayout linearLayout = activityStockTurboTradingBinding.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{linearLayout}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding3 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding3 == null) {
            int i4 = ToggleMessageCompanion + 107;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding3 = null;
        }
        ConstraintLayout constraintLayout = activityStockTurboTradingBinding3.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{constraintLayout}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding4 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding4 = null;
        }
        FrameLayout frameLayout = activityStockTurboTradingBinding4.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{frameLayout}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding5 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding5 == null) {
            int i6 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
            ToggleMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i7 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
            ToggleMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        } else {
            activityStockTurboTradingBinding2 = activityStockTurboTradingBinding5;
        }
        ConstraintLayout constraintLayout2 = activityStockTurboTradingBinding2.ICustomTabsCallbackStubProxy;
        Intrinsics.checkNotNullExpressionValue(constraintLayout2, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{constraintLayout2}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        Unit unit = Unit.INSTANCE;
        int i9 = ToggleMessageCompanion + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i9 % 128;
        int i10 = i9 % 2;
        return unit;
    }

    private static final Unit IPostMessageService_Parcel(StockTurboTradingActivity stockTurboTradingActivity) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
            stockTurboTradingActivity.IsEnabledMessageCompanion().ICustomTabsService();
            unit = Unit.INSTANCE;
            int i3 = 89 / 0;
        } else {
            Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
            stockTurboTradingActivity.IsEnabledMessageCompanion().ICustomTabsService();
            unit = Unit.INSTANCE;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 103;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final void IPostMessageServiceStub(StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
            stockTurboTradingActivity.IsEnabledMessageCompanion().ICustomTabsService();
            int i3 = 81 / 0;
        } else {
            Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
            stockTurboTradingActivity.IsEnabledMessageCompanion().ICustomTabsService();
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 35;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ICustomTabsServiceDefault(Object[] objArr) {
        StockTurboTradingActivity stockTurboTradingActivity = (StockTurboTradingActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
            stockTurboTradingActivity.FlutterError();
            stockTurboTradingActivity.Messages_gKt();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        stockTurboTradingActivity.FlutterError();
        stockTurboTradingActivity.Messages_gKt();
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        StockTurboTradingActivity stockTurboTradingActivity = (StockTurboTradingActivity) objArr[0];
        BookingTopPriceBuySell bookingTopPriceBuySell = (BookingTopPriceBuySell) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 111;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding = stockTurboTradingActivity.ColorUtilsCompanion;
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding2 = null;
        if (activityStockTurboTradingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding = null;
        }
        activityStockTurboTradingBinding.ColorUtils.setButtonTextTop(bookingTopPriceBuySell.getSellPrice());
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding3 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding3 == null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockTurboTradingBinding2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding3 = null;
        }
        activityStockTurboTradingBinding3.CoroutineDebuggingKt.setButtonTextTop(bookingTopPriceBuySell.getBuyPrice());
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding4 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding4 == null) {
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 101;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding4 = null;
        }
        activityStockTurboTradingBinding4.ColorUtils.setEnabled(!Intrinsics.areEqual(bookingTopPriceBuySell.getSellPrice(), Global.HYPHEN));
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding5 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding5 == null) {
            int i7 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
            ToggleMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i8 = 47 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
        } else {
            activityStockTurboTradingBinding2 = activityStockTurboTradingBinding5;
        }
        activityStockTurboTradingBinding2.CoroutineDebuggingKt.setEnabled(!Intrinsics.areEqual(bookingTopPriceBuySell.getBuyPrice(), Global.HYPHEN));
        return Unit.INSTANCE;
    }

    private static final Unit IsEnabledMessage(final StockTurboTradingActivity stockTurboTradingActivity, final StockTurboTradingSendOrderState stockTurboTradingSendOrderState) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        if (!(!(stockTurboTradingSendOrderState instanceof StockTurboTradingSendOrderState.Loading))) {
            IsEnabledMessage(LayoutQuickAccessSkeletonBinding.FlutterError(), new Object[]{stockTurboTradingActivity}, -881921027, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 881921045);
            int i4 = ToggleMessageCompanion + 39;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
        } else if (stockTurboTradingSendOrderState instanceof StockTurboTradingSendOrderState.Success) {
            FeedbackToastView.Companion companion = FeedbackToastView.INSTANCE;
            StockTurboTradingSendOrderState.Success success = (StockTurboTradingSendOrderState.Success) stockTurboTradingSendOrderState;
            FeedbackToastView.Companion.ColorUtils(stockTurboTradingActivity, null, success.ColorUtilsCompanion(), success.ColorUtils(), success.FlutterError(), TypeFeedbackToast.FlutterError, new Function0() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda15
                private static int FlutterError = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i6 = 2 % 2;
                    int i7 = FlutterError + 73;
                    IsEnabledMessage = i7 % 128;
                    int i8 = i7 % 2;
                    Unit unit = (Unit) StockTurboTradingActivity.IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{this.IsEnabledMessageCompanion, stockTurboTradingSendOrderState}, 1357166189, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -1357166173);
                    int i9 = FlutterError + 61;
                    IsEnabledMessage = i9 % 128;
                    int i10 = i9 % 2;
                    return unit;
                }
            }, FeedbackToastGravity.ColorUtilsCompanion, false, 514).show();
            stockTurboTradingActivity.ColorUtilsCompanion();
        } else {
            if (!(stockTurboTradingSendOrderState instanceof StockTurboTradingSendOrderState.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            int i6 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            stockTurboTradingActivity.ColorUtilsCompanion();
            FeedbackToastView.Companion companion2 = FeedbackToastView.INSTANCE;
            StockTurboTradingSendOrderState.Error error = (StockTurboTradingSendOrderState.Error) stockTurboTradingSendOrderState;
            FeedbackToastView.Companion.ColorUtils(stockTurboTradingActivity, null, error.IsEnabledMessage(), error.FlutterError(), null, TypeFeedbackToast.ColorUtils, null, FeedbackToastGravity.ColorUtilsCompanion, false, 594).show();
        }
        return Unit.INSTANCE;
    }

    private static final Unit ColorUtils(StockTurboTradingActivity stockTurboTradingActivity, StockTurboTradingSendOrderState stockTurboTradingSendOrderState) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
            StockTurboTradingSendOrderState.Success success = (StockTurboTradingSendOrderState.Success) stockTurboTradingSendOrderState;
            stockTurboTradingActivity.ColorUtilsCompanion(success.FlutterError(), success.ColorUtilsCompanion());
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        StockTurboTradingSendOrderState.Success success2 = (StockTurboTradingSendOrderState.Success) stockTurboTradingSendOrderState;
        stockTurboTradingActivity.ColorUtilsCompanion(success2.FlutterError(), success2.ColorUtilsCompanion());
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final Unit IPostMessageServiceStubProxy(StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
            stockTurboTradingActivity.ICustomTabsCallbackDefault();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        stockTurboTradingActivity.ICustomTabsCallbackDefault();
        int i3 = 96 / 0;
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        final StockTurboTradingActivity stockTurboTradingActivity = (StockTurboTradingActivity) objArr[0];
        Boolean bool = (Boolean) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        if (bool.booleanValue()) {
            ColorUtils(stockTurboTradingActivity, stockTurboTradingActivity.IsEnabledMessageCompanion().ToggleMessage(), null, false, false, new Function0() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda4
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 47;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unitWakelockPlusApiCompanionExternalSyntheticLambda0 = StockTurboTradingActivity.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessage);
                    if (i6 == 0) {
                        int i7 = 51 / 0;
                    }
                    return unitWakelockPlusApiCompanionExternalSyntheticLambda0;
                }
            }, 14);
            int i4 = ToggleMessageCompanion + 39;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
        }
        return Unit.INSTANCE;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        StockTurboTradingActivity stockTurboTradingActivity = this;
        IsEnabledMessageCompanion().WakelockPlusApiCodec().observe(stockTurboTradingActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 37;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StockTurboTradingActivity stockTurboTradingActivity2 = this.IsEnabledMessage;
                StockTurboTradingState stockTurboTradingState = (StockTurboTradingState) obj;
                if (i4 == 0) {
                    return StockTurboTradingActivity.FlutterError(stockTurboTradingActivity2, stockTurboTradingState);
                }
                StockTurboTradingActivity.FlutterError(stockTurboTradingActivity2, stockTurboTradingState);
                throw null;
            }
        }));
        IsEnabledMessageCompanion().ColorUtilsCompanion().observe(stockTurboTradingActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 9;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StockTurboTradingActivity.ColorUtils(this.ColorUtils, (BookingTopPriceBuySell) obj);
                int i5 = ColorUtilsCompanion + 97;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        }));
        IsEnabledMessageCompanion().WakelockPlusApiCompanion().observe(stockTurboTradingActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 15;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockTurboTradingActivity stockTurboTradingActivity2 = this.IsEnabledMessageCompanion;
                StockTurboTradingSendOrderState stockTurboTradingSendOrderState = (StockTurboTradingSendOrderState) obj;
                if (i4 != 0) {
                    return StockTurboTradingActivity.ColorUtilsCompanion(stockTurboTradingActivity2, stockTurboTradingSendOrderState);
                }
                Unit unitColorUtilsCompanion = StockTurboTradingActivity.ColorUtilsCompanion(stockTurboTradingActivity2, stockTurboTradingSendOrderState);
                int i5 = 94 / 0;
                return unitColorUtilsCompanion;
            }
        }));
        IsEnabledMessageCompanion().ArtificialStackFrames().observe(stockTurboTradingActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitColorUtilsCompanion;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 23;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    unitColorUtilsCompanion = StockTurboTradingActivity.ColorUtilsCompanion(this.ColorUtilsCompanion, (Boolean) obj);
                    int i4 = 95 / 0;
                } else {
                    unitColorUtilsCompanion = StockTurboTradingActivity.ColorUtilsCompanion(this.ColorUtilsCompanion, (Boolean) obj);
                }
                int i5 = IsEnabledMessage + 49;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 45 / 0;
                }
                return unitColorUtilsCompanion;
            }
        }));
        IsEnabledMessageCompanion().WakelockPlusApiCompanionExternalSyntheticLambda1().observe(stockTurboTradingActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda10
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitColorUtils;
                int i2 = 2 % 2;
                int i3 = FlutterError + 83;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    unitColorUtils = StockTurboTradingActivity.ColorUtils(this.ColorUtilsCompanion, (StockTurboTradingConnectionState) obj);
                    int i4 = 80 / 0;
                } else {
                    unitColorUtils = StockTurboTradingActivity.ColorUtils(this.ColorUtilsCompanion, (StockTurboTradingConnectionState) obj);
                }
                int i5 = FlutterError + 51;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        }));
        int i2 = ToggleMessageCompanion + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(StockTurboTradingActivity stockTurboTradingActivity, StockTurboTradingConnectionState stockTurboTradingConnectionState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        Object obj = null;
        if (stockTurboTradingConnectionState instanceof StockTurboTradingConnectionState.Connecting) {
            String string = stockTurboTradingActivity.getString(R.string.ColorUtils);
            Intrinsics.checkNotNullExpressionValue(string, "");
            IsEnabledMessage(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1488429550, new Object[]{stockTurboTradingActivity, string}, -1353775370, LayoutQuickAccessSkeletonBinding.FlutterError(), LayoutQuickAccessSkeletonBinding.FlutterError(), WebSocketReader.ColorUtils(), 1353775371);
        } else if (stockTurboTradingConnectionState instanceof StockTurboTradingConnectionState.Disconnected) {
            int i2 = ToggleMessageCompanion + 119;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            if (i2 % 2 == 0) {
                String string2 = stockTurboTradingActivity.getString(R.string.IsEnabledMessage);
                Intrinsics.checkNotNullExpressionValue(string2, "");
                IsEnabledMessage(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1488429550, new Object[]{stockTurboTradingActivity, string2}, -1353775370, LayoutQuickAccessSkeletonBinding.FlutterError(), LayoutQuickAccessSkeletonBinding.FlutterError(), WebSocketReader.ColorUtils(), 1353775371);
                obj.hashCode();
                throw null;
            }
            String string3 = stockTurboTradingActivity.getString(R.string.IsEnabledMessage);
            Intrinsics.checkNotNullExpressionValue(string3, "");
            IsEnabledMessage(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1488429550, new Object[]{stockTurboTradingActivity, string3}, -1353775370, LayoutQuickAccessSkeletonBinding.FlutterError(), LayoutQuickAccessSkeletonBinding.FlutterError(), WebSocketReader.ColorUtils(), 1353775371);
        } else {
            if (!(stockTurboTradingConnectionState instanceof StockTurboTradingConnectionState.Connected)) {
                throw new NoWhenBranchMatchedException();
            }
            int i3 = ToggleMessageCompanion + 29;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
            String string4 = stockTurboTradingActivity.getString(R.string.ColorUtilsCompanion);
            Intrinsics.checkNotNullExpressionValue(string4, "");
            IsEnabledMessage(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1488429550, new Object[]{stockTurboTradingActivity, string4}, -1353775370, LayoutQuickAccessSkeletonBinding.FlutterError(), LayoutQuickAccessSkeletonBinding.FlutterError(), WebSocketReader.ColorUtils(), 1353775371);
            stockTurboTradingActivity.WakelockPlusApi();
            int i5 = ToggleMessageCompanion + 101;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 4 / 4;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c A[PHI: r4
      0x003c: PHI (r4v2 android.content.Context) = (r4v1 android.content.Context), (r4v12 android.content.Context) binds: [B:8:0x003a, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit FlutterError(br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity r4, float r5, float r6, com.xpinc.soma.tooltip.SomaTooltip r7) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 89
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 4
            java.lang.String r3 = ""
            if (r1 == 0) goto L27
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r3)
            com.xpinc.soma.tooltip.VerticalPosition r1 = com.xpinc.soma.tooltip.VerticalPosition.IsEnabledMessage
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)
            r7.IsEnabledMessage = r1
            r7.WakelockPlusApiCompanion = r2
            android.content.Context r4 = r4.getBaseContext()
            if (r4 == 0) goto L43
            goto L3c
        L27:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r3)
            com.xpinc.soma.tooltip.VerticalPosition r1 = com.xpinc.soma.tooltip.VerticalPosition.IsEnabledMessage
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)
            r7.IsEnabledMessage = r1
            r7.WakelockPlusApiCompanion = r2
            android.content.Context r4 = r4.getBaseContext()
            if (r4 == 0) goto L43
        L3c:
            int r0 = br.com.xpinc.stock.trading.R.string.IEngagementSignalsCallback
            java.lang.String r4 = r4.getString(r0)
            goto L4d
        L43:
            int r4 = br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r4 = r4 + 73
            int r1 = r4 % 128
            br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity.ToggleMessageCompanion = r1
            int r4 = r4 % r0
            r4 = 0
        L4d:
            r7.IsEnabledMessage(r4)
            java.lang.Float r4 = java.lang.Float.valueOf(r5)
            r7.ICustomTabsCallbackDefault = r4
            java.lang.Float r4 = java.lang.Float.valueOf(r6)
            r7._BOUNDARY = r4
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity.FlutterError(br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity, float, float, com.xpinc.soma.tooltip.SomaTooltip):kotlin.Unit");
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding = this.ColorUtilsCompanion;
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding2 = null;
        if (activityStockTurboTradingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = ToggleMessageCompanion + 33;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            int i3 = i2 % 2;
            activityStockTurboTradingBinding = null;
        }
        ImageView imageView = activityStockTurboTradingBinding.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        final float fCenterX = ((RectF) KotlinExtensionsKt.ColorUtils(1233743112, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1233743108, new Object[]{imageView}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion())).centerX();
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding3 = this.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding3 == null) {
            int i4 = ToggleMessageCompanion + 59;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockTurboTradingBinding2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityStockTurboTradingBinding2 = activityStockTurboTradingBinding3;
        }
        ImageView imageView2 = activityStockTurboTradingBinding2.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNullExpressionValue(imageView2, "");
        final float f = ((RectF) KotlinExtensionsKt.ColorUtils(1233743112, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1233743108, new Object[]{imageView2}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion())).bottom;
        SomaTooltip somaTooltipIsEnabledMessage = SomaTooltipKt.IsEnabledMessage(new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda34
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 85;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                Unit unitIsEnabledMessageCompanion = StockTurboTradingActivity.IsEnabledMessageCompanion(this.IsEnabledMessage, fCenterX, f, (SomaTooltip) obj);
                int i8 = ColorUtils + 5;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
        Intrinsics.checkNotNullParameter(supportFragmentManager, "");
        somaTooltipIsEnabledMessage.show(supportFragmentManager, "SomaTooltip");
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 101;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding = this.ColorUtilsCompanion;
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding2 = null;
        if (activityStockTurboTradingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding = null;
        }
        SomaButton somaButton = activityStockTurboTradingBinding.ICustomTabsCallback;
        Intrinsics.checkNotNullExpressionValue(somaButton, "");
        final float fCenterX = ((RectF) KotlinExtensionsKt.ColorUtils(1233743112, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1233743108, new Object[]{somaButton}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion())).centerX();
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding3 = this.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding3 == null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockTurboTradingBinding2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityStockTurboTradingBinding2 = activityStockTurboTradingBinding3;
        }
        SomaButton somaButton2 = activityStockTurboTradingBinding2.ICustomTabsCallback;
        Intrinsics.checkNotNullExpressionValue(somaButton2, "");
        final float f = ((RectF) KotlinExtensionsKt.ColorUtils(1233743112, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1233743108, new Object[]{somaButton2}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion())).top;
        SomaTooltip somaTooltipIsEnabledMessage = SomaTooltipKt.IsEnabledMessage(new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda18
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 19;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                Unit unitColorUtils = StockTurboTradingActivity.ColorUtils(this.ColorUtils, fCenterX, f, (SomaTooltip) obj);
                int i8 = IsEnabledMessageCompanion + 69;
                FlutterError = i8 % 128;
                if (i8 % 2 != 0) {
                    return unitColorUtils;
                }
                throw null;
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
        Intrinsics.checkNotNullParameter(supportFragmentManager, "");
        somaTooltipIsEnabledMessage.show(supportFragmentManager, "SomaTooltip");
    }

    private static final Unit IsEnabledMessage(StockTurboTradingActivity stockTurboTradingActivity, float f, float f2, SomaTooltip somaTooltip) {
        String string;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        Intrinsics.checkNotNullParameter(somaTooltip, "");
        HorizontalArrowPosition horizontalArrowPosition = HorizontalArrowPosition.ColorUtils;
        Intrinsics.checkNotNullParameter(horizontalArrowPosition, "");
        somaTooltip.WakelockPlusApi = horizontalArrowPosition;
        somaTooltip.WakelockPlusApiCompanion = 4;
        Context baseContext = stockTurboTradingActivity.getBaseContext();
        if (baseContext != null) {
            string = baseContext.getString(R.string.IconCompatParcelizer);
        } else {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            string = null;
        }
        somaTooltip.IsEnabledMessage(string);
        somaTooltip.ICustomTabsCallbackDefault = Float.valueOf(f);
        somaTooltip._BOUNDARY = Float.valueOf(f2);
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockTurboTradingActivity stockTurboTradingActivity = (StockTurboTradingActivity) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding = stockTurboTradingActivity.ColorUtilsCompanion;
            throw null;
        }
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding2 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding2 = null;
        }
        activityStockTurboTradingBinding2.ArtificialStackFrames.setStatusText(str);
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding3 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding3 = null;
        }
        activityStockTurboTradingBinding3.ArtificialStackFrames.ColorUtils();
        int i3 = ToggleMessageCompanion + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void WakelockPlusApi() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity.ToggleMessageCompanion
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L18
            br.com.xpinc.stock.trading.databinding.ActivityStockTurboTradingBinding r1 = r5.ColorUtilsCompanion
            r3 = 17
            int r3 = r3 / 0
            if (r1 != 0) goto L22
            goto L1c
        L18:
            br.com.xpinc.stock.trading.databinding.ActivityStockTurboTradingBinding r1 = r5.ColorUtilsCompanion
            if (r1 != 0) goto L22
        L1c:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = r2
        L22:
            br.com.xpinc.stock.widget.xpviewcomponents.XPStatusView r1 = r1.ArtificialStackFrames
            r3 = 1000(0x3e8, double:4.94E-321)
            r1.ColorUtils(r3)
            int r1 = br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 113
            int r3 = r1 % 128
            br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity.ToggleMessageCompanion = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L35
            return
        L35:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity.WakelockPlusApi():void");
    }

    private final void ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTurboTradingTermActivity.Companion companion_ = StockTurboTradingTermActivity.INSTANCE;
        startActivityForResult(StockTurboTradingTermActivity.Companion.ColorUtils(this, (String) StockTurboTradingViewModel.ColorUtils(new Object[]{IsEnabledMessageCompanion()}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -982472467, 982472490, u.b.ColorUtilsCompanion())), 18);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        StockTurboTradingActivity stockTurboTradingActivity = (StockTurboTradingActivity) objArr[0];
        int i = 2 % 2;
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding == null) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding = null;
        }
        FrameLayout frameLayout = activityStockTurboTradingBinding.ToggleMessage;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{frameLayout}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        FragmentManager supportFragmentManager = stockTurboTradingActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding2 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding2 = null;
        }
        int id = activityStockTurboTradingBinding2.ToggleMessage.getId();
        StockHeaderFragment.Companion companion = StockHeaderFragment.INSTANCE;
        FragmentManagerExtensionsKt.FlutterError(supportFragmentManager, id, StockHeaderFragment.Companion.ColorUtilsCompanion(), Reflection.getOrCreateKotlinClass(StockHeaderFragment.class).getSimpleName(), null, 56);
        FragmentManager supportFragmentManager2 = stockTurboTradingActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "");
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding3 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding3 = null;
        }
        int id2 = activityStockTurboTradingBinding3.FlutterError.getId();
        StockBookingFragment.Companion companion2 = StockBookingFragment.INSTANCE;
        FragmentManagerExtensionsKt.FlutterError(supportFragmentManager2, id2, StockBookingFragment.Companion.IsEnabledMessage((String) StockTurboTradingViewModel.ColorUtils(new Object[]{stockTurboTradingActivity.IsEnabledMessageCompanion()}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -982472467, 982472490, u.b.ColorUtilsCompanion())), Reflection.getOrCreateKotlinClass(StockBookingFragment.class).getSimpleName(), null, 56);
        FragmentManager supportFragmentManager3 = stockTurboTradingActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager3, "");
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding4 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding4 == null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 111;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding4 = null;
        }
        int id3 = activityStockTurboTradingBinding4.ColorUtilsCompanion.getId();
        StockCharacteristicFragment.Companion companion3 = StockCharacteristicFragment.INSTANCE;
        FragmentManagerExtensionsKt.FlutterError(supportFragmentManager3, id3, StockCharacteristicFragment.Companion.ColorUtils((String) StockTurboTradingViewModel.ColorUtils(new Object[]{stockTurboTradingActivity.IsEnabledMessageCompanion()}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -982472467, 982472490, u.b.ColorUtilsCompanion())), Reflection.getOrCreateKotlinClass(StockCharacteristicFragment.class).getSimpleName(), null, 56);
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding5 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding5 == null) {
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding5 = null;
        }
        activityStockTurboTradingBinding5.ICustomTabsCallbackDefault.setText(stockTurboTradingActivity.getResources().getString(R.string.AudioAttributesImplBaseParcelizer));
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding6 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding6 == null) {
            int i7 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
            ToggleMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i8 = 52 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            activityStockTurboTradingBinding6 = null;
        }
        LinkText linkText = activityStockTurboTradingBinding6.ICustomTabsCallbackDefault;
        Intrinsics.checkNotNullExpressionValue(linkText, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{linkText}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        stockTurboTradingActivity.WakelockPlusApiCompanionExternalSyntheticLambda0();
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding7 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding7 = null;
        }
        ImageView imageView = activityStockTurboTradingBinding7.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{imageView}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        FragmentManager supportFragmentManager4 = stockTurboTradingActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager4, "");
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding8 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i9 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 101;
            ToggleMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            activityStockTurboTradingBinding8 = null;
        }
        int id4 = activityStockTurboTradingBinding8.Messages_gKt.getId();
        StockTradingCustodyFragment.Companion companion4 = StockTradingCustodyFragment.INSTANCE;
        FragmentManagerExtensionsKt.FlutterError(supportFragmentManager4, id4, StockTradingCustodyFragment.Companion.FlutterError(), Reflection.getOrCreateKotlinClass(StockTradingCustodyFragment.class).getSimpleName(), null, 56);
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding9 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding9 = null;
        }
        XPStepper xPStepper = activityStockTurboTradingBinding9._CREATION;
        Intrinsics.checkNotNullExpressionValue(xPStepper, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{xPStepper}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding10 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding10 = null;
        }
        SomaButton somaButton = activityStockTurboTradingBinding10.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaButton, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaButton}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding11 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding11 = null;
        }
        SomaButton somaButton2 = activityStockTurboTradingBinding11.ICustomTabsCallback;
        Intrinsics.checkNotNullExpressionValue(somaButton2, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaButton2}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding12 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding12 = null;
        }
        XPTwoTextButtonView xPTwoTextButtonView = activityStockTurboTradingBinding12.CoroutineDebuggingKt;
        Intrinsics.checkNotNullExpressionValue(xPTwoTextButtonView, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{xPTwoTextButtonView}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding13 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding13 = null;
        }
        XPTwoTextButtonView xPTwoTextButtonView2 = activityStockTurboTradingBinding13.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(xPTwoTextButtonView2, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{xPTwoTextButtonView2}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding14 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding14 == null) {
            int i11 = ToggleMessageCompanion + 97;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i11 % 128;
            int i12 = i11 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding14 = null;
        }
        XPStepper xPStepper2 = activityStockTurboTradingBinding14._CREATION;
        Quote value = stockTurboTradingActivity.IsEnabledMessageCompanion().Messages_gKt().getValue();
        double minOrderQuantity = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        xPStepper2.setStepValue(Double.valueOf(value != null ? value.getMinOrderQuantity() : 0.0d));
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding15 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding15 = null;
        }
        XPStepper xPStepper3 = activityStockTurboTradingBinding15._CREATION;
        Quote value2 = stockTurboTradingActivity.IsEnabledMessageCompanion().Messages_gKt().getValue();
        xPStepper3.setMinimumValue(Double.valueOf(value2 != null ? value2.getMinOrderQuantity() : 0.0d));
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding16 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding16 = null;
        }
        XPStepper xPStepper4 = activityStockTurboTradingBinding16._CREATION;
        Quote value3 = stockTurboTradingActivity.IsEnabledMessageCompanion().Messages_gKt().getValue();
        if (value3 != null) {
            minOrderQuantity = value3.getMinOrderQuantity();
        }
        xPStepper4.setCurrentValue(Double.valueOf(minOrderQuantity));
        if (!stockTurboTradingActivity.IsEnabledMessageCompanion()._CREATION()) {
            int i13 = WakelockPlusApiCompanionExternalSyntheticLambda0;
            int i14 = i13 + 59;
            ToggleMessageCompanion = i14 % 128;
            int i15 = i14 % 2;
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding17 = stockTurboTradingActivity.ColorUtilsCompanion;
            if (activityStockTurboTradingBinding17 == null) {
                int i16 = i13 + 111;
                ToggleMessageCompanion = i16 % 128;
                int i17 = i16 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockTurboTradingBinding17 = null;
            }
            XPUnlock xPUnlock = activityStockTurboTradingBinding17.ICustomTabsService;
            Intrinsics.checkNotNullExpressionValue(xPUnlock, "");
            ViewExtentionKt.IsEnabledMessageCompanion(xPUnlock);
        }
        return null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        final StockTurboTradingActivity stockTurboTradingActivity = (StockTurboTradingActivity) objArr[0];
        int i = 2 % 2;
        XpUnlockAction xpUnlockAction = new XpUnlockAction() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$onUnLockActionListener$1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // br.com.xpinc.stock.widget.xpviewcomponents.XpUnlockAction
            public final void FlutterError() {
                int i2 = 2 % 2;
                StockTurboTradingActivity.ICustomTabsCallbackDefault(this.IsEnabledMessageCompanion).ICustomTabsCallbackDefault();
                ActivityStockTurboTradingBinding activityStockTurboTradingBinding = (ActivityStockTurboTradingBinding) StockTurboTradingActivity.IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{this.IsEnabledMessageCompanion}, -226376292, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 226376292);
                if (activityStockTurboTradingBinding == null) {
                    int i3 = FlutterError + 57;
                    IsEnabledMessage = i3 % 128;
                    if (i3 % 2 != 0) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        int i4 = 10 / 0;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                    }
                    int i5 = FlutterError + 71;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    activityStockTurboTradingBinding = null;
                }
                XPUnlock xPUnlock = activityStockTurboTradingBinding.ICustomTabsService;
                Intrinsics.checkNotNullExpressionValue(xPUnlock, "");
                ExtentionsKt.FlutterError(xPUnlock);
                StockTurboTradingActivity.ICustomTabsCallbackDefault(this.IsEnabledMessageCompanion).ColorUtils(StockTurboTradingActivity.ICustomTabsCallbackDefault(this.IsEnabledMessageCompanion).WakelockPlusApi());
                StockTurboTradingActivity.ICustomTabsCallbackDefault(this.IsEnabledMessageCompanion).ICustomTabsCallbackStub();
            }
        };
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 39;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 37 / 0;
        }
        return xpUnlockAction;
    }

    private final void IsEnabledMessage(String str, String str2, Function0<Unit> function0) {
        int i = 2 % 2;
        new FeedbackMessage.Builder(this).FlutterError(str).IsEnabledMessageCompanion(str2).ColorUtilsCompanion(function0).IsEnabledMessageCompanion().show();
        int i2 = ToggleMessageCompanion + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        ToggleMessageCompanion = i2 % 128;
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding = null;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion().IsEnabledMessageCompanion(StockTurboTradeItemOptions.ColorUtils);
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding2 = this.ColorUtilsCompanion;
            if (activityStockTurboTradingBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockTurboTradingBinding2 = null;
            }
            activityStockTurboTradingBinding2.WakelockPlusApiCompanionExternalSyntheticLambda0.setImageResource(R.drawable.IsEnabledMessageCompanion);
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding3 = this.ColorUtilsCompanion;
            if (activityStockTurboTradingBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockTurboTradingBinding3 = null;
            }
            ImageView imageView = activityStockTurboTradingBinding3.WakelockPlusApiCompanionExternalSyntheticLambda0;
            Intrinsics.checkNotNullExpressionValue(imageView, "");
            ImageViewExtensionsKt.IsEnabledMessage(imageView, ContextExtensionKt.IsEnabledMessageCompanion(this, R.attr.ColorUtils));
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding4 = this.ColorUtilsCompanion;
            if (activityStockTurboTradingBinding4 == null) {
                int i3 = ToggleMessageCompanion + 37;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
                if (i3 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockTurboTradingBinding4 = null;
            }
            FrameLayout frameLayout = activityStockTurboTradingBinding4.FlutterError;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{frameLayout}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
            ActivityStockTurboTradingBinding activityStockTurboTradingBinding5 = this.ColorUtilsCompanion;
            if (activityStockTurboTradingBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityStockTurboTradingBinding = activityStockTurboTradingBinding5;
            }
            FrameLayout frameLayout2 = activityStockTurboTradingBinding.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(frameLayout2, "");
            ExtentionsKt.FlutterError(frameLayout2);
            IsEnabledMessageCompanion().IsEnabledMessageCompanion(IsEnabledMessageCompanion().WakelockPlusApi());
            IsEnabledMessageCompanion().ColorUtils(IsEnabledMessageCompanion().WakelockPlusApi());
            return;
        }
        IsEnabledMessageCompanion().IsEnabledMessageCompanion(StockTurboTradeItemOptions.ColorUtils);
        throw null;
    }

    private final void WakelockPlusApiCodec() {
        int i = 2 % 2;
        IsEnabledMessageCompanion().IsEnabledMessageCompanion(StockTurboTradeItemOptions.IsEnabledMessageCompanion);
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding = this.ColorUtilsCompanion;
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding2 = null;
        if (activityStockTurboTradingBinding == null) {
            int i2 = ToggleMessageCompanion + 19;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding = null;
        }
        activityStockTurboTradingBinding.WakelockPlusApiCompanionExternalSyntheticLambda0.setImageResource(R.drawable.ColorUtils);
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding3 = this.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding3 = null;
        }
        ImageView imageView = activityStockTurboTradingBinding3.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        ImageViewExtensionsKt.IsEnabledMessage(imageView, ContextExtensionKt.IsEnabledMessageCompanion(this, R.attr.ColorUtils));
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding4 = this.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding4 = null;
        }
        FrameLayout frameLayout = activityStockTurboTradingBinding4.FlutterError;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        ExtentionsKt.FlutterError(frameLayout);
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding5 = this.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding5 == null) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityStockTurboTradingBinding2 = activityStockTurboTradingBinding5;
        }
        FrameLayout frameLayout2 = activityStockTurboTradingBinding2.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(frameLayout2, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{frameLayout2}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        IsEnabledMessageCompanion().IsEnabledMessageCompanion("RICO");
        IsEnabledMessageCompanion().ColorUtils("RICO");
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 121;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ void ColorUtils(StockTurboTradingActivity stockTurboTradingActivity, StockTurboTradeDialogModel stockTurboTradeDialogModel, Side side, boolean z, boolean z2, Function0 function0, int i) {
        Side side2;
        boolean z3;
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 45;
        int i4 = i3 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4;
        int i5 = i3 % 2;
        Object obj = null;
        if ((i & 2) != 0) {
            int i6 = i4 + 69;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            side2 = null;
        } else {
            side2 = side;
        }
        if ((i & 4) != 0) {
            int i8 = ToggleMessageCompanion + 51;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i8 % 128;
            z3 = i8 % 2 == 0;
        } else {
            z3 = z;
        }
        stockTurboTradingActivity.FlutterError(stockTurboTradeDialogModel, side2, z3, (i & 8) != 0 ? false : z2, function0);
        int i9 = ToggleMessageCompanion + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i9 % 128;
        if (i9 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(StockTurboTradingActivity stockTurboTradingActivity, Side side, boolean z, boolean z2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        FlutterCrossingManager.DefaultImpls.crossToFlutter$default(stockTurboTradingActivity.getFlutterCrossingManager(), stockTurboTradingActivity, StocksFlutterRoutes.StocksXPuzzleBuilder.INSTANCE.ColorUtilsCompanion(stockTurboTradingActivity.ColorUtilsCompanion(side, z, z2)), false, 4, null);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        Function0 function0 = (Function0) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 18 / 0;
        }
        return unit;
    }

    private static final Unit ITrustedWebActivityCallback(StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
            stockTurboTradingActivity.ColorUtilsCompanion();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTurboTradingActivity, "");
        stockTurboTradingActivity.ColorUtilsCompanion();
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void FlutterError(StockTurboTradeDialogModel stockTurboTradeDialogModel, final Side side, final boolean z, final boolean z2, final Function0<Unit> function0) {
        int i = 2 % 2;
        BottomSheetAlertDialog.Builder builderColorUtils = new BottomSheetAlertDialog.Builder().ColorUtilsCompanion(stockTurboTradeDialogModel.getTitle()).ColorUtils(stockTurboTradeDialogModel.getDescription());
        String string = getString(R.string.IPostMessageServiceDefault);
        Intrinsics.checkNotNullExpressionValue(string, "");
        BottomSheetAlertDialog bottomSheetAlertDialogColorUtils = builderColorUtils.FlutterError(string, new Function0() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int ToggleMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ToggleMessage + 107;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    StockTurboTradingActivity.IsEnabledMessage(this.IsEnabledMessageCompanion, side, z, z2);
                    throw null;
                }
                Unit unitIsEnabledMessage = StockTurboTradingActivity.IsEnabledMessage(this.IsEnabledMessageCompanion, side, z, z2);
                int i4 = ToggleMessage + 77;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessage;
            }
        }).IsEnabledMessageCompanion(false).IsEnabledMessageCompanion(stockTurboTradeDialogModel.getPositiveText(), true, new Function0() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unitFlutterError;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 19;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    unitFlutterError = StockTurboTradingActivity.FlutterError(function0);
                    int i4 = 51 / 0;
                } else {
                    unitFlutterError = StockTurboTradingActivity.FlutterError(function0);
                }
                int i5 = ColorUtilsCompanion + 81;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        }).IsEnabledMessage(stockTurboTradeDialogModel.getNegativeText(), new Function0() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 49;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockTurboTradingActivity.IsEnabledMessage(this.FlutterError);
                int i5 = ColorUtilsCompanion + 121;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 90 / 0;
                }
                return unitIsEnabledMessage;
            }
        }).ColorUtilsCompanion().ColorUtils();
        this.ColorUtils = bottomSheetAlertDialogColorUtils;
        if (bottomSheetAlertDialogColorUtils == null) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 != 0) {
                int i4 = 1 / 0;
            }
            bottomSheetAlertDialogColorUtils = null;
        }
        bottomSheetAlertDialogColorUtils.show(getSupportFragmentManager(), Reflection.getOrCreateKotlinClass(BottomSheetAlertDialog.class).getSimpleName());
        int i5 = ToggleMessageCompanion + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 23 / 0;
        }
    }

    private final void ArtificialStackFrames() {
        int i = 2 % 2;
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding = this.ColorUtilsCompanion;
        Object obj = null;
        if (activityStockTurboTradingBinding == null) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding = null;
        }
        activityStockTurboTradingBinding.ICustomTabsCallbackDefault.setText(getResources().getString(R.string.MediaBrowserCompat));
        StockTurboTradingViewModel stockTurboTradingViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        String string = getResources().getString(R.string.MediaBrowserCompat);
        Intrinsics.checkNotNullExpressionValue(string, "");
        stockTurboTradingViewModelIsEnabledMessageCompanion.ColorUtilsCompanion(string, false);
        ColorUtilsCompanion("simpleTrading");
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final void _CREATION() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding = this.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding == null) {
            int i5 = i3 + 107;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding = null;
        }
        activityStockTurboTradingBinding.ICustomTabsCallbackDefault.setText(getResources().getString(R.string.AudioAttributesImplBaseParcelizer));
        StockTurboTradingViewModel stockTurboTradingViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        String string = getResources().getString(R.string.AudioAttributesImplBaseParcelizer);
        Intrinsics.checkNotNullExpressionValue(string, "");
        stockTurboTradingViewModelIsEnabledMessageCompanion.ColorUtilsCompanion(string, true);
    }

    private final void _BOUNDARY() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        StockTurboTradingViewModel stockTurboTradingViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        String string = getResources().getString(R.string.Messages_gKt);
        Intrinsics.checkNotNullExpressionValue(string, "");
        stockTurboTradingViewModelIsEnabledMessageCompanion.ColorUtilsCompanion(string, false);
        ColorUtilsCompanion("termTrading");
        int i4 = ToggleMessageCompanion + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTurboTradingViewModel stockTurboTradingViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        String string = getResources().getString(R.string.WakelockPlusApi);
        Intrinsics.checkNotNullExpressionValue(string, "");
        stockTurboTradingViewModelIsEnabledMessageCompanion.ColorUtilsCompanion(string, false);
        ColorUtilsCompanion("stopTrading");
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterCrossingManager.DefaultImpls.crossToFlutter$default(getFlutterCrossingManager(), this, StocksFlutterRoutes.StocksTrading.INSTANCE.IsEnabledMessageCompanion(true, (String) StockTurboTradingViewModel.ColorUtils(new Object[]{IsEnabledMessageCompanion()}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -982472467, 982472490, u.b.ColorUtilsCompanion()), str), false, 4, null);
        } else {
            FlutterCrossingManager.DefaultImpls.crossToFlutter$default(getFlutterCrossingManager(), this, StocksFlutterRoutes.StocksTrading.INSTANCE.IsEnabledMessageCompanion(false, (String) StockTurboTradingViewModel.ColorUtils(new Object[]{IsEnabledMessageCompanion()}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -982472467, 982472490, u.b.ColorUtilsCompanion()), str), false, 4, null);
        }
        finish();
    }

    private final void ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        StockBaseTradeActivity.Companion companion_ = StockBaseTradeActivity.INSTANCE;
        startActivity(StockBaseTradeActivity.Companion.FlutterError(this, (String) StockTurboTradingViewModel.ColorUtils(new Object[]{IsEnabledMessageCompanion()}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -982472467, 982472490, u.b.ColorUtilsCompanion()), str));
        finish();
        int i4 = ToggleMessageCompanion + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ColorUtilsCompanion(String str, String str2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 43;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        StockTurboTradingViewModel.ColorUtils(new Object[]{IsEnabledMessageCompanion(), str, str2}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1749632592, -1749632573, u.b.ColorUtilsCompanion());
        Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(DeeplinkKt.IsEnabledMessageCompanion("appxpinvestimentos://")));
        intentColorUtils.addFlags(67108864);
        DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, this);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ICustomTabsCallbackDefault(Object[] objArr) {
        StockTurboTradingActivity stockTurboTradingActivity = (StockTurboTradingActivity) objArr[0];
        int i = 2 % 2;
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = ToggleMessageCompanion + 7;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            int i3 = i2 % 2;
            activityStockTurboTradingBinding = null;
        }
        activityStockTurboTradingBinding.IsEnabledMessageCompanion.setEnabled(false);
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding2 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding2 == null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 21;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i5 = 33 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            activityStockTurboTradingBinding2 = null;
        }
        activityStockTurboTradingBinding2.ICustomTabsCallback.setEnabled(false);
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding3 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding3 == null) {
            int i6 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
            ToggleMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i7 = 14 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            activityStockTurboTradingBinding3 = null;
        }
        activityStockTurboTradingBinding3.CoroutineDebuggingKt.setButtonEnabled(false);
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding4 = stockTurboTradingActivity.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding4 = null;
        }
        activityStockTurboTradingBinding4.ColorUtils.setButtonEnabled(false);
        return null;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding = this.ColorUtilsCompanion;
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding2 = null;
        if (activityStockTurboTradingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            activityStockTurboTradingBinding = null;
        }
        activityStockTurboTradingBinding.IsEnabledMessageCompanion.setEnabled(true);
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding3 = this.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding3 = null;
        }
        activityStockTurboTradingBinding3.ICustomTabsCallback.setEnabled(true);
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding4 = this.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingBinding4 = null;
        }
        activityStockTurboTradingBinding4.CoroutineDebuggingKt.setButtonEnabled(true);
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding5 = this.ColorUtilsCompanion;
        if (activityStockTurboTradingBinding5 == null) {
            int i4 = ToggleMessageCompanion + 35;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 == 0) {
                int i6 = 48 / 0;
            }
        } else {
            activityStockTurboTradingBinding2 = activityStockTurboTradingBinding5;
        }
        activityStockTurboTradingBinding2.ColorUtils.setButtonEnabled(true);
    }

    private final String ColorUtilsCompanion(Side side, boolean z, boolean z2) {
        int i = 2 % 2;
        int i2 = 1;
        String str = (String) StockTurboTradingViewModel.ColorUtils(new Object[]{IsEnabledMessageCompanion()}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -982472467, 982472490, u.b.ColorUtilsCompanion());
        StringBuilder sb = new StringBuilder("xpinc-mobile-rv-trading-bff/v1/Trading/operation-costs?tradeType=2&symbol=");
        sb.append(str);
        String string = sb.toString();
        ActivityStockTurboTradingBinding activityStockTurboTradingBinding = this.ColorUtilsCompanion;
        Double buyPriceDouble = null;
        if (activityStockTurboTradingBinding == null) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 17;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i4 = 2 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            activityStockTurboTradingBinding = null;
        }
        double dColorUtils = activityStockTurboTradingBinding._CREATION.ColorUtils();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string);
        sb2.append("&quantity=");
        sb2.append(dColorUtils);
        String string2 = sb2.toString();
        if (side != null) {
            if (side == Side.BUY) {
                int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
                ToggleMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            } else {
                i2 = 2;
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string2);
            sb3.append("&side=");
            sb3.append(i2);
            string2 = sb3.toString();
        }
        if (side == Side.BUY) {
            int i7 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
            ToggleMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                IsEnabledMessageCompanion().ColorUtilsCompanion().getValue();
                throw null;
            }
            BookingTopPriceBuySell value = IsEnabledMessageCompanion().ColorUtilsCompanion().getValue();
            if (value != null) {
                buyPriceDouble = value.getSellPriceDouble();
            }
        } else {
            BookingTopPriceBuySell value2 = IsEnabledMessageCompanion().ColorUtilsCompanion().getValue();
            if (value2 != null) {
                buyPriceDouble = value2.getBuyPriceDouble();
            }
        }
        if (buyPriceDouble != null) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(string2);
            sb4.append("&price=");
            sb4.append(buyPriceDouble);
            string2 = sb4.toString();
        }
        if (z) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append(string2);
            sb5.append("&turboType=1");
            string2 = sb5.toString();
        }
        if (!z2) {
            return string2;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(string2);
        sb6.append("&turboType=2");
        return sb6.toString();
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingActivity$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "Landroid/content/Intent;", "FlutterError", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static Intent FlutterError(Context p0, String p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intent = new Intent(p0, (Class<?>) StockTurboTradingActivity.class);
            intent.putExtra("QUOTE_NAME", p1);
            int i2 = ColorUtilsCompanion + 65;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 98 / 0;
            }
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char offsetBefore = (char) TextUtils.getOffsetBefore("", 0);
            int i4 = 872 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
            int iLastIndexOf = TextUtils.lastIndexOf("", '0') + 36;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[23]), (byte) (-bArr[18]), bArr[15], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(offsetBefore, i4, iLastIndexOf, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(null, 127 - Color.argb(0, 0, 0, 0), new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 109, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString("");
            int offsetAfter = 872 - TextUtils.getOffsetAfter("", 0);
            int iLastIndexOf2 = TextUtils.lastIndexOf("", '0', 0) + 36;
            byte b = $$a[15];
            byte b2 = b;
            Object[] objArr5 = new Object[1];
            a(b, b2, (byte) (b2 | 8), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cKeyCodeFromString, offsetAfter, iLastIndexOf2, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 872;
                int i5 = 36 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a((byte) (-bArr2[18]), bArr2[8], (byte) (-bArr2[34]), objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(deadChar, edgeSlop, i5, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr7[2])[0];
            int i7 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i8 = ~(((int) Runtime.getRuntime().freeMemory()) | 813327124);
            int i9 = ((((538468612 | i8) * (-196)) + 1283562580) + ((i8 | 274858512) * 196)) - 1958489002;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_delete_shortcut_label).substring(0, 6).codePointAt(3) + 26, new byte[]{-115, -116, -117, -120, -118, -119, -121, -106, -126, -127, -113, -121, -127, -107, -127, -108}, null, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(null, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 127, new byte[]{-116, -125, -123, -114, -104, -120, -127, -105, -118, -117, -122, -117, -126, -116, -125, -122}, null, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-24029525};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) KeyEvent.keyCodeFromString(""), KeyEvent.getDeadChar(0, 0) + 1188, 33 - TextUtils.getTrimmedLength(""), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1958489002, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char c2 = (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                    int iMyTid = 872 - (Process.myTid() >> 22);
                    int i12 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 35;
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a((byte) (-bArr3[18]), bArr3[8], (byte) (-bArr3[34]), objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c2, iMyTid, i12, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) KeyEvent.getDeadChar(0, 0), 1090 - TextUtils.indexOf("", "", 0, 0), 52 - TextUtils.indexOf("", "")), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cMyPid = (char) (Process.myPid() >> 22);
                    int iMakeMeasureSpec = 872 - View.MeasureSpec.makeMeasureSpec(0, 0);
                    int i13 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 34;
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a((byte) (-bArr4[18]), bArr4[8], (byte) (-bArr4[34]), objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cMyPid, iMakeMeasureSpec, i13, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_enter_shortcut_label).substring(0, 5).length() + 122, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 92, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cArgb = (char) Color.argb(0, 0, 0, 0);
                        int iAlpha = 872 - Color.alpha(0);
                        int i14 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 35;
                        byte b3 = $$a[15];
                        byte b4 = b3;
                        Object[] objArr16 = new Object[1];
                        a(b3, b4, (byte) (b4 | 8), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cArgb, iAlpha, i14, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char edgeSlop2 = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                        int i15 = 872 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                        int windowTouchSlop = 35 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                        byte[] bArr5 = $$a;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-bArr5[23]), (byte) (-bArr5[18]), bArr5[15], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(edgeSlop2, i15, windowTouchSlop, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    c = 3;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        int i16 = ((int[]) objArr[c])[0];
        int i17 = ((int[]) objArr[2])[0];
        if (i17 == i16) {
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i18 = ((int[]) objArr[0])[0];
            int i19 = ((int[]) objArr[2])[0];
            int i20 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            int i21 = i18 + 62317308 + (((~((-1128549757) | iElapsedRealtime)) | (-1138548093)) * AppToAppConstants.ERROR_INVALID_CARD) + ((~((~iElapsedRealtime) | (-1111507317))) * AppToAppConstants.ERROR_INVALID_CARD) + (((~(iElapsedRealtime | (-27040777))) | (-1128549757)) * 502);
            int i22 = (i21 << 13) ^ i21;
            int i23 = i22 ^ (i22 >>> 17);
            ((int[]) objArr18[0])[0] = i23 ^ (i23 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            for (String str : strArr3) {
                int i24 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
                ToggleMessageCompanion = i24 % 128;
                int i25 = i24 % 2;
                arrayList.add(str);
            }
        }
        Toast.makeText((Context) null, i17 / (((i17 - 1) * i17) % 2), 0).show();
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i26 = ((int[]) objArr[0])[0];
        int i27 = ((int[]) objArr[2])[0];
        int i28 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int i29 = i26 + (((538495008 | r1) * (-970)) - 1426254732) + (((~((~((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().densityDpi) | 840550440)) | 302055432) * 970);
        int i30 = (i29 << 13) ^ i29;
        int i31 = i30 ^ (i30 >>> 17);
        ((int[]) objArr19[0])[0] = i31 ^ (i31 << 5);
        int i32 = ToggleMessageCompanion + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i32 % 128;
        int i33 = i32 % 2;
    }

    private static /* synthetic */ Object ICustomTabsCallbackStub(Object[] objArr) {
        StockTurboTradingActivity stockTurboTradingActivity = (StockTurboTradingActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IEngagementSignalsCallbackDefault(stockTurboTradingActivity);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 19;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            Object obj = null;
            if (i4 % 2 != 0) {
                return null;
            }
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ Object _BOUNDARY(Object[] objArr) {
        StockTurboTradingActivity stockTurboTradingActivity = (StockTurboTradingActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity}, 1916864860, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -1916864851);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object CoroutineDebuggingKt(Object[] objArr) {
        StockTurboTradingActivity stockTurboTradingActivity = (StockTurboTradingActivity) objArr[0];
        StockTurboTradingSendOrderState stockTurboTradingSendOrderState = (StockTurboTradingSendOrderState) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(stockTurboTradingActivity, stockTurboTradingSendOrderState);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        StockTurboTradingActivity stockTurboTradingActivity = (StockTurboTradingActivity) objArr[0];
        BottomSheetOption bottomSheetOption = (BottomSheetOption) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stockTurboTradingActivity, bottomSheetOption);
        int i4 = ToggleMessageCompanion + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        StockTurboTradingActivity stockTurboTradingActivity = (StockTurboTradingActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IEngagementSignalsCallback_Parcel(stockTurboTradingActivity);
            obj.hashCode();
            throw null;
        }
        Unit unitIEngagementSignalsCallback_Parcel = IEngagementSignalsCallback_Parcel(stockTurboTradingActivity);
        int i3 = ToggleMessageCompanion + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            return unitIEngagementSignalsCallback_Parcel;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        StockTurboTradingActivity stockTurboTradingActivity = (StockTurboTradingActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            _CREATION(stockTurboTradingActivity);
            obj.hashCode();
            throw null;
        }
        Unit unit_CREATION = _CREATION(stockTurboTradingActivity);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 11;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unit_CREATION;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockTurboTradingActivity stockTurboTradingActivity = (StockTurboTradingActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IEngagementSignalsCallback(stockTurboTradingActivity);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockTurboTradingActivity stockTurboTradingActivity = (StockTurboTradingActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity}, -1596243053, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 1596243075);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    static void ColorUtils() {
        ToggleMessage = new char[]{36971, 36966, 36972, 36986, 36985, 36963, 37030, 36989, 36957, 36979, 36988, 36975, 36967, 36941, 36964, 36973, 36965, 36984, 36954, 36962, 36990, 36961, 36928, 36960};
        Messages_gKt = -1799253880;
        WakelockPlusApi = true;
        WakelockPlusApiCompanion = true;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 != 0) {
            throw null;
        }
        int i4 = ToggleMessageCompanion + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onStart();
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 121;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setFlutterCrossingManager(FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(flutterCrossingManager, "");
        this.flutterCrossingManager = flutterCrossingManager;
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessageCompanion + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 2 / 0;
        }
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        return ((Boolean) IsEnabledMessage(LayoutQuickAccessSkeletonBinding.FlutterError(), new Object[]{this, menu}, 1018163802, LayoutQuickAccessSkeletonBinding.FlutterError(), LayoutQuickAccessSkeletonBinding.FlutterError(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(16) + 527563328, -1018163783)).booleanValue();
    }

    private final void ColorUtils(String str) {
        IsEnabledMessage(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1488429550, new Object[]{this, str}, -1353775370, LayoutQuickAccessSkeletonBinding.FlutterError(), LayoutQuickAccessSkeletonBinding.FlutterError(), WebSocketReader.ColorUtils(), 1353775371);
    }

    private static final Unit IsEnabledMessageCompanion(Function0 function0) {
        return (Unit) IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{function0}, -1099260978, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 1099260991);
    }

    private final void WakelockPlusApiCompanioncodec2() {
        IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{this}, -584613322, LayoutQuickAccessSkeletonBinding.FlutterError(), LayoutQuickAccessSkeletonBinding.FlutterError(), LayoutQuickAccessSkeletonBinding.FlutterError(), 584613337);
    }

    private static final Unit IsEnabledMessage(StockTurboTradingActivity stockTurboTradingActivity, Boolean bool) {
        return (Unit) IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity, bool}, -1485001673, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 1485001685);
    }

    private static final Unit IsEnabledMessage(StockTurboTradingActivity stockTurboTradingActivity, BookingTopPriceBuySell bookingTopPriceBuySell) {
        return (Unit) IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity, bookingTopPriceBuySell}, -1860210077, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 1860210083);
    }

    private static final Unit ITrustedWebActivityCallbackDefault(StockTurboTradingActivity stockTurboTradingActivity) {
        return (Unit) IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity}, -1596243053, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 1596243075);
    }

    private static final Unit ColorUtils(StockTurboTradingActivity stockTurboTradingActivity, StockTurboTradingState stockTurboTradingState) {
        return (Unit) IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity, stockTurboTradingState}, -2142237246, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 2142237266);
    }

    private static final Unit ICustomTabsServiceStubProxy(StockTurboTradingActivity stockTurboTradingActivity) {
        return (Unit) IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity}, 1916864860, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -1916864851);
    }

    private static final void ICustomTabsService(StockTurboTradingActivity stockTurboTradingActivity) {
        IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity}, 2104096664, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -2104096654);
    }

    private static final void ICustomTabsCallback(StockTurboTradingActivity stockTurboTradingActivity) {
        IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity}, 712864084, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -712864081);
    }

    private final XpUnlockAction ToggleMessage() {
        return (XpUnlockAction) IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{this}, -1320242280, LayoutQuickAccessSkeletonBinding.FlutterError(), LayoutQuickAccessSkeletonBinding.FlutterError(), LayoutQuickAccessSkeletonBinding.FlutterError(), 1320242291);
    }

    private static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda1(StockTurboTradingActivity stockTurboTradingActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity}, 2104096664, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -2104096654);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 69;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ArtificialStackFrames(StockTurboTradingActivity stockTurboTradingActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 111;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ICustomTabsCallback_Parcel(stockTurboTradingActivity);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 117;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void WakelockPlusApiCodec(StockTurboTradingActivity stockTurboTradingActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity}, 712864084, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -712864081);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity}, 712864084, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -712864081);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 59;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 54 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda0(StockTurboTradingActivity stockTurboTradingActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IPostMessageServiceStub(stockTurboTradingActivity);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 81;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void WakelockPlusApiCompanioncodec2(StockTurboTradingActivity stockTurboTradingActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IEngagementSignalsCallbackStubProxy(stockTurboTradingActivity);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 11;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void WakelockPlusApiCompanion(StockTurboTradingActivity stockTurboTradingActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ICustomTabsService_Parcel(stockTurboTradingActivity);
                Callback.onClick_exit();
                int i4 = 19 / 0;
            } else {
                ICustomTabsService_Parcel(stockTurboTradingActivity);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final void IsEnabledMessage() {
        IsEnabledMessage(LayoutQuickAccessSkeletonBinding.FlutterError(), new Object[]{this}, -881921027, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 881921045);
    }

    private static /* synthetic */ String FlutterError(StockTurboTradingActivity stockTurboTradingActivity, Side side) {
        return (String) IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity, side}, -1543827738, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 1543827743);
    }

    public static final /* synthetic */ ActivityStockTurboTradingBinding _BOUNDARY(StockTurboTradingActivity stockTurboTradingActivity) {
        return (ActivityStockTurboTradingBinding) IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity}, -226376292, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 226376292);
    }

    public static /* synthetic */ void WakelockPlusApi(StockTurboTradingActivity stockTurboTradingActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity, view}, -771378820, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 771378824);
        int i4 = ToggleMessageCompanion + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ToggleMessageCompanion(StockTurboTradingActivity stockTurboTradingActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanioncodec2(stockTurboTradingActivity, view);
        int i4 = ToggleMessageCompanion + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanioncodec2(StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsServiceDefault = ICustomTabsServiceDefault(stockTurboTradingActivity);
        int i4 = ToggleMessageCompanion + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return unitICustomTabsServiceDefault;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(StockTurboTradingActivity stockTurboTradingActivity, BookingTopPriceBuySell bookingTopPriceBuySell) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity, bookingTopPriceBuySell}, -1860210077, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 1860210083);
        int i4 = ToggleMessageCompanion + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ Unit ArtificialStackFrames(StockTurboTradingActivity stockTurboTradingActivity) {
        return (Unit) IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity}, 682804831, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -682804814);
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanionExternalSyntheticLambda0(StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIPostMessageServiceStubProxy = IPostMessageServiceStubProxy(stockTurboTradingActivity);
        int i4 = ToggleMessageCompanion + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 47 / 0;
        }
        return unitIPostMessageServiceStubProxy;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTurboTradingActivity stockTurboTradingActivity, StockTurboTradingSendOrderState stockTurboTradingSendOrderState) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage(stockTurboTradingActivity, stockTurboTradingSendOrderState);
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(stockTurboTradingActivity, stockTurboTradingSendOrderState);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanionExternalSyntheticLambda1(StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIEngagementSignalsCallbackStub = IEngagementSignalsCallbackStub(stockTurboTradingActivity);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIEngagementSignalsCallbackStub;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTurboTradingActivity stockTurboTradingActivity, BottomSheetOption bottomSheetOption) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 103;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockTurboTradingActivity, bottomSheetOption);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 11;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void ToggleMessage(StockTurboTradingActivity stockTurboTradingActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(stockTurboTradingActivity, view);
        if (i3 != 0) {
            int i4 = 85 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ Unit WakelockPlusApiCodec(StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsServiceStub = ICustomTabsServiceStub(stockTurboTradingActivity);
        int i4 = ToggleMessageCompanion + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return unitICustomTabsServiceStub;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTurboTradingActivity stockTurboTradingActivity, Side side, boolean z, boolean z2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(stockTurboTradingActivity, side, z, z2);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockTurboTradingActivity, side, z, z2);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit FlutterError(Function0 function0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{function0}, -1099260978, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 1099260991);
        int i4 = ToggleMessageCompanion + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ void ColorUtils(StockTurboTradingActivity stockTurboTradingActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1(stockTurboTradingActivity, view);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit Messages_gKt(StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            CoroutineDebuggingKt(stockTurboTradingActivity);
            throw null;
        }
        Unit unitCoroutineDebuggingKt = CoroutineDebuggingKt(stockTurboTradingActivity);
        int i3 = ToggleMessageCompanion + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return unitCoroutineDebuggingKt;
    }

    public static /* synthetic */ Unit ToggleMessage(StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallbackStub = ICustomTabsCallbackStub(stockTurboTradingActivity);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitICustomTabsCallbackStub;
    }

    public static /* synthetic */ Unit FlutterError(StockTurboTradingActivity stockTurboTradingActivity, StockTurboTradingState stockTurboTradingState) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 == 0) {
            objArr[0] = stockTurboTradingActivity;
            objArr[1] = stockTurboTradingState;
            obj.hashCode();
            throw null;
        }
        objArr[0] = stockTurboTradingActivity;
        objArr[1] = stockTurboTradingState;
        Unit unit = (Unit) IsEnabledMessage(WebSocketReader.ColorUtils(), objArr, -2142237246, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 2142237266);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTurboTradingActivity stockTurboTradingActivity, Boolean bool) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity, bool}, -1485001673, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 1485001685);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit ColorUtils(StockTurboTradingActivity stockTurboTradingActivity, float f, float f2, SomaTooltip somaTooltip) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(stockTurboTradingActivity, f, f2, somaTooltip);
        int i4 = ToggleMessageCompanion + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ void IsEnabledMessage(StockTurboTradingActivity stockTurboTradingActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0(stockTurboTradingActivity, view);
        int i4 = ToggleMessageCompanion + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 50 / 0;
        }
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIPostMessageService = IPostMessageService(stockTurboTradingActivity);
        int i4 = ToggleMessageCompanion + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unitIPostMessageService;
    }

    public static /* synthetic */ Unit ToggleMessageCompanion(StockTurboTradingActivity stockTurboTradingActivity) {
        return (Unit) IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity}, -396304797, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 396304799);
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(StockTurboTradingActivity stockTurboTradingActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity, view}, -651521627, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 651521648);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity, view}, -651521627, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 651521648);
        int i3 = ToggleMessageCompanion + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTurboTradingActivity stockTurboTradingActivity, BottomSheetOption bottomSheetOption) {
        return (Unit) IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity, bottomSheetOption}, -776370087, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 776370101);
    }

    public static /* synthetic */ void FlutterError(StockTurboTradingActivity stockTurboTradingActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCodec(stockTurboTradingActivity, view);
        int i4 = ToggleMessageCompanion + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit WakelockPlusApi(StockTurboTradingActivity stockTurboTradingActivity) {
        return (Unit) IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity}, -1246438251, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 1246438259);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTurboTradingActivity stockTurboTradingActivity, StockTurboTradingSendOrderState stockTurboTradingSendOrderState) {
        return (Unit) IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity, stockTurboTradingSendOrderState}, 1357166189, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -1357166173);
    }

    public static /* synthetic */ Unit FlutterError(StockTurboTradingActivity stockTurboTradingActivity) {
        return (Unit) IsEnabledMessage(WebSocketReader.ColorUtils(), new Object[]{stockTurboTradingActivity}, 1034414970, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -1034414963);
    }

    public static /* synthetic */ Unit ColorUtils(StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ICustomTabsCallbackStubProxy(stockTurboTradingActivity);
        }
        ICustomTabsCallbackStubProxy(stockTurboTradingActivity);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTurboTradingActivity stockTurboTradingActivity, float f, float f2, SomaTooltip somaTooltip) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 39;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(stockTurboTradingActivity, f, f2, somaTooltip);
        }
        FlutterError(stockTurboTradingActivity, f, f2, somaTooltip);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            IPostMessageServiceDefault(stockTurboTradingActivity);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIPostMessageServiceDefault = IPostMessageServiceDefault(stockTurboTradingActivity);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitIPostMessageServiceDefault;
    }

    public static /* synthetic */ Unit ColorUtils(StockTurboTradingActivity stockTurboTradingActivity, StockTurboTradingConnectionState stockTurboTradingConnectionState) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockTurboTradingActivity, stockTurboTradingConnectionState);
        if (i3 == 0) {
            int i4 = 97 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIPostMessageService_Parcel = IPostMessageService_Parcel(stockTurboTradingActivity);
        if (i3 != 0) {
            int i4 = 21 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 66 / 0;
        }
        return unitIPostMessageService_Parcel;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitITrustedWebActivityCallback = ITrustedWebActivityCallback(stockTurboTradingActivity);
        int i4 = ToggleMessageCompanion + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unitITrustedWebActivityCallback;
    }

    public static /* synthetic */ void ColorUtilsCompanion(StockTurboTradingActivity stockTurboTradingActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ArtificialStackFrames(stockTurboTradingActivity, view);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
