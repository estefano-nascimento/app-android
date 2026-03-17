package androidx.work;

import android.net.Uri;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ContentUriTriggers {
    public final Set<Trigger> IsEnabledMessageCompanion = new HashSet();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.IsEnabledMessageCompanion.equals(((ContentUriTriggers) obj).IsEnabledMessageCompanion);
    }

    public final int hashCode() {
        return this.IsEnabledMessageCompanion.hashCode();
    }

    public static final class Trigger {
        public final Uri ColorUtilsCompanion;
        public final boolean IsEnabledMessageCompanion;

        public Trigger(Uri uri, boolean z) {
            this.ColorUtilsCompanion = uri;
            this.IsEnabledMessageCompanion = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Trigger trigger = (Trigger) obj;
            return this.IsEnabledMessageCompanion == trigger.IsEnabledMessageCompanion && this.ColorUtilsCompanion.equals(trigger.ColorUtilsCompanion);
        }

        public final int hashCode() {
            return (this.ColorUtilsCompanion.hashCode() * 31) + (this.IsEnabledMessageCompanion ? 1 : 0);
        }
    }
}
