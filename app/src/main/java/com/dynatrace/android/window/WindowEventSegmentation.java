package com.dynatrace.android.window;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class WindowEventSegmentation {
    private final List<OnKeyEventListener> keyEventListeners;
    private final List<OnTouchEventListener> touchEventListeners;

    public List<OnKeyEventListener> getKeyEventListeners() {
        return this.keyEventListeners;
    }

    public List<OnTouchEventListener> getTouchEventListeners() {
        return this.touchEventListeners;
    }

    public WindowEventSegmentation(List<OnTouchEventListener> list, List<OnKeyEventListener> list2) {
        this.touchEventListeners = Collections.unmodifiableList(list);
        this.keyEventListeners = Collections.unmodifiableList(list2);
    }
}
