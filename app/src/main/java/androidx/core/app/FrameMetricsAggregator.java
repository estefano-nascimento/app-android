package androidx.core.app;

import android.app.Activity;
import android.os.Build;
import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;
import android.view.Window$OnFrameMetricsAvailableListener;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class FrameMetricsAggregator {
    private final FrameMetricsBaseImpl IsEnabledMessageCompanion;

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface MetricType {
    }

    public FrameMetricsAggregator() {
        this((byte) 0);
    }

    private FrameMetricsAggregator(byte b) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.IsEnabledMessageCompanion = new FrameMetricsApi24Impl(1);
        } else {
            this.IsEnabledMessageCompanion = new FrameMetricsBaseImpl();
        }
    }

    static class FrameMetricsBaseImpl {
        FrameMetricsBaseImpl() {
        }
    }

    static class FrameMetricsApi24Impl extends FrameMetricsBaseImpl {
        int ColorUtilsCompanion;
        SparseIntArray[] IsEnabledMessageCompanion = new SparseIntArray[9];
        private final ArrayList<WeakReference<Activity>> FlutterError = new ArrayList<>();
        Window$OnFrameMetricsAvailableListener ColorUtils = new Window$OnFrameMetricsAvailableListener() { // from class: androidx.core.app.FrameMetricsAggregator.FrameMetricsApi24Impl.1
            public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
                if ((FrameMetricsApi24Impl.this.ColorUtilsCompanion & 1) != 0) {
                    FrameMetricsApi24Impl frameMetricsApi24Impl = FrameMetricsApi24Impl.this;
                    frameMetricsApi24Impl.ColorUtilsCompanion(frameMetricsApi24Impl.IsEnabledMessageCompanion[0], frameMetrics.getMetric(8));
                }
                if ((FrameMetricsApi24Impl.this.ColorUtilsCompanion & 2) != 0) {
                    FrameMetricsApi24Impl frameMetricsApi24Impl2 = FrameMetricsApi24Impl.this;
                    frameMetricsApi24Impl2.ColorUtilsCompanion(frameMetricsApi24Impl2.IsEnabledMessageCompanion[1], frameMetrics.getMetric(1));
                }
                if ((FrameMetricsApi24Impl.this.ColorUtilsCompanion & 4) != 0) {
                    FrameMetricsApi24Impl frameMetricsApi24Impl3 = FrameMetricsApi24Impl.this;
                    frameMetricsApi24Impl3.ColorUtilsCompanion(frameMetricsApi24Impl3.IsEnabledMessageCompanion[2], frameMetrics.getMetric(3));
                }
                if ((FrameMetricsApi24Impl.this.ColorUtilsCompanion & 8) != 0) {
                    FrameMetricsApi24Impl frameMetricsApi24Impl4 = FrameMetricsApi24Impl.this;
                    frameMetricsApi24Impl4.ColorUtilsCompanion(frameMetricsApi24Impl4.IsEnabledMessageCompanion[3], frameMetrics.getMetric(4));
                }
                if ((FrameMetricsApi24Impl.this.ColorUtilsCompanion & 16) != 0) {
                    FrameMetricsApi24Impl frameMetricsApi24Impl5 = FrameMetricsApi24Impl.this;
                    frameMetricsApi24Impl5.ColorUtilsCompanion(frameMetricsApi24Impl5.IsEnabledMessageCompanion[4], frameMetrics.getMetric(5));
                }
                if ((FrameMetricsApi24Impl.this.ColorUtilsCompanion & 64) != 0) {
                    FrameMetricsApi24Impl frameMetricsApi24Impl6 = FrameMetricsApi24Impl.this;
                    frameMetricsApi24Impl6.ColorUtilsCompanion(frameMetricsApi24Impl6.IsEnabledMessageCompanion[6], frameMetrics.getMetric(7));
                }
                if ((FrameMetricsApi24Impl.this.ColorUtilsCompanion & 32) != 0) {
                    FrameMetricsApi24Impl frameMetricsApi24Impl7 = FrameMetricsApi24Impl.this;
                    frameMetricsApi24Impl7.ColorUtilsCompanion(frameMetricsApi24Impl7.IsEnabledMessageCompanion[5], frameMetrics.getMetric(6));
                }
                if ((FrameMetricsApi24Impl.this.ColorUtilsCompanion & 128) != 0) {
                    FrameMetricsApi24Impl frameMetricsApi24Impl8 = FrameMetricsApi24Impl.this;
                    frameMetricsApi24Impl8.ColorUtilsCompanion(frameMetricsApi24Impl8.IsEnabledMessageCompanion[7], frameMetrics.getMetric(0));
                }
                if ((FrameMetricsApi24Impl.this.ColorUtilsCompanion & 256) != 0) {
                    FrameMetricsApi24Impl frameMetricsApi24Impl9 = FrameMetricsApi24Impl.this;
                    frameMetricsApi24Impl9.ColorUtilsCompanion(frameMetricsApi24Impl9.IsEnabledMessageCompanion[8], frameMetrics.getMetric(2));
                }
            }
        };

        FrameMetricsApi24Impl(int i) {
            this.ColorUtilsCompanion = i;
        }

        void ColorUtilsCompanion(SparseIntArray sparseIntArray, long j) {
            if (sparseIntArray != null) {
                int i = (int) ((500000 + j) / 1000000);
                if (j >= 0) {
                    sparseIntArray.put(i, sparseIntArray.get(i) + 1);
                }
            }
        }
    }
}
