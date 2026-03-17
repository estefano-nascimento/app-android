package androidx.recyclerview.widget;

import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
public class SortedList<T> {

    public static abstract class Callback<T2> implements Comparator<T2>, ListUpdateCallback {
        public abstract void IsEnabledMessage(int i, int i2);

        @Override // java.util.Comparator
        public abstract int compare(T2 t2, T2 t22);

        public void IsEnabledMessage(int i, int i2, Object obj) {
            IsEnabledMessage(i, i2);
        }
    }

    public static class BatchedCallback<T2> extends Callback<T2> {
        final Callback<T2> FlutterError;
        private final BatchingListUpdateCallback IsEnabledMessageCompanion;

        @Override // androidx.recyclerview.widget.SortedList.Callback, java.util.Comparator
        public int compare(T2 t2, T2 t22) {
            return this.FlutterError.compare(t2, t22);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public final void FlutterError(int i, int i2) {
            this.IsEnabledMessageCompanion.FlutterError(i, i2);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public final void ColorUtilsCompanion(int i, int i2) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(i, i2);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback
        public final void IsEnabledMessage(int i, int i2) {
            this.IsEnabledMessageCompanion.IsEnabledMessage(i, i2, null);
        }

        @Override // androidx.recyclerview.widget.SortedList.Callback, androidx.recyclerview.widget.ListUpdateCallback
        public final void IsEnabledMessage(int i, int i2, Object obj) {
            this.IsEnabledMessageCompanion.IsEnabledMessage(i, i2, obj);
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public final void IsEnabledMessageCompanion(int i, int i2) {
            BatchingListUpdateCallback batchingListUpdateCallback = this.IsEnabledMessageCompanion;
            batchingListUpdateCallback.ColorUtilsCompanion();
            batchingListUpdateCallback.ColorUtils.IsEnabledMessageCompanion(i, i2);
        }
    }
}
