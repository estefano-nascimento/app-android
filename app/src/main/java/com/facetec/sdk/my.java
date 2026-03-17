package com.facetec.sdk;

import android.os.Process;
import java.io.IOException;
import java.nio.charset.Charset;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class my {
    public static int a;
    public static int c;

    public long a() throws IOException {
        return -1L;
    }

    @Nullable
    public abstract mr c();

    public abstract void d(pj pjVar) throws IOException;

    public static my c(@Nullable mr mrVar, String str) {
        Charset charsetD = nh.a;
        if (mrVar != null && (charsetD = mrVar.d()) == null) {
            charsetD = nh.a;
            StringBuilder sb = new StringBuilder();
            sb.append(mrVar);
            sb.append("; charset=utf-8");
            mrVar = mr.d(sb.toString());
        }
        return b(mrVar, str.getBytes(charsetD));
    }

    public static my b(@Nullable mr mrVar, byte[] bArr) {
        return c(mrVar, bArr, bArr.length);
    }

    private static my c(@Nullable mr mrVar, byte[] bArr, int i) {
        if (bArr == null) {
            throw new NullPointerException("content == null");
        }
        nh.d(bArr.length, 0L, i);
        return new my(i, bArr, 0) { // from class: com.facetec.sdk.my.1
            private /* synthetic */ byte[] b;
            private /* synthetic */ int e;
            private /* synthetic */ int f = 0;

            @Override // com.facetec.sdk.my
            public final long a() {
                return this.e;
            }

            @Override // com.facetec.sdk.my
            @Nullable
            public final mr c() {
                return this.d;
            }

            @Override // com.facetec.sdk.my
            public final void d(pj pjVar) throws IOException {
                pjVar.e(this.b, this.f, this.e);
            }
        };
    }

    public static int b() {
        int i = a;
        a = i + 1;
        if (i % 8598051 != 0) {
            return c;
        }
        int iMyPid = Process.myPid();
        c = iMyPid;
        return iMyPid;
    }
}
