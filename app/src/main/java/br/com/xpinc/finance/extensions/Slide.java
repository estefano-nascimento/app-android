package br.com.xpinc.finance.extensions;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/extensions/Slide;", "", "<init>", "()V", "Up", "Down", "Lbr/com/xpinc/finance/extensions/Slide$Down;", "Lbr/com/xpinc/finance/extensions/Slide$Up;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class Slide {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/extensions/Slide$Up;", "Lbr/com/xpinc/finance/extensions/Slide;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Up extends Slide {
        private static int ColorUtilsCompanion = 1;
        public static final Up INSTANCE = new Up();
        private static int IsEnabledMessageCompanion;

        private Up() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 109;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private Slide() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/extensions/Slide$Down;", "Lbr/com/xpinc/finance/extensions/Slide;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Down extends Slide {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        public static final Down INSTANCE = new Down();

        private Down() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 69;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ Slide(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
