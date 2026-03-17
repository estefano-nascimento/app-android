package com.facetec.sdk;

/* JADX INFO: loaded from: classes4.dex */
public enum FaceTecExitAnimationStyle {
    CIRCLE_FADE(0),
    RIPPLE_OUT(1),
    RIPPLE_IN(2),
    NONE(3);

    private final int b;

    public final int getValue() {
        return this.b;
    }

    FaceTecExitAnimationStyle(int i) {
        this.b = i;
    }
}
