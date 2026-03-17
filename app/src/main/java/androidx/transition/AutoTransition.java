package androidx.transition;

import android.content.Context;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes2.dex */
public class AutoTransition extends TransitionSet {
    public AutoTransition() {
        ColorUtils();
    }

    public AutoTransition(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ColorUtils();
    }

    private void ColorUtils() {
        ColorUtils(1);
        IsEnabledMessageCompanion(new Fade(2)).IsEnabledMessageCompanion(new ChangeBounds()).IsEnabledMessageCompanion(new Fade(1));
    }
}
