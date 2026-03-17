package x;

import java.lang.invoke.MethodHandles;
import java.nio.file.attribute.FileAttributeView;
import java.security.cert.Extension;
import java.security.cert.PKIXRevocationChecker;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e3$$ExternalSyntheticApiModelOutline0 {
    public static /* bridge */ /* synthetic */ Class Messages_gKt() {
        return MethodHandles.Lookup.class;
    }

    public static /* bridge */ /* synthetic */ Class ToggleMessage() {
        return Optional.class;
    }

    public static /* bridge */ /* synthetic */ boolean ToggleMessage(Object obj) {
        return obj instanceof PKIXRevocationChecker;
    }

    public static /* bridge */ /* synthetic */ Class ColorUtilsCompanion() {
        return CompletableFuture.class;
    }

    public static /* bridge */ /* synthetic */ boolean FlutterError(Object obj) {
        return obj instanceof CompletionException;
    }

    public static /* bridge */ /* synthetic */ CompletionException qY_(Object obj) {
        return (CompletionException) obj;
    }

    public static /* synthetic */ StringJoiner qW_(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        return new StringJoiner(charSequence, charSequence2, charSequence3);
    }

    public static /* bridge */ /* synthetic */ Extension qM_(Object obj) {
        return (Extension) obj;
    }

    public static /* bridge */ /* synthetic */ FileAttributeView qJ_(Object obj) {
        return (FileAttributeView) obj;
    }

    public static /* bridge */ /* synthetic */ MethodHandles.Lookup qy_(Object obj) {
        return (MethodHandles.Lookup) obj;
    }

    public static /* bridge */ /* synthetic */ Class FlutterError() {
        return FileAttributeView.class;
    }
}
