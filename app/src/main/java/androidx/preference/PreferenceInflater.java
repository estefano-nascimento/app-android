package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import java.lang.reflect.Constructor;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
class PreferenceInflater {
    private static final Class<?>[] ColorUtils = {Context.class, AttributeSet.class};
    private static final HashMap<String, Constructor<?>> IsEnabledMessage = new HashMap<>();
}
