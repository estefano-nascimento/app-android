package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Key {
    public static int ColorUtils = -1;
    HashMap<String, ConstraintAttribute> ColorUtilsCompanion;
    String FlutterError;
    int IsEnabledMessage;
    int IsEnabledMessageCompanion;
    protected int ToggleMessage;

    abstract void ColorUtils(Context context, AttributeSet attributeSet);

    public abstract void FlutterError(HashMap<String, SplineSet> map);

    public void IsEnabledMessage(HashMap<String, Integer> map) {
    }

    abstract void IsEnabledMessageCompanion(HashSet<String> hashSet);

    public Key() {
        int i = ColorUtils;
        this.IsEnabledMessage = i;
        this.IsEnabledMessageCompanion = i;
        this.FlutterError = null;
    }
}
