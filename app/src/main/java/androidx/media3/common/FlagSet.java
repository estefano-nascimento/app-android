package androidx.media3.common;

import android.util.SparseBooleanArray;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes6.dex */
public final class FlagSet {
    public final SparseBooleanArray IsEnabledMessage;

    public static final class Builder {
        public boolean ColorUtils;
        public final SparseBooleanArray ColorUtilsCompanion = new SparseBooleanArray();
    }

    public /* synthetic */ FlagSet(SparseBooleanArray sparseBooleanArray, byte b) {
        this(sparseBooleanArray);
    }

    private FlagSet(SparseBooleanArray sparseBooleanArray) {
        this.IsEnabledMessage = sparseBooleanArray;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlagSet)) {
            return false;
        }
        FlagSet flagSet = (FlagSet) obj;
        if (Util.ToggleMessage >= 24) {
            return this.IsEnabledMessage.equals(flagSet.IsEnabledMessage);
        }
        if (this.IsEnabledMessage.size() != flagSet.IsEnabledMessage.size()) {
            return false;
        }
        for (int i = 0; i < this.IsEnabledMessage.size(); i++) {
            Assertions.ColorUtilsCompanion(i, this.IsEnabledMessage.size());
            int iKeyAt = this.IsEnabledMessage.keyAt(i);
            Assertions.ColorUtilsCompanion(i, flagSet.IsEnabledMessage.size());
            if (iKeyAt != flagSet.IsEnabledMessage.keyAt(i)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        if (Util.ToggleMessage >= 24) {
            return this.IsEnabledMessage.hashCode();
        }
        int size = this.IsEnabledMessage.size();
        for (int i = 0; i < this.IsEnabledMessage.size(); i++) {
            Assertions.ColorUtilsCompanion(i, this.IsEnabledMessage.size());
            size = (size * 31) + this.IsEnabledMessage.keyAt(i);
        }
        return size;
    }
}
