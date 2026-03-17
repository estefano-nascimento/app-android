package androidx.recyclerview.widget;

import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.recyclerview.widget.ThreadUtil;
import androidx.recyclerview.widget.TileList;

/* JADX INFO: loaded from: classes6.dex */
public class AsyncListUtil<T> {
    final Class<T> ArtificialStackFrames;
    final DataCallback<T> ColorUtils;
    int ColorUtilsCompanion;
    final ThreadUtil.BackgroundCallback<T> FlutterError;
    final ViewCallback ICustomTabsCallbackDefault;
    boolean IsEnabledMessage;
    int IsEnabledMessageCompanion;
    int Messages_gKt;
    final ThreadUtil.MainThreadCallback<T> ToggleMessage;
    int ToggleMessageCompanion;
    final SparseIntArray WakelockPlusApi;
    final int WakelockPlusApiCodec;
    final int[] WakelockPlusApiCompanion;
    final int[] WakelockPlusApiCompanionExternalSyntheticLambda0;
    final TileList<T> WakelockPlusApiCompanionExternalSyntheticLambda1;
    final int[] WakelockPlusApiCompanioncodec2;

    public static abstract class DataCallback<T> {
        public abstract int IsEnabledMessage();
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.AsyncListUtil$1, reason: invalid class name */
    class AnonymousClass1 implements ThreadUtil.MainThreadCallback<T> {
        final /* synthetic */ AsyncListUtil IsEnabledMessageCompanion;

        /* JADX WARN: Removed duplicated region for block: B:29:0x007f  */
        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void FlutterError(int r10, int r11) {
            /*
                Method dump skipped, instruction units count: 203
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AsyncListUtil.AnonymousClass1.FlutterError(int, int):void");
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        public final void ColorUtils(int i, TileList.Tile<T> tile) {
            TileList.Tile<T> tile2;
            if (i != this.IsEnabledMessageCompanion.ToggleMessageCompanion) {
                this.IsEnabledMessageCompanion.FlutterError.ColorUtilsCompanion(tile);
                return;
            }
            TileList<T> tileList = this.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int iIndexOfKey = tileList.FlutterError.indexOfKey(tile.ColorUtils);
            if (iIndexOfKey < 0) {
                tileList.FlutterError.put(tile.ColorUtils, tile);
                tile2 = null;
            } else {
                TileList.Tile<T> tileValueAt = tileList.FlutterError.valueAt(iIndexOfKey);
                tileList.FlutterError.setValueAt(iIndexOfKey, tile);
                if (tileList.ColorUtilsCompanion == tileValueAt) {
                    tileList.ColorUtilsCompanion = tile;
                }
                tile2 = tileValueAt;
            }
            if (tile2 != null) {
                int i2 = tile2.ColorUtils;
                this.IsEnabledMessageCompanion.FlutterError.ColorUtilsCompanion(tile2);
            }
            int i3 = tile.ColorUtils;
            int i4 = tile.IsEnabledMessage;
            int i5 = 0;
            while (i5 < this.IsEnabledMessageCompanion.WakelockPlusApi.size()) {
                int iKeyAt = this.IsEnabledMessageCompanion.WakelockPlusApi.keyAt(i5);
                if (tile.ColorUtils > iKeyAt || iKeyAt >= i3 + i4) {
                    i5++;
                } else {
                    this.IsEnabledMessageCompanion.WakelockPlusApi.removeAt(i5);
                    ViewCallback viewCallback = this.IsEnabledMessageCompanion.ICustomTabsCallbackDefault;
                }
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        public final void IsEnabledMessage(int i, int i2) {
            if (i == this.IsEnabledMessageCompanion.ToggleMessageCompanion) {
                TileList<T> tileList = this.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1;
                TileList.Tile<T> tile = tileList.FlutterError.get(i2);
                if (tileList.ColorUtilsCompanion == tile) {
                    tileList.ColorUtilsCompanion = null;
                }
                tileList.FlutterError.delete(i2);
                if (tile == null) {
                    return;
                }
                this.IsEnabledMessageCompanion.FlutterError.ColorUtilsCompanion(tile);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.AsyncListUtil$2, reason: invalid class name */
    class AnonymousClass2 implements ThreadUtil.BackgroundCallback<T> {
        private int ColorUtils;
        final /* synthetic */ AsyncListUtil ColorUtilsCompanion;
        private int FlutterError;
        final SparseBooleanArray IsEnabledMessage;
        private int IsEnabledMessageCompanion;
        private TileList.Tile<T> WakelockPlusApi;
        private int WakelockPlusApiCompanion;

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        public final void FlutterError(int i) {
            this.IsEnabledMessageCompanion = i;
            this.IsEnabledMessage.clear();
            this.FlutterError = this.ColorUtilsCompanion.ColorUtils.IsEnabledMessage();
            this.ColorUtilsCompanion.ToggleMessage.FlutterError(this.IsEnabledMessageCompanion, this.FlutterError);
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        public final void IsEnabledMessage(int i, int i2, int i3, int i4, int i5) {
            if (i > i2) {
                return;
            }
            int i6 = i - (i % this.ColorUtilsCompanion.WakelockPlusApiCodec);
            int i7 = i2 - (i2 % this.ColorUtilsCompanion.WakelockPlusApiCodec);
            this.ColorUtils = i3 - (i3 % this.ColorUtilsCompanion.WakelockPlusApiCodec);
            int i8 = i4 - (i4 % this.ColorUtilsCompanion.WakelockPlusApiCodec);
            this.WakelockPlusApiCompanion = i8;
            if (i5 == 1) {
                IsEnabledMessageCompanion(this.ColorUtils, i7, i5, true);
                IsEnabledMessageCompanion(i7 + this.ColorUtilsCompanion.WakelockPlusApiCodec, this.WakelockPlusApiCompanion, i5, false);
            } else {
                IsEnabledMessageCompanion(i6, i8, i5, false);
                IsEnabledMessageCompanion(this.ColorUtils, i6 - this.ColorUtilsCompanion.WakelockPlusApiCodec, i5, true);
            }
        }

        private void IsEnabledMessageCompanion(int i, int i2, int i3, boolean z) {
            int i4 = i;
            while (i4 <= i2) {
                this.ColorUtilsCompanion.FlutterError.ColorUtils(z ? (i2 + i) - i4 : i4, i3);
                i4 += this.ColorUtilsCompanion.WakelockPlusApiCodec;
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        public final void ColorUtils(int i, int i2) {
            if (this.IsEnabledMessage.get(i)) {
                return;
            }
            TileList.Tile<T> tile = this.WakelockPlusApi;
            if (tile != null) {
                this.WakelockPlusApi = tile.IsEnabledMessageCompanion;
            } else {
                tile = new TileList.Tile<>(this.ColorUtilsCompanion.ArtificialStackFrames, this.ColorUtilsCompanion.WakelockPlusApiCodec);
            }
            tile.ColorUtils = i;
            tile.IsEnabledMessage = Math.min(this.ColorUtilsCompanion.WakelockPlusApiCodec, this.FlutterError - tile.ColorUtils);
            DataCallback<T> dataCallback = this.ColorUtilsCompanion.ColorUtils;
            T[] tArr = tile.ColorUtilsCompanion;
            int i3 = tile.ColorUtils;
            int i4 = tile.IsEnabledMessage;
            DataCallback<T> dataCallback2 = this.ColorUtilsCompanion.ColorUtils;
            while (this.IsEnabledMessage.size() >= 10) {
                int iKeyAt = this.IsEnabledMessage.keyAt(0);
                SparseBooleanArray sparseBooleanArray = this.IsEnabledMessage;
                int iKeyAt2 = sparseBooleanArray.keyAt(sparseBooleanArray.size() - 1);
                int i5 = this.ColorUtils - iKeyAt;
                int i6 = iKeyAt2 - this.WakelockPlusApiCompanion;
                if (i5 > 0 && (i5 >= i6 || i2 == 2)) {
                    this.IsEnabledMessage.delete(iKeyAt);
                    this.ColorUtilsCompanion.ToggleMessage.IsEnabledMessage(this.IsEnabledMessageCompanion, iKeyAt);
                } else {
                    if (i6 <= 0 || (i5 >= i6 && i2 != 1)) {
                        break;
                    }
                    this.IsEnabledMessage.delete(iKeyAt2);
                    this.ColorUtilsCompanion.ToggleMessage.IsEnabledMessage(this.IsEnabledMessageCompanion, iKeyAt2);
                }
            }
            this.IsEnabledMessage.put(tile.ColorUtils, true);
            this.ColorUtilsCompanion.ToggleMessage.ColorUtils(this.IsEnabledMessageCompanion, tile);
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        public final void ColorUtilsCompanion(TileList.Tile<T> tile) {
            DataCallback<T> dataCallback = this.ColorUtilsCompanion.ColorUtils;
            T[] tArr = tile.ColorUtilsCompanion;
            int i = tile.IsEnabledMessage;
            tile.IsEnabledMessageCompanion = this.WakelockPlusApi;
            this.WakelockPlusApi = tile;
        }
    }

    public static abstract class ViewCallback {
        public static void IsEnabledMessage(int[] iArr, int[] iArr2, int i) {
            int i2 = iArr[1];
            int i3 = iArr[0];
            int i4 = (i2 - i3) + 1;
            int i5 = i4 / 2;
            iArr2[0] = i3 - (i == 1 ? i4 : i5);
            if (i != 2) {
                i4 = i5;
            }
            iArr2[1] = i2 + i4;
        }
    }
}
