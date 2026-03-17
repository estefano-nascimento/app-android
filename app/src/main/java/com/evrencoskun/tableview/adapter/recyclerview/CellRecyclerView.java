package com.evrencoskun.tableview.adapter.recyclerview;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.evrencoskun.tableview.R;
import com.evrencoskun.tableview.listener.scroll.HorizontalRecyclerViewListener;
import com.evrencoskun.tableview.listener.scroll.VerticalRecyclerViewListener;

/* JADX INFO: loaded from: classes4.dex */
public class CellRecyclerView extends RecyclerView {
    public int ColorUtilsCompanion;
    public int FlutterError;
    public boolean IsEnabledMessage;
    private boolean IsEnabledMessageCompanion;

    public CellRecyclerView(Context context) {
        super(context);
        this.ColorUtilsCompanion = 0;
        this.FlutterError = 0;
        this.IsEnabledMessage = true;
        this.IsEnabledMessageCompanion = true;
        setHasFixedSize(false);
        setNestedScrollingEnabled(false);
        setItemViewCacheSize(context.getResources().getInteger(R.integer.FlutterError));
        setDrawingCacheEnabled(true);
        setDrawingCacheQuality(1048576);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrolled(int i, int i2) {
        this.ColorUtilsCompanion += i;
        this.FlutterError += i2;
        super.onScrolled(i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void addOnScrollListener(RecyclerView.OnScrollListener onScrollListener) {
        if (onScrollListener instanceof HorizontalRecyclerViewListener) {
            if (!this.IsEnabledMessage) {
                return;
            } else {
                this.IsEnabledMessage = false;
            }
        } else if (onScrollListener instanceof VerticalRecyclerViewListener) {
            if (!this.IsEnabledMessageCompanion) {
                return;
            } else {
                this.IsEnabledMessageCompanion = false;
            }
        }
        super.addOnScrollListener(onScrollListener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void removeOnScrollListener(RecyclerView.OnScrollListener onScrollListener) {
        if (onScrollListener instanceof HorizontalRecyclerViewListener) {
            if (this.IsEnabledMessage) {
                return;
            } else {
                this.IsEnabledMessage = true;
            }
        } else if (onScrollListener instanceof VerticalRecyclerViewListener) {
            if (this.IsEnabledMessageCompanion) {
                return;
            } else {
                this.IsEnabledMessageCompanion = true;
            }
        }
        super.removeOnScrollListener(onScrollListener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public boolean fling(int i, int i2) {
        return super.fling(i, i2);
    }
}
