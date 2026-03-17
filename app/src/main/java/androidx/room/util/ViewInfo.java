package androidx.room.util;

/* JADX INFO: loaded from: classes6.dex */
public class ViewInfo {
    public final String IsEnabledMessage;
    public final String IsEnabledMessageCompanion;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ViewInfo viewInfo = (ViewInfo) obj;
        String str = this.IsEnabledMessage;
        if (str == null ? viewInfo.IsEnabledMessage == null : str.equals(viewInfo.IsEnabledMessage)) {
            String str2 = this.IsEnabledMessageCompanion;
            if (str2 != null) {
                if (str2.equals(viewInfo.IsEnabledMessageCompanion)) {
                    return true;
                }
            } else if (viewInfo.IsEnabledMessageCompanion == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.IsEnabledMessage;
        int iHashCode = str != null ? str.hashCode() : 0;
        String str2 = this.IsEnabledMessageCompanion;
        return (iHashCode * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ViewInfo{name='");
        sb.append(this.IsEnabledMessage);
        sb.append("', sql='");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append("'}");
        return sb.toString();
    }
}
