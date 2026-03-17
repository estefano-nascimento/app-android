package androidx.recyclerview.widget;

import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ListAdapter<T, VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {
    public final AsyncListDiffer<T> ColorUtils;
    private final AsyncListDiffer.ListListener<T> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ListAdapter$1 */
    class AnonymousClass1 implements AsyncListDiffer.ListListener<T> {
        AnonymousClass1() {
        }
    }

    public ListAdapter(DiffUtil.ItemCallback<T> itemCallback) {
        AnonymousClass1 anonymousClass1 = new AsyncListDiffer.ListListener<T>() { // from class: androidx.recyclerview.widget.ListAdapter.1
            AnonymousClass1() {
            }
        };
        this.IsEnabledMessageCompanion = anonymousClass1;
        AsyncListDiffer<T> asyncListDiffer = new AsyncListDiffer<>(new AdapterListUpdateCallback(this), new AsyncDifferConfig.Builder(itemCallback).IsEnabledMessageCompanion());
        this.ColorUtils = asyncListDiffer;
        asyncListDiffer.IsEnabledMessageCompanion.add(anonymousClass1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.ColorUtils.Messages_gKt.size();
    }
}
