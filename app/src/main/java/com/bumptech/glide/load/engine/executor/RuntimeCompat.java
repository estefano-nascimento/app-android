package com.bumptech.glide.load.engine.executor;

import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
final class RuntimeCompat {
    private RuntimeCompat() {
    }

    static int FlutterError() {
        return Runtime.getRuntime().availableProcessors();
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.executor.RuntimeCompat$1, reason: invalid class name */
    class AnonymousClass1 implements FilenameFilter {
        final /* synthetic */ Pattern IsEnabledMessageCompanion;

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return this.IsEnabledMessageCompanion.matcher(str).matches();
        }
    }
}
