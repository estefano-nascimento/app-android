package br.com.xpinc.stock.trading.basetrade.presentation.view;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentManager;
import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.commons.deeplink.DeeplinkKt;
import br.com.xpinc.stock.commons.extensions.ActivityExtensionsKt;
import br.com.xpinc.stock.commons.extensions.FragmentManagerExtensionsKt;
import br.com.xpinc.stock.commons.extensions.ViewExtensionsKt;
import br.com.xpinc.stock.commons.navigation.flutter.StocksFlutterRoutes;
import br.com.xpinc.stock.commonsui.booking.presentation.view.StockBookingFragment;
import br.com.xpinc.stock.commonsui.characteristic.presentation.view.StockCharacteristicFragment;
import br.com.xpinc.stock.commonsui.header.presentation.view.StockHeaderFragment;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.trading.R;
import br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeMapperKt;
import br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum;
import br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel;
import br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockTradeConnectionState;
import br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockTradeSendOrderState;
import br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockTradeState;
import br.com.xpinc.stock.trading.custody.presentation.view.StockTradingCustodyFragment;
import br.com.xpinc.stock.trading.databinding.ActivityStockBaseTradeBinding;
import br.com.xpinc.stock.trading.faq.presentation.StockTradingFaqActivity;
import br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity;
import br.com.xpinc.stock.trading.settings.domain.model.StockTypeEnum;
import br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StopTradeState;
import br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.TermTradeState;
import br.com.xpinc.stock.trading.trade.domain.model.StockTrade;
import br.com.xpinc.stock.trading.warranty.presentation.view.StockTradingWarrantyFragment;
import br.com.xpinc.stock.widget.feedback.FeedbackActivity;
import br.com.xpinc.stock.widget.feedback.model.FeedbackInfo;
import br.com.xpinc.stock.widget.feedback.p001enum.FeedbackCallback;
import br.com.xpinc.stock.widget.input.options.InputBottomSheetOptionsView;
import br.com.xpinc.stock.widget.input.options.model.BottomSheetOption;
import br.com.xpinc.stock.widget.overview.Overview;
import br.com.xpinc.stock.widget.overview.model.OverviewInfoView;
import br.com.xpinc.stock.widget.overview.model.OverviewItem;
import br.com.xpinc.stock.widget.xpviewcomponents.extensions.SomaToolbarExtensionsKt;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.internal.gtm.zzqq;
import com.google.android.gms.wallet.WalletConstants;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toggles.SomaSwitchText;
import com.xpinc.soma.toggles.SwitchTextListener;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import io.grpc.SynchronizationContext;
import java.io.Serializable;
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
import org.bouncycastle.crypto.signers.Ed25519ctxSigner;
import org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 R2\u00020\u0001:\u0001RB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u0019\u0010\u0012\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u0003J5\u0010\f\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020%0$2\b\u0010'\u001a\u0004\u0018\u00010&2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060(H\u0002¢\u0006\u0004\b\f\u0010*J\r\u0010+\u001a\u00020\u0006¢\u0006\u0004\b+\u0010\u0003J\r\u0010,\u001a\u00020\u0006¢\u0006\u0004\b,\u0010\u0003J%\u0010\u0010\u001a\u00020\u00062\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020.0-j\b\u0012\u0004\u0012\u00020.`/¢\u0006\u0004\b\u0010\u00100J\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u000201H\u0002¢\u0006\u0004\b\u0010\u00102J\u001d\u00103\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060(H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u0010\u0003J\u000f\u00106\u001a\u00020\u0006H\u0002¢\u0006\u0004\b6\u0010\u0003J\u000f\u00107\u001a\u00020\u0006H\u0002¢\u0006\u0004\b7\u0010\u0003J\u000f\u00108\u001a\u00020\u0006H\u0002¢\u0006\u0004\b8\u0010\u0003J\u000f\u00103\u001a\u00020\u0006H\u0002¢\u0006\u0004\b3\u0010\u0003J\u000f\u00109\u001a\u00020\u0006H\u0002¢\u0006\u0004\b9\u0010\u0003J\u001d\u0010\u0010\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060(H\u0002¢\u0006\u0004\b\u0010\u00104J\u000f\u0010:\u001a\u00020\u0006H\u0002¢\u0006\u0004\b:\u0010\u0003J)\u0010<\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020;2\u0006\u0010'\u001a\u00020;2\b\u0010)\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0006H\u0002¢\u0006\u0004\b>\u0010\u0003J\u000f\u0010?\u001a\u00020\u0006H\u0002¢\u0006\u0004\b?\u0010\u0003J\u000f\u0010@\u001a\u00020\u0006H\u0002¢\u0006\u0004\b@\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\rH\u0002¢\u0006\u0004\b\n\u0010\u000fJ\u000f\u0010A\u001a\u00020\u0006H\u0002¢\u0006\u0004\bA\u0010\u0003R\u001b\u0010:\u001a\u00020B8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010C\u001a\u0004\b\u000e\u0010DR\"\u0010F\u001a\u00020E8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0016\u0010\f\u001a\u00020L8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010MR\u0018\u0010\n\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\n\u0010OR\u0016\u0010\u0010\u001a\u00020P8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u000e\u0010Q"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/presentation/view/StockBaseTradeActivity;", "Lbr/com/xpinc/mobile/commons/linkhandler/base/BaseMvvmActivityWithLinkHandler;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "WakelockPlusApiCompanion", "IsEnabledMessage", "ICustomTabsServiceDefault", "IsEnabledMessageCompanion", "", "FlutterError", "(Ljava/lang/String;)V", "ColorUtils", "Landroid/content/Intent;", "startActivity", "(Landroid/content/Intent;)V", "finish", "onBackPressed", "Landroid/view/Menu;", "", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "CoroutineDebuggingKt", "_CREATION", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ArtificialStackFrames", "WakelockPlusApiCodec", "WakelockPlusApiCompanioncodec2", "", "Lbr/com/xpinc/stock/widget/overview/model/OverviewItem;", "Lbr/com/xpinc/stock/widget/overview/model/OverviewInfoView;", "p1", "Lkotlin/Function0;", "p2", "(Ljava/util/List;Lbr/com/xpinc/stock/widget/overview/model/OverviewInfoView;Lkotlin/jvm/functions/Function0;)V", "ICustomTabsCallback_Parcel", "ICustomTabsService", "Ljava/util/ArrayList;", "Lbr/com/xpinc/stock/widget/feedback/model/FeedbackInfo;", "Lkotlin/collections/ColorUtilsCompanion;", "(Ljava/util/ArrayList;)V", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "(Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;)V", "ToggleMessage", "(Lkotlin/jvm/functions/Function0;)V", "_BOUNDARY", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Messages_gKt", "ToggleMessageCompanion", "ICustomTabsCallback", "ColorUtilsCompanion", "", "onActivityResult", "(IILandroid/content/Intent;)V", "ICustomTabsCallbackStub", "ICustomTabsCallbackStubProxy", "ICustomTabsCallbackDefault", "WakelockPlusApi", "Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockBaseTradeViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockBaseTradeViewModel;", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "flutterCrossingManager", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "getFlutterCrossingManager", "()Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "setFlutterCrossingManager", "(Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;)V", "", "J", "Lbr/com/xpinc/stock/widget/overview/Overview;", "Lbr/com/xpinc/stock/widget/overview/Overview;", "Lbr/com/xpinc/stock/trading/databinding/ActivityStockBaseTradeBinding;", "Lbr/com/xpinc/stock/trading/databinding/ActivityStockBaseTradeBinding;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockBaseTradeActivity extends BaseMvvmActivityWithLinkHandler {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.property1(new PropertyReference1Impl(StockBaseTradeActivity.class, "vm", "getVm()Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockBaseTradeViewModel;", 0))};

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ActivityStockBaseTradeBinding ColorUtils;
    private Overview IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtilsCompanion;

    @Inject
    public FlutterCrossingManager flutterCrossingManager;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = i7 | i3;
        int i9 = ~(i8 | i5);
        int i10 = (~i5) | (~((~i3) | i2));
        int i11 = (~(i5 | i3)) | (~(i7 | i5)) | (~i8);
        int i12 = i2 + i3 + i + ((-953487067) * i6) + ((-1992133889) * i4);
        int i13 = i12 * i12;
        int i14 = (1737059190 * i2) + 1765277696 + (1051104396 * i3) + (i9 * (-342977397)) + (342977397 * i10) + ((-342977397) * i11) + (1394081792 * i) + ((-1703411712) * i6) + (1961361408 * i4) + (907935744 * i13);
        int i15 = ((i2 * 272661978) - 2115615402) + (i3 * 272662804) + (i9 * WalletConstants.ERROR_CODE_UNKNOWN) + (i10 * (-413)) + (i11 * WalletConstants.ERROR_CODE_UNKNOWN) + (i * 272662391) + (i6 * 2077717299) + (i4 * 1957688713) + (i13 * 166854656);
        switch (i14 + (i15 * i15 * (-213778432))) {
            case 1:
                return ColorUtils(objArr);
            case 2:
                return IsEnabledMessageCompanion(objArr);
            case 3:
                StockBaseTradeActivity stockBaseTradeActivity = (StockBaseTradeActivity) objArr[0];
                View view = (View) objArr[1];
                int i16 = 2 % 2;
                int i17 = ToggleMessage + 15;
                WakelockPlusApiCompanion = i17 % 128;
                int i18 = i17 % 2;
                ColorUtils(stockBaseTradeActivity, view);
                int i19 = WakelockPlusApiCompanion + 51;
                ToggleMessage = i19 % 128;
                int i20 = i19 % 2;
                return null;
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return FlutterError(objArr);
            case 6:
                return Messages_gKt(objArr);
            case 7:
                return ToggleMessageCompanion(objArr);
            case 8:
                return WakelockPlusApiCompanion(objArr);
            case 9:
                return WakelockPlusApi(objArr);
            case 10:
                return ToggleMessage(objArr);
            case 11:
                return WakelockPlusApiCodec(objArr);
            case 12:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            case 13:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 14:
                return ArtificialStackFrames(objArr);
            case 15:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            case 16:
                StockBaseTradeActivity stockBaseTradeActivity2 = (StockBaseTradeActivity) objArr[0];
                final Function0 function0 = (Function0) objArr[1];
                int i21 = 2 % 2;
                Intrinsics.checkNotNullParameter(stockBaseTradeActivity2, "");
                Intrinsics.checkNotNullParameter(function0, "");
                stockBaseTradeActivity2.ColorUtils(new Function0() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity$$ExternalSyntheticLambda18
                    private static int ColorUtilsCompanion = 0;
                    private static int IsEnabledMessage = 1;

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        int i22 = 2 % 2;
                        int i23 = ColorUtilsCompanion + 49;
                        IsEnabledMessage = i23 % 128;
                        if (i23 % 2 == 0) {
                            unit = (Unit) StockBaseTradeActivity.IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 908103375, new Object[]{function0}, -908103369, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
                            int i24 = 11 / 0;
                        } else {
                            unit = (Unit) StockBaseTradeActivity.IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 908103375, new Object[]{function0}, -908103369, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
                        }
                        int i25 = IsEnabledMessage + 119;
                        ColorUtilsCompanion = i25 % 128;
                        int i26 = i25 % 2;
                        return unit;
                    }
                });
                int i22 = WakelockPlusApiCompanion + 67;
                ToggleMessage = i22 % 128;
                int i23 = i22 % 2;
                return null;
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    public StockBaseTradeActivity() {
        final StockBaseTradeActivity stockBaseTradeActivity = this;
        this.ColorUtilsCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(StockBaseTradeViewModel.class), stockBaseTradeActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtils + 103;
                FlutterError = i2 % 128;
                Object obj = null;
                if (i2 % 2 == 0) {
                    stockBaseTradeActivity.getVmFactory();
                    throw null;
                }
                DaggerViewModelFactory vmFactory = stockBaseTradeActivity.getVmFactory();
                int i3 = ColorUtils + 37;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    return vmFactory;
                }
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 53;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    return ColorUtilsCompanion();
                }
                ColorUtilsCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    public static final /* synthetic */ StockBaseTradeViewModel ToggleMessageCompanion(StockBaseTradeActivity stockBaseTradeActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        StockBaseTradeViewModel stockBaseTradeViewModelFlutterError = stockBaseTradeActivity.FlutterError();
        if (i3 != 0) {
            int i4 = 85 / 0;
        }
        int i5 = ToggleMessage + 95;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return stockBaseTradeViewModelFlutterError;
    }

    public static final /* synthetic */ ActivityStockBaseTradeBinding WakelockPlusApi(StockBaseTradeActivity stockBaseTradeActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 41;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding = stockBaseTradeActivity.ColorUtils;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 107;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return activityStockBaseTradeBinding;
    }

    static {
        int i = Messages_gKt + 55;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private final StockBaseTradeViewModel FlutterError() {
        ViewModelDelegate viewModelDelegate;
        StockBaseTradeActivity stockBaseTradeActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ToggleMessage + 109;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            viewModelDelegate = this.ColorUtilsCompanion;
            stockBaseTradeActivity = this;
            kProperty = ColorUtilsCompanion[1];
        } else {
            viewModelDelegate = this.ColorUtilsCompanion;
            stockBaseTradeActivity = this;
            kProperty = ColorUtilsCompanion[0];
        }
        StockBaseTradeViewModel stockBaseTradeViewModel = (StockBaseTradeViewModel) viewModelDelegate.FlutterError(stockBaseTradeActivity, kProperty);
        int i3 = ToggleMessage + 69;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return stockBaseTradeViewModel;
    }

    public final FlutterCrossingManager getFlutterCrossingManager() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 81;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        FlutterCrossingManager flutterCrossingManager = this.flutterCrossingManager;
        if (flutterCrossingManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 79;
        int i6 = i5 % 128;
        ToggleMessage = i6;
        int i7 = i5 % 2;
        int i8 = i6 + 57;
        WakelockPlusApiCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            return flutterCrossingManager;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        super.onCreate(p0);
        ActivityStockBaseTradeBinding activityStockBaseTradeBindingIsEnabledMessageCompanion = ActivityStockBaseTradeBinding.IsEnabledMessageCompanion(getLayoutInflater());
        this.ColorUtils = activityStockBaseTradeBindingIsEnabledMessageCompanion;
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding = null;
        if (activityStockBaseTradeBindingIsEnabledMessageCompanion == null) {
            int i2 = WakelockPlusApiCompanion + 7;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 20 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            int i4 = WakelockPlusApiCompanion + 87;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            activityStockBaseTradeBindingIsEnabledMessageCompanion = null;
        }
        setContentView(activityStockBaseTradeBindingIsEnabledMessageCompanion.getRoot());
        getLifecycle().addObserver(FlutterError());
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding2 = this.ColorUtils;
        if (activityStockBaseTradeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = ToggleMessage + 15;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
            activityStockBaseTradeBinding2 = null;
        }
        activityStockBaseTradeBinding2.setLifecycleOwner(this);
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding3 = this.ColorUtils;
        if (activityStockBaseTradeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityStockBaseTradeBinding = activityStockBaseTradeBinding3;
        }
        SomaToolbar somaToolbar = activityStockBaseTradeBinding.ICustomTabsServiceDefault;
        Intrinsics.checkNotNullExpressionValue(somaToolbar, "");
        String string = getString(R.string.MediaBrowserCompatItemCallback);
        Intrinsics.checkNotNullExpressionValue(string, "");
        SomaToolbarExtensionsKt.FlutterError(somaToolbar, this, string, false, 4);
        WakelockPlusApiCompanion();
        IsEnabledMessage(StockTrade.ColorUtils(), 484968241, new Object[]{this}, -484968229, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
    }

    private static final Unit ColorUtils(final StockBaseTradeActivity stockBaseTradeActivity, StockTradeState stockTradeState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeActivity, "");
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding = null;
        if (!(!Intrinsics.areEqual(stockTradeState, StockTradeState.Loading.INSTANCE))) {
            int i2 = WakelockPlusApiCompanion + 71;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            ActivityStockBaseTradeBinding activityStockBaseTradeBinding2 = stockBaseTradeActivity.ColorUtils;
            if (activityStockBaseTradeBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockBaseTradeBinding2 = null;
            }
            LinearLayout linearLayout = activityStockBaseTradeBinding2.Messages_gKt;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "");
            ExtentionsKt.FlutterError(linearLayout);
            ActivityStockBaseTradeBinding activityStockBaseTradeBinding3 = stockBaseTradeActivity.ColorUtils;
            if (activityStockBaseTradeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockBaseTradeBinding3 = null;
            }
            ConstraintLayout constraintLayout = activityStockBaseTradeBinding3.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
            ExtentionsKt.FlutterError(constraintLayout);
            ActivityStockBaseTradeBinding activityStockBaseTradeBinding4 = stockBaseTradeActivity.ColorUtils;
            if (activityStockBaseTradeBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockBaseTradeBinding4 = null;
            }
            activityStockBaseTradeBinding4.ArtificialStackFrames.ColorUtils();
            ActivityStockBaseTradeBinding activityStockBaseTradeBinding5 = stockBaseTradeActivity.ColorUtils;
            if (activityStockBaseTradeBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityStockBaseTradeBinding = activityStockBaseTradeBinding5;
            }
            SomaButton somaButton = activityStockBaseTradeBinding.FlutterError;
            Intrinsics.checkNotNullExpressionValue(somaButton, "");
            ExtentionsKt.FlutterError(somaButton);
        } else if (stockTradeState instanceof StockTradeState.Success) {
            ActivityStockBaseTradeBinding activityStockBaseTradeBinding6 = stockBaseTradeActivity.ColorUtils;
            if (activityStockBaseTradeBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockBaseTradeBinding6 = null;
            }
            ConstraintLayout constraintLayout2 = activityStockBaseTradeBinding6.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNullExpressionValue(constraintLayout2, "");
            ExtentionsKt.FlutterError(constraintLayout2);
            stockBaseTradeActivity.ICustomTabsServiceDefault();
            ActivityStockBaseTradeBinding activityStockBaseTradeBinding7 = stockBaseTradeActivity.ColorUtils;
            if (activityStockBaseTradeBinding7 == null) {
                int i4 = ToggleMessage + 89;
                WakelockPlusApiCompanion = i4 % 128;
                int i5 = i4 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityStockBaseTradeBinding = activityStockBaseTradeBinding7;
            }
            activityStockBaseTradeBinding.ArtificialStackFrames.ColorUtilsCompanion();
            ActivityExtensionsKt.ColorUtilsCompanion(stockBaseTradeActivity, 1000L, new Function0() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity$$ExternalSyntheticLambda8
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i6 = 2 % 2;
                    int i7 = ColorUtils + 9;
                    IsEnabledMessage = i7 % 128;
                    int i8 = i7 % 2;
                    StockBaseTradeActivity stockBaseTradeActivity2 = this.IsEnabledMessageCompanion;
                    if (i8 == 0) {
                        return StockBaseTradeActivity.Messages_gKt(stockBaseTradeActivity2);
                    }
                    StockBaseTradeActivity.Messages_gKt(stockBaseTradeActivity2);
                    throw null;
                }
            });
            int i6 = ToggleMessage + 39;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
        } else {
            if (!Intrinsics.areEqual(stockTradeState, StockTradeState.Error.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            ActivityStockBaseTradeBinding activityStockBaseTradeBinding8 = stockBaseTradeActivity.ColorUtils;
            if (activityStockBaseTradeBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockBaseTradeBinding8 = null;
            }
            LinearLayout linearLayout2 = activityStockBaseTradeBinding8.Messages_gKt;
            Intrinsics.checkNotNullExpressionValue(linearLayout2, "");
            ExtentionsKt.FlutterError(linearLayout2);
            ActivityStockBaseTradeBinding activityStockBaseTradeBinding9 = stockBaseTradeActivity.ColorUtils;
            if (activityStockBaseTradeBinding9 == null) {
                int i8 = WakelockPlusApiCompanion + 55;
                ToggleMessage = i8 % 128;
                int i9 = i8 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockBaseTradeBinding9 = null;
            }
            ConstraintLayout constraintLayout3 = activityStockBaseTradeBinding9.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNullExpressionValue(constraintLayout3, "");
            br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{constraintLayout3}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
            ActivityStockBaseTradeBinding activityStockBaseTradeBinding10 = stockBaseTradeActivity.ColorUtils;
            if (activityStockBaseTradeBinding10 == null) {
                int i10 = WakelockPlusApiCompanion + 117;
                ToggleMessage = i10 % 128;
                int i11 = i10 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockBaseTradeBinding10 = null;
            }
            activityStockBaseTradeBinding10.ToggleMessageCompanion.setFeedbackMessageIconAction(new Function0() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity$$ExternalSyntheticLambda9
                private static int ColorUtils = 1;
                private static int ColorUtilsCompanion;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit unitFlutterError;
                    int i12 = 2 % 2;
                    int i13 = ColorUtils + 93;
                    ColorUtilsCompanion = i13 % 128;
                    if (i13 % 2 != 0) {
                        unitFlutterError = StockBaseTradeActivity.FlutterError(this.FlutterError);
                        int i14 = 34 / 0;
                    } else {
                        unitFlutterError = StockBaseTradeActivity.FlutterError(this.FlutterError);
                    }
                    int i15 = ColorUtils + 107;
                    ColorUtilsCompanion = i15 % 128;
                    int i16 = i15 % 2;
                    return unitFlutterError;
                }
            });
            ActivityStockBaseTradeBinding activityStockBaseTradeBinding11 = stockBaseTradeActivity.ColorUtils;
            if (activityStockBaseTradeBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockBaseTradeBinding11 = null;
            }
            activityStockBaseTradeBinding11.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity$$ExternalSyntheticLambda10
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i12 = 2 % 2;
                    int i13 = IsEnabledMessage + 9;
                    ColorUtils = i13 % 128;
                    int i14 = i13 % 2;
                    StockBaseTradeActivity.IsEnabledMessage(this.IsEnabledMessageCompanion, view);
                    int i15 = ColorUtils + 111;
                    IsEnabledMessage = i15 % 128;
                    int i16 = i15 % 2;
                }
            });
            ActivityStockBaseTradeBinding activityStockBaseTradeBinding12 = stockBaseTradeActivity.ColorUtils;
            if (activityStockBaseTradeBinding12 == null) {
                int i12 = ToggleMessage + 113;
                WakelockPlusApiCompanion = i12 % 128;
                if (i12 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    activityStockBaseTradeBinding.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockBaseTradeBinding12 = null;
            }
            activityStockBaseTradeBinding12.ArtificialStackFrames.ColorUtilsCompanion();
            ActivityStockBaseTradeBinding activityStockBaseTradeBinding13 = stockBaseTradeActivity.ColorUtils;
            if (activityStockBaseTradeBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityStockBaseTradeBinding = activityStockBaseTradeBinding13;
            }
            SomaButton somaButton2 = activityStockBaseTradeBinding.FlutterError;
            Intrinsics.checkNotNullExpressionValue(somaButton2, "");
            ExtentionsKt.FlutterError(somaButton2);
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockBaseTradeActivity stockBaseTradeActivity = (StockBaseTradeActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeActivity, "");
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding = stockBaseTradeActivity.ColorUtils;
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding2 = null;
        if (activityStockBaseTradeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockBaseTradeBinding = null;
        }
        SomaButton somaButton = activityStockBaseTradeBinding.FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaButton, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaButton}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding3 = stockBaseTradeActivity.ColorUtils;
        if (activityStockBaseTradeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityStockBaseTradeBinding2 = activityStockBaseTradeBinding3;
        }
        LinearLayout linearLayout = activityStockBaseTradeBinding2.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{linearLayout}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 115;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda1(StockBaseTradeActivity stockBaseTradeActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 111;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeActivity, "");
        stockBaseTradeActivity.FlutterError().IPostMessageService();
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 9;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 15 / 0;
        }
        return unit;
    }

    private static final void WakelockPlusApiCodec(StockBaseTradeActivity stockBaseTradeActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeActivity, "");
        stockBaseTradeActivity.FlutterError().IPostMessageService();
        int i4 = WakelockPlusApiCompanion + 57;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object WakelockPlusApiCompanion(java.lang.Object[] r7) {
        /*
            r0 = 0
            r1 = r7[r0]
            br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity r1 = (br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity) r1
            r2 = 1
            r7 = r7[r2]
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockTradeConnectionState r7 = (br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockTradeConnectionState) r7
            r3 = 2
            int r4 = r3 % r3
            int r4 = br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity.ToggleMessage
            int r4 = r4 + 49
            int r5 = r4 % 128
            br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity.WakelockPlusApiCompanion = r5
            int r4 = r4 % r3
            java.lang.String r5 = ""
            if (r4 != 0) goto L27
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r5)
            boolean r4 = r7 instanceof br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockTradeConnectionState.Connecting
            r6 = 76
            int r6 = r6 / r0
            r0 = r4 ^ 1
            if (r0 == 0) goto L2e
            goto L48
        L27:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r5)
            boolean r0 = r7 instanceof br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockTradeConnectionState.Connecting
            if (r0 == 0) goto L48
        L2e:
            int r7 = br.com.xpinc.stock.trading.R.string.ColorUtils
            java.lang.String r7 = r1.getString(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r5)
            r1.FlutterError(r7)
            int r7 = br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity.ToggleMessage
            int r7 = r7 + 109
            int r0 = r7 % 128
            br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity.WakelockPlusApiCompanion = r0
            int r7 = r7 % r3
            if (r7 != 0) goto L6c
            r7 = 5
            int r7 = r7 % r3
            goto L6c
        L48:
            boolean r0 = r7 instanceof br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockTradeConnectionState.Disconnected
            if (r0 == 0) goto L59
            int r7 = br.com.xpinc.stock.trading.R.string.IsEnabledMessage
            java.lang.String r7 = r1.getString(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r5)
            r1.FlutterError(r7)
            goto L6c
        L59:
            boolean r7 = r7 instanceof br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockTradeConnectionState.Connected
            if (r7 == 0) goto L7f
            int r7 = br.com.xpinc.stock.trading.R.string.ColorUtilsCompanion
            java.lang.String r7 = r1.getString(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r5)
            r1.FlutterError(r7)
            r1.ColorUtils()
        L6c:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            int r0 = br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity.ToggleMessage
            int r0 = r0 + 121
            int r1 = r0 % 128
            br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity.WakelockPlusApiCompanion = r1
            int r0 = r0 % r3
            if (r0 == 0) goto L7a
            return r7
        L7a:
            r7 = 0
            r7.hashCode()
            throw r7
        L7f:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity.WakelockPlusApiCompanion(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044 A[PHI: r4
      0x0044: PHI (r4v2 br.com.xpinc.stock.widget.overview.Overview) = (r4v1 br.com.xpinc.stock.widget.overview.Overview), (r4v3 br.com.xpinc.stock.widget.overview.Overview) binds: [B:15:0x0042, B:12:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtilsCompanion(br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity r4, br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockTradeSendOrderState r5) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity.ColorUtilsCompanion(br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity, br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockTradeSendOrderState):kotlin.Unit");
    }

    private static final Unit ColorUtils(StockBaseTradeActivity stockBaseTradeActivity, Unit unit) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 115;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeActivity, "");
        Intrinsics.checkNotNullParameter(unit, "");
        stockBaseTradeActivity.WakelockPlusApi();
        Unit unit2 = Unit.INSTANCE;
        int i4 = ToggleMessage + 45;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit2;
    }

    private static final Unit ColorUtilsCompanion(StockBaseTradeActivity stockBaseTradeActivity, StockBaseTradeTypeEnum stockBaseTradeTypeEnum) {
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeActivity, "");
        stockBaseTradeActivity.IsEnabledMessageCompanion();
        if (stockBaseTradeTypeEnum == null) {
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$0[stockBaseTradeTypeEnum.ordinal()];
            int i3 = WakelockPlusApiCompanion + 65;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
        }
        if (i == 1) {
            IsEnabledMessage(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.search_menu_title).substring(1, 2).codePointAt(0) - 849211725, -82801118, new Object[]{stockBaseTradeActivity, StockTypeEnum.marketTrading.toString()}, 82801125, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
        } else if (i != 2) {
            int i5 = ToggleMessage + 71;
            WakelockPlusApiCompanion = i5 % 128;
            if (i5 % 2 != 0 ? i == 3 : i == 5) {
                stockBaseTradeActivity.ICustomTabsCallbackDefault();
            } else if (i == 4) {
                stockBaseTradeActivity._CREATION();
            } else if (i == 5) {
                stockBaseTradeActivity.ArtificialStackFrames();
                int i6 = WakelockPlusApiCompanion + 31;
                ToggleMessage = i6 % 128;
                int i7 = i6 % 2;
            }
        } else if (stockBaseTradeActivity.FlutterError().ICustomTabsCallback()) {
            IsEnabledMessage(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.search_menu_title).substring(1, 2).codePointAt(0) - 849211725, -82801118, new Object[]{stockBaseTradeActivity, StockTypeEnum.simpleTrading.toString()}, 82801125, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
        } else {
            stockBaseTradeActivity.WakelockPlusApiCompanioncodec2();
        }
        return Unit.INSTANCE;
    }

    private static final Unit FlutterError(StockBaseTradeActivity stockBaseTradeActivity, TermTradeState termTradeState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeActivity, "");
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding = null;
        if (termTradeState instanceof TermTradeState.EnableSendButton) {
            int i2 = WakelockPlusApiCompanion;
            int i3 = i2 + 53;
            ToggleMessage = i3 % 128;
            if (i3 % 2 != 0) {
                ActivityStockBaseTradeBinding activityStockBaseTradeBinding2 = stockBaseTradeActivity.ColorUtils;
                activityStockBaseTradeBinding.hashCode();
                throw null;
            }
            ActivityStockBaseTradeBinding activityStockBaseTradeBinding3 = stockBaseTradeActivity.ColorUtils;
            if (activityStockBaseTradeBinding3 == null) {
                int i4 = i2 + 31;
                ToggleMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    activityStockBaseTradeBinding.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityStockBaseTradeBinding = activityStockBaseTradeBinding3;
            }
            activityStockBaseTradeBinding.FlutterError.setEnabled(((TermTradeState.EnableSendButton) termTradeState).IsEnabledMessage());
        } else if (Intrinsics.areEqual(termTradeState, TermTradeState.ScrollToTop.INSTANCE)) {
            ActivityStockBaseTradeBinding activityStockBaseTradeBinding4 = stockBaseTradeActivity.ColorUtils;
            if (activityStockBaseTradeBinding4 == null) {
                int i5 = WakelockPlusApiCompanion + 39;
                ToggleMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    activityStockBaseTradeBinding.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityStockBaseTradeBinding = activityStockBaseTradeBinding4;
            }
            NestedScrollView nestedScrollView = activityStockBaseTradeBinding.CoroutineDebuggingKt;
            nestedScrollView.ColorUtils(0 - nestedScrollView.getScrollX(), 0 - nestedScrollView.getScrollY(), 250, false);
        } else if (termTradeState instanceof TermTradeState.UpdateQuantity) {
            int i6 = ToggleMessage + 97;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
            stockBaseTradeActivity.FlutterError().IsEnabledMessageCompanion().setValue(Double.valueOf(((TermTradeState.UpdateQuantity) termTradeState).IsEnabledMessage()));
        }
        return Unit.INSTANCE;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        StockBaseTradeActivity stockBaseTradeActivity = this;
        FlutterError().WakelockPlusApiCompanionExternalSyntheticLambda0().observe(stockBaseTradeActivity, new StockBaseTradeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity$$ExternalSyntheticLambda19
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 15;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StockBaseTradeActivity.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (StockTradeState) obj);
                int i5 = ColorUtils + 121;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }));
        FlutterError().ArtificialStackFrames().observe(stockBaseTradeActivity, new StockBaseTradeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity$$ExternalSyntheticLambda20
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 35;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockBaseTradeActivity stockBaseTradeActivity2 = this.IsEnabledMessageCompanion;
                StockTradeConnectionState stockTradeConnectionState = (StockTradeConnectionState) obj;
                if (i4 == 0) {
                    return StockBaseTradeActivity.FlutterError(stockBaseTradeActivity2, stockTradeConnectionState);
                }
                StockBaseTradeActivity.FlutterError(stockBaseTradeActivity2, stockTradeConnectionState);
                throw null;
            }
        }));
        FlutterError().WakelockPlusApiCompanionExternalSyntheticLambda1().observe(stockBaseTradeActivity, new StockBaseTradeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity$$ExternalSyntheticLambda21
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 109;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StockBaseTradeActivity.IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 73344280, new Object[]{this.ColorUtilsCompanion, (StockTradeSendOrderState) obj}, -73344269, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
                int i5 = IsEnabledMessage + 43;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        }));
        FlutterError().WakelockPlusApiCompanioncodec2().observe(stockBaseTradeActivity, new StockBaseTradeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 115;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StockBaseTradeActivity.IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -1604740652, new Object[]{this.ColorUtilsCompanion, (Unit) obj}, 1604740666, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
                int i5 = IsEnabledMessage + 13;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 34 / 0;
                }
                return unit;
            }
        }));
        FlutterError().IsEnabledMessage().observe(stockBaseTradeActivity, new StockBaseTradeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 79;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StockBaseTradeActivity.IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -1620838875, new Object[]{this.ColorUtilsCompanion, (StockBaseTradeTypeEnum) obj}, 1620838877, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
                int i5 = IsEnabledMessage + 103;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        ((MutableLiveData) StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), 1277545808, -1277545784, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{FlutterError()}, zzqq.ColorUtilsCompanion())).observe(stockBaseTradeActivity, new StockBaseTradeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 67;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unit = (Unit) StockBaseTradeActivity.IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 1553615399, new Object[]{this.ColorUtils, (TermTradeState) obj}, -1553615395, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
                int i4 = FlutterError + 1;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        }));
        ((MutableLiveData) StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), 550595460, -550595437, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{FlutterError()}, zzqq.ColorUtilsCompanion())).observe(stockBaseTradeActivity, new StockBaseTradeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 49;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockBaseTradeActivity.IsEnabledMessage(this.IsEnabledMessage, (StopTradeState) obj);
                int i5 = ColorUtilsCompanion + 33;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessage;
                }
                throw null;
            }
        }));
        int i2 = ToggleMessage + 33;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(StockBaseTradeActivity stockBaseTradeActivity, StopTradeState stopTradeState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeActivity, "");
        if (!Intrinsics.areEqual(stopTradeState, StopTradeState.Loading.INSTANCE) && !Intrinsics.areEqual(stopTradeState, StopTradeState.Error.INSTANCE) && !Intrinsics.areEqual(stopTradeState, StopTradeState.ErrorTimeout.INSTANCE)) {
            int i2 = ToggleMessage;
            int i3 = i2 + 101;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                boolean z = stopTradeState instanceof StopTradeState.UpdateQuantity;
                throw null;
            }
            if (stopTradeState instanceof StopTradeState.UpdateQuantity) {
                int i4 = i2 + 125;
                WakelockPlusApiCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    stockBaseTradeActivity.FlutterError()._BOUNDARY().setValue(Double.valueOf(((StopTradeState.UpdateQuantity) stopTradeState).ColorUtils()));
                    int i5 = 91 / 0;
                } else {
                    stockBaseTradeActivity.FlutterError()._BOUNDARY().setValue(Double.valueOf(((StopTradeState.UpdateQuantity) stopTradeState).ColorUtils()));
                }
            }
        }
        Unit unit = Unit.INSTANCE;
        int i6 = ToggleMessage + 117;
        WakelockPlusApiCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 37 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        StockBaseTradeActivity stockBaseTradeActivity = (StockBaseTradeActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 39;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        stockBaseTradeActivity._BOUNDARY();
        int i4 = WakelockPlusApiCompanion + 33;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private final void ICustomTabsServiceDefault() {
        int i = 2 % 2;
        ToggleMessageCompanion();
        ICustomTabsCallback();
        StockBaseTradeTypeEnum value = FlutterError().IsEnabledMessage().getValue();
        int i2 = value == null ? -1 : WhenMappings.$EnumSwitchMapping$0[value.ordinal()];
        Object obj = null;
        if (i2 == 2) {
            IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -555650755, new Object[]{this}, 555650755, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.call_notification_answer_video_action).substring(2, 5).length() - 1087374019, StockTrade.ColorUtils(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
            return;
        }
        if (i2 == 4) {
            CoroutineDebuggingKt();
            return;
        }
        if (i2 != 5) {
            int i3 = WakelockPlusApiCompanion + 117;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
            return;
        }
        WakelockPlusApiCodec();
        int i5 = WakelockPlusApiCompanion + 59;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessageCompanion() {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity.IsEnabledMessageCompanion():void");
    }

    private final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 67;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding = this.ColorUtils;
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding2 = null;
        if (activityStockBaseTradeBinding == null) {
            int i5 = i2 + 49;
            ToggleMessage = i5 % 128;
            if (i5 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockBaseTradeBinding = null;
        }
        activityStockBaseTradeBinding.WakelockPlusApiCompanionExternalSyntheticLambda0.setStatusText(p0);
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding3 = this.ColorUtils;
        if (activityStockBaseTradeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityStockBaseTradeBinding2 = activityStockBaseTradeBinding3;
        }
        activityStockBaseTradeBinding2.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils();
        int i6 = ToggleMessage + 55;
        WakelockPlusApiCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 13;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding = this.ColorUtils;
        if (activityStockBaseTradeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApiCompanion + 23;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            activityStockBaseTradeBinding = null;
        }
        activityStockBaseTradeBinding.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils(1000L);
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            super.startActivity(p0);
            overridePendingTransition(br.com.xpinc.stock.shared.R.anim.ColorUtilsCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion);
            int i3 = 33 / 0;
        } else {
            super.startActivity(p0);
            overridePendingTransition(br.com.xpinc.stock.shared.R.anim.ColorUtilsCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion);
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 101;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.finish();
        overridePendingTransition(br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessage);
        int i4 = WakelockPlusApiCompanion + 103;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        finish();
        if (i3 != 0) {
            throw null;
        }
        int i4 = ToggleMessage + 85;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 28 / 0;
        }
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        getMenuInflater().inflate(R.menu.IsEnabledMessage, p0);
        if (FlutterError().ICustomTabsCallbackStubProxy()) {
            return true;
        }
        p0.findItem(R.id.IsEnabledMessageCompanion).setVisible(false);
        int i4 = ToggleMessage + 27;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        int itemId = item.getItemId();
        if (itemId == R.id.ColorUtilsCompanion) {
            int i2 = WakelockPlusApiCompanion + 97;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            StockTradingFaqActivity.Companion companion = StockTradingFaqActivity.INSTANCE;
            StockBaseTradeActivity stockBaseTradeActivity = this;
            StockBaseTradeTypeEnum value = FlutterError().IsEnabledMessage().getValue();
            if (value == null) {
                int i4 = WakelockPlusApiCompanion + 101;
                ToggleMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    value = StockBaseTradeTypeEnum.SIMPLE_TRADING;
                    int i5 = 50 / 0;
                } else {
                    value = StockBaseTradeTypeEnum.SIMPLE_TRADING;
                }
            }
            startActivity(StockTradingFaqActivity.Companion.IsEnabledMessageCompanion(stockBaseTradeActivity, value.name()));
        } else if (itemId == R.id.IsEnabledMessageCompanion) {
            FlutterCrossingManager.DefaultImpls.crossToFlutter$default(getFlutterCrossingManager(), this, StocksFlutterRoutes.StocksTradingSettings.INSTANCE.IsEnabledMessageCompanion(), false, 4, null);
            int i6 = ToggleMessage + 121;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
        } else if (itemId == 16908332) {
            onBackPressed();
        }
        return super.onOptionsItemSelected(item);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void CoroutineDebuggingKt() {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity.CoroutineDebuggingKt():void");
    }

    private final void _CREATION() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding = this.ColorUtils;
        if (activityStockBaseTradeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ToggleMessage + 27;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            activityStockBaseTradeBinding = null;
        }
        SomaTextView somaTextView = activityStockBaseTradeBinding._BOUNDARY;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaTextView}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils);
        CoroutineDebuggingKt();
        StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), 808540721, -808540711, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{FlutterError()}, zzqq.ColorUtilsCompanion());
        ToggleMessage(new Function0() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 119;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                Unit unitWakelockPlusApiCompanion = StockBaseTradeActivity.WakelockPlusApiCompanion(this.ColorUtils);
                int i9 = ColorUtilsCompanion + 35;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    return unitWakelockPlusApiCompanion;
                }
                throw null;
            }
        });
    }

    private static final Unit CoroutineDebuggingKt(StockBaseTradeActivity stockBaseTradeActivity) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockBaseTradeActivity, "");
            ((MutableLiveData) StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), 1277545808, -1277545784, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{stockBaseTradeActivity.FlutterError()}, zzqq.ColorUtilsCompanion())).setValue(TermTradeState.ShowOverview.INSTANCE);
            unit = Unit.INSTANCE;
            int i3 = 61 / 0;
        } else {
            Intrinsics.checkNotNullParameter(stockBaseTradeActivity, "");
            ((MutableLiveData) StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), 1277545808, -1277545784, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{stockBaseTradeActivity.FlutterError()}, zzqq.ColorUtilsCompanion())).setValue(TermTradeState.ShowOverview.INSTANCE);
            unit = Unit.INSTANCE;
        }
        int i4 = ToggleMessage + 41;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtilsCompanion(java.lang.Object[] r22) {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity.ColorUtilsCompanion(java.lang.Object[]):java.lang.Object");
    }

    private final void ArtificialStackFrames() {
        int i = 2 % 2;
        WakelockPlusApiCodec();
        ToggleMessage();
        WakelockPlusApiCompanionExternalSyntheticLambda1();
        ToggleMessage(new Function0() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity$$ExternalSyntheticLambda14
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 13;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StockBaseTradeActivity.ColorUtils(this.IsEnabledMessage);
                int i5 = ColorUtilsCompanion + 95;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        });
        int i2 = WakelockPlusApiCompanion + 39;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit _CREATION(StockBaseTradeActivity stockBaseTradeActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeActivity, "");
        ((MutableLiveData) StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), 550595460, -550595437, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{stockBaseTradeActivity.FlutterError()}, zzqq.ColorUtilsCompanion())).setValue(new StopTradeState.ShowOverview(stockBaseTradeActivity.FlutterError().IEngagementSignalsCallback_Parcel()));
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessage + 115;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 93 / 0;
        }
        return unit;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void WakelockPlusApiCodec() {
        /*
            Method dump skipped, instruction units count: 363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity.WakelockPlusApiCodec():void");
    }

    private final void WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        Object obj = null;
        IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -555650755, new Object[]{this}, 555650755, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.call_notification_answer_video_action).substring(2, 5).length() - 1087374019, StockTrade.ColorUtils(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
        FlutterError().ColorUtils();
        StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), 808540721, -808540711, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{FlutterError()}, zzqq.ColorUtilsCompanion());
        ToggleMessage();
        Messages_gKt();
        WakelockPlusApiCompanionExternalSyntheticLambda1();
        ToggleMessage(new Function0() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity$$ExternalSyntheticLambda17
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 59;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockBaseTradeActivity stockBaseTradeActivity = this.FlutterError;
                if (i4 != 0) {
                    return StockBaseTradeActivity.IsEnabledMessage(stockBaseTradeActivity);
                }
                StockBaseTradeActivity.IsEnabledMessage(stockBaseTradeActivity);
                throw null;
            }
        });
        int i2 = ToggleMessage + 119;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit ICustomTabsCallbackDefault(StockBaseTradeActivity stockBaseTradeActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeActivity, "");
        stockBaseTradeActivity.FlutterError().ICustomTabsServiceStubProxy();
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 23;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        final StockBaseTradeActivity stockBaseTradeActivity = (StockBaseTradeActivity) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeActivity, "");
        stockBaseTradeActivity.IsEnabledMessageCompanion((List<OverviewItem>) StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), 724614850, -724614825, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{stockBaseTradeActivity.FlutterError()}, zzqq.ColorUtilsCompanion()), stockBaseTradeActivity.FlutterError().ToggleMessage(), new Function0() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity$$ExternalSyntheticLambda15
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 73;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StockBaseTradeActivity.IsEnabledMessageCompanion(this.ColorUtils);
                int i5 = IsEnabledMessageCompanion + 93;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessage + 119;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        Function0 function0 = (Function0) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 21;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit ICustomTabsCallback(StockBaseTradeActivity stockBaseTradeActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 89;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeActivity, "");
        StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), 808540721, -808540711, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{stockBaseTradeActivity.FlutterError()}, zzqq.ColorUtilsCompanion());
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 27;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private final void IsEnabledMessageCompanion(List<OverviewItem> p0, OverviewInfoView p1, final Function0<Unit> p2) {
        int i = 2 % 2;
        Overview.Builder builderFlutterError = new Overview.Builder(this).FlutterError(FlutterError().WakelockPlusApi());
        String string = getResources().getString(R.string.ITrustedWebActivityCallback_Parcel);
        Intrinsics.checkNotNullExpressionValue(string, "");
        Overview overviewColorUtilsCompanion = builderFlutterError.IsEnabledMessage(string).IsEnabledMessage().ColorUtils(p1).FlutterError(p0).IsEnabledMessage(new Function0() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity$$ExternalSyntheticLambda12
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 15;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Function0 function0 = p2;
                if (i4 == 0) {
                    return StockBaseTradeActivity.IsEnabledMessageCompanion(function0);
                }
                StockBaseTradeActivity.IsEnabledMessageCompanion(function0);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }).IsEnabledMessageCompanion(new Function0() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity$$ExternalSyntheticLambda13
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 45;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitToggleMessage = StockBaseTradeActivity.ToggleMessage(this.ColorUtilsCompanion);
                int i5 = ColorUtils + 53;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitToggleMessage;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }).ColorUtilsCompanion();
        StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), 135668182, -135668161, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{FlutterError()}, zzqq.ColorUtilsCompanion());
        overviewColorUtilsCompanion.show();
        FlutterError().ICustomTabsService_Parcel();
        this.IsEnabledMessage = overviewColorUtilsCompanion;
        int i2 = ToggleMessage + 7;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 83 / 0;
        }
    }

    private void ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError().ICustomTabsCallback_Parcel();
        FeedbackActivity.Companion companion = FeedbackActivity.INSTANCE;
        startActivityForResult(FeedbackActivity.Companion.ColorUtilsCompanion(this, getString(R.string.IEngagementSignalsCallbackStub), null, getString(R.string.IPostMessageServiceStubProxy), getString(R.string.ITrustedWebActivityCallback), Integer.valueOf(R.drawable.WakelockPlusApi), null, 164), 2);
        int i4 = ToggleMessage + 13;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private void ICustomTabsService() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 113;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError().ICustomTabsCallbackStub();
        FeedbackActivity.Companion companion = FeedbackActivity.INSTANCE;
        startActivityForResult(FeedbackActivity.Companion.ColorUtilsCompanion(this, getString(R.string.ITrustedWebActivityServiceDefault), null, getString(R.string.ITrustedWebActivityCallbackStub), getString(R.string.ITrustedWebActivityService), Integer.valueOf(R.drawable.WakelockPlusApi), null, 164), 3);
        int i4 = WakelockPlusApiCompanion + 35;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private void ColorUtils(ArrayList<FeedbackInfo> p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FlutterError().ICustomTabsServiceStub();
        FeedbackActivity.Companion companion = FeedbackActivity.INSTANCE;
        startActivityForResult(FeedbackActivity.Companion.ColorUtilsCompanion(this, getString(R.string.IPostMessageService_Parcel), getString(R.string.ITrustedWebActivityCallbackDefault), FlutterError().CoroutineDebuggingKt(), null, Integer.valueOf(R.drawable.FlutterError), p0, 48), 1);
        int i4 = ToggleMessage + 67;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void ColorUtils(BaseMvvmFragment p0) {
        int i = 2 % 2;
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding = this.ColorUtils;
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding2 = null;
        if (activityStockBaseTradeBinding == null) {
            int i2 = WakelockPlusApiCompanion + 9;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockBaseTradeBinding = null;
        }
        FrameLayout frameLayout = activityStockBaseTradeBinding.ToggleMessage;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{frameLayout}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding3 = this.ColorUtils;
        if (activityStockBaseTradeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApiCompanion + 69;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        } else {
            activityStockBaseTradeBinding2 = activityStockBaseTradeBinding3;
        }
        FragmentManagerExtensionsKt.FlutterError(supportFragmentManager, activityStockBaseTradeBinding2.ToggleMessage.getId(), p0, Reflection.getOrCreateKotlinClass(p0.getClass()).getSimpleName(), null, 56);
    }

    private final void ToggleMessage(final Function0<Unit> p0) {
        int i = 2 % 2;
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding = this.ColorUtils;
        if (activityStockBaseTradeBinding == null) {
            int i2 = WakelockPlusApiCompanion + 25;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApiCompanion + 121;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            activityStockBaseTradeBinding = null;
        }
        SomaButton somaButton = activityStockBaseTradeBinding.FlutterError;
        Intrinsics.checkNotNull(somaButton);
        int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaButton}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils);
        somaButton.setEnabled(true);
        somaButton.setText(getString(R.string.MediaBrowserCompatMediaBrowserImplBase6));
        somaButton.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity$$ExternalSyntheticLambda11
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 27;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                StockBaseTradeActivity stockBaseTradeActivity = this.ColorUtilsCompanion;
                if (i8 == 0) {
                    StockBaseTradeActivity.IsEnabledMessageCompanion(stockBaseTradeActivity, p0, view);
                } else {
                    StockBaseTradeActivity.IsEnabledMessageCompanion(stockBaseTradeActivity, p0, view);
                    int i9 = 88 / 0;
                }
            }
        });
    }

    private static final Unit WakelockPlusApiCompanion(Function0 function0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 35;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessage + 97;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(StockBaseTradeActivity stockBaseTradeActivity, BottomSheetOption bottomSheetOption) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeActivity, "");
        Intrinsics.checkNotNullParameter(bottomSheetOption, "");
        StockBaseTradeTypeEnum stockBaseTradeTypeEnumValueOf = StockBaseTradeTypeEnum.valueOf(bottomSheetOption.getPrimaryTag());
        StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), -1266258322, 1266258325, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{stockBaseTradeActivity.FlutterError(), stockBaseTradeTypeEnumValueOf}, zzqq.ColorUtilsCompanion());
        StockBaseTradeViewModel stockBaseTradeViewModelFlutterError = stockBaseTradeActivity.FlutterError();
        Resources resources = stockBaseTradeActivity.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "");
        stockBaseTradeViewModelFlutterError.IsEnabledMessage(StockBaseTradeMapperKt.ColorUtilsCompanion(stockBaseTradeTypeEnumValueOf, resources));
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 101;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void _BOUNDARY() {
        String stockType;
        int i = 2 % 2;
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding = this.ColorUtils;
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding2 = null;
        if (activityStockBaseTradeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockBaseTradeBinding = null;
        }
        InputBottomSheetOptionsView inputBottomSheetOptionsView = activityStockBaseTradeBinding.ICustomTabsService;
        Intrinsics.checkNotNullExpressionValue(inputBottomSheetOptionsView, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{inputBottomSheetOptionsView}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding3 = this.ColorUtils;
        if (activityStockBaseTradeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockBaseTradeBinding3 = null;
        }
        InputBottomSheetOptionsView inputBottomSheetOptionsView2 = activityStockBaseTradeBinding3.ICustomTabsService;
        StockBaseTradeViewModel stockBaseTradeViewModelFlutterError = FlutterError();
        Quote quote = (Quote) ((MutableLiveData) StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), -2114948753, 2114948775, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{FlutterError()}, zzqq.ColorUtilsCompanion())).getValue();
        if (quote == null || (stockType = quote.getStockType()) == null) {
            int i2 = WakelockPlusApiCompanion + 119;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            stockType = "";
        }
        inputBottomSheetOptionsView2.setOptions(stockBaseTradeViewModelFlutterError.ToggleMessage(stockType));
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding4 = this.ColorUtils;
        if (activityStockBaseTradeBinding4 == null) {
            int i4 = WakelockPlusApiCompanion + 41;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockBaseTradeBinding4 = null;
        }
        activityStockBaseTradeBinding4.ICustomTabsService.setOnOptionSelected(new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 19;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    StockBaseTradeActivity.ColorUtils(this.FlutterError, (BottomSheetOption) obj);
                    throw null;
                }
                Unit unitColorUtils = StockBaseTradeActivity.ColorUtils(this.FlutterError, (BottomSheetOption) obj);
                int i8 = IsEnabledMessageCompanion + 87;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                return unitColorUtils;
            }
        });
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding5 = this.ColorUtils;
        if (activityStockBaseTradeBinding5 == null) {
            int i6 = ToggleMessage + 79;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i7 == 0) {
                throw null;
            }
        } else {
            activityStockBaseTradeBinding2 = activityStockBaseTradeBinding5;
        }
        activityStockBaseTradeBinding2.ICustomTabsService.setOnShowDialog(new Function0() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessageCompanion + 79;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                StockBaseTradeActivity stockBaseTradeActivity = this.FlutterError;
                if (i10 == 0) {
                    return StockBaseTradeActivity.ColorUtilsCompanion(stockBaseTradeActivity);
                }
                StockBaseTradeActivity.ColorUtilsCompanion(stockBaseTradeActivity);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static final Unit _BOUNDARY(StockBaseTradeActivity stockBaseTradeActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeActivity, "");
        stockBaseTradeActivity.FlutterError().IEngagementSignalsCallback();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 125;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 125;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding = this.ColorUtils;
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding2 = null;
        if (activityStockBaseTradeBinding == null) {
            int i5 = i3 + 69;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockBaseTradeBinding = null;
        }
        SomaSwitchText somaSwitchText = activityStockBaseTradeBinding.ICustomTabsCallbackDefault;
        Intrinsics.checkNotNullExpressionValue(somaSwitchText, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaSwitchText}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding3 = this.ColorUtils;
        if (activityStockBaseTradeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityStockBaseTradeBinding2 = activityStockBaseTradeBinding3;
        }
        activityStockBaseTradeBinding2.ICustomTabsCallbackDefault.setOnSwitchChangeListener(new SwitchTextListener() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity$setupSwitchBuySellButton$1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // com.xpinc.soma.toggles.SwitchTextListener
            public final void ColorUtils(boolean p0) {
                int i7 = 2 % 2;
                ActivityStockBaseTradeBinding activityStockBaseTradeBinding4 = null;
                if (p0) {
                    int i8 = FlutterError + 119;
                    ColorUtilsCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    ActivityStockBaseTradeBinding activityStockBaseTradeBindingWakelockPlusApi = StockBaseTradeActivity.WakelockPlusApi(this.IsEnabledMessageCompanion);
                    if (activityStockBaseTradeBindingWakelockPlusApi == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                    } else {
                        activityStockBaseTradeBinding4 = activityStockBaseTradeBindingWakelockPlusApi;
                    }
                    activityStockBaseTradeBinding4.FlutterError.setText(this.IsEnabledMessageCompanion.getString(R.string.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection));
                    StockBaseTradeActivity.ToggleMessageCompanion(this.IsEnabledMessageCompanion).ColorUtils(Side.SELL);
                    int i10 = ColorUtilsCompanion + 1;
                    FlutterError = i10 % 128;
                    int i11 = i10 % 2;
                } else {
                    ActivityStockBaseTradeBinding activityStockBaseTradeBindingWakelockPlusApi2 = StockBaseTradeActivity.WakelockPlusApi(this.IsEnabledMessageCompanion);
                    if (activityStockBaseTradeBindingWakelockPlusApi2 == null) {
                        int i12 = FlutterError + 19;
                        ColorUtilsCompanion = i12 % 128;
                        if (i12 % 2 != 0) {
                            Intrinsics.throwUninitializedPropertyAccessException("");
                            activityStockBaseTradeBinding4.hashCode();
                            throw null;
                        }
                        Intrinsics.throwUninitializedPropertyAccessException("");
                    } else {
                        activityStockBaseTradeBinding4 = activityStockBaseTradeBindingWakelockPlusApi2;
                    }
                    activityStockBaseTradeBinding4.FlutterError.setText(this.IsEnabledMessageCompanion.getString(R.string.MediaBrowserCompatMediaBrowserImplBase6));
                    StockBaseTradeActivity.ToggleMessageCompanion(this.IsEnabledMessageCompanion).ColorUtils(Side.BUY);
                }
                StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), 808540721, -808540711, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{StockBaseTradeActivity.ToggleMessageCompanion(this.IsEnabledMessageCompanion)}, zzqq.ColorUtilsCompanion());
            }
        });
    }

    private static final void WakelockPlusApiCompanioncodec2(StockBaseTradeActivity stockBaseTradeActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeActivity, "");
        stockBaseTradeActivity.ColorUtilsCompanion();
        int i4 = ToggleMessage + 3;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 59;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding = null;
        if (i2 % 2 == 0) {
            activityStockBaseTradeBinding.hashCode();
            throw null;
        }
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding2 = this.ColorUtils;
        if (activityStockBaseTradeBinding2 == null) {
            int i4 = i3 + 15;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockBaseTradeBinding2 = null;
        }
        SomaTextView somaTextView = activityStockBaseTradeBinding2._CREATION;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaTextView}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding3 = this.ColorUtils;
        if (activityStockBaseTradeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockBaseTradeBinding3 = null;
        }
        ImageView imageView = activityStockBaseTradeBinding3.WakelockPlusApiCompanioncodec2;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{imageView}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding4 = this.ColorUtils;
        if (activityStockBaseTradeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = ToggleMessage + 49;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
            activityStockBaseTradeBinding4 = null;
        }
        int id = activityStockBaseTradeBinding4.ColorUtilsCompanion.getId();
        StockBookingFragment.Companion companion = StockBookingFragment.INSTANCE;
        FragmentManagerExtensionsKt.FlutterError(supportFragmentManager, id, StockBookingFragment.Companion.IsEnabledMessage((String) StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), 251102175, -251102155, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{FlutterError()}, zzqq.ColorUtilsCompanion())), Reflection.getOrCreateKotlinClass(StockBookingFragment.class).getSimpleName(), null, 56);
        FragmentManager supportFragmentManager2 = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "");
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding5 = this.ColorUtils;
        if (activityStockBaseTradeBinding5 == null) {
            int i8 = ToggleMessage + 109;
            WakelockPlusApiCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockBaseTradeBinding5 = null;
        }
        int id2 = activityStockBaseTradeBinding5.IsEnabledMessageCompanion.getId();
        StockCharacteristicFragment.Companion companion2 = StockCharacteristicFragment.INSTANCE;
        FragmentManagerExtensionsKt.FlutterError(supportFragmentManager2, id2, StockCharacteristicFragment.Companion.ColorUtils((String) StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), 251102175, -251102155, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{FlutterError()}, zzqq.ColorUtilsCompanion())), Reflection.getOrCreateKotlinClass(StockCharacteristicFragment.class).getSimpleName(), null, 56);
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding6 = this.ColorUtils;
        if (activityStockBaseTradeBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityStockBaseTradeBinding = activityStockBaseTradeBinding6;
        }
        activityStockBaseTradeBinding.WakelockPlusApiCompanioncodec2.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i9 = 2 % 2;
                int i10 = IsEnabledMessage + 33;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
                StockBaseTradeActivity.IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 838267469, new Object[]{this.ColorUtilsCompanion, view}, -838267466, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
                int i12 = IsEnabledMessageCompanion + 51;
                IsEnabledMessage = i12 % 128;
                if (i12 % 2 == 0) {
                    throw null;
                }
            }
        });
        IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -1467809428, new Object[]{this}, 1467809438, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), StockTrade.ColorUtils());
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 101;
        WakelockPlusApiCompanion = i2 % 128;
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding = null;
        if (i2 % 2 == 0) {
            activityStockBaseTradeBinding.hashCode();
            throw null;
        }
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding2 = this.ColorUtils;
        if (activityStockBaseTradeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = ToggleMessage + 119;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            activityStockBaseTradeBinding2 = null;
        }
        FrameLayout frameLayout = activityStockBaseTradeBinding2.WakelockPlusApiCodec;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{frameLayout}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding3 = this.ColorUtils;
        if (activityStockBaseTradeBinding3 == null) {
            int i5 = ToggleMessage + 13;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityStockBaseTradeBinding = activityStockBaseTradeBinding3;
        }
        int id = activityStockBaseTradeBinding.WakelockPlusApiCodec.getId();
        StockHeaderFragment.Companion companion = StockHeaderFragment.INSTANCE;
        FragmentManagerExtensionsKt.FlutterError(supportFragmentManager, id, StockHeaderFragment.Companion.ColorUtilsCompanion(), Reflection.getOrCreateKotlinClass(StockHeaderFragment.class).getSimpleName(), null, 56);
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding = this.ColorUtils;
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding2 = null;
        if (activityStockBaseTradeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockBaseTradeBinding = null;
        }
        FrameLayout frameLayout = activityStockBaseTradeBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{frameLayout}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding3 = this.ColorUtils;
        if (activityStockBaseTradeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = ToggleMessage + 53;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            activityStockBaseTradeBinding3 = null;
        }
        View view = activityStockBaseTradeBinding3.ICustomTabsCallback;
        Intrinsics.checkNotNullExpressionValue(view, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{view}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding4 = this.ColorUtils;
        if (activityStockBaseTradeBinding4 == null) {
            int i4 = WakelockPlusApiCompanion + 121;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityStockBaseTradeBinding2 = activityStockBaseTradeBinding4;
        }
        int id = activityStockBaseTradeBinding2.IsEnabledMessage.getId();
        StockTradingCustodyFragment.Companion companion = StockTradingCustodyFragment.INSTANCE;
        FragmentManagerExtensionsKt.FlutterError(supportFragmentManager, id, StockTradingCustodyFragment.Companion.FlutterError(), Reflection.getOrCreateKotlinClass(StockTradingCustodyFragment.class).getSimpleName(), null, 56);
        int i6 = WakelockPlusApiCompanion + 85;
        ToggleMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    private final void ICustomTabsCallback() {
        int i = 2 % 2;
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding = this.ColorUtils;
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding2 = null;
        if (activityStockBaseTradeBinding == null) {
            int i2 = ToggleMessage + 23;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockBaseTradeBinding = null;
        }
        FrameLayout frameLayout = activityStockBaseTradeBinding.WakelockPlusApiCompanion;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{frameLayout}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding3 = this.ColorUtils;
        if (activityStockBaseTradeBinding3 == null) {
            int i4 = WakelockPlusApiCompanion + 43;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockBaseTradeBinding2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i5 = WakelockPlusApiCompanion + 49;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
        } else {
            activityStockBaseTradeBinding2 = activityStockBaseTradeBinding3;
        }
        int id = activityStockBaseTradeBinding2.WakelockPlusApiCompanion.getId();
        StockTradingWarrantyFragment.Companion companion = StockTradingWarrantyFragment.INSTANCE;
        FragmentManagerExtensionsKt.FlutterError(supportFragmentManager, id, StockTradingWarrantyFragment.Companion.FlutterError(), Reflection.getOrCreateKotlinClass(StockTradingCustodyFragment.class).getSimpleName(), null, 56);
    }

    private static final Unit FlutterError(Function0 function0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 93;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 69 / 0;
        }
        return unit;
    }

    private final void ColorUtils(final Function0<Unit> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 23;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        if (SystemClock.elapsedRealtime() - this.IsEnabledMessageCompanion >= 1000) {
            ActivityExtensionsKt.ColorUtilsCompanion(this, 810L, new Function0() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity$$ExternalSyntheticLambda16
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 59;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unitColorUtilsCompanion = StockBaseTradeActivity.ColorUtilsCompanion(p0);
                    int i7 = ColorUtilsCompanion + 85;
                    IsEnabledMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    return unitColorUtilsCompanion;
                }
            });
            int i4 = WakelockPlusApiCompanion + 27;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        this.IsEnabledMessageCompanion = SystemClock.elapsedRealtime();
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        if (!((Boolean) StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), -465568497, 465568510, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{FlutterError()}, zzqq.ColorUtilsCompanion())).booleanValue()) {
            IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -1467809428, new Object[]{this}, 1467809438, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), StockTrade.ColorUtils());
            int i2 = WakelockPlusApiCompanion + 13;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 74 / 0;
                return;
            }
            return;
        }
        int i4 = ToggleMessage + 61;
        WakelockPlusApiCompanion = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            IsEnabledMessage(StockTrade.ColorUtils(), -675963838, new Object[]{this}, 675963847, StockTrade.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1798970539, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
            return;
        }
        IsEnabledMessage(StockTrade.ColorUtils(), -675963838, new Object[]{this}, 675963847, StockTrade.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1798970539, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onActivityResult(int p0, int p1, Intent p2) {
        int i = 2 % 2;
        super.onActivityResult(p0, p1, p2);
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding = null;
        Serializable serializableExtra = p2 != null ? p2.getSerializableExtra("callback") : null;
        String string = "";
        if (p0 != 1) {
            if (p0 == 2) {
                if (p1 == 0) {
                    int i2 = ToggleMessage + 33;
                    WakelockPlusApiCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    string = getString(R.string.IEngagementSignalsCallbackStubProxy);
                } else if (serializableExtra == FeedbackCallback.IsEnabledMessage) {
                    string = getString(R.string.IEngagementSignalsCallbackStub);
                }
                FlutterError().IsEnabledMessageCompanion(string);
                return;
            }
            if (p0 == 3) {
                if (p1 == 0) {
                    int i4 = WakelockPlusApiCompanion + 23;
                    ToggleMessage = i4 % 128;
                    int i5 = i4 % 2;
                    string = getString(R.string.IEngagementSignalsCallbackStubProxy);
                } else if (serializableExtra == FeedbackCallback.IsEnabledMessage) {
                    int i6 = ToggleMessage + 7;
                    WakelockPlusApiCompanion = i6 % 128;
                    if (i6 % 2 == 0) {
                        Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(DeeplinkKt.IsEnabledMessageCompanion("appxpinvestimentos://")));
                        intentColorUtils.addFlags(67108864);
                        DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, this);
                        string = getString(R.string.ITrustedWebActivityServiceDefault);
                        int i7 = 13 / 0;
                    } else {
                        Intent intentColorUtils2 = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(DeeplinkKt.IsEnabledMessageCompanion("appxpinvestimentos://")));
                        intentColorUtils2.addFlags(67108864);
                        DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils2, this);
                        string = getString(R.string.ITrustedWebActivityServiceDefault);
                    }
                }
                FlutterError().ColorUtilsCompanion(string);
                return;
            }
            return;
        }
        if (p1 == 0) {
            Intent intentColorUtils3 = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion((String) DeeplinkKt.ColorUtilsCompanion(new Object[]{"appxpinvestimentos://"}, -1758213318, SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), 1758213318, SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError())));
            intentColorUtils3.addFlags(67108864);
            DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils3, this);
            string = getString(R.string.IEngagementSignalsCallbackStubProxy);
            int i8 = ToggleMessage + 7;
            WakelockPlusApiCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 4 % 2;
            }
        } else if (serializableExtra == FeedbackCallback.IsEnabledMessage) {
            int i10 = WakelockPlusApiCompanion + 57;
            ToggleMessage = i10 % 128;
            if (i10 % 2 != 0) {
                getString(R.string.IPostMessageService_Parcel);
                Intent intentColorUtils4 = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(DeeplinkKt.IsEnabledMessageCompanion("appxpinvestimentos://")));
                intentColorUtils4.addFlags(67108864);
                DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils4, this);
                throw null;
            }
            string = getString(R.string.IPostMessageService_Parcel);
            Intent intentColorUtils5 = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(DeeplinkKt.IsEnabledMessageCompanion("appxpinvestimentos://")));
            intentColorUtils5.addFlags(67108864);
            DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils5, this);
        } else if (serializableExtra == FeedbackCallback.FlutterError) {
            String string2 = getString(R.string.ITrustedWebActivityCallbackDefault);
            ActivityStockBaseTradeBinding activityStockBaseTradeBinding2 = this.ColorUtils;
            if (activityStockBaseTradeBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityStockBaseTradeBinding = activityStockBaseTradeBinding2;
            }
            NestedScrollView nestedScrollView = activityStockBaseTradeBinding.CoroutineDebuggingKt;
            nestedScrollView.ColorUtils(0 - nestedScrollView.getScrollX(), 0 - nestedScrollView.getScrollY(), 250, false);
            string = string2;
        }
        FlutterError().FlutterError(string);
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        StockBaseTradeActivity stockBaseTradeActivity = (StockBaseTradeActivity) objArr[0];
        int i = 2 % 2;
        StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), -1376204427, 1376204431, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{stockBaseTradeActivity.FlutterError(), true}, zzqq.ColorUtilsCompanion());
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding = stockBaseTradeActivity.ColorUtils;
        if (activityStockBaseTradeBinding == null) {
            int i2 = WakelockPlusApiCompanion + 11;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockBaseTradeBinding = null;
        }
        activityStockBaseTradeBinding._CREATION.setText(stockBaseTradeActivity.FlutterError().IPostMessageServiceDefault());
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding2 = stockBaseTradeActivity.ColorUtils;
        if (activityStockBaseTradeBinding2 == null) {
            int i4 = WakelockPlusApiCompanion + 23;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockBaseTradeBinding2 = null;
        }
        activityStockBaseTradeBinding2.WakelockPlusApiCompanioncodec2.setImageResource(stockBaseTradeActivity.FlutterError().ICustomTabsCallbackDefault());
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding3 = stockBaseTradeActivity.ColorUtils;
        if (activityStockBaseTradeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockBaseTradeBinding3 = null;
        }
        ImageView imageView = activityStockBaseTradeBinding3.WakelockPlusApiCompanioncodec2;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        ImageViewExtensionsKt.IsEnabledMessage(imageView, ViewExtensionsKt.FlutterError(stockBaseTradeActivity, R.attr.ColorUtils));
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding4 = stockBaseTradeActivity.ColorUtils;
        if (activityStockBaseTradeBinding4 == null) {
            int i6 = ToggleMessage + 121;
            WakelockPlusApiCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockBaseTradeBinding4 = null;
        }
        FrameLayout frameLayout = activityStockBaseTradeBinding4.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{frameLayout}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding5 = stockBaseTradeActivity.ColorUtils;
        if (activityStockBaseTradeBinding5 == null) {
            int i7 = ToggleMessage + 71;
            WakelockPlusApiCompanion = i7 % 128;
            int i8 = i7 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockBaseTradeBinding5 = null;
        }
        FrameLayout frameLayout2 = activityStockBaseTradeBinding5.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(frameLayout2, "");
        ExtentionsKt.FlutterError(frameLayout2);
        StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), 808540721, -808540711, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{stockBaseTradeActivity.FlutterError()}, zzqq.ColorUtilsCompanion());
        return null;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        StockBaseTradeActivity stockBaseTradeActivity = (StockBaseTradeActivity) objArr[0];
        int i = 2 % 2;
        StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), -1376204427, 1376204431, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{stockBaseTradeActivity.FlutterError(), false}, zzqq.ColorUtilsCompanion());
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding = stockBaseTradeActivity.ColorUtils;
        if (activityStockBaseTradeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockBaseTradeBinding = null;
        }
        activityStockBaseTradeBinding._CREATION.setText(stockBaseTradeActivity.FlutterError().IPostMessageServiceDefault());
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding2 = stockBaseTradeActivity.ColorUtils;
        if (activityStockBaseTradeBinding2 == null) {
            int i2 = ToggleMessage + 81;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockBaseTradeBinding2 = null;
        }
        activityStockBaseTradeBinding2.WakelockPlusApiCompanioncodec2.setImageResource(stockBaseTradeActivity.FlutterError().ICustomTabsCallbackDefault());
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding3 = stockBaseTradeActivity.ColorUtils;
        if (activityStockBaseTradeBinding3 == null) {
            int i4 = ToggleMessage + 13;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = WakelockPlusApiCompanion + 9;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
            activityStockBaseTradeBinding3 = null;
        }
        ImageView imageView = activityStockBaseTradeBinding3.WakelockPlusApiCompanioncodec2;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        ImageViewExtensionsKt.IsEnabledMessage(imageView, ViewExtensionsKt.FlutterError(stockBaseTradeActivity, R.attr.ColorUtils));
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding4 = stockBaseTradeActivity.ColorUtils;
        if (activityStockBaseTradeBinding4 == null) {
            int i8 = WakelockPlusApiCompanion + 115;
            ToggleMessage = i8 % 128;
            if (i8 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockBaseTradeBinding4 = null;
        }
        FrameLayout frameLayout = activityStockBaseTradeBinding4.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        ExtentionsKt.FlutterError(frameLayout);
        ActivityStockBaseTradeBinding activityStockBaseTradeBinding5 = stockBaseTradeActivity.ColorUtils;
        if (activityStockBaseTradeBinding5 == null) {
            int i9 = WakelockPlusApiCompanion + 67;
            ToggleMessage = i9 % 128;
            int i10 = i9 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockBaseTradeBinding5 = null;
        }
        FrameLayout frameLayout2 = activityStockBaseTradeBinding5.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(frameLayout2, "");
        br.com.xpinc.mobile.soma.ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{frameLayout2}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), 808540721, -808540711, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{stockBaseTradeActivity.FlutterError()}, zzqq.ColorUtilsCompanion());
        return null;
    }

    private final void ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            StockTurboTradingActivity.Companion companion = StockTurboTradingActivity.IsEnabledMessageCompanion;
            startActivity(StockTurboTradingActivity.Companion.FlutterError(this, (String) StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), 251102175, -251102155, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{FlutterError()}, zzqq.ColorUtilsCompanion())));
            finish();
            int i3 = ToggleMessage + 85;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 47 / 0;
                return;
            }
            return;
        }
        StockTurboTradingActivity.Companion companion2 = StockTurboTradingActivity.IsEnabledMessageCompanion;
        startActivity(StockTurboTradingActivity.Companion.FlutterError(this, (String) StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), 251102175, -251102155, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{FlutterError()}, zzqq.ColorUtilsCompanion())));
        finish();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        StockBaseTradeActivity stockBaseTradeActivity = (StockBaseTradeActivity) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterCrossingManager.DefaultImpls.crossToFlutter$default(stockBaseTradeActivity.getFlutterCrossingManager(), stockBaseTradeActivity, StocksFlutterRoutes.StocksTrading.INSTANCE.IsEnabledMessageCompanion(true, (String) StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), 251102175, -251102155, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{stockBaseTradeActivity.FlutterError()}, zzqq.ColorUtilsCompanion()), str), false, 2, null);
        } else {
            FlutterCrossingManager.DefaultImpls.crossToFlutter$default(stockBaseTradeActivity.getFlutterCrossingManager(), stockBaseTradeActivity, StocksFlutterRoutes.StocksTrading.INSTANCE.IsEnabledMessageCompanion(true, (String) StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), 251102175, -251102155, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{stockBaseTradeActivity.FlutterError()}, zzqq.ColorUtilsCompanion()), str), false, 4, null);
        }
        stockBaseTradeActivity.finish();
        int i3 = ToggleMessage + 39;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void WakelockPlusApi() {
        String name;
        Double dValueOf;
        int i = 2 % 2;
        FlutterCrossingManager flutterCrossingManager = getFlutterCrossingManager();
        StockBaseTradeActivity stockBaseTradeActivity = this;
        StocksFlutterRoutes.StocksTradingOnboarding stocksTradingOnboarding = StocksFlutterRoutes.StocksTradingOnboarding.INSTANCE;
        String str = (String) StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), 251102175, -251102155, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{FlutterError()}, zzqq.ColorUtilsCompanion());
        Quote quote = (Quote) ((MutableLiveData) StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), -2114948753, 2114948775, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{FlutterError()}, zzqq.ColorUtilsCompanion())).getValue();
        Object obj = null;
        if (quote != null) {
            int i2 = ToggleMessage + 21;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            name = quote.getName();
        } else {
            name = null;
        }
        Quote quote2 = (Quote) ((MutableLiveData) StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), -2114948753, 2114948775, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{FlutterError()}, zzqq.ColorUtilsCompanion())).getValue();
        if (quote2 != null) {
            int i4 = ToggleMessage + 59;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                Double.valueOf(quote2.getMinOrderQuantity());
                obj.hashCode();
                throw null;
            }
            dValueOf = Double.valueOf(quote2.getMinOrderQuantity());
        } else {
            dValueOf = null;
        }
        FlutterCrossingManager.DefaultImpls.crossToFlutter$default(flutterCrossingManager, stockBaseTradeActivity, stocksTradingOnboarding.IsEnabledMessageCompanion(str, name, dValueOf), false, 4, null);
        finish();
        int i5 = WakelockPlusApiCompanion + 105;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/presentation/view/StockBaseTradeActivity$Companion;", "", "<init>", "()V", "QUOTE_NAME", "", "TRADE_TYPE", "FEEDBACK_SUCCESS", "", "FEEDBACK_ERROR", "FEEDBACK_ERROR_TIMEOUT", "newInstance", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "quoteName", "tradeType", "trading_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static /* synthetic */ Intent IsEnabledMessage(Context context, String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 85;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intent intentFlutterError = FlutterError(context, str, "");
            int i4 = FlutterError + 63;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return intentFlutterError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static Intent FlutterError(Context context, String str, String str2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(context, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intent intent = new Intent(context, (Class<?>) StockBaseTradeActivity.class);
            intent.putExtra("productName", str);
            intent.putExtra("tradingType", str2);
            int i2 = FlutterError + 5;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return intent;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        StockBaseTradeActivity stockBaseTradeActivity = (StockBaseTradeActivity) objArr[0];
        Unit unit = (Unit) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(stockBaseTradeActivity, unit);
        }
        ColorUtils(stockBaseTradeActivity, unit);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        StockBaseTradeActivity stockBaseTradeActivity = (StockBaseTradeActivity) objArr[0];
        StockTradeSendOrderState stockTradeSendOrderState = (StockTradeSendOrderState) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockBaseTradeActivity, stockTradeSendOrderState);
        if (i3 == 0) {
            int i4 = 26 / 0;
        }
        return unitColorUtilsCompanion;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        Function0 function0 = (Function0) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 33;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(function0);
        int i4 = WakelockPlusApiCompanion + 75;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApiCompanion;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockBaseTradeActivity stockBaseTradeActivity = (StockBaseTradeActivity) objArr[0];
        TermTradeState termTradeState = (TermTradeState) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 13;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(stockBaseTradeActivity, termTradeState);
            throw null;
        }
        Unit unitFlutterError = FlutterError(stockBaseTradeActivity, termTradeState);
        int i3 = ToggleMessage + 119;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 97 / 0;
        }
        return unitFlutterError;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockBaseTradeActivity stockBaseTradeActivity = (StockBaseTradeActivity) objArr[0];
        StockBaseTradeTypeEnum stockBaseTradeTypeEnum = (StockBaseTradeTypeEnum) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 17;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(stockBaseTradeActivity, stockBaseTradeTypeEnum);
        }
        ColorUtilsCompanion(stockBaseTradeActivity, stockBaseTradeTypeEnum);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockBaseTradeActivity stockBaseTradeActivity = (StockBaseTradeActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                WakelockPlusApiCodec(stockBaseTradeActivity);
                Callback.onClick_exit();
                return null;
            }
            WakelockPlusApiCodec(stockBaseTradeActivity);
            Callback.onClick_exit();
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        super.attachBaseContext(context);
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
    }

    public final void setFlutterCrossingManager(FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(flutterCrossingManager, "");
        this.flutterCrossingManager = flutterCrossingManager;
        if (i3 == 0) {
            int i4 = 13 / 0;
        }
    }

    private static final Unit WakelockPlusApi(Function0 function0) {
        return (Unit) IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -1595721225, new Object[]{function0}, 1595721240, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
    }

    private final void ICustomTabsCallbackStubProxy() {
        IsEnabledMessage(StockTrade.ColorUtils(), -675963838, new Object[]{this}, 675963847, StockTrade.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1798970539, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
    }

    private final void ICustomTabsCallbackStub() {
        int iIsEnabledMessage = Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage();
        IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -1467809428, new Object[]{this}, 1467809438, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), iIsEnabledMessage, StockTrade.ColorUtils());
    }

    private final void IsEnabledMessage(String p0) {
        IsEnabledMessage(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.search_menu_title).substring(1, 2).codePointAt(0) - 849211725, -82801118, new Object[]{this, p0}, 82801125, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(StockBaseTradeActivity stockBaseTradeActivity) {
        return (Unit) IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -1907746829, new Object[]{stockBaseTradeActivity}, 1907746842, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -555650755, new Object[]{this}, 555650755, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.call_notification_answer_video_action).substring(2, 5).length() - 1087374019, StockTrade.ColorUtils(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
    }

    private static final void IsEnabledMessage(StockBaseTradeActivity stockBaseTradeActivity, Function0 function0) {
        int iIsEnabledMessage = Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage();
        IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 183141926, new Object[]{stockBaseTradeActivity, function0}, -183141910, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), iIsEnabledMessage, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
    }

    private static final Unit IsEnabledMessageCompanion(StockBaseTradeActivity stockBaseTradeActivity, StockTradeConnectionState stockTradeConnectionState) {
        return (Unit) IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 686666929, new Object[]{stockBaseTradeActivity, stockTradeConnectionState}, -686666921, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
    }

    private static final Unit ArtificialStackFrames(StockBaseTradeActivity stockBaseTradeActivity) {
        return (Unit) IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -2077224595, new Object[]{stockBaseTradeActivity}, 2077224600, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
    }

    private final void IsEnabledMessage() {
        int iIsEnabledMessage = Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage();
        IsEnabledMessage(StockTrade.ColorUtils(), 484968241, new Object[]{this}, -484968229, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), iIsEnabledMessage, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
    }

    private static /* synthetic */ void ColorUtilsCompanion(StockBaseTradeActivity stockBaseTradeActivity, View view) {
        int iIsEnabledMessage = Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage();
        IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 1276371092, new Object[]{stockBaseTradeActivity, view}, -1276371091, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), iIsEnabledMessage, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
    }

    private static /* synthetic */ void ColorUtilsCompanion(StockBaseTradeActivity stockBaseTradeActivity, Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            int iIsEnabledMessage = Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage();
            IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 183141926, new Object[]{stockBaseTradeActivity, function0}, -183141910, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), iIsEnabledMessage, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanion + 107;
            ToggleMessage = i4 % 128;
            if (i4 % 2 == 0) {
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

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void ColorUtils(StockBaseTradeActivity stockBaseTradeActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 119;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                WakelockPlusApiCompanioncodec2(stockBaseTradeActivity);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            WakelockPlusApiCompanioncodec2(stockBaseTradeActivity);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanion + 3;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 50 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(StockBaseTradeActivity stockBaseTradeActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 121;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitCoroutineDebuggingKt = CoroutineDebuggingKt(stockBaseTradeActivity);
        int i4 = ToggleMessage + 73;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
        return unitCoroutineDebuggingKt;
    }

    public static /* synthetic */ Unit ColorUtils(StockBaseTradeActivity stockBaseTradeActivity, BottomSheetOption bottomSheetOption) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stockBaseTradeActivity, bottomSheetOption);
        if (i3 == 0) {
            int i4 = 68 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ Unit Messages_gKt(StockBaseTradeActivity stockBaseTradeActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -2077224595, new Object[]{stockBaseTradeActivity}, 2077224600, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
        }
        int iIsEnabledMessage = Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(StockBaseTradeActivity stockBaseTradeActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int iIsEnabledMessage = Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage();
            IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 1276371092, new Object[]{stockBaseTradeActivity, view}, -1276371091, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), iIsEnabledMessage, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
            int i3 = 39 / 0;
        } else {
            int iIsEnabledMessage2 = Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage();
            IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 1276371092, new Object[]{stockBaseTradeActivity, view}, -1276371091, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), iIsEnabledMessage2, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
        }
        int i4 = ToggleMessage + 119;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ToggleMessage(StockBaseTradeActivity stockBaseTradeActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 59;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallback = ICustomTabsCallback(stockBaseTradeActivity);
        if (i3 == 0) {
            int i4 = 73 / 0;
        }
        return unitICustomTabsCallback;
    }

    public static /* synthetic */ Unit FlutterError(StockBaseTradeActivity stockBaseTradeActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApiCompanionExternalSyntheticLambda1(stockBaseTradeActivity);
            throw null;
        }
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(stockBaseTradeActivity);
        int i3 = WakelockPlusApiCompanion + 107;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return unitWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(Function0 function0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (Unit) IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -1595721225, new Object[]{function0}, 1595721240, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
        }
        int i3 = 39 / 0;
        return (Unit) IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -1595721225, new Object[]{function0}, 1595721240, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(StockBaseTradeActivity stockBaseTradeActivity, Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(stockBaseTradeActivity, function0, view);
        int i4 = WakelockPlusApiCompanion + 69;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockBaseTradeActivity stockBaseTradeActivity, StockTradeState stockTradeState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 5;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(stockBaseTradeActivity, stockTradeState);
            throw null;
        }
        Unit unitColorUtils = ColorUtils(stockBaseTradeActivity, stockTradeState);
        int i3 = WakelockPlusApiCompanion + 59;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return unitColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockBaseTradeActivity stockBaseTradeActivity, StopTradeState stopTradeState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 119;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockBaseTradeActivity, stopTradeState);
        int i4 = ToggleMessage + 107;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockBaseTradeActivity stockBaseTradeActivity) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int iIsEnabledMessage = Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage();
            unit = (Unit) IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -1907746829, new Object[]{stockBaseTradeActivity}, 1907746842, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), iIsEnabledMessage, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
            int i3 = 6 / 0;
        } else {
            int iIsEnabledMessage2 = Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage();
            unit = (Unit) IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -1907746829, new Object[]{stockBaseTradeActivity}, 1907746842, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), iIsEnabledMessage2, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
        }
        int i4 = WakelockPlusApiCompanion + 43;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockBaseTradeActivity stockBaseTradeActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unit_BOUNDARY = _BOUNDARY(stockBaseTradeActivity);
        int i4 = WakelockPlusApiCompanion + 41;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit_BOUNDARY;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(StockBaseTradeActivity stockBaseTradeActivity, Unit unit) {
        return (Unit) IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -1604740652, new Object[]{stockBaseTradeActivity, unit}, 1604740666, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
    }

    public static /* synthetic */ Unit ColorUtils(StockBaseTradeActivity stockBaseTradeActivity, StockTradeSendOrderState stockTradeSendOrderState) {
        return (Unit) IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 73344280, new Object[]{stockBaseTradeActivity, stockTradeSendOrderState}, -73344269, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(Function0 function0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(function0);
        }
        FlutterError(function0);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(StockBaseTradeActivity stockBaseTradeActivity, StockTradeConnectionState stockTradeConnectionState) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 1;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage();
        Unit unit = (Unit) IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 686666929, new Object[]{stockBaseTradeActivity, stockTradeConnectionState}, -686666921, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), iIsEnabledMessage, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
        int i4 = WakelockPlusApiCompanion + 69;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessage(Function0 function0) {
        return (Unit) IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 908103375, new Object[]{function0}, -908103369, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
    }

    public static /* synthetic */ Unit ColorUtils(StockBaseTradeActivity stockBaseTradeActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 103;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit_CREATION = _CREATION(stockBaseTradeActivity);
        if (i3 == 0) {
            int i4 = 59 / 0;
        }
        return unit_CREATION;
    }

    public static /* synthetic */ void FlutterError(StockBaseTradeActivity stockBaseTradeActivity, View view) {
        int iIsEnabledMessage = Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage();
        IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 838267469, new Object[]{stockBaseTradeActivity, view}, -838267466, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), iIsEnabledMessage, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
    }

    public static /* synthetic */ Unit ColorUtils(StockBaseTradeActivity stockBaseTradeActivity, StockBaseTradeTypeEnum stockBaseTradeTypeEnum) {
        return (Unit) IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -1620838875, new Object[]{stockBaseTradeActivity, stockBaseTradeTypeEnum}, 1620838877, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[StockBaseTradeTypeEnum.values().length];
            try {
                iArr[StockBaseTradeTypeEnum.MARKET_TRADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StockBaseTradeTypeEnum.SIMPLE_TRADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StockBaseTradeTypeEnum.TURBO_TRADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StockBaseTradeTypeEnum.TERM_TRADING.ordinal()] = 4;
                int i = IsEnabledMessageCompanion + 87;
                FlutterError = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StockBaseTradeTypeEnum.STOP_LOSS_TRADING.ordinal()] = 5;
                int i3 = IsEnabledMessageCompanion + 79;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                int i5 = 2 % 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockBaseTradeActivity stockBaseTradeActivity, TermTradeState termTradeState) {
        return (Unit) IsEnabledMessage(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 1553615399, new Object[]{stockBaseTradeActivity, termTradeState}, -1553615395, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage());
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockBaseTradeActivity stockBaseTradeActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallbackDefault = ICustomTabsCallbackDefault(stockBaseTradeActivity);
        if (i3 != 0) {
            int i4 = 32 / 0;
        }
        return unitICustomTabsCallbackDefault;
    }
}
