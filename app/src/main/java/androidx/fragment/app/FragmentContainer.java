package androidx.fragment.app;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class FragmentContainer {
    public abstract View ColorUtilsCompanion(int i);

    public abstract boolean ColorUtilsCompanion();

    @Deprecated
    public static Fragment ColorUtils(Context context, String str) {
        return Fragment.instantiate(context, str, null);
    }
}
