package com.daimajia.swipe.implments;

import android.widget.BaseAdapter;
import android.widget.SpinnerAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.daimajia.swipe.SimpleSwipeListener;
import com.daimajia.swipe.SwipeLayout;
import com.daimajia.swipe.interfaces.SwipeAdapterInterface;
import com.daimajia.swipe.interfaces.SwipeItemMangerInterface;
import com.daimajia.swipe.util.Attributes;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public abstract class SwipeItemMangerImpl implements SwipeItemMangerInterface {
    protected BaseAdapter FlutterError;
    protected RecyclerView.Adapter WakelockPlusApi;
    private Attributes.Mode IsEnabledMessage = Attributes.Mode.Single;
    public final int ColorUtils = -1;
    protected int IsEnabledMessageCompanion = -1;
    protected Set<Integer> ColorUtilsCompanion = new HashSet();
    protected Set<SwipeLayout> ToggleMessageCompanion = new HashSet();

    public SwipeItemMangerImpl(BaseAdapter baseAdapter) {
        if (baseAdapter == null) {
            throw new IllegalArgumentException("Adapter can not be null");
        }
        if (!(baseAdapter instanceof SwipeItemMangerInterface)) {
            throw new IllegalArgumentException("adapter should implement the SwipeAdapterInterface");
        }
        this.FlutterError = baseAdapter;
    }

    public SwipeItemMangerImpl(RecyclerView.Adapter adapter) {
        if (adapter == null) {
            throw new IllegalArgumentException("Adapter can not be null");
        }
        if (!(adapter instanceof SwipeItemMangerInterface)) {
            throw new IllegalArgumentException("adapter should implement the SwipeAdapterInterface");
        }
        this.WakelockPlusApi = adapter;
    }

    public final int ColorUtils() {
        SpinnerAdapter spinnerAdapter = this.FlutterError;
        if (spinnerAdapter != null) {
            return ((SwipeAdapterInterface) spinnerAdapter).IsEnabledMessageCompanion();
        }
        Object obj = this.WakelockPlusApi;
        if (obj != null) {
            return ((SwipeAdapterInterface) obj).IsEnabledMessageCompanion();
        }
        return -1;
    }

    public final void IsEnabledMessage(SwipeLayout swipeLayout) {
        for (SwipeLayout swipeLayout2 : this.ToggleMessageCompanion) {
            if (swipeLayout2 != swipeLayout) {
                swipeLayout2.FlutterError();
            }
        }
    }

    public final boolean ColorUtils(int i) {
        if (this.IsEnabledMessage == Attributes.Mode.Multiple) {
            return this.ColorUtilsCompanion.contains(Integer.valueOf(i));
        }
        return this.IsEnabledMessageCompanion == i;
    }

    class ValueBox {
        OnLayoutListener ColorUtils;
        int FlutterError;
        SwipeMemory IsEnabledMessageCompanion;

        ValueBox(int i, SwipeMemory swipeMemory, OnLayoutListener onLayoutListener) {
            this.IsEnabledMessageCompanion = swipeMemory;
            this.ColorUtils = onLayoutListener;
            this.FlutterError = i;
        }
    }

    class OnLayoutListener implements SwipeLayout.OnLayout {
        int FlutterError;

        OnLayoutListener(int i) {
            this.FlutterError = i;
        }

        @Override // com.daimajia.swipe.SwipeLayout.OnLayout
        public final void IsEnabledMessage(SwipeLayout swipeLayout) {
            if (SwipeItemMangerImpl.this.ColorUtils(this.FlutterError)) {
                swipeLayout.IsEnabledMessage(false, false);
            } else {
                swipeLayout.IsEnabledMessageCompanion(false, false);
            }
        }
    }

    class SwipeMemory extends SimpleSwipeListener {
        int FlutterError;

        SwipeMemory(int i) {
            this.FlutterError = i;
        }

        @Override // com.daimajia.swipe.SimpleSwipeListener, com.daimajia.swipe.SwipeLayout.SwipeListener
        public final void IsEnabledMessage() {
            if (SwipeItemMangerImpl.this.IsEnabledMessage == Attributes.Mode.Multiple) {
                SwipeItemMangerImpl.this.ColorUtilsCompanion.remove(Integer.valueOf(this.FlutterError));
            } else {
                SwipeItemMangerImpl.this.IsEnabledMessageCompanion = -1;
            }
        }

        @Override // com.daimajia.swipe.SimpleSwipeListener, com.daimajia.swipe.SwipeLayout.SwipeListener
        public final void IsEnabledMessageCompanion(SwipeLayout swipeLayout) {
            if (SwipeItemMangerImpl.this.IsEnabledMessage == Attributes.Mode.Single) {
                SwipeItemMangerImpl.this.IsEnabledMessage(swipeLayout);
            }
        }

        @Override // com.daimajia.swipe.SimpleSwipeListener, com.daimajia.swipe.SwipeLayout.SwipeListener
        public final void IsEnabledMessage(SwipeLayout swipeLayout) {
            if (SwipeItemMangerImpl.this.IsEnabledMessage == Attributes.Mode.Multiple) {
                SwipeItemMangerImpl.this.ColorUtilsCompanion.add(Integer.valueOf(this.FlutterError));
                return;
            }
            SwipeItemMangerImpl.this.IsEnabledMessage(swipeLayout);
            SwipeItemMangerImpl.this.IsEnabledMessageCompanion = this.FlutterError;
        }
    }
}
