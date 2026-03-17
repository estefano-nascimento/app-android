package com.xpinc.soma.utils;

import android.content.res.Resources;
import com.xpinc.soma.core.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/content/res/Resources;", "", "p0", "IsEnabledMessageCompanion", "(Landroid/content/res/Resources;Ljava/lang/String;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ResourcesExtensionKt {
    public static final String IsEnabledMessageCompanion(Resources resources, String str) {
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(str, "");
        int iHashCode = str.hashCode();
        if (iHashCode != -1078030475) {
            if (iHashCode != 107348) {
                if (iHashCode == 3202466 && str.equals("high")) {
                    String string = resources.getString(R.color.WakelockPlusApi);
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    return string;
                }
            } else if (str.equals("low")) {
                String string2 = resources.getString(R.color.WakelockPlusApiCompanion);
                Intrinsics.checkNotNullExpressionValue(string2, "");
                return string2;
            }
        } else if (str.equals("medium")) {
            String string3 = resources.getString(R.color.ToggleMessage);
            Intrinsics.checkNotNullExpressionValue(string3, "");
            return string3;
        }
        String string4 = resources.getString(R.color.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        return string4;
    }
}
