package com.github.barteksc.pdfviewer.exception;

/* JADX INFO: loaded from: classes4.dex */
public class PageRenderingException extends Exception {
    public final int FlutterError;

    public PageRenderingException(int i, Throwable th) {
        super(th);
        this.FlutterError = i;
    }
}
