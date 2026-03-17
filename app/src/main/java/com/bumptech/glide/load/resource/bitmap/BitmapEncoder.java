package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.data.BufferedOutputStream;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.Util;
import com.bumptech.glide.util.pool.GlideTrace;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class BitmapEncoder implements ResourceEncoder<Bitmap> {
    private final ArrayPool FlutterError;
    public static final Option<Integer> IsEnabledMessageCompanion = Option.IsEnabledMessageCompanion("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);
    public static final Option<Bitmap.CompressFormat> ColorUtilsCompanion = Option.IsEnabledMessageCompanion("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    public BitmapEncoder(ArrayPool arrayPool) {
        this.FlutterError = arrayPool;
    }

    @Deprecated
    public BitmapEncoder() {
        this.FlutterError = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.bumptech.glide.load.Encoder
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
    public boolean encode(Resource<Bitmap> resource, File file, Options options) {
        OutputStream fileOutputStream;
        boolean z;
        Bitmap bitmapFlutterError = resource.FlutterError();
        Option<Bitmap.CompressFormat> option = ColorUtilsCompanion;
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) (options.IsEnabledMessage.containsKey(option) ? options.IsEnabledMessage.get(option) : option.FlutterError);
        if (compressFormat == null) {
            if (bitmapFlutterError.hasAlpha()) {
                compressFormat = Bitmap.CompressFormat.PNG;
            } else {
                compressFormat = Bitmap.CompressFormat.JPEG;
            }
        }
        bitmapFlutterError.getWidth();
        bitmapFlutterError.getHeight();
        GlideTrace.IsEnabledMessageCompanion();
        try {
            long jFlutterError = LogTime.FlutterError();
            Option<Integer> option2 = IsEnabledMessageCompanion;
            int iIntValue = ((Integer) (options.IsEnabledMessage.containsKey(option2) ? options.IsEnabledMessage.get(option2) : option2.FlutterError)).intValue();
            OutputStream bufferedOutputStream = null;
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (IOException unused) {
                fileOutputStream = bufferedOutputStream;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = bufferedOutputStream;
            }
            try {
                bufferedOutputStream = this.FlutterError != null ? new BufferedOutputStream(fileOutputStream, this.FlutterError) : fileOutputStream;
                bitmapFlutterError.compress(compressFormat, iIntValue, bufferedOutputStream);
                bufferedOutputStream.close();
                try {
                    bufferedOutputStream.close();
                } catch (IOException unused2) {
                }
                z = true;
            } catch (IOException unused3) {
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused4) {
                    }
                }
                z = false;
            } catch (Throwable th2) {
                th = th2;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused5) {
                    }
                }
                throw th;
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Util.IsEnabledMessage(bitmapFlutterError);
                LogTime.IsEnabledMessage(jFlutterError);
                Option<Bitmap.CompressFormat> option3 = ColorUtilsCompanion;
                if (options.IsEnabledMessage.containsKey(option3)) {
                    options.IsEnabledMessage.get(option3);
                } else {
                    Bitmap.CompressFormat compressFormat2 = option3.FlutterError;
                }
                bitmapFlutterError.hasAlpha();
            }
            return z;
        } finally {
            GlideTrace.IsEnabledMessage();
        }
    }

    @Override // com.bumptech.glide.load.ResourceEncoder
    public final EncodeStrategy IsEnabledMessageCompanion(Options options) {
        return EncodeStrategy.TRANSFORMED;
    }
}
