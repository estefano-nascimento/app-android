package br.com.xpinc.stock.management.position.positiontab.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.stock.commons.extensions.FragmentManagerExtensionsKt;
import br.com.xpinc.stock.commons.navigation.flutter.StocksFlutterRoutes;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.management.R;
import br.com.xpinc.stock.management.databinding.ActivityStockPositionBinding;
import br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragment;
import br.com.xpinc.stock.widget.xpviewcomponents.extensions.SomaToolbarExtensionsKt;
import com.auth0.android.provider.OAuthManager$resume$1$onSuccess$1;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.internal.measurement.zzbd;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import com.xpinc.soma.toolbar.SomaToolbar;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Random;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import o.ICustomTabsService;
import o.ToggleMessage;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0003R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u0014\u0010\n\u001a\u00020\u00128CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "FlutterError", "ColorUtils", "onBackPressed", "ColorUtilsCompanion", "Landroid/content/Intent;", "startActivity", "(Landroid/content/Intent;)V", "finish", "Lbr/com/xpinc/stock/management/databinding/ActivityStockPositionBinding;", "Lbr/com/xpinc/stock/management/databinding/ActivityStockPositionBinding;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/management/databinding/ActivityStockPositionBinding;", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "remoteConfig", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "getRemoteConfig", "()Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "setRemoteConfig", "(Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;)V", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "flutterCrossingManager", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "getFlutterCrossingManager", "()Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "setFlutterCrossingManager", "(Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;)V", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionActivity extends BaseMvvmActivity {
    private static long ColorUtils;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private ActivityStockPositionBinding ColorUtils;

    @Inject
    public FlutterCrossingManager flutterCrossingManager;

    @Inject
    public RemoteConfigRepository remoteConfig;
    private static final byte[] $$c = {107, 66, -42, 41};
    private static final int $$d = 207;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {124, 80, -92, 124, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 194;
    private static int WakelockPlusApiCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    private static String $$e(int i, int i2, int i3) {
        int i4 = (i2 * 4) + 109;
        int i5 = 3 - (i3 * 3);
        int i6 = i * 2;
        byte[] bArr = $$c;
        byte[] bArr2 = new byte[i6 + 1];
        int i7 = -1;
        if (bArr == null) {
            i4 += -i6;
        }
        while (true) {
            i7++;
            bArr2[i7] = (byte) i4;
            if (i7 == i6) {
                return new String(bArr2, 0);
            }
            i5++;
            i4 += -bArr[i5];
        }
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~((~i) | i4 | i2);
        int i8 = i | i4 | i2;
        int i9 = (~((~i4) | (~i2))) | i7;
        int i10 = i4 + i2 + i6 + (1512347918 * i5) + (2033855975 * i3);
        int i11 = i10 * i10;
        int i12 = ((i4 * 1295388527) - 26148864) + (1295388527 * i2) + (2139102940 * i7) + (i8 * 1077932178) + (1077932178 * i9) + ((-1921646592) * i6) + (1114898432 * i5) + (1668939776 * i3) + (346619904 * i11);
        int i13 = ((i4 * 1848112433) - 751391395) + (i2 * 1848112433) + (i7 * (-92)) + (i8 * 46) + (i9 * 46) + (i6 * 1848112479) + (i5 * (-818859470)) + (i3 * (-357164103)) + (i11 * 1740046336);
        int i14 = i12 + (i13 * i13 * 1721171968);
        return i14 != 1 ? i14 != 2 ? IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r6, int r7, short r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionActivity.$$a
            int r1 = r8 + 10
            int r7 = r7 * 3
            int r7 = r7 + 67
            int r6 = r6 * 3
            int r6 = r6 + 4
            byte[] r1 = new byte[r1]
            int r8 = r8 + 9
            r2 = 0
            if (r0 != 0) goto L17
            r4 = r7
            r3 = r2
            r7 = r6
            goto L2c
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L25:
            int r3 = r3 + 1
            r4 = r0[r6]
            r5 = r7
            r7 = r6
            r6 = r5
        L2c:
            int r4 = -r4
            int r6 = r6 + r4
            int r7 = r7 + 1
            r5 = r7
            r7 = r6
            r6 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionActivity.a(short, int, short, java.lang.Object[]):void");
    }

    private final ActivityStockPositionBinding IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ActivityStockPositionBinding activityStockPositionBinding = this.ColorUtils;
        Intrinsics.checkNotNull(activityStockPositionBinding);
        int i4 = IsEnabledMessage + 49;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return activityStockPositionBinding;
    }

    public final RemoteConfigRepository getRemoteConfig() {
        int i = 2 % 2;
        RemoteConfigRepository remoteConfigRepository = this.remoteConfig;
        if (remoteConfigRepository == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i2 = FlutterError + 113;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = i3 + 105;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return remoteConfigRepository;
    }

    public final FlutterCrossingManager getFlutterCrossingManager() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        FlutterCrossingManager flutterCrossingManager = this.flutterCrossingManager;
        if (flutterCrossingManager != null) {
            return flutterCrossingManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = FlutterError + 49;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        super.onCreate(p0);
        if (!getRemoteConfig().IsEnabledMessage("stocks_show_position_flutter")) {
            this.ColorUtils = ActivityStockPositionBinding.ColorUtils(getLayoutInflater());
            setContentView(IsEnabledMessageCompanion().IsEnabledMessageCompanion());
            FlutterError();
            return;
        }
        int i2 = IsEnabledMessage + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FlutterCrossingManager.DefaultImpls.crossToFlutter$default(getFlutterCrossingManager(), this, StocksFlutterRoutes.StocksPosition.INSTANCE.ColorUtilsCompanion(), false, 4, null);
        finish();
        int i4 = IsEnabledMessage + 45;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroy();
        this.ColorUtils = null;
        if (i3 == 0) {
            int i4 = 43 / 0;
        }
    }

    private void FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils();
        IsEnabledMessageCompanion(OAuthManager$resume$1$onSuccess$1.ColorUtilsCompanion(), -1138581715, OAuthManager$resume$1$onSuccess$1.ColorUtilsCompanion(), 1138581717, OAuthManager$resume$1$onSuccess$1.ColorUtilsCompanion(), new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1174600096);
        int i4 = FlutterError + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockPositionActivity stockPositionActivity = (StockPositionActivity) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockPositionActivity, "");
            stockPositionActivity.onBackPressed();
            return null;
        }
        Intrinsics.checkNotNullParameter(stockPositionActivity, "");
        stockPositionActivity.onBackPressed();
        throw null;
    }

    private void ColorUtils() {
        int i = 2 % 2;
        SomaToolbar somaToolbar = IsEnabledMessageCompanion().ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaToolbar, "");
        String string = getString(R.string.IPostMessageServiceStubProxy);
        Intrinsics.checkNotNullExpressionValue(string, "");
        SomaToolbarExtensionsKt.FlutterError(somaToolbar, this, string, false, 4);
        IsEnabledMessageCompanion().ColorUtils.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionActivity$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 17;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockPositionActivity.FlutterError(this.FlutterError, view);
                int i5 = ColorUtilsCompanion + 27;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        IsEnabledMessageCompanion().ColorUtils.setRightActionIcon(ContextCompat.getDrawable(this, R.drawable.IsEnabledMessage), new Function0() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionActivity$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unitColorUtils;
                int i2 = 2 % 2;
                int i3 = FlutterError + 11;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    unitColorUtils = StockPositionActivity.ColorUtils(this.IsEnabledMessage);
                    int i4 = 33 / 0;
                } else {
                    unitColorUtils = StockPositionActivity.ColorUtils(this.IsEnabledMessage);
                }
                int i5 = FlutterError + 83;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        });
        int i2 = IsEnabledMessage + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit FlutterError(StockPositionActivity stockPositionActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockPositionActivity, "");
            DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion("appxpinvestimentos://faq-subcategories?id=102")), stockPositionActivity);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockPositionActivity, "");
        DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion("appxpinvestimentos://faq-subcategories?id=102")), stockPositionActivity);
        Unit unit2 = Unit.INSTANCE;
        int i3 = IsEnabledMessage + 13;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockPositionActivity stockPositionActivity = (StockPositionActivity) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        stockPositionActivity.finish();
        int i4 = FlutterError + 49;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockPositionActivity stockPositionActivity = (StockPositionActivity) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockPositionFragment.Companion companion = StockPositionFragment.INSTANCE;
        StockPositionFragment stockPositionFragmentColorUtils = StockPositionFragment.Companion.ColorUtils();
        FragmentManager supportFragmentManager = stockPositionActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
        FragmentManagerExtensionsKt.FlutterError(supportFragmentManager, stockPositionActivity.IsEnabledMessageCompanion().FlutterError.getId(), stockPositionFragmentColorUtils, Reflection.getOrCreateKotlinClass(stockPositionFragmentColorUtils.getClass()).getSimpleName(), null, 56);
        int i4 = IsEnabledMessage + 57;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 13 / 0;
        }
        return null;
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        ToggleMessage toggleMessage = new ToggleMessage();
        toggleMessage.IsEnabledMessage = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        toggleMessage.IsEnabledMessageCompanion = 0;
        while (toggleMessage.IsEnabledMessageCompanion < cArr.length) {
            int i3 = $10 + 17;
            $11 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = toggleMessage.IsEnabledMessageCompanion;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[toggleMessage.IsEnabledMessageCompanion]), toggleMessage, toggleMessage};
                    Object objColorUtils = ICustomTabsService.ColorUtils(1141310207);
                    if (objColorUtils == null) {
                        byte b = (byte) 0;
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (View.MeasureSpec.getMode(0) + 56295), 1480 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 36 - View.MeasureSpec.makeMeasureSpec(0, 0), -1078681797, false, $$e(b, b2, b2), new Class[]{Integer.TYPE, Object.class, Object.class});
                    }
                    jArr[i4] = ((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue() * (ColorUtils - (-6171705376137800136L));
                    Object[] objArr3 = {toggleMessage, toggleMessage};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-77753429);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = (byte) (b3 + 1);
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), TextUtils.indexOf((CharSequence) "", '0') + 704, 35 - Color.alpha(0), 15601263, false, $$e(b3, b4, (byte) (b4 - 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils2).invoke(null, objArr3);
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            } else {
                int i5 = toggleMessage.IsEnabledMessageCompanion;
                try {
                    Object[] objArr4 = {Integer.valueOf(cArr[toggleMessage.IsEnabledMessageCompanion]), toggleMessage, toggleMessage};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(1141310207);
                    if (objColorUtils3 == null) {
                        byte b5 = (byte) 0;
                        byte b6 = b5;
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (56294 - MotionEvent.axisFromString("")), 1480 - ExpandableListView.getPackedPositionType(0L), 36 - (ViewConfiguration.getPressedStateDuration() >> 16), -1078681797, false, $$e(b5, b6, b6), new Class[]{Integer.TYPE, Object.class, Object.class});
                    }
                    jArr[i5] = ((Long) ((Method) objColorUtils3).invoke(null, objArr4)).longValue() ^ (ColorUtils ^ (-6171705376137800136L));
                    try {
                        Object[] objArr5 = {toggleMessage, toggleMessage};
                        Object objColorUtils4 = ICustomTabsService.ColorUtils(-77753429);
                        if (objColorUtils4 == null) {
                            byte b7 = (byte) 0;
                            byte b8 = (byte) (b7 + 1);
                            objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 703, 34 - TextUtils.lastIndexOf("", '0', 0), 15601263, false, $$e(b7, b8, (byte) (b8 - 1)), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objColorUtils4).invoke(null, objArr5);
                    } catch (Throwable th2) {
                        Throwable cause2 = th2.getCause();
                        if (cause2 == null) {
                            throw th2;
                        }
                        throw cause2;
                    }
                } catch (Throwable th3) {
                    Throwable cause3 = th3.getCause();
                    if (cause3 == null) {
                        throw th3;
                    }
                    throw cause3;
                }
            }
        }
        char[] cArr2 = new char[length];
        toggleMessage.IsEnabledMessageCompanion = 0;
        while (toggleMessage.IsEnabledMessageCompanion < cArr.length) {
            int i6 = $11 + 31;
            $10 = i6 % 128;
            int i7 = i6 % 2;
            cArr2[toggleMessage.IsEnabledMessageCompanion] = (char) jArr[toggleMessage.IsEnabledMessageCompanion];
            Object[] objArr6 = {toggleMessage, toggleMessage};
            Object objColorUtils5 = ICustomTabsService.ColorUtils(-77753429);
            if (objColorUtils5 == null) {
                byte b9 = (byte) 0;
                byte b10 = (byte) (b9 + 1);
                objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.indexOf("", "", 0, 0), AndroidCharacter.getMirror('0') + 655, 36 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 15601263, false, $$e(b9, b10, (byte) (b10 - 1)), new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils5).invoke(null, objArr6);
        }
        objArr[0] = new String(cArr2);
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            super.startActivity(p0);
            overridePendingTransition(br.com.xpinc.stock.shared.R.anim.ColorUtilsCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion);
            int i3 = IsEnabledMessage + 103;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        super.startActivity(p0);
        overridePendingTransition(br.com.xpinc.stock.shared.R.anim.ColorUtilsCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.app.Activity
    public final void finish() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            super.finish();
            overridePendingTransition(br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessage);
        } else {
            super.finish();
            overridePendingTransition(br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessage);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX INFO: renamed from: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionActivity$Companion_;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c = (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
            int capsMode = 872 - TextUtils.getCapsMode("", 0, 0);
            int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 35;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[15], bArr[18], bArr[23], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c, capsMode, maximumFlingVelocity, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.zxing_msg_default_status).substring(1, 2).length() + 3792, new char[]{12988, 15458, 12059, 7900, 2550, 30881, 27231, 21828, 17466, 47095, 42713, 36981, 33640, 62003, 64967, 60551, 57248, 51583, 14339, 11057, 6890, 1427}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(Color.alpha(0) + 21673, new char[]{12984, 26136, 39918, 53078, 24586, 38389, 51535, 25104, 38896, 52045, 31787, 37354, 50520, 32293, 37766}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1);
            int packedPositionGroup = 872 - ExpandableListView.getPackedPositionGroup(0L);
            int minimumFlingVelocity = 35 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
            byte[] bArr2 = $$a;
            byte b = (byte) (bArr2[10] + 1);
            byte b2 = bArr2[15];
            Object[] objArr5 = new Object[1];
            a(b, b2, b2, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, packedPositionGroup, minimumFlingVelocity, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 872;
                int iKeyCodeFromString = 35 - KeyEvent.keyCodeFromString("");
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr3[34], bArr3[11], bArr3[18], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration, longPressTimeout, iKeyCodeFromString, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i2 = ((int[]) objArr7[2])[0];
            int i3 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i4 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().orientation;
            int i5 = ~i4;
            int i6 = (((718495828 + (((~(1004453884 | i5)) | 151136648) * 220)) + (((~(i5 | 734969292)) | 420621240) * (-440))) + ((i4 | 1004453884) * 220)) - 1199114404;
            int i7 = (i6 << 13) ^ i6;
            int i8 = i7 ^ (i7 >>> 17);
            ((int[]) objArr[0])[0] = i8 ^ (i8 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(16033 - Color.alpha(0), new char[]{12983, 3101, 20457, 35167, 51319, 2964, 17786, 34004, 51122, 346, 16580, 33359, 56610, 7300, 24182, 39391}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 20173, new char[]{12980, 31860, 44834, 57044, 2461, 47285, 60007, 5439, 17661, 63369, 9900, 20602, 33538, 13019, 32143, 44219}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1643657917};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), TextUtils.getTrimmedLength("") + 1188, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 32, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1199114404, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char absoluteGravity = (char) Gravity.getAbsoluteGravity(0, 0);
                    int iIndexOf = 871 - TextUtils.indexOf((CharSequence) "", '0');
                    int iIndexOf2 = TextUtils.indexOf("", "") + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[34], bArr4[11], bArr4[18], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(absoluteGravity, iIndexOf, iIndexOf2, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) Color.argb(0, 0, 0, 0), 1090 - View.resolveSizeAndState(0, 0, 0), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cGreen = (char) Color.green(0);
                    int packedPositionChild = 871 - ExpandableListView.getPackedPositionChild(0L);
                    int doubleTapTimeout = 35 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr5[34], bArr5[11], bArr5[18], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cGreen, packedPositionChild, doubleTapTimeout, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 3758, new char[]{12988, 15458, 12059, 7900, 2550, 30881, 27231, 21828, 17466, 47095, 42713, 36981, 33640, 62003, 64967, 60551, 57248, 51583, 14339, 11057, 6890, 1427}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 21655, new char[]{12984, 26136, 39918, 53078, 24586, 38389, 51535, 25104, 38896, 52045, 31787, 37354, 50520, 32293, 37766}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char fadingEdgeLength = (char) (ViewConfiguration.getFadingEdgeLength() >> 16);
                        int offsetAfter = TextUtils.getOffsetAfter("", 0) + 872;
                        int i9 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 35;
                        byte[] bArr6 = $$a;
                        byte b3 = (byte) (bArr6[10] + 1);
                        byte b4 = bArr6[15];
                        Object[] objArr16 = new Object[1];
                        a(b3, b4, b4, objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(fadingEdgeLength, offsetAfter, i9, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 872;
                        int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 35;
                        byte[] bArr7 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr7[15], bArr7[18], bArr7[23], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), touchSlop, tapTimeout, 573025130, false, (String) objArr17[0], null);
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
        int i10 = ((int[]) objArr[3])[0];
        int i11 = ((int[]) objArr[2])[0];
        if (i11 == i10) {
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i12 = ((int[]) objArr[0])[0];
            int i13 = ((int[]) objArr[2])[0];
            int i14 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iNextInt = new Random().nextInt();
            int i15 = i12 + 1423385130 + (((~(iNextInt | 444499940)) | (-981395429)) * 305) + (((~((~iNextInt) | 444499940)) | (-711090593)) * 305);
            int i16 = (i15 << 13) ^ i15;
            int i17 = i16 ^ (i16 >>> 17);
            ((int[]) objArr18[0])[0] = i17 ^ (i17 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i18 = FlutterError;
            int i19 = i18 + 51;
            IsEnabledMessage = i19 % 128;
            int i20 = i19 % 2;
            int i21 = i18 + 5;
            IsEnabledMessage = i21 % 128;
            if (i21 % 2 == 0) {
                int i22 = 2 / 5;
            }
            for (String str : strArr3) {
                arrayList.add(str);
            }
        }
        Toast.makeText((Context) null, i11 / (((i11 - 1) * i11) % 2), 0).show();
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i23 = ((int[]) objArr[0])[0];
        int i24 = ((int[]) objArr[2])[0];
        int i25 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int iIdentityHashCode = System.identityHashCode(this);
        int i26 = i23 + 251074996 + ((~((~iIdentityHashCode) | 612362238)) * PaymentManager.ERROR_SPAY_RESET) + ((544950270 | iIdentityHashCode) * 116) + (((~(iIdentityHashCode | (-610640263))) | 543228294) * 116);
        int i27 = (i26 << 13) ^ i26;
        int i28 = i27 ^ (i27 >>> 17);
        ((int[]) objArr19[0])[0] = i28 ^ (i28 << 5);
    }

    static void IsEnabledMessage() {
        ColorUtils = -3990212443447417627L;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = FlutterError + 13;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = FlutterError + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = FlutterError + 77;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setRemoteConfig(RemoteConfigRepository remoteConfigRepository) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        this.remoteConfig = remoteConfigRepository;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setFlutterCrossingManager(FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(flutterCrossingManager, "");
        this.flutterCrossingManager = flutterCrossingManager;
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 21;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        IsEnabledMessageCompanion(zzbd.IsEnabledMessageCompanion(), -1898454149, OAuthManager$resume$1$onSuccess$1.ColorUtilsCompanion(), 1898454150, OAuthManager$resume$1$onSuccess$1.ColorUtilsCompanion(), new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1923694110);
    }

    private static final void ColorUtilsCompanion(StockPositionActivity stockPositionActivity) {
        int iIsEnabledMessageCompanion = zzbd.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = zzbd.IsEnabledMessageCompanion();
        IsEnabledMessageCompanion(iIsEnabledMessageCompanion, 897241662, zzbd.IsEnabledMessageCompanion(), -897241662, zzbd.IsEnabledMessageCompanion(), new Object[]{stockPositionActivity}, iIsEnabledMessageCompanion2);
    }

    private final void ColorUtilsCompanion() {
        IsEnabledMessageCompanion(OAuthManager$resume$1$onSuccess$1.ColorUtilsCompanion(), -1138581715, OAuthManager$resume$1$onSuccess$1.ColorUtilsCompanion(), 1138581717, OAuthManager$resume$1$onSuccess$1.ColorUtilsCompanion(), new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1174600096);
    }

    private static /* synthetic */ void ColorUtils(StockPositionActivity stockPositionActivity, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            int iIsEnabledMessageCompanion = zzbd.IsEnabledMessageCompanion();
            int iIsEnabledMessageCompanion2 = zzbd.IsEnabledMessageCompanion();
            IsEnabledMessageCompanion(iIsEnabledMessageCompanion, 897241662, zzbd.IsEnabledMessageCompanion(), -897241662, zzbd.IsEnabledMessageCompanion(), new Object[]{stockPositionActivity}, iIsEnabledMessageCompanion2);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 49;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        IsEnabledMessageCompanion = 0;
        IsEnabledMessage();
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanion + 11;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit ColorUtils(StockPositionActivity stockPositionActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stockPositionActivity);
        int i4 = FlutterError + 7;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ void FlutterError(StockPositionActivity stockPositionActivity, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(stockPositionActivity, view);
        if (i3 == 0) {
            int i4 = 21 / 0;
        }
        int i5 = FlutterError + 117;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }
}
