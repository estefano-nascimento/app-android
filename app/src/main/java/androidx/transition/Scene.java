package androidx.transition;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public class Scene {
    private Runnable ColorUtils;
    private ViewGroup ColorUtilsCompanion;

    static void IsEnabledMessageCompanion(ViewGroup viewGroup) {
        viewGroup.setTag(R.id.ToggleMessage, null);
    }

    public static Scene FlutterError(ViewGroup viewGroup) {
        return (Scene) viewGroup.getTag(R.id.ToggleMessage);
    }

    public final void ColorUtils() {
        Runnable runnable;
        if (((Scene) this.ColorUtilsCompanion.getTag(R.id.ToggleMessage)) != this || (runnable = this.ColorUtils) == null) {
            return;
        }
        runnable.run();
    }
}
