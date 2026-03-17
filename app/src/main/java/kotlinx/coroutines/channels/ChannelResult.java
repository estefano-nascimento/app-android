package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u0010*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0003\u0011\u0010\u0012B\u0016\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\t\u0010\u0005J\r\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\n\u0010\u0005R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\n\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000e\u0088\u0001\u0013\u0092\u0001\u0004\u0018\u00010\u0002ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/coroutines/channels/ChannelResult;", "T", "", "p0", "ColorUtils", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "FlutterError", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Ljava/lang/Object;", "", "Messages_gKt", "(Ljava/lang/Object;)Z", "WakelockPlusApi", "Companion", "Closed", "Failed", "holder"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class ChannelResult<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Failed IsEnabledMessageCompanion = new Failed();

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final Object ColorUtils;

    public static <T> Object ColorUtils(Object obj) {
        return obj;
    }

    private /* synthetic */ ChannelResult(Object obj) {
        this.ColorUtils = obj;
    }

    public static final boolean WakelockPlusApi(Object obj) {
        return !(obj instanceof Failed);
    }

    public static final boolean Messages_gKt(Object obj) {
        return obj instanceof Closed;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final T IsEnabledMessageCompanion(Object obj) {
        if (obj instanceof Failed) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final T ColorUtilsCompanion(Object obj) throws Throwable {
        if (!(obj instanceof Failed)) {
            return obj;
        }
        if (obj instanceof Closed) {
            Closed closed = (Closed) obj;
            if (closed.FlutterError != null) {
                throw closed.FlutterError;
            }
        }
        StringBuilder sb = new StringBuilder("Trying to call 'getOrThrow' on a failed channel result: ");
        sb.append(obj);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final Throwable FlutterError(Object obj) {
        Closed closed = obj instanceof Closed ? (Closed) obj : null;
        if (closed != null) {
            return closed.FlutterError;
        }
        return null;
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lkotlinx/coroutines/channels/ChannelResult$Closed;", "Lkotlinx/coroutines/channels/ChannelResult$Failed;", "", "p0", "<init>", "(Ljava/lang/Throwable;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/Throwable;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Closed extends Failed {

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        public final Throwable FlutterError;

        public Closed(Throwable th) {
            this.FlutterError = th;
        }

        public final boolean equals(Object p0) {
            return (p0 instanceof Closed) && Intrinsics.areEqual(this.FlutterError, ((Closed) p0).FlutterError);
        }

        public final int hashCode() {
            Throwable th = this.FlutterError;
            if (th != null) {
                return th.hashCode();
            }
            return 0;
        }

        @Override // kotlinx.coroutines.channels.ChannelResult.Failed
        public final String toString() {
            StringBuilder sb = new StringBuilder("Closed(");
            sb.append(this.FlutterError);
            sb.append(')');
            return sb.toString();
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\u0004\b\u0001\u0010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\u0004\b\u0001\u0010\u0004ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\u0004\b\u0001\u0010\u00042\u0006\u0010\u0006\u001a\u00028\u0001ø\u0001\u0000¢\u0006\u0004\b\b\u0010\fR\u0014\u0010\n\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/coroutines/channels/ChannelResult$Companion;", "", "<init>", "()V", "E", "", "p0", "Lkotlinx/coroutines/channels/ChannelResult;", "ColorUtils", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "ColorUtilsCompanion", "()Ljava/lang/Object;", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/ChannelResult$Failed;", "IsEnabledMessageCompanion", "Lkotlinx/coroutines/channels/ChannelResult$Failed;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static <E> Object ColorUtils(E p0) {
            return ChannelResult.ColorUtils(p0);
        }

        public static <E> Object ColorUtilsCompanion() {
            return ChannelResult.ColorUtils(ChannelResult.IsEnabledMessageCompanion);
        }

        public static <E> Object ColorUtils(Throwable p0) {
            return ChannelResult.ColorUtils(new Closed(p0));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ChannelResult) && Intrinsics.areEqual(this.ColorUtils, ((ChannelResult) obj).ColorUtils);
    }

    public final int hashCode() {
        Object obj = this.ColorUtils;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.ColorUtils;
        if (obj instanceof Closed) {
            return ((Closed) obj).toString();
        }
        StringBuilder sb = new StringBuilder("Value(");
        sb.append(obj);
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/channels/ChannelResult$Failed;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static class Failed {
        public String toString() {
            return "Failed";
        }
    }

    public static final /* synthetic */ ChannelResult IsEnabledMessage(Object obj) {
        return new ChannelResult(obj);
    }
}
