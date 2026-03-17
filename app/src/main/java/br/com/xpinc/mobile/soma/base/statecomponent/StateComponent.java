package br.com.xpinc.mobile.soma.base.statecomponent;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0006R\u0016\u0010\u0005\u001a\u00020\u00028&@'X¦\u000e¢\u0006\u0006\"\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent;", "", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "setCurrentState", "(Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;)V", "ColorUtils", "State"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StateComponent {
    void setCurrentState(State state);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "", "<init>", "()V", "Normal", "Skeleton", "Empty", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State$Empty;", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State$Normal;", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State$Skeleton;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class State {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State$Normal;", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Normal extends State {
            private static int ColorUtils = 0;
            public static final Normal INSTANCE = new Normal();
            private static int IsEnabledMessage = 1;

            private Normal() {
                super(null);
            }

            static {
                int i = IsEnabledMessage + 107;
                ColorUtils = i % 128;
                if (i % 2 != 0) {
                    throw null;
                }
            }
        }

        private State() {
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State$Skeleton;", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Skeleton extends State {
            private static int ColorUtils = 1;
            public static final Skeleton INSTANCE = new Skeleton();
            private static int IsEnabledMessage;

            private Skeleton() {
                super(null);
            }

            static {
                int i = IsEnabledMessage + 73;
                ColorUtils = i % 128;
                if (i % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State$Empty;", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Empty extends State {
            public static final Empty INSTANCE = new Empty();
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            private Empty() {
                super(null);
            }

            static {
                int i = IsEnabledMessage + 85;
                IsEnabledMessageCompanion = i % 128;
                if (i % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
