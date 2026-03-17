package com.evrencoskun.tableview.adapter;

import android.view.View;
import android.view.ViewGroup;
import com.evrencoskun.tableview.ITableView;
import com.evrencoskun.tableview.adapter.recyclerview.holder.AbstractViewHolder;

/* JADX INFO: loaded from: classes4.dex */
public interface ITableAdapter<CH, RH, C> {
    AbstractViewHolder ColorUtils(ViewGroup viewGroup);

    AbstractViewHolder ColorUtilsCompanion(ViewGroup viewGroup);

    void ColorUtilsCompanion(AbstractViewHolder abstractViewHolder, CH ch);

    void ColorUtilsCompanion(AbstractViewHolder abstractViewHolder, C c, int i);

    int FlutterError(int i);

    View FlutterError(ViewGroup viewGroup);

    int IsEnabledMessage(int i);

    AbstractViewHolder IsEnabledMessage(ViewGroup viewGroup);

    int IsEnabledMessageCompanion(int i);

    ITableView IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(AbstractViewHolder abstractViewHolder, RH rh, int i);
}
