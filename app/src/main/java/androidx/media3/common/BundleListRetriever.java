package androidx.media3.common;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes6.dex */
public final class BundleListRetriever extends Binder {
    private static final int ColorUtilsCompanion;
    private final ImmutableList<Bundle> IsEnabledMessage;

    static {
        ColorUtilsCompanion = Util.ToggleMessage >= 30 ? IBinder.getSuggestedMaxIpcSizeBytes() : com.appsamurai.storyly.exoplayer2.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
    }

    @Override // android.os.Binder
    protected final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        if (parcel2 == null) {
            return false;
        }
        int size = this.IsEnabledMessage.size();
        int i3 = parcel.readInt();
        while (i3 < size && parcel2.dataSize() < ColorUtilsCompanion) {
            parcel2.writeInt(1);
            parcel2.writeBundle(this.IsEnabledMessage.get(i3));
            i3++;
        }
        parcel2.writeInt(i3 < size ? 2 : 0);
        return true;
    }
}
