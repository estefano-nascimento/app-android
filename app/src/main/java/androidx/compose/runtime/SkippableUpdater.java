package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007\u0088\u0001\t\u0092\u0001\u00020\u0003"}, d2 = {"Landroidx/compose/runtime/SkippableUpdater;", "T", "", "Landroidx/compose/runtime/Composer;", "p0", "ColorUtilsCompanion", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/Composer;", "Landroidx/compose/runtime/Composer;", "FlutterError", "composer"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class SkippableUpdater<T> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final Composer FlutterError;

    public static <T> Composer ColorUtilsCompanion(Composer composer) {
        return composer;
    }

    private /* synthetic */ SkippableUpdater(Composer composer) {
        this.FlutterError = composer;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof SkippableUpdater) && Intrinsics.areEqual(this.FlutterError, ((SkippableUpdater) obj).FlutterError);
    }

    public final int hashCode() {
        return this.FlutterError.hashCode();
    }

    public final String toString() {
        Composer composer = this.FlutterError;
        StringBuilder sb = new StringBuilder("SkippableUpdater(composer=");
        sb.append(composer);
        sb.append(')');
        return sb.toString();
    }

    public static final /* synthetic */ SkippableUpdater FlutterError(Composer composer) {
        return new SkippableUpdater(composer);
    }
}
