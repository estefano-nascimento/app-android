package androidx.room.util;

import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class FtsTableInfo {
    private static final String[] ColorUtils = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};
    public final String ColorUtilsCompanion;
    public final Set<String> FlutterError;
    public final Set<String> IsEnabledMessage;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        FtsTableInfo ftsTableInfo = (FtsTableInfo) obj;
        String str = this.ColorUtilsCompanion;
        if (str == null ? ftsTableInfo.ColorUtilsCompanion != null : !str.equals(ftsTableInfo.ColorUtilsCompanion)) {
            return false;
        }
        Set<String> set = this.IsEnabledMessage;
        if (set == null ? ftsTableInfo.IsEnabledMessage != null : !set.equals(ftsTableInfo.IsEnabledMessage)) {
            return false;
        }
        Set<String> set2 = this.FlutterError;
        Set<String> set3 = ftsTableInfo.FlutterError;
        return set2 != null ? set2.equals(set3) : set3 == null;
    }

    public int hashCode() {
        String str = this.ColorUtilsCompanion;
        int iHashCode = str != null ? str.hashCode() : 0;
        Set<String> set = this.IsEnabledMessage;
        int iHashCode2 = set != null ? set.hashCode() : 0;
        Set<String> set2 = this.FlutterError;
        return (((iHashCode * 31) + iHashCode2) * 31) + (set2 != null ? set2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FtsTableInfo{name='");
        sb.append(this.ColorUtilsCompanion);
        sb.append("', columns=");
        sb.append(this.IsEnabledMessage);
        sb.append(", options=");
        sb.append(this.FlutterError);
        sb.append('}');
        return sb.toString();
    }
}
