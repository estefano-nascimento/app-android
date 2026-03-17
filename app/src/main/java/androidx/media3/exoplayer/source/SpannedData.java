package androidx.media3.exoplayer.source;

import android.util.SparseArray;
import androidx.media3.common.util.Consumer;

/* JADX INFO: loaded from: classes6.dex */
final class SpannedData<V> {
    int ColorUtils;
    final SparseArray<V> ColorUtilsCompanion;
    final Consumer<V> IsEnabledMessageCompanion;

    static /* synthetic */ void ColorUtils() {
    }

    public SpannedData() {
        this(new Consumer() { // from class: androidx.media3.exoplayer.source.SpannedData$$ExternalSyntheticLambda0
            @Override // androidx.media3.common.util.Consumer
            public final void FlutterError(Object obj) {
                SpannedData.ColorUtils();
            }
        });
    }

    public SpannedData(Consumer<V> consumer) {
        this.ColorUtilsCompanion = new SparseArray<>();
        this.IsEnabledMessageCompanion = consumer;
        this.ColorUtils = -1;
    }

    public final V ColorUtilsCompanion(int i) {
        if (this.ColorUtils == -1) {
            this.ColorUtils = 0;
        }
        while (true) {
            int i2 = this.ColorUtils;
            if (i2 <= 0 || i >= this.ColorUtilsCompanion.keyAt(i2)) {
                break;
            }
            this.ColorUtils--;
        }
        while (this.ColorUtils < this.ColorUtilsCompanion.size() - 1 && i >= this.ColorUtilsCompanion.keyAt(this.ColorUtils + 1)) {
            this.ColorUtils++;
        }
        return this.ColorUtilsCompanion.valueAt(this.ColorUtils);
    }
}
