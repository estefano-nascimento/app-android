package br.com.xpinc.stock.trading.faq.presentation;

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
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.stock.shared.R;
import br.com.xpinc.stock.trading.faq.databinding.ActivityStockTradingFaqBinding;
import br.com.xpinc.stock.widget.xpviewcomponents.extensions.SomaToolbarExtensionsKt;
import com.google.common.base.Ascii;
import com.xpinc.soma.toolbar.SomaToolbar;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsCallback;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0017\u001a\u00020\u00138CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0016\u0010\t\u001a\u00020\u00188\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\t\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/trading/faq/presentation/StockTradingFaqActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "ColorUtils", "Landroid/content/Intent;", "startActivity", "(Landroid/content/Intent;)V", "finish", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Lbr/com/xpinc/stock/trading/faq/presentation/StockTradingFaqViewModel;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/stock/trading/faq/presentation/StockTradingFaqViewModel;", "IsEnabledMessage", "Lbr/com/xpinc/stock/trading/faq/databinding/ActivityStockTradingFaqBinding;", "Lbr/com/xpinc/stock/trading/faq/databinding/ActivityStockTradingFaqBinding;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingFaqActivity extends BaseMvvmActivity {
    private static int[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage;
    private static int ToggleMessageCompanion;
    private ActivityStockTradingFaqBinding ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ViewModelDelegate IsEnabledMessage;
    private static final byte[] $$c = {116, Ascii.SUB, 113, Ascii.FF};
    private static final int $$d = 36;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {5, 34, Ascii.RS, -46, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 212;
    private static int WakelockPlusApiCompanion = 0;
    private static int Messages_gKt = 1;
    private static int FlutterError = 0;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r6, byte r7, int r8) {
        /*
            int r8 = r8 * 2
            int r8 = 3 - r8
            int r7 = r7 * 8
            int r7 = 111 - r7
            byte[] r0 = br.com.xpinc.stock.trading.faq.presentation.StockTradingFaqActivity.$$c
            int r6 = r6 * 4
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L17
            r7 = r6
            r3 = r8
            r4 = r2
            goto L2c
        L17:
            r3 = r2
        L18:
            int r8 = r8 + 1
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L27:
            r3 = r0[r8]
            r5 = r3
            r3 = r8
            r8 = r5
        L2c:
            int r7 = r7 + r8
            r8 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.faq.presentation.StockTradingFaqActivity.$$e(short, byte, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, short r7, short r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 3
            int r6 = 73 - r6
            int r0 = r7 + 10
            int r8 = r8 + 4
            byte[] r1 = br.com.xpinc.stock.trading.faq.presentation.StockTradingFaqActivity.$$a
            byte[] r0 = new byte[r0]
            int r7 = r7 + 9
            r2 = 0
            if (r1 != 0) goto L15
            r3 = r8
            r4 = r2
            r8 = r7
            goto L2e
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r6
            r0[r3] = r4
            int r8 = r8 + 1
            if (r3 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L25:
            int r3 = r3 + 1
            r4 = r1[r8]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2e:
            int r6 = -r6
            int r6 = r6 + r8
            r8 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.faq.presentation.StockTradingFaqActivity.a(byte, short, short, java.lang.Object[]):void");
    }

    public StockTradingFaqActivity() {
        final StockTradingFaqActivity stockTradingFaqActivity = this;
        this.IsEnabledMessage = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(StockTradingFaqViewModel.class), stockTradingFaqActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.trading.faq.presentation.StockTradingFaqActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            private DaggerViewModelFactory ColorUtils() {
                int i = 2 % 2;
                int i2 = ColorUtils + 23;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = stockTradingFaqActivity.getVmFactory();
                int i4 = IsEnabledMessage + 31;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 123;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtils = ColorUtils();
                int i4 = ColorUtils + 33;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 20 / 0;
                }
                return daggerViewModelFactoryColorUtils;
            }
        });
    }

    static {
        ToggleMessageCompanion = 1;
        FlutterError();
        IsEnabledMessage = new KProperty[]{Reflection.property1(new PropertyReference1Impl(StockTradingFaqActivity.class, "vm", "getVm()Lbr/com/xpinc/stock/trading/faq/presentation/StockTradingFaqViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = FlutterError + 97;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private final StockTradingFaqViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 27;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        StockTradingFaqViewModel stockTradingFaqViewModel = (StockTradingFaqViewModel) this.IsEnabledMessage.FlutterError(this, IsEnabledMessage[0]);
        int i4 = WakelockPlusApiCompanion + 73;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 30 / 0;
        }
        return stockTradingFaqViewModel;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 45;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        ActivityStockTradingFaqBinding activityStockTradingFaqBindingFlutterError = ActivityStockTradingFaqBinding.FlutterError(getLayoutInflater());
        this.ColorUtils = activityStockTradingFaqBindingFlutterError;
        if (activityStockTradingFaqBindingFlutterError == null) {
            int i4 = Messages_gKt + 29;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTradingFaqBindingFlutterError = null;
        }
        setContentView(activityStockTradingFaqBindingFlutterError.IsEnabledMessage());
        getLifecycle().addObserver(IsEnabledMessageCompanion());
        ColorUtils();
        int i6 = Messages_gKt + 59;
        WakelockPlusApiCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        ActivityStockTradingFaqBinding activityStockTradingFaqBinding = this.ColorUtils;
        if (activityStockTradingFaqBinding == null) {
            int i2 = WakelockPlusApiCompanion + 3;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTradingFaqBinding = null;
        }
        SomaToolbar somaToolbar = activityStockTradingFaqBinding.WakelockPlusApiCodec;
        Intrinsics.checkNotNullExpressionValue(somaToolbar, "");
        SomaToolbarExtensionsKt.FlutterError(somaToolbar, this, null, false, 6);
        int i4 = Messages_gKt + 91;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            super.startActivity(p0);
            overridePendingTransition(R.anim.ColorUtilsCompanion, R.anim.IsEnabledMessageCompanion);
            int i3 = WakelockPlusApiCompanion + 125;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        super.startActivity(p0);
        overridePendingTransition(R.anim.ColorUtilsCompanion, R.anim.IsEnabledMessageCompanion);
        throw null;
    }

    @Override // android.app.Activity
    public final void finish() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 23;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            super.finish();
            overridePendingTransition(R.anim.IsEnabledMessageCompanion, R.anim.IsEnabledMessage);
            int i3 = 50 / 0;
        } else {
            super.finish();
            overridePendingTransition(R.anim.IsEnabledMessageCompanion, R.anim.IsEnabledMessage);
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 43;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        if (item.getItemId() != 16908332) {
            return true;
        }
        int i4 = Messages_gKt + 79;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        onBackPressed();
        int i6 = Messages_gKt + 15;
        WakelockPlusApiCompanion = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    /* JADX INFO: renamed from: br.com.xpinc.stock.trading.faq.presentation.StockTradingFaqActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/trading/faq/presentation/StockTradingFaqActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "Landroid/content/Intent;", "IsEnabledMessageCompanion", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        public static Intent IsEnabledMessageCompanion(Context p0, String p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intentPutExtra = new Intent(p0, (Class<?>) StockTradingFaqActivity.class).putExtra("stockType", p1);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i2 = FlutterError + 45;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return intentPutExtra;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static void b(int i, int[] iArr, Object[] objArr) throws Throwable {
        int[] iArr2;
        int length;
        int[] iArr3;
        int i2;
        int i3 = 2 % 2;
        ICustomTabsCallback iCustomTabsCallback = new ICustomTabsCallback();
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr4 = ColorUtilsCompanion;
        int i4 = 503835884;
        int i5 = 1;
        int i6 = 0;
        if (iArr4 != null) {
            int i7 = $10 + 97;
            $11 = i7 % 128;
            if (i7 % 2 == 0) {
                length = iArr4.length;
                iArr3 = new int[length];
                i2 = 1;
            } else {
                length = iArr4.length;
                iArr3 = new int[length];
                i2 = 0;
            }
            while (i2 < length) {
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i6] = Integer.valueOf(iArr4[i2]);
                    Object objColorUtils = ICustomTabsService.ColorUtils(i4);
                    if (objColorUtils == null) {
                        byte b = (byte) i6;
                        byte b2 = (byte) (b + 1);
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getScrollBarSize() >> 8), 2885 - TextUtils.getOffsetBefore("", i6), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 40, -441159384, false, $$e(b, b2, (byte) (b2 - 1)), new Class[]{Integer.TYPE});
                    }
                    iArr3[i2] = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                    i2++;
                    i4 = 503835884;
                    i6 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            iArr4 = iArr3;
        }
        int length2 = iArr4.length;
        int[] iArr5 = new int[length2];
        int[] iArr6 = ColorUtilsCompanion;
        if (iArr6 != null) {
            int length3 = iArr6.length;
            int[] iArr7 = new int[length3];
            int i8 = 0;
            while (i8 < length3) {
                Object[] objArr3 = new Object[i5];
                objArr3[0] = Integer.valueOf(iArr6[i8]);
                Object objColorUtils2 = ICustomTabsService.ColorUtils(503835884);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = (byte) (b3 + 1);
                    iArr2 = iArr6;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) Drawable.resolveOpacity(0, 0), TextUtils.indexOf("", "") + 2885, View.resolveSize(0, 0) + 41, -441159384, false, $$e(b3, b4, (byte) (b4 - 1)), new Class[]{Integer.TYPE});
                } else {
                    iArr2 = iArr6;
                }
                iArr7[i8] = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                i8++;
                iArr6 = iArr2;
                i5 = 1;
            }
            iArr6 = iArr7;
        }
        char c = 0;
        System.arraycopy(iArr6, 0, iArr5, 0, length2);
        iCustomTabsCallback.ColorUtilsCompanion = 0;
        while (iCustomTabsCallback.ColorUtilsCompanion < iArr.length) {
            cArr[c] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion] >> 16);
            cArr[1] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion];
            cArr[2] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion + 1] >> 16);
            cArr[3] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion + 1];
            iCustomTabsCallback.FlutterError = (cArr[0] << 16) + cArr[1];
            iCustomTabsCallback.IsEnabledMessageCompanion = (cArr[2] << 16) + cArr[3];
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr5);
            for (int i9 = 0; i9 < 16; i9++) {
                iCustomTabsCallback.FlutterError ^= iArr5[i9];
                Object[] objArr4 = {iCustomTabsCallback, Integer.valueOf(ICustomTabsCallback.IsEnabledMessageCompanion(iCustomTabsCallback.FlutterError)), iCustomTabsCallback, iCustomTabsCallback};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(1963206936);
                if (objColorUtils3 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = b5;
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getTouchSlop() >> 8), (Process.myPid() >> 22) + 3547, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 22, -1900563236, false, $$e(b5, b6, b6), new Class[]{Object.class, Integer.TYPE, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue();
                iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
                iCustomTabsCallback.IsEnabledMessageCompanion = iIntValue;
            }
            int i10 = iCustomTabsCallback.FlutterError;
            iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
            iCustomTabsCallback.IsEnabledMessageCompanion = i10;
            iCustomTabsCallback.IsEnabledMessageCompanion ^= iArr5[16];
            iCustomTabsCallback.FlutterError ^= iArr5[17];
            int i11 = iCustomTabsCallback.FlutterError;
            int i12 = iCustomTabsCallback.IsEnabledMessageCompanion;
            cArr[0] = (char) (iCustomTabsCallback.FlutterError >>> 16);
            cArr[1] = (char) iCustomTabsCallback.FlutterError;
            cArr[2] = (char) (iCustomTabsCallback.IsEnabledMessageCompanion >>> 16);
            cArr[3] = (char) iCustomTabsCallback.IsEnabledMessageCompanion;
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr5);
            cArr2[iCustomTabsCallback.ColorUtilsCompanion * 2] = cArr[0];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 1] = cArr[1];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 2] = cArr[2];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 3] = cArr[3];
            try {
                Object[] objArr5 = {iCustomTabsCallback, iCustomTabsCallback};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1478229478);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (Process.myPid() >> 22), 132 - TextUtils.getTrimmedLength(""), TextUtils.getOffsetAfter("", 0) + 24, 1549246430, false, "n", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
                c = 0;
            } catch (Throwable th2) {
                Throwable cause2 = th2.getCause();
                if (cause2 == null) {
                    throw th2;
                }
                throw cause2;
            }
        }
        String str = new String(cArr2, 0, i);
        int i13 = $11 + 101;
        $10 = i13 % 128;
        int i14 = i13 % 2;
        objArr[0] = str;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
            int packedPositionType = 872 - ExpandableListView.getPackedPositionType(0L);
            int i2 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 35;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[15], bArr[23], bArr[8], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(tapTimeout, packedPositionType, i2, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.copy).substring(0, 3).codePointAt(2) - 90, new int[]{21927575, -1567635661, 278690122, 945958365, -1751526213, -1009377107, 1187401747, -717402442, 422901117, -2057814110, 1582873310, -358772502}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 3, new int[]{1560383697, -531580610, 295532625, -1370716318, -1808530497, 294390449, -399895754, 1689526672}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0) + 1);
            int i3 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 873;
            int i4 = 36 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr2[18], bArr2[15], bArr2[12], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, i3, i4, -1719256914, false, (String) objArr5[0], null);
        }
        if (j != ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object[] objArr6 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(7) - 98, new int[]{-1272639667, -2061452117, 2098594567, 445315797, -1636677, -1221872611, -823314405, -2120071834}, objArr6);
            Class<?> cls2 = Class.forName((String) objArr6[0]);
            Object[] objArr7 = new Object[1];
            b(16 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), new int[]{-185413930, -28785259, 1685426428, 771161450, 834106427, -479821944, -1280582060, 668511334}, objArr7);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr7[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr8 = {-1451916763};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), 1188 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (ViewConfiguration.getTouchSlop() >> 8) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr9 = {Integer.valueOf(iIntValue), 0, -1429028422, ((Constructor) objColorUtils3).newInstance(objArr8), false};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils4 == null) {
                    char cResolveSize = (char) View.resolveSize(0, 0);
                    int iLastIndexOf = 871 - TextUtils.lastIndexOf("", '0', 0, 0);
                    int deadChar = 35 - KeyEvent.getDeadChar(0, 0);
                    byte[] bArr3 = $$a;
                    Object[] objArr10 = new Object[1];
                    a(bArr3[11], bArr3[18], (byte) 32, objArr10);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSize, iLastIndexOf, deadChar, -905420359, false, (String) objArr10[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) Color.argb(0, 0, 0, 0), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1089, Drawable.resolveOpacity(0, 0) + 52), Boolean.TYPE});
                }
                Object[] objArr11 = (Object[]) ((Method) objColorUtils4).invoke(null, objArr9);
                Object objColorUtils5 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils5 == null) {
                    char mode = (char) View.MeasureSpec.getMode(0);
                    int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 873;
                    int absoluteGravity = 35 - Gravity.getAbsoluteGravity(0, 0);
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[11], bArr4[18], (byte) 32, objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(mode, bitsPerPixel, absoluteGravity, 1224434860, false, (String) objArr12[0], null);
                }
                ((Field) objColorUtils5).set(null, objArr11);
                try {
                    Object[] objArr13 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, new int[]{21927575, -1567635661, 278690122, 945958365, -1751526213, -1009377107, 1187401747, -717402442, 422901117, -2057814110, 1582873310, -358772502}, objArr13);
                    Class<?> cls3 = Class.forName((String) objArr13[0]);
                    Object[] objArr14 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 20, new int[]{1560383697, -531580610, 295532625, -1370716318, -1808530497, 294390449, -399895754, 1689526672}, objArr14);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr14[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils6 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils6 == null) {
                        char cIndexOf = (char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1);
                        int i5 = 872 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                        int touchSlop = 35 - (ViewConfiguration.getTouchSlop() >> 8);
                        byte[] bArr5 = $$a;
                        Object[] objArr15 = new Object[1];
                        a(bArr5[18], bArr5[15], bArr5[12], objArr15);
                        objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, i5, touchSlop, -1719256914, false, (String) objArr15[0], null);
                    }
                    ((Field) objColorUtils6).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils7 == null) {
                        char size = (char) View.MeasureSpec.getSize(0);
                        int i6 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 872;
                        int edgeSlop = 35 - (ViewConfiguration.getEdgeSlop() >> 16);
                        byte[] bArr6 = $$a;
                        Object[] objArr16 = new Object[1];
                        a(bArr6[15], bArr6[23], bArr6[8], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(size, i6, edgeSlop, 573025130, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf2);
                    objArr = objArr11;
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
        } else {
            Object objColorUtils8 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils8 == null) {
                int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 872;
                int i7 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 35;
                byte[] bArr7 = $$a;
                Object[] objArr17 = new Object[1];
                a(bArr7[11], bArr7[18], (byte) 32, objArr17);
                objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), doubleTapTimeout, i7, 1224434860, false, (String) objArr17[0], null);
            }
            Object[] objArr18 = (Object[]) ((Field) objColorUtils8).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i8 = ((int[]) objArr18[2])[0];
            int i9 = ((int[]) objArr18[3])[0];
            String[] strArr = (String[]) objArr18[1];
            int i10 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().screenWidthDp;
            int i11 = (-265095740) + (((~((-866357483) | i10)) | 287379594) * 1504) + ((~(i10 | (-578977889))) * (-1504)) + 1564445370;
            int i12 = (i11 << 13) ^ i11;
            int i13 = i12 ^ (i12 >>> 17);
            ((int[]) objArr[0])[0] = i13 ^ (i13 << 5);
        }
        int i14 = ((int[]) objArr[3])[0];
        int i15 = ((int[]) objArr[2])[0];
        if (i15 == i14) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i16 = ((int[]) objArr[0])[0];
            int i17 = ((int[]) objArr[2])[0];
            int i18 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i19 = i16 + (((572014672 | r1) * (-374)) - 1406076610) + (((~((~((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().densityDpi) | 863781977)) | 291767305) * 374);
            int i20 = (i19 << 13) ^ i19;
            int i21 = i20 ^ (i20 >>> 17);
            ((int[]) objArr19[0])[0] = i21 ^ (i21 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i22 = Messages_gKt;
            int i23 = i22 + 57;
            WakelockPlusApiCompanion = i23 % 128;
            int i24 = i23 % 2;
            int i25 = i22 + 81;
            WakelockPlusApiCompanion = i25 % 128;
            int i26 = i25 % 2;
            for (String str : strArr3) {
                arrayList.add(str);
            }
        }
        int[] iArr = new int[i15];
        int i27 = i15 - 1;
        iArr[i27] = 1;
        Toast.makeText((Context) null, iArr[((i15 * i27) % 2) - 1], 1).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i28 = ((int[]) objArr[0])[0];
        int i29 = ((int[]) objArr[2])[0];
        int i30 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int i31 = ~Process.myPid();
        int i32 = i28 + (-614743916) + ((~(987687164 | i31)) * 52) + (((~(718711000 | i31)) | (~((-436879533) | i31)) | 268976164) * (-52)) + (((~(i31 | (-718711001))) | 550807632) * 52);
        int i33 = (i32 << 13) ^ i32;
        int i34 = i33 ^ (i33 >>> 17);
        ((int[]) objArr20[0])[0] = i34 ^ (i34 << 5);
    }

    static void FlutterError() {
        ColorUtilsCompanion = new int[]{1224867397, -479284506, -2123063682, 1592053550, -687039804, 570580923, 140451207, -1824287304, -811783650, -1544148557, 620436643, -2126208481, 1539034625, 668880442, 684121453, 1499112134, 1402112472, -1513441537};
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 != 0) {
            int i4 = 22 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
