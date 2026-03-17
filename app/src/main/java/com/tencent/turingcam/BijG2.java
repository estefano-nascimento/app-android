package com.tencent.turingcam;

import android.content.Context;

/* JADX INFO: loaded from: classes10.dex */
public final class BijG2 implements akdmq {
    public akdmq a;

    public static BijG2 b() {
        return ShGzN.a;
    }

    @Override // com.tencent.turingcam.akdmq
    public final void a(Context context) {
        this.a.a(context);
    }

    public BijG2() {
        this.a = new i3cNc();
    }

    @Override // com.tencent.turingcam.akdmq
    public final void a(String str, String str2, String str3) {
        this.a.a(str, str2, str3);
    }

    @Override // com.tencent.turingcam.akdmq
    public final void a(String str, long j) {
        this.a.a(str, j);
    }

    @Override // com.tencent.turingcam.akdmq
    public final void a() {
        this.a.a();
    }

    public static class ShGzN {
        public static final BijG2 a = new BijG2();
    }
}
