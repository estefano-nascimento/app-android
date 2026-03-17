package com.qualtrics.digital;

import android.graphics.Color;

/* JADX INFO: loaded from: classes10.dex */
public class QualtricsWebviewTheme {
    public static final int DEFAULT_ACTION_BAR_COLOR = Color.parseColor("#F5F5F5");
    private int a;
    private int b = DEFAULT_ACTION_BAR_COLOR;

    public QualtricsWebviewTheme(int i) {
        this.a = i;
    }

    public void setCloseButtonId(int i) {
        this.a = i;
    }

    public void setActionBarColor(int i) {
        this.b = i;
    }

    public int getCloseButtonId() {
        return this.a;
    }

    public int getActionBarColor() {
        return this.b;
    }
}
