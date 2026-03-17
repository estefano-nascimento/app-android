package br.com.xpinc.stock.trading.order.presentation.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.stock.commons.extensions.FragmentManagerExtensionsKt;
import br.com.xpinc.stock.trading.order.R;
import br.com.xpinc.stock.trading.order.databinding.StockTradingOrderActivityBinding;
import br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment;
import br.com.xpinc.stock.widget.xpviewcomponents.extensions.SomaToolbarExtensionsKt;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.toolbar.SomaToolbar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.bouncycastle.crypto.digests.Kangaroo;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0003R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0013\u001a\u00020\u00128CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/view/StockTradingOrderActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "FlutterError", "ColorUtils", "onBackPressed", "ColorUtilsCompanion", "Landroid/content/Intent;", "startActivity", "(Landroid/content/Intent;)V", "finish", "Lbr/com/xpinc/stock/trading/order/databinding/StockTradingOrderActivityBinding;", "IsEnabledMessage", "Lbr/com/xpinc/stock/trading/order/databinding/StockTradingOrderActivityBinding;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/trading/order/databinding/StockTradingOrderActivityBinding;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderActivity extends BaseMvvmActivity {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private StockTradingOrderActivityBinding ColorUtils;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = i5 | i4;
        int i8 = ~((~i4) | i5);
        int i9 = ~i5;
        int i10 = i8 | (~(i9 | i2 | i4));
        int i11 = (~(i4 | i9)) | i2;
        int i12 = i5 + i2 + i + (2127773517 * i3) + (1026174006 * i6);
        int i13 = i12 * i12;
        int i14 = (i5 * (-484454144)) + 743702528 + ((-484454144) * i2) + (i7 * (-1605095679)) + (1605095679 * i10) + ((-1605095679) * i11) + ((-2089549824) * i) + (367263744 * i3) + ((-1434976256) * i6) + (1105526784 * i13);
        int i15 = (i5 * 21308160) + 1622758390 + (i2 * 21308160) + (i7 * 947) + (i10 * (-947)) + (i11 * 947) + (i * 21309107) + (i3 * 1708896471) + (i6 * 664464834) + (i13 * 287244288);
        return i14 + ((i15 * i15) * 966983680) != 1 ? FlutterError(objArr) : IsEnabledMessage(objArr);
    }

    private final StockTradingOrderActivityBinding IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderActivityBinding stockTradingOrderActivityBinding = this.ColorUtils;
        Intrinsics.checkNotNull(stockTradingOrderActivityBinding);
        int i4 = FlutterError + 99;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingOrderActivityBinding;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        this.ColorUtils = StockTradingOrderActivityBinding.FlutterError(getLayoutInflater());
        setContentView(IsEnabledMessageCompanion().IsEnabledMessageCompanion());
        FlutterError();
        int i4 = ColorUtilsCompanion + 123;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockTradingOrderActivity stockTradingOrderActivity = (StockTradingOrderActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onDestroy();
        stockTradingOrderActivity.ColorUtils = null;
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 27;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private void FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils();
        ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 35;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 33 / 0;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockTradingOrderActivity stockTradingOrderActivity = (StockTradingOrderActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderActivity, "");
        DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion("appxpinvestimentos://stock-tabbar?index=0")), stockTradingOrderActivity);
        stockTradingOrderActivity.finish();
        int i4 = ColorUtilsCompanion + 5;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private void ColorUtils() {
        int i = 2 % 2;
        SomaToolbar somaToolbar = IsEnabledMessageCompanion().IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(somaToolbar, "");
        String string = getString(R.string.ArtificialStackFrames);
        Intrinsics.checkNotNullExpressionValue(string, "");
        SomaToolbarExtensionsKt.FlutterError(somaToolbar, this, string, false, 4);
        IsEnabledMessageCompanion().IsEnabledMessage.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderActivity$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 21;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderActivity.FlutterError(this.FlutterError, view);
                if (i4 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        IsEnabledMessageCompanion().IsEnabledMessage.setRightActionIcon(ContextCompat.getDrawable(this, R.drawable.ColorUtilsCompanion), new Function0() { // from class: br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderActivity$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 103;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StockTradingOrderActivity.ColorUtilsCompanion(this.IsEnabledMessage);
                if (i4 == 0) {
                    int i5 = 84 / 0;
                }
                return unitColorUtilsCompanion;
            }
        });
        int i2 = FlutterError + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 26 / 0;
        }
    }

    private static final Unit IsEnabledMessage(StockTradingOrderActivity stockTradingOrderActivity) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingOrderActivity, "");
            DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion("appxpinvestimentos://faq-subcategories?id=102")), stockTradingOrderActivity);
            unit = Unit.INSTANCE;
            int i3 = 43 / 0;
        } else {
            Intrinsics.checkNotNullParameter(stockTradingOrderActivity, "");
            DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion("appxpinvestimentos://faq-subcategories?id=102")), stockTradingOrderActivity);
            unit = Unit.INSTANCE;
        }
        int i4 = ColorUtilsCompanion + 93;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 16 / 0;
        }
        return unit;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        finish();
        int i4 = FlutterError + 3;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 35 / 0;
        }
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderFragment.Companion companion = StockTradingOrderFragment.IsEnabledMessage;
        StockTradingOrderFragment stockTradingOrderFragmentIsEnabledMessageCompanion = StockTradingOrderFragment.Companion.IsEnabledMessageCompanion();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
        FragmentManagerExtensionsKt.FlutterError(supportFragmentManager, IsEnabledMessageCompanion().ColorUtilsCompanion.getId(), stockTradingOrderFragmentIsEnabledMessageCompanion, Reflection.getOrCreateKotlinClass(stockTradingOrderFragmentIsEnabledMessageCompanion.getClass()).getSimpleName(), null, 56);
        int i4 = FlutterError + 61;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.startActivity(p0);
        overridePendingTransition(br.com.xpinc.stock.shared.R.anim.ColorUtilsCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion);
        int i4 = ColorUtilsCompanion + 59;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.finish();
        overridePendingTransition(br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessage);
        int i4 = FlutterError + 105;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/view/StockTradingOrderActivity$Companion_;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        FlutterError(Kangaroo.FlutterError(), 1460523952, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_shift_shortcut_label).substring(0, 6).length() - 480269371, 1603177115 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion, -1460523951, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 627979536);
    }

    private static final void FlutterError(StockTradingOrderActivity stockTradingOrderActivity) {
        FlutterError(Kangaroo.FlutterError(), -521332442, Kangaroo.FlutterError(), Kangaroo.FlutterError(), 521332442, new Object[]{stockTradingOrderActivity}, Kangaroo.FlutterError());
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(StockTradingOrderActivity stockTradingOrderActivity, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(Kangaroo.FlutterError(), -521332442, Kangaroo.FlutterError(), Kangaroo.FlutterError(), 521332442, new Object[]{stockTradingOrderActivity}, Kangaroo.FlutterError());
            Callback.onClick_exit();
            int i4 = FlutterError + 7;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 49;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void FlutterError(StockTradingOrderActivity stockTradingOrderActivity, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(stockTradingOrderActivity, view);
        int i4 = FlutterError + 11;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTradingOrderActivity stockTradingOrderActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(stockTradingOrderActivity);
        int i4 = FlutterError + 25;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 11 / 0;
        }
        return unitIsEnabledMessage;
    }
}
