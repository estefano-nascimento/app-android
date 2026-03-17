package org.slf4j.helpers;

import java.util.Iterator;
import java.util.List;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes11.dex */
public class BasicMarker implements Marker {
    private static String ColorUtils = ", ";
    private static String FlutterError = " ]";
    private static String IsEnabledMessage = "[ ";
    private List<Marker> ColorUtilsCompanion;
    private final String IsEnabledMessageCompanion;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof Marker)) {
            return this.IsEnabledMessageCompanion.equals(((Marker) obj).IsEnabledMessageCompanion());
        }
        return false;
    }

    public int hashCode() {
        return this.IsEnabledMessageCompanion.hashCode();
    }

    public String toString() {
        if (this.ColorUtilsCompanion.size() <= 0) {
            return this.IsEnabledMessageCompanion;
        }
        Iterator<Marker> it = this.ColorUtilsCompanion.iterator();
        StringBuilder sb = new StringBuilder(this.IsEnabledMessageCompanion);
        sb.append(' ');
        sb.append(IsEnabledMessage);
        while (it.hasNext()) {
            sb.append(it.next().IsEnabledMessageCompanion());
            if (it.hasNext()) {
                sb.append(ColorUtils);
            }
        }
        sb.append(FlutterError);
        return sb.toString();
    }

    @Override // org.slf4j.Marker
    public final String IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
