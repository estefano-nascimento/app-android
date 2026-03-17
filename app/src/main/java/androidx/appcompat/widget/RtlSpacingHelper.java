package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes2.dex */
class RtlSpacingHelper {
    int WakelockPlusApi = 0;
    int ToggleMessageCompanion = 0;
    int Messages_gKt = Integer.MIN_VALUE;
    int IsEnabledMessageCompanion = Integer.MIN_VALUE;
    int ColorUtilsCompanion = 0;
    int IsEnabledMessage = 0;
    boolean FlutterError = false;
    boolean ColorUtils = false;

    RtlSpacingHelper() {
    }

    public final void FlutterError(int i, int i2) {
        this.Messages_gKt = i;
        this.IsEnabledMessageCompanion = i2;
        this.ColorUtils = true;
        if (this.FlutterError) {
            if (i2 != Integer.MIN_VALUE) {
                this.WakelockPlusApi = i2;
            }
            if (i != Integer.MIN_VALUE) {
                this.ToggleMessageCompanion = i;
                return;
            }
            return;
        }
        if (i != Integer.MIN_VALUE) {
            this.WakelockPlusApi = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.ToggleMessageCompanion = i2;
        }
    }

    public final void IsEnabledMessageCompanion(int i, int i2) {
        this.ColorUtils = false;
        if (i != Integer.MIN_VALUE) {
            this.ColorUtilsCompanion = i;
            this.WakelockPlusApi = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.IsEnabledMessage = i2;
            this.ToggleMessageCompanion = i2;
        }
    }
}
