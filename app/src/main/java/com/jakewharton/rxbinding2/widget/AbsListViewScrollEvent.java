package com.jakewharton.rxbinding2.widget;

import android.widget.AbsListView;

/* JADX INFO: loaded from: classes10.dex */
public abstract class AbsListViewScrollEvent {
    public abstract AbsListView ColorUtils();

    public abstract int ColorUtilsCompanion();

    public abstract int FlutterError();

    public abstract int IsEnabledMessage();

    public abstract int IsEnabledMessageCompanion();

    public static AbsListViewScrollEvent IsEnabledMessageCompanion(AbsListView absListView, int i, int i2, int i3, int i4) {
        return new AutoValue_AbsListViewScrollEvent(absListView, i, i2, i3, i4);
    }

    AbsListViewScrollEvent() {
    }
}
