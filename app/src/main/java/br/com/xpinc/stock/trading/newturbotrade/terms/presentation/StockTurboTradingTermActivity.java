package br.com.xpinc.stock.trading.newturbotrade.terms.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import br.com.rico.mobile.R;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.financecomponenents.comingsoon.analytics.ComingSoonAnalytics$$ExternalSyntheticLambda0;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.stock.trading.databinding.ActivityStockTurboTradingTermsBinding;
import br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermState;
import br.com.xpinc.stock.widget.xpviewcomponents.extensions.SomaToolbarExtensionsKt;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.samsung.android.sdk.samsungpay.v2.payment.MstManager;
import com.xpinc.soma.toolbar.SomaToolbar;
import io.ktor.client.statement.DefaultHttpResponse;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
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
import o._BOUNDARY;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\n\u001a\u00020\u00118CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\t\u001a\u00020\u00158\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/terms/presentation/StockTurboTradingTermActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "IsEnabledMessage", "ColorUtils", "ColorUtilsCompanion", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/presentation/StockTurboTradingTermViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/trading/newturbotrade/terms/presentation/StockTurboTradingTermViewModel;", "Lbr/com/xpinc/stock/trading/databinding/ActivityStockTurboTradingTermsBinding;", "FlutterError", "Lbr/com/xpinc/stock/trading/databinding/ActivityStockTurboTradingTermsBinding;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTurboTradingTermActivity extends BaseMvvmActivity {
    private static int ColorUtils;
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ActivityStockTurboTradingTermsBinding IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtils;
    private static final byte[] $$c = {60, -23, 83, 101};
    private static final int $$d = 83;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {Ascii.SUB, 62, -27, 48, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 154;
    private static int ToggleMessageCompanion = 0;
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r6, short r7, int r8) {
        /*
            int r6 = r6 * 2
            int r0 = r6 + 1
            byte[] r1 = br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermActivity.$$c
            int r8 = r8 + 4
            int r7 = r7 * 4
            int r7 = r7 + 70
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L15
            r3 = r6
            r7 = r8
            r4 = r2
            goto L2a
        L15:
            r3 = r2
            r5 = r8
            r8 = r7
            r7 = r5
        L19:
            byte r4 = (byte) r8
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L26:
            int r7 = r7 + 1
            r3 = r1[r7]
        L2a:
            int r3 = -r3
            int r8 = r8 + r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermActivity.$$e(byte, short, int):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessage(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i3;
        int i9 = ~(i7 | i8 | i2);
        int i10 = ~((~i2) | i8 | i6);
        int i11 = i9 | i10;
        int i12 = ~(i8 | i6);
        int i13 = (~(i2 | i7)) | (~(i7 | i3)) | i10;
        int i14 = i6 + i3 + i5 + (1787548100 * i4) + (1101416392 * i);
        int i15 = i14 * i14;
        int i16 = (((-61410478) * i6) - 623378432) + (561581232 * i3) + (i11 * (-311495855)) + ((-311495855) * i12) + (311495855 * i13) + (250085376 * i5) + ((-778043392) * i4) + ((-46137344) * i) + (324403200 * i15);
        int i17 = (i6 * (-930662234)) + 656878810 + (i3 * (-930660720)) + (i11 * (-757)) + (i12 * (-757)) + (i13 * 757) + (i5 * (-930661477)) + (i4 * 2052861356) + (i * 749768216) + (i15 * (-2028863488));
        return i16 + ((i17 * i17) * (-1850081280)) != 1 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r7, byte r8, short r9, java.lang.Object[] r10) {
        /*
            int r9 = r9 + 10
            int r7 = r7 * 3
            int r7 = r7 + 67
            int r8 = r8 * 3
            int r8 = 36 - r8
            byte[] r0 = br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermActivity.$$a
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r8
            r7 = r9
            r4 = r2
            goto L2c
        L15:
            r3 = r2
        L16:
            int r8 = r8 + 1
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r9) goto L27
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L27:
            r3 = r0[r8]
            r6 = r3
            r3 = r8
            r8 = r6
        L2c:
            int r7 = r7 + r8
            r8 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermActivity.a(byte, byte, short, java.lang.Object[]):void");
    }

    public StockTurboTradingTermActivity() {
        final StockTurboTradingTermActivity stockTurboTradingTermActivity = this;
        this.ColorUtils = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(StockTurboTradingTermViewModel.class), stockTurboTradingTermActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermActivity$special$$inlined$appViewModel$1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = FlutterError + 33;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = stockTurboTradingTermActivity.getVmFactory();
                int i4 = IsEnabledMessageCompanion + 29;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 89 / 0;
                }
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 23;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return IsEnabledMessage();
                }
                IsEnabledMessage();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    static {
        ToggleMessage = 1;
        FlutterError();
        ColorUtilsCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(StockTurboTradingTermActivity.class, "vm", "getVm()Lbr/com/xpinc/stock/trading/newturbotrade/terms/presentation/StockTurboTradingTermViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = ToggleMessageCompanion + 57;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    private final StockTurboTradingTermViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTurboTradingTermViewModel stockTurboTradingTermViewModel = (StockTurboTradingTermViewModel) this.ColorUtils.FlutterError(this, ColorUtilsCompanion[0]);
        int i4 = IsEnabledMessageCompanion + 15;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return stockTurboTradingTermViewModel;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        IsEnabledMessageCompanion = i2 % 128;
        ActivityStockTurboTradingTermsBinding activityStockTurboTradingTermsBinding = null;
        if (i2 % 2 != 0) {
            super.onCreate(p0);
            this.IsEnabledMessage = ActivityStockTurboTradingTermsBinding.ColorUtils(getLayoutInflater());
            throw null;
        }
        super.onCreate(p0);
        ActivityStockTurboTradingTermsBinding activityStockTurboTradingTermsBindingColorUtils = ActivityStockTurboTradingTermsBinding.ColorUtils(getLayoutInflater());
        this.IsEnabledMessage = activityStockTurboTradingTermsBindingColorUtils;
        if (activityStockTurboTradingTermsBindingColorUtils == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingTermsBindingColorUtils = null;
        }
        setContentView(activityStockTurboTradingTermsBindingColorUtils.getRoot());
        ActivityStockTurboTradingTermsBinding activityStockTurboTradingTermsBinding2 = this.IsEnabledMessage;
        if (activityStockTurboTradingTermsBinding2 == null) {
            int i3 = Messages_gKt + 125;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockTurboTradingTermsBinding.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = IsEnabledMessageCompanion + 83;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 / 5;
            }
        } else {
            activityStockTurboTradingTermsBinding = activityStockTurboTradingTermsBinding2;
        }
        activityStockTurboTradingTermsBinding.setLifecycleOwner(this);
        ColorUtils();
        ColorUtilsCompanion();
        IsEnabledMessage();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermActivity.Messages_gKt
            int r2 = r1 + 93
            int r3 = r2 % 128
            br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermActivity.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L17
            br.com.xpinc.stock.trading.databinding.ActivityStockTurboTradingTermsBinding r2 = r4.IsEnabledMessage
            r3 = 30
            int r3 = r3 / 0
            if (r2 != 0) goto L28
            goto L1b
        L17:
            br.com.xpinc.stock.trading.databinding.ActivityStockTurboTradingTermsBinding r2 = r4.IsEnabledMessage
            if (r2 != 0) goto L28
        L1b:
            int r1 = r1 + 81
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermActivity.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r2 = 0
        L28:
            br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock r0 = r2.ColorUtils
            br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermActivity$$ExternalSyntheticLambda1 r1 = new br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermActivity$$ExternalSyntheticLambda1
            r1.<init>()
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermActivity.IsEnabledMessage():void");
    }

    private static final void ColorUtilsCompanion(StockTurboTradingTermActivity stockTurboTradingTermActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingTermActivity, "");
        stockTurboTradingTermActivity.IsEnabledMessageCompanion().ColorUtils();
        int i4 = Messages_gKt + 89;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        ActivityStockTurboTradingTermsBinding activityStockTurboTradingTermsBinding = this.IsEnabledMessage;
        if (activityStockTurboTradingTermsBinding == null) {
            int i2 = IsEnabledMessageCompanion + 41;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTurboTradingTermsBinding = null;
        }
        SomaToolbar somaToolbar = activityStockTurboTradingTermsBinding.FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaToolbar, "");
        SomaToolbarExtensionsKt.FlutterError(somaToolbar, this, null, false, 6);
        int i4 = IsEnabledMessageCompanion + 25;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        IsEnabledMessageCompanion().IsEnabledMessage().observe(this, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 109;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StockTurboTradingTermActivity.ColorUtils(this.ColorUtilsCompanion, (StockTurboTradingTermState) obj);
                int i5 = ColorUtils + 101;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtils;
                }
                throw null;
            }
        }));
        int i2 = Messages_gKt + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit ColorUtilsCompanion(StockTurboTradingTermActivity stockTurboTradingTermActivity, StockTurboTradingTermState stockTurboTradingTermState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingTermActivity, "");
        if (!(!(stockTurboTradingTermState instanceof StockTurboTradingTermState.TermSaved))) {
            int i4 = IsEnabledMessageCompanion + 63;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                stockTurboTradingTermActivity.setResult(-1);
                stockTurboTradingTermActivity.finish();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            stockTurboTradingTermActivity.setResult(-1);
            stockTurboTradingTermActivity.finish();
        } else {
            if (!(stockTurboTradingTermState instanceof StockTurboTradingTermState.TermError)) {
                throw new NoWhenBranchMatchedException();
            }
            int i5 = IsEnabledMessageCompanion + 1;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            stockTurboTradingTermActivity.finish();
        }
        return Unit.INSTANCE;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(item, "");
            super.onOptionsItemSelected(item);
            finish();
            return false;
        }
        Intrinsics.checkNotNullParameter(item, "");
        super.onOptionsItemSelected(item);
        finish();
        return true;
    }

    /* JADX INFO: renamed from: br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/terms/presentation/StockTurboTradingTermActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "Landroid/content/Intent;", "ColorUtils", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        public static Intent ColorUtils(Context p0, String p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intent = new Intent(p0, (Class<?>) StockTurboTradingTermActivity.class);
            intent.putExtra("QUOTE_NAME", p1);
            int i2 = ColorUtilsCompanion + 53;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return intent;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static void b(int i, boolean z, int i2, int i3, char[] cArr, Object[] objArr) throws Throwable {
        int i4;
        long j;
        int i5 = 2 % 2;
        _BOUNDARY _boundary = new _BOUNDARY();
        char[] cArr2 = new char[i];
        _boundary.FlutterError = 0;
        while (true) {
            i4 = 1215721483;
            j = 0;
            if (_boundary.FlutterError >= i) {
                break;
            }
            _boundary.IsEnabledMessageCompanion = cArr[_boundary.FlutterError];
            cArr2[_boundary.FlutterError] = (char) (i3 + _boundary.IsEnabledMessageCompanion);
            int i6 = _boundary.FlutterError;
            try {
                Object[] objArr2 = {Integer.valueOf(cArr2[i6]), Integer.valueOf(ColorUtils)};
                Object objColorUtils = ICustomTabsService.ColorUtils(-328836394);
                if (objColorUtils == null) {
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), 2517 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 40, 399886098, false, "z", new Class[]{Integer.TYPE, Integer.TYPE});
                }
                cArr2[i6] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {_boundary, _boundary};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1215721483);
                if (objColorUtils2 == null) {
                    byte b = (byte) 0;
                    byte b2 = b;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getKeyRepeatDelay() >> 16), 2348 - (ViewConfiguration.getJumpTapTimeout() >> 16), 42 - (ViewConfiguration.getPressedStateDuration() >> 16), -1278874161, false, $$e(b, b2, (byte) (b2 - 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils2).invoke(null, objArr3);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        if (i2 > 0) {
            _boundary.ColorUtils = i2;
            char[] cArr3 = new char[i];
            System.arraycopy(cArr2, 0, cArr3, 0, i);
            System.arraycopy(cArr3, 0, cArr2, i - _boundary.ColorUtils, _boundary.ColorUtils);
            System.arraycopy(cArr3, _boundary.ColorUtils, cArr2, 0, i - _boundary.ColorUtils);
        }
        if (z) {
            int i7 = $11 + 123;
            $10 = i7 % 128;
            int i8 = i7 % 2;
            char[] cArr4 = new char[i];
            _boundary.FlutterError = 0;
            while (_boundary.FlutterError < i) {
                int i9 = $10 + 89;
                $11 = i9 % 128;
                int i10 = i9 % 2;
                cArr4[_boundary.FlutterError] = cArr2[(i - _boundary.FlutterError) - 1];
                try {
                    Object[] objArr4 = {_boundary, _boundary};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(i4);
                    if (objColorUtils3 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (ViewConfiguration.getZoomControlsTimeout() > j ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j ? 0 : -1))), ImageFormat.getBitsPerPixel(0) + 2349, 43 - (SystemClock.elapsedRealtime() > j ? 1 : (SystemClock.elapsedRealtime() == j ? 0 : -1)), -1278874161, false, $$e(b3, b4, (byte) (b4 - 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils3).invoke(null, objArr4);
                    i4 = 1215721483;
                    j = 0;
                } catch (Throwable th2) {
                    Throwable cause2 = th2.getCause();
                    if (cause2 == null) {
                        throw th2;
                    }
                    throw cause2;
                }
            }
            int i11 = $11 + 77;
            $10 = i11 % 128;
            int i12 = i11 % 2;
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            int i4 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 872;
            int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 36;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[18]), (byte) (-bArr[34]), (byte) (-bArr[23]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), i4, packedPositionChild, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 21, true, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_year_picker_pane_title).substring(1, 2).codePointAt(0) - 79, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_sym_shortcut_label).substring(0, 4).codePointAt(2) + 159, new char[]{'\b', 0, '\f', '\t', 65504, '\n', 2, 17, 16, 22, 65520, 65483, 16, '\f', 65483, 1, 6, '\f', 15, 1, 11, 65534}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_poll_after_selection).substring(0, 6).length() + 9, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 23, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_searchview_description_submit).substring(6, 7).codePointAt(0) + PsExtractor.VIDEO_STREAM_MASK, new char[]{'\t', '\f', 65534, 65533, 65515, 65534, 65530, 5, '\r', 2, 6, 65534, 65534, 5, 65530}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cIndexOf = (char) TextUtils.indexOf("", "", 0);
            int i5 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 872;
            int iIndexOf = 35 - TextUtils.indexOf("", "");
            byte b = $$a[15];
            Object[] objArr5 = new Object[1];
            a(b, r19[22], b, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, i5, iIndexOf, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                int iBlue = Color.blue(0) + 872;
                int iIndexOf2 = 35 - TextUtils.indexOf("", "", 0);
                Object[] objArr6 = new Object[1];
                a(r2[8], r2[15], (byte) (-$$a[18]), objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(edgeSlop, iBlue, iIndexOf2, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr7[2])[0];
            int i7 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i8 = ~iIdentityHashCode;
            int i9 = ((((-721661180) + (((~(385956330 | i8)) | 685671952) * 184)) + ((iIdentityHashCode | 301994080) * (-184))) + ((~((-769634203) | i8)) * 184)) - 121278536;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(14) - 82, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 232, new char[]{'\b', 65535, 20, 65535, 65484, '\n', 65535, '\f', 5, 65484, 65521, 23, 17, 18, 3, 11}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.close_drawer).substring(15, 16).codePointAt(0) - 94, true, 4 - ExpandableListView.getPackedPositionChild(0L), View.MeasureSpec.getSize(0) + 271, new char[]{14, '\b', 65535, 65534, 3, 65535, 65534, '\t', 65501, 2, '\r', 65531, 65506, 19, 14, 3}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-200605143};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) Color.red(0), 1188 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (ViewConfiguration.getJumpTapTimeout() >> 16) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -121278536, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 1);
                    int i12 = 873 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                    int capsMode = TextUtils.getCapsMode("", 0, 0) + 35;
                    Object[] objArr12 = new Object[1];
                    a(r15[8], r15[15], (byte) (-$$a[18]), objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel, i12, capsMode, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) TextUtils.getOffsetAfter("", 0), 1090 - (ViewConfiguration.getJumpTapTimeout() >> 16), 51 - ExpandableListView.getPackedPositionChild(0L)), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0));
                    int iKeyCodeFromString = KeyEvent.keyCodeFromString("") + 872;
                    int touchSlop = 35 - (ViewConfiguration.getTouchSlop() >> 8);
                    Object[] objArr13 = new Object[1];
                    a(r7[8], r7[15], (byte) (-$$a[18]), objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, iKeyCodeFromString, touchSlop, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_searchview_description_submit).substring(6, 7).codePointAt(0) - 10, true, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.zxing_msg_camera_framework_bug).substring(18, 19).codePointAt(0) - 10, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_range_picker_scroll_to_previous_month).substring(6, 8).codePointAt(0) + 236, new char[]{'\b', 0, '\f', '\t', 65504, '\n', 2, 17, 16, 22, 65520, 65483, 16, '\f', 65483, 1, 6, '\f', 15, 1, 11, 65534}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(Drawable.resolveOpacity(0, 0) + 15, false, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 12, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 254, new char[]{'\t', '\f', 65534, 65533, 65515, 65534, 65530, 5, '\r', 2, 6, 65534, 65534, 5, 65530}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char edgeSlop2 = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                        int maximumDrawingCacheSize = 872 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                        int i13 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 34;
                        byte b2 = $$a[15];
                        Object[] objArr16 = new Object[1];
                        a(b2, r10[22], b2, objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(edgeSlop2, maximumDrawingCacheSize, i13, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                        int i14 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 871;
                        int iMyTid = (Process.myTid() >> 22) + 35;
                        byte[] bArr2 = $$a;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-bArr2[18]), (byte) (-bArr2[34]), (byte) (-bArr2[23]), objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatTimeout, i14, iMyTid, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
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
        int i15 = ((int[]) objArr[3])[0];
        int i16 = ((int[]) objArr[2])[0];
        if (i16 != i15) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i17 = IsEnabledMessageCompanion + 41;
                Messages_gKt = i17 % 128;
                int i18 = i17 % 2;
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            Toast.makeText((Context) null, i16 / (((i16 - 1) * i16) % 2), 0).show();
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i19 = ((int[]) objArr[0])[0];
            int i20 = ((int[]) objArr[2])[0];
            int i21 = ((int[]) objArr[3])[0];
            String[] strArr3 = (String[]) objArr[1];
            int i22 = (~(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_quiz_after_sngl_false).substring(0, 11).length() - 228067907)) | 984374518;
            int i23 = i19 + (-1456688039) + (i22 * 495) + (((~i22) | 170134662) * 495);
            int i24 = (i23 << 13) ^ i23;
            int i25 = i24 ^ (i24 >>> 17);
            ((int[]) objArr18[0])[0] = i25 ^ (i25 << 5);
            return;
        }
        int i26 = Messages_gKt + 85;
        IsEnabledMessageCompanion = i26 % 128;
        int i27 = i26 % 2;
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i28 = ((int[]) objArr[0])[0];
        int i29 = ((int[]) objArr[2])[0];
        int i30 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int iIdentityHashCode2 = System.identityHashCode(this);
        int i31 = ~iIdentityHashCode2;
        int i32 = i28 + 1430017639 + (((~((-498107066) | i31)) | 657483467) * MstManager.ERROR_SPAY_MST_NOT_PREPARED) + (((~(iIdentityHashCode2 | (-498107066))) | 87032457 | (~(1068558075 | i31))) * (-301)) + ((~(i31 | 657483467)) * 301);
        int i33 = (i32 << 13) ^ i32;
        int i34 = i33 ^ (i33 >>> 17);
        ((int[]) objArr19[0])[0] = i34 ^ (i34 << 5);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockTurboTradingTermActivity stockTurboTradingTermActivity = (StockTurboTradingTermActivity) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = IsEnabledMessageCompanion + 121;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockTurboTradingTermActivity stockTurboTradingTermActivity = (StockTurboTradingTermActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(stockTurboTradingTermActivity);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 91;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static void FlutterError() {
        ColorUtils = -1358414363;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = IsEnabledMessageCompanion + 113;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        IsEnabledMessage(new Object[]{this}, DefaultHttpResponse.IsEnabledMessage(), DefaultHttpResponse.IsEnabledMessage(), -1633271650, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1633271651);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = IsEnabledMessageCompanion + 43;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(StockTurboTradingTermActivity stockTurboTradingTermActivity, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 71;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 != 0) {
            objArr[0] = stockTurboTradingTermActivity;
            objArr[1] = view;
            int iFlutterError = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
            int iFlutterError2 = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
            IsEnabledMessage(objArr, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), iFlutterError, 621453210, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), iFlutterError2, -621453210);
            obj.hashCode();
            throw null;
        }
        objArr[0] = stockTurboTradingTermActivity;
        objArr[1] = view;
        int iFlutterError3 = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
        int iFlutterError4 = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
        IsEnabledMessage(objArr, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), iFlutterError3, 621453210, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), iFlutterError4, -621453210);
        int i3 = IsEnabledMessageCompanion + 43;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(StockTurboTradingTermActivity stockTurboTradingTermActivity, StockTurboTradingTermState stockTurboTradingTermState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockTurboTradingTermActivity, stockTurboTradingTermState);
        int i4 = Messages_gKt + 77;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }
}
