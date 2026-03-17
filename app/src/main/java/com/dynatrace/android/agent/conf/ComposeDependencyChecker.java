package com.dynatrace.android.agent.conf;

import com.dynatrace.android.compose.DependencyChecker;

/* JADX INFO: loaded from: classes9.dex */
public final class ComposeDependencyChecker {
    public static boolean hasComposeDependency() {
        return DependencyChecker.INSTANCE.check();
    }
}
