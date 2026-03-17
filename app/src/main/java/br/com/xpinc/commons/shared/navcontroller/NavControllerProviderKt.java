package br.com.xpinc.commons.shared.navcontroller;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/appcompat/app/AppCompatActivity;", "", "p0", "Lbr/com/xpinc/commons/shared/navcontroller/NavControllerProvider;", "ColorUtilsCompanion", "(Landroidx/appcompat/app/AppCompatActivity;I)Lbr/com/xpinc/commons/shared/navcontroller/NavControllerProvider;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class NavControllerProviderKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final NavControllerProvider ColorUtilsCompanion(AppCompatActivity appCompatActivity, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(appCompatActivity, "");
        NavControllerProvider navControllerProvider = new NavControllerProvider(i);
        int i3 = FlutterError + 19;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return navControllerProvider;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
