package androidx.content.preferences.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class UninitializedMessageException extends RuntimeException {
    private final List<String> ColorUtilsCompanion;

    public UninitializedMessageException() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.ColorUtilsCompanion = null;
    }
}
