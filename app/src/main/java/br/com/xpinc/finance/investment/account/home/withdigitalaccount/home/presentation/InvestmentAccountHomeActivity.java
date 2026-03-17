package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewPropertyAnimator;
import android.widget.ExpandableListView;
import android.widget.LinearLayout;
import androidx.appcompat.app.ActionBar;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.finance.investment.account.home.databinding.ActivityInvestmentAccountHomeBinding;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeAction;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeState;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.recycler.InvestmentAccountHomeOptionsAdapter;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.recycler.VerticalMarginItemDecoration;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.recycler.VerticalMarginStrategy;
import br.com.xpinc.finance.transference.scheduled_list.presentation.TransferenceScheduledListActivity;
import br.com.xpinc.financecomponenents.DebounceClickListener;
import br.com.xpinc.financecomponenents.bottomsheet.futureinformation.FutureInformationBottomSheetDialogFragment;
import br.com.xpinc.financecomponenents.cell.FinanceBalanceWidgetView;
import br.com.xpinc.financecomponenents.cell.futureinformation.FinanceFutureInformationView;
import br.com.xpinc.global.security.antifraud.R;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.mobile.soma.sheetaction.ActionView;
import br.com.xpinc.mobile.soma.sheetaction.ActionViewData;
import br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator;
import com.google.android.gms.internal.gtm.zzqq;
import com.google.common.base.Ascii;
import com.qualtrics.digital.ViewCounter;
import com.xpinc.soma.alerts.SomaAlert;
import com.xpinc.soma.toggles.EyeToggleListener;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaHideableTextView;
import com.xpinc.soma.typography.SomaTextView;
import io.flutter.plugins.webviewflutter.ResultCompat;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0012\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u000f\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u000f\u0010\u001dJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u0012\u0010\u001fJ\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020 H\u0002¢\u0006\u0004\b\u0017\u0010!J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\"H\u0002¢\u0006\u0004\b\u0017\u0010#J\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020$H\u0002¢\u0006\u0004\b\u000f\u0010%J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020&H\u0002¢\u0006\u0004\b\u0017\u0010'J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020(H\u0002¢\u0006\u0004\b\u0017\u0010)J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010\u0003J\u000f\u0010,\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010\u0003J\u0017\u0010-\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000eH\u0002¢\u0006\u0004\b-\u0010\u0010R\"\u0010/\u001a\u00020.8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001b\u0010\u0012\u001a\u0002058CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u00106\u001a\u0004\b-\u00107R\u001b\u0010\u0017\u001a\u0002088CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b9\u0010;R\u001b\u0010?\u001a\u00020<8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u00106\u001a\u0004\b=\u0010>R\u001b\u0010-\u001a\u00020@8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b-\u00106\u001a\u0004\bA\u0010BR\"\u0010D\u001a\u00020C8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001b\u0010\u000f\u001a\u00020J8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u00106\u001a\u0004\b\u000f\u0010K"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/InvestmentAccountHomeActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "finish", "WakelockPlusApiCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ToggleMessage", "ArtificialStackFrames", "", "FlutterError", "(Ljava/lang/String;)V", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState;)V", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$FutureWithdrawalWidget;", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$FutureWithdrawalWidget;)V", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Section;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Section;)V", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$DigitalAccountBalanceWidget;", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$DigitalAccountBalanceWidget;)V", "ICustomTabsCallback", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$Error;", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$Error;)V", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Inflate;", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Inflate;)V", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$NavigateBy;", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$NavigateBy;)V", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Portfolio;", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Portfolio;)V", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Disclaimer;", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$Disclaimer;)V", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$ToggleEye;", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$ToggleEye;)V", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$See;", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeState$UI$See;)V", "_CREATION", "WakelockPlusApiCompanionExternalSyntheticLambda1", "CoroutineDebuggingKt", "ColorUtils", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "navigator", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "getNavigator", "()Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "setNavigator", "(Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;)V", "Lbr/com/xpinc/finance/investment/account/home/databinding/ActivityInvestmentAccountHomeBinding;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/finance/investment/account/home/databinding/ActivityInvestmentAccountHomeBinding;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/InvestmentAccountHomeViewModel;", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/InvestmentAccountHomeViewModel;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/recycler/InvestmentAccountHomeOptionsAdapter;", "ToggleMessageCompanion", "()Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/recycler/InvestmentAccountHomeOptionsAdapter;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/InvestmentAccountHomeActivity$pullToRefreshViewListener$2$1;", "WakelockPlusApi", "()Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/InvestmentAccountHomeActivity$pullToRefreshViewListener$2$1;", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "flutterCrossingManager", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "getFlutterCrossingManager", "()Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "setFlutterCrossingManager", "(Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;)V", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/recycler/VerticalMarginStrategy;", "()Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/recycler/VerticalMarginStrategy;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountHomeActivity extends BaseMvvmActivity {
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessageCompanion;
    private static int ToggleMessageCompanion;
    private static int WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtilsCompanion;

    @Inject
    public FlutterCrossingManager flutterCrossingManager;

    @Inject
    public Navigator navigator;
    private static final byte[] $$c = {93, 63, -73, Ascii.CR};
    private static final int $$d = 10;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {46, 95, -106, 16, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 11;
    private static int WakelockPlusApi = 0;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity$$ExternalSyntheticLambda1
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 91;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            InvestmentAccountHomeOptionsAdapter investmentAccountHomeOptionsAdapterIsEnabledMessageCompanion = InvestmentAccountHomeActivity.IsEnabledMessageCompanion(this.FlutterError);
            if (i3 == 0) {
                int i4 = 70 / 0;
            }
            return investmentAccountHomeOptionsAdapterIsEnabledMessageCompanion;
        }
    });
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity$$ExternalSyntheticLambda2
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 51;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            InvestmentAccountHomeActivity investmentAccountHomeActivity = this.ColorUtilsCompanion;
            if (i3 != 0) {
                return InvestmentAccountHomeActivity.ColorUtils(investmentAccountHomeActivity);
            }
            InvestmentAccountHomeActivity.ColorUtils(investmentAccountHomeActivity);
            throw null;
        }
    });
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity$$ExternalSyntheticLambda3
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 89;
            ColorUtilsCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                InvestmentAccountHomeActivity.FlutterError(this.IsEnabledMessageCompanion);
                throw null;
            }
            VerticalMarginStrategy verticalMarginStrategyFlutterError = InvestmentAccountHomeActivity.FlutterError(this.IsEnabledMessageCompanion);
            int i3 = ColorUtilsCompanion + 27;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                return verticalMarginStrategyFlutterError;
            }
            obj.hashCode();
            throw null;
        }
    });

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r5, int r6, byte r7) {
        /*
            byte[] r0 = br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity.$$c
            int r7 = r7 * 4
            int r7 = r7 + 4
            int r5 = r5 * 4
            int r5 = 70 - r5
            int r6 = r6 * 4
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L17
            r4 = r5
            r5 = r6
            r3 = r2
            goto L27
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r5
            r1[r3] = r4
            if (r3 != r6) goto L23
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L23:
            int r3 = r3 + 1
            r4 = r0[r7]
        L27:
            int r7 = r7 + 1
            int r5 = r5 + r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity.$$e(int, int, byte):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessage(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        boolean z;
        int i7;
        int i8 = ~i5;
        int i9 = ~i3;
        int i10 = ~(i8 | i9);
        int i11 = ~(i4 | i3);
        int i12 = i10 | i11;
        int i13 = ~i4;
        int i14 = i10 | (~(i13 | i5)) | i11;
        int i15 = (~(i3 | i4 | i5)) | (~(i8 | i13 | i9));
        int i16 = i4 + i5 + i + (1322235619 * i6) + (440487356 * i2);
        int i17 = i16 * i16;
        int i18 = (((-1102165783) * i4) - 2100690944) + ((-281430247) * i5) + ((-820735536) * i12) + (i14 * 410367768) + (410367768 * i15) + ((-691798016) * i) + ((-942931968) * i6) + ((-1410334720) * i2) + (1251606528 * i17);
        int i19 = (i4 * 157034417) + 1376579869 + (i5 * 157036385) + (i12 * (-1968)) + (i14 * 984) + (i15 * 984) + (i * 157035401) + (i6 * (-982187909)) + (i2 * (-1869533796)) + (i17 * (-899022848));
        switch (i18 + (i19 * i19 * (-511311872))) {
            case 1:
                return ColorUtilsCompanion(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                return IsEnabledMessage(objArr);
            case 6:
                InvestmentAccountHomeActivity investmentAccountHomeActivity = (InvestmentAccountHomeActivity) objArr[0];
                int i20 = 2 % 2;
                int i21 = WakelockPlusApiCompanion + 105;
                ToggleMessage = i21 % 128;
                int i22 = i21 % 2;
                Unit unit = (Unit) IsEnabledMessage(new Object[]{investmentAccountHomeActivity}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), 1848838657, -1848838652, zzqq.ColorUtilsCompanion());
                int i23 = ToggleMessage + 45;
                WakelockPlusApiCompanion = i23 % 128;
                int i24 = i23 % 2;
                return unit;
            case 7:
                return ToggleMessage(objArr);
            case 8:
                return WakelockPlusApiCompanion(objArr);
            case 9:
                return ToggleMessageCompanion(objArr);
            case 10:
                InvestmentAccountHomeActivity investmentAccountHomeActivity2 = (InvestmentAccountHomeActivity) objArr[0];
                String str = (String) objArr[1];
                int i25 = 2 % 2;
                int i26 = ToggleMessage + 111;
                WakelockPlusApiCompanion = i26 % 128;
                int i27 = i26 % 2;
                FlutterCrossingManager flutterCrossingManager = investmentAccountHomeActivity2.getFlutterCrossingManager();
                InvestmentAccountHomeActivity investmentAccountHomeActivity3 = investmentAccountHomeActivity2;
                if (i27 == 0) {
                    z = true;
                    i7 = 3;
                } else {
                    z = false;
                    i7 = 4;
                }
                FlutterCrossingManager.DefaultImpls.crossToFlutter$default(flutterCrossingManager, investmentAccountHomeActivity3, str, z, i7, null);
                return null;
            case 11:
                return WakelockPlusApi(objArr);
            case 12:
                return Messages_gKt(objArr);
            case 13:
                InvestmentAccountHomeActivity investmentAccountHomeActivity4 = (InvestmentAccountHomeActivity) objArr[0];
                InvestmentAccountHomeState investmentAccountHomeState = (InvestmentAccountHomeState) objArr[1];
                int i28 = 2 % 2;
                int i29 = WakelockPlusApiCompanion + 75;
                ToggleMessage = i29 % 128;
                int i30 = i29 % 2;
                investmentAccountHomeActivity4.IsEnabledMessage(investmentAccountHomeState);
                int i31 = ToggleMessage + 99;
                WakelockPlusApiCompanion = i31 % 128;
                int i32 = i31 % 2;
                return null;
            default:
                InvestmentAccountHomeActivity investmentAccountHomeActivity5 = (InvestmentAccountHomeActivity) objArr[0];
                int i33 = 2 % 2;
                Intrinsics.checkNotNullParameter(investmentAccountHomeActivity5, "");
                InvestmentAccountHomeOptionsAdapter investmentAccountHomeOptionsAdapter = new InvestmentAccountHomeOptionsAdapter(investmentAccountHomeActivity5.Messages_gKt());
                int i34 = WakelockPlusApiCompanion + 37;
                ToggleMessage = i34 % 128;
                int i35 = i34 % 2;
                return investmentAccountHomeOptionsAdapter;
        }
    }

    private static void a(byte b, short s, int i, Object[] objArr) {
        int i2 = 36 - (i * 3);
        int i3 = (s * 3) + 67;
        byte[] bArr = $$a;
        byte[] bArr2 = new byte[b + 10];
        int i4 = b + 9;
        int i5 = -1;
        if (bArr == null) {
            i3 = (-i3) + i4;
            i2 = i2;
            i5 = -1;
        }
        while (true) {
            int i6 = i5 + 1;
            int i7 = i2 + 1;
            bArr2[i6] = (byte) i3;
            if (i6 == i4) {
                objArr[0] = new String(bArr2, 0);
                return;
            }
            i3 = (-bArr[i7]) + i3;
            i2 = i7;
            i5 = i6;
        }
    }

    public InvestmentAccountHomeActivity() {
        final InvestmentAccountHomeActivity investmentAccountHomeActivity = this;
        this.IsEnabledMessage = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ActivityInvestmentAccountHomeBinding>() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity$special$$inlined$viewBinding$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.viewbinding.ViewBinding, br.com.xpinc.finance.investment.account.home.databinding.ActivityInvestmentAccountHomeBinding] */
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ActivityInvestmentAccountHomeBinding invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 51;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                ?? ColorUtils2 = ColorUtils();
                if (i3 != 0) {
                    int i4 = 8 / 0;
                }
                return ColorUtils2;
            }

            private ActivityInvestmentAccountHomeBinding ColorUtils() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 101;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    LayoutInflater layoutInflater = investmentAccountHomeActivity.getLayoutInflater();
                    Intrinsics.checkNotNullExpressionValue(layoutInflater, "");
                    ActivityInvestmentAccountHomeBinding.IsEnabledMessage(layoutInflater);
                    throw null;
                }
                LayoutInflater layoutInflater2 = investmentAccountHomeActivity.getLayoutInflater();
                Intrinsics.checkNotNullExpressionValue(layoutInflater2, "");
                ActivityInvestmentAccountHomeBinding activityInvestmentAccountHomeBindingIsEnabledMessage = ActivityInvestmentAccountHomeBinding.IsEnabledMessage(layoutInflater2);
                int i3 = IsEnabledMessageCompanion + 83;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return activityInvestmentAccountHomeBindingIsEnabledMessage;
            }
        });
        final InvestmentAccountHomeActivity investmentAccountHomeActivity2 = this;
        this.ColorUtilsCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(InvestmentAccountHomeViewModel.class), investmentAccountHomeActivity2, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory ColorUtils() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 95;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = investmentAccountHomeActivity2.getVmFactory();
                int i4 = ColorUtils + 103;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return vmFactory;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 69;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return ColorUtils();
                }
                ColorUtils();
                throw null;
            }
        });
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        InvestmentAccountHomeActivity investmentAccountHomeActivity = (InvestmentAccountHomeActivity) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(new Object[]{investmentAccountHomeActivity, str}, R.id.IsEnabledMessageCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), -369060192, 369060193, R.id.IsEnabledMessageCompanion());
        int i4 = WakelockPlusApiCompanion + 15;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 78 / 0;
        }
        return null;
    }

    public static final /* synthetic */ void FlutterError(InvestmentAccountHomeActivity investmentAccountHomeActivity, InvestmentAccountHomeState.UI.Disclaimer disclaimer) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 111;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        investmentAccountHomeActivity.FlutterError(disclaimer);
        int i4 = ToggleMessage + 41;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void FlutterError(InvestmentAccountHomeActivity investmentAccountHomeActivity, InvestmentAccountHomeState.UI.See see) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 119;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        investmentAccountHomeActivity.ColorUtilsCompanion(see);
        if (i3 == 0) {
            int i4 = 17 / 0;
        }
        int i5 = ToggleMessage + 49;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 11 / 0;
        }
    }

    public static final /* synthetic */ void IsEnabledMessage(InvestmentAccountHomeActivity investmentAccountHomeActivity, InvestmentAccountHomeState.UI.Portfolio portfolio) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        investmentAccountHomeActivity.ColorUtilsCompanion(portfolio);
        int i4 = WakelockPlusApiCompanion + 117;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void IsEnabledMessage(InvestmentAccountHomeActivity investmentAccountHomeActivity, InvestmentAccountHomeState.UI.Section section) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        investmentAccountHomeActivity.ColorUtilsCompanion(section);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessage + 57;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void IsEnabledMessage(InvestmentAccountHomeActivity investmentAccountHomeActivity, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 21;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(new Object[]{investmentAccountHomeActivity, str}, R.id.IsEnabledMessageCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 248823108, R.id.IsEnabledMessageCompanion(), 143100627, -143100617, R.id.IsEnabledMessageCompanion());
        int i4 = ToggleMessage + 55;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(InvestmentAccountHomeActivity investmentAccountHomeActivity, InvestmentAccountHomeState.UI.DigitalAccountBalanceWidget digitalAccountBalanceWidget) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 43;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        investmentAccountHomeActivity.FlutterError(digitalAccountBalanceWidget);
        if (i3 != 0) {
            throw null;
        }
        int i4 = ToggleMessage + 51;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(InvestmentAccountHomeActivity investmentAccountHomeActivity, InvestmentAccountHomeState.UI.FutureWithdrawalWidget futureWithdrawalWidget) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 19;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        investmentAccountHomeActivity.IsEnabledMessage(futureWithdrawalWidget);
        int i4 = WakelockPlusApiCompanion + 111;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        InvestmentAccountHomeActivity investmentAccountHomeActivity = (InvestmentAccountHomeActivity) objArr[0];
        InvestmentAccountHomeState.UI.ToggleEye toggleEye = (InvestmentAccountHomeState.UI.ToggleEye) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        IsEnabledMessage(new Object[]{investmentAccountHomeActivity, toggleEye}, R.id.IsEnabledMessageCompanion(), R.id.IsEnabledMessageCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_minute).substring(0, 5).length() - 2074302965, 581542490, -581542483, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_error_no_fingerprints).substring(0, 1).length() - 749922126);
        int i4 = ToggleMessage + 73;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ InvestmentAccountHomeViewModel ToggleMessage(InvestmentAccountHomeActivity investmentAccountHomeActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeViewModel investmentAccountHomeViewModelMessages_gKt = investmentAccountHomeActivity.Messages_gKt();
        int i4 = WakelockPlusApiCompanion + 85;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountHomeViewModelMessages_gKt;
    }

    public final Navigator getNavigator() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 73;
        WakelockPlusApiCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i2 + 51;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return navigator;
    }

    private final ActivityInvestmentAccountHomeBinding ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 105;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (ActivityInvestmentAccountHomeBinding) this.IsEnabledMessage.getValue();
        }
        throw null;
    }

    static {
        WakelockPlusApiCodec = 1;
        ColorUtilsCompanion();
        IsEnabledMessageCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(InvestmentAccountHomeActivity.class, "vm", "getVm()Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/InvestmentAccountHomeViewModel;", 0))};
        int i = WakelockPlusApi + 83;
        WakelockPlusApiCodec = i % 128;
        if (i % 2 == 0) {
            int i2 = 83 / 0;
        }
    }

    private final InvestmentAccountHomeViewModel Messages_gKt() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 111;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeViewModel investmentAccountHomeViewModel = (InvestmentAccountHomeViewModel) this.ColorUtilsCompanion.FlutterError(this, IsEnabledMessageCompanion[0]);
        int i4 = ToggleMessage + 29;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return investmentAccountHomeViewModel;
        }
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        InvestmentAccountHomeActivity investmentAccountHomeActivity = (InvestmentAccountHomeActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 101;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (InvestmentAccountHomeOptionsAdapter) investmentAccountHomeActivity.IsEnabledMessageCompanion.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final InvestmentAccountHomeActivity$pullToRefreshViewListener$2$1 WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeActivity$pullToRefreshViewListener$2$1 investmentAccountHomeActivity$pullToRefreshViewListener$2$1 = (InvestmentAccountHomeActivity$pullToRefreshViewListener$2$1) this.ColorUtils.getValue();
        int i4 = WakelockPlusApiCompanion + 113;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountHomeActivity$pullToRefreshViewListener$2$1;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity$pullToRefreshViewListener$2$1] */
    private static final InvestmentAccountHomeActivity$pullToRefreshViewListener$2$1 WakelockPlusApiCompanionExternalSyntheticLambda1(final InvestmentAccountHomeActivity investmentAccountHomeActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeActivity, "");
        ?? r1 = new SomaXpPullToRefreshView.OnRefreshListener() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity$pullToRefreshViewListener$2$1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpPullToRefreshView.OnRefreshListener
            public final void IsEnabledMessageCompanion() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 103;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeViewModel.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -908666097, ViewCounter.IsEnabledMessageCompanion(), new Object[]{InvestmentAccountHomeActivity.ToggleMessage(this.IsEnabledMessage), InvestmentAccountHomeAction.OnPullToRefresh.INSTANCE}, 908666111, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
                int i5 = ColorUtils + 21;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        };
        int i2 = WakelockPlusApiCompanion + 121;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return r1;
    }

    public final FlutterCrossingManager getFlutterCrossingManager() {
        int i = 2 % 2;
        FlutterCrossingManager flutterCrossingManager = this.flutterCrossingManager;
        if (flutterCrossingManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i2 = WakelockPlusApiCompanion + 81;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        if (i2 % 2 != 0) {
            int i4 = 59 / 0;
        }
        int i5 = i3 + 45;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return flutterCrossingManager;
    }

    private final VerticalMarginStrategy FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (VerticalMarginStrategy) this.FlutterError.getValue();
        }
        throw null;
    }

    private static final VerticalMarginStrategy Messages_gKt(InvestmentAccountHomeActivity investmentAccountHomeActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeActivity, "");
        Resources resources = investmentAccountHomeActivity.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "");
        VerticalMarginStrategy verticalMarginStrategy = new VerticalMarginStrategy(resources);
        int i2 = ToggleMessage + 121;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 50 / 0;
        }
        return verticalMarginStrategy;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        setContentView(ColorUtils().ColorUtils());
        getLifecycle().addObserver(Messages_gKt());
        IsEnabledMessage(new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1143759198, zzqq.ColorUtilsCompanion(), (-412089193) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.default_popup_window_title).substring(6, 7).codePointAt(0), 1494059532, -1494059521, zzqq.ColorUtilsCompanion());
        ToggleMessage();
        WakelockPlusApiCompanionExternalSyntheticLambda0();
        CoroutineDebuggingKt();
        WakelockPlusApiCompanion();
        WakelockPlusApiCompanionExternalSyntheticLambda1();
        int i4 = WakelockPlusApiCompanion + 105;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.app.Activity
    public final void finish() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 103;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            super.finish();
            overridePendingTransition(br.com.xpinc.finance.investment.account.home.R.anim.IsEnabledMessageCompanion, br.com.xpinc.finance.investment.account.home.R.anim.ColorUtils);
            int i3 = WakelockPlusApiCompanion + 5;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        super.finish();
        overridePendingTransition(br.com.xpinc.finance.investment.account.home.R.anim.IsEnabledMessageCompanion, br.com.xpinc.finance.investment.account.home.R.anim.ColorUtils);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        ActionView actionViewIsEnabledMessageCompanion = ColorUtils().FlutterError.IsEnabledMessageCompanion();
        String string = getString(br.com.xpinc.finance.investment.account.home.R.string._CREATION);
        ActionView.TypeStyle typeStyle = ActionView.TypeStyle.IsEnabledMessageCompanion;
        int i2 = br.com.xpinc.finance.investment.account.home.R.drawable.FlutterError;
        actionViewIsEnabledMessageCompanion.ColorUtils(new ActionView.ActionViewVO(string, typeStyle, 0, Integer.valueOf(i2), new ActionViewData.Menu(""), 4, null));
        int i3 = WakelockPlusApiCompanion + 5;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        RecyclerView recyclerView = ColorUtils().WakelockPlusApi;
        recyclerView.setAdapter((InvestmentAccountHomeOptionsAdapter) IsEnabledMessage(new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 148547563, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), 264536690, -264536681, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.hours_text).substring(0, 2).length() - 1802997296));
        recyclerView.addItemDecoration(new VerticalMarginItemDecoration(FlutterError()));
        int i2 = WakelockPlusApiCompanion + 91;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanion + 113;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static final Unit WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 111;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 33;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        InvestmentAccountHomeActivity investmentAccountHomeActivity = (InvestmentAccountHomeActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeActivity, "");
        InvestmentAccountHomeViewModel.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -908666097, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeActivity.Messages_gKt(), InvestmentAccountHomeAction.OnDisclaimer.CloseClicked.INSTANCE}, 908666111, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 73;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ArtificialStackFrames(InvestmentAccountHomeActivity investmentAccountHomeActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeActivity, "");
            InvestmentAccountHomeViewModel.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -908666097, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeActivity.Messages_gKt(), InvestmentAccountHomeAction.OnSeeMoreClicked.INSTANCE}, 908666111, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeActivity, "");
        InvestmentAccountHomeViewModel.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -908666097, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeActivity.Messages_gKt(), InvestmentAccountHomeAction.OnSeeMoreClicked.INSTANCE}, 908666111, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessage + 79;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        ActivityInvestmentAccountHomeBinding activityInvestmentAccountHomeBindingColorUtils = ColorUtils();
        SomaXpPullToRefreshView.FlutterError(-1308673843, 1308673843, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{activityInvestmentAccountHomeBindingColorUtils.Messages_gKt, WakelockPlusApi()}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
        FinanceFutureInformationView financeFutureInformationView = activityInvestmentAccountHomeBindingColorUtils.WakelockPlusApiCompanion;
        financeFutureInformationView.setOnFutureDialogCallback(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity$$ExternalSyntheticLambda8
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 125;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    int iColorUtilsCompanion = zzqq.ColorUtilsCompanion();
                    return (Unit) InvestmentAccountHomeActivity.IsEnabledMessage(new Object[0], zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), iColorUtilsCompanion, 1600457321, -1600457313, zzqq.ColorUtilsCompanion());
                }
                int iColorUtilsCompanion2 = zzqq.ColorUtilsCompanion();
                throw null;
            }
        });
        financeFutureInformationView.setOnFutureLinkCallback(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity$$ExternalSyntheticLambda9
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 75;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                int iColorUtilsCompanion = zzqq.ColorUtilsCompanion();
                Unit unit = (Unit) InvestmentAccountHomeActivity.IsEnabledMessage(new Object[0], zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), iColorUtilsCompanion, -1451852397, 1451852400, zzqq.ColorUtilsCompanion());
                int i5 = FlutterError + 47;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        });
        activityInvestmentAccountHomeBindingColorUtils.WakelockPlusApiCodec.setActionListener(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 21;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) InvestmentAccountHomeActivity.IsEnabledMessage(new Object[]{this.IsEnabledMessage}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), -1854401071, 1854401077, zzqq.ColorUtilsCompanion());
                int i5 = FlutterError + 41;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
        SomaTextView somaTextView = activityInvestmentAccountHomeBindingColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        DebounceClickListener.Companion.IsEnabledMessage(somaTextView, new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity$$ExternalSyntheticLambda11
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unitColorUtilsCompanion;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 11;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    unitColorUtilsCompanion = InvestmentAccountHomeActivity.ColorUtilsCompanion(this.ColorUtils);
                    int i4 = 76 / 0;
                } else {
                    unitColorUtilsCompanion = InvestmentAccountHomeActivity.ColorUtilsCompanion(this.ColorUtils);
                }
                int i5 = IsEnabledMessage + 17;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        });
        DebounceClickListener.Companion companion2 = DebounceClickListener.INSTANCE;
        FinanceBalanceWidgetView financeBalanceWidgetView = activityInvestmentAccountHomeBindingColorUtils.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(financeBalanceWidgetView, "");
        DebounceClickListener.Companion.IsEnabledMessage(financeBalanceWidgetView, new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity$$ExternalSyntheticLambda12
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 83;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    return (Unit) InvestmentAccountHomeActivity.IsEnabledMessage(new Object[]{this.IsEnabledMessageCompanion}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), -375209919, 375209923, zzqq.ColorUtilsCompanion());
                }
                int i4 = 77 / 0;
                return (Unit) InvestmentAccountHomeActivity.IsEnabledMessage(new Object[]{this.IsEnabledMessageCompanion}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), -375209919, 375209923, zzqq.ColorUtilsCompanion());
            }
        });
        int i2 = ToggleMessage + 115;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApiCodec(InvestmentAccountHomeActivity investmentAccountHomeActivity) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeActivity, "");
            InvestmentAccountHomeViewModel.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -908666097, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeActivity.Messages_gKt(), InvestmentAccountHomeAction.OnDigitalAccountWidgetClicked.INSTANCE}, 908666111, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
            unit = Unit.INSTANCE;
            int i3 = 96 / 0;
        } else {
            Intrinsics.checkNotNullParameter(investmentAccountHomeActivity, "");
            InvestmentAccountHomeViewModel.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -908666097, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeActivity.Messages_gKt(), InvestmentAccountHomeAction.OnDigitalAccountWidgetClicked.INSTANCE}, 908666111, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
            unit = Unit.INSTANCE;
        }
        int i4 = ToggleMessage + 69;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessageCompanion(InvestmentAccountHomeActivity investmentAccountHomeActivity, Unit unit) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 35;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeActivity, "");
            Intrinsics.checkNotNullParameter(unit, "");
            investmentAccountHomeActivity.finish();
            Unit unit2 = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeActivity, "");
        Intrinsics.checkNotNullParameter(unit, "");
        investmentAccountHomeActivity.finish();
        Unit unit3 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanion + 85;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return unit3;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(int r21, boolean r22, int r23, int r24, char[] r25, java.lang.Object[] r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity.b(int, boolean, int, int, char[], java.lang.Object[]):void");
    }

    private static final Unit ColorUtilsCompanion(InvestmentAccountHomeActivity investmentAccountHomeActivity, Unit unit) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeActivity, "");
            Intrinsics.checkNotNullParameter(unit, "");
            investmentAccountHomeActivity._CREATION();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeActivity, "");
        Intrinsics.checkNotNullParameter(unit, "");
        investmentAccountHomeActivity._CREATION();
        Unit unit2 = Unit.INSTANCE;
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        final InvestmentAccountHomeActivity investmentAccountHomeActivity = (InvestmentAccountHomeActivity) objArr[0];
        int i = 2 % 2;
        InvestmentAccountHomeViewModel investmentAccountHomeViewModelMessages_gKt = investmentAccountHomeActivity.Messages_gKt();
        InvestmentAccountHomeActivity investmentAccountHomeActivity2 = investmentAccountHomeActivity;
        investmentAccountHomeViewModelMessages_gKt.ArtificialStackFrames().observe(investmentAccountHomeActivity2, new InvestmentAccountHomeActivity$sam$androidx_lifecycle_Observer$0(new InvestmentAccountHomeActivity$setupObservers$1$1(investmentAccountHomeActivity)));
        ((SingleLiveEvent) InvestmentAccountHomeViewModel.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -1096263101, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeViewModelMessages_gKt}, 1096263125, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion())).observe(investmentAccountHomeActivity2, new InvestmentAccountHomeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 69;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = InvestmentAccountHomeActivity.FlutterError(this.IsEnabledMessageCompanion, (Unit) obj);
                if (i4 == 0) {
                    int i5 = 36 / 0;
                }
                return unitFlutterError;
            }
        }));
        investmentAccountHomeViewModelMessages_gKt._BOUNDARY().observe(investmentAccountHomeActivity2, new InvestmentAccountHomeActivity$sam$androidx_lifecycle_Observer$0(new InvestmentAccountHomeActivity$setupObservers$1$3(investmentAccountHomeActivity)));
        investmentAccountHomeViewModelMessages_gKt.ICustomTabsCallback_Parcel().observe(investmentAccountHomeActivity2, new InvestmentAccountHomeActivity$sam$androidx_lifecycle_Observer$0(new InvestmentAccountHomeActivity$setupObservers$1$4(investmentAccountHomeActivity)));
        ((SingleLiveEvent) InvestmentAccountHomeViewModel.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -1619824332, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeViewModelMessages_gKt}, 1619824350, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion())).observe(investmentAccountHomeActivity2, new InvestmentAccountHomeActivity$sam$androidx_lifecycle_Observer$0(new InvestmentAccountHomeActivity$setupObservers$1$5(investmentAccountHomeActivity)));
        investmentAccountHomeViewModelMessages_gKt.ICustomTabsCallback().observe(investmentAccountHomeActivity2, new InvestmentAccountHomeActivity$sam$androidx_lifecycle_Observer$0(new InvestmentAccountHomeActivity$setupObservers$1$6(investmentAccountHomeActivity)));
        ((SingleLiveEvent) InvestmentAccountHomeViewModel.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), 1456853087, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeViewModelMessages_gKt}, -1456853066, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion())).observe(investmentAccountHomeActivity2, new InvestmentAccountHomeActivity$sam$androidx_lifecycle_Observer$0(new InvestmentAccountHomeActivity$setupObservers$1$7(investmentAccountHomeActivity)));
        investmentAccountHomeViewModelMessages_gKt._CREATION().observe(investmentAccountHomeActivity2, new InvestmentAccountHomeActivity$sam$androidx_lifecycle_Observer$0(new InvestmentAccountHomeActivity$setupObservers$1$8(investmentAccountHomeActivity)));
        investmentAccountHomeViewModelMessages_gKt.ICustomTabsCallbackStub().observe(investmentAccountHomeActivity2, new InvestmentAccountHomeActivity$sam$androidx_lifecycle_Observer$0(new InvestmentAccountHomeActivity$setupObservers$1$9(investmentAccountHomeActivity)));
        ((SingleLiveEvent) InvestmentAccountHomeViewModel.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -285839068, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeViewModelMessages_gKt}, 285839085, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion())).observe(investmentAccountHomeActivity2, new InvestmentAccountHomeActivity$sam$androidx_lifecycle_Observer$0(new InvestmentAccountHomeActivity$setupObservers$1$10(investmentAccountHomeActivity)));
        investmentAccountHomeViewModelMessages_gKt.ICustomTabsService().observe(investmentAccountHomeActivity2, new InvestmentAccountHomeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 29;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = InvestmentAccountHomeActivity.IsEnabledMessage(this.FlutterError, (Unit) obj);
                int i5 = IsEnabledMessageCompanion + 101;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        }));
        investmentAccountHomeViewModelMessages_gKt.ICustomTabsCallbackDefault().observe(investmentAccountHomeActivity2, new InvestmentAccountHomeActivity$sam$androidx_lifecycle_Observer$0(new InvestmentAccountHomeActivity$setupObservers$1$12(investmentAccountHomeActivity)));
        int i2 = WakelockPlusApiCompanion + 21;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        InvestmentAccountHomeActivity investmentAccountHomeActivity = (InvestmentAccountHomeActivity) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        Intent intent = new Intent();
        intent.setData(Uri.parse(str));
        intent.addFlags(67108864);
        investmentAccountHomeActivity.startActivity(intent);
        investmentAccountHomeActivity.finish();
        int i2 = WakelockPlusApiCompanion + 89;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(InvestmentAccountHomeState p0) {
        int i = 2 % 2;
        if (p0 instanceof InvestmentAccountHomeState.Error) {
            FlutterError((InvestmentAccountHomeState.Error) p0);
            return;
        }
        if (p0 instanceof InvestmentAccountHomeState.UI.NavigateBy) {
            int i2 = WakelockPlusApiCompanion + 41;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            ColorUtilsCompanion((InvestmentAccountHomeState.UI.NavigateBy) p0);
            return;
        }
        if (p0 instanceof InvestmentAccountHomeState.UI.Inflate) {
            IsEnabledMessage((InvestmentAccountHomeState.UI.Inflate) p0);
            return;
        }
        if (p0 instanceof InvestmentAccountHomeState.Loading) {
            int i4 = WakelockPlusApiCompanion + 29;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                ColorUtils().ICustomTabsCallback.setDisplayedChild(1);
                return;
            } else {
                ColorUtils().ICustomTabsCallback.setDisplayedChild(1);
                return;
            }
        }
        if (!(!(p0 instanceof InvestmentAccountHomeState.HideLoading))) {
            ICustomTabsCallback();
            int i5 = WakelockPlusApiCompanion + 119;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            return;
        }
        if (p0 instanceof InvestmentAccountHomeState.UI.Toast) {
            int i7 = ToggleMessage + 69;
            WakelockPlusApiCompanion = i7 % 128;
            int i8 = i7 % 2;
            IsEnabledMessage(((InvestmentAccountHomeState.UI.Toast) p0).getMessage());
        }
    }

    private final void IsEnabledMessage(final InvestmentAccountHomeState.UI.FutureWithdrawalWidget p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            if (Intrinsics.areEqual(p0, InvestmentAccountHomeState.UI.FutureWithdrawalWidget.Hide.INSTANCE)) {
                ColorUtils().ColorUtils.setVisibility(8);
                return;
            }
            if (!(p0 instanceof InvestmentAccountHomeState.UI.FutureWithdrawalWidget.Show)) {
                throw new NoWhenBranchMatchedException();
            }
            LinearLayout linearLayout = ColorUtils().ColorUtils;
            linearLayout.setVisibility(0);
            DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
            Intrinsics.checkNotNull(linearLayout);
            DebounceClickListener.Companion.IsEnabledMessage(linearLayout, new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity$$ExternalSyntheticLambda7
                private static int FlutterError = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit unitColorUtilsCompanion;
                    int i3 = 2 % 2;
                    int i4 = FlutterError + 109;
                    IsEnabledMessageCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        unitColorUtilsCompanion = InvestmentAccountHomeActivity.ColorUtilsCompanion(this.ColorUtils, p0);
                        int i5 = 26 / 0;
                    } else {
                        unitColorUtilsCompanion = InvestmentAccountHomeActivity.ColorUtilsCompanion(this.ColorUtils, p0);
                    }
                    int i6 = IsEnabledMessageCompanion + 113;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                    return unitColorUtilsCompanion;
                }
            });
            int i3 = ToggleMessage + 95;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        Intrinsics.areEqual(p0, InvestmentAccountHomeState.UI.FutureWithdrawalWidget.Hide.INSTANCE);
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(InvestmentAccountHomeActivity investmentAccountHomeActivity, InvestmentAccountHomeState.UI.FutureWithdrawalWidget futureWithdrawalWidget) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeActivity, "");
            Intrinsics.checkNotNullParameter(futureWithdrawalWidget, "");
            TransferenceScheduledListActivity.Companion companion = TransferenceScheduledListActivity.INSTANCE;
            investmentAccountHomeActivity.startActivity(TransferenceScheduledListActivity.Companion.ColorUtilsCompanion(investmentAccountHomeActivity, ((InvestmentAccountHomeState.UI.FutureWithdrawalWidget.Show) futureWithdrawalWidget).getFutureWithdrawalVO()));
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeActivity, "");
        Intrinsics.checkNotNullParameter(futureWithdrawalWidget, "");
        TransferenceScheduledListActivity.Companion companion2 = TransferenceScheduledListActivity.INSTANCE;
        investmentAccountHomeActivity.startActivity(TransferenceScheduledListActivity.Companion.ColorUtilsCompanion(investmentAccountHomeActivity, ((InvestmentAccountHomeState.UI.FutureWithdrawalWidget.Show) futureWithdrawalWidget).getFutureWithdrawalVO()));
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessage + 61;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final void ColorUtilsCompanion(InvestmentAccountHomeState.UI.Section p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            InvestmentAccountHomeOptionsAdapter.ColorUtils(-370713372, ResultCompat.Companion.IsEnabledMessage(), 370713373, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{(InvestmentAccountHomeOptionsAdapter) IsEnabledMessage(new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 148547563, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), 264536690, -264536681, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.hours_text).substring(0, 2).length() - 1802997296), p0.getValue()}, ResultCompat.Companion.IsEnabledMessage());
            return;
        }
        InvestmentAccountHomeOptionsAdapter.ColorUtils(-370713372, ResultCompat.Companion.IsEnabledMessage(), 370713373, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{(InvestmentAccountHomeOptionsAdapter) IsEnabledMessage(new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 148547563, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), 264536690, -264536681, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.hours_text).substring(0, 2).length() - 1802997296), p0.getValue()}, ResultCompat.Companion.IsEnabledMessage());
        throw null;
    }

    private final void FlutterError(InvestmentAccountHomeState.UI.DigitalAccountBalanceWidget p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FinanceBalanceWidgetView financeBalanceWidgetView = ColorUtils().ColorUtilsCompanion;
            boolean z = p0 instanceof InvestmentAccountHomeState.UI.DigitalAccountBalanceWidget.Show;
            obj.hashCode();
            throw null;
        }
        FinanceBalanceWidgetView financeBalanceWidgetView2 = ColorUtils().ColorUtilsCompanion;
        if (p0 instanceof InvestmentAccountHomeState.UI.DigitalAccountBalanceWidget.Show) {
            financeBalanceWidgetView2.setVisibility(0);
            return;
        }
        if (!(p0 instanceof InvestmentAccountHomeState.UI.DigitalAccountBalanceWidget.Hide)) {
            if (!(p0 instanceof InvestmentAccountHomeState.UI.DigitalAccountBalanceWidget.Update)) {
                throw new NoWhenBranchMatchedException();
            }
            InvestmentAccountHomeState.UI.DigitalAccountBalanceWidget.Update update = (InvestmentAccountHomeState.UI.DigitalAccountBalanceWidget.Update) p0;
            financeBalanceWidgetView2.setPrefix(update.getPrefix());
            financeBalanceWidgetView2.setValue(update.getBalance());
            return;
        }
        int i3 = ToggleMessage + 113;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        financeBalanceWidgetView2.setVisibility(8);
        int i5 = ToggleMessage + 29;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final void ICustomTabsCallback() {
        int i = 2 % 2;
        ActivityInvestmentAccountHomeBinding activityInvestmentAccountHomeBindingColorUtils = ColorUtils();
        if (activityInvestmentAccountHomeBindingColorUtils.ICustomTabsCallback.getDisplayedChild() != 0) {
            activityInvestmentAccountHomeBindingColorUtils.ICustomTabsCallback.setDisplayedChild(0);
            int i2 = WakelockPlusApiCompanion + 107;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
        }
        if (!(!activityInvestmentAccountHomeBindingColorUtils.Messages_gKt.FlutterError())) {
            int i4 = ToggleMessage + 75;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            activityInvestmentAccountHomeBindingColorUtils.Messages_gKt.IsEnabledMessage();
            int i6 = WakelockPlusApiCompanion + 67;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    private final void FlutterError(final InvestmentAccountHomeState.Error p0) {
        int i = 2 % 2;
        ActivityInvestmentAccountHomeBinding activityInvestmentAccountHomeBindingColorUtils = ColorUtils();
        activityInvestmentAccountHomeBindingColorUtils.IsEnabledMessageCompanion.setRetryClickListener(new SomaXpErrorView.RetryClickListener() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity$setupErrorView$1$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // br.com.xpinc.mobile.soma.error.SomaXpErrorView.RetryClickListener
            public final void IsEnabledMessageCompanion() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 63;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                InvestmentAccountHomeViewModel.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -908666097, ViewCounter.IsEnabledMessageCompanion(), new Object[]{InvestmentAccountHomeActivity.ToggleMessage(this.FlutterError), p0.getAction()}, 908666111, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
                int i5 = IsEnabledMessage + 109;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        activityInvestmentAccountHomeBindingColorUtils.ICustomTabsCallback.setDisplayedChild(2);
        int i2 = WakelockPlusApiCompanion + 67;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void IsEnabledMessage(InvestmentAccountHomeState.UI.Inflate p0) {
        int i = 2 % 2;
        if (p0 instanceof InvestmentAccountHomeState.UI.Inflate.KnowMoreDialog) {
            int i2 = ToggleMessage + 87;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 48 / 0;
                return;
            }
            return;
        }
        int i4 = ToggleMessage + 109;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        if (!(p0 instanceof InvestmentAccountHomeState.UI.Inflate.FutureStatementDialog)) {
            throw new NoWhenBranchMatchedException();
        }
        FutureInformationBottomSheetDialogFragment futureInformationBottomSheetDialogFragment = new FutureInformationBottomSheetDialogFragment();
        futureInformationBottomSheetDialogFragment.show(getSupportFragmentManager(), futureInformationBottomSheetDialogFragment.getTag());
    }

    private final void ColorUtilsCompanion(InvestmentAccountHomeState.UI.NavigateBy p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 59;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        if (p0 instanceof InvestmentAccountHomeState.UI.NavigateBy.Deeplink) {
            int i5 = i3 + 125;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            InvestmentAccountHomeActivity investmentAccountHomeActivity = this;
            DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.FlutterError(investmentAccountHomeActivity, ((InvestmentAccountHomeState.UI.NavigateBy.Deeplink) p0).getValue())), investmentAccountHomeActivity);
            return;
        }
        if (!(p0 instanceof InvestmentAccountHomeState.UI.NavigateBy.Navigator)) {
            throw new NoWhenBranchMatchedException();
        }
        startActivity(getNavigator().IsEnabledMessageCompanion(this, ((InvestmentAccountHomeState.UI.NavigateBy.Navigator) p0).getDirection()));
    }

    private final void ColorUtilsCompanion(InvestmentAccountHomeState.UI.Portfolio p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityInvestmentAccountHomeBinding activityInvestmentAccountHomeBindingColorUtils = ColorUtils();
        activityInvestmentAccountHomeBindingColorUtils.WakelockPlusApiCompanion.setGranteesValue(p0.getValue().getGranteesValue());
        activityInvestmentAccountHomeBindingColorUtils.WakelockPlusApiCompanion.setOtherValues(p0.getValue().getOthersValue());
        activityInvestmentAccountHomeBindingColorUtils.WakelockPlusApiCompanion.setPendingTerms(p0.getValue().getPendingTermsValue());
        activityInvestmentAccountHomeBindingColorUtils.WakelockPlusApiCompanion.setPendingFundsWithdrawals(p0.getValue().getPendingFundsWithdrawals());
        SomaHideableTextView somaHideableTextView = activityInvestmentAccountHomeBindingColorUtils.WakelockPlusApiCompanioncodec2;
        somaHideableTextView.setPrefix(p0.getValue().getBalancePrefix());
        somaHideableTextView.setCurrentText(p0.getValue().getBalance());
        SomaHideableTextView somaHideableTextView2 = activityInvestmentAccountHomeBindingColorUtils.ToggleMessageCompanion;
        somaHideableTextView2.setPrefix(p0.getValue().getTotalFutureStatementPrefix());
        somaHideableTextView2.setCurrentText(p0.getValue().getTotalFutureStatement());
        int i4 = WakelockPlusApiCompanion + 115;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void FlutterError(InvestmentAccountHomeState.UI.Disclaimer p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (p0 instanceof InvestmentAccountHomeState.UI.Disclaimer.Hide) {
            ColorUtils().WakelockPlusApiCodec.setVisibility(8);
            return;
        }
        ColorUtils().WakelockPlusApiCodec.setVisibility(0);
        int i4 = WakelockPlusApiCompanion + 95;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        InvestmentAccountHomeActivity investmentAccountHomeActivity = (InvestmentAccountHomeActivity) objArr[0];
        InvestmentAccountHomeState.UI.ToggleEye toggleEye = (InvestmentAccountHomeState.UI.ToggleEye) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 7;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ActivityInvestmentAccountHomeBinding activityInvestmentAccountHomeBindingColorUtils = investmentAccountHomeActivity.ColorUtils();
        boolean z = toggleEye instanceof InvestmentAccountHomeState.UI.ToggleEye.Opened;
        activityInvestmentAccountHomeBindingColorUtils.IsEnabledMessage.setChecked(z);
        activityInvestmentAccountHomeBindingColorUtils.WakelockPlusApiCompanioncodec2.setHide(z);
        activityInvestmentAccountHomeBindingColorUtils.ToggleMessageCompanion.setHide(z);
        activityInvestmentAccountHomeBindingColorUtils.ColorUtilsCompanion.setHide(z);
        int i4 = ToggleMessage + 65;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private final void ColorUtilsCompanion(InvestmentAccountHomeState.UI.See p0) {
        int i;
        float f;
        int i2;
        int i3 = 2 % 2;
        int i4 = ToggleMessage + 47;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            FinanceFutureInformationView financeFutureInformationView = ColorUtils().WakelockPlusApiCompanion;
            boolean z = p0 instanceof InvestmentAccountHomeState.UI.See.Less;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ActivityInvestmentAccountHomeBinding activityInvestmentAccountHomeBindingColorUtils = ColorUtils();
        FinanceFutureInformationView financeFutureInformationView2 = activityInvestmentAccountHomeBindingColorUtils.WakelockPlusApiCompanion;
        boolean z2 = p0 instanceof InvestmentAccountHomeState.UI.See.Less;
        if (z2) {
            int i5 = ToggleMessage + 83;
            WakelockPlusApiCompanion = i5 % 128;
            i = i5 % 2 == 0 ? 116 : 8;
        } else {
            i = 0;
        }
        financeFutureInformationView2.setVisibility(i);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = activityInvestmentAccountHomeBindingColorUtils.ToggleMessage.animate();
        if (z2) {
            f = 0.0f;
        } else {
            int i6 = WakelockPlusApiCompanion + 59;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
            f = 180.0f;
        }
        viewPropertyAnimatorAnimate.rotation(f).start();
        SomaTextView somaTextView = activityInvestmentAccountHomeBindingColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (!(p0 instanceof InvestmentAccountHomeState.UI.See.More)) {
            i2 = br.com.xpinc.finance.investment.account.home.R.string.WakelockPlusApiCodec;
        } else {
            i2 = br.com.xpinc.finance.investment.account.home.R.string.Messages_gKt;
            int i8 = ToggleMessage + 35;
            WakelockPlusApiCompanion = i8 % 128;
            int i9 = i8 % 2;
        }
        somaTextView.setText(getString(i2));
    }

    private final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SomaAlert.Companion companion = SomaAlert.INSTANCE;
        InvestmentAccountHomeActivity investmentAccountHomeActivity = this;
        SomaAlert.Companion.IsEnabledMessage(investmentAccountHomeActivity, null, p0, SomaAlert.Mode.Type.IsEnabledMessageCompanion, SomaAlert.Gravity.Type.ColorUtils, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, false, 66).show();
        int i4 = ToggleMessage + 45;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 68 / 0;
        }
    }

    private final void _CREATION() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 113;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SomaAlert.Companion companion = SomaAlert.INSTANCE;
        String string = getString(br.com.xpinc.finance.investment.account.home.R.string.ToggleMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string, "");
        InvestmentAccountHomeActivity investmentAccountHomeActivity = this;
        SomaAlert.Companion.IsEnabledMessage(investmentAccountHomeActivity, null, string, SomaAlert.Mode.Type.IsEnabledMessage, SomaAlert.Gravity.Type.ColorUtils, 4000L, false, 66).show();
        int i4 = ToggleMessage + 45;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        ColorUtils().IsEnabledMessage.setOnEyeToggleChangeListener(new EyeToggleListener() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity$setupEyeToggle$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // com.xpinc.soma.toggles.EyeToggleListener
            public final void IsEnabledMessageCompanion(boolean p0) {
                int i2 = 2 % 2;
                InvestmentAccountHomeViewModel.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -908666097, ViewCounter.IsEnabledMessageCompanion(), new Object[]{InvestmentAccountHomeActivity.ToggleMessage(this.FlutterError), new InvestmentAccountHomeAction.OnEyeToggleClicked(p0)}, 908666111, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
                int i3 = ColorUtils + 111;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = WakelockPlusApiCompanion + 11;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void WakelockPlusApiCompanioncodec2(InvestmentAccountHomeActivity investmentAccountHomeActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 39;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(investmentAccountHomeActivity, "");
            investmentAccountHomeActivity.onBackPressed();
            throw null;
        }
        Intrinsics.checkNotNullParameter(investmentAccountHomeActivity, "");
        investmentAccountHomeActivity.onBackPressed();
        int i3 = WakelockPlusApiCompanion + 13;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final void CoroutineDebuggingKt() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaToolbar somaToolbar = ColorUtils()._CREATION;
        setSupportActionBar(somaToolbar);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.IsEnabledMessage(getString(br.com.xpinc.finance.investment.account.home.R.string.WakelockPlusApi));
        }
        SomaToolbar.setBackEnabled$default(somaToolbar, this, true, null, 4, null);
        somaToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 63;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                InvestmentAccountHomeActivity.IsEnabledMessageCompanion(this.IsEnabledMessage, view);
                if (i6 != 0) {
                    int i7 = 59 / 0;
                }
            }
        });
        InvestmentAccountHomeActivity investmentAccountHomeActivity = this;
        Drawable drawable = ContextCompat.getDrawable(investmentAccountHomeActivity, br.com.xpinc.finance.investment.account.home.R.drawable.IsEnabledMessage);
        int color = ContextCompat.getColor(investmentAccountHomeActivity, br.com.xpinc.finance.investment.account.home.R.color.FlutterError);
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            int i4 = ToggleMessage + 115;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        somaToolbar.setRightActionIcon(drawable, getString(br.com.xpinc.finance.investment.account.home.R.string.ArtificialStackFrames), new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.InvestmentAccountHomeActivity$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = 2 % 2;
                int i7 = FlutterError + 71;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                InvestmentAccountHomeActivity investmentAccountHomeActivity2 = this.IsEnabledMessage;
                if (i8 == 0) {
                    return InvestmentAccountHomeActivity.WakelockPlusApi(investmentAccountHomeActivity2);
                }
                InvestmentAccountHomeActivity.WakelockPlusApi(investmentAccountHomeActivity2);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i6 = WakelockPlusApiCompanion + 69;
        ToggleMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    private static final Unit CoroutineDebuggingKt(InvestmentAccountHomeActivity investmentAccountHomeActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeActivity, "");
        InvestmentAccountHomeViewModel.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), -908666097, ViewCounter.IsEnabledMessageCompanion(), new Object[]{investmentAccountHomeActivity.Messages_gKt(), InvestmentAccountHomeAction.OnSettingsClicked.INSTANCE}, 908666111, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion());
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 19;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
            int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 872;
            int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 35;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[23], bArr[18], (byte) $$b, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay, keyRepeatTimeout, scrollBarSize, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_share_sheet_copied_text).substring(0, 4).length() + 18, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 33, 285 - TextUtils.indexOf((CharSequence) "", '0', 0), new char[]{0, '\b', 65534, 11, 1, 15, '\f', 6, 1, 65483, '\f', 16, 65483, 65520, 22, 16, 17, 2, '\n', 65504, '\t', '\f'}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_hour_24h_suffix).substring(0, 7).length() + 8, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_share_sheet_link_via).substring(7, 8).length() + 1, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_input_no_input_description).substring(0, 1).length() + 289, new char[]{6, 65534, 65534, 5, 65530, '\t', '\f', 65534, 65533, 65515, 65534, 65530, 5, '\r', 2}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char c = (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
            int i2 = 873 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
            int i3 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 35;
            byte b = $$a[15];
            Object[] objArr5 = new Object[1];
            a(b, b, r13[29], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c, i2, i3, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 872;
                int packedPositionType = 35 - ExpandableListView.getPackedPositionType(0L);
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[18], bArr2[11], bArr2[15], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), tapTimeout, packedPositionType, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i6 = (((1285667588 + (((~((-102828679) | (~iIdentityHashCode))) | (~(1052761854 | iIdentityHashCode))) * (-272))) + (((~((-641195663) | iIdentityHashCode)) | 538366984) * (-272))) + (((~(iIdentityHashCode | 641195662)) | 514394870) * 272)) - 1900301116;
            int i7 = (i6 << 13) ^ i6;
            int i8 = i7 ^ (i7 >>> 17);
            ((int[]) objArr[0])[0] = i8 ^ (i8 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 28, 285 - View.resolveSize(0, 0), new char[]{65484, 65521, 23, 17, 18, 3, 11, '\b', 65535, 20, 65535, 65484, '\n', 65535, '\f', 5}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(3) - 83, false, 1 - TextUtils.lastIndexOf("", '0', 0, 0), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 271, new char[]{65534, 65535, 3, 65534, 65535, '\b', 14, 3, 14, 19, 65506, 65531, '\r', 2, 65501, '\t'}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-1125354712};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-16777216) - Color.rgb(0, 0, 0)), 1187 - Process.getGidForName(""), Gravity.getAbsoluteGravity(0, 0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1900301116, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char packedPositionChild = (char) ((-1) - ExpandableListView.getPackedPositionChild(0L));
                    int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 872;
                    int longPressTimeout = 35 - (ViewConfiguration.getLongPressTimeout() >> 16);
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[18], bArr3[11], bArr3[15], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionChild, threadPriority, longPressTimeout, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) TextUtils.getOffsetBefore("", 0), TextUtils.getOffsetBefore("", 0) + 1090, TextUtils.lastIndexOf("", '0', 0) + 53), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(0);
                    int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 873;
                    int iLastIndexOf = 34 - TextUtils.lastIndexOf("", '0', 0);
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr4[18], bArr4[11], bArr4[15], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cNormalizeMetaState, modifierMetaStateMask, iLastIndexOf, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 33, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.days_text).substring(0, 1).length() + 285, new char[]{0, '\b', 65534, 11, 1, 15, '\f', 6, 1, 65483, '\f', 16, 65483, 65520, 22, 16, 17, 2, '\n', 65504, '\t', '\f'}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 20, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_meta_shortcut_label).substring(0, 5).length() - 3, 291 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), new char[]{6, 65534, 65534, 5, 65530, '\t', '\f', 65534, 65533, 65515, 65534, 65530, 5, '\r', 2}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char bitsPerPixel = (char) ((-1) - ImageFormat.getBitsPerPixel(0));
                        int iRgb = Color.rgb(0, 0, 0) + 16778088;
                        int iBlue = Color.blue(0) + 35;
                        byte b2 = $$a[15];
                        Object[] objArr17 = new Object[1];
                        a(b2, b2, r11[29], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel, iRgb, iBlue, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char bitsPerPixel2 = (char) (ImageFormat.getBitsPerPixel(0) + 1);
                        int fadingEdgeLength = 872 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                        int packedPositionChild2 = 34 - ExpandableListView.getPackedPositionChild(0L);
                        byte[] bArr5 = $$a;
                        Object[] objArr18 = new Object[1];
                        a(bArr5[23], bArr5[18], (byte) $$b, objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel2, fadingEdgeLength, packedPositionChild2, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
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
        int i9 = ((int[]) objArr[3])[0];
        int i10 = ((int[]) objArr[2])[0];
        if (i10 == i9) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i11 = ((int[]) objArr[0])[0];
            int i12 = ((int[]) objArr[2])[0];
            int i13 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i14 = ~(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_hour_24h_suffix).substring(0, 7).codePointAt(6) + 766954329);
            int i15 = i11 + (-1019669852) + (((~(i14 | (-416419841))) | (~((-537724283) | i14))) * (-184)) + ((100723205 | (~((-638447488) | i14)) | (~((-517143046) | i14))) * 184) + 822059848;
            int i16 = (i15 << 13) ^ i15;
            int i17 = i16 ^ (i16 >>> 17);
            ((int[]) objArr19[0])[0] = i17 ^ (i17 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i18 = ToggleMessage;
            int i19 = i18 + 87;
            WakelockPlusApiCompanion = i19 % 128;
            int i20 = i18 + 15;
            WakelockPlusApiCompanion = i20 % 128;
            int i21 = i20 % 2;
            for (int i22 = i19 % 2 != 0 ? 0 : 1; i22 < strArr3.length; i22++) {
                arrayList.add(strArr3[i22]);
            }
        }
        throw new RuntimeException(String.valueOf(i10));
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 111;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
        int i4 = ToggleMessage + 81;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApiCompanioncodec2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        InvestmentAccountHomeActivity investmentAccountHomeActivity = (InvestmentAccountHomeActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 59;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCodec = WakelockPlusApiCodec(investmentAccountHomeActivity);
        if (i3 == 0) {
            int i4 = 31 / 0;
        }
        return unitWakelockPlusApiCodec;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 41;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCodec();
            throw null;
        }
        Unit unitWakelockPlusApiCodec = WakelockPlusApiCodec();
        int i3 = WakelockPlusApiCompanion + 31;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 90 / 0;
        }
        return unitWakelockPlusApiCodec;
    }

    static void ColorUtilsCompanion() {
        ToggleMessageCompanion = -1358414345;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 != 0) {
            int i4 = 89 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 31;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            int i4 = 24 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 91;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setNavigator(Navigator navigator) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 95;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(navigator, "");
        this.navigator = navigator;
        int i4 = ToggleMessage + 81;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setFlutterCrossingManager(FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(flutterCrossingManager, "");
        this.flutterCrossingManager = flutterCrossingManager;
        if (i3 != 0) {
            int i4 = 6 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 123;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    private final void ArtificialStackFrames() {
        IsEnabledMessage(new Object[]{this}, (-1143759198) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion, zzqq.ColorUtilsCompanion(), (-412089193) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.default_popup_window_title).substring(6, 7).codePointAt(0), 1494059532, -1494059521, zzqq.ColorUtilsCompanion());
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(InvestmentAccountHomeActivity investmentAccountHomeActivity) {
        return (Unit) IsEnabledMessage(new Object[]{investmentAccountHomeActivity}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), 1848838657, -1848838652, zzqq.ColorUtilsCompanion());
    }

    private final void ColorUtils(String p0) {
        IsEnabledMessage(new Object[]{this, p0}, R.id.IsEnabledMessageCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 248823108, R.id.IsEnabledMessageCompanion(), 143100627, -143100617, R.id.IsEnabledMessageCompanion());
    }

    private static final InvestmentAccountHomeOptionsAdapter ToggleMessageCompanion(InvestmentAccountHomeActivity investmentAccountHomeActivity) {
        return (InvestmentAccountHomeOptionsAdapter) IsEnabledMessage(new Object[]{investmentAccountHomeActivity}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), 133273796, -133273796, zzqq.ColorUtilsCompanion());
    }

    private final void ColorUtilsCompanion(InvestmentAccountHomeState.UI.ToggleEye p0) {
        IsEnabledMessage(new Object[]{this, p0}, R.id.IsEnabledMessageCompanion(), R.id.IsEnabledMessageCompanion(), (-2074302965) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_minute).substring(0, 5).length(), 581542490, -581542483, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_error_no_fingerprints).substring(0, 1).length() - 749922126);
    }

    private final void FlutterError(String p0) {
        IsEnabledMessage(new Object[]{this, p0}, R.id.IsEnabledMessageCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), -369060192, 369060193, R.id.IsEnabledMessageCompanion());
    }

    private static /* synthetic */ void ColorUtils(InvestmentAccountHomeActivity investmentAccountHomeActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            WakelockPlusApiCompanioncodec2(investmentAccountHomeActivity);
            Callback.onClick_exit();
            int i4 = ToggleMessage + 89;
            WakelockPlusApiCompanion = i4 % 128;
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

    private final InvestmentAccountHomeOptionsAdapter ToggleMessageCompanion() {
        return (InvestmentAccountHomeOptionsAdapter) IsEnabledMessage(new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 148547563, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), 264536690, -264536681, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.hours_text).substring(0, 2).length() - 1802997296);
    }

    public static /* synthetic */ Unit WakelockPlusApi(InvestmentAccountHomeActivity investmentAccountHomeActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 75;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitCoroutineDebuggingKt = CoroutineDebuggingKt(investmentAccountHomeActivity);
        int i4 = ToggleMessage + 101;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitCoroutineDebuggingKt;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(InvestmentAccountHomeActivity investmentAccountHomeActivity) {
        return (Unit) IsEnabledMessage(new Object[]{investmentAccountHomeActivity}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), -375209919, 375209923, zzqq.ColorUtilsCompanion());
    }

    public static /* synthetic */ InvestmentAccountHomeActivity$pullToRefreshViewListener$2$1 ColorUtils(InvestmentAccountHomeActivity investmentAccountHomeActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 115;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return WakelockPlusApiCompanionExternalSyntheticLambda1(investmentAccountHomeActivity);
        }
        WakelockPlusApiCompanionExternalSyntheticLambda1(investmentAccountHomeActivity);
        throw null;
    }

    public static /* synthetic */ VerticalMarginStrategy FlutterError(InvestmentAccountHomeActivity investmentAccountHomeActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 111;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        VerticalMarginStrategy verticalMarginStrategyMessages_gKt = Messages_gKt(investmentAccountHomeActivity);
        int i4 = WakelockPlusApiCompanion + 43;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return verticalMarginStrategyMessages_gKt;
    }

    public static /* synthetic */ Unit IsEnabledMessage(InvestmentAccountHomeActivity investmentAccountHomeActivity, Unit unit) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 29;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(investmentAccountHomeActivity, unit);
        int i4 = ToggleMessage + 1;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ InvestmentAccountHomeOptionsAdapter IsEnabledMessageCompanion(InvestmentAccountHomeActivity investmentAccountHomeActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeOptionsAdapter investmentAccountHomeOptionsAdapter = (InvestmentAccountHomeOptionsAdapter) IsEnabledMessage(new Object[]{investmentAccountHomeActivity}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), 133273796, -133273796, zzqq.ColorUtilsCompanion());
        int i4 = WakelockPlusApiCompanion + 83;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 32 / 0;
        }
        return investmentAccountHomeOptionsAdapter;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion() {
        int iColorUtilsCompanion = zzqq.ColorUtilsCompanion();
        return (Unit) IsEnabledMessage(new Object[0], zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), iColorUtilsCompanion, -1451852397, 1451852400, zzqq.ColorUtilsCompanion());
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(InvestmentAccountHomeActivity investmentAccountHomeActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(investmentAccountHomeActivity, view);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ToggleMessage + 111;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(InvestmentAccountHomeActivity investmentAccountHomeActivity, InvestmentAccountHomeState.UI.FutureWithdrawalWidget futureWithdrawalWidget) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 21;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(investmentAccountHomeActivity, futureWithdrawalWidget);
        int i4 = ToggleMessage + 91;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(InvestmentAccountHomeActivity investmentAccountHomeActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 3;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitArtificialStackFrames = ArtificialStackFrames(investmentAccountHomeActivity);
        int i4 = ToggleMessage + 57;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitArtificialStackFrames;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(InvestmentAccountHomeActivity investmentAccountHomeActivity, Unit unit) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(investmentAccountHomeActivity, unit);
        int i4 = ToggleMessage + 45;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessage() {
        int iColorUtilsCompanion = zzqq.ColorUtilsCompanion();
        return (Unit) IsEnabledMessage(new Object[0], zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), iColorUtilsCompanion, 1600457321, -1600457313, zzqq.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessage(InvestmentAccountHomeActivity investmentAccountHomeActivity) {
        return (Unit) IsEnabledMessage(new Object[]{investmentAccountHomeActivity}, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), -1854401071, 1854401077, zzqq.ColorUtilsCompanion());
    }
}
