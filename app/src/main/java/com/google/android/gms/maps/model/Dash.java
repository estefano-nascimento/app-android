package com.google.android.gms.maps.model;

/* JADX INFO: loaded from: classes9.dex */
public final class Dash extends PatternItem {
    public final float length;

    public Dash(float f) {
        super(0, Float.valueOf(Math.max(f, 0.0f)));
        this.length = Math.max(f, 0.0f);
    }

    @Override // com.google.android.gms.maps.model.PatternItem
    public final String toString() {
        float f = this.length;
        StringBuilder sb = new StringBuilder("[Dash: length=");
        sb.append(f);
        sb.append("]");
        return sb.toString();
    }
}
