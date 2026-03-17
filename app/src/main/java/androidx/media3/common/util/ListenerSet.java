package androidx.media3.common.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.FlagSet;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes6.dex */
public final class ListenerSet<T> {
    private final ArrayDeque<Runnable> ColorUtils;
    private final HandlerWrapper ColorUtilsCompanion;
    public final CopyOnWriteArraySet<ListenerHolder<T>> FlutterError;
    public boolean IsEnabledMessage;
    public final Clock IsEnabledMessageCompanion;
    private boolean Messages_gKt;
    private final Object ToggleMessage;
    private final IterationFinishedEvent<T> ToggleMessageCompanion;
    private final ArrayDeque<Runnable> WakelockPlusApi;

    public interface Event<T> {
        void FlutterError(T t);
    }

    public interface IterationFinishedEvent<T> {
        void FlutterError(T t, FlagSet flagSet);
    }

    public ListenerSet(Looper looper, Clock clock, IterationFinishedEvent<T> iterationFinishedEvent) {
        this(new CopyOnWriteArraySet(), looper, clock, iterationFinishedEvent, true);
    }

    public ListenerSet(CopyOnWriteArraySet<ListenerHolder<T>> copyOnWriteArraySet, Looper looper, Clock clock, IterationFinishedEvent<T> iterationFinishedEvent, boolean z) {
        this.IsEnabledMessageCompanion = clock;
        this.FlutterError = copyOnWriteArraySet;
        this.ToggleMessageCompanion = iterationFinishedEvent;
        this.ToggleMessage = new Object();
        this.ColorUtils = new ArrayDeque<>();
        this.WakelockPlusApi = new ArrayDeque<>();
        this.ColorUtilsCompanion = clock.FlutterError(looper, new Handler.Callback() { // from class: androidx.media3.common.util.ListenerSet$$ExternalSyntheticLambda0
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return ListenerSet.ColorUtils(this.ColorUtils);
            }
        });
        this.IsEnabledMessage = z;
    }

    public final void IsEnabledMessage(T t) {
        Assertions.FlutterError(t);
        synchronized (this.ToggleMessage) {
            if (this.Messages_gKt) {
                return;
            }
            this.FlutterError.add(new ListenerHolder<>(t));
        }
    }

    public final void IsEnabledMessageCompanion(final int i, final Event<T> event) {
        IsEnabledMessage();
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.FlutterError);
        this.WakelockPlusApi.add(new Runnable() { // from class: androidx.media3.common.util.ListenerSet$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ListenerSet.IsEnabledMessageCompanion(copyOnWriteArraySet, i, event);
            }
        });
    }

    static /* synthetic */ void IsEnabledMessageCompanion(CopyOnWriteArraySet copyOnWriteArraySet, int i, Event event) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ListenerHolder listenerHolder = (ListenerHolder) it.next();
            if (!listenerHolder.FlutterError) {
                if (i != -1) {
                    FlagSet.Builder builder = listenerHolder.ColorUtilsCompanion;
                    Assertions.FlutterError(!builder.ColorUtils);
                    builder.ColorUtilsCompanion.append(i, true);
                }
                listenerHolder.ColorUtils = true;
                event.FlutterError(listenerHolder.IsEnabledMessageCompanion);
            }
        }
    }

    public final void IsEnabledMessageCompanion() {
        IsEnabledMessage();
        if (this.WakelockPlusApi.isEmpty()) {
            return;
        }
        if (!this.ColorUtilsCompanion.FlutterError()) {
            HandlerWrapper handlerWrapper = this.ColorUtilsCompanion;
            handlerWrapper.FlutterError(handlerWrapper.ColorUtilsCompanion(1));
        }
        boolean zIsEmpty = this.ColorUtils.isEmpty();
        this.ColorUtils.addAll(this.WakelockPlusApi);
        this.WakelockPlusApi.clear();
        if (!zIsEmpty) {
            return;
        }
        while (!this.ColorUtils.isEmpty()) {
            this.ColorUtils.peekFirst().run();
            this.ColorUtils.removeFirst();
        }
    }

    public final void ColorUtilsCompanion() {
        IsEnabledMessage();
        synchronized (this.ToggleMessage) {
            this.Messages_gKt = true;
        }
        for (ListenerHolder<T> listenerHolder : this.FlutterError) {
            IterationFinishedEvent<T> iterationFinishedEvent = this.ToggleMessageCompanion;
            listenerHolder.FlutterError = true;
            if (listenerHolder.ColorUtils) {
                listenerHolder.ColorUtils = false;
                T t = listenerHolder.IsEnabledMessageCompanion;
                FlagSet.Builder builder = listenerHolder.ColorUtilsCompanion;
                Assertions.FlutterError(!builder.ColorUtils);
                builder.ColorUtils = true;
                iterationFinishedEvent.FlutterError(t, new FlagSet(builder.ColorUtilsCompanion, (byte) 0));
            }
        }
        this.FlutterError.clear();
    }

    private void IsEnabledMessage() {
        if (this.IsEnabledMessage) {
            Assertions.FlutterError(Thread.currentThread() == this.ColorUtilsCompanion.IsEnabledMessageCompanion().getThread());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final class ListenerHolder<T> {
        boolean ColorUtils;
        FlagSet.Builder ColorUtilsCompanion = new FlagSet.Builder();
        boolean FlutterError;
        public final T IsEnabledMessageCompanion;

        public ListenerHolder(T t) {
            this.IsEnabledMessageCompanion = t;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.IsEnabledMessageCompanion.equals(((ListenerHolder) obj).IsEnabledMessageCompanion);
        }

        public final int hashCode() {
            return this.IsEnabledMessageCompanion.hashCode();
        }
    }

    public static /* synthetic */ boolean ColorUtils(ListenerSet listenerSet) {
        for (ListenerHolder<T> listenerHolder : listenerSet.FlutterError) {
            IterationFinishedEvent<T> iterationFinishedEvent = listenerSet.ToggleMessageCompanion;
            if (!listenerHolder.FlutterError && listenerHolder.ColorUtils) {
                FlagSet.Builder builder = listenerHolder.ColorUtilsCompanion;
                Assertions.FlutterError(!builder.ColorUtils);
                builder.ColorUtils = true;
                FlagSet flagSet = new FlagSet(builder.ColorUtilsCompanion, (byte) 0);
                listenerHolder.ColorUtilsCompanion = new FlagSet.Builder();
                listenerHolder.ColorUtils = false;
                iterationFinishedEvent.FlutterError(listenerHolder.IsEnabledMessageCompanion, flagSet);
            }
            if (listenerSet.ColorUtilsCompanion.FlutterError()) {
                break;
            }
        }
        return true;
    }
}
