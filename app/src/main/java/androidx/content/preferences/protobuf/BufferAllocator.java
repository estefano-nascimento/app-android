package androidx.content.preferences.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
abstract class BufferAllocator {
    private static final BufferAllocator IsEnabledMessage = new BufferAllocator() { // from class: androidx.datastore.preferences.protobuf.BufferAllocator.1
        @Override // androidx.content.preferences.protobuf.BufferAllocator
        public final AllocatedBuffer ColorUtils(int i) {
            return AllocatedBuffer.IsEnabledMessage(new byte[i]);
        }

        @Override // androidx.content.preferences.protobuf.BufferAllocator
        public final AllocatedBuffer IsEnabledMessageCompanion(int i) {
            return AllocatedBuffer.IsEnabledMessage(ByteBuffer.allocateDirect(i));
        }
    };

    public abstract AllocatedBuffer ColorUtils(int i);

    public abstract AllocatedBuffer IsEnabledMessageCompanion(int i);

    BufferAllocator() {
    }
}
