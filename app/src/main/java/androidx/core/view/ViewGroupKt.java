package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0003\u0010\u0004\"\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005*\u00020\u00008G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005*\u00020\u00008G¢\u0006\u0006\u001a\u0004\b\b\u0010\u0007"}, d2 = {"Landroid/view/ViewGroup;", "", "Landroid/view/View;", "FlutterError", "(Landroid/view/ViewGroup;)Ljava/util/Iterator;", "Lkotlin/sequences/Sequence;", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup;)Lkotlin/sequences/Sequence;", "IsEnabledMessage", "ColorUtils"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ViewGroupKt {
    public static final Iterator<View> FlutterError(ViewGroup viewGroup) {
        return new ViewGroupKt$iterator$1(viewGroup);
    }

    public static final Sequence<View> IsEnabledMessageCompanion(final ViewGroup viewGroup) {
        return new Sequence<View>() { // from class: androidx.core.view.ViewGroupKt$children$1
            @Override // kotlin.sequences.Sequence
            public final Iterator<View> iterator() {
                return ViewGroupKt.FlutterError(viewGroup);
            }
        };
    }

    public static final Sequence<View> IsEnabledMessage(final ViewGroup viewGroup) {
        return new Sequence<View>() { // from class: androidx.core.view.ViewGroupKt$special$$inlined$Sequence$1
            @Override // kotlin.sequences.Sequence
            public final Iterator<View> iterator() {
                return new TreeIterator(ViewGroupKt.IsEnabledMessageCompanion(viewGroup).iterator(), new Function1<View, Iterator<? extends View>>() { // from class: androidx.core.view.ViewGroupKt$descendants$1$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                    public final Iterator<View> invoke(View view) {
                        ViewGroup viewGroup2 = view instanceof ViewGroup ? (ViewGroup) view : null;
                        if (viewGroup2 != null) {
                            return ViewGroupKt.IsEnabledMessageCompanion(viewGroup2).iterator();
                        }
                        return null;
                    }
                });
            }
        };
    }
}
