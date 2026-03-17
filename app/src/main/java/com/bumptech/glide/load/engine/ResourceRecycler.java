package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes4.dex */
class ResourceRecycler {
    private boolean ColorUtilsCompanion;
    private final Handler IsEnabledMessageCompanion = new Handler(Looper.getMainLooper(), new ResourceRecyclerCallback());

    ResourceRecycler() {
    }

    final void IsEnabledMessage(Resource<?> resource, boolean z) {
        synchronized (this) {
            if (this.ColorUtilsCompanion || z) {
                this.IsEnabledMessageCompanion.obtainMessage(1, resource).sendToTarget();
            } else {
                this.ColorUtilsCompanion = true;
                resource.IsEnabledMessage();
                this.ColorUtilsCompanion = false;
            }
        }
    }

    static final class ResourceRecyclerCallback implements Handler.Callback {
        ResourceRecyclerCallback() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((Resource) message.obj).IsEnabledMessage();
            return true;
        }
    }
}
