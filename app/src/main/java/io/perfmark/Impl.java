package io.perfmark;

/* JADX INFO: loaded from: classes5.dex */
public class Impl {
    static final Tag FlutterError = new Tag("");
    static final Link ColorUtilsCompanion = new Link();

    protected Impl(Tag tag) {
        if (tag != FlutterError) {
            throw new AssertionError("nope");
        }
    }

    protected static Link ColorUtils() {
        return ColorUtilsCompanion;
    }

    protected static Tag IsEnabledMessage() {
        return FlutterError;
    }
}
