package androidx.paging;

import androidx.paging.PagedList;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Ljava/lang/ref/WeakReference;", "Landroidx/paging/PagedList$Callback;", "p0", "", "ColorUtils", "(Ljava/lang/ref/WeakReference;)Z"}, k = 3, mv = {1, 4, 2})
final class PagedList$removeWeakCallback$1 extends Lambda implements Function1<WeakReference<PagedList.Callback>, Boolean> {
    final /* synthetic */ PagedList.Callback $FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Boolean invoke(WeakReference<PagedList.Callback> weakReference) {
        return Boolean.valueOf(ColorUtils(weakReference));
    }

    public final boolean ColorUtils(WeakReference<PagedList.Callback> weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "");
        return weakReference.get() == null || weakReference.get() == this.$FlutterError;
    }
}
