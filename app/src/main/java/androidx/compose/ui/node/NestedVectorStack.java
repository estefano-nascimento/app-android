package androidx.compose.ui.node;

import androidx.compose.runtime.collection.MutableVector;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u0016\u0010\b\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R$\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n0\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/ui/node/NestedVectorStack;", "T", "", "<init>", "()V", "", "FlutterError", "[I", "ColorUtilsCompanion", "", "Landroidx/compose/runtime/collection/MutableVector;", "ColorUtils", "[Landroidx/compose/runtime/collection/MutableVector;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class NestedVectorStack<T> {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int[] ColorUtilsCompanion = new int[16];
    private MutableVector<T>[] ColorUtils = new MutableVector[16];
}
