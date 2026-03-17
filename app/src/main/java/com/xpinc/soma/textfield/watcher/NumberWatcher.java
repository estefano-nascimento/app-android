package com.xpinc.soma.textfield.watcher;

import com.xpinc.soma.textfield.SomaCurrencyEditText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/xpinc/soma/textfield/watcher/NumberWatcher;", "Lcom/xpinc/soma/textfield/watcher/NumberFormatterWatcher;", "Lcom/xpinc/soma/textfield/SomaCurrencyEditText;", "p0", "", "p1", "<init>", "(Lcom/xpinc/soma/textfield/SomaCurrencyEditText;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NumberWatcher extends NumberFormatterWatcher {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NumberWatcher(SomaCurrencyEditText somaCurrencyEditText, int i) {
        super(somaCurrencyEditText, i);
        Intrinsics.checkNotNullParameter(somaCurrencyEditText, "");
        FlutterError();
    }
}
