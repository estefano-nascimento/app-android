package androidx.emoji2.text;

import android.os.Build;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
class EmojiExclusions {
    private EmojiExclusions() {
    }

    static Set<int[]> IsEnabledMessage() {
        if (Build.VERSION.SDK_INT >= 34) {
            return EmojiExclusions_Api34.ColorUtils();
        }
        return EmojiExclusions_Reflections.ColorUtilsCompanion();
    }

    static class EmojiExclusions_Api34 {
        private EmojiExclusions_Api34() {
        }

        static Set<int[]> ColorUtils() {
            return EmojiExclusions_Reflections.ColorUtilsCompanion();
        }
    }

    static class EmojiExclusions_Reflections {
        private EmojiExclusions_Reflections() {
        }

        static Set<int[]> ColorUtilsCompanion() {
            try {
                Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", new Class[0]).invoke(null, new Object[0]);
                if (objInvoke == null) {
                    return Collections.emptySet();
                }
                Set<int[]> set = (Set) objInvoke;
                Iterator<int[]> it = set.iterator();
                while (it.hasNext()) {
                    if (!(it.next() instanceof int[])) {
                        return Collections.emptySet();
                    }
                }
                return set;
            } catch (Throwable unused) {
                return Collections.emptySet();
            }
        }
    }
}
