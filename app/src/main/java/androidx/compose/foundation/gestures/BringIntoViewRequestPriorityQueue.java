package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.ContentInViewNode;
import androidx.compose.runtime.collection.MutableVector;
import kotlin.Metadata;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue;", "", "<init>", "()V", "", "p0", "", "ColorUtilsCompanion", "(Ljava/lang/Throwable;)V", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/foundation/gestures/ContentInViewNode$Request;", "IsEnabledMessage", "Landroidx/compose/runtime/collection/MutableVector;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BringIntoViewRequestPriorityQueue {
    public static final int ColorUtilsCompanion = MutableVector.IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final MutableVector<ContentInViewNode.Request> ColorUtilsCompanion = new MutableVector<>(new ContentInViewNode.Request[16]);

    public final void ColorUtilsCompanion(Throwable p0) {
        MutableVector<ContentInViewNode.Request> mutableVector = this.ColorUtilsCompanion;
        int i = mutableVector.ColorUtils;
        CancellableContinuation[] cancellableContinuationArr = new CancellableContinuation[i];
        for (int i2 = 0; i2 < i; i2++) {
            cancellableContinuationArr[i2] = mutableVector.IsEnabledMessage[i2].ColorUtilsCompanion();
        }
        for (int i3 = 0; i3 < i; i3++) {
            cancellableContinuationArr[i3].IsEnabledMessageCompanion(p0);
        }
        if (this.ColorUtilsCompanion.ColorUtils != 0) {
            throw new IllegalStateException("uncancelled requests present".toString());
        }
    }
}
