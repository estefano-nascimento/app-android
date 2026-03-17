package com.xpinc.soma.textfield.watcher;

import com.xpinc.soma.textfield.SomaCurrencyEditText;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lcom/xpinc/soma/textfield/watcher/CurrencyWatcher;", "Lcom/xpinc/soma/textfield/watcher/NumberFormatterWatcher;", "Lcom/xpinc/soma/textfield/SomaCurrencyEditText;", "p0", "", "p1", "", "p2", "<init>", "(Lcom/xpinc/soma/textfield/SomaCurrencyEditText;IZ)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CurrencyWatcher extends NumberFormatterWatcher {
    public /* synthetic */ CurrencyWatcher(SomaCurrencyEditText somaCurrencyEditText, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(somaCurrencyEditText, (i2 & 2) != 0 ? 2 : i, (i2 & 4) != 0 ? true : z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CurrencyWatcher(SomaCurrencyEditText somaCurrencyEditText, int i, boolean z) {
        super(somaCurrencyEditText, i);
        Intrinsics.checkNotNullParameter(somaCurrencyEditText, "");
        if (z) {
            return;
        }
        FlutterError();
    }
}
