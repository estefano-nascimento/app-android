package com.bumptech.glide.load.data;

import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import com.bumptech.glide.load.data.DataRewinder;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class ParcelFileDescriptorRewinder implements DataRewinder<ParcelFileDescriptor> {
    public final InternalRewinder ColorUtils;

    public static boolean IsEnabledMessage() {
        return true;
    }

    @Override // com.bumptech.glide.load.data.DataRewinder
    public final void FlutterError() {
    }

    @Override // com.bumptech.glide.load.data.DataRewinder
    public final /* synthetic */ ParcelFileDescriptor ColorUtilsCompanion() throws IOException {
        return this.ColorUtils.IsEnabledMessage();
    }

    public ParcelFileDescriptorRewinder(ParcelFileDescriptor parcelFileDescriptor) {
        this.ColorUtils = new InternalRewinder(parcelFileDescriptor);
    }

    public static final class Factory implements DataRewinder.Factory<ParcelFileDescriptor> {
        @Override // com.bumptech.glide.load.data.DataRewinder.Factory
        public final /* synthetic */ DataRewinder<ParcelFileDescriptor> FlutterError(ParcelFileDescriptor parcelFileDescriptor) {
            return new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.data.DataRewinder.Factory
        public final Class<ParcelFileDescriptor> FlutterError() {
            return ParcelFileDescriptor.class;
        }
    }

    public static final class InternalRewinder {
        private final ParcelFileDescriptor IsEnabledMessage;

        InternalRewinder(ParcelFileDescriptor parcelFileDescriptor) {
            this.IsEnabledMessage = parcelFileDescriptor;
        }

        public final ParcelFileDescriptor IsEnabledMessage() throws IOException {
            try {
                Os.lseek(this.IsEnabledMessage.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
                return this.IsEnabledMessage;
            } catch (ErrnoException e) {
                throw new IOException(e);
            }
        }
    }
}
