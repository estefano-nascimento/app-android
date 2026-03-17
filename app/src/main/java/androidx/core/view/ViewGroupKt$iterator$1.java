package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/core/view/ViewGroupKt$iterator$1;", "", "Landroid/view/View;", "", "hasNext", "()Z", "", ProductAction.ACTION_REMOVE, "()V", "", "ColorUtilsCompanion", "I", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ViewGroupKt$iterator$1 implements Iterator<View>, KMutableIterator {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;
    final /* synthetic */ ViewGroup IsEnabledMessage;

    ViewGroupKt$iterator$1(ViewGroup viewGroup) {
        this.IsEnabledMessage = viewGroup;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ View next() {
        ViewGroup viewGroup = this.IsEnabledMessage;
        int i = this.IsEnabledMessageCompanion;
        this.IsEnabledMessageCompanion = i + 1;
        View childAt = viewGroup.getChildAt(i);
        if (childAt != null) {
            return childAt;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.IsEnabledMessageCompanion < this.IsEnabledMessage.getChildCount();
    }

    @Override // java.util.Iterator
    public final void remove() {
        ViewGroup viewGroup = this.IsEnabledMessage;
        int i = this.IsEnabledMessageCompanion - 1;
        this.IsEnabledMessageCompanion = i;
        viewGroup.removeViewAt(i);
    }
}
