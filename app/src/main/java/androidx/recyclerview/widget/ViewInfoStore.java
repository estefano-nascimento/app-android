package androidx.recyclerview.widget;

import androidx.collection.LongSparseArray;
import androidx.collection.LongSparseArrayKt;
import androidx.collection.SimpleArrayMap;
import androidx.core.util.Pools;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
class ViewInfoStore {
    final SimpleArrayMap<RecyclerView.ViewHolder, InfoRecord> ColorUtils = new SimpleArrayMap<>();
    final LongSparseArray<RecyclerView.ViewHolder> ColorUtilsCompanion = new LongSparseArray<>();

    interface ProcessCallback {
        void ColorUtilsCompanion(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2);

        void FlutterError(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2);

        void IsEnabledMessageCompanion(RecyclerView.ViewHolder viewHolder);

        void IsEnabledMessageCompanion(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2);
    }

    ViewInfoStore() {
    }

    final void ColorUtils(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo) {
        InfoRecord infoRecordIsEnabledMessage = this.ColorUtils.get(viewHolder);
        if (infoRecordIsEnabledMessage == null) {
            infoRecordIsEnabledMessage = InfoRecord.IsEnabledMessage();
            this.ColorUtils.put(viewHolder, infoRecordIsEnabledMessage);
        }
        infoRecordIsEnabledMessage.FlutterError = itemHolderInfo;
        infoRecordIsEnabledMessage.IsEnabledMessageCompanion |= 4;
    }

    final boolean ColorUtilsCompanion(RecyclerView.ViewHolder viewHolder) {
        InfoRecord infoRecord = this.ColorUtils.get(viewHolder);
        return (infoRecord == null || (infoRecord.IsEnabledMessageCompanion & 1) == 0) ? false : true;
    }

    final RecyclerView.ItemAnimator.ItemHolderInfo ColorUtilsCompanion(RecyclerView.ViewHolder viewHolder, int i) {
        InfoRecord infoRecordValueAt;
        RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo;
        int iIndexOfKey = this.ColorUtils.indexOfKey(viewHolder);
        if (iIndexOfKey < 0 || (infoRecordValueAt = this.ColorUtils.valueAt(iIndexOfKey)) == null || (infoRecordValueAt.IsEnabledMessageCompanion & i) == 0) {
            return null;
        }
        infoRecordValueAt.IsEnabledMessageCompanion &= ~i;
        if (i == 4) {
            itemHolderInfo = infoRecordValueAt.FlutterError;
        } else if (i == 8) {
            itemHolderInfo = infoRecordValueAt.ColorUtilsCompanion;
        } else {
            throw new IllegalArgumentException("Must provide flag PRE or POST");
        }
        if ((infoRecordValueAt.IsEnabledMessageCompanion & 12) == 0) {
            this.ColorUtils.removeAt(iIndexOfKey);
            InfoRecord.IsEnabledMessageCompanion(infoRecordValueAt);
        }
        return itemHolderInfo;
    }

    final void IsEnabledMessageCompanion(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo) {
        InfoRecord infoRecordIsEnabledMessage = this.ColorUtils.get(viewHolder);
        if (infoRecordIsEnabledMessage == null) {
            infoRecordIsEnabledMessage = InfoRecord.IsEnabledMessage();
            this.ColorUtils.put(viewHolder, infoRecordIsEnabledMessage);
        }
        infoRecordIsEnabledMessage.ColorUtilsCompanion = itemHolderInfo;
        infoRecordIsEnabledMessage.IsEnabledMessageCompanion |= 8;
    }

    final void IsEnabledMessageCompanion(RecyclerView.ViewHolder viewHolder) {
        InfoRecord infoRecordIsEnabledMessage = this.ColorUtils.get(viewHolder);
        if (infoRecordIsEnabledMessage == null) {
            infoRecordIsEnabledMessage = InfoRecord.IsEnabledMessage();
            this.ColorUtils.put(viewHolder, infoRecordIsEnabledMessage);
        }
        infoRecordIsEnabledMessage.IsEnabledMessageCompanion |= 1;
    }

    final void ColorUtils(RecyclerView.ViewHolder viewHolder) {
        int iIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage() - 1;
        while (true) {
            if (iIsEnabledMessage < 0) {
                break;
            }
            if (viewHolder == this.ColorUtilsCompanion.FlutterError(iIsEnabledMessage)) {
                LongSparseArray<RecyclerView.ViewHolder> longSparseArray = this.ColorUtilsCompanion;
                if (longSparseArray.IsEnabledMessageCompanion[iIsEnabledMessage] != LongSparseArrayKt.ColorUtilsCompanion) {
                    longSparseArray.IsEnabledMessageCompanion[iIsEnabledMessage] = LongSparseArrayKt.ColorUtilsCompanion;
                    longSparseArray.IsEnabledMessage = true;
                }
            } else {
                iIsEnabledMessage--;
            }
        }
        InfoRecord infoRecordRemove = this.ColorUtils.remove(viewHolder);
        if (infoRecordRemove != null) {
            InfoRecord.IsEnabledMessageCompanion(infoRecordRemove);
        }
    }

    static void ColorUtilsCompanion() {
        InfoRecord.IsEnabledMessageCompanion();
    }

    static class InfoRecord {
        static Pools.Pool<InfoRecord> ColorUtils = new Pools.SimplePool(20);
        RecyclerView.ItemAnimator.ItemHolderInfo ColorUtilsCompanion;
        RecyclerView.ItemAnimator.ItemHolderInfo FlutterError;
        int IsEnabledMessageCompanion;

        private InfoRecord() {
        }

        static InfoRecord IsEnabledMessage() {
            InfoRecord infoRecordAcquire = ColorUtils.acquire();
            return infoRecordAcquire == null ? new InfoRecord() : infoRecordAcquire;
        }

        static void IsEnabledMessageCompanion(InfoRecord infoRecord) {
            infoRecord.IsEnabledMessageCompanion = 0;
            infoRecord.FlutterError = null;
            infoRecord.ColorUtilsCompanion = null;
            ColorUtils.release(infoRecord);
        }

        static void IsEnabledMessageCompanion() {
            while (ColorUtils.acquire() != null) {
            }
        }
    }
}
