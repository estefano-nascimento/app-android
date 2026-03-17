package androidx.recyclerview.widget;

import androidx.recyclerview.widget.TileList;

/* JADX INFO: loaded from: classes6.dex */
interface ThreadUtil<T> {

    public interface BackgroundCallback<T> {
        void ColorUtils(int i, int i2);

        void ColorUtilsCompanion(TileList.Tile<T> tile);

        void FlutterError(int i);

        void IsEnabledMessage(int i, int i2, int i3, int i4, int i5);
    }

    public interface MainThreadCallback<T> {
        void ColorUtils(int i, TileList.Tile<T> tile);

        void FlutterError(int i, int i2);

        void IsEnabledMessage(int i, int i2);
    }
}
