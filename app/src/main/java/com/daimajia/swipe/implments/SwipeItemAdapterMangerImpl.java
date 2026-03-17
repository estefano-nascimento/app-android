package com.daimajia.swipe.implments;

import android.view.View;
import android.widget.BaseAdapter;
import com.daimajia.swipe.SwipeLayout;
import com.daimajia.swipe.implments.SwipeItemMangerImpl;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes9.dex */
public class SwipeItemAdapterMangerImpl extends SwipeItemMangerImpl {
    protected BaseAdapter IsEnabledMessage;

    public SwipeItemAdapterMangerImpl(BaseAdapter baseAdapter) {
        super(baseAdapter);
        this.IsEnabledMessage = baseAdapter;
    }

    public final void FlutterError(View view, int i) {
        int iColorUtils = ColorUtils();
        SwipeItemMangerImpl.OnLayoutListener onLayoutListener = new SwipeItemMangerImpl.OnLayoutListener(i);
        SwipeLayout swipeLayout = (SwipeLayout) view.findViewById(iColorUtils);
        if (swipeLayout == null) {
            throw new IllegalStateException("can not find SwipeLayout in target view");
        }
        SwipeItemMangerImpl.SwipeMemory swipeMemory = new SwipeItemMangerImpl.SwipeMemory(i);
        swipeLayout.IsEnabledMessage.add(swipeMemory);
        if (swipeLayout.FlutterError == null) {
            swipeLayout.FlutterError = new ArrayList();
        }
        swipeLayout.FlutterError.add(onLayoutListener);
        swipeLayout.setTag(iColorUtils, new SwipeItemMangerImpl.ValueBox(i, swipeMemory, onLayoutListener));
        this.ToggleMessageCompanion.add(swipeLayout);
    }

    public final void ColorUtilsCompanion(View view, int i) {
        int iColorUtils = ColorUtils();
        SwipeLayout swipeLayout = (SwipeLayout) view.findViewById(iColorUtils);
        if (swipeLayout == null) {
            throw new IllegalStateException("can not find SwipeLayout in target view");
        }
        SwipeItemMangerImpl.ValueBox valueBox = (SwipeItemMangerImpl.ValueBox) swipeLayout.getTag(iColorUtils);
        valueBox.IsEnabledMessageCompanion.FlutterError = i;
        valueBox.ColorUtils.FlutterError = i;
        valueBox.FlutterError = i;
    }
}
