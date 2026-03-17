package br.com.xpinc.stock.commonsui.databinding;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class XpViewCalendarBinding extends ViewDataBinding {
    public final ItemDaysHeaderBinding IsEnabledMessage;
    public final RecyclerView IsEnabledMessageCompanion;

    protected XpViewCalendarBinding(Object obj, View view, RecyclerView recyclerView, ItemDaysHeaderBinding itemDaysHeaderBinding) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = recyclerView;
        this.IsEnabledMessage = itemDaysHeaderBinding;
    }
}
