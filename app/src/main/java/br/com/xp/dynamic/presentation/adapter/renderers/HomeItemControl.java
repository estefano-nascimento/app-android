package br.com.xp.dynamic.presentation.adapter.renderers;

import androidx.view.MutableLiveData;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00078'X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/HomeItemControl;", "", "", "action", "", "onActionSelected", "(Ljava/lang/String;)V", "Landroidx/lifecycle/MutableLiveData;", "", "getDisplayedChild", "()Landroidx/lifecycle/MutableLiveData;", "displayedChild"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface HomeItemControl {
    MutableLiveData<Integer> getDisplayedChild();

    void onActionSelected(String action);
}
