package androidx.compose.ui.focus;

import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "Use FocusProperties instead")
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/ui/focus/FocusOrder;", "", "<init>", "()V", "Landroidx/compose/ui/focus/FocusProperties;", "p0", "(Landroidx/compose/ui/focus/FocusProperties;)V", "ColorUtils", "Landroidx/compose/ui/focus/FocusProperties;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FocusOrder {
    private final FocusProperties ColorUtils;

    public FocusOrder(FocusProperties focusProperties) {
        this.ColorUtils = focusProperties;
    }

    public FocusOrder() {
        this(new FocusPropertiesImpl());
    }
}
