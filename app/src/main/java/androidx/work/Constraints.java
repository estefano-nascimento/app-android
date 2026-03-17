package androidx.work;

import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public final class Constraints {
    public static final Constraints ColorUtils = new Constraints(new Builder());
    public ContentUriTriggers ColorUtilsCompanion;
    public boolean FlutterError;
    public NetworkType IsEnabledMessage;
    public boolean IsEnabledMessageCompanion;
    public long ToggleMessage;
    public boolean ToggleMessageCompanion;
    public boolean WakelockPlusApi;
    public long WakelockPlusApiCompanion;

    public static final class Builder {
        boolean ColorUtilsCompanion = false;
        boolean FlutterError = false;
        public NetworkType IsEnabledMessage = NetworkType.NOT_REQUIRED;
        boolean ColorUtils = false;
        boolean WakelockPlusApi = false;
        long ToggleMessage = -1;
        long ToggleMessageCompanion = -1;
        ContentUriTriggers IsEnabledMessageCompanion = new ContentUriTriggers();
    }

    public Constraints() {
        this.IsEnabledMessage = NetworkType.NOT_REQUIRED;
        this.ToggleMessage = -1L;
        this.WakelockPlusApiCompanion = -1L;
        this.ColorUtilsCompanion = new ContentUriTriggers();
    }

    public Constraints(Builder builder) {
        this.IsEnabledMessage = NetworkType.NOT_REQUIRED;
        this.ToggleMessage = -1L;
        this.WakelockPlusApiCompanion = -1L;
        this.ColorUtilsCompanion = new ContentUriTriggers();
        this.IsEnabledMessageCompanion = builder.ColorUtilsCompanion;
        this.WakelockPlusApi = builder.FlutterError;
        this.IsEnabledMessage = builder.IsEnabledMessage;
        this.FlutterError = builder.ColorUtils;
        this.ToggleMessageCompanion = builder.WakelockPlusApi;
        if (Build.VERSION.SDK_INT >= 24) {
            this.ColorUtilsCompanion = builder.IsEnabledMessageCompanion;
            this.ToggleMessage = builder.ToggleMessage;
            this.WakelockPlusApiCompanion = builder.ToggleMessageCompanion;
        }
    }

    public Constraints(Constraints constraints) {
        this.IsEnabledMessage = NetworkType.NOT_REQUIRED;
        this.ToggleMessage = -1L;
        this.WakelockPlusApiCompanion = -1L;
        this.ColorUtilsCompanion = new ContentUriTriggers();
        this.IsEnabledMessageCompanion = constraints.IsEnabledMessageCompanion;
        this.WakelockPlusApi = constraints.WakelockPlusApi;
        this.IsEnabledMessage = constraints.IsEnabledMessage;
        this.FlutterError = constraints.FlutterError;
        this.ToggleMessageCompanion = constraints.ToggleMessageCompanion;
        this.ColorUtilsCompanion = constraints.ColorUtilsCompanion;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Constraints constraints = (Constraints) obj;
        if (this.IsEnabledMessageCompanion == constraints.IsEnabledMessageCompanion && this.WakelockPlusApi == constraints.WakelockPlusApi && this.FlutterError == constraints.FlutterError && this.ToggleMessageCompanion == constraints.ToggleMessageCompanion && this.ToggleMessage == constraints.ToggleMessage && this.WakelockPlusApiCompanion == constraints.WakelockPlusApiCompanion && this.IsEnabledMessage == constraints.IsEnabledMessage) {
            return this.ColorUtilsCompanion.equals(constraints.ColorUtilsCompanion);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessage.hashCode();
        boolean z = this.IsEnabledMessageCompanion;
        boolean z2 = this.WakelockPlusApi;
        boolean z3 = this.FlutterError;
        boolean z4 = this.ToggleMessageCompanion;
        long j = this.ToggleMessage;
        long j2 = this.WakelockPlusApiCompanion;
        ContentUriTriggers contentUriTriggers = this.ColorUtilsCompanion;
        return (((((((((((((iHashCode * 31) + (z ? 1 : 0)) * 31) + (z2 ? 1 : 0)) * 31) + (z3 ? 1 : 0)) * 31) + (z4 ? 1 : 0)) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31) + contentUriTriggers.hashCode();
    }
}
