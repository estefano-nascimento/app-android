package androidx.compose.foundation.text2.input.internal.undo;

import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\b\n\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00020\u00030\u0001"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/undo/UndoManager$Companion$createSaver$1;", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/text2/input/internal/undo/UndoManager;", ""}, k = 1, mv = {1, 8, 0}, xi = 176)
public final class UndoManager$Companion$createSaver$1<T> implements Saver<UndoManager<T>, Object> {
    final /* synthetic */ Saver<T, Object> FlutterError;

    @Override // androidx.compose.runtime.saveable.Saver
    public final /* synthetic */ Object ColorUtils(SaverScope saverScope, Object obj) {
        UndoManager undoManager = (UndoManager) obj;
        Saver<T, Object> saver = this.FlutterError;
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        listCreateListBuilder.add(Integer.valueOf(undoManager.IsEnabledMessageCompanion));
        listCreateListBuilder.add(Integer.valueOf(undoManager.ColorUtils.size()));
        listCreateListBuilder.add(Integer.valueOf(undoManager.ColorUtilsCompanion.size()));
        SnapshotStateList snapshotStateList = undoManager.ColorUtils;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            listCreateListBuilder.add(saver.ColorUtils(saverScope, snapshotStateList.get(i)));
        }
        SnapshotStateList snapshotStateList2 = undoManager.ColorUtilsCompanion;
        int size2 = snapshotStateList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            listCreateListBuilder.add(saver.ColorUtils(saverScope, snapshotStateList2.get(i2)));
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    @Override // androidx.compose.runtime.saveable.Saver
    public final /* synthetic */ Object ColorUtils(Object obj) {
        Intrinsics.checkNotNull(obj, "");
        List list = (List) obj;
        int iIntValue = ((Number) list.get(0)).intValue();
        int iIntValue2 = ((Number) list.get(1)).intValue();
        int iIntValue3 = ((Number) list.get(2)).intValue();
        Saver<T, Object> saver = this.FlutterError;
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        int i = 3;
        while (i < iIntValue2 + 3) {
            T tColorUtils = saver.ColorUtils(list.get(i));
            Intrinsics.checkNotNull(tColorUtils);
            listCreateListBuilder.add(tColorUtils);
            i++;
        }
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        Saver<T, Object> saver2 = this.FlutterError;
        List listCreateListBuilder2 = CollectionsKt.createListBuilder();
        while (i < iIntValue2 + iIntValue3 + 3) {
            T tColorUtils2 = saver2.ColorUtils(list.get(i));
            Intrinsics.checkNotNull(tColorUtils2);
            listCreateListBuilder2.add(tColorUtils2);
            i++;
        }
        return new UndoManager(listBuild, CollectionsKt.build(listCreateListBuilder2), iIntValue);
    }
}
