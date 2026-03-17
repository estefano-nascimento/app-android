package br.com.xpinc.mobile.commons.extensions;

import android.os.Bundle;
import androidx.core.os.BundleKt;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\b\u001a\u00020\u0007*\u00020\u00032\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", "", "", "Landroid/os/Bundle;", "ColorUtilsCompanion", "(Ljava/util/Map;)Landroid/os/Bundle;", "p0", "", "IsEnabledMessage", "(Landroid/os/Bundle;Ljava/util/Map;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BundleExtensionsKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    private static Bundle ColorUtilsCompanion(Map<String, ? extends Object> map) {
        Bundle bundleColorUtils;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            Pair[] pairArr = (Pair[]) MapsKt.toList(map).toArray(new Pair[1]);
            bundleColorUtils = BundleKt.ColorUtils((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            Pair[] pairArr2 = (Pair[]) MapsKt.toList(map).toArray(new Pair[0]);
            bundleColorUtils = BundleKt.ColorUtils((Pair[]) Arrays.copyOf(pairArr2, pairArr2.length));
        }
        int i3 = ColorUtils + 109;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 70 / 0;
        }
        return bundleColorUtils;
    }

    public static final void IsEnabledMessage(Bundle bundle, Map<String, ? extends Object> map) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        Intrinsics.checkNotNullParameter(map, "");
        bundle.putAll(ColorUtilsCompanion(map));
        int i4 = ColorUtils + 23;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
