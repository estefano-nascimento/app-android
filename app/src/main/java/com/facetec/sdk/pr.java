package com.facetec.sdk;

import java.io.IOException;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public interface pr extends pz, ReadableByteChannel {
    pq a(long j) throws IOException;

    void b(long j) throws IOException;

    boolean b() throws IOException;

    pk c();

    String d(Charset charset) throws IOException;

    void d(byte[] bArr) throws IOException;

    String e(long j) throws IOException;

    boolean e(pq pqVar) throws IOException;

    int f() throws IOException;

    short g() throws IOException;

    void g(long j) throws IOException;

    int h() throws IOException;

    short i() throws IOException;

    byte[] i(long j) throws IOException;

    byte j() throws IOException;

    long l() throws IOException;

    String m() throws IOException;

    long p() throws IOException;
}
