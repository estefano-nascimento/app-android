package br.com.xpinc.financecomponenents.extensions;

import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import br.com.xpinc.financecomponenents.R;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.toolbar.SomaToolbar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001aK\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0002\u0010\r\u001a1\u0010\u000e\u001a\u00020\f*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"setupToolbar", "Lcom/xpinc/soma/toolbar/SomaToolbar;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "title", "", "isBackEnabled", "", "backDrawable", "", "onBackListener", "Lkotlin/Function0;", "", "(Lcom/xpinc/soma/toolbar/SomaToolbar;Landroidx/appcompat/app/AppCompatActivity;Ljava/lang/String;ZLjava/lang/Integer;Lkotlin/jvm/functions/Function0;)Lcom/xpinc/soma/toolbar/SomaToolbar;", "setupRightIcon", "rightActionIcon", "onRightActionIconClickListener", "(Lcom/xpinc/soma/toolbar/SomaToolbar;Landroidx/appcompat/app/AppCompatActivity;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "financecomponents_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ToolbarExtKt {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    public static /* synthetic */ SomaToolbar FlutterError(SomaToolbar somaToolbar, AppCompatActivity appCompatActivity, String str, boolean z, Integer num, Function0 function0, int i) {
        Integer num2;
        int i2 = 2 % 2;
        String str2 = (i & 2) != 0 ? null : str;
        if ((i & 4) != 0) {
            int i3 = ColorUtilsCompanion + 73;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            z = true;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            int i5 = ColorUtilsCompanion + 43;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            num2 = null;
        } else {
            num2 = num;
        }
        return ColorUtilsCompanion(somaToolbar, appCompatActivity, str2, z2, num2, (i & 16) != 0 ? null : function0);
    }

    public static final SomaToolbar ColorUtilsCompanion(SomaToolbar somaToolbar, final AppCompatActivity appCompatActivity, String str, final boolean z, Integer num, final Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaToolbar, "");
        Intrinsics.checkNotNullParameter(appCompatActivity, "");
        appCompatActivity.setSupportActionBar(somaToolbar);
        if (str != null) {
            int i4 = FlutterError + 23;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                appCompatActivity.getSupportActionBar();
                throw null;
            }
            ActionBar supportActionBar = appCompatActivity.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.FlutterError(true);
                int i5 = FlutterError + 75;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
            ActionBar supportActionBar2 = appCompatActivity.getSupportActionBar();
            if (supportActionBar2 != null) {
                int i7 = ColorUtilsCompanion + 23;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                supportActionBar2.IsEnabledMessage(str);
            }
        } else {
            ActionBar supportActionBar3 = appCompatActivity.getSupportActionBar();
            if (supportActionBar3 != null) {
                supportActionBar3.FlutterError(false);
            }
        }
        somaToolbar.setBackEnabled(appCompatActivity, z, ContextCompat.getDrawable(appCompatActivity, num != null ? num.intValue() : R.drawable.WakelockPlusApiCompanioncodec2));
        somaToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.financecomponenents.extensions.ToolbarExtKt$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i9 = 2 % 2;
                int i10 = IsEnabledMessageCompanion + 35;
                ColorUtils = i10 % 128;
                int i11 = i10 % 2;
                boolean z2 = z;
                if (i11 == 0) {
                    ToolbarExtKt.ColorUtils(z2, function0, appCompatActivity, view);
                } else {
                    ToolbarExtKt.ColorUtils(z2, function0, appCompatActivity, view);
                    int i12 = 70 / 0;
                }
            }
        });
        return somaToolbar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (r4 != null) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        r4.invoke();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        r5.onBackPressed();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0024, code lost:
    
        if (r4 != null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void IsEnabledMessageCompanion(boolean r3, kotlin.jvm.functions.Function0 r4, androidx.appcompat.app.AppCompatActivity r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financecomponenents.extensions.ToolbarExtKt.FlutterError
            int r1 = r1 + 69
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.extensions.ToolbarExtKt.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            r1 = 1
            if (r3 == r1) goto L15
            goto L30
        L15:
            int r3 = br.com.xpinc.financecomponenents.extensions.ToolbarExtKt.ColorUtilsCompanion
            int r3 = r3 + 15
            int r1 = r3 % 128
            br.com.xpinc.financecomponenents.extensions.ToolbarExtKt.FlutterError = r1
            int r3 = r3 % r0
            if (r3 == 0) goto L27
            r3 = 90
            int r3 = r3 / 0
            if (r4 == 0) goto L2d
            goto L29
        L27:
            if (r4 == 0) goto L2d
        L29:
            r4.invoke()
            return
        L2d:
            r5.onBackPressed()
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.extensions.ToolbarExtKt.IsEnabledMessageCompanion(boolean, kotlin.jvm.functions.Function0, androidx.appcompat.app.AppCompatActivity):void");
    }

    private static final Unit IsEnabledMessageCompanion(Function0 function0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 49;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ void IsEnabledMessage(boolean z, Function0 function0, AppCompatActivity appCompatActivity, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(z, function0, appCompatActivity);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 97;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void ColorUtils(boolean z, Function0 function0, AppCompatActivity appCompatActivity, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(z, function0, appCompatActivity, view);
        int i4 = ColorUtilsCompanion + 17;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(Function0 function0) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(function0);
        }
        IsEnabledMessageCompanion(function0);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
