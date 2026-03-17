package androidx.media3.common.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.util.HandlerWrapper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class SystemHandlerWrapper implements HandlerWrapper {
    private static final List<SystemMessage> IsEnabledMessageCompanion = new ArrayList(50);
    private final Handler ColorUtilsCompanion;

    static /* synthetic */ void ColorUtils(SystemMessage systemMessage) {
        List<SystemMessage> list = IsEnabledMessageCompanion;
        synchronized (list) {
            if (list.size() < 50) {
                list.add(systemMessage);
            }
        }
    }

    public SystemHandlerWrapper(Handler handler) {
        this.ColorUtilsCompanion = handler;
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public final Looper IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion.getLooper();
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public final boolean FlutterError() {
        Assertions.ColorUtilsCompanion(true);
        return this.ColorUtilsCompanion.hasMessages(1);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public final HandlerWrapper.Message ColorUtilsCompanion(int i) {
        SystemMessage systemMessageColorUtils = ColorUtils();
        systemMessageColorUtils.IsEnabledMessageCompanion = this.ColorUtilsCompanion.obtainMessage(i);
        systemMessageColorUtils.ColorUtils = this;
        return systemMessageColorUtils;
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public final HandlerWrapper.Message IsEnabledMessage(int i, Object obj) {
        SystemMessage systemMessageColorUtils = ColorUtils();
        systemMessageColorUtils.IsEnabledMessageCompanion = this.ColorUtilsCompanion.obtainMessage(i, obj);
        systemMessageColorUtils.ColorUtils = this;
        return systemMessageColorUtils;
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public final HandlerWrapper.Message IsEnabledMessage(int i, int i2, int i3) {
        SystemMessage systemMessageColorUtils = ColorUtils();
        systemMessageColorUtils.IsEnabledMessageCompanion = this.ColorUtilsCompanion.obtainMessage(i, i2, i3);
        systemMessageColorUtils.ColorUtils = this;
        return systemMessageColorUtils;
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public final boolean FlutterError(HandlerWrapper.Message message) {
        SystemMessage systemMessage = (SystemMessage) message;
        boolean zSendMessageAtFrontOfQueue = this.ColorUtilsCompanion.sendMessageAtFrontOfQueue((Message) Assertions.FlutterError(systemMessage.IsEnabledMessageCompanion));
        systemMessage.IsEnabledMessageCompanion = null;
        systemMessage.ColorUtils = null;
        ColorUtils(systemMessage);
        return zSendMessageAtFrontOfQueue;
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public final boolean IsEnabledMessageCompanion(int i) {
        return this.ColorUtilsCompanion.sendEmptyMessage(i);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public final boolean ColorUtilsCompanion() {
        return this.ColorUtilsCompanion.sendEmptyMessageDelayed(2, 100L);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public final boolean IsEnabledMessage(long j) {
        return this.ColorUtilsCompanion.sendEmptyMessageAtTime(2, j);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public final void ColorUtils(int i) {
        Assertions.ColorUtilsCompanion(i != 0);
        this.ColorUtilsCompanion.removeMessages(i);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public final void IsEnabledMessage() {
        this.ColorUtilsCompanion.removeCallbacksAndMessages(null);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public final boolean ColorUtils(Runnable runnable) {
        return this.ColorUtilsCompanion.post(runnable);
    }

    private static SystemMessage ColorUtils() {
        SystemMessage systemMessageRemove;
        List<SystemMessage> list = IsEnabledMessageCompanion;
        synchronized (list) {
            if (list.isEmpty()) {
                systemMessageRemove = new SystemMessage((byte) 0);
            } else {
                systemMessageRemove = list.remove(list.size() - 1);
            }
        }
        return systemMessageRemove;
    }

    static final class SystemMessage implements HandlerWrapper.Message {
        SystemHandlerWrapper ColorUtils;
        Message IsEnabledMessageCompanion;

        private SystemMessage() {
        }

        /* synthetic */ SystemMessage(byte b) {
            this();
        }

        @Override // androidx.media3.common.util.HandlerWrapper.Message
        public final void ColorUtils() {
            ((Message) Assertions.FlutterError(this.IsEnabledMessageCompanion)).sendToTarget();
            this.IsEnabledMessageCompanion = null;
            this.ColorUtils = null;
            SystemHandlerWrapper.ColorUtils(this);
        }
    }
}
