package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes5.dex */
final class zzkk extends IllegalArgumentException {
    zzkk(int i, int i2) {
        StringBuilder sb = new StringBuilder("Unpaired surrogate at index ");
        sb.append(i);
        sb.append(" of ");
        sb.append(i2);
        super(sb.toString());
    }
}
