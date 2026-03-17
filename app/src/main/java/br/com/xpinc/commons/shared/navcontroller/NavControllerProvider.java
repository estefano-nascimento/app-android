package br.com.xpinc.commons.shared.navcontroller;

import androidx.appcompat.app.AppCompatActivity;
import androidx.view.Activity;
import androidx.view.NavController;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f"}, d2 = {"Lbr/com/xpinc/commons/shared/navcontroller/NavControllerProvider;", "", "", "p0", "<init>", "(I)V", "Landroidx/appcompat/app/AppCompatActivity;", "Lkotlin/reflect/KProperty;", "p1", "Landroidx/navigation/NavController;", "ColorUtils", "(Landroidx/appcompat/app/AppCompatActivity;Lkotlin/reflect/KProperty;)Landroidx/navigation/NavController;", "I"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NavControllerProvider {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final int ColorUtils;

    public NavControllerProvider(int i) {
        this.ColorUtils = i;
    }

    public final NavController ColorUtils(AppCompatActivity p0, KProperty<?> p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        NavController navControllerColorUtilsCompanion = Activity.ColorUtilsCompanion(p0, this.ColorUtils);
        int i4 = IsEnabledMessage + 79;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return navControllerColorUtilsCompanion;
        }
        throw null;
    }
}
