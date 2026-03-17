package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes2.dex */
public class BatchingListUpdateCallback implements ListUpdateCallback {
    final ListUpdateCallback ColorUtils;
    int ColorUtilsCompanion = 0;
    int IsEnabledMessageCompanion = -1;
    int IsEnabledMessage = -1;
    Object FlutterError = null;

    public BatchingListUpdateCallback(ListUpdateCallback listUpdateCallback) {
        this.ColorUtils = listUpdateCallback;
    }

    public final void ColorUtilsCompanion() {
        int i = this.ColorUtilsCompanion;
        if (i == 0) {
            return;
        }
        if (i == 1) {
            this.ColorUtils.FlutterError(this.IsEnabledMessageCompanion, this.IsEnabledMessage);
        } else if (i == 2) {
            this.ColorUtils.ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.IsEnabledMessage);
        } else if (i == 3) {
            this.ColorUtils.IsEnabledMessage(this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.FlutterError);
        }
        this.FlutterError = null;
        this.ColorUtilsCompanion = 0;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void FlutterError(int i, int i2) {
        int i3;
        if (this.ColorUtilsCompanion == 1 && i >= (i3 = this.IsEnabledMessageCompanion)) {
            int i4 = this.IsEnabledMessage;
            if (i <= i3 + i4) {
                this.IsEnabledMessage = i4 + i2;
                this.IsEnabledMessageCompanion = Math.min(i, i3);
                return;
            }
        }
        ColorUtilsCompanion();
        this.IsEnabledMessageCompanion = i;
        this.IsEnabledMessage = i2;
        this.ColorUtilsCompanion = 1;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void ColorUtilsCompanion(int i, int i2) {
        int i3;
        if (this.ColorUtilsCompanion == 2 && (i3 = this.IsEnabledMessageCompanion) >= i && i3 <= i + i2) {
            this.IsEnabledMessage += i2;
            this.IsEnabledMessageCompanion = i;
        } else {
            ColorUtilsCompanion();
            this.IsEnabledMessageCompanion = i;
            this.IsEnabledMessage = i2;
            this.ColorUtilsCompanion = 2;
        }
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void IsEnabledMessageCompanion(int i, int i2) {
        ColorUtilsCompanion();
        this.ColorUtils.IsEnabledMessageCompanion(i, i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void IsEnabledMessage(int i, int i2, Object obj) {
        int i3;
        int i4;
        int i5;
        if (this.ColorUtilsCompanion == 3 && i <= (i4 = this.IsEnabledMessage + (i3 = this.IsEnabledMessageCompanion)) && (i5 = i + i2) >= i3 && this.FlutterError == obj) {
            this.IsEnabledMessageCompanion = Math.min(i, i3);
            this.IsEnabledMessage = Math.max(i4, i5) - this.IsEnabledMessageCompanion;
            return;
        }
        ColorUtilsCompanion();
        this.IsEnabledMessageCompanion = i;
        this.IsEnabledMessage = i2;
        this.FlutterError = obj;
        this.ColorUtilsCompanion = 3;
    }
}
