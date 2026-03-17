package androidx.media3.exoplayer.trackselection;

import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
public interface TrackSelection {

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Type {
    }

    int ColorUtils(int i);

    int ColorUtilsCompanion(int i);

    Format FlutterError(int i);

    int IsEnabledMessageCompanion(Format format);

    int Messages_gKt();

    TrackGroup ToggleMessageCompanion();
}
