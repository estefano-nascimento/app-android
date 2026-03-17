package androidx.core.content;

import android.content.LocusId;

/* JADX INFO: loaded from: classes2.dex */
public final class LocusIdCompat {
    private final LocusId FlutterError;
    private final String IsEnabledMessageCompanion;

    public final int hashCode() {
        String str = this.IsEnabledMessageCompanion;
        return (str == null ? 0 : str.hashCode()) + 31;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LocusIdCompat locusIdCompat = (LocusIdCompat) obj;
        String str = this.IsEnabledMessageCompanion;
        if (str == null) {
            return locusIdCompat.IsEnabledMessageCompanion == null;
        }
        return str.equals(locusIdCompat.IsEnabledMessageCompanion);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LocusIdCompat[");
        sb.append(IsEnabledMessageCompanion());
        sb.append("]");
        return sb.toString();
    }

    private String IsEnabledMessageCompanion() {
        int length = this.IsEnabledMessageCompanion.length();
        StringBuilder sb = new StringBuilder();
        sb.append(length);
        sb.append("_chars");
        return sb.toString();
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api29Impl {
        private Api29Impl() {
        }
    }

    public final LocusId ih_() {
        return this.FlutterError;
    }
}
