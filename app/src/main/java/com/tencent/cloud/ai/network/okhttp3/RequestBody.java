package com.tencent.cloud.ai.network.okhttp3;

import android.support.v4.media.session.PlaybackStateCompat;
import com.tencent.cloud.ai.network.okio.ByteString;
import com.tencent.cloud.ai.network.okio.n;
import com.tencent.cloud.ai.network.okio.w;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class RequestBody {
    public static RequestBody ColorUtilsCompanion(@Nullable MediaType mediaType, String str) {
        Charset charsetIsEnabledMessage = StandardCharsets.UTF_8;
        if (mediaType != null && (charsetIsEnabledMessage = mediaType.IsEnabledMessage(null)) == null) {
            charsetIsEnabledMessage = StandardCharsets.UTF_8;
            StringBuilder sb = new StringBuilder();
            sb.append(mediaType);
            sb.append("; charset=utf-8");
            mediaType = MediaType.FlutterError(sb.toString());
        }
        byte[] bytes = str.getBytes(charsetIsEnabledMessage);
        return IsEnabledMessageCompanion(mediaType, bytes, bytes.length);
    }

    public abstract void ColorUtilsCompanion(com.tencent.cloud.ai.network.okio.f fVar);

    public long IsEnabledMessage() {
        return -1L;
    }

    @Nullable
    public abstract MediaType IsEnabledMessageCompanion();

    public static RequestBody ColorUtils(@Nullable MediaType mediaType, byte[] bArr) {
        return IsEnabledMessageCompanion(mediaType, bArr, bArr.length);
    }

    private static RequestBody IsEnabledMessageCompanion(@Nullable MediaType mediaType, byte[] bArr, int i) {
        if (bArr != null) {
            com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessageCompanion(bArr.length, 0L, i);
            return new b(mediaType, i, bArr, 0);
        }
        throw new NullPointerException("content == null");
    }

    public class b extends RequestBody {
        public final /* synthetic */ MediaType ColorUtils;
        public final /* synthetic */ int FlutterError;
        public final /* synthetic */ int IsEnabledMessage = 0;
        public final /* synthetic */ byte[] IsEnabledMessageCompanion;

        public b(MediaType mediaType, int i, byte[] bArr, int i2) {
            this.ColorUtils = mediaType;
            this.FlutterError = i;
            this.IsEnabledMessageCompanion = bArr;
        }

        @Override // com.tencent.cloud.ai.network.okhttp3.RequestBody
        public final void ColorUtilsCompanion(com.tencent.cloud.ai.network.okio.f fVar) {
            byte[] bArr = this.IsEnabledMessageCompanion;
            int i = this.IsEnabledMessage;
            int i2 = this.FlutterError;
            com.tencent.cloud.ai.network.okio.q qVar = (com.tencent.cloud.ai.network.okio.q) fVar;
            if (qVar.FlutterError) {
                throw new IllegalStateException("closed");
            }
            qVar.ColorUtilsCompanion.ColorUtils(bArr, i, i2);
            qVar.ToggleMessageCompanion();
        }

        @Override // com.tencent.cloud.ai.network.okhttp3.RequestBody
        @Nullable
        public final MediaType IsEnabledMessageCompanion() {
            return this.ColorUtils;
        }

        @Override // com.tencent.cloud.ai.network.okhttp3.RequestBody
        public final long IsEnabledMessage() {
            return this.FlutterError;
        }
    }

    public class a extends RequestBody {
        public final /* synthetic */ MediaType ColorUtils;
        public final /* synthetic */ ByteString ColorUtilsCompanion;

        @Override // com.tencent.cloud.ai.network.okhttp3.RequestBody
        public final void ColorUtilsCompanion(com.tencent.cloud.ai.network.okio.f fVar) {
            ByteString byteString = this.ColorUtilsCompanion;
            com.tencent.cloud.ai.network.okio.q qVar = (com.tencent.cloud.ai.network.okio.q) fVar;
            if (qVar.FlutterError) {
                throw new IllegalStateException("closed");
            }
            com.tencent.cloud.ai.network.okio.e eVar = qVar.ColorUtilsCompanion;
            if (byteString == null) {
                throw new IllegalArgumentException("byteString == null");
            }
            byteString.ColorUtils(eVar);
            qVar.ToggleMessageCompanion();
        }

        @Override // com.tencent.cloud.ai.network.okhttp3.RequestBody
        public final long IsEnabledMessage() {
            return this.ColorUtilsCompanion.FlutterError();
        }

        @Override // com.tencent.cloud.ai.network.okhttp3.RequestBody
        @Nullable
        public final MediaType IsEnabledMessageCompanion() {
            return this.ColorUtils;
        }
    }

    public class c extends RequestBody {
        public final /* synthetic */ MediaType ColorUtils;
        public final /* synthetic */ File IsEnabledMessage;

        @Override // com.tencent.cloud.ai.network.okhttp3.RequestBody
        public final void ColorUtilsCompanion(com.tencent.cloud.ai.network.okio.f fVar) throws IOException {
            w wVarFlutterError = com.tencent.cloud.ai.network.okio.n.FlutterError(this.IsEnabledMessage);
            com.tencent.cloud.ai.network.okio.q qVar = (com.tencent.cloud.ai.network.okio.q) fVar;
            while (true) {
                try {
                    if (((n.a) wVarFlutterError).ColorUtilsCompanion(qVar.ColorUtilsCompanion, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                        ((n.a) wVarFlutterError).IsEnabledMessage.close();
                        return;
                    }
                    qVar.ToggleMessageCompanion();
                } catch (Throwable th) {
                    try {
                        ((n.a) wVarFlutterError).IsEnabledMessage.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        }

        @Override // com.tencent.cloud.ai.network.okhttp3.RequestBody
        public final long IsEnabledMessage() {
            return this.IsEnabledMessage.length();
        }

        @Override // com.tencent.cloud.ai.network.okhttp3.RequestBody
        @Nullable
        public final MediaType IsEnabledMessageCompanion() {
            return this.ColorUtils;
        }
    }
}
