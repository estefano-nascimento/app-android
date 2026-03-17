package br.com.xpinc.trading.orderdetail.presentation;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.fragment.app.FragmentManager;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.view.NavController;
import androidx.view.NavDirections;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.commons.shared.navcontroller.NavControllerProvider;
import br.com.xpinc.commons.shared.navcontroller.NavControllerProviderKt;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.commons.extensions.ActivityExtensionsKt;
import br.com.xpinc.stock.commons.extensions.FragmentManagerExtensionsKt;
import br.com.xpinc.stock.commonsui.header.presentation.view.StockHeaderFragment;
import br.com.xpinc.stock.widget.xpviewcomponents.extensions.SomaToolbarExtensionsKt;
import br.com.xpinc.trading.orderdetail.R;
import br.com.xpinc.trading.orderdetail.databinding.StockTradingOrderDetailActivityBinding;
import br.com.xpinc.trading.orderdetail.presentation.StockTradingDetailViewModelState;
import br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel;
import br.com.xpinc.trading.orderdetail.presentation.view.StockTradingDetailFragmentDirections;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.wallet.WalletConstants;
import com.google.common.base.Ascii;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import com.xpinc.soma.toolbar.SomaToolbar;
import io.reactivex.internal.operators.single.SingleTimer;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Random;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsCallbackDefault;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 *2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u0003J\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003R\u001b\u0010\u0010\u001a\u00020\u00178CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0010\u0010\u001aR\u0018\u0010\r\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001b8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010\u001c\u001a\u00020!8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\"\u001a\u0004\b\u001c\u0010#R\u0014\u0010\u001e\u001a\u00020$8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b \u0010%R\"\u0010\n\u001a\u00020&8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\r\u0010'\u001a\u0004\b\u0018\u0010(\"\u0004\b \u0010)"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingOrderDetailActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "WakelockPlusApi", "ToggleMessageCompanion", "Messages_gKt", "IsEnabledMessageCompanion", "WakelockPlusApiCompanion", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "Landroid/content/Intent;", "startActivity", "(Landroid/content/Intent;)V", "finish", "onBackPressed", "Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingOrderDetailViewModel;", "ToggleMessage", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingOrderDetailViewModel;", "Lbr/com/xpinc/trading/orderdetail/databinding/StockTradingOrderDetailActivityBinding;", "IsEnabledMessage", "Lbr/com/xpinc/trading/orderdetail/databinding/StockTradingOrderDetailActivityBinding;", "FlutterError", "()Lbr/com/xpinc/trading/orderdetail/databinding/StockTradingOrderDetailActivityBinding;", "ColorUtils", "Landroidx/navigation/NavController;", "Lbr/com/xpinc/commons/shared/navcontroller/NavControllerProvider;", "()Landroidx/navigation/NavController;", "Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingOrderDetailActivity$updateOrderReceiver$1;", "Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingOrderDetailActivity$updateOrderReceiver$1;", "Lbr/com/xpinc/stock/commonsui/header/presentation/view/StockHeaderFragment;", "Lbr/com/xpinc/stock/commonsui/header/presentation/view/StockHeaderFragment;", "()Lbr/com/xpinc/stock/commonsui/header/presentation/view/StockHeaderFragment;", "(Lbr/com/xpinc/stock/commonsui/header/presentation/view/StockHeaderFragment;)V", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderDetailActivity extends BaseMvvmActivity {
    private static int ArtificialStackFrames;
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static char ToggleMessageCompanion;
    private static long WakelockPlusApi;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private StockTradingOrderDetailActivityBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public StockHeaderFragment WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtilsCompanion;
    private static final byte[] $$c = {107, 66, -42, 41};
    private static final int $$d = 225;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {109, 90, -2, -64, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 22;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final NavControllerProvider IsEnabledMessage = NavControllerProviderKt.ColorUtilsCompanion(this, R.id.WakelockPlusApiCompanioncodec2);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final StockTradingOrderDetailActivity$updateOrderReceiver$1 FlutterError = new BroadcastReceiver() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity$updateOrderReceiver$1
        private static final byte[] $$c = {19, 95, -43, 115};
        private static final int $$d = 22;
        private static int $10 = 0;
        private static int $11 = 1;
        private static final byte[] $$a = {Ascii.US, -34, 107, -91, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
        private static final int $$b = 26;
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;
        private static char[] ColorUtilsCompanion = {20825, 20810, 20804, 20840, 20819, 20814, 20801, 20820, 20750, 20807, 20830, 20813, 20805, 20851, 20812, 20803, 20808, 20809, 20850, 20816, 20815, 20811, 20818, 20822, 20835};
        private static char IsEnabledMessage = 25791;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$e(short r6, short r7, short r8) {
            /*
                int r6 = r6 + 4
                int r8 = r8 + 119
                byte[] r0 = br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity$updateOrderReceiver$1.$$c
                int r7 = r7 * 4
                int r7 = 1 - r7
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L12
                r3 = r7
                r4 = r2
                goto L24
            L12:
                r3 = r2
            L13:
                int r6 = r6 + 1
                int r4 = r3 + 1
                byte r5 = (byte) r8
                r1[r3] = r5
                if (r4 != r7) goto L22
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L22:
                r3 = r0[r6]
            L24:
                int r3 = -r3
                int r8 = r8 + r3
                r3 = r4
                goto L13
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity$updateOrderReceiver$1.$$e(short, short, short):java.lang.String");
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x002f). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static void a(byte r6, byte r7, int r8, java.lang.Object[] r9) {
            /*
                int r0 = 25 - r8
                byte[] r1 = br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity$updateOrderReceiver$1.$$a
                int r6 = r6 * 3
                int r6 = r6 + 4
                int r7 = r7 * 3
                int r7 = 73 - r7
                byte[] r0 = new byte[r0]
                int r8 = 24 - r8
                r2 = 0
                if (r1 != 0) goto L17
                r7 = r6
                r3 = r8
                r4 = r2
                goto L2f
            L17:
                r3 = r2
            L18:
                r5 = r7
                r7 = r6
                r6 = r5
                byte r4 = (byte) r6
                r0[r3] = r4
                int r4 = r3 + 1
                if (r3 != r8) goto L2a
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                r9[r2] = r6
                return
            L2a:
                r3 = r1[r7]
                r5 = r7
                r7 = r6
                r6 = r5
            L2f:
                int r3 = -r3
                int r6 = r6 + 1
                int r7 = r7 + r3
                r3 = r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity$updateOrderReceiver$1.a(byte, byte, int, java.lang.Object[]):void");
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context p0, Intent p1) throws Throwable {
            Object[] objArr;
            char c;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 41;
            ColorUtils = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            if (p1 != null) {
                StockTradingOrderDetailActivity.IsEnabledMessageCompanion(this.FlutterError).ColorUtilsCompanion((StockTradingOrderDetailUIModel) p1.getParcelableExtra("ORDER_DETAIL_MODEL"));
                int i3 = ColorUtils + 21;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
            }
            Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
            if (objColorUtils == null) {
                char defaultSize = (char) View.getDefaultSize(0, 0);
                int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 872;
                int i5 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 34;
                byte b = $$a[15];
                byte b2 = b;
                Object[] objArr2 = new Object[1];
                a(b, b2, b2, objArr2);
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(defaultSize, doubleTapTimeout, i5, 573025130, false, (String) objArr2[0], null);
            }
            long j = ((Field) objColorUtils).getLong(null);
            Object[] objArr3 = new Object[1];
            b((byte) (76 - Gravity.getAbsoluteGravity(0, 0)), new char[]{7, 6, 7, 2, 22, 15, 3, 7, 24, 0, '\r', 18, 1, 0, '\f', 17, 14, 21, '\n', 24, 16, 20}, 23 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), objArr3);
            Class<?> cls = Class.forName((String) objArr3[0]);
            Object[] objArr4 = new Object[1];
            b((byte) (58 - ExpandableListView.getPackedPositionChild(0L)), new char[]{'\r', '\n', '\t', 16, 2, 14, 3, 17, 11, 7, '\f', '\t', 16, '\f', 13882}, 15 - Color.green(0), objArr4);
            long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
            Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
            if (objColorUtils2 == null) {
                int i6 = 873 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 35;
                byte b3 = (byte) ($$b & 44);
                byte[] bArr = $$a;
                Object[] objArr5 = new Object[1];
                a(b3, bArr[18], bArr[23], objArr5);
                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), i6, keyRepeatDelay, -1719256914, false, (String) objArr5[0], null);
            }
            if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
                int i7 = IsEnabledMessageCompanion + 53;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils3 == null) {
                    char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0'));
                    int windowTouchSlop = 872 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                    int i9 = 34 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                    byte[] bArr2 = $$a;
                    Object[] objArr6 = new Object[1];
                    a(bArr2[34], bArr2[11], bArr2[7], objArr6);
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, windowTouchSlop, i9, 1224434860, false, (String) objArr6[0], null);
                }
                Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
                objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
                int i10 = ((int[]) objArr7[2])[0];
                int i11 = ((int[]) objArr7[3])[0];
                String[] strArr = (String[]) objArr7[1];
                int i12 = ~((int) SystemClock.elapsedRealtime());
                int i13 = (-1661934936) + (((~((-928445037) | i12)) | (-227145497)) * (-933)) + (((~(i12 | (-227145497))) | 143197456) * 933) + 256246035;
                int i14 = (i13 << 13) ^ i13;
                int i15 = i14 ^ (i14 >>> 17);
                ((int[]) objArr[0])[0] = i15 ^ (i15 << 5);
                c = 3;
            } else {
                Object[] objArr8 = new Object[1];
                b((byte) (View.combineMeasuredStates(0, 0) + 53), new char[]{6, 11, 21, '\b', '\t', '\r', 7, 6, 5, '\t', '\n', 3, 2, '\t', '\r', '\f'}, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 16, objArr8);
                Class<?> cls2 = Class.forName((String) objArr8[0]);
                Object[] objArr9 = new Object[1];
                b((byte) (92 - TextUtils.lastIndexOf("", '0', 0, 0)), new char[]{22, 7, '\n', 7, '\f', 22, 5, 2, 1, '\b', 1, 19, 20, 21, 7, 17}, 16 - View.MeasureSpec.makeMeasureSpec(0, 0), objArr9);
                int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
                try {
                    Object[] objArr10 = {-911242395};
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                    if (objColorUtils4 == null) {
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (Process.myPid() >> 22), KeyEvent.keyCodeFromString("") + 1188, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                    }
                    Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -628687964, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                    Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                    if (objColorUtils5 == null) {
                        char cArgb = (char) Color.argb(0, 0, 0, 0);
                        int absoluteGravity = 872 - Gravity.getAbsoluteGravity(0, 0);
                        int defaultSize2 = 35 - View.getDefaultSize(0, 0);
                        byte[] bArr3 = $$a;
                        Object[] objArr12 = new Object[1];
                        a(bArr3[34], bArr3[11], bArr3[7], objArr12);
                        objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cArgb, absoluteGravity, defaultSize2, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), TextUtils.indexOf("", "") + 1090, 52 - TextUtils.getCapsMode("", 0, 0)), Boolean.TYPE});
                    }
                    objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                    Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                    if (objColorUtils6 == null) {
                        char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                        int doubleTapTimeout2 = 872 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                        int offsetBefore = TextUtils.getOffsetBefore("", 0) + 35;
                        byte[] bArr4 = $$a;
                        Object[] objArr13 = new Object[1];
                        a(bArr4[34], bArr4[11], bArr4[7], objArr13);
                        objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(touchSlop, doubleTapTimeout2, offsetBefore, 1224434860, false, (String) objArr13[0], null);
                    }
                    ((Field) objColorUtils6).set(null, objArr);
                    try {
                        Object[] objArr14 = new Object[1];
                        b((byte) (View.MeasureSpec.makeMeasureSpec(0, 0) + 76), new char[]{7, 6, 7, 2, 22, 15, 3, 7, 24, 0, '\r', 18, 1, 0, '\f', 17, 14, 21, '\n', 24, 16, 20}, (Process.myPid() >> 22) + 22, objArr14);
                        Class<?> cls3 = Class.forName((String) objArr14[0]);
                        Object[] objArr15 = new Object[1];
                        b((byte) (59 - (KeyEvent.getMaxKeyCode() >> 16)), new char[]{'\r', '\n', '\t', 16, 2, 14, 3, 17, 11, 7, '\f', '\t', 16, '\f', 13882}, 15 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), objArr15);
                        long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                        Long lValueOf = Long.valueOf(jLongValue2);
                        Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                        if (objColorUtils7 == null) {
                            char cIndexOf2 = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0'));
                            int windowTouchSlop2 = 872 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                            int deadChar = KeyEvent.getDeadChar(0, 0) + 35;
                            byte b4 = (byte) ($$b & 44);
                            byte[] bArr5 = $$a;
                            Object[] objArr16 = new Object[1];
                            a(b4, bArr5[18], bArr5[23], objArr16);
                            objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf2, windowTouchSlop2, deadChar, -1719256914, false, (String) objArr16[0], null);
                        }
                        ((Field) objColorUtils7).set(null, lValueOf);
                        Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                        Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                        if (objColorUtils8 == null) {
                            char c2 = (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
                            int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 872;
                            int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 35;
                            byte b5 = $$a[15];
                            byte b6 = b5;
                            Object[] objArr17 = new Object[1];
                            a(b5, b6, b6, objArr17);
                            objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c2, scrollBarFadeDuration, minimumFlingVelocity, 573025130, false, (String) objArr17[0], null);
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
                int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                int i21 = ~iMaxMemory;
                int i22 = i18 + 1617556920 + (((~((-612366075) | i21)) | 543224458) * (-90)) + (((~((-612366075) | iMaxMemory)) | (-612366075)) * (-45)) + (((~(iMaxMemory | (-543224459))) | (-612366075) | (~(i21 | 543224458))) * 45);
                int i23 = (i22 << 13) ^ i22;
                int i24 = i23 ^ (i23 >>> 17);
                ((int[]) objArr18[0])[0] = i24 ^ (i24 << 5);
                return;
            }
            ArrayList arrayList = new ArrayList();
            String[] strArr3 = (String[]) objArr[1];
            if (strArr3 != null) {
                int i25 = ColorUtils + 115;
                IsEnabledMessageCompanion = i25 % 128;
                int i26 = i25 % 2 != 0 ? 0 : 1;
                while (i26 < strArr3.length) {
                    int i27 = ColorUtils + 99;
                    IsEnabledMessageCompanion = i27 % 128;
                    if (i27 % 2 == 0) {
                        arrayList.add(strArr3[i26]);
                        i26 += 95;
                    } else {
                        arrayList.add(strArr3[i26]);
                        i26++;
                    }
                }
            }
            throw new RuntimeException(String.valueOf(i17));
        }

        private static void b(byte b, char[] cArr, int i, Object[] objArr) throws Throwable {
            int i2;
            Object obj;
            int length;
            char[] cArr2;
            int i3 = 2;
            int i4 = 2 % 2;
            WakelockPlusApiCompanionExternalSyntheticLambda0 wakelockPlusApiCompanionExternalSyntheticLambda0 = new WakelockPlusApiCompanionExternalSyntheticLambda0();
            char[] cArr3 = ColorUtilsCompanion;
            int i5 = 115803413;
            int i6 = -1;
            Object obj2 = null;
            if (cArr3 != null) {
                int i7 = $10 + 25;
                $11 = i7 % 128;
                if (i7 % 2 == 0) {
                    length = cArr3.length;
                    cArr2 = new char[length];
                } else {
                    length = cArr3.length;
                    cArr2 = new char[length];
                }
                int i8 = 0;
                while (i8 < length) {
                    int i9 = $10 + 49;
                    $11 = i9 % 128;
                    int i10 = i9 % i3;
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr3[i8])};
                        Object objColorUtils = ICustomTabsService.ColorUtils(i5);
                        if (objColorUtils == null) {
                            byte b2 = (byte) i6;
                            byte b3 = (byte) (b2 + 1);
                            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (64822 - Process.getGidForName("")), 1221 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 25 - MotionEvent.axisFromString(""), -44787503, false, $$e(b2, b3, b3), new Class[]{Integer.TYPE});
                        }
                        cArr2[i8] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                        i8++;
                        i3 = 2;
                        i5 = 115803413;
                        i6 = -1;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                }
                cArr3 = cArr2;
            }
            Object[] objArr3 = {Integer.valueOf(IsEnabledMessage)};
            Object objColorUtils2 = ICustomTabsService.ColorUtils(115803413);
            if (objColorUtils2 == null) {
                byte b4 = (byte) (-1);
                byte b5 = (byte) (b4 + 1);
                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (View.MeasureSpec.getMode(0) + 64823), 1221 - TextUtils.getOffsetBefore("", 0), 25 - TextUtils.lastIndexOf("", '0'), -44787503, false, $$e(b4, b5, b5), new Class[]{Integer.TYPE});
            }
            char cCharValue = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
            char[] cArr4 = new char[i];
            if (i % 2 != 0) {
                i2 = i - 1;
                cArr4[i2] = (char) (cArr[i2] - b);
            } else {
                i2 = i;
            }
            if (i2 > 1) {
                int i11 = $10 + 73;
                $11 = i11 % 128;
                int i12 = i11 % 2;
                wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion = 0;
                while (wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion < i2) {
                    wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError = cArr[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion];
                    wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage = cArr[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1];
                    if (wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError == wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage) {
                        int i13 = $11 + 75;
                        $10 = i13 % 128;
                        if (i13 % 2 != 0) {
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = (char) (wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError * b);
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion >>> 1] = (char) (wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage >>> b);
                        } else {
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = (char) (wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError - b);
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = (char) (wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage - b);
                        }
                        obj = obj2;
                    } else {
                        Object[] objArr4 = {wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0};
                        Object objColorUtils3 = ICustomTabsService.ColorUtils(870301042);
                        if (objColorUtils3 == null) {
                            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getOffsetBefore("", 0), 131 - ((byte) KeyEvent.getModifierMetaStateMask()), TextUtils.lastIndexOf("", '0', 0) + 25, -932437834, false, "v", new Class[]{Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class});
                        }
                        if (((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue() == wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion) {
                            try {
                                Object[] objArr5 = {wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0};
                                Object objColorUtils4 = ICustomTabsService.ColorUtils(-884257853);
                                if (objColorUtils4 == null) {
                                    byte b6 = (byte) (-1);
                                    byte b7 = (byte) (b6 + 1);
                                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (19930 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), ImageFormat.getBitsPerPixel(0) + 401, 29 - TextUtils.lastIndexOf("", '0', 0, 0), 821614087, false, $$e(b6, b7, (byte) (b7 + 1)), new Class[]{Object.class, Object.class, Integer.TYPE, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Integer.TYPE, Object.class, Integer.TYPE, Object.class});
                                }
                                obj = null;
                                int iIntValue = ((Integer) ((Method) objColorUtils4).invoke(null, objArr5)).intValue();
                                int i14 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                                cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr3[iIntValue];
                                cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr3[i14];
                            } catch (Throwable th2) {
                                Throwable cause2 = th2.getCause();
                                if (cause2 == null) {
                                    throw th2;
                                }
                                throw cause2;
                            }
                        } else {
                            obj = null;
                            if (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion == wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                                wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion = ((wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion + cCharValue) - 1) % cCharValue;
                                wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion = ((wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion + cCharValue) - 1) % cCharValue;
                                int i15 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion;
                                int i16 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                                cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr3[i15];
                                cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr3[i16];
                            } else {
                                int i17 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                                int i18 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion;
                                cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr3[i17];
                                cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr3[i18];
                            }
                        }
                    }
                    wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion += 2;
                    obj2 = obj;
                }
            }
            for (int i19 = 0; i19 < i; i19++) {
                cArr4[i19] = (char) (cArr4[i19] ^ 13722);
            }
            objArr[0] = new String(cArr4);
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:20:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0023 -> B:23:0x0025). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r5, int r6, short r7) {
        /*
            int r7 = r7 * 3
            int r7 = 1 - r7
            int r5 = r5 * 4
            int r5 = r5 + 4
            int r6 = 68 - r6
            byte[] r0 = br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity.$$c
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r4 = r6
            r6 = r7
            r3 = r2
            goto L25
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L23
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L23:
            r4 = r0[r5]
        L25:
            int r6 = r6 + r4
            int r5 = r5 + 1
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity.$$e(short, int, short):java.lang.String");
    }

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i4;
        int i8 = i7 | i;
        int i9 = ~(i8 | i6);
        int i10 = (~i6) | (~((~i) | i4));
        int i11 = (~(i6 | i)) | (~(i7 | i6)) | (~i8);
        int i12 = i4 + i + i3 + ((-953487067) * i5) + ((-1992133889) * i2);
        int i13 = i12 * i12;
        int i14 = (1737059190 * i4) + 1765277696 + (1051104396 * i) + (i9 * (-342977397)) + (342977397 * i10) + ((-342977397) * i11) + (1394081792 * i3) + ((-1703411712) * i5) + (1961361408 * i2) + (907935744 * i13);
        int i15 = ((i4 * 272661978) - 2115615402) + (i * 272662804) + (i9 * WalletConstants.ERROR_CODE_UNKNOWN) + (i10 * (-413)) + (i11 * WalletConstants.ERROR_CODE_UNKNOWN) + (i3 * 272662391) + (i5 * 2077717299) + (i2 * 1957688713) + (i13 * 166854656);
        int i16 = i14 + (i15 * i15 * (-213778432));
        if (i16 == 1) {
            return ColorUtilsCompanion(objArr);
        }
        if (i16 != 2) {
            return i16 != 3 ? i16 != 4 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
        }
        StockTradingOrderDetailActivity stockTradingOrderDetailActivity = (StockTradingOrderDetailActivity) objArr[0];
        int i17 = 2 % 2;
        int i18 = Messages_gKt + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i18 % 128;
        int i19 = i18 % 2;
        StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel = (StockTradingOrderDetailViewModel) stockTradingOrderDetailActivity.ColorUtilsCompanion.FlutterError(stockTradingOrderDetailActivity, ColorUtilsCompanion[0]);
        int i20 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        Messages_gKt = i20 % 128;
        int i21 = i20 % 2;
        return stockTradingOrderDetailViewModel;
    }

    private static void a(int i, short s, byte b, Object[] objArr) {
        int i2 = (b * 3) + 67;
        byte[] bArr = $$a;
        int i3 = s + 4;
        byte[] bArr2 = new byte[i + 10];
        int i4 = i + 9;
        int i5 = -1;
        if (bArr == null) {
            i2 = i4 + i2;
        }
        while (true) {
            i5++;
            bArr2[i5] = (byte) i2;
            i3++;
            if (i5 == i4) {
                objArr[0] = new String(bArr2, 0);
                return;
            }
            i2 += bArr[i3];
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity$updateOrderReceiver$1] */
    public StockTradingOrderDetailActivity() {
        final StockTradingOrderDetailActivity stockTradingOrderDetailActivity = this;
        this.ColorUtilsCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(StockTradingOrderDetailViewModel.class), stockTradingOrderDetailActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            private DaggerViewModelFactory FlutterError() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 89;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = stockTradingOrderDetailActivity.getVmFactory();
                int i4 = ColorUtilsCompanion + 117;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return vmFactory;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 25;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryFlutterError = FlutterError();
                int i4 = FlutterError + 51;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 38 / 0;
                }
                return daggerViewModelFactoryFlutterError;
            }
        });
    }

    public static final /* synthetic */ StockTradingOrderDetailViewModel IsEnabledMessageCompanion(StockTradingOrderDetailActivity stockTradingOrderDetailActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils();
        StockTradingOrderDetailViewModel stockTradingOrderDetailViewModel = (StockTradingOrderDetailViewModel) FlutterError(446849910, SingleTimer.ColorUtils(), SingleTimer.ColorUtils(), -446849908, new Object[]{stockTradingOrderDetailActivity}, SingleTimer.ColorUtils(), iColorUtils);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingOrderDetailViewModel;
        }
        throw null;
    }

    static {
        ArtificialStackFrames = 1;
        ColorUtils();
        ColorUtilsCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(StockTradingOrderDetailActivity.class, "vm", "getVm()Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingOrderDetailViewModel;", 0)), Reflection.property1(new PropertyReference1Impl(StockTradingOrderDetailActivity.class, "navController", "getNavController()Landroidx/navigation/NavController;", 0))};
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 45;
        ArtificialStackFrames = i % 128;
        int i2 = i % 2;
    }

    private final StockTradingOrderDetailActivityBinding FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 59;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNull(this.IsEnabledMessageCompanion);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        StockTradingOrderDetailActivityBinding stockTradingOrderDetailActivityBinding = this.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(stockTradingOrderDetailActivityBinding);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 71 / 0;
        }
        return stockTradingOrderDetailActivityBinding;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockTradingOrderDetailActivity stockTradingOrderDetailActivity = (StockTradingOrderDetailActivity) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        NavController navControllerColorUtils = stockTradingOrderDetailActivity.IsEnabledMessage.ColorUtils(stockTradingOrderDetailActivity, ColorUtilsCompanion[1]);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return navControllerColorUtils;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        super.onCreate(p0);
        this.IsEnabledMessageCompanion = StockTradingOrderDetailActivityBinding.IsEnabledMessageCompanion(getLayoutInflater());
        setContentView(FlutterError().ColorUtilsCompanion());
        int iColorUtils = DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils();
        getLifecycle().addObserver((StockTradingOrderDetailViewModel) FlutterError(446849910, SingleTimer.ColorUtils(), SingleTimer.ColorUtils(), -446849908, new Object[]{this}, SingleTimer.ColorUtils(), iColorUtils));
        ToggleMessageCompanion();
        WakelockPlusApi();
        LocalBroadcastManager.ColorUtilsCompanion(this).ColorUtils(this.FlutterError, new IntentFilter("ORDER_DETAIL_UPDATE_FILTER"));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockTradingOrderDetailActivity stockTradingOrderDetailActivity = (StockTradingOrderDetailActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            super.onDestroy();
            LocalBroadcastManager.ColorUtilsCompanion(stockTradingOrderDetailActivity).FlutterError(stockTradingOrderDetailActivity.FlutterError);
            stockTradingOrderDetailActivity.IsEnabledMessageCompanion = null;
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            return null;
        }
        super.onDestroy();
        LocalBroadcastManager.ColorUtilsCompanion(stockTradingOrderDetailActivity).FlutterError(stockTradingOrderDetailActivity.FlutterError);
        stockTradingOrderDetailActivity.IsEnabledMessageCompanion = null;
        throw null;
    }

    private void WakelockPlusApi() {
        int i = 2 % 2;
        int iColorUtils = DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils();
        ((StockTradingOrderDetailViewModel) FlutterError(446849910, SingleTimer.ColorUtils(), SingleTimer.ColorUtils(), -446849908, new Object[]{this}, SingleTimer.ColorUtils(), iColorUtils)).IsEnabledMessageCompanion().observeForever(new StockTradingOrderDetailActivity$sam$androidx_lifecycle_Observer$0(new StockTradingOrderDetailActivity$$ExternalSyntheticLambda1(this)));
        int i2 = Messages_gKt + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 41 / 0;
        }
    }

    private static final Unit FlutterError(StockTradingOrderDetailActivity stockTradingOrderDetailActivity, StockTradingDetailViewModelState stockTradingDetailViewModelState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailActivity, "");
        if (Intrinsics.areEqual(stockTradingDetailViewModelState, StockTradingDetailViewModelState.Error.INSTANCE)) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            FrameLayout frameLayout = stockTradingOrderDetailActivity.FlutterError().IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{frameLayout}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        } else if (!(!Intrinsics.areEqual(stockTradingDetailViewModelState, StockTradingDetailViewModelState.Loading.INSTANCE))) {
            int i6 = Messages_gKt + 13;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
            int i7 = i6 % 2;
            FrameLayout frameLayout2 = stockTradingOrderDetailActivity.FlutterError().IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(frameLayout2, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{frameLayout2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        } else if (Intrinsics.areEqual(stockTradingDetailViewModelState, StockTradingDetailViewModelState.Success.INSTANCE)) {
            int i8 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
            Messages_gKt = i8 % 128;
            int i9 = i8 % 2;
            FrameLayout frameLayout3 = stockTradingOrderDetailActivity.FlutterError().IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(frameLayout3, "");
            ExtentionsKt.FlutterError(frameLayout3);
        } else if (Intrinsics.areEqual(stockTradingDetailViewModelState, StockTradingDetailViewModelState.EditOrder.INSTANCE)) {
            stockTradingOrderDetailActivity.WakelockPlusApiCompanion();
        } else if (Intrinsics.areEqual(stockTradingDetailViewModelState, StockTradingDetailViewModelState.Close.INSTANCE)) {
            int i10 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
            Messages_gKt = i10 % 128;
            int i11 = i10 % 2;
            stockTradingOrderDetailActivity.finish();
        } else {
            Reflection.getOrCreateKotlinClass(stockTradingOrderDetailActivity.getClass()).getSimpleName();
        }
        return Unit.INSTANCE;
    }

    private void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        NavController navController = (NavController) FlutterError(484422726, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), SingleTimer.ColorUtils(), -484422725, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 676462972, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1069021408);
        navController.IsEnabledMessage(navController.WakelockPlusApiCompanion().IsEnabledMessage(R.navigation.IsEnabledMessageCompanion), null);
        Messages_gKt();
        IsEnabledMessageCompanion();
        int i4 = Messages_gKt + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private void Messages_gKt() {
        int i = 2 % 2;
        SomaToolbar somaToolbar = FlutterError().IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaToolbar, "");
        String string = getString(R.string.WakelockPlusApiCodec);
        Intrinsics.checkNotNullExpressionValue(string, "");
        SomaToolbarExtensionsKt.FlutterError(somaToolbar, this, string, false, 4);
        FlutterError().IsEnabledMessageCompanion.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 59;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    StockTradingOrderDetailActivity.ColorUtilsCompanion(this.ColorUtils, view);
                    int i4 = 18 / 0;
                } else {
                    StockTradingOrderDetailActivity.ColorUtilsCompanion(this.ColorUtils, view);
                }
                int i5 = IsEnabledMessageCompanion + 107;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = Messages_gKt + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 27 / 0;
        }
    }

    private static final void IsEnabledMessage(StockTradingOrderDetailActivity stockTradingOrderDetailActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingOrderDetailActivity, "");
            stockTradingOrderDetailActivity.onBackPressed();
            int iColorUtils = DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils();
            ((StockTradingOrderDetailViewModel) FlutterError(446849910, SingleTimer.ColorUtils(), SingleTimer.ColorUtils(), -446849908, new Object[]{stockTradingOrderDetailActivity}, SingleTimer.ColorUtils(), iColorUtils)).Messages_gKt();
            return;
        }
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailActivity, "");
        stockTradingOrderDetailActivity.onBackPressed();
        int iColorUtils2 = DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils();
        ((StockTradingOrderDetailViewModel) FlutterError(446849910, SingleTimer.ColorUtils(), SingleTimer.ColorUtils(), -446849908, new Object[]{stockTradingOrderDetailActivity}, SingleTimer.ColorUtils(), iColorUtils2)).Messages_gKt();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0014, code lost:
    
        if (r2 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0019, code lost:
    
        if (r2 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x001b, code lost:
    
        r1 = r1 + 99;
        br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity.Messages_gKt = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0022, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0023, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0029, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private br.com.xpinc.stock.commonsui.header.presentation.view.StockHeaderFragment ToggleMessage() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r2 = r1 + 37
            int r3 = r2 % 128
            br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity.Messages_gKt = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L17
            br.com.xpinc.stock.commonsui.header.presentation.view.StockHeaderFragment r2 = r4.WakelockPlusApi
            r3 = 73
            int r3 = r3 / 0
            if (r2 == 0) goto L23
            goto L1b
        L17:
            br.com.xpinc.stock.commonsui.header.presentation.view.StockHeaderFragment r2 = r4.WakelockPlusApi
            if (r2 == 0) goto L23
        L1b:
            int r1 = r1 + 99
            int r3 = r1 % 128
            br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity.Messages_gKt = r3
            int r1 = r1 % r0
            return r2
        L23:
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity.ToggleMessage():br.com.xpinc.stock.commonsui.header.presentation.view.StockHeaderFragment");
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        FrameLayout frameLayout = FlutterError().ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{frameLayout}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        StockHeaderFragment.Companion companion = StockHeaderFragment.INSTANCE;
        ColorUtils(StockHeaderFragment.Companion.ColorUtilsCompanion());
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
        FragmentManagerExtensionsKt.FlutterError(supportFragmentManager, FlutterError().ColorUtilsCompanion.getId(), ToggleMessage(), Reflection.getOrCreateKotlinClass(StockHeaderFragment.class).getSimpleName(), null, 56);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 39 / 0;
        }
    }

    private void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        NavController navController = (NavController) FlutterError(484422726, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), SingleTimer.ColorUtils(), -484422725, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 676462972, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1069021408);
        StockTradingDetailFragmentDirections.Companion companion = StockTradingDetailFragmentDirections.INSTANCE;
        NavDirections navDirectionsIsEnabledMessageCompanion = StockTradingDetailFragmentDirections.Companion.IsEnabledMessageCompanion("hehe");
        Intrinsics.checkNotNullParameter(navDirectionsIsEnabledMessageCompanion, "");
        navController.IsEnabledMessageCompanion(navDirectionsIsEnabledMessageCompanion.getIsEnabledMessageCompanion(), navDirectionsIsEnabledMessageCompanion.getColorUtils(), null);
        String string = getString(R.string.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(string, "");
        ColorUtilsCompanion(string);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 87;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 89 / 0;
        }
    }

    private void ColorUtilsCompanion(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ActivityExtensionsKt.ColorUtilsCompanion(this, 200L, new Function0() { // from class: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 43;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StockTradingOrderDetailActivity.ColorUtils(this.FlutterError, p0);
                int i5 = IsEnabledMessage + 29;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtils;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = Messages_gKt + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static void b(char c, char[] cArr, int i, char[] cArr2, char[] cArr3, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        ICustomTabsCallbackDefault iCustomTabsCallbackDefault = new ICustomTabsCallbackDefault();
        int length = cArr2.length;
        char[] cArr4 = new char[length];
        int length2 = cArr.length;
        char[] cArr5 = new char[length2];
        System.arraycopy(cArr2, 0, cArr4, 0, length);
        System.arraycopy(cArr, 0, cArr5, 0, length2);
        cArr4[0] = (char) (cArr4[0] ^ c);
        cArr5[2] = (char) (cArr5[2] + ((char) i));
        int length3 = cArr3.length;
        char[] cArr6 = new char[length3];
        iCustomTabsCallbackDefault.FlutterError = 0;
        while (iCustomTabsCallbackDefault.FlutterError < length3) {
            int i3 = $10 + 119;
            $11 = i3 % 128;
            int i4 = i3 % 2;
            try {
                Object[] objArr2 = {iCustomTabsCallbackDefault};
                Object objColorUtils = ICustomTabsService.ColorUtils(977067508);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = (byte) (b + 1);
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), TextUtils.getCapsMode("", 0, 0) + 807, 35 - (ViewConfiguration.getFadingEdgeLength() >> 16), -1047576528, false, $$e(b, b2, (byte) (b2 - 1)), new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {iCustomTabsCallbackDefault};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1440359986);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = (byte) (b3 + 3);
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getEdgeSlop() >> 16) + 46053), 3120 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), View.MeasureSpec.makeMeasureSpec(0, 0) + 63, -1368802314, false, $$e(b3, b4, (byte) (b4 - 3)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                Object[] objArr4 = {iCustomTabsCallbackDefault, Integer.valueOf(cArr4[iCustomTabsCallbackDefault.FlutterError % 4] * 32718), Integer.valueOf(cArr5[iIntValue])};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-2132468917);
                if (objColorUtils3 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = b5;
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (27399 - ExpandableListView.getPackedPositionGroup(0L)), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1246, 6 - (ViewConfiguration.getTapTimeout() >> 16), 2069268111, false, $$e(b5, b6, b6), new Class[]{Object.class, Integer.TYPE, Integer.TYPE});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
                Object[] objArr5 = {Integer.valueOf(cArr4[iIntValue2] * 32718), Integer.valueOf(cArr5[iIntValue])};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(1246256507);
                if (objColorUtils4 == null) {
                    byte b7 = (byte) 0;
                    byte b8 = (byte) (b7 + 2);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 64823), 1221 - (ViewConfiguration.getScrollDefaultDelay() >> 16), Color.argb(0, 0, 0, 0) + 26, -1308901185, false, $$e(b7, b8, (byte) (b8 - 2)), new Class[]{Integer.TYPE, Integer.TYPE});
                }
                cArr5[iIntValue2] = ((Character) ((Method) objColorUtils4).invoke(null, objArr5)).charValue();
                cArr4[iIntValue2] = iCustomTabsCallbackDefault.ColorUtils;
                cArr6[iCustomTabsCallbackDefault.FlutterError] = (char) (((((long) (cArr4[iIntValue2] ^ cArr3[iCustomTabsCallbackDefault.FlutterError])) ^ (WakelockPlusApi ^ 4626249980785337113L)) ^ ((long) ((int) (((long) WakelockPlusApiCompanion) ^ 4626249980785337113L)))) ^ ((long) ((char) (((long) ToggleMessageCompanion) ^ 4626249980785337113L))));
                iCustomTabsCallbackDefault.FlutterError++;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        String str = new String(cArr6);
        int i5 = $10 + 119;
        $11 = i5 % 128;
        if (i5 % 2 != 0) {
            objArr[0] = str;
        } else {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static final Unit FlutterError(StockTradingOrderDetailActivity stockTradingOrderDetailActivity, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderDetailActivity, "");
        Intrinsics.checkNotNullParameter(str, "");
        stockTradingOrderDetailActivity.FlutterError().IsEnabledMessageCompanion.setTitle(str);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 59;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockTradingOrderDetailActivity stockTradingOrderDetailActivity = (StockTradingOrderDetailActivity) objArr[0];
        Intent intent = (Intent) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.startActivity(intent);
        stockTradingOrderDetailActivity.overridePendingTransition(br.com.xpinc.stock.shared.R.anim.ColorUtilsCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion);
        int i4 = Messages_gKt + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // android.app.Activity
    public final void finish() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 111;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.finish();
        overridePendingTransition(br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessage);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 78 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00df A[PHI: r2
      0x00df: PHI (r2v23 androidx.navigation.NavBackStackEntry) = (r2v22 androidx.navigation.NavBackStackEntry), (r2v58 androidx.navigation.NavBackStackEntry) binds: [B:36:0x00dd, B:33:0x007d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e2  */
    @Override // androidx.view.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onBackPressed() {
        /*
            Method dump skipped, instruction units count: 416
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity.onBackPressed():void");
    }

    /* JADX INFO: renamed from: br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingOrderDetailActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailUIModel;", "p2", "Landroid/content/Intent;", "ColorUtilsCompanion", "(Landroid/content/Context;Ljava/lang/String;Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailUIModel;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static Intent ColorUtilsCompanion(Context p0, String p1, StockTradingOrderDetailUIModel p2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            Intent intent = new Intent(p0, (Class<?>) StockTradingOrderDetailActivity.class);
            intent.putExtra("ORDER_DETAIL_MODEL", p2);
            intent.putExtra("QUOTE_NAME", p1);
            int i2 = ColorUtilsCompanion + 11;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return intent;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) throws Throwable {
        Object[] objArr2;
        StockTradingOrderDetailActivity stockTradingOrderDetailActivity = (StockTradingOrderDetailActivity) objArr[0];
        Context context = (Context) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cMyTid = (char) (Process.myTid() >> 22);
            int offsetBefore = 872 - TextUtils.getOffsetBefore("", 0);
            int bitsPerPixel = 34 - ImageFormat.getBitsPerPixel(0);
            byte[] bArr = $$a;
            Object[] objArr3 = new Object[1];
            a((byte) (-bArr[23]), bArr[11], (byte) (-bArr[2]), objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cMyTid, offsetBefore, bitsPerPixel, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        b((char) View.combineMeasuredStates(0, 0), new char[]{64494, 16545, 50730, 11193}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35, new char[]{61936, 2248, 63883, 49372}, new char[]{1436, 22043, 17330, 38936, 37242, 9319, 58137, 55195, 7218, 3946, 42979, 17734, 50085, 55627, 63237, 43969, 22899, 53472, 28807, 32580, 45860, 5184}, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_minute_text_field).substring(1, 9).codePointAt(5) + 44377), new char[]{64494, 16545, 50730, 11193}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1549418361, new char[]{43530, 42432, 51107, 48557}, new char[]{32548, 43632, 4662, 53585, 28877, 27456, 39504, 32544, 28041, 41564, 24455, 54464, 38993, 59470, 65379}, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char c = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
            int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 872;
            int i4 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 35;
            byte[] bArr2 = $$a;
            byte b = bArr2[15];
            Object[] objArr6 = new Object[1];
            a(b, (byte) (-bArr2[12]), b, objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c, pressedStateDuration, i4, -1719256914, false, (String) objArr6[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char absoluteGravity = (char) Gravity.getAbsoluteGravity(0, 0);
                int defaultSize = 872 - View.getDefaultSize(0, 0);
                int i5 = 36 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                byte[] bArr3 = $$a;
                Object[] objArr7 = new Object[1];
                a((byte) (-bArr3[2]), (byte) (bArr3[33] + 1), bArr3[8], objArr7);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(absoluteGravity, defaultSize, i5, 1224434860, false, (String) objArr7[0], null);
            }
            Object[] objArr8 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr8[2])[0];
            int i7 = ((int[]) objArr8[3])[0];
            String[] strArr = (String[]) objArr8[1];
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int i8 = ~iMaxMemory;
            int i9 = (((((~(i8 | 1025676854)) | ((~((-129913679) | i8)) | 43794760)) * (-397)) + 1813244692) + ((iMaxMemory | 983352696) * 397)) - 708016126;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr2[0])[0] = i11 ^ (i11 << 5);
        } else {
            Object[] objArr9 = new Object[1];
            b((char) (33899 - Color.green(0)), new char[]{64494, 16545, 50730, 11193}, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), new char[]{9655, 16944, 27424, 41604}, new char[]{33157, 32577, 24978, 62029, 31820, 34910, 42183, 60603, 26167, 11500, 49239, 21666, 35824, 17263, 61696, 6972}, objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 56154), new char[]{64494, 16545, 50730, 11193}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35, new char[]{58307, 23812, 32219, 9691}, new char[]{14053, 60676, 48616, 35925, 6593, 45520, 42214, 9673, 41044, 507, 56920, 37832, 64203, 39881, 43626, 13866}, objArr10);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, stockTradingOrderDetailActivity)).intValue();
            try {
                Object[] objArr11 = {466240890};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), View.MeasureSpec.makeMeasureSpec(0, 0) + 1188, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 34, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr12 = {Integer.valueOf(iIntValue), 0, -708016126, ((Constructor) objColorUtils4).newInstance(objArr11), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                    int iIndexOf = 871 - TextUtils.indexOf((CharSequence) "", '0', 0);
                    int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a((byte) (-bArr4[2]), (byte) (bArr4[33] + 1), bArr4[8], objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(touchSlop, iIndexOf, longPressTimeout, -905420359, false, (String) objArr13[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((-1) - TextUtils.lastIndexOf("", '0')), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1089, 52 - (ViewConfiguration.getEdgeSlop() >> 16)), Boolean.TYPE});
                }
                Object[] objArr14 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr12);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0));
                    int deadChar = KeyEvent.getDeadChar(0, 0) + 872;
                    int i12 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 34;
                    byte[] bArr5 = $$a;
                    byte b2 = (byte) (-bArr5[2]);
                    byte b3 = (byte) (bArr5[33] + 1);
                    byte b4 = bArr5[8];
                    Object[] objArr15 = new Object[1];
                    a(b2, b3, b4, objArr15);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, deadChar, i12, 1224434860, false, (String) objArr15[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr14);
                try {
                    Object[] objArr16 = new Object[1];
                    b((char) (ViewConfiguration.getPressedStateDuration() >> 16), new char[]{64494, 16545, 50730, 11193}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(1) + PaymentManager.ERROR_INTERNAL_ADDRESS_UPDATED, new char[]{61936, 2248, 63883, 49372}, new char[]{1436, 22043, 17330, 38936, 37242, 9319, 58137, 55195, 7218, 3946, 42979, 17734, 50085, 55627, 63237, 43969, 22899, 53472, 28807, 32580, 45860, 5184}, objArr16);
                    Class<?> cls3 = Class.forName((String) objArr16[0]);
                    Object[] objArr17 = new Object[1];
                    b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_paused).substring(0, 14).codePointAt(12) + 44370), new char[]{64494, 16545, 50730, 11193}, (-1549418327) - ImageFormat.getBitsPerPixel(0), new char[]{43530, 42432, 51107, 48557}, new char[]{32548, 43632, 4662, 53585, 28877, 27456, 39504, 32544, 28041, 41564, 24455, 54464, 38993, 59470, 65379}, objArr17);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr17[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cBlue = (char) Color.blue(0);
                        int iKeyCodeFromString = 872 - KeyEvent.keyCodeFromString("");
                        int packedPositionType = 35 - ExpandableListView.getPackedPositionType(0L);
                        byte[] bArr6 = $$a;
                        byte b5 = bArr6[15];
                        Object[] objArr18 = new Object[1];
                        a(b5, (byte) (-bArr6[12]), b5, objArr18);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cBlue, iKeyCodeFromString, packedPositionType, -1719256914, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cIndexOf2 = (char) TextUtils.indexOf("", "", 0, 0);
                        int iNormalizeMetaState = 872 - KeyEvent.normalizeMetaState(0);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 35;
                        byte[] bArr7 = $$a;
                        Object[] objArr19 = new Object[1];
                        a((byte) (-bArr7[23]), bArr7[11], (byte) (-bArr7[2]), objArr19);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf2, iNormalizeMetaState, iMakeMeasureSpec, 573025130, false, (String) objArr19[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr2 = objArr14;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        int i13 = ((int[]) objArr2[3])[0];
        int i14 = ((int[]) objArr2[2])[0];
        if (i14 == i13) {
            Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i15 = ((int[]) objArr2[0])[0];
            int i16 = ((int[]) objArr2[2])[0];
            int i17 = ((int[]) objArr2[3])[0];
            String[] strArr2 = (String[]) objArr2[1];
            int iNextInt = new Random().nextInt();
            int i18 = ~iNextInt;
            int i19 = i15 + (-259739962) + (((~((-537254916) | i18)) | (-618335618)) * (-865)) + ((~(iNextInt | 537254915)) * 865) + (((~((-618335618) | i18)) | (~(i18 | 537254915))) * 865);
            int i20 = (i19 << 13) ^ i19;
            int i21 = i20 ^ (i20 >>> 17);
            ((int[]) objArr20[0])[0] = i21 ^ (i21 << 5);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr2[1];
        if (strArr3 != null) {
            int i22 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
            Messages_gKt = i22 % 128;
            int i23 = 2;
            int i24 = i22 % 2;
            int i25 = 0;
            while (i25 < strArr3.length) {
                int i26 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
                Messages_gKt = i26 % 128;
                if (i26 % i23 != 0) {
                    arrayList.add(strArr3[i25]);
                    i25 += 36;
                } else {
                    arrayList.add(strArr3[i25]);
                    i25++;
                }
                i23 = 2;
            }
        }
        int[] iArr = new int[i14];
        int i27 = i14 - 1;
        iArr[i27] = 1;
        Toast.makeText((Context) null, iArr[((i14 * i27) % 2) - 1], 1).show();
        Object[] objArr21 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i28 = ((int[]) objArr2[0])[0];
        int i29 = ((int[]) objArr2[2])[0];
        int i30 = ((int[]) objArr2[3])[0];
        String[] strArr4 = (String[]) objArr2[1];
        int iMyPid = Process.myPid();
        int i31 = ~iMyPid;
        int i32 = i28 + 401016420 + (((~((-48542402) | i31)) | 14955201 | (~((-1107048132) | i31))) * (-1136)) + (((~((-48542402) | iMyPid)) | (~((-1107048132) | iMyPid)) | (~(1140635331 | i31))) * (-568)) + (((~(iMyPid | (-14955202))) | (~(i31 | 1107048131)) | (~(48542401 | i31))) * 568);
        int i33 = (i32 << 13) ^ i32;
        int i34 = i33 ^ (i33 >>> 17);
        ((int[]) objArr21[0])[0] = i34 ^ (i34 << 5);
        return null;
    }

    static void ColorUtils() {
        WakelockPlusApi = 7749142392359344375L;
        WakelockPlusApiCompanion = -1159847143;
        ToggleMessageCompanion = (char) 8985;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        int iColorUtils = DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils();
        FlutterError(1424709840, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), SingleTimer.ColorUtils(), -1424709837, new Object[]{this, context}, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), iColorUtils);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = Messages_gKt + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = Messages_gKt + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = Messages_gKt + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent p0) {
        FlutterError(589458136, SingleTimer.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.confirm_device_credential_password).substring(0, 2).codePointAt(1) - 1797162658, -589458132, new Object[]{this, p0}, SingleTimer.ColorUtils(), (-1812900309) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_title).substring(0, 5).length());
    }

    private void ColorUtils(StockHeaderFragment stockHeaderFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockHeaderFragment, "");
        this.WakelockPlusApi = stockHeaderFragment;
        int i4 = Messages_gKt + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        int iColorUtils = DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils();
        FlutterError(-1108277676, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 1108277676, new Object[]{this}, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), iColorUtils);
    }

    private static /* synthetic */ void FlutterError(StockTradingOrderDetailActivity stockTradingOrderDetailActivity, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(stockTradingOrderDetailActivity);
            Callback.onClick_exit();
            int i4 = Messages_gKt + 99;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final StockTradingOrderDetailViewModel ColorUtilsCompanion() {
        return (StockTradingOrderDetailViewModel) FlutterError(446849910, SingleTimer.ColorUtils(), SingleTimer.ColorUtils(), -446849908, new Object[]{this}, SingleTimer.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    private final NavController IsEnabledMessage() {
        return (NavController) FlutterError(484422726, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), SingleTimer.ColorUtils(), -484422725, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 676462972, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1069021408);
    }

    public static /* synthetic */ void ColorUtilsCompanion(StockTradingOrderDetailActivity stockTradingOrderDetailActivity, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(stockTradingOrderDetailActivity, view);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingOrderDetailActivity stockTradingOrderDetailActivity, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stockTradingOrderDetailActivity, str);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTradingOrderDetailActivity stockTradingOrderDetailActivity, StockTradingDetailViewModelState stockTradingDetailViewModelState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stockTradingOrderDetailActivity, stockTradingDetailViewModelState);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 35;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }
}
