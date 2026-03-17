package br.com.xpinc.stock.widget.xpviewcomponents.extensions;

import androidx.appcompat.app.AppCompatActivity;
import com.xpinc.soma.toolbar.SomaToolbar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a&\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"enableToolbar", "", "Lcom/xpinc/soma/toolbar/SomaToolbar;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "title", "", "enabled", "", "widget_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SomaToolbarExtensionsKt {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public static /* synthetic */ void FlutterError(SomaToolbar somaToolbar, AppCompatActivity appCompatActivity, String str, boolean z, int i) {
        int i2 = 2 % 2;
        if ((i & 2) != 0) {
            int i3 = FlutterError + 39;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = "";
        }
        if ((i & 4) != 0) {
            int i5 = FlutterError + 73;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            z = true;
        }
        ColorUtilsCompanion(somaToolbar, appCompatActivity, str, z);
    }

    public static final void ColorUtilsCompanion(SomaToolbar somaToolbar, AppCompatActivity appCompatActivity, String str, boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaToolbar, "");
        Intrinsics.checkNotNullParameter(appCompatActivity, "");
        Intrinsics.checkNotNullParameter(str, "");
        somaToolbar.setTitle(str);
        appCompatActivity.setSupportActionBar(somaToolbar);
        SomaToolbar.setBackEnabled$default(somaToolbar, appCompatActivity, z, null, 4, null);
        int i4 = ColorUtilsCompanion + 7;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}
