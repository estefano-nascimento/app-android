package com.squareup.picasso;

import android.graphics.Bitmap;
import android.net.Uri;
import com.squareup.picasso.Picasso;
import io.ktor.util.date.GMTDateParser;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class Request {
    private static final long ICustomTabsCallback_Parcel = TimeUnit.SECONDS.toNanos(5);
    public final float ArtificialStackFrames;
    public final Bitmap.Config ColorUtils;
    public final boolean ColorUtilsCompanion;
    public final List<Transformation> CoroutineDebuggingKt;
    public final boolean FlutterError;
    public final int ICustomTabsCallback;
    public final Uri ICustomTabsCallbackDefault;
    public final boolean IsEnabledMessage;
    public final int IsEnabledMessageCompanion;
    public final boolean Messages_gKt;
    public final boolean ToggleMessage;
    int ToggleMessageCompanion;
    public final Picasso.Priority WakelockPlusApi;
    public final int WakelockPlusApiCodec;
    int WakelockPlusApiCompanion;
    public final float WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final String WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final float WakelockPlusApiCompanioncodec2;
    public final int _BOUNDARY;
    long _CREATION;

    /* synthetic */ Request(Uri uri, int i, String str, List list, int i2, int i3, boolean z, boolean z2, int i4, boolean z3, float f, float f2, float f3, boolean z4, boolean z5, Bitmap.Config config, Picasso.Priority priority, byte b) {
        this(uri, i, str, list, i2, i3, z, z2, i4, z3, f, f2, f3, z4, z5, config, priority);
    }

    private Request(Uri uri, int i, String str, List<Transformation> list, int i2, int i3, boolean z, boolean z2, int i4, boolean z3, float f, float f2, float f3, boolean z4, boolean z5, Bitmap.Config config, Picasso.Priority priority) {
        this.ICustomTabsCallbackDefault = uri;
        this.WakelockPlusApiCodec = i;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = str;
        if (list == null) {
            this.CoroutineDebuggingKt = null;
        } else {
            this.CoroutineDebuggingKt = Collections.unmodifiableList(list);
        }
        this.ICustomTabsCallback = i2;
        this._BOUNDARY = i3;
        this.FlutterError = z;
        this.IsEnabledMessage = z2;
        this.IsEnabledMessageCompanion = i4;
        this.ToggleMessage = z3;
        this.ArtificialStackFrames = f;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = f2;
        this.WakelockPlusApiCompanioncodec2 = f3;
        this.ColorUtilsCompanion = z4;
        this.Messages_gKt = z5;
        this.ColorUtils = config;
        this.WakelockPlusApi = priority;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request{");
        int i = this.WakelockPlusApiCodec;
        if (i > 0) {
            sb.append(i);
        } else {
            sb.append(this.ICustomTabsCallbackDefault);
        }
        List<Transformation> list = this.CoroutineDebuggingKt;
        if (list != null && !list.isEmpty()) {
            for (Transformation transformation : this.CoroutineDebuggingKt) {
                sb.append(' ');
                sb.append(transformation.ColorUtilsCompanion());
            }
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            sb.append(" stableKey(");
            sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            sb.append(')');
        }
        if (this.ICustomTabsCallback > 0) {
            sb.append(" resize(");
            sb.append(this.ICustomTabsCallback);
            sb.append(',');
            sb.append(this._BOUNDARY);
            sb.append(')');
        }
        if (this.FlutterError) {
            sb.append(" centerCrop");
        }
        if (this.IsEnabledMessage) {
            sb.append(" centerInside");
        }
        if (this.ArtificialStackFrames != 0.0f) {
            sb.append(" rotation(");
            sb.append(this.ArtificialStackFrames);
            if (this.ColorUtilsCompanion) {
                sb.append(" @ ");
                sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                sb.append(',');
                sb.append(this.WakelockPlusApiCompanioncodec2);
            }
            sb.append(')');
        }
        if (this.Messages_gKt) {
            sb.append(" purgeable");
        }
        if (this.ColorUtils != null) {
            sb.append(' ');
            sb.append(this.ColorUtils);
        }
        sb.append('}');
        return sb.toString();
    }

    final String IsEnabledMessage() {
        long jNanoTime = System.nanoTime() - this._CREATION;
        if (jNanoTime > ICustomTabsCallback_Parcel) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder("[R");
            sb2.append(this.ToggleMessageCompanion);
            sb2.append(']');
            sb.append(sb2.toString());
            sb.append('+');
            sb.append(TimeUnit.NANOSECONDS.toSeconds(jNanoTime));
            sb.append(GMTDateParser.SECONDS);
            return sb.toString();
        }
        StringBuilder sb3 = new StringBuilder();
        StringBuilder sb4 = new StringBuilder("[R");
        sb4.append(this.ToggleMessageCompanion);
        sb4.append(']');
        sb3.append(sb4.toString());
        sb3.append('+');
        sb3.append(TimeUnit.NANOSECONDS.toMillis(jNanoTime));
        sb3.append("ms");
        return sb3.toString();
    }

    public static final class Builder {
        int ArtificialStackFrames;
        public boolean ColorUtils;
        int ColorUtilsCompanion;
        boolean FlutterError;
        Uri ICustomTabsCallback;
        public boolean IsEnabledMessage;
        Bitmap.Config IsEnabledMessageCompanion;
        boolean Messages_gKt;
        boolean ToggleMessage;
        float ToggleMessageCompanion;
        int WakelockPlusApi = 0;
        int WakelockPlusApiCodec;
        Picasso.Priority WakelockPlusApiCompanion;
        float WakelockPlusApiCompanionExternalSyntheticLambda0;
        float WakelockPlusApiCompanionExternalSyntheticLambda1;
        String WakelockPlusApiCompanioncodec2;
        List<Transformation> _CREATION;

        Builder(Uri uri, int i, Bitmap.Config config) {
            this.ICustomTabsCallback = uri;
            this.IsEnabledMessageCompanion = config;
        }

        public final Builder IsEnabledMessage(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("Width must be positive number or 0.");
            }
            if (i2 < 0) {
                throw new IllegalArgumentException("Height must be positive number or 0.");
            }
            if (i2 == 0 && i == 0) {
                throw new IllegalArgumentException("At least one dimension has to be positive number.");
            }
            this.WakelockPlusApiCodec = i;
            this.ArtificialStackFrames = i2;
            return this;
        }

        public final Builder IsEnabledMessageCompanion(Transformation transformation) {
            if (transformation == null) {
                throw new IllegalArgumentException("Transformation must not be null.");
            }
            if (transformation.ColorUtilsCompanion() == null) {
                throw new IllegalArgumentException("Transformation key must not be null.");
            }
            if (this._CREATION == null) {
                this._CREATION = new ArrayList(2);
            }
            this._CREATION.add(transformation);
            return this;
        }
    }
}
