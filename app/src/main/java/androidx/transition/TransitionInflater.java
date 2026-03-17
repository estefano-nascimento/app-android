package androidx.transition;

import android.content.Context;
import android.util.AttributeSet;
import androidx.collection.ArrayMap;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes6.dex */
public class TransitionInflater {
    private static final Class<?>[] ColorUtils = {Context.class, AttributeSet.class};
    private static final ArrayMap<String, Constructor<?>> ColorUtilsCompanion = new ArrayMap<>();
}
