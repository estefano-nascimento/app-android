package br.com.xpinc.stock.management.position.faq.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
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
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.stock.management.databinding.ActivityStockPositionFaqBinding;
import br.com.xpinc.stock.management.position.presentation.StockPositionFaqDetailActivity;
import br.com.xpinc.stock.shared.R;
import com.google.common.base.Ascii;
import com.samsung.android.sdk.samsungpay.v2.card.CardManager$$ExternalSyntheticLambda10;
import com.samsung.android.sdk.samsungpay.v2.payment.MstManager;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ArtificialStackFrames;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003R\u001b\u0010\u0014\u001a\u00020\u00138CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0012\u001a\u00020\u00188\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/management/position/faq/presentation/StockPositionFaqActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "startActivity", "(Landroid/content/Intent;)V", "finish", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/management/position/faq/presentation/StockPositionFaqViewModel;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "ColorUtils", "()Lbr/com/xpinc/stock/management/position/faq/presentation/StockPositionFaqViewModel;", "Lbr/com/xpinc/stock/management/databinding/ActivityStockPositionFaqBinding;", "Lbr/com/xpinc/stock/management/databinding/ActivityStockPositionFaqBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionFaqActivity extends BaseMvvmActivity {
    static final /* synthetic */ KProperty<Object>[] ColorUtils;
    private static long ColorUtilsCompanion;
    private static char[] FlutterError;
    private static int Messages_gKt;
    private final ViewModelDelegate IsEnabledMessage;
    private ActivityStockPositionFaqBinding IsEnabledMessageCompanion;
    private static final byte[] $$c = {78, -88, 79, -93};
    private static final int $$d = 96;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {Ascii.RS, 122, 113, -56, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 149;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApi = 1;

    private static String $$e(short s, byte b, short s2) {
        int i = 101 - (s2 * 3);
        byte[] bArr = $$c;
        int i2 = 3 - (s * 2);
        int i3 = b * 2;
        byte[] bArr2 = new byte[1 - i3];
        int i4 = 0 - i3;
        int i5 = -1;
        if (bArr == null) {
            i = i2 + (-i4);
            i2 = i2;
        }
        while (true) {
            i5++;
            bArr2[i5] = (byte) i;
            int i6 = i2 + 1;
            if (i5 == i4) {
                return new String(bArr2, 0);
            }
            i += -bArr[i6];
            i2 = i6;
        }
    }

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = i3 | i | i7;
        int i9 = ~i3;
        int i10 = (~i) | i7;
        int i11 = (~i10) | i9;
        int i12 = (~(i | i7 | i9)) | (~(i10 | i3));
        int i13 = i4 + i3 + i6 + (2053704882 * i5) + ((-167119771) * i2);
        int i14 = i13 * i13;
        int i15 = (((-385660469) * i4) - 1543503872) + (1501345335 * i3) + (1203980746 * i8) + (i11 * (-1203980746)) + ((-1203980746) * i12) + ((-1589641216) * i6) + (511705088 * i5) + ((-1639972864) * i2) + (1278279680 * i14);
        int i16 = ((i4 * (-1228230693)) - 288632672) + (i3 * (-1228230521)) + (i8 * (-86)) + (i11 * 86) + (i12 * 86) + (i6 * (-1228230607)) + (i5 * 927583762) + (i2 * (-1784727723)) + (i14 * 1163984896);
        return i15 + ((i16 * i16) * 992935936) != 1 ? IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            int r0 = 25 - r6
            int r7 = r7 + 4
            int r8 = r8 * 3
            int r8 = r8 + 67
            byte[] r1 = br.com.xpinc.stock.management.position.faq.presentation.StockPositionFaqActivity.$$a
            byte[] r0 = new byte[r0]
            int r6 = 24 - r6
            r2 = 0
            if (r1 != 0) goto L15
            r3 = r6
            r8 = r7
            r4 = r2
            goto L2d
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            r0[r3] = r4
            int r7 = r7 + 1
            int r4 = r3 + 1
            if (r3 != r6) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L27:
            r3 = r1[r7]
            r5 = r8
            r8 = r7
            r7 = r3
            r3 = r5
        L2d:
            int r7 = -r7
            int r7 = r7 + r3
            r3 = r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.faq.presentation.StockPositionFaqActivity.a(byte, short, int, java.lang.Object[]):void");
    }

    public StockPositionFaqActivity() {
        final StockPositionFaqActivity stockPositionFaqActivity = this;
        this.IsEnabledMessage = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(StockPositionFaqViewModel.class), stockPositionFaqActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.management.position.faq.presentation.StockPositionFaqActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            private DaggerViewModelFactory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = ColorUtils + 95;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = stockPositionFaqActivity.getVmFactory();
                int i4 = IsEnabledMessage + 35;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 33;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessage = IsEnabledMessage();
                int i4 = IsEnabledMessage + 119;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return daggerViewModelFactoryIsEnabledMessage;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    static {
        Messages_gKt = 1;
        FlutterError();
        ColorUtils = new KProperty[]{Reflection.property1(new PropertyReference1Impl(StockPositionFaqActivity.class, "vm", "getVm()Lbr/com/xpinc/stock/management/position/faq/presentation/StockPositionFaqViewModel;", 0))};
        int i = ToggleMessage + 27;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private final StockPositionFaqViewModel ColorUtils() {
        ViewModelDelegate viewModelDelegate;
        StockPositionFaqActivity stockPositionFaqActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 7;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            viewModelDelegate = this.IsEnabledMessage;
            stockPositionFaqActivity = this;
            kProperty = ColorUtils[1];
        } else {
            viewModelDelegate = this.IsEnabledMessage;
            stockPositionFaqActivity = this;
            kProperty = ColorUtils[0];
        }
        return (StockPositionFaqViewModel) viewModelDelegate.FlutterError(stockPositionFaqActivity, kProperty);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0057  */
    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onCreate(android.os.Bundle r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.management.position.faq.presentation.StockPositionFaqActivity.WakelockPlusApi
            int r1 = r1 + 41
            int r2 = r1 % 128
            br.com.xpinc.stock.management.position.faq.presentation.StockPositionFaqActivity.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 0
            java.lang.String r4 = ""
            if (r1 == 0) goto L36
            super.onCreate(r6)
            r6 = r5
            android.app.Activity r6 = (android.app.Activity) r6
            int r1 = br.com.xpinc.stock.management.R.layout.FlutterError
            androidx.databinding.ViewDataBinding r6 = androidx.databinding.DataBindingUtil.setContentView(r6, r1)
            br.com.xpinc.stock.management.databinding.ActivityStockPositionFaqBinding r6 = (br.com.xpinc.stock.management.databinding.ActivityStockPositionFaqBinding) r6
            r5.IsEnabledMessageCompanion = r6
            androidx.lifecycle.Lifecycle r6 = r5.getLifecycle()
            br.com.xpinc.stock.management.position.faq.presentation.StockPositionFaqViewModel r1 = r5.ColorUtils()
            androidx.lifecycle.LifecycleObserver r1 = (androidx.view.LifecycleObserver) r1
            r6.addObserver(r1)
            br.com.xpinc.stock.management.databinding.ActivityStockPositionFaqBinding r6 = r5.IsEnabledMessageCompanion
            r1 = 6
            int r1 = r1 / r2
            if (r6 != 0) goto L5b
            goto L57
        L36:
            super.onCreate(r6)
            r6 = r5
            android.app.Activity r6 = (android.app.Activity) r6
            int r1 = br.com.xpinc.stock.management.R.layout.FlutterError
            androidx.databinding.ViewDataBinding r6 = androidx.databinding.DataBindingUtil.setContentView(r6, r1)
            br.com.xpinc.stock.management.databinding.ActivityStockPositionFaqBinding r6 = (br.com.xpinc.stock.management.databinding.ActivityStockPositionFaqBinding) r6
            r5.IsEnabledMessageCompanion = r6
            androidx.lifecycle.Lifecycle r6 = r5.getLifecycle()
            br.com.xpinc.stock.management.position.faq.presentation.StockPositionFaqViewModel r1 = r5.ColorUtils()
            androidx.lifecycle.LifecycleObserver r1 = (androidx.view.LifecycleObserver) r1
            r6.addObserver(r1)
            br.com.xpinc.stock.management.databinding.ActivityStockPositionFaqBinding r6 = r5.IsEnabledMessageCompanion
            if (r6 != 0) goto L5b
        L57:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r6 = r3
        L5b:
            r1 = r5
            androidx.lifecycle.LifecycleOwner r1 = (androidx.view.LifecycleOwner) r1
            r6.setLifecycleOwner(r1)
            br.com.xpinc.stock.management.databinding.ActivityStockPositionFaqBinding r6 = r5.IsEnabledMessageCompanion
            if (r6 != 0) goto L69
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r6 = r3
        L69:
            br.com.xpinc.stock.management.position.faq.presentation.StockPositionFaqViewModel r1 = r5.ColorUtils()
            r6.ColorUtils(r1)
            br.com.xpinc.stock.management.databinding.ActivityStockPositionFaqBinding r6 = r5.IsEnabledMessageCompanion
            if (r6 != 0) goto L88
            int r6 = br.com.xpinc.stock.management.position.faq.presentation.StockPositionFaqActivity.WakelockPlusApiCompanion
            int r6 = r6 + 109
            int r1 = r6 % 128
            br.com.xpinc.stock.management.position.faq.presentation.StockPositionFaqActivity.WakelockPlusApi = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L84
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r6 = r3
            goto L88
        L84:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            throw r3
        L88:
            com.xpinc.soma.toolbar.SomaToolbar r6 = r6.WakelockPlusApiCompanionExternalSyntheticLambda0
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r4)
            r0 = r5
            androidx.appcompat.app.AppCompatActivity r0 = (androidx.appcompat.app.AppCompatActivity) r0
            r1 = 6
            br.com.xpinc.stock.widget.xpviewcomponents.extensions.SomaToolbarExtensionsKt.FlutterError(r6, r0, r3, r2, r1)
            r5.IsEnabledMessageCompanion()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.faq.presentation.StockPositionFaqActivity.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 7;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            super.startActivity(p0);
            overridePendingTransition(R.anim.ColorUtilsCompanion, R.anim.IsEnabledMessageCompanion);
            int i3 = WakelockPlusApiCompanion + 125;
            WakelockPlusApi = i3 % 128;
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
        int i2 = WakelockPlusApi + 93;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.finish();
        overridePendingTransition(R.anim.IsEnabledMessageCompanion, R.anim.IsEnabledMessage);
        int i4 = WakelockPlusApi + 73;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        if (item.getItemId() != 16908332) {
            return true;
        }
        int i4 = WakelockPlusApi + 11;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        onBackPressed();
        if (i5 == 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ColorUtils().IsEnabledMessage().observe(this, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.management.position.faq.presentation.StockPositionFaqActivity$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 95;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.IsEnabledMessage};
                Unit unit = (Unit) StockPositionFaqActivity.ColorUtils(CardManager$$ExternalSyntheticLambda10.FlutterError(), objArr, CardManager$$ExternalSyntheticLambda10.FlutterError(), 1286479890, -1286479890, CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError());
                int i5 = IsEnabledMessageCompanion + 1;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit;
                }
                throw null;
            }
        }));
        int i2 = WakelockPlusApi + 15;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit FlutterError(StockPositionFaqActivity stockPositionFaqActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFaqActivity, "");
        stockPositionFaqActivity.startActivity(new Intent(stockPositionFaqActivity, (Class<?>) StockPositionFaqDetailActivity.class));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApi + 117;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static void b(int i, int i2, char c, Object[] objArr) throws Throwable {
        int i3 = 2 % 2;
        ArtificialStackFrames artificialStackFrames = new ArtificialStackFrames();
        long[] jArr = new long[i];
        artificialStackFrames.IsEnabledMessage = 0;
        while (artificialStackFrames.IsEnabledMessage < i) {
            int i4 = $10 + 11;
            $11 = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = artificialStackFrames.IsEnabledMessage;
                try {
                    Object[] objArr2 = {Integer.valueOf(FlutterError[i2 % i5])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(749395485);
                    if (objColorUtils == null) {
                        byte b = (byte) 0;
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 46917), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 1681, 33 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), -686210087, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                    }
                    try {
                        Object[] objArr3 = {Long.valueOf(((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue()), Long.valueOf(i5), Long.valueOf(ColorUtilsCompanion), Integer.valueOf(c)};
                        Object objColorUtils2 = ICustomTabsService.ColorUtils(1912295340);
                        if (objColorUtils2 == null) {
                            byte b3 = (byte) 0;
                            byte b4 = b3;
                            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getJumpTapTimeout() >> 16), 2638 - (ViewConfiguration.getJumpTapTimeout() >> 16), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 41, -1974939032, false, $$e(b3, b4, (byte) (b4 + 1)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                        }
                        jArr[i5] = ((Long) ((Method) objColorUtils2).invoke(null, objArr3)).longValue();
                        Object[] objArr4 = {artificialStackFrames, artificialStackFrames};
                        Object objColorUtils3 = ICustomTabsService.ColorUtils(1612511129);
                        if (objColorUtils3 == null) {
                            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0')), Gravity.getAbsoluteGravity(0, 0) + 5125, 79 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), -1683002787, false, "d", new Class[]{Object.class, Object.class});
                        }
                        ((Method) objColorUtils3).invoke(null, objArr4);
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                } catch (Throwable th2) {
                    Throwable cause2 = th2.getCause();
                    if (cause2 == null) {
                        throw th2;
                    }
                    throw cause2;
                }
            } else {
                int i6 = artificialStackFrames.IsEnabledMessage;
                Object[] objArr5 = {Integer.valueOf(FlutterError[i2 + i6])};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(749395485);
                if (objColorUtils4 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = b5;
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 46918), 1682 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 33, -686210087, false, $$e(b5, b6, b6), new Class[]{Integer.TYPE});
                }
                Object[] objArr6 = {Long.valueOf(((Long) ((Method) objColorUtils4).invoke(null, objArr5)).longValue()), Long.valueOf(i6), Long.valueOf(ColorUtilsCompanion), Integer.valueOf(c)};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(1912295340);
                if (objColorUtils5 == null) {
                    byte b7 = (byte) 0;
                    byte b8 = b7;
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 2638 - View.resolveSizeAndState(0, 0, 0), TextUtils.indexOf((CharSequence) "", '0') + 43, -1974939032, false, $$e(b7, b8, (byte) (b8 + 1)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i6] = ((Long) ((Method) objColorUtils5).invoke(null, objArr6)).longValue();
                Object[] objArr7 = {artificialStackFrames, artificialStackFrames};
                Object objColorUtils6 = ICustomTabsService.ColorUtils(1612511129);
                if (objColorUtils6 == null) {
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - ExpandableListView.getPackedPositionChild(0L)), View.MeasureSpec.makeMeasureSpec(0, 0) + 5125, 78 - TextUtils.lastIndexOf("", '0'), -1683002787, false, "d", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils6).invoke(null, objArr7);
            }
        }
        char[] cArr = new char[i];
        artificialStackFrames.IsEnabledMessage = 0;
        while (artificialStackFrames.IsEnabledMessage < i) {
            int i7 = $10 + 77;
            $11 = i7 % 128;
            int i8 = i7 % 2;
            cArr[artificialStackFrames.IsEnabledMessage] = (char) jArr[artificialStackFrames.IsEnabledMessage];
            Object[] objArr8 = {artificialStackFrames, artificialStackFrames};
            Object objColorUtils7 = ICustomTabsService.ColorUtils(1612511129);
            if (objColorUtils7 == null) {
                objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion((char) View.MeasureSpec.getMode(0), KeyEvent.normalizeMetaState(0) + 5125, 79 - TextUtils.getTrimmedLength(""), -1683002787, false, "d", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils7).invoke(null, objArr8);
        }
        objArr[0] = new String(cArr);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c2 = (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)));
            int deadChar = 872 - KeyEvent.getDeadChar(0, 0);
            int scrollBarFadeDuration = 35 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[15], bArr[8], bArr[18], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c2, deadChar, scrollBarFadeDuration, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_desc_quiz_after_sngl_false).substring(0, 11).length() + 11, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.biometric_or_screen_lock_prompt_message).substring(0, 4).length() + 11, (-16777194) - Color.rgb(0, 0, 0), (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.use_fingerprint_label).substring(0, 2).length() - 2), objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
            int iIndexOf = 872 - TextUtils.indexOf("", "", 0, 0);
            int i2 = 36 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr2[23], bArr2[12], bArr2[15], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(minimumFlingVelocity, iIndexOf, i2, -1719256914, false, (String) objArr5[0], null);
        }
        if (j != ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object[] objArr6 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(2) - 30, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 2, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.template_percent).substring(0, 4).codePointAt(0) + 21960), objArr6);
            Class<?> cls2 = Class.forName((String) objArr6[0]);
            Object[] objArr7 = new Object[1];
            b(16 - View.getDefaultSize(0, 0), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(7) - 61, (char) (60195 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), objArr7);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr7[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr8 = {-2053273815};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getScrollBarSize() >> 8), 1188 - TextUtils.indexOf("", "", 0, 0), 33 - TextUtils.indexOf("", "", 0), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr9 = {Integer.valueOf(iIntValue), 0, 160064018, ((Constructor) objColorUtils3).newInstance(objArr8), false};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils4 == null) {
                    char cRgb = (char) (Color.rgb(0, 0, 0) + 16777216);
                    int i3 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 872;
                    int iKeyCodeFromString = KeyEvent.keyCodeFromString("") + 35;
                    byte[] bArr3 = $$a;
                    Object[] objArr10 = new Object[1];
                    a(bArr3[7], (byte) 32, bArr3[11], objArr10);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(cRgb, i3, iKeyCodeFromString, -905420359, false, (String) objArr10[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getKeyRepeatDelay() >> 16), 1089 - TextUtils.indexOf((CharSequence) "", '0', 0), 52 - Gravity.getAbsoluteGravity(0, 0)), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils4).invoke(null, objArr9);
                Object objColorUtils5 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils5 == null) {
                    char cIndexOf = (char) TextUtils.indexOf("", "");
                    int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 872;
                    int longPressTimeout = 35 - (ViewConfiguration.getLongPressTimeout() >> 16);
                    byte[] bArr4 = $$a;
                    Object[] objArr11 = new Object[1];
                    a(bArr4[7], (byte) 32, bArr4[11], objArr11);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, absoluteGravity, longPressTimeout, 1224434860, false, (String) objArr11[0], null);
                }
                ((Field) objColorUtils5).set(null, objArr);
                try {
                    Object[] objArr12 = new Object[1];
                    b(View.MeasureSpec.getMode(0) + 22, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(14) - 98, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_input_no_input_description).substring(0, 1).length() - 1), objArr12);
                    Class<?> cls3 = Class.forName((String) objArr12[0]);
                    Object[] objArr13 = new Object[1];
                    b(15 - View.MeasureSpec.getSize(0), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_removing).substring(0, 5).codePointAt(1) - 79, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), objArr13);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr13[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils6 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils6 == null) {
                        char cIndexOf2 = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0'));
                        int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 872;
                        int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 35;
                        byte[] bArr5 = $$a;
                        Object[] objArr14 = new Object[1];
                        a(bArr5[23], bArr5[12], bArr5[15], objArr14);
                        objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf2, edgeSlop, tapTimeout, -1719256914, false, (String) objArr14[0], null);
                    }
                    ((Field) objColorUtils6).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils7 == null) {
                        char cIndexOf3 = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0'));
                        int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 872;
                        int defaultSize = 35 - View.getDefaultSize(0, 0);
                        byte[] bArr6 = $$a;
                        Object[] objArr15 = new Object[1];
                        a(bArr6[15], bArr6[8], bArr6[18], objArr15);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf3, scrollBarSize, defaultSize, 573025130, false, (String) objArr15[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf2);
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
        } else {
            int i4 = WakelockPlusApiCompanion + 65;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            Object objColorUtils8 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils8 == null) {
                char scrollBarFadeDuration2 = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                int iIndexOf2 = 871 - TextUtils.indexOf((CharSequence) "", '0', 0);
                int i6 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 34;
                byte[] bArr7 = $$a;
                Object[] objArr16 = new Object[1];
                a(bArr7[7], (byte) 32, bArr7[11], objArr16);
                objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration2, iIndexOf2, i6, 1224434860, false, (String) objArr16[0], null);
            }
            Object[] objArr17 = (Object[]) ((Field) objColorUtils8).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i7 = ((int[]) objArr17[2])[0];
            int i8 = ((int[]) objArr17[3])[0];
            String[] strArr = (String[]) objArr17[1];
            int i9 = ~System.identityHashCode(this);
            int i10 = 1616940089 + ((~((-282854513) | i9)) * (-783)) + (((~(i9 | 721664906)) | (-433925627)) * 783) + 160064018;
            int i11 = (i10 << 13) ^ i10;
            int i12 = i11 ^ (i11 >>> 17);
            ((int[]) objArr[0])[0] = i12 ^ (i12 << 5);
            c = 3;
        }
        if (((int[]) objArr[2])[0] == ((int[]) objArr[c])[0]) {
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i13 = ((int[]) objArr[0])[0];
            int i14 = ((int[]) objArr[2])[0];
            int i15 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            int i16 = ~iElapsedRealtime;
            int i17 = i13 + (-1051249184) + (((~((-406467517) | i16)) | 749123016) * MstManager.ERROR_SPAY_MST_NOT_PREPARED) + (((~(iElapsedRealtime | (-406467517))) | 136458632 | (~(1019131900 | i16))) * (-301)) + ((~(i16 | 749123016)) * 301);
            int i18 = (i17 << 13) ^ i17;
            int i19 = i18 ^ (i18 >>> 17);
            ((int[]) objArr18[0])[0] = i19 ^ (i19 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i20 = WakelockPlusApi + 89;
            WakelockPlusApiCompanion = i20 % 128;
            for (int i21 = i20 % 2 == 0 ? 0 : 1; i21 < strArr3.length; i21++) {
                int i22 = WakelockPlusApi + 83;
                WakelockPlusApiCompanion = i22 % 128;
                int i23 = i22 % 2;
                arrayList.add(strArr3[i21]);
            }
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockPositionFaqActivity stockPositionFaqActivity = (StockPositionFaqActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockPositionFaqActivity stockPositionFaqActivity = (StockPositionFaqActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 119;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stockPositionFaqActivity);
        int i4 = WakelockPlusApi + 7;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static void FlutterError() {
        FlutterError = new char[]{13135, 21366, 62246, 5118, 45977, 53833, 29198, 37498, 13041, 21179, 61724, 4399, 45535, 53731, 29102, 36961, 12323, 20731, 61582, 5955, 46965, 55083, 13131, 21364, 62243, 5116, 45957, 53829, 29198, 37382, 13051, 21161, 61790, 4360, 45519, 53757, 29119, 26281, 1684, 42713, 17920, 58933, 34721, 10214, 51159, 26388, 1803, 42124, 17640, 58424, 33801, 9298, 50564, 55396, 47199, 6148, 63681, 22689, 14698, 39229, 30990, 55797, 47498, 6754, 64055, 23238, 15068, 39581, 31554};
        ColorUtilsCompanion = -2346038177105358056L;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        ColorUtils(CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{this}, 1816388799 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_scroll_to_earlier_years).substring(6, 8).length(), -1069126394, 1069126395, CardManager$$ExternalSyntheticLambda10.FlutterError(), (-826287028) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length());
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApi + 59;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 96 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 23;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockPositionFaqActivity stockPositionFaqActivity) {
        Object[] objArr = {stockPositionFaqActivity};
        return (Unit) ColorUtils(CardManager$$ExternalSyntheticLambda10.FlutterError(), objArr, CardManager$$ExternalSyntheticLambda10.FlutterError(), 1286479890, -1286479890, CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError());
    }
}
