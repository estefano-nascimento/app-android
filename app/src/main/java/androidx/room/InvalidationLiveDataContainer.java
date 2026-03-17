package androidx.room;

import androidx.view.LiveData;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
class InvalidationLiveDataContainer {
    final RoomDatabase ColorUtilsCompanion;
    final Set<LiveData> FlutterError = Collections.newSetFromMap(new IdentityHashMap());

    InvalidationLiveDataContainer(RoomDatabase roomDatabase) {
        this.ColorUtilsCompanion = roomDatabase;
    }
}
