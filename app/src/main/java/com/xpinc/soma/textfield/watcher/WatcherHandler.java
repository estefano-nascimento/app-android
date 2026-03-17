package com.xpinc.soma.textfield.watcher;

import com.xpinc.soma.textfield.SomaCurrencyEditText;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u000fJ\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\u000e\u001a\u00020\u0007H\u0016¨\u0006\u0010"}, d2 = {"Lcom/xpinc/soma/textfield/watcher/WatcherHandler;", "", "debounce", "", "priority", "Lcom/xpinc/soma/textfield/watcher/WatcherHandler$Priority;", "afterTextChanged", "", "editText", "Lcom/xpinc/soma/textfield/SomaCurrencyEditText;", "beforeTextChanged", "text", "", "onTextChanged", "onCanceled", "Priority", "textfield_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface WatcherHandler {

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void IsEnabledMessage() {
        }

        public static long IsEnabledMessageCompanion() {
            return -1L;
        }
    }

    void ColorUtils(String str, SomaCurrencyEditText somaCurrencyEditText);

    void ColorUtilsCompanion();

    void FlutterError(SomaCurrencyEditText somaCurrencyEditText);

    Priority IsEnabledMessage();

    long IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(SomaCurrencyEditText somaCurrencyEditText);

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001:\u0004\t\n\u000b\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/xpinc/soma/textfield/watcher/WatcherHandler$Priority;", "", "", "p0", "<init>", "(I)V", "ColorUtils", "I", "IsEnabledMessage", "IMMEDIATE", "HIGH", "NORMAL", "LOW"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class Priority {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        public final int IsEnabledMessage;

        /* JADX INFO: loaded from: classes10.dex */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/xpinc/soma/textfield/watcher/WatcherHandler$Priority$IMMEDIATE;", "Lcom/xpinc/soma/textfield/watcher/WatcherHandler$Priority;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class IMMEDIATE extends Priority {
            public static final IMMEDIATE INSTANCE = new IMMEDIATE();

            private IMMEDIATE() {
                super(0);
            }
        }

        public Priority(int i) {
            this.IsEnabledMessage = i;
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/xpinc/soma/textfield/watcher/WatcherHandler$Priority$HIGH;", "Lcom/xpinc/soma/textfield/watcher/WatcherHandler$Priority;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class HIGH extends Priority {
            public static final HIGH INSTANCE = new HIGH();

            private HIGH() {
                super(100);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/xpinc/soma/textfield/watcher/WatcherHandler$Priority$NORMAL;", "Lcom/xpinc/soma/textfield/watcher/WatcherHandler$Priority;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class NORMAL extends Priority {
            public static final NORMAL INSTANCE = new NORMAL();

            private NORMAL() {
                super(200);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/xpinc/soma/textfield/watcher/WatcherHandler$Priority$LOW;", "Lcom/xpinc/soma/textfield/watcher/WatcherHandler$Priority;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class LOW extends Priority {
            public static final LOW INSTANCE = new LOW();

            private LOW() {
                super(500);
            }
        }
    }
}
