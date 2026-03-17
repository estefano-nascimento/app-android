package com.dynatrace.android.compose;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/dynatrace/android/compose/DependencyChecker;", "", "<init>", "()V", "", "check", "()Z"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DependencyChecker {
    public static final DependencyChecker INSTANCE = new DependencyChecker();

    private DependencyChecker() {
    }

    public final boolean check() {
        try {
            Modifier.Companion companion = Modifier.INSTANCE;
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
