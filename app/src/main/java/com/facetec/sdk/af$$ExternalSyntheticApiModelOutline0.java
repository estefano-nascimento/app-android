package com.facetec.sdk;

import android.content.Context;
import android.graphics.ImageDecoder;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import dalvik.system.DelegateLastClassLoader;
import java.nio.file.Path;
import java.nio.file.spi.FileSystemProvider;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class af$$ExternalSyntheticApiModelOutline0 {
    public static /* bridge */ /* synthetic */ ImageDecoder.Source m(Object obj) {
        return (ImageDecoder.Source) obj;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ BiometricPrompt$AuthenticationCallback m738m(Object obj) {
        return (BiometricPrompt$AuthenticationCallback) obj;
    }

    public static /* synthetic */ BiometricPrompt.Builder m(Context context) {
        return new BiometricPrompt.Builder(context);
    }

    public static /* synthetic */ DelegateLastClassLoader m(String str, ClassLoader classLoader) {
        return new DelegateLastClassLoader(str, classLoader);
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ Class m741m() {
        return Path.class;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ Path m743m(Object obj) {
        return (Path) obj;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ FileSystemProvider m744m(Object obj) {
        return (FileSystemProvider) obj;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ void m746m() {
    }

    /* JADX INFO: renamed from: m$1, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ Class m750m$1() {
        return FileSystemProvider.class;
    }
}
