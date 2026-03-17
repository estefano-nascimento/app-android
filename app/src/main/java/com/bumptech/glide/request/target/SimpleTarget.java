package com.bumptech.glide.request.target;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public abstract class SimpleTarget<Z> extends BaseTarget<Z> {
    private final int ColorUtils;
    private final int ColorUtilsCompanion;

    public SimpleTarget() {
        this((byte) 0);
    }

    private SimpleTarget(byte b) {
        this.ColorUtils = Integer.MIN_VALUE;
        this.ColorUtilsCompanion = Integer.MIN_VALUE;
    }
}
