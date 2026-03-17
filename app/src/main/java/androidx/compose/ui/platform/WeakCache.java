package androidx.compose.ui.platform;

import androidx.compose.runtime.collection.MutableVector;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R \u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/ui/platform/WeakCache;", "T", "", "<init>", "()V", "Ljava/lang/ref/ReferenceQueue;", "FlutterError", "Ljava/lang/ref/ReferenceQueue;", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/collection/MutableVector;", "Ljava/lang/ref/Reference;", "ColorUtils", "Landroidx/compose/runtime/collection/MutableVector;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WeakCache<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final MutableVector<Reference<T>> IsEnabledMessage = new MutableVector<>(new Reference[16]);

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final ReferenceQueue<T> IsEnabledMessageCompanion = new ReferenceQueue<>();
}
