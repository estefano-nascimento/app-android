package com.google.firebase.auth.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.auth.ActionCodeInfo;

/* JADX INFO: loaded from: classes10.dex */
public final class zzo extends ActionCodeInfo {
    public zzo(String str) {
        this.email = Preconditions.checkNotEmpty(str);
    }
}
