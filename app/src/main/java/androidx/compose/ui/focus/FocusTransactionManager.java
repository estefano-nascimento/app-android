package androidx.compose.ui.focus;

import androidx.compose.runtime.collection.MutableVector;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\u0007\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Landroidx/compose/ui/focus/FocusTransactionManager;", "", "<init>", "()V", "Landroidx/compose/runtime/collection/MutableVector;", "Lkotlin/Function0;", "", "ColorUtils", "Landroidx/compose/runtime/collection/MutableVector;", "IsEnabledMessage", "", "IsEnabledMessageCompanion", "Z", "", "Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/focus/FocusStateImpl;", "ColorUtilsCompanion", "Ljava/util/Map;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FocusTransactionManager {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private boolean ColorUtils;
    final Map<FocusTargetNode, FocusStateImpl> ColorUtilsCompanion = new LinkedHashMap();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableVector<Function0<Unit>> IsEnabledMessage = new MutableVector<>(new Function0[16]);

    public static final /* synthetic */ void FlutterError(FocusTransactionManager focusTransactionManager) {
        for (FocusTargetNode focusTargetNode : focusTransactionManager.ColorUtilsCompanion.keySet()) {
            FocusStateImpl focusStateImpl = FocusTargetNodeKt.IsEnabledMessage(focusTargetNode).ColorUtilsCompanion.get(focusTargetNode);
            if (focusStateImpl == null) {
                throw new IllegalStateException("committing a node that was not updated in the current transaction".toString());
            }
            focusTargetNode.ColorUtils = focusStateImpl;
        }
        focusTransactionManager.ColorUtilsCompanion.clear();
        focusTransactionManager.ColorUtils = false;
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(FocusTransactionManager focusTransactionManager) {
        MutableVector<Function0<Unit>> mutableVector = focusTransactionManager.IsEnabledMessage;
        int i = mutableVector.ColorUtils;
        if (i > 0) {
            Function0<Unit>[] function0Arr = mutableVector.IsEnabledMessage;
            int i2 = 0;
            do {
                function0Arr[i2].invoke();
                i2++;
            } while (i2 < i);
        }
        focusTransactionManager.IsEnabledMessage.FlutterError();
        focusTransactionManager.ColorUtilsCompanion.clear();
        focusTransactionManager.ColorUtils = false;
    }
}
