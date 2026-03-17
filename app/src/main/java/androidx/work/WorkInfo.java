package androidx.work;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class WorkInfo {
    private int ColorUtils;
    private Data ColorUtilsCompanion;
    private State FlutterError;
    private UUID IsEnabledMessage;
    private Data IsEnabledMessageCompanion;
    private Set<String> WakelockPlusApi;

    public enum State {
        ENQUEUED,
        RUNNING,
        SUCCEEDED,
        FAILED,
        BLOCKED,
        CANCELLED
    }

    public WorkInfo(UUID uuid, State state, Data data, List<String> list, Data data2, int i) {
        this.IsEnabledMessage = uuid;
        this.FlutterError = state;
        this.IsEnabledMessageCompanion = data;
        this.WakelockPlusApi = new HashSet(list);
        this.ColorUtilsCompanion = data2;
        this.ColorUtils = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        WorkInfo workInfo = (WorkInfo) obj;
        if (this.ColorUtils == workInfo.ColorUtils && this.IsEnabledMessage.equals(workInfo.IsEnabledMessage) && this.FlutterError == workInfo.FlutterError && this.IsEnabledMessageCompanion.equals(workInfo.IsEnabledMessageCompanion) && this.WakelockPlusApi.equals(workInfo.WakelockPlusApi)) {
            return this.ColorUtilsCompanion.equals(workInfo.ColorUtilsCompanion);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessage.hashCode();
        int iHashCode2 = this.FlutterError.hashCode();
        int iHashCode3 = this.IsEnabledMessageCompanion.hashCode();
        return (((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + this.WakelockPlusApi.hashCode()) * 31) + this.ColorUtilsCompanion.hashCode()) * 31) + this.ColorUtils;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WorkInfo{mId='");
        sb.append(this.IsEnabledMessage);
        sb.append("', mState=");
        sb.append(this.FlutterError);
        sb.append(", mOutputData=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", mTags=");
        sb.append(this.WakelockPlusApi);
        sb.append(", mProgress=");
        sb.append(this.ColorUtilsCompanion);
        sb.append('}');
        return sb.toString();
    }
}
