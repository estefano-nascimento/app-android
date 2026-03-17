package androidx.work.impl.constraints;

/* JADX INFO: loaded from: classes2.dex */
public class NetworkState {
    public boolean ColorUtilsCompanion;
    public boolean FlutterError;
    public boolean IsEnabledMessage;
    public boolean IsEnabledMessageCompanion;

    public NetworkState(boolean z, boolean z2, boolean z3, boolean z4) {
        this.ColorUtilsCompanion = z;
        this.IsEnabledMessage = z2;
        this.FlutterError = z3;
        this.IsEnabledMessageCompanion = z4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NetworkState)) {
            return false;
        }
        NetworkState networkState = (NetworkState) obj;
        return this.ColorUtilsCompanion == networkState.ColorUtilsCompanion && this.IsEnabledMessage == networkState.IsEnabledMessage && this.FlutterError == networkState.FlutterError && this.IsEnabledMessageCompanion == networkState.IsEnabledMessageCompanion;
    }

    public String toString() {
        return String.format("[ Connected=%b Validated=%b Metered=%b NotRoaming=%b ]", Boolean.valueOf(this.ColorUtilsCompanion), Boolean.valueOf(this.IsEnabledMessage), Boolean.valueOf(this.FlutterError), Boolean.valueOf(this.IsEnabledMessageCompanion));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public int hashCode() {
        ?? r0 = this.ColorUtilsCompanion;
        int i = r0;
        if (this.IsEnabledMessage) {
            i = r0 + 16;
        }
        int i2 = i;
        if (this.FlutterError) {
            i2 = i + 256;
        }
        return this.IsEnabledMessageCompanion ? i2 + 4096 : i2;
    }
}
