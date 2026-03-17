package br.com.xp.shared.binding;

import androidx.recyclerview.widget.RecyclerView;
import androidx.view.MutableLiveData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/shared/binding/BindingAdapters$setRecyclerScrollStateChange$1;", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "Landroidx/recyclerview/widget/RecyclerView;", "p0", "", "p1", "", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BindingAdapters$setRecyclerScrollStateChange$1 extends RecyclerView.OnScrollListener {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    final /* synthetic */ MutableLiveData<Integer> FlutterError;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onScrollStateChanged(p0, p1);
        MutableLiveData<Integer> mutableLiveData = this.FlutterError;
        if (mutableLiveData != null) {
            int i4 = ColorUtilsCompanion + 39;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            mutableLiveData.setValue(Integer.valueOf(p1));
            if (i5 != 0) {
                int i6 = 9 / 0;
            }
        }
        int i7 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 != 0) {
            throw null;
        }
    }
}
