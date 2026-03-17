package com.google.maps.android.geometry;

/* JADX INFO: loaded from: classes10.dex */
public class Point {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final double f226x;
    public final double y;

    public Point(double d, double d2) {
        this.f226x = d;
        this.y = d2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Point{x=");
        sb.append(this.f226x);
        sb.append(", y=");
        sb.append(this.y);
        sb.append('}');
        return sb.toString();
    }
}
