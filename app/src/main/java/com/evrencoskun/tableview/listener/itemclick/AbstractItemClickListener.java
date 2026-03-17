package com.evrencoskun.tableview.listener.itemclick;

import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.evrencoskun.tableview.ITableView;
import com.evrencoskun.tableview.adapter.recyclerview.CellRecyclerView;
import com.evrencoskun.tableview.handler.SelectionHandler;
import com.evrencoskun.tableview.listener.ITableViewListener;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractItemClickListener implements RecyclerView.OnItemTouchListener {
    protected SelectionHandler ColorUtils;
    private ITableViewListener ColorUtilsCompanion;
    protected ITableView FlutterError;
    protected GestureDetector IsEnabledMessage;
    protected CellRecyclerView IsEnabledMessageCompanion;

    protected abstract boolean ColorUtils(MotionEvent motionEvent);

    protected abstract void IsEnabledMessage(MotionEvent motionEvent);

    protected abstract boolean IsEnabledMessage(RecyclerView recyclerView, MotionEvent motionEvent);

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final void IsEnabledMessageCompanion(MotionEvent motionEvent) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final void IsEnabledMessageCompanion(boolean z) {
    }

    public AbstractItemClickListener(CellRecyclerView cellRecyclerView, ITableView iTableView) {
        this.IsEnabledMessageCompanion = cellRecyclerView;
        this.FlutterError = iTableView;
        this.ColorUtils = iTableView.WakelockPlusApiCodec();
        this.IsEnabledMessage = new GestureDetector(this.IsEnabledMessageCompanion.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.evrencoskun.tableview.listener.itemclick.AbstractItemClickListener.1
            MotionEvent IsEnabledMessage;

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                AbstractItemClickListener abstractItemClickListener = AbstractItemClickListener.this;
                return abstractItemClickListener.IsEnabledMessage(abstractItemClickListener.IsEnabledMessageCompanion, motionEvent);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                return AbstractItemClickListener.this.ColorUtils(motionEvent);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
                MotionEvent motionEvent2 = this.IsEnabledMessage;
                if (motionEvent2 == null || Math.abs(motionEvent2.getRawX() - motionEvent.getRawX()) >= 20.0f || Math.abs(this.IsEnabledMessage.getRawY() - motionEvent.getRawY()) >= 20.0f) {
                    return;
                }
                AbstractItemClickListener.this.IsEnabledMessage(motionEvent);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                this.IsEnabledMessage = motionEvent;
                return false;
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final boolean ColorUtilsCompanion(RecyclerView recyclerView, MotionEvent motionEvent) {
        this.IsEnabledMessage.onTouchEvent(motionEvent);
        return false;
    }

    protected final ITableViewListener IsEnabledMessageCompanion() {
        if (this.ColorUtilsCompanion == null) {
            this.ColorUtilsCompanion = this.FlutterError.ArtificialStackFrames();
        }
        return this.ColorUtilsCompanion;
    }
}
