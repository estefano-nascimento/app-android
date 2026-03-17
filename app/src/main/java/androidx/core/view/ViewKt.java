package androidx.core.view;

import android.view.View;
import android.view.ViewParent;
import kotlin.Metadata;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u001b\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00008G¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/View;", "Lkotlin/sequences/Sequence;", "Landroid/view/ViewParent;", "IsEnabledMessage", "(Landroid/view/View;)Lkotlin/sequences/Sequence;", "FlutterError"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ViewKt {
    public static final Sequence<ViewParent> IsEnabledMessage(View view) {
        return SequencesKt.generateSequence(view.getParent(), ViewKt$ancestors$1.IsEnabledMessage);
    }
}
