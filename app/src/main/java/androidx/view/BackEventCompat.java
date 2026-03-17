package androidx.view;

import android.window.BackEvent;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u00172\u00020\u0001:\u0002\u0017\u0018B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B'\u0012\u0006\u0010\u0003\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010"}, d2 = {"Landroidx/activity/BackEventCompat;", "", "Landroid/window/BackEvent;", "p0", "<init>", "(Landroid/window/BackEvent;)V", "", "p1", "p2", "", "p3", "(FFFI)V", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtilsCompanion", "()F", "ColorUtils", "I", "FlutterError", "IsEnabledMessage", "Companion", "SwipeEdge"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BackEventCompat {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion */
    private final float IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage */
    private final float ColorUtils;
    private final float IsEnabledMessageCompanion;

    @Target({ElementType.TYPE_USE})
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u001b\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000"}, d2 = {"Landroidx/activity/BackEventCompat$SwipeEdge;", ""}, k = 1, mv = {1, 8, 0}, xi = 48)
    @kotlin.annotation.Target(allowedTargets = {AnnotationTarget.TYPE})
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface SwipeEdge {
    }

    public BackEventCompat(float f, float f2, float f3, int i) {
        this.IsEnabledMessage = f;
        this.ColorUtils = f2;
        this.IsEnabledMessageCompanion = f3;
        this.FlutterError = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BackEventCompat(BackEvent backEvent) {
        this(Api34Impl.INSTANCE.ae_(backEvent), Api34Impl.INSTANCE.af_(backEvent), Api34Impl.INSTANCE.ac_(backEvent), Api34Impl.INSTANCE.ad_(backEvent));
        Intrinsics.checkNotNullParameter(backEvent, "");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackEventCompat{touchX=");
        sb.append(this.IsEnabledMessage);
        sb.append(", touchY=");
        sb.append(this.ColorUtils);
        sb.append(", progress=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", swipeEdge=");
        sb.append(this.FlutterError);
        sb.append('}');
        return sb.toString();
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final float getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
