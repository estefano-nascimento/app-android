package com.qualtrics.digital;

/* JADX INFO: loaded from: classes10.dex */
class Divider implements Cloneable {
    String Color = "#00FFFFFF";

    Divider() {
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Divider m1240clone() {
        try {
            return (Divider) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }
}
