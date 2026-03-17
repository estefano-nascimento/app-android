package androidx.work;

/* JADX INFO: loaded from: classes2.dex */
public interface Operation {
    public static final State.SUCCESS ColorUtils;
    public static final State.IN_PROGRESS ColorUtilsCompanion;

    static {
        byte b = 0;
        ColorUtils = new State.SUCCESS(b);
        ColorUtilsCompanion = new State.IN_PROGRESS(b);
    }

    public static abstract class State {
        State() {
        }

        public static final class SUCCESS extends State {
            /* synthetic */ SUCCESS(byte b) {
                this();
            }

            private SUCCESS() {
            }

            public final String toString() {
                return "SUCCESS";
            }
        }

        public static final class IN_PROGRESS extends State {
            /* synthetic */ IN_PROGRESS(byte b) {
                this();
            }

            private IN_PROGRESS() {
            }

            public final String toString() {
                return "IN_PROGRESS";
            }
        }

        public static final class FAILURE extends State {
            public final Throwable IsEnabledMessage;

            public FAILURE(Throwable th) {
                this.IsEnabledMessage = th;
            }

            public final String toString() {
                return String.format("FAILURE (%s)", this.IsEnabledMessage.getMessage());
            }
        }
    }
}
