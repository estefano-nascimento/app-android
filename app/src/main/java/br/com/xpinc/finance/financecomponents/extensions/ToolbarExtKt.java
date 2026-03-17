package br.com.xpinc.finance.financecomponents.extensions;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ToolbarExtKt {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        r3.invoke();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0022, code lost:
    
        r4.onBackPressed();
        r2 = br.com.xpinc.finance.financecomponents.extensions.ToolbarExtKt.IsEnabledMessageCompanion + 87;
        br.com.xpinc.finance.financecomponents.extensions.ToolbarExtKt.IsEnabledMessage = r2 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
    
        if ((r2 % 2) == 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
    
        r2 = 2 % 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0019, code lost:
    
        if (r3 != null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        if (r3 != null) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void IsEnabledMessageCompanion(boolean r2, kotlin.jvm.functions.Function0 r3, androidx.appcompat.app.AppCompatActivity r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            if (r2 == 0) goto L32
            int r2 = br.com.xpinc.finance.financecomponents.extensions.ToolbarExtKt.IsEnabledMessage
            int r2 = r2 + 97
            int r1 = r2 % 128
            br.com.xpinc.finance.financecomponents.extensions.ToolbarExtKt.IsEnabledMessageCompanion = r1
            int r2 = r2 % r0
            if (r2 != 0) goto L1c
            r2 = 93
            int r2 = r2 / 0
            if (r3 == 0) goto L22
            goto L1e
        L1c:
            if (r3 == 0) goto L22
        L1e:
            r3.invoke()
            return
        L22:
            r4.onBackPressed()
            int r2 = br.com.xpinc.finance.financecomponents.extensions.ToolbarExtKt.IsEnabledMessageCompanion
            int r2 = r2 + 87
            int r3 = r2 % 128
            br.com.xpinc.finance.financecomponents.extensions.ToolbarExtKt.IsEnabledMessage = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L32
            int r2 = r0 % 3
        L32:
            int r2 = br.com.xpinc.finance.financecomponents.extensions.ToolbarExtKt.IsEnabledMessage
            int r2 = r2 + 125
            int r3 = r2 % 128
            br.com.xpinc.finance.financecomponents.extensions.ToolbarExtKt.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.extensions.ToolbarExtKt.IsEnabledMessageCompanion(boolean, kotlin.jvm.functions.Function0, androidx.appcompat.app.AppCompatActivity):void");
    }

    private static final Unit ColorUtilsCompanion(Function0 function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        Unit unit2 = Unit.INSTANCE;
        int i3 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        throw null;
    }

    private static /* synthetic */ void FlutterError(boolean z, Function0 function0, AppCompatActivity appCompatActivity, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(z, function0, appCompatActivity);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 61;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 78 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void ColorUtils(boolean z, Function0 function0, AppCompatActivity appCompatActivity, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(z, function0, appCompatActivity, view);
        if (i3 != 0) {
            int i4 = 70 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 27 / 0;
        }
    }

    public static /* synthetic */ Unit FlutterError(Function0 function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(function0);
        int i4 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }
}
